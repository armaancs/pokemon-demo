//Title of program:
//Created By: 
//Last Modified: 29/05/2023
//A brief description
import hsa.Console;
import java.awt.*;
import java.util.*;
import java.io.*;

public class PokemonClass
{
  private Image image;
  private int index;
  private int hp;
  private String name;
  private String move1;
  private int damage1;
  private String move1Type;
  private String move2;
  private int damage2;
  private String move2Type;
  private String move3;
  private int damage3;
  private String move3Type;
  private String move4;
  private int damage4;
  private String move4Type;
  private String pokemonType;

  public PokemonClass(Image pokemonImage ,int indexPosition,String pokemon, String type, int health, String firstMove, String firstMoveType, int  dmg1, String secondMove, String secondMoveType, int dmg2, String thirdMove, String thirdMoveType, int dmg3)
  {
   image = pokemonImage;
    
   index = indexPosition;
   hp = health;
   pokemonType = type;
   name = pokemon;
   
   move1 = firstMove;
   move2 = secondMove;
   move3 = thirdMove;
   
   move1Type = firstMoveType;
   move2Type = secondMoveType;
   move3Type = thirdMoveType;
   
   damage1 = dmg1;
   damage2 = dmg2;
   damage3 = dmg3;
  }
  
  public Image getImage()
  {
   return image; 
  }
  
  public int getIndexPosition()
  {
   return index; 
  }
  
  public String getName()
  {
   return name; 
  }
  
  public int getHealth()
  {
    return hp;
  }
  
  public String getPokemonType()
  {
    return pokemonType;
  }
  
  public String getMove1()
  {
    return move1;
  }
  
  public String getMove2()
  {
   return move2;
  }
  
  public String getMove3()
  {
   return move3; 
  }
  
  public String getMove1Type()
  {
   return move1Type; 
  }
  
  public String getMove2Type()
  {
   return move2Type; 
  }
  
  public String getMove3Type()
  {
   return move3Type; 
  }
  
  public int getDMG1()
  {
    return damage1;
  }
  
  public int getDMG2()
  {
    return damage2;
  }
   
  public int getDMG3()
  {
    return damage3;
  }
  
  
  
}//ssalc