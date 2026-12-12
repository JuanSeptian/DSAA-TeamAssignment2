
public class Lagu {
	
	// Atribut lagu
	private String judul;
	private String artis;
	private double durasi;
	
	// Constructor untuk menginisialisasi data lagu
	public Lagu(String judul, String artis, double durasi){
		this.judul = judul;
		this.artis = artis;
		this.durasi = durasi;
	}
	
	// Getter untuk judul, artis dan durasi
	public String getJudul(){
		return judul;
	}
	
	public String getArtis(){
		return artis;
	}
	
	public double getDurasi(){
		return durasi;
	}
	
	// Setter untuk judul, artis dan durasi
	public void setJudul(String judul) {
		this.judul = judul;
	}
		
	public void setArtis(String artis) {
		this.artis = artis;
	}
		
	public void setDurasi(double durasi) {
		this.durasi = durasi;
	}
	
	// Method untuk menampilkan semua atribut lagu
	public void tampilkanInfo() {
		System.out.println("Judul : " + judul);
		System.out.println("Artis : " + artis);
		System.out.printf(java.util.Locale.US, "Durasi : %.2f menit%n", durasi);
	}

}
