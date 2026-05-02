public class Main {
    public static void main(String[] args) {

        StudentRegistration reg = new StudentRegistration();

        try {
            reg.register("Dafa", 20);   // sukses
            reg.register("", 25);       // error nama kosong
            reg.register("Budi", 15);   // error umur (tidak akan dieksekusi)

        } catch (InvalidNameException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}