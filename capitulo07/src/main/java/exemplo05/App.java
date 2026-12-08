/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.6 — Mais controles
 * No livro: arquivo App.java
 */
package exemplo05;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class App extends Application {

    private final TextField nome = new TextField();
    private final DatePicker nascimento = new DatePicker();
    private final ComboBox<String> curso = new ComboBox<>();
    private final ToggleGroup turno = new ToggleGroup();
    private final Spinner<Integer> aulas = new Spinner<>(1, 5, 2);
    private final CheckBox material = new CheckBox("Quero o material impresso");
    private final Label resumo = new Label();

    @Override
    public void start(Stage palco) {
        nome.setId("nome");
        nascimento.setId("nascimento");
        curso.setId("curso");
        aulas.setId("aulas");
        material.setId("material");

        curso.getItems().addAll("Java básico", "Java avançado", "Banco de dados");
        curso.setValue("Java básico");

        RadioButton manha = new RadioButton("Manhã");
        RadioButton tarde = new RadioButton("Tarde");
        RadioButton noite = new RadioButton("Noite");
        noite.setId("noite");
        manha.setToggleGroup(turno);
        tarde.setToggleGroup(turno);
        noite.setToggleGroup(turno);
        manha.setSelected(true);

        Button inscrever = new Button("Inscrever");
        inscrever.setOnAction(e -> inscrever());

        GridPane grade = new GridPane(10, 10);
        grade.setPadding(new Insets(20));
        grade.addRow(0, new Label("Nome:"), nome);
        grade.addRow(1, new Label("Nascimento:"), nascimento);
        grade.addRow(2, new Label("Curso:"), curso);
        grade.addRow(3, new Label("Turno:"), new HBox(15, manha, tarde, noite));
        grade.addRow(4, new Label("Aulas por semana:"), aulas);
        grade.add(material, 1, 5);
        grade.add(inscrever, 1, 6);
        grade.add(resumo, 0, 7, 2, 1);

        palco.setScene(new Scene(grade, 440, 380));
        palco.setTitle("Inscrição");
        palco.show();
    }

    private void inscrever() {
        if (nome.getText().isBlank() || nascimento.getValue() == null) {
            resumo.setText("Preencha o nome e a data de nascimento.");
            return;
        }
        RadioButton escolhido = (RadioButton) turno.getSelectedToggle();
        int idade = Period.between(nascimento.getValue(), LocalDate.of(2026, 3, 1)).getYears();
        resumo.setText("""
                %s, %d anos
                %s, turno da %s, %d aula(s) por semana
                Material impresso: %s
                Nascimento: %s""".formatted(
                nome.getText().strip(), idade,
                curso.getValue(), escolhido.getText().toLowerCase(), aulas.getValue(),
                material.isSelected() ? "sim" : "não",
                nascimento.getValue().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));
    }

    static void main() {
        launch();
    }
}
