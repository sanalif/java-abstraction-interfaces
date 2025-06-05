package interface1;
public abstract class Pemilik {
    String nama;

    Pemilik(String nama){
        this.nama = nama;
    }

    public abstract void pemilikKendaraan(String namaPemilik);
}