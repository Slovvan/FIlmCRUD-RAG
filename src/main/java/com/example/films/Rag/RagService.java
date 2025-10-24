package com.example.films.Rag;

import com.example.films.model.Film;
import com.example.films.repository.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class RagService {
    private final MistralClient mistral;
    private final InMemoryVectorStore store = new InMemoryVectorStore();
    private final FilmRepository filmRepository;

    public RagService(MistralClient mistral, FilmRepository filmRepository) {
        this.mistral = mistral;
        this.filmRepository = filmRepository;
        loadExistingFilms();
    }

    // insert existing movies to the vector
    private void loadExistingFilms() {
        for (Film film : filmRepository.findAll()) {
            String text = film.getTitre() + " - Genre: " + film.getGenre();
            float[] embedding = mistral.embed(text);
            store.add(text, "film-" + film.getId(), embedding);
        }
    }

    public void ingest(String text, String source) {
        if (!mistral.isConfigured()) {
            throw new RuntimeException("Mistral API key not configured");
        }
        float[] embedding = mistral.embed(text);
        store.add(text, source, embedding);
    }

    public Answer ask(String question, int topK) {
        if (!mistral.isConfigured()) {
            throw new RuntimeException("Mistral API key not configured");
        }
        float[] q = mistral.embed(question);
        List<InMemoryVectorStore.Entry> hits = store.topK(q, Math.max(1, topK));

        String context = hits.stream()
                .map(e -> "[Source: " + e.source + "]\n" + e.text)
                .collect(Collectors.joining("\n\n---\n\n"));

        String system = "Tu es un assistant qui répond uniquement en te basant sur le CONTEXTE fourni. Si l'information n'est pas dans le contexte, réponds: 'Je ne sais pas.' Réponds en français.";
        String user = "Question: " + question + "\n\nCONTEXTE:\n" + context;

        String content = mistral.chat(system, user);

        return new Answer(content, hits.stream().map(e -> e.source).toList());
    }

    public record Answer(String answer, List<String> sources) {}
}
