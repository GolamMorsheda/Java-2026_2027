package graphics;



public class Lampadina {
    final static int minD = 10;
    final static int maxD = 40;

        private int potenza;
        private String colore;
        private int intensita;
        private boolean accesa;
        private String nome;

        Ellipse [] lampadina = new Ellipse[5];

        public Lampadina(int potenza){
            this.potenza = potenza;
            if (this.potenza < 1 || this.potenza > 100) {
                this.potenza = 10;
            }
            this.colore = "giallo";
            this.intensita = 100;
            this.accesa = false;
            this.nome = "";
            /*for (int i = 0; i < 5; i++) {
                lampadina[i] = new Ellipse(50, 50*i, minD, minD);
                lampadina[i].draw();
            }*/
        }

        public Lampadina(Lampadina l) {
            this.potenza = l.potenza;
            this.colore = l.colore;
            this.intensita = l.intensita;
            this.accesa = l.accesa;
            this.nome = l.nome;
        }

        public Color setColore(String colore){
                colore = colore.toLowerCase();
                Color base = Color.YELLOW;
                this.colore = colore;
                if (colore.equals("rosso")){
                    base = Color.RED;
                    //lampadina[n-1].setColor(Color.RED);
                }
                if (colore.equals("giallo")){
                    base = Color.YELLOW;
                }
                if (colore.equals("verde")){
                    base = Color.GREEN;
                }
                if (colore.equals("arancio")){
                    base = Color.ORANGE;
                }
                if (colore.equals("rosa")){
                    base = Color.PINK;
                }
                if (colore.equals("blu")){
                    base = Color.BLUE;
                }
                double fattoreBianco = (100 - this.intensita)/100.0;

                int r = (int) Math.round(base.getRed() + (255 - base.getRed()) * fattoreBianco);
                int g = (int) Math.round(base.getGreen() + (255 - base.getGreen()) * fattoreBianco);
                int b = (int) Math.round(base.getBlue() + (255 - base.getBlue()) * fattoreBianco);

                return new Color(r, g, b);
        }

        /*public void accendiTutte(){
            this.accesa = true;
            for (int i = 0; i < 5; i++) {
                lampadina[i].setColor(setColore(colore));
                lampadina[i].fill();
            }
        }*/

        /*public void spegniTutte(){
            this.accesa = false;
            for (int i = 0; i < 5; i++) {
                lampadina[i].setColor(Color.BLACK);
                lampadina[i].fill();
            }
        }*/

        public void accendi(int n){
            if (n > 0 && n < 6){
                lampadina[n-1].setColor(setColore(colore));
                lampadina[n-1].fill();
            }

        }

        public void spegni(int n){
            if (n > 0 && n < 6){
                lampadina[n-1].setColor(Color.BLACK);
                lampadina[n-1].fill();
            }
        }

        public void setNome(String nome, int n){
            this.nome = nome;
            Text t = new Text(lampadina[n-1].getX(), lampadina[n-1].getY() + 40, nome);
            t.draw();
        }

    public void setPotenza(int potenza, int n) {
        this.potenza = potenza;
        double nuovaDimensione = minD + ((potenza / 100.0) * (maxD - minD));
        double dimensioneAttuale = lampadina[n - 1].getWidth();
        double delta = (nuovaDimensione - dimensioneAttuale) / 2.0;
        lampadina[n - 1].grow(delta, delta);
    }

    public void aumentaLuminosita(){
            this.intensita +=10;
            if (this.intensita > 100){
                this.intensita = 100;
            }
    }

    public void diminuisciLuminosita(){
        this.intensita -=10;
        if (this.intensita < 0){
            this.intensita = 0;
        }
    }




    @Override
    public String toString() {
        return "Lampadina{" +
                "potenza=" + potenza +
                ", colore='" + colore + '\'' +
                ", intensita=" + intensita +
                ", accesa=" + accesa +
                ", nome='" + nome + '\'' +
                '}';
    }

}
