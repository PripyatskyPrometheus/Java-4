import java.lang.reflect.Field;
import java.util.StringJoiner;

public class JsonSerializer {
    public static String generateJson(Object object) throws IllegalAccessException {
        StringJoiner json = new StringJoiner(", ", "{", "}");
        Class<?> objectClass = object.getClass();
        
        for (Field field : objectClass.getDeclaredFields()) {
            if (field.isAnnotationPresent(JsonField.class)) {
                field.setAccessible(true); // Делаем приватные поля доступными
                
                JsonField annotation = field.getAnnotation(JsonField.class);
                String fieldName = annotation.name();
                Object value = field.get(object);
                
                String jsonValue;
                if (value instanceof String) 
                    jsonValue = "\"" + value + "\"";
                else 
                    jsonValue = String.valueOf(value);
                json.add("\"" + fieldName + "\": " + jsonValue);
            }
        }
        
        return json.toString();
    }
    
    public static void main(String[] args) throws IllegalAccessException {
        DataMan man = new DataMan("Петр", 22, "petya@mail.ru", "+79372023775", "4545 243244");
        DataMan man1 = new DataMan("Иван", 24, "ivan@mail.ru", "+79299980576", "3617 788787");
        DataMan man2 = new DataMan("Анна", 27, "anuta@mail.ru", "+7902868686", "4545 303049");
        String json = generateJson(man);
        String json2 = generateJson(man1);
        String json1 = generateJson(man2);
        System.out.println(json);
        System.out.println(json1);
        System.out.println(json2);
    }
}