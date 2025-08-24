package com.khodtaha.mapcreator;
import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.*;

public class EditScreen implements Screen
{
	
	MyGdxGame game;
	MainScreen main;
	
	PhoneCamera camera;
	PhoneCamera uiCamera;
	Cursor cursor;
	
	SpriteBatch batch;
	ShapeRenderer shape;
	BitmapFont font;
	
	Preferences pref;
	
	final int tileSize = 32;
	
	Grid map;
	Tile tile;
	int mapX;
	int mapY;
	
	int TileX;
	int TileY;
	
	boolean is_move = false;
	
	Button back;
	Button move;

	Cursor editorCursor;
	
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
		shape.setProjectionMatrix(camera.combined);
		Gdx.gl.glClearColor(0,0,0,1);
		Gdx.gl.glClear(Gdx.gl.GL_COLOR_BUFFER_BIT);
		camera.getPoint();
		uiCamera.getPoint();
		cursor.update();
		editorCursor.update();
		
		//Ui Events
		
		if(is_move)
		{
			if(cursor.right)
			{
				camera.position.x += 3;
			}
			else if(cursor.left)
			{
				camera.position.x -= 3;
			}
		}
		
		if (back.checkClick(cursor))
		{
			game.setScreen(new MainScreen(game));
		}
		else if(move.checkClick(cursor))
		{
		try
		{
			Thread.sleep(200);
		}
		catch(InterruptedException e)
		{}
		if(is_move)
			{
				is_move = false;
				move.text = "on";
			}
			else if(is_move != true) 
			{
				is_move = true;
				move.text = "off";
			}
		}
		
		//editor events
		
		if(editorCursor.is_hold)
		{
			TileX = (int)(editorCursor.x / tileSize);
			TileY = (int)(editorCursor.y / tileSize);
			try {
				tile = map.search(TileX,TileY);
			}
			catch(IndexOutOfBoundsException e)
			{
				
			}
		}
		
		shape.begin(ShapeRenderer.ShapeType.Line);
		map.render(tileSize);
		shape.end();
		
		//shape.begin(ShapeRenderer.ShapeType.Filled);
		//map.render(tileSize);
		//shape.end();
		
		batch.begin();
		font.draw(batch, cursor.x + ":" + cursor.y,350,200);
		back.update(batch);
		move.update(batch);
		batch.end();
	}

	@Override
	public void resize(int p1, int p2)
	{
		camera.view.update(p1,p2);
		uiCamera.view.update(p1,p2);
	}

	@Override
	public void show()
	{
		camera = new PhoneCamera(800,400);
		uiCamera = new PhoneCamera(800,400);
		cursor = new Cursor(uiCamera);
		editorCursor = new Cursor(camera);
		
		pref = Gdx.app.getPreferences("DataMap");
		
		mapX = pref.getInteger("x",0);
		mapY = pref.getInteger("y",0);
		
		batch = new SpriteBatch();
		shape = new ShapeRenderer();
		
		map = new Grid(mapX,mapY,shape);
		map.create(tileSize);
		
		font = new BitmapFont();
		font.scale(2);
		
		back = new Button(font,50);
		back.create(660,40,"back");
		
		move = new Button(font,50);
		move.create(660,360,"off");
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
		shape.dispose();
		font.dispose();
	}

	
}
