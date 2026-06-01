package at.fhj.msd.catchgame;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;

import java.util.Iterator;

public class SimpleCatchGame extends ApplicationAdapter {

    ShapeRenderer shapeRenderer;
    SpriteBatch batch;
    BitmapFont font;

    Rectangle player;
    Array<Circle> drops;

    long lastDropTime;
    int score;

    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(2f);

        player = new Rectangle();
        player.x = 400 - 32;
        player.y = 20;
        player.width = 64;
        player.height = 64;

        drops = new Array<>();
        spawnDrop();
    }

    @Override
    public void render() {
        input();
        update();
        draw();
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
        batch.dispose();
        font.dispose();
    }

    private void input() {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT))
            player.x -= 300 * Gdx.graphics.getDeltaTime();
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT))
            player.x += 300 * Gdx.graphics.getDeltaTime();

        if (player.x < 0) player.x = 0;
        if (player.x > 800 - player.width) player.x = 800 - player.width;
    }

    private void update() {
        if (TimeUtils.nanoTime() - lastDropTime > 1_000_000_000) {
            spawnDrop();
        }

        Iterator<Circle> iter = drops.iterator();
        while (iter.hasNext()) {
            Circle drop = iter.next();
            drop.y -= 200 * Gdx.graphics.getDeltaTime();

            Rectangle dropHitbox = new Rectangle(drop.x - drop.radius, drop.y - drop.radius, drop.radius * 2, drop.radius * 2);
            if (dropHitbox.overlaps(player)) {
                score++;
                iter.remove();
            }

            if (dropHitbox.y + dropHitbox.height < 0) {
                iter.remove();
            }
        }
    }

    private void draw() {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);


        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(0, 1, 0, 1);
        shapeRenderer.rect(player.x, player.y, player.width, player.height);

        shapeRenderer.setColor(0, 0, 1, 1);
        for (Circle drop : drops) {
            shapeRenderer.circle(drop.x, drop.y, drop.radius);
        }
        shapeRenderer.end();


        batch.begin();
        font.draw(batch, "Score: " + score, 10, 470);
        batch.end();
    }

    private void spawnDrop() {
        Circle drop = new Circle();
        drop.x = (float) Math.random() * (800 - 32);
        drop.y = 480;
        drop.radius = 16;
        drops.add(drop);
        lastDropTime = TimeUtils.nanoTime();
    }
}
