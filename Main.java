public class Main {
    public static void main(String[] args) {
        int delkaA = 10;
        int delkaB = 15;

        int plocha, obvod;

        plocha = delkaA * delkaB;
        obvod = 2*(delkaA+delkaB);

        System.out.println("Obdelnik se stranami: \nA = "+delkaA+"m \nB = "+delkaB+"m");
        System.out.println("\nma plochu: "+plocha+"m2");
        System.out.println("ma obvod: "+obvod+"m");
    }
}
