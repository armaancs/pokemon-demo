//Title of program:
//Created By: 
//Last Modified: 29/05/2023
//A brief description
import hsa.Console;
import java.awt.*;
import java.util.*;
import java.io.*;
import javax.imageio.*;




public class Pokemon
{
  //class
  static Console c;
  
  public static void main(String[] args) throws IOException
  {
    //main
    
    c = new Console();
    
    //Variable Declariation
    int consoleWidth = c.getWidth();      //width of console is 640
    int consoleHeight = c.getHeight();    //height of console is 500
    
    int currentX = 320;                   //Current X-coordinate of player character
    int currentY = 230;                   //Current Y-coordiante of player character
    int room = 0;                         // 0 = Main room, 1 = Pick your starter room, 2 = Battle Room
    
    String interact = "";                 //Interact with player character and NPCs
    String cont = "";                     //any key press plus space continues the code
    boolean contin = false;               //used for data validation in genderChecking
    
    int team = 0;                         //current number of pokemon tea members in your party
    int pick = 0;                         //Picks pokemon in professor Oak method
                    
    int wins = 0;                         // If you win from battle NPC you gain a win
    int totalMatches = 0;                 // Total Matches played with battle NPC
    boolean restartGame = true;           // Restarts game
    
    
    int[] pokemonTeam = new int[3];                                   //Pokemon Team of Trainer/User is stored in here, specifically index values of the pokemon in the PokemonClass array
    Trainer trainer = new Trainer("Abduallah", pokemonTeam,"Female"); //Trainer class keeps generic information on Trainer: Name, Pokemon Team, and Gender
    String trainerName = "";                                          //name of trainer
    String gender = "";                                               //gender of trainer
    
    Font fontText = new Font("Arial", Font.PLAIN, 20);                //Font used in Starting screen with professorOak speech
    
    //Image declaration
    //NPCS, Pokedex(States all pokemon in the current world), and others
    Image professorOak = ImageIO.read(new File("ProfessorOak.jpg"));
    Image trainerGender = ImageIO.read(new File("TrainersGender.png"));
    Image professorOakSprite = ImageIO.read(new File("ProfessorOakSprite.png"));
    Image titlePage = ImageIO.read(new File("TitlePage.gif"));
    Image pokedex = ImageIO.read(new File("Pokemons.png"));
   
    //All pokemon images
    Image charizard = ImageIO.read(new File("Charizard.png"));
    Image gyarados = ImageIO.read(new File("Gyarados.png"));
    Image scizor = ImageIO.read(new File("Scizor.png"));
    Image moltres = ImageIO.read(new File("Moltres.png"));
    Image lugia = ImageIO.read(new File("Lugia.png"));
    Image sceptile = ImageIO.read(new File("Sceptile.png"));
    Image embroar = ImageIO.read(new File("Embroar.png"));
    Image milotic = ImageIO.read(new File("Milotic.png"));
    Image celebi = ImageIO.read(new File("Celebi.png"));
 
    //Ai battler
    Image boyA = ImageIO.read(new File("boyA.png"));
    Image jBurns = ImageIO.read(new File("JBurns.jpg"));
    
    
    
    //******************************************************************************************************************************************************************* 
    //All of the pokemons in the game
    PokemonClass[] pokemons = new PokemonClass[12];
    
    //Declaring all the pokemons (W = water type, F = Fire type, G = grass type, N = normal type)(20 - 23 = max amounts of damage one attack can do)
    pokemons[0] = new PokemonClass(charizard,0,"Charizard", "F", 86, "Scratch", "N", 10, "Flamethrower", "F", 18, "Leer", "N", 0);
    pokemons[1] = new PokemonClass(gyarados,1,"Gyarados", "W", 90, "Tackle", "N", 10, "Hydro pump", "W", 17, "Splash", "W", 0);
    pokemons[2] = new PokemonClass(scizor,2,"Scizor", "G", 84, "Furious Swipe", "N", 9, "Steel Claw", "N", 13, "Leaf Storm", "G", 19);
    pokemons[3] = new PokemonClass(moltres,3,"Moltres", "F", 100, "Aerial Ace", "N", 15, "Fire Bird", "F", 15, "Fire Reincarnation","F", 20); 
    pokemons[4] = new PokemonClass(lugia,4,"Lugia", "W", 100, "Air Swoop", "N", 13, "Tidal Wave","W", 22, "Swim away", "W", 0);
    pokemons[5] = new PokemonClass(sceptile,5,"Sceptile", "G", 81, "Fury Swipe", "N", 20, "Razor Vines", "G", 19, "Thorn explosion", "G", 18);
    pokemons[6] = new PokemonClass(embroar,6,"Embroar", "F", 92, "Close Combat", "N", 15, "Flame Typhoon", "F", 15, "Piggy wanna go sleepy", "N", 0);
    pokemons[7] = new PokemonClass(milotic,7,"Milotic", "W", 83, "Pounce", "N", 10, "Hydro Beam", "W", 20, "Water shotgun", "W", 14);
    pokemons[8] = new PokemonClass(celebi,8,"Celebi", "G", 100, "Cuddle", "N", 7, "Grass Monster", "G", 23, "Grass grenade", "G", 15);
    //*******************************************************************************************************************************************************************
    //Intro
    while(true)
    {
    consoleWidth = c.getWidth();      //width of console is 640
    consoleHeight = c.getHeight();    //height of console is 500
    
    currentX = 320;                   //Set X position of player character
    currentY = 230;                   //Set Y position of player character
    room = 0;                         // 0 = Main room, 1 = Pick your starter room, 2 = Battle Room
    
    interact = "";
    cont = "";                         //any key press plus space continues the code
    contin = false;
    
    team = 0;
    pick = 0;
    
    wins = 0;
    totalMatches = 0;
    restartGame = true;
    
    //Intro page
    c.setColor(Color.blue);
    c.fillRect(0,0,650,650);
    c.drawImage(titlePage,consoleWidth/2-150,consoleHeight/2-150,null);
    c.setColor(Color.red);
    c.println("Press any key to continue...");
    c.setColor(Color.black);
    cont = c.readString();
    c.clear();
    
    
    //Starting intro said by professorOak
    c.drawImage(professorOak,70,75,null);
    c.println("Press any key to continue...");
    cont = c.readString();
    c.clear();
    
    c.setFont(fontText);
    c.drawImage(professorOak,70,75,null);
    c.setColor(Color.white);
    c.fillRect(70,360,510,100);
    c.setColor(Color.black);
    c.drawRect(70,360,510,100);
    c.drawString("What is your name?",100,400);
    trainerName = c.readString();
    trainer.changeName(trainerName);
    c.println("Trainer Name: " + trainer.getTrainerName());
    c.println("Press any key to continue...");
    cont = c.readString();
    c.clear();
    
    c.setFont(fontText);
    c.drawImage(professorOak,70,75,null);
    c.drawImage(trainerGender, 155,75,null);
    c.setColor(Color.white);
    c.fillRect(70,360,510,100);
    c.setColor(Color.black);
    c.drawRect(70,360,510,100);
    
    //Gender Checking
    //Data validation: Makes sure F and M are pressed
    c.drawString("What is your gender? (F = Female or M = Male)",100,400);
    while(contin == false)
    {
    gender = c.readString();
    
    if(gender.equalsIgnoreCase("F"))
    {
      trainer.changeGender(gender);
      
      contin = true;
    }
    else if(gender.equalsIgnoreCase("M"))
    {
      trainer.changeGender(gender);
      
      contin = true;
    }
    else
    {
     c.println("Invalid Input, try again"); 
    }
    }
    c.println(trainer.getTrainerGender());
    c.println("Press any key to continue...");
    cont = c.readString();
    c.clear();
    
    c.setFont(fontText);
    c.drawImage(professorOak,70,75,null);
    c.setColor(Color.white);
    c.fillRect(70,360,510,100);
    c.setColor(Color.black);
    c.drawRect(70,360,510,100);
    c.drawString("When you enter the world, find me",90,400);
    c.drawString("and I'll give you something special! :)",90,425);
    
    c.println("Press any key to continue...");
    cont = c.readString();
    c.clear();
    
    
   
    
    //******************************************************************************************************************************************************************
    //Inf Loop - Main Game
    while(restartGame == true)
    {
     c.println("( " + currentX + " , " + currentY + " ) ");
      
      //Initializes background after each loop
      if (room == 0)
      {
        c.setColor(Color.black);
        c.fillRect(consoleWidth/2 - 260, consoleHeight/2 - 180, 520, 360);
        c.setColor(Color.green);
        c.fillRect(0, 210, 300, 60);
        c.setColor(Color.blue);
        c.fillRect(360, 210, 280, 60);
        c.setColor(Color.red);
        c.fillRect(currentX, currentY , 20, 20);
        
        c.drawString("Press [c] for CONTROLS/HELP", 350,20);
      }
      else if (room == 1)
      {
        c.setColor(Color.green);
        c.fillRect(consoleWidth/2 - 260, consoleHeight/2 - 180, 520, 360);
        c.fillRect(580, 210, 60, 60);
        c.setColor(Color.red);
        c.fillRect(currentX, currentY , 20, 20);
        c.setColor(Color.yellow);
        c.fillRect(300, 230, 20, 20);
        c.drawString("Press [c] for CONTROLS/HELP", 350,20);
        c.drawImage(professorOakSprite,300,220,null);
        
      }
      else if (room == 2)
      {
        c.setColor(Color.blue);
        c.fillRect(consoleWidth/2 - 260, consoleHeight/2 - 180, 520, 360);
        c.fillRect(0, 210, 60, 60);
        c.setColor(Color.red);
        c.fillRect(currentX, currentY , 20, 20);
        c.setColor(Color.yellow);
        c.drawString("Press [c] for CONTROLS/HELP", 350,20);
        c.fillRect(300, 230, 20, 20);
        
        c.println(room);
      }
      
      //User Input for interacting with game
      interact = c.readString();
      c.clear();
      
      //***************************************************************************************************************************************************************
      //Calling rooms method
      if (currentX == 60 && currentY == 230 && room == 0)
      {
        currentX = rooms(currentX, currentY, room, consoleWidth, consoleHeight);
        room = room + 1; //0 + 1 = Room 1
      }
      else if (currentX == 560 && currentY == 230 && room == 1)
      {
        currentX = rooms(currentX, currentY, room, consoleWidth, consoleHeight);
        room = room - 1 ; //1 - 1 = Room 0 
      }
      else if (currentX == 560 && currentY == 230 && room == 0)
      {
        currentX = rooms(currentX, currentY, room, consoleWidth, consoleHeight);
        room = room + 2 ; //0 + 2 = Room 2 
      }
      else if (currentX == 60 && currentY == 230 && room == 2)
      {
        currentX = rooms(currentX, currentY, room, consoleWidth, consoleHeight);
        room = room - 2; //2 - 2 = Room 0
      } 
      
      //Restrictions to where player character can traver
      else if(currentX == 60)
      {
        c.setColor(Color.black);
        c.fillRect(currentX, currentY , 20, 20);
        currentX = currentX + 20;
        c.setColor(Color.red);
        c.fillRect(currentX, currentY , 20, 20);
        
      }
      else if(currentY == 70)
      {
        c.setColor(Color.black);
        c.fillRect(currentX, currentY , 20, 20);
        currentY = currentY + 20;
        c.setColor(Color.red);
        c.fillRect(currentX, currentY , 20, 20);
      }
      else if(currentY == 410)
      {
        c.setColor(Color.black);
        c.fillRect(currentX, currentY , 20, 20);
        currentY = currentY - 20;
        c.setColor(Color.red);
        c.fillRect(currentX, currentY , 20, 20);
      }
      else if(currentX == 560)
      {
        c.setColor(Color.black);
        c.fillRect(currentX, currentY , 20, 20);
        currentX = currentX - 20;
        c.setColor(Color.red);
        c.fillRect(currentX, currentY , 20, 20); 
      }
      //Collisions for NPC professorOak
      else if((room == 1) && ((currentX == 300 && currentY == 230) || (currentX == 300 && currentY == 210) || (currentX == 280 && currentY == 230) || (currentX == 300 && currentY == 250)))
      {
        c.setColor(Color.black);
        c.fillRect(currentX, currentY , 20, 20);
        currentX = 320;
        currentY = 230;
        c.setColor(Color.red);
        c.fillRect(currentX, currentY , 20, 20); 
      }
      
      //Calling Movement and Interaction Methods
      else
      {
        if (interact.equalsIgnoreCase("W") || interact.equalsIgnoreCase("S"))
        {
          currentY = movement(interact, consoleWidth, consoleHeight, currentX, currentY);
        }
        else if (interact.equalsIgnoreCase("A") || interact.equalsIgnoreCase("D"))
        {
          currentX = movement(interact, consoleWidth, consoleHeight, currentX, currentY);
        }
        //Interaction with ProfessorOak NPC in room 1 (Make sure you are in front of NPC when interact)
        else if (interact.equalsIgnoreCase("E") && room == 1)
        {
          
          //If team is less than maximum number of pokemon (max team = 3), then if statement will play
          if (team <= 2)
          {
            c.clear();
            pokemonTeam[team]= professorOak(pokedex ,wins, pokemons, currentX, currentY, room, consoleWidth, consoleHeight, interact, team);
            team = team + 1;
          }
          //If not, displays reasons why you can't get another pokemon
          else
          {
            c.println("Sorry you either have: ");
            c.println("- the max amount of pokemon in your party");
            c.println("- you don't have enough wins to get the next pokemon");
            cont = c.readString();
            c.clear();
          }
        }
        //interact = F, fights Battle NPC, Mr.Burns
        else if (interact.equalsIgnoreCase("F") && room == 2)
        {
          //If the current position of the player character, the position, and team is more than 0, then then the interaction of the battling between uswr and mr.burns ensues
          if(interact.equalsIgnoreCase("F") && currentX == 280 && currentY == 230 && room == 2 && team > 0)
          {
           c.clear();
           c.println("My little student, " + trainer.getTrainerName() + ", you think you can CHALLENGE ME, then we will fight to the death."); 
           c.println("(Press any key to continue)");
           cont = c.readString();
           
           c.println("Mr.Burns rushes to fight with you");
           c.drawImage(jBurns, 300, 150, null);
           c.println("(Press any key to continue)");
           cont = c.readString();
           c.clear();
           
           //Calls battle NPC query and return a 1 win if won battle
           wins = battleNPC(jBurns,wins, team, pokemons, pokemonTeam, currentX, currentY, room, consoleWidth, consoleHeight, interact);
           //Total battles are added up for Win - loss ratio between user and Mr.Burns
           totalMatches = totalMatches + 1;
          }
          else
          {
           c.println("You have no Pokemon to fight with, go to ProfessorOak and claim one."); 
          }
        }
        //Displays Controls from the input of a file Controls.xt
        else if (interact.equalsIgnoreCase("C"))
        {
          BufferedReader input;
          input = new BufferedReader (new FileReader("Controls.txt"));
          String line = input.readLine();
          c.clear();
          while (line != null)
          {
           c.println(line);
           line = input.readLine();
          }
          
          cont = c.readString();
          c.clear();
          input.close();
        }
        else if (interact.equalsIgnoreCase("P") && team == 3)
        {
          restartGame = false;
        }       
                 
    }
  }//end of inner inf Loop
  }//end of outer inf loop
  }//end of main
  //********************************************************************************************************************************************************************
  
  //____________________________________________________________METHODS__________________________________________________________________
 
//**********************************************************************************************************************************************************************
  

//************************************************************************************************************************************************************************************************************
//Effectiveness method - adds multipliers based upon typing of pokemon beinf attacked and typing of move being used 
public static int effectiveness (int turn,int dmg, String moveType, String pokemonType, String aiType)
{
 if(turn == 1)
 {
   if(moveType.equals("W") && aiType.equals("W"))
   {
     dmg = dmg * 1;
     return dmg;
   }
   else if(moveType.equals("W") && aiType.equals("F"))
   {
     dmg = dmg * 2;
     c.println("The attack is SUPER-EFFECTIVE");
     return dmg;
   }
    else if(moveType.equals("W") && aiType.equals("G"))
   {
     dmg = dmg - 10;
     c.println("The attack is WEAK");
     return dmg;
   }
    else if(moveType.equals("F") && aiType.equals("W"))
   {
     dmg = dmg - 10;
     c.println("The attack is WEAK");
     return dmg;
   }
    else if(moveType.equals("F") && aiType.equals("F"))
   {
     dmg = dmg * 1;
     return dmg;
   }
    else if(moveType.equals("F") && aiType.equals("G"))
   {
     dmg = dmg * 2;
     c.println("The attack is SUPER-EFFECTIVE");
     return dmg;
   }
    else if(moveType.equals("G") && aiType.equals("W"))
   {
     dmg = dmg * 2;
     c.println("The attack is SUPER-EFFECTIVE");
     return dmg;
   } 
    else if(moveType.equals("G") && aiType.equals("F"))
   {
     dmg = dmg - 10;
     c.println("The attack is WEAK");
     return dmg;
   }
    else if(moveType.equals("G") && aiType.equals("G"))
   {
     dmg = dmg * 1;
     return dmg;
   }
    else if(moveType.equals("N") && aiType.equals("W"))
   {
     dmg = dmg * 1;
     return dmg;
   }
    else if(moveType.equals("N") && aiType.equals("F"))
   {
     dmg = dmg * 1;
     return dmg;
   }
    else if(moveType.equals("N") && aiType.equals("G"))
   {
     dmg = dmg * 1;
     return dmg;
   }
  }
  else if(turn == 2)
  {
    if(moveType.equals("W") && pokemonType.equals("W"))
   {
     dmg = dmg * 1;
     return dmg;
   }
   else if(moveType.equals("W") && pokemonType.equals("F"))
   {
     dmg = dmg * 2;
     c.println("The attack is SUPER-EFFECTIVE");
     return dmg;
   }
    else if(moveType.equals("W") && pokemonType.equals("G"))
   {
     dmg = dmg - 10;
     c.println("The attack is WEAK");
     return dmg;
   }
    else if(moveType.equals("F") && pokemonType.equals("W"))
   {
     dmg = dmg - 10;
     c.println("The attack is WEAK");
     return dmg;
   }
    else if(moveType.equals("F") && pokemonType.equals("F"))
   {
     dmg = dmg * 1;
     return dmg;
   }
    else if(moveType.equals("F") && pokemonType.equals("G"))
   {
     dmg = dmg * 2;
     c.println("The attack is SUPER-EFFECTIVE");
     return dmg;
   }
    else if(moveType.equals("G") && pokemonType.equals("W"))
   {
     dmg = dmg * 2;
     c.println("The attack is SUPER-EFFECTIVE");
     return dmg;
   } 
    else if(moveType.equals("G") && pokemonType.equals("F"))
   {
     dmg = dmg - 10;
     c.println("The attack is WEAK");
     return dmg;
   }
    else if(moveType.equals("G") && pokemonType.equals("G"))
   {
     dmg = dmg * 1;
     return dmg;
   }
    else if(moveType.equals("N") && pokemonType.equals("W"))
   {
     dmg = dmg * 1;
     return dmg;
   }
    else if(moveType.equals("N") && pokemonType.equals("F"))
   {
     dmg = dmg * 1;
     return dmg;
   }
    else if(moveType.equals("N") && pokemonType.equals("G"))
   {
     dmg = dmg * 1;
     return dmg;
   }
  }
  return dmg;
  }
  
//**********************************************************************************************************************************************************************
//Battle NPC method
  public static int battleNPC(Image jBurns,int wins, int team,PokemonClass [] pokemons, int [] pokemonTeam, int currentX, int currentY, int room, int consoleWidth, int consoleHeight, String interact)
  {
    String cont = "";
    int [] aiTeam = new int[3];
    int trainerPokemon = 0;
    int aiPokemon = 0;
    String pickMoveStr = "";
    int pickMove = 0;
    int aiPickMove = 0;
    int trainerPokemonLeft = 0;
    int aiPokemonLeft = 0;
    int dmg = 0;
    int aiHp = 100;
    int hp = 100;
    int missChance = 0;
    int turn = 0;
    
    String pokemonType = "";
    String moveType = "";
    String aiType = "";
    c.clear();
    c.drawImage(jBurns, 300, 20, null);
    
    //Randomizing
    if (team == 1)
    {
     trainerPokemonLeft = 1;
     trainerPokemon = 0;
     aiPokemonLeft = 1;
     aiPokemon = 0;
     
     aiTeam[0] = pokemons[(int)(Math.random()*5+0)].getIndexPosition(); 
     
    }
    else if (team == 2)
    {
     trainerPokemonLeft = 2;
     trainerPokemon = 1;
     aiPokemonLeft = 2;
     aiPokemon = 1;
       
     aiTeam[0] = pokemons[(int)(Math.random()*5+0)].getIndexPosition(); 
     aiTeam[1] = pokemons[(int)(Math.random()*5+0)].getIndexPosition(); 
     
    }
    else if (team == 3)
    {
     trainerPokemonLeft = 3;
     trainerPokemon = 2;
     aiPokemonLeft = 3;
     aiPokemon = 2;
     
     aiTeam[0] = pokemons[(int)(Math.random()*5+0)].getIndexPosition(); 
     aiTeam[1] = pokemons[(int)(Math.random()*5+0)].getIndexPosition(); 
     aiTeam[2] = pokemons[(int)(Math.random()*5+0)].getIndexPosition(); 
     
    }
    
    hp = pokemons[pokemonTeam[trainerPokemon]].getHealth();
    aiHp = pokemons[aiTeam[aiPokemon]].getHealth();
    
    
    while(trainerPokemonLeft > 0 && aiPokemonLeft > 0)
    {
       c.println("You choose --> " + pokemons[pokemonTeam[trainerPokemon]].getName());
       c.drawImage(pokemons[pokemonTeam[trainerPokemon]].getImage(),90,220,null);
       cont = c.readString();
       c.println("Mr.Burns chooses --> " + pokemons[aiTeam[aiPokemon]].getName());
       c.drawImage(pokemons[aiTeam[aiPokemon]].getImage(),330,220,null);
       
       
       //Getting Base typings for each new pokemon
       aiType = pokemons[aiTeam[aiPokemon]].getPokemonType();
       pokemonType = pokemons[pokemonTeam[trainerPokemon]].getPokemonType();
       
       cont = c.readString();
       c.clear();
       
       
    while(aiHp > 0 && hp > 0)
    {
      c.drawImage(jBurns, 300, 150, null);
      c.drawImage(pokemons[aiTeam[aiPokemon]].getImage(),330,220,null);
      c.drawImage(pokemons[pokemonTeam[trainerPokemon]].getImage(),90,220,null);
      //Player Interactions in Fighting
      
      c.println("What do you do? (Type 1 to pick move 1, Type 2 to pick move 2, Type 3 to pick move 3)");
      c.println("Move 1: " + pokemons[pokemonTeam[trainerPokemon]].getMove1());
      c.println("Move 2: " + pokemons[pokemonTeam[trainerPokemon]].getMove2());
      c.println("Move 3: " + pokemons[pokemonTeam[trainerPokemon]].getMove3());
      turn = 1;
      pickMove = 0;
      
      //Data validation - makes sure that input is a number within the range from 1 - 3 and nothing else
     while(true)
     {
      try
      {
      pickMoveStr = c.readLine();
      pickMove = (int)(Double.parseDouble(pickMoveStr));
      if(pickMove > 0 && pickMove <= 3)
      {
       break; 
      }
      else
      {
       c.println("Try again, you did not enter a number from 1 - 3"); 
      }
      }
      catch (NumberFormatException e)
      {
       c.println("You did not enter a number, try again"); 
      }
     }
     c.clear();
     c.drawImage(jBurns, 300, 150, null);
     c.drawImage(pokemons[aiTeam[aiPokemon]].getImage(),330,220,null);
     c.drawImage(pokemons[pokemonTeam[trainerPokemon]].getImage(),90,220,null);
       
     missChance = (int)(Math.random()*100+1);
     if(missChance >= 10 && missChance <= 100)
     {
      if(pickMove == 1)
      {
        c.println("Your " + pokemons[pokemonTeam[trainerPokemon]].getName() + " uses " + pokemons[pokemonTeam[trainerPokemon]].getMove1());
        cont = c.readString();
        dmg = pokemons[pokemonTeam[trainerPokemon]].getDMG1();
        moveType = pokemons[pokemonTeam[trainerPokemon]].getMove1Type();
        dmg = effectiveness(turn, dmg, moveType, pokemonType, aiType);
      }
      if(pickMove == 2)
      {
        c.println("Your " + pokemons[pokemonTeam[trainerPokemon]].getName() + " uses " + pokemons[pokemonTeam[trainerPokemon]].getMove2());
        cont = c.readString();
        moveType = pokemons[pokemonTeam[trainerPokemon]].getMove2Type();
        dmg = pokemons[pokemonTeam[trainerPokemon]].getDMG2();
        dmg = effectiveness(turn, dmg, moveType, pokemonType, aiType);
      }
      if(pickMove == 3)
      {
        c.println("Your " + pokemons[pokemonTeam[trainerPokemon]].getName() + " uses " + pokemons[pokemonTeam[trainerPokemon]].getMove3());
        cont = c.readString();
        moveType = pokemons[pokemonTeam[trainerPokemon]].getMove3Type();
        dmg = pokemons[pokemonTeam[trainerPokemon]].getDMG3(); 
        dmg = effectiveness(turn, dmg, moveType, pokemonType, aiType);
      }
      c.println(pokemons[pokemonTeam[trainerPokemon]].getName() + " inflicts " + dmg + " dmg to " + pokemons[aiTeam[aiPokemon]].getName());
      aiHp = aiHp - dmg;
     }
     else
     {
      c.println("Your " + pokemons[pokemonTeam[trainerPokemon]].getName() + " misses :( "); 
     }
      c.println("Mr.Burns Pokemons HP: " + aiHp + " / " + pokemons[aiTeam[aiPokemon]].getHealth());
      c.println("Your Pokemons HP: " + hp +  " / " + pokemons[pokemonTeam[trainerPokemon]].getHealth() );
      //Breaks out of inner loop if Mr.Burns's pokemon is less than 0 and plays the death check
      if(aiHp <= 0)
      {
       break; 
      }
      cont = c.readString();
      c.clear();
      
     c.drawImage(jBurns, 300, 150, null);
     c.drawImage(pokemons[aiTeam[aiPokemon]].getImage(),330,220,null);
     c.drawImage(pokemons[pokemonTeam[trainerPokemon]].getImage(),90,220,null);
      
      //Ai interactions with Fighting
      aiPickMove = (int)(Math.random()*3+1);
      missChance = (int)(Math.random()*100+1);
      turn = 2;
     if(missChance >= 10 && missChance <= 100)
     {
      if(pickMove == 1)
      {
        c.println("Mr.Burns " + pokemons[aiTeam[aiPokemon]].getName() + " uses " + pokemons[aiTeam[aiPokemon]].getMove1());
        cont = c.readString();
        dmg = pokemons[aiTeam[aiPokemon]].getDMG1();
        moveType = pokemons[pokemonTeam[trainerPokemon]].getMove1Type();
        dmg = effectiveness(turn, dmg, moveType, pokemonType, aiType);
        
      }
      if(pickMove == 2)
      {
        c.println("Mr.Burns " + pokemons[aiTeam[aiPokemon]].getName() + " uses " + pokemons[aiTeam[aiPokemon]].getMove1());
        cont = c.readString();
        dmg = pokemons[aiTeam[aiPokemon]].getDMG1();
        moveType = pokemons[pokemonTeam[trainerPokemon]].getMove2Type();
        dmg = effectiveness(turn, dmg, moveType, pokemonType, aiType);
      }
      if(pickMove == 3)
      {
        c.println("Mr.Burns " + pokemons[aiTeam[aiPokemon]].getName() + " uses " + pokemons[aiTeam[aiPokemon]].getMove1());
        cont = c.readString();
        dmg = pokemons[aiTeam[aiPokemon]].getDMG1();
        moveType = pokemons[pokemonTeam[trainerPokemon]].getMove3Type();
        dmg = effectiveness(turn, dmg, moveType, pokemonType, aiType);
        
      }
      c.println(pokemons[aiTeam[aiPokemon]].getName() + " inflicts " + dmg + " dmg to " + pokemons[pokemonTeam[trainerPokemon]].getName());
      hp = hp - dmg;
     }
     else
     {
      c.println("Mr.Burns " + pokemons[aiTeam[aiPokemon]].getName() + " misses :)");
     }
       c.println("Mr.Burns Pokemons HP: " + aiHp + " / " + pokemons[aiTeam[aiPokemon]].getHealth());
      c.println("Your Pokemons HP: " + hp +  " / " + pokemons[pokemonTeam[trainerPokemon]].getHealth() );
      
      //Breaks out of inner loop if user's pokemon is less than 0 and plays the death check
      if(hp <= 0)
      {
       break; 
      }
      cont = c.readString();
      c.clear();
     c.drawImage(jBurns, 300, 150, null);
     c.drawImage(pokemons[aiTeam[aiPokemon]].getImage(),330,220,null);
     c.drawImage(pokemons[pokemonTeam[trainerPokemon]].getImage(),90,220,null);
      
    }//end inner loop
    //----------------------------------------------
    //Death Check - Checks which pokemon is dead (-hp), and switches out pokemon to the next pokemon or if no pokemon left on one side, depending on the pokemon left, user or Mr.Burns wins
    if(hp <= 0)
    {
     if(trainerPokemonLeft > 0)
     {
     c.println(pokemons[pokemonTeam[trainerPokemon]].getName() + " fainted...");
     cont = c.readString();
     trainerPokemonLeft = trainerPokemonLeft - 1;
     c.println("You have " + trainerPokemonLeft + " pokemon left...");
     if(trainerPokemonLeft > 0)
     {
     trainerPokemon = trainerPokemon - 1;
     }
     hp = pokemons[pokemonTeam[trainerPokemon]].getHealth();
     }
     
     if(trainerPokemonLeft == 0)
     {
      c.println("You LOST!!!!(Try to fight Mr.Burns again until you win and you can get a new pokemon from Professor Oak)");
      c.println("Mr.Burns: HAHA YOU SUCK!");
      cont = c.readString();
      c.clear();
     }
     
    }
    else if(aiHp <= 0)
    {
     if (aiPokemonLeft > 0)
     {
     c.println(pokemons[aiTeam[aiPokemon]].getName() + " fainted...");
     cont = c.readString();
     aiPokemonLeft = aiPokemonLeft - 1;
     c.println("Mr.Burns has " + aiPokemonLeft + " pokemon left...");
     if(aiPokemonLeft > 0)
     {
     aiPokemon = aiPokemon - 1;
     }
     aiHp = pokemons[aiTeam[aiPokemon]].getHealth();
     }
     
     if(aiPokemonLeft == 0)
     {
      c.println("You WIN!!!! Go to PROFESSOR OAK to claim a new Pokemon if you have space in your party");
      cont = c.readString();
      wins = wins+1;
      c.clear();
     }
    //--------------------------------------------
    }
    }//end outer loop
    return wins;
  }
  
//**********************************************************************************************************************************************************************
//Professor Oak NPC Method
  public static int professorOak(Image pokedex,int wins,PokemonClass [] pokemons ,int currentX, int currentY, int room, int consoleWidth, int consoleHeight, String interact, int team)
  {
    String pokemon = "";
    int pick = 0;
    String pickStr = "";
    String cont = "";
    
    if (interact.equalsIgnoreCase("E") && currentX == 320 && currentY == 230 && team == 0 && room == 1 && wins == 0)
    {
      c.println("Hey again! I'm Professor Oak, what starter would you like to choose from this list?");
      //INPUT LIST HERE
      c.drawImage(pokedex,150,75,null);
      //c.setCursor();
      
      //Data Validation: Checks if user is inputting the right values for array of starter pokemon
      while(true)
      {
      try
      {
        pickStr = c.readLine();
        pick = (int)(Double.parseDouble(pickStr));
        if(pick >= 0 && pick <= 8)
        {
          break;       
        }
        else
        {
         c.println("Try again , you did not enter a number from 0 - 8");
        }
      }
      catch (NumberFormatException e)
      {
       c.println("You did not enter a number, try again"); 
      }
      }
      
      //STORE POKEMON IN ARRAY/TEAM
      c.println("Good choice, You have chosen " + pokemons[pick].getName());
      cont = c.readString();
      c.clear();
      return pick;
      
    }
    else if (interact.equalsIgnoreCase("E") && currentX == 320 && currentY == 230 && team == 1 && wins == 1)
    {
      c.println("Hey again! I'm Professor Oak, what is the 2nd pokemon you would like to choose from this list?");
      //INPUT LIST HERE (array)
      c.drawImage(pokedex,150,75,null);
     
      //Data Validation: Checks if user is inputting the right values for array of starter pokemon
      while(true)
      {
      try
      {
        pickStr = c.readLine();
        pick = (int)(Double.parseDouble(pickStr));
        if(pick >= 0 && pick <= 8)
        {
          break;       
        }
        else
        {
         c.println("Try again , you did not enter a number from 0 - 8");
        }
      }
      catch (NumberFormatException e)
      {
       c.println("You did not enter a number, try again"); 
      }
      }
      
      //STORE POKEMON IN ARRAY/TEAM
      c.println("Good choice, You have chosen " + pokemons[pick].getName());
      cont = c.readString();
      c.clear();
      return pick;
    }
    else if (interact.equalsIgnoreCase("E") && currentX == 320 && currentY == 230 && team == 2 && wins == 2)
    {
      c.println("Hey again! I'm Professor Oak, what is the 3rd pokemon you would like to choose from this list?");
      //INPUT LIST HERE (array)
      c.drawImage(pokedex,150,75,null);
      //Data Validation: Checks if user is inputting the right values for array of starter pokemon
      while(true)
      {
      try
      {
        pickStr = c.readLine();
        pick = (int)(Double.parseDouble(pickStr));
        if(pick >= 0 && pick <= 8)
        {
          break;       
        }
        else
        {
         c.println("Try again , you did not enter a number from 0 - 8");
        }
      }
      catch (NumberFormatException e)
      {
       c.println("You did not enter a number, try again"); 
      }
      }
      
      //STORE POKEMON IN ARRAY/TEAM
      c.println("Good choice, You have chosen " + pokemons[pick].getName());
      cont = c.readString();
      c.clear();
      return pick;
    }
   return pick;
  }
  
  //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
  //Rooms METHOD - travelling between rooms animation
  public static int rooms(int currentX, int currentY, int room, int consoleWidth, int consoleHeight)
  {
    if (currentX == 60 && currentY == 230 && room == 0)
    {
      //player new position when entering room 1 from room 0
      currentX = currentX + 480;
      c.setColor(Color.red);
      c.fillRect(currentX, currentY , 20, 20);
      return currentX;
    }
    else if (currentX == 560 && currentY == 230 && room == 1)
    {
      //player new position when entering room 0 from room 1
      currentX = 80;
      c.setColor(Color.red);
      c.fillRect(currentX, currentY , 20, 20);
      return currentX;
    }
    else if (currentX == 560 && currentY == 230 && room == 0)
    {
      //player new position when entering room 2 from room 0
      currentX = 80;
      c.setColor(Color.red);
      c.fillRect(currentX, currentY , 20, 20);
      return currentX;
    }
    else if (currentX == 60 && currentY == 230 && room == 2)
    {
      currentX = currentX + 480;
      c.setColor(Color.red);
      c.fillRect(currentX, currentY , 20, 20);
      return currentX;
    }
    return currentX;
  }
  
  //---------------------------------------------------------------------------------------------------------------------------------------------------------------------
  //Movement METHOD
  public static int movement (String interact, int consoleWidth, int consoleHeight, int currentX, int currentY)
  {
    //Input W: player moves to the right
    if (interact.equalsIgnoreCase("W"))
    {
      
      //Player 2D movement in the Y-axis
      currentY = currentY - 20;
      c.setColor(Color.red);
      c.fillRect(currentX, currentY , 20, 20);
      
      return currentY;
      
    }
    //Input A: player moves to the left
    else if (interact.equalsIgnoreCase("A"))
    {
      
      //Player 2D Movement in the X-axis
      currentX = currentX - 20;
      c.setColor(Color.red);
      c.fillRect(currentX, currentY , 20, 20);
      return currentX;
      
    }
    //Input S: player moves down
    else if (interact.equalsIgnoreCase("S"))
    {
      
      //Player 2D Movement Animation
      currentY = currentY + 20;
      c.setColor(Color.red);
      c.fillRect(currentX, currentY , 20, 20);
      return currentY;
      
    }
    //Input D: player moves to the right
    else if (interact.equalsIgnoreCase("D"))
    { 
      
      //Player 2D Movement Animation
      currentX = currentX + 20;
      c.setColor(Color.red);
      c.fillRect(currentX, currentY , 20, 20);
      return currentX;
      
    }
    
    return currentX;
  }//end of Movement
  
}//ssalc