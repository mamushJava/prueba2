package edu.rico.tutorial.tutorialclase.diseguimientorubrica.navigation;

public enum ViewType {
    ELEMENTO1("elemento1.fxml", "inicio"),
    ELEMENTO2("elemento2.fxml", "inicio"),
    ELEMENTO3("elemento3.fxml", "inicio");

    private final String nombreFXML;
    private final String titulo;

    ViewType(String nombreFXML, String titulo){
        this.nombreFXML = nombreFXML;
        this.titulo = titulo;
    }

    public String getNombreFXML() {
        return "/edu/rico/tutorial/tutorialclase/diseguimientorubrica/views/"+nombreFXML;
    }

    public String getTitulo() {
        return titulo;
    }
}
