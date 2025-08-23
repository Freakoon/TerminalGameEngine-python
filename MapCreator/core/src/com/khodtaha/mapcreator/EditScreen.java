package com.khodtaha.mapcreator;
import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.g2d.*;

public class EditScreen implements Screen
{
	
	MyGdxGame game;
	MainScreen main;
	
	PhoneCamera camera;
	PhoneCamera uiCamera;
	
	SpriteBatch batch;
	BitmapFont font;
	
	Preferences pref;
	
	int mapX;
	int mapY;
	
	public EditScreen(MyGdxGame g)
	{
		game = g;
	}

	@Override
	public void render(float p1)
	{
		camera.update();
		uiCamera.update();
		batch.setProjectionMatrix(uiCamera.combined);
		Gdx.gl.glClearColor(0,0,0,1);
		Gdx.gl.glClear(Gdx.gl.GL_COLOR_BUFFER_BIT);
		uiCamera.getPoint();
		
		batch.begin();
		font.draw(batch,mapX + ":" + mapY,100,100);
		batch.end();
	}

	@Override
	public void resize(int p1, int p2)
	{
		
	}

	@Override
	public void show()
	{
		camera = new PhoneCamera(800,400);
		uiCamera = new PhoneCamera(800,400);
		
		main = new MainScreen(game);
		pref.flush();
		mapX = pref.getInteger("x",0);
		mapY = pref.getInteger("y",0);
		
		batch = new SpriteBatch();
		
		font = new BitmapFont();
		font.scale(2);
	}

	@Override
	public void hide()
	{
		
	}

	@Override
	public void pause()
	{
		
	}

	@Override
	public void resume()
	{
		
	}

	@Override
	public void dispose()
	{
		batch.dispose();
		font.dispose();
	}

	
}
