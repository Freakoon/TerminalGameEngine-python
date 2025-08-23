package com.khodtaha.mapcreator;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;

public class MyGdxGame extends Game
{

	@Override
	public void create()
	{
		this.setScreen(new MainScreen(this));
	}


}
