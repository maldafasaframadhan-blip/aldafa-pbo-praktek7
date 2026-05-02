public class StudentRegistration {

    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {

        if (nama.isEmpty()) {
            // THROW: meledak karena nama kosong tidak diperbolehkan
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        if (umur < 16 || umur > 60) {
            // THROW: meledak karena umur tidak sesuai syarat universitas
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}