public class Animal {
    private int nbpattes;
    
    public Animal(int nbpattes) {
        this.nbpattes = nbpattes;
    }
    
    public String toString() {
        return " nmbre de pattes : " + nbpattes;
    }
    
    public void affiche() {
        System.out.println(" nmbre de pattes : " + nbpattes);
    }
    
    public int getNbpattes() {
        return nbpattes;
    }
}

