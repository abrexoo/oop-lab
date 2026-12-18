public class Lab {
    public static void main(String[] args) {

        String str1 = "Abebe beso bela!";
        String str2 = str1.substring(2, 7);
        System.out.println(str2);

        String str3 = str1.concat(str2).concat("concatinated");
        System.out.println(str3);

        String str4 = str3.replace('a', 'k');
        System.out.println(str4);

        String str5 = " computer engineering ";
        str5 = str5.trim();
        System.out.println(str5);

        StringBuffer bf = new StringBuffer("software ");
        bf.append("engineerig");
        System.out.println(bf);

        bf.delete(1, 5);
        System.out.println(bf);

        bf.replace(0, 2, "information technology");
        System.out.println(bf);

        bf.insert(3, "oop");
        System.out.println(bf);

        bf.reverse();
        System.out.println(bf);

    }
}
