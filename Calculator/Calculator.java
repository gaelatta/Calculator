package Calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

//Calculator
public class Calculator implements ActionListener{//use actionlistener to define what should be done when a user performs an action

    JFrame frame;//works like the main window where components like labels, buttons, textfields are added to create a GUI.
    JTextField textfield;//a text component that allows the editing of a single line text
    JButton[] numButtons=new JButton[10];// holds all of a numbered buttons(0-9)for calc
    JButton[] functionButtons=new JButton[9];//hold all of our funtion buttons e.g +,-,/,*,.,clear,=,del
    JButton addButton, subButton, divButton, mulButton, decButton, clrButton, eqButton, delButton, negButton;//name of functionButtons
    JPanel panel;//It provides space in which an application can attach any other component

    Font font=new Font("Ariel",Font.BOLD, 30);//font type for characters
    double num1=0, num2=0, result=0;//initializing values to 0
    char operator;//to hold the multiple, divide, add,subtract operators


    Calculator(){//Constructor
        //instantiating the Jframe
        frame=new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//to hide the Jframe when the user closes the window
        frame.setSize(400,510);//size of frame
        frame.setLayout(null);//to set the layout of the container e.g grid 

        //instantiating the Jtextfield
        textfield=new JTextField();
        textfield.setBounds(20, 30, 355, 50);//where the text is going to be
        textfield.setFont(font);
        textfield.setEditable(false);//can edit the text field but can press a button in order to type

        //instantiating buttons
        //creating the buttons
        addButton=new JButton("+");
        subButton=new JButton("-");
        divButton=new JButton("/");
        mulButton=new JButton("*");
        decButton=new JButton(".");
        eqButton=new JButton("=");
        clrButton=new JButton("CLR");
        delButton=new JButton("DEL");
        negButton=new JButton("(-)");

        //since function buttons is in a an array were declaring the positions
        functionButtons[0]=addButton;
        functionButtons[1]=subButton;
        functionButtons[2]=divButton;
        functionButtons[3]=mulButton;
        functionButtons[4]=decButton;
        functionButtons[5]=eqButton;
        functionButtons[6]=clrButton;
        functionButtons[7]=delButton;
        functionButtons[8]=negButton;

        //using for loop so that we can edit the function buttons so we don't edit each button(too much work/time)
        for(int i=0; i<9; i++){
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(font);
            functionButtons[i].setFocusable(false);//can be outline around button we don't want that

        }

        //for loop for the number buttons no need to edit each one of them
        for(int j=0; j<10; j++){
            numButtons[j]=new JButton(String.valueOf(j));//instantitating the num buttons
            numButtons[j].addActionListener(this);
            numButtons[j].setFont(font);
            numButtons[j].setFocusable(false);
        }

        //setting bounds for our del, clr, neg buttons cause it will be on our frame
        //panel is different from the frame
        delButton.setBounds(20,425, 100,50);
        clrButton.setBounds(150,425,100,50);
        negButton.setBounds(290,425,80,50);

        //creating panel to hold our numButtons and functionButtons
        panel=new JPanel();//instantitating panel
        panel.setBounds(20,100,350,320);
        //panel.setBackground(Color.gray); //wanted to see panel for arrangements
        panel.setLayout(new GridLayout(4,4,10,10));//so there is a grid layout for the buttons

        //adding our buttons to the panel
        panel.add(numButtons[7]);
        panel.add(numButtons[8]);
        panel.add(numButtons[9]);
        panel.add(divButton);

        panel.add(numButtons[4]);
        panel.add(numButtons[5]);
        panel.add(numButtons[6]);
        panel.add(mulButton);

        panel.add(numButtons[3]);
        panel.add(numButtons[2]);
        panel.add(numButtons[1]);
        panel.add(subButton);

        panel.add(decButton);
        panel.add(numButtons[0]);
        panel.add(addButton);
        panel.add(eqButton);
        
        frame.add(textfield);//add the textfield to the frame
        frame.add(delButton);
        frame.add(clrButton);
        frame.add(negButton);
        frame.add(panel);
        frame.setVisible(true);

      
    }
    public static void main(String[] args){
        Calculator calc=new Calculator();

    }

    @Override
    public void actionPerformed(ActionEvent e) {//linked to actionlistener
        //adding functionality to our buttons
        for(int i=0; i<10; i++){
            if(e.getSource()==numButtons[i]){//get source return the object on which the event occured
                textfield.setText(textfield.getText().concat(String.valueOf(i)));//to get the text of the buttons onto the text field
            }
        }
        //getting our function buttons
        if(e.getSource()==decButton){
            textfield.setText(textfield.getText().concat("."));//get text from buttons and set it into the text field
        }
        if(e.getSource()==addButton){
            num1=Double.parseDouble(textfield.getText());//double.parsedouble returns a new double value that is initialized to the value corresponding to defined String
            operator='+';
            textfield.setText("");
        }
        if(e.getSource()==subButton){
            num1=Double.parseDouble(textfield.getText());
            operator='-';
            textfield.setText("");
        }
        if(e.getSource()==mulButton){
            num1=Double.parseDouble(textfield.getText());
            operator='*';
            textfield.setText("");
        }
        if(e.getSource()==divButton){
            num1=Double.parseDouble(textfield.getText());
            operator='/';
            textfield.setText("");
        }
        //to get an answer using a switch case to dtermine what mathematical operation we're going to do 
        if(e.getSource()==eqButton){
            num2=Double.parseDouble(textfield.getText());
            
            //switch case will be easier to use than if then statements
            switch(operator){
                case '+':
                    result=num1 + num2;
                    break;
                case '-':
                    result=num1-num2;
                    break;
                case '*':
                    result=num1*num2;
                    break;
                case '/':
                    result=num1/num2;
                    break;
            }
            textfield.setText(String.valueOf(result));
            num1=result;//so that we can continue calculating if we want to use the same num as our result
        }

        //clear button
        if(e.getSource()==clrButton){
            textfield.setText("");
        }

        //delete button
        //deletes the strig one by one
       if(e.getSource()==delButton){
            String delstring=textfield.getText();
            textfield.setText("");
            for(int i=0; i<delstring.length()-1; i++){
                textfield.setText(textfield.getText()+delstring.charAt(i));//charAt returns a char value at the given index number.
            }
        }
        if(e.getSource()==negButton){
            double x=Double.parseDouble(textfield.getText());
            x*=-1;//to make the value negative
            textfield.setText(String.valueOf(x));
        }
        
    }
}
    

