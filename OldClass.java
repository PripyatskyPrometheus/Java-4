@DeprecatedEx(message = "NewClass")
class OldClass {
    @DeprecatedEx(message = "newMethod()")
    public void OldMethod() {
        System.out.println("Старый метод");
    }
    
    public void validMethod() {
        System.out.println("Действительный метод метод");
    }
}