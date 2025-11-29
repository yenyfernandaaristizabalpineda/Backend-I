public class Moto {
       private String Marca;
       private String Modelo;
       private int año; 
       private int kilometraje;


       
        public Moto() {
        }   

        public Moto(String marca, String modelo, int año, int kilometraje) {
            Marca = marca;
            Modelo = modelo;
            this.año = año;
            this.kilometraje = kilometraje;
        }

        public String getMarca() {
            return Marca;
        }

        public void setMarca(String marca) {
            Marca = marca;
        }

        public String getModelo() {
            return Modelo;
        }

        public void setModelo(String modelo) {
            Modelo = modelo;
        }

        public int getAño() {
            return año;
        }

        public void setAño(int año) {
            this.año = año;
        }

        public int getKilometraje() {
            return kilometraje;
        }

        public void setKilometraje(int kilometraje) {
            this.kilometraje = kilometraje;
        }
 
    }
}
