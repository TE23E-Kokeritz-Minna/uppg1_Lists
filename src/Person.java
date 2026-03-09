public class Person {
    private String namn;
    private int födelsår;

    public Person(String namn, int födelsår) {
        this.namn = namn;
        this.födelsår = födelsår;
    }

    @Override
    public String toString() {
        return "namn: " + namn + " född: " + födelsår;
    }

    public String getNamn() {
        return namn;
    }

    public int getFödelsår() {
        return födelsår;
    }

}
