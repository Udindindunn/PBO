// Class Pelanggan6
public class Pelanggan6 {
    private String nama;
    private boolean member;

    // Constructor
    public Pelanggan6() {}

    public Pelanggan6(String nama, boolean member) {
        this.nama = nama;
        this.member = member;
    }

    // Setter
    public void setNama(String nama) { this.nama = nama; }
    public void setMember(boolean member) { this.member = member; }

    // Getter
    public String getNama() { return nama; }
    public boolean isMember() { return member; }
}
