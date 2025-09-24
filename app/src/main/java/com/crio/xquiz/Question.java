package com.crio.xquiz;
import java.util.*;

public class Question{
    //TODO: Define the variable to store the question text
    private String QuestionText;
    //TODO: Define the variable to store the answer text
    private String AnswerText;
    //TODO: Define the variable to store the list of text choices
    private List <String> Choices; 

    // TODO: Create the Question class constructor 
    public Question(String questionText, List <String> choices,String answer){
        if(questionText == null || questionText.isEmpty()){
                System.out.println("Question text cannot be null or empty!");
        }
        else if(choices==null || choices.isEmpty()){
                System.out.println("Choices cannot be null or empty!");
        }
        else if(answer==null || answer.isEmpty()){
                System.out.println("Answer cannot be null or empty!");
        }
        else if(!choices.contains(answer)){
                System.out.println("Answer is not present among the choices!");
        }
        else{
                this.QuestionText = questionText;
                this.AnswerText = answer;
                this.Choices = choices;
        }
    }
    // use the  signature :  public Question(String questionText, List<String> choices, String answer)
    // Include the following validations

        // Validate: If QuestionText is  null or empty
                // Print "Question text cannot be null or empty!"
        // Else If List of Choices is null or EmptyList,
                //  print “Choices cannot be null or empty!”
        // Else If answer is  null or Empty
                // print “Answer cannot be null or empty!”
        // Else If answer is not one of the choices in the List of choices by iterating over the list
                // print “Answer is not present among the choices!”
        // Else
                // initialise all the defined variables using `this` keyword
            
                
    // Note: The print statements should match exactly with the one specified above, since we have test cases designed on this
    // If the print statements do not match then the tests might fail, so be cautious
    public String getAnswer(){
        return AnswerText;
    }
    public String getQuestionText(){
        return QuestionText;
    }
    public List <String> getChoices(){
        return Choices;
    }
   
    //TODO: Create the getter method : public String getAnswer(), which returns the answer

    //TODO: Create the getter method : public String getQuestionText(), which returns the questionText

    //TODO: Create the getter method : public List<String> getChoices(), which returns the choices
    public boolean checkAnswer(String answer){
        if(AnswerText.equals(answer)){
                return true;
        }
        else {
                return false;
        }
    }


    //TODO: Create the method checkAnswer() with signature: public boolean checkAnswer(String answer)
        // Validate: If answer provided in the input matches the existing answer for the given question, then return True
        // Else:  return False.




public void display(){
    System.out.println(getQuestionText());
    for(int i = 0; i < Choices.size(); i++){
        int choiceNumber = i + 1;
        System.out.println(choiceNumber + ":" + Choices.get(i));
    }
}

}

