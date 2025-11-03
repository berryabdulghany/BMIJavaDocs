/**
 * Kelas BMI digunakan untuk menghitung nilai Body Mass Index (BMI)
 * dan menentukan kategori berat badan seseorang berdasarkan tinggi dan berat badan.
 * 
 * <p>Formula BMI: berat (kg) / (tinggi (m) * tinggi (m))</p>
 * 
 * @author Ocauwyn
 * @version 1.0
 */
public class BMI {

    /**
     * Menghitung nilai Body Mass Index (BMI) berdasarkan berat dan tinggi badan.
     *
     * @param berat berat badan dalam kilogram (kg)
     * @param tinggi tinggi badan dalam meter (m)
     * @return nilai BMI dalam satuan kg/m^2
     * @throws IllegalArgumentException jika berat atau tinggi kurang dari atau sama dengan nol
     */
    public static double hitungBMI(double berat, double tinggi) {
        if (berat <= 0 || tinggi <= 0) {
            throw new IllegalArgumentException("Berat dan tinggi harus lebih besar dari nol.");
        }
        return berat / (tinggi * tinggi);
    }

    /**
     * Menentukan kategori berat badan berdasarkan nilai BMI.
     *
     * @param bmi nilai BMI yang telah dihitung
     * @return kategori berat badan (Kurus, Normal, Gemuk, atau Obesitas)
     */
    public static String getKategori(double bmi) {
        if (bmi < 18.5) {
            return "Kurus";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Gemuk";
        } else {
            return "Obesitas";
        }
    }

    /**
     * Metode utama untuk menjalankan program perhitungan BMI.
     * 
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        double berat = 70;    // kilogram
        double tinggi = 1.75; // meter

        double bmi = hitungBMI(berat, tinggi);
        String kategori = getKategori(bmi);

        System.out.println("Berat: " + berat + " kg");
        System.out.println("Tinggi: " + tinggi + " m");
        System.out.println("BMI: " + bmi);
        System.out.println("Kategori: " + kategori);
    }
}
