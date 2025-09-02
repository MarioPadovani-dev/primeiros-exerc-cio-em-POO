public class Main_Carro {
    public static void main(String[] args) {
        
        Carro c1 = new Carro();

        c1.setMarca ("Toyota" );
        c1.setModelo ("Corolla" );
        c1.setAno (2016);

        Carro c2 =  new Carro();

        c2.setMarca ("Hyundai" );
        c2.setModelo  ("HB20" );
        c2.setAno (2025);

        c1.exibirDetalhes();
        c2.exibirDetalhes();
    }
    
}
