package com.shasma;

import java.util.Scanner;

// Step 1: Define common interfaces
interface Button {
    void paint();
}

interface Checkbox {
    void check();
}

// Step 2: Light theme button and checkbox
class LightButton implements Button {
    public void paint() {
        System.out.println("Painting Light Button");
    }
}

class LightCheckbox implements Checkbox {
    public void check() {
        System.out.println("Checking Light Checkbox");
    }
}

// Step 3: Dark theme button and checkbox
class DarkButton implements Button {
    public void paint() {
        System.out.println("Painting Dark Button");
    }
}

class DarkCheckbox implements Checkbox {
    public void check() {
        System.out.println("Checking Dark Checkbox");
    }
}

// Step 4: Abstract factory interface
interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

// Step 5: Concrete factories
class LightThemeFactory implements UIFactory {
    public Button createButton() {
        return new LightButton();
    }
    public Checkbox createCheckbox() {
        return new LightCheckbox();
    }
}

class DarkThemeFactory implements UIFactory {
    public Button createButton() {
        return new DarkButton();
    }
    public Checkbox createCheckbox() {
        return new DarkCheckbox();
    }
}

// Step 6: Main class to test
public class AbstractFactoryDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter theme (light/dark): ");
        String theme = sc.nextLine();
        sc.close();

        UIFactory factory;

        if (theme.equalsIgnoreCase("light")) {
            factory = new LightThemeFactory();
        } else {
            factory = new DarkThemeFactory();
        }

        // Create UI elements
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();

        // Use them
        button.paint();
        checkbox.check();
    }
}
