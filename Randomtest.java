public class Randomtest {
    private int id;
    private String name;

    public Randomtest(int id) {
        this.id = id;
    }

    public Randomtest(String name) {
        this(id);
        this.name = name;
    }

    public static void main(String[] args) {
        Randomtest t1 = new Randomtest("abebe");
        System.out.println(t1.id + "," + t1.name);

        Randomtest t2 = new Randomtest(1);
        System.out.println(t2.id + "," + t2.name);

    }
}