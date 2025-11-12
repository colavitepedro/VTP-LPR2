module com.projetofinal.gabrielnossa_pedrocolavite_projetofinal {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.projetofinal.gabrielnossa_pedrocolavite_projetofinal to javafx.fxml;
    opens com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.controller to javafx.fxml;
    opens com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model to javafx.base;
    
    exports com.projetofinal.gabrielnossa_pedrocolavite_projetofinal;
    exports com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.controller;
    exports com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model;
}
