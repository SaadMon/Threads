public class CompteBancaire {
        private double solde;

        public synchronized void deposer(double somme) {
            solde = solde + somme;
        }

        public double getSolde() {
            return solde;
        }

}
