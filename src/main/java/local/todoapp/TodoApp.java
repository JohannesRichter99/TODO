package local.todoapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TodoApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Meine To-Do Anwendung");

        VBox textEingaben = new VBox();
        TextField title = new TextField();
        DatePicker deathline = new DatePicker();
        TextField prio = new TextField();
        Label title1 = new Label("Titel: ");
        Label deathLine2 = new Label("Deathline: ");
        Label prio2 = new Label("Priorität: ");
        Button accept = new Button("Task erstellen");

        title.setPrefWidth(400);
        title.setFont(new Font("Arial", 20));
        deathline.setPrefWidth(400);

        prio.setPrefWidth(400);
        prio.setFont(new Font("Arial", 20));
        TextArea output = new TextArea();
        output.setWrapText(true);
        output.setFont(new Font("Arial", 20));
        StringBuilder output1 = new StringBuilder();
        accept.setOnAction(e->{
            Task task = new Task();
            task.setTitle(title.getText());
            task.setErledigt(false);
            task.setPrioritaet(Prioritaet.WICHTIG);
            task.setDeathLine(deathline.getValue());
            output1.append(task.taskAusgeben() );
            output.setText(output1.toString());
            title.clear();;

            prio.clear();

        });

        textEingaben.getChildren().addAll(title1,title,deathLine2,deathline,prio2,prio,accept);




        HBox hBox = new HBox();
        hBox.getChildren().addAll(textEingaben,output);

        Scene scene = new Scene(hBox, 1000, 1000);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }


}
