// 예제 16.12 여러 Document 인스턴스를 관리하는 DocumentRepository 클래스

@Repository
public class DocumentRepository {

    private Map<String, Document> documents =
        Map.of("abc123", new Document("natalie"),
               "qwe123", new Document("natalie"),
               "asd555", new Document("emma"));
    
    public Document findDocument(String code) {
        return documents.get(code);
    }
}