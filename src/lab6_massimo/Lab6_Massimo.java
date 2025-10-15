package lab6_massimo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 *
 * @author 2369824
 */
public class Lab6_Massimo extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        // Constants for the scene size
        final double SCENE_WIDTH = 520.0;
        final double SCENE_HEIGHT = 520.0;

        // Constants for each square's XY coordinates
        final int X1 = 10, Y1 = 10; // Square #1
        final int X2 = 60, Y2 = 60; // Square #1
        final int X3 = 110, Y3 = 110; // Square #3

        // Constants for each square's width and height
        final int WIDTH1 = 500, HEIGHT1 = 500; // Square #1
        final int WIDTH2 = 400, HEIGHT2 = 400; // Square #2
        final int WIDTH3 = 300, HEIGHT3 = 300; // Square #3

        // Constants for the circle's geometry
        final int CENTER_X = 260, CENTER_Y = 260, RADIUS = 150;
        Rectangle square1 = new Rectangle();
        square1.setX(X1);
        square1.setY(Y1);
        square1.setWidth(WIDTH1);
        square1.setHeight(HEIGHT1);
        square1.setStroke(Color.BLACK);
        square1.setFill(null);

        Rectangle square2 = new Rectangle();
        square2.setX(X2);
        square2.setY(Y2);
        square2.setWidth(WIDTH2);
        square2.setHeight(HEIGHT2);
        square2.setStroke(Color.BLACK);
        square2.setFill(null);

        Rectangle square3 = new Rectangle();
        square3.setX(X3);
        square3.setY(Y3);
        square3.setWidth(WIDTH3);
        square3.setHeight(HEIGHT3);
        square3.setStroke(Color.BLACK);
        square3.setFill(null);

        Line line1 = new Line(X1, Y1, X3, Y3);
        Line line2 = new Line(X1 + WIDTH1, Y1, X3 + WIDTH3, Y3);
        Line line3 = new Line(10, 510, 110, 410);
        Line line4 = new Line(510, 510, 410, 410);
        Circle circle = new Circle();
        circle.setCenterX(CENTER_X);
        circle.setCenterY(CENTER_Y);
        circle.setRadius(RADIUS);
        Pane root = new Pane(square1, square2, square3, line1, line2, line3, line4, circle);

        Scene scene = new Scene(root, 520, 520);
        stage.setScene(scene);
        stage.show();
    }

}
