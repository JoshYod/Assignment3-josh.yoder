package edu.bsu.cs;

public class SillyMethods {

    public boolean didGuess42(int guess){
        if(guess == 42){
            return true;
        }//end if
        else{
            return false;
        }//end else
    }//end didGuess42

    public String countTo(int count){
        String result = "";
        for(int i = 0; i <= count; i++){
            result = result + i;
            if(i != count){
                result = result + " ";
            }//end if
        }//end for
        return result;
    }//end countTo

}//end class
