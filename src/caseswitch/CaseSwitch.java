/* Contributor 21/09/20 simply case-switch 
 we use a case switch when ever we have to do complicated
if's. 
there are 2 things 2 check
1. a case switch will only work all the questions are asked on the same variable
2.  it will not work for ranges
Template:

switch (variable that is in the questions)
{
case<<what are you comparing the variable too>> :All the code if this case is
                                                                   correct
                                                                    break;
case<<what are you comparing the variable too>> :All the code if this case is
                                                                    correct
                                                                    break;
case<<what are you comparing the variable too>> :All the code if this case is
                                                                    correct
                                                                    break;
case<<what are you comparing the variable too>> :All the code if this case is
                                                                    correct
                                                                    break;
default : coding 

Eg:

if a student takes IT they get caramel cupcake, if a student does CAT they get a 
get a vanilla, if they take design they get a chocolate cupcakeotherwise they
get no cupcake.

(O)(P)(I) - input subject








}





 */
package caseswitch;
import javax.swing.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Contributor
 */
public class CaseSwitch {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 
        String subject = "";
        subject = JOptionPane.showInputDialog("Please enter subject taken");
        switch (subject) {
            case "IT": System.out.println(); break;
            default: break;
        }
    }
}
