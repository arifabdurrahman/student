import java.time.LocalDate;

public class Student {
    private String nim;
    private String name;
    private LocalDate dob;    // ✅ Tanggal lahir
    private String address;   // ✅ Alamat

    // === Getter dan Setter === 123
    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // === toString Override ===
    @Override
    public String toString() {
        return String.format(
            "Student {NIM=%s, Name=%s, DOB=%s, Address=%s}",
            nim,
            name,
            dob != null ? dob.toString() : "N/A",
            address != null ? address : "N/A"
        );
    }
}
