package io.github.some_example_name;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.graphics.OrthographicCamera;

public class Renderer implements Disposable {
    private final SpriteBatch batch;
    private final BitmapFont font;
    private final OrthographicCamera camera_game;
    private final OrthographicCamera camera_ui;

    Texture background;

    private final Title title;
    private final Player player;
    //private final Rounds rounds;

    private boolean FULL_SCREEN = false;
    private boolean VSYNC = false;
    

    public int options_selection = 0;
    
    public Renderer(Title title, Player player, Rounds rounds) {
        this.title = title;
        this.player = player;
        //this.rounds = rounds;
        batch = new SpriteBatch();
        font = new BitmapFont(); // Uses LibGDX's default built-in font

        camera_game = new OrthographicCamera();
        camera_game.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        camera_ui = new OrthographicCamera();
        camera_ui.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        batch.setProjectionMatrix(camera_game.combined);
        batch.setProjectionMatrix(camera_ui.combined);

        font.getRegion().getTexture().setFilter(
            Texture.TextureFilter.Linear, 
            Texture.TextureFilter.Linear
        );
        font.getData().setScale(2.0f); // Make text larger for title screen

        create_background();
    }

    private void create_background() {
        background = new Texture("assets/back.png");
    }

    public void render_timer() {
        batch.setProjectionMatrix(camera_ui.combined);

        GlyphLayout layout = new GlyphLayout();
        String time = String.format(
            "%02d:%02d",
            (int) title.timer / 60,
            (int) title.timer % 60
        );

        layout.setText(font, time);

        float x = (Gdx.graphics.getWidth() - layout.width) / 2f;
        float y = Gdx.graphics.getHeight() - 30;

        batch.begin();
        font.setColor(Color.WHITE);
        font.draw(batch, layout, x, y);
        batch.end();
    }

    public void render_background() {
        batch.setProjectionMatrix(camera_game.combined);

        batch.begin();

        batch.draw(
            background,
            100,
            100,
            background.getWidth(),
            background.getHeight()
        );

        batch.end();
    }


    public void render_player() {
        camera_game.position.set(player.x + player.width / 2, player.y + player.height / 2, 0);
        camera_game.update();

        batch.setProjectionMatrix(camera_game.combined);

        batch.begin();

        batch.draw(
            player.getCurrentFrame(),
            player.x,
            player.y,
            player.width,
            player.height
        );

        batch.end();
    }


    public void render_title() {
        batch.setProjectionMatrix(camera_ui.combined);

        batch.begin();

        font.setColor(Color.WHITE);
        draw_centered("Team N", Gdx.graphics.getHeight() - 100);

        if (title.selected_option == 0) {
            font.setColor(Color.YELLOW);
            draw_centered("> Play Game", Gdx.graphics.getHeight() * 0.45f);
        } else {
            font.setColor(Color.WHITE);
            draw_centered("Play Game", Gdx.graphics.getHeight() * 0.45f);
        }

        if (title.selected_option == 1) {
            font.setColor(Color.YELLOW);
            draw_centered("> Options", Gdx.graphics.getHeight() * 0.35f);
        } else {
            font.setColor(Color.WHITE);
            draw_centered("Options", Gdx.graphics.getHeight() * 0.35f);
        }

        batch.end();
    }

    public void resize_window(int width, int height) {
        camera_ui.setToOrtho(false, width, height);
        camera_ui.update();

        camera_game.setToOrtho(false, width, height);
        camera_game.update();


        batch.setProjectionMatrix(camera_game.combined);
        batch.setProjectionMatrix(camera_ui.combined);
    }

    public void toggle_vsync() {
        VSYNC = !VSYNC;
        Gdx.graphics.setVSync(VSYNC);
        System.out.println("V-Sync: " + VSYNC);
    }

    public void toggle_fullscreen() {
        FULL_SCREEN = !FULL_SCREEN;

        if (FULL_SCREEN) {
        Gdx.graphics.setFullscreenMode(
            Gdx.graphics.getDisplayMode()
        );
        } else {
            Gdx.graphics.setWindowedMode(640, 480);
        }

        resize_window(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        System.out.println("Fullscreen: " + FULL_SCREEN);
    }

    public void render_options() {
        batch.begin();

        font.setColor(Color.WHITE);
        draw_centered("Options", Gdx.graphics.getHeight() * 0.85f);

        String fullscreen = "Full Screen??: " + (FULL_SCREEN ? "ON" : "OFF");
        String vsync = "V-Sync??: " + (VSYNC ? "ON" : "OFF");
        String exit = "Exit";

        font.setColor(options_selection == 0 ? Color.YELLOW : Color.WHITE);
        draw_centered((options_selection == 0 ? "> " : "") + fullscreen,
            Gdx.graphics.getHeight() * 0.60f);

        font.setColor(options_selection == 1 ? Color.YELLOW : Color.WHITE);
        draw_centered((options_selection == 1 ? "> " : "") + vsync,
            Gdx.graphics.getHeight() * 0.48f);

        font.setColor(options_selection == 2 ? Color.YELLOW : Color.WHITE);
        draw_centered((options_selection == 2 ? "> " : "") + exit,
            Gdx.graphics.getHeight() * 0.24f);

        batch.end();
    }
    private void draw_centered(String text, float y) {
        GlyphLayout layout = new GlyphLayout();
        layout.setText(font, text);

        float x = (Gdx.graphics.getWidth() - layout.width) / 2f;

        font.draw(batch, layout, x, y);
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}