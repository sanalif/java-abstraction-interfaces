package interface1;

public class Mobil extends Pemilik implements Kendaraan, Pabrik {
    Mobil(String nama){
        super(nama);

    }

    @Override
    public void nyalakanmesin(){
        System.out.println("mobil nyala");
    }

    @Override
    public void matikanmesin(){
        System.out.println("mobil mati");
    }

    @Override
    public void produksikendaraan() {
        System.out.println("Produksi mobil");
    }

    @Override
    public void pemilikKendaraan(String namaPemilik) {
        System.out.println(namaPemilik + " adalah pemilik mobil " + nama);
    }
}