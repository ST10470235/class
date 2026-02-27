import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Prompt the user
        String dStr = JOptionPane.showInputDialog(null, "Enter diameter:");
        
        // Declare variables
        double d = Double.parseDouble(dStr);
        double area, perimeter, radius;
        double pi = Math.PI;

        // Perform calculations
        radius = d/2;
        area = pi * radius * radius;
        perimeter = 2 * pi * radius;
        
        // Wrap output in HTML
        var output = 
        "<html>" +
            "<h3>" + "Area: " + String.valueOf(Math.round(area * 100.0) / 100.0) + "</h3>" +
            "<h3>" + "Perimeter: " + String.valueOf(Math.round(perimeter * 100.0) / 100.0) + "</h3>" +
        "</html>";

        // Print final output
        JOptionPane.showMessageDialog(null, output);
    }
}