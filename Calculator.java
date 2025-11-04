import java.awt.*;
import java.awt.event.*;

public class Calculator extends Frame implements ActionListener, WindowListener {
    TextField display;
    Label display1;
    Button btn;
    Button b0,b1,b2,b3,b4,b5,b6,b7,b8,b9,add,multiply,sub,div,clear,equal;

    Calculator(){
        display1 = new Label("Calculator");
        display1.setBounds(50, 50, 300, 30);
        display1.setFont(new Font("Arial", Font.BOLD, 20));

        display = new TextField("0");
        display.setBounds(50, 100, 300, 30);

        // Row 1
        b7 = new Button("7");
        b7.setBounds(50, 150, 80, 60);
        b7.addActionListener(this);

        b8 = new Button("8");
        b8.setBounds(140, 150, 80, 60);
        b8.addActionListener(this);

        b9 = new Button("9");
        b9.setBounds(230, 150, 80, 60);
        b9.addActionListener(this);

        div = new Button("/");
        div.setBounds(320, 150, 80, 60);
        div.addActionListener(this);

        // Row 2
        b4 = new Button("4");
        b4.setBounds(50, 220, 80, 60);
        b4.addActionListener(this);

        b5 = new Button("5");
        b5.setBounds(140, 220, 80, 60);
        b5.addActionListener(this);

        b6 = new Button("6");
        b6.setBounds(230, 220, 80, 60);
        b6.addActionListener(this);

        multiply = new Button("*");
        multiply.setBounds(320, 220, 80, 60);
        multiply.addActionListener(this);

        // Row 3
        b1 = new Button("1");
        b1.setBounds(50, 290, 80, 60);
        b1.addActionListener(this);

        b2 = new Button("2");
        b2.setBounds(140, 290, 80, 60);
        b2.addActionListener(this);

        b3 = new Button("3");
        b3.setBounds(230, 290, 80, 60);
        b3.addActionListener(this);

        sub = new Button("-");
        sub.setBounds(320, 290, 80, 60);
        sub.addActionListener(this);

        // Row 4
        b0 = new Button("0");
        b0.setBounds(50, 360, 80, 60);
        b0.addActionListener(this);

        clear = new Button("C");
        clear.setBounds(140, 360, 80, 60);
        clear.addActionListener(this);

        equal = new Button("=");
        equal.setBounds(230, 360, 80, 60);
        equal.addActionListener(this);

        add = new Button("+");
        add.setBounds(320, 360, 80, 60);
        add.addActionListener(this);

        // Add components
        add(display1);
        add(display);
        add(b0); add(b1); add(b2); add(b3); add(b4); add(b5); add(b6); add(b7); add(b8); add(b9);
        add(add); add(sub); add(multiply); add(div); add(clear); add(equal);

        // Styling
        setSize(450, 500);
        setTitle("Calculator");
        Font btnFont = new Font("Courier New", Font.BOLD, 18);

        for (Button b : new Button[]{b0,b1,b2,b3,b4,b5,b6,b7,b8,b9,add,sub,multiply,div,clear,equal}) {
            b.setBackground(Color.MAGENTA);
            b.setFont(btnFont);
        }
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
      

        setLayout(null);
        setBackground(Color.LIGHT_GRAY);
        setVisible(true);
    }
    

    public void actionPerformed(ActionEvent e) {
        String expression = display.getText();
        if (expression.equals("0")) expression = "";

        if (e.getSource() == b0) expression += "0";
        if (e.getSource() == b1) expression += "1";
        if (e.getSource() == b2) expression += "2";
        if (e.getSource() == b3) expression += "3";
        if (e.getSource() == b4) expression += "4";
        if (e.getSource() == b5) expression += "5";
        if (e.getSource() == b6) expression += "6";
        if (e.getSource() == b7) expression += "7";
        if (e.getSource() == b8) expression += "8";
        if (e.getSource() == b9) expression += "9";
        if (e.getSource() == add) expression += "+";
        if (e.getSource() == sub) expression += "-";
        if (e.getSource() == multiply) expression += "*";
        if (e.getSource() == div) expression += "/";

        display.setText(expression);

        if (e.getSource() == clear) {
            display.setText("0");
        }

        if (e.getSource() == equal) {
            try {
                int a, b, i;
                char operator = '0';
                String Tempa = "", Tempb = "";

                for (i = 0; i < expression.length(); i++) {
                    if (Character.isDigit(expression.charAt(i))) {
                        Tempa += expression.charAt(i);
                    } else {
                        operator = expression.charAt(i);
                        break;
                    }
                }

                Tempb = expression.substring(i + 1);
                a = Integer.parseInt(Tempa);
                b = Integer.parseInt(Tempb);
                int result = 0;

                switch (operator) {
                    case '+': result = a + b; break;
                    case '-': result = a - b; break;
                    case '*': result = a * b; break;
                    case '/': 
                        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
                        result = a / b; 
                        break;
                    default:
                        throw new Exception("Invalid Syntax");
                }

                display.setText(String.valueOf(result));
            } 
            
            
            catch (Exception ex) {
                display.setText("Invalid Syntax");
            }
            finally {
                System.out.println("Evaluation completed for: " + expression);
            }
        }
    }
     


    public static void main(String[] args) {
        new Calculator();
    }
    public void windowOpened(WindowEvent e) {}
    public void windowClosing(WindowEvent e) {}
    public void windowClosed(WindowEvent e) {}
    public void windowIconified(WindowEvent e) {}
    public void windowDeiconified(WindowEvent e) {}
    public void windowActivated(WindowEvent e) {}
    public void windowDeactivated(WindowEvent e) {}   
}
