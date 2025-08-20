// Класс с данными о челевеке для сериализации
public class DataMan {
    @JsonField(name = "Name")
    private String name;

    @JsonField(name = "years")
    private int age;

    @JsonField(name = "emailAddress")
    private String email;

    @JsonField(name = "phone")
    private String phon;

    private String PassportData; // Не должно быть сериализовано

    public DataMan(String name, int age, String email, String phon, String PassportData) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.PassportData = PassportData;
    }
}