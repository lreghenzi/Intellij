class Gruppo {
    String nome;
    private Persona[] persone;

    public Gruppo(String nome ,int size) {
        this.nome=nome;
        this.persone = new Persona[size];
    }

    public void aggiungiPersona(Persona persona, int index) {
        persone[index] = persona;
    }

    public void stampaGruppo() {
        System.out.println("Nome del gruppo:" + nome);
        System.out.println("Persone nel gruppo:");
        for (Persona persona : persone) {
            if (persona != null) {
                System.out.println(persona.getNome());
            }
        }
    }
}