//Title of program:
//Created By: 
//Last Modified: 29/05/2023
//A brief description
import hsa.Console;
import java.awt.*;
import java.util.*;
import java.io.*;

public class Trainer
{
  private String name;
  private int [] pokemonTeam;
  private String gender;
  
  
public Trainer(String trainerName, int [] team, String trainerGender)
  {
    name = trainerName;
    pokemonTeam = team;
    gender = trainerGender;
  }

public String getTrainerName()
{
 return name;
}

public int [] getTrainerTeam()
{
 return pokemonTeam;
}

public String getTrainerGender()
{
  return gender;
}

public void changeName(String trainerName)
{
  name = trainerName;
}

public void changeGender(String trainerGender)
{
 gender = trainerGender; 
}

public void addPokemon (int[] team)
{
  pokemonTeam = team;
}



  
}//ssalc