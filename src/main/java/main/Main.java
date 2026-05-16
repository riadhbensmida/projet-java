package main;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        // This is a workaround for the "JavaFX runtime components are missing" error.
        // By calling launch from a class that does NOT extend Application, 
        // JavaFX is loaded correctly from the classpath.
        Application.launch(App.class, args);
    }
}
