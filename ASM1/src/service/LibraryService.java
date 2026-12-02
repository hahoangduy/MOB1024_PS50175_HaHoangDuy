
package service;

import exception.DuplicateCodeException;
import model.Copy;
import model.CopyStatus;
import model.Document;

import java.io.*;
import java.util.*;

public class LibraryService {

    private Map<String, Document> documents = new LinkedHashMap<>();

    private final String filePath;

    public LibraryService(String filePath) {
        this.filePath = filePath;
        loadFromFile();
    }

    public Collection<Document> getAllDocuments() {
        return documents.values();
    }

    public Document findDocument(String documentId) {
        return documents.get(documentId);
    }

    public void addDocument(Document document)
            throws DuplicateCodeException {

        if (documents.containsKey(document.getDocumentId())) {
            throw new DuplicateCodeException(
                    "Ma tai lieu da ton tai!");
        }

        documents.put(document.getDocumentId(), document);

        saveToFile();
    }

    public void updateDocument(String id, String title,
            String author, String category) {

        Document document = requireDocument(id);

        document.setTitle(title);
        document.setAuthor(author);
        document.setCategory(category);

        saveToFile();
    }

    public void deleteDocument(String id) {

        if (documents.remove(id) == null) {
            throw new IllegalArgumentException(
                    "Khong tim thay tai lieu!");
        }

        saveToFile();
    }

    public void addCopy(String documentId, Copy copy)
            throws DuplicateCodeException {

        Document document = requireDocument(documentId);

        if (findCopy(copy.getCopyId()) != null) {
            throw new DuplicateCodeException(
                    "Ma ban sao da ton tai!");
        }

        document.getCopies().add(copy);

        saveToFile();
    }

    public void updateCopy(String documentId, String copyId,
            CopyStatus status, String note) {

        Copy copy = requireCopy(documentId, copyId);

        copy.setStatus(status);
        copy.setNote(note);

        saveToFile();
    }

    public void deleteCopy(String documentId, String copyId) {

        Document document = requireDocument(documentId);

        boolean removed = document.getCopies().removeIf(
                copy -> copy.getCopyId().equalsIgnoreCase(copyId));

        if (!removed) {
            throw new IllegalArgumentException(
                    "Khong tim thay ban sao!");
        }

        saveToFile();
    }

    public List<Copy> getCopies(String documentId) {

        return new ArrayList<>(
                requireDocument(documentId).getCopies());
    }

    public List<Document> searchDocuments(String keyword) {

        List<Document> result = new ArrayList<>();

        String key = keyword.toLowerCase();

        for (Document document : documents.values()) {

            if (document.getDocumentId().toLowerCase().contains(key)
                    || document.getTitle().toLowerCase().contains(key)
                    || document.getAuthor().toLowerCase().contains(key)) {

                result.add(document);
            }
        }

        return result;
    }

    public List<Document> sortByTitle() {

        List<Document> result = new ArrayList<>(
                documents.values());

        result.sort(
                Comparator.comparing(
                        Document::getTitle,
                        String.CASE_INSENSITIVE_ORDER));

        return result;
    }

    private Document requireDocument(String id) {

        Document document = documents.get(id);

        if (document == null) {
            throw new IllegalArgumentException(
                    "Khong tim thay tai lieu co ma " + id);
        }

        return document;
    }

    private Copy requireCopy(String documentId, String copyId) {

        Document document = requireDocument(documentId);

        for (Copy copy : document.getCopies()) {

            if (copy.getCopyId().equalsIgnoreCase(copyId)) {
                return copy;
            }
        }

        throw new IllegalArgumentException(
                "Khong tim thay ban sao!");
    }

    private Copy findCopy(String copyId) {

        for (Document document : documents.values()) {

            for (Copy copy : document.getCopies()) {

                if (copy.getCopyId().equalsIgnoreCase(copyId)) {
                    return copy;
                }
            }
        }

        return null;
    }

    public void saveToFile() {

        File file = new File(filePath);

        File parent = file.getParentFile();

        try {

            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(file))) {

                output.writeObject(documents);
            }

        } catch (IOException e) {

            System.out.println(
                    "Loi khi luu du lieu: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {

        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            documents = (Map<String, Document>) input.readObject();

            System.out.println("Da tai du lieu tu file.");

        } catch (IOException | ClassNotFoundException
                | ClassCastException e) {

            System.out.println(
                    "Khong the doc du lieu: " + e.getMessage());

            documents = new LinkedHashMap<>();
        }
    }
}
