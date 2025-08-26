package com.khodtaha.mapcreator;
import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.utils.viewport.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.graphics.g2d.*;

public class MainScreen implements Screen
{
	final int width = 800;
	final int height = 400;
	
	PhoneCamera camera;
	Cursor cursor;
	
	BitmapFont font;
	SpriteBatch batch;
	ShapeRenderer shape;
	
	Preferences perf;
	
	int mapX;
	int mapY;
	
	Button add;
	Button del;
	Button create;
	
	MyGdxGame game;
	public MainScreen(MyGdxGame g)
	{
		game = g;
	}

	@Override
	public void render(float p1)
	{
		camera.update();
		shape.setProjectionMatrix(camera.combined);
		batch.setProjectionMatrix(camera.combined);
		Gdx.gl.glClearColor(0,0,0,1);
		Gdx.gl.glClear(Gdx.gl.GL_COLOR_BUFFER_BIT);
		camera.getPoint();
		cursor.update();
		
		if (cursor.is_hold)
		{
			if (cursor.collider.overlaps(add.collider))
			{
				try
				{
					mapX ++;
					mapY ++;
					Thread.sleep(200);
				}
				catch(InterruptedException e)
				{
					e.printStackTrace();
				}
			}
			
			else if (cursor.collider.overlaps(del.collider))
			{
				try
				{
					mapX --;
					mapY --;
					if(mapX <= 0 || mapY <= 0)
					{
						mapX = 0;
						mapY = 0;
					}
					Thread.sleep(200);
				}
				catch(InterruptedException e)
				{
					e.printStackTrace();
				}
			}
			
			else if (cursor.collider.overlaps(create.collider))
			{
				perf.putInteger("x",mapX);
				perf.putInteger("y",mapY);
				perf.flush();
				game.setScreen(new EditScreen(game));
			}
		}
		
		batch.begin();
		//font.draw(batch,cursor.x + " , " + cursor.y,350,50);
		font.draw(batch,"Width:" + mapX,50,185);
		font.draw(batch,"Height:" + mapY,670,185);
		add.update(batch);
		del.update(batch);
		create.update(batch);
		batch.end();
	}

	@Override
	public void resize(int p1, int p2)
	{
		camera.view.update(p1,p2);
	}

	@Override
	public void show()
	{
		camera = new PhoneCamera(800,400);
		cursor = new Cursor(camera);
		
		shape = new ShapeRenderer();
		batch = new SpriteBatch();
		
		font = new BitmapFont();
		font.setScale(2);
		
		add = new Button(font,50);
		del = new Button(font,50);
		create = new Button(font,50);
		
		add.create(65,350,"add");
		del.create(680,350,"del");
		create.create(370,220,"create");
		
		perf = Gdx.app.getPreferences("DataMap");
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
		//آزاد کردن منابع
		shape.dispose();
		batch.dispose();
		font.dispose();
	}

	
}
