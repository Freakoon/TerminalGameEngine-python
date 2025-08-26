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
	
	boolean red = false;
	boolean green = false;
	boolean black = false;
	boolean yellow = false;
	boolean white = false;
	
	DrawTile draw;
	
	Button back;
	Button copy;
	Button move;

	Cursor editorCursor;
	
	ColorButtons colorButton;
	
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
		else if(colorButton.buttons[0].checkClick(cursor))
		{
			red = true;
			green = false;
			black = false;
			yellow = false;
			//white = false;
		}
		else if(colorButton.buttons[1].checkClick(cursor))
		{
			green = true;
			red = false;
			black = false;
			yellow = false;
			//white = false;
		}
		else if(colorButton.buttons[2].checkClick(cursor))
		{
			black = true;
			red = false;
			green = false;
			yellow = false;
			//white = false;
		}
		else if(colorButton.buttons[3].checkClick(cursor))
		{
			yellow = true;
			black = false;
			red = false;
			green = false;
			//white = false;
		}
		else if(copy.checkClick(cursor))
		{
			Gdx.app.getClipboard().setContents(createEmojiText());
			copy.text = "Copyed";
		}
		
		//editor events
		
		if(editorCursor.is_hold)
		{
			TileX = (int)(editorCursor.x / tileSize);
			TileY = (int)(editorCursor.y / tileSize);
			try {
				tile = map.search(TileX,TileY);
				draw.setColorBoolean(red,green,black,yellow,white);
				draw.draw(tile);
			}
			catch(IndexOutOfBoundsException e)
			{
				
			}
		}
		
		shape.setProjectionMatrix(camera.combined);
		shape.begin(ShapeRenderer.ShapeType.Filled);
		map.render(tileSize);
		shape.end();
		
		shape.setProjectionMatrix(uiCamera.combined);
		shape.begin(ShapeRenderer.ShapeType.Filled);
		colorButton.render();
		shape.end();
		
		batch.begin();
		//font.draw(batch,cursor.x + "," + cursor.y,350,200);
		back.update(batch);
		copy.update(batch);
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
		camera = new PhoneCamera(1000,600);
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
		
		draw = new DrawTile();
		
		colorButton = new ColorButtons(40,110);
		colorButton.create(64,shape);
		
		back = new Button(font,50);
		back.create(660,40,"back");
		
		copy = new Button(font,50);
		copy.create(660,200,"copy");
		
		move = new Button(font,50);
		move.create(660,360,"on");
	}
	
	public String createEmojiText()
	{
		String text = "";
		for(int y = 0;y<map.height;y++)
		{
			for(int x = 0;x<map.width;x++)
			{
				Tile t = map.search(x,y);
				text += t.emoji;
				System.out.println(map.width);
				if (x+1==map.width)
				{
					text += "\n";
				}
			}
		}
		//Gdx.app.log("createEmojiText()",text);
		return text;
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
