package serializationAndDeserialization;

import java.io.Serializable;

// converting game data of java object into binary...

public class Serialization implements Serializable
{
	String name;
	int level;
	long score;
	int life;
	
	public Serialization(String name, int level, long score, int life) 
	{
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
}