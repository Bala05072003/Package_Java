package org.example;

import java.awt.*;
import java.awt.event.*;

/**
 * Main GUI window for the Computer Number Lab application.
 *
 * <p>Displays input fields, operation buttons, and a result history area.
 */
@ProjectInfo(author = " 25MX102", version = "1.0")
public class CalculatorFrame extends Frame implements ActionListener {

    // UI labels and fields for input and output
    Label title, l1, l2, infoLabel, result;
    TextField t1, t2;
    TextArea area;

    // Operation buttons
    Button add, sub, mul, div, binary, comp, clear;

    // History manager stores recent output strings
    HistoryManager hm = new HistoryManager();

    /**
     * Creates the calculator frame and initializes the complete user interface.
     */
    CalculatorFrame() {

        setTitle("Computer Number Lab");
        setSize(650, 500);
        setLayout(null);
        setBackground(Color.darkGray);

        title = new Label("Computer Number Lab");
        title.setBounds(220, 40, 250, 30);
        title.setForeground(Color.orange);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        infoLabel = new Label();
        infoLabel.setBounds(220, 70, 250, 20);
        infoLabel.setForeground(Color.white);

        Class<?> obj = this.getClass();
        if (obj.isAnnotationPresent(ProjectInfo.class)) {
            ProjectInfo info = obj.getAnnotation(ProjectInfo.class);
            infoLabel.setText("Author:" + info.author() + " | v" + info.version());
        }

        l1 = new Label("Number 1:");
        l1.setBounds(70, 100, 100, 30);
        l1.setForeground(Color.white);

        l2 = new Label("Number 2:");
        l2.setBounds(70, 150, 100, 30);
        l2.setForeground(Color.white);

        t1 = new TextField();
        t1.setBounds(180, 100, 150, 30);

        t2 = new TextField();
        t2.setBounds(180, 150, 150, 30);

        area = new TextArea();
        area.setBounds(70, 250, 500, 180);

        add = new Button("ADD");
        sub = new Button("SUB");
        mul = new Button("MUL");
        div = new Button("DIV");
        binary = new Button("BINARY");
        comp = new Button("2's COMP");
        clear = new Button("CLEAR");

        add.setBounds(380, 100, 80, 30);
        sub.setBounds(470, 100, 80, 30);
        mul.setBounds(380, 140, 80, 30);
        div.setBounds(470, 140, 80, 30);
        binary.setBounds(380, 180, 80, 30);
        comp.setBounds(470, 180, 80, 30);
        clear.setBounds(425, 220, 80, 30);

        add(title);
        add(infoLabel);
        add(l1);
        add(l2);
        add(t1);
        add(t2);
        add(area);

        add(add);
        add(sub);
        add(mul);
        add(div);
        add(binary);
        add(comp);
        add(clear);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        binary.addActionListener(this);
        comp.addActionListener(this);
        clear.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    /**
     * Handles button clicks from the calculator UI.
     *
     * <p>Performs the selected operation, updates the history, and saves results to disk.
     * Only the binary and 2's complement operations require the first input field.
     * Arithmetic operations require both input values.
     *
     * @param e the action event triggered by a button click
     */
    public void actionPerformed(ActionEvent e) {

        try {

            String output = "";

            // Binary operation uses only the first number.
            if (e.getSource() == binary) {

                int a = Integer.parseInt(t1.getText());

                output = "Binary of " + a + " = " + NumberService.binary(a);
            }

            // Two's complement operation uses only the first number.
            else if (e.getSource() == comp) {

                int a = Integer.parseInt(t1.getText());

                output = "2's Complement of " + a + " = " + NumberService.twosComplement(a);
            }

            // Clear button resets UI and clears saved output.
            else if (e.getSource() == clear) {

                area.setText("");
                t1.setText("");
                t2.setText("");

                hm.clearHistory();
                FileService.clearFile();

                return;
            }

            // Arithmetic operations require both input values.
            else {

                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());

                if (e.getSource() == add)
                    output = "ADD = " + NumberService.calculate(a, b, Operation.ADD);
                else if (e.getSource() == sub)
                    output = "SUB = " + NumberService.calculate(a, b, Operation.SUBTRACT);
                else if (e.getSource() == mul)
                    output = "MUL = " + NumberService.calculate(a, b, Operation.MULTIPLY);
                else if (e.getSource() == div)
                    output = "DIV = " + NumberService.calculate(a, b, Operation.DIVIDE);
            }

            hm.add(output);
            area.setText(hm.getAll());
            FileService.save(output);

        } catch (NumberFormatException ex) {
            area.setText("Please enter valid number(s).");
        } catch (ArithmeticException ex) {
            area.setText("Cannot divide by zero.");
        } catch (Exception ex) {
            area.setText("Unexpected Error.");
        }
    }
}