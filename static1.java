
public class static1 {

    public static void main(String[] args) {

        student1 s1 = new student1();

        s1.schoolName = "mvc";

        student1 s2 = new student1();

        System.out.println(s2.schoolName);

        student1 s3 = new student1();

        s3.schoolName = "abc";

        System.out.println(s1.schoolName);
        System.out.println(s2.schoolName);
        System.out.println(s3.schoolName);
    }
}

class student1 {

    public int[] marks;

    static int returnPercentage(int math, int phy, int che) {
        return (math + phy + che) / 3;
    }

    String name;
    int roll;

    static String schoolName;

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return this.name;
    }
}

