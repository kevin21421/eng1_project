package io.github.some_example_name;

import com.badlogic.gdx.Input.Keys;

import com.badlogic.gdx.InputAdapter;

public class Input extends InputAdapter {
    private final Renderer renderer;
    private final Title title;
    private final Player player;

    public Input(Renderer renderer, Title title, Player player) {
        this.renderer = renderer;
        this.title = title;
        this.player = player;
    }

    @Override
    public boolean keyUp(int keycode) {
        switch (Main.GameState) {
            case GAMEPLAY:
                switch (keycode) {
                    case Keys.UP:
                        player.stop_up();
                        break;
                    case Keys.DOWN:
                        player.stop_down();
                        break;
                    case Keys.LEFT:
                        player.stop_left();
                        break;
                    case Keys.RIGHT:
                        player.stop_right();
                        break;
                    case Keys.SHIFT_LEFT:
                        player.running = false;
                        break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override
    public boolean keyDown(int keycode) {
        switch (Main.GameState) {
            case TITLE_SCREEN:
                switch(keycode) {
                    case Keys.UP:
                        title.switch_selected_option();
                        return true;
                    case Keys.DOWN:
                        title.switch_selected_option();
                        return true;
                    case Keys.ENTER:
                        title.change_game_state();;
                        return true;
                    default:
                        return true;
                    }
            case GAMEPLAY:
                switch (keycode) {
                    case Keys.UP:
                        player.move_up();
                        break;
                    case Keys.DOWN:
                        player.move_down();
                        break;
                    case Keys.LEFT:
                        player.move_left();
                        break;
                    case Keys.RIGHT:
                        player.move_right();
                        break;
                    case Keys.SHIFT_LEFT:
                        player.running = true;
                        break;
                    case Keys.ESCAPE:
                        Main.GameState = gamestate.TITLE_SCREEN;
                        return true;              
                    default:
                        break;
                }
                break;
            case OPTIONS:
                switch(keycode) {
                    case Keys.UP:
                        renderer.options_selection = (renderer.options_selection + 2) % 3;
                        return true;
                    case Keys.DOWN:
                        renderer.options_selection = (renderer.options_selection + 1) % 3;
                        return true;
                    case Keys.RIGHT:
                    case Keys.LEFT:
                        switch (renderer.options_selection) {
                            case 0:
                                renderer.toggle_fullscreen();
                                break;
                            case 1:
                                renderer.toggle_vsync();
                                break;
                        }
                        return true;
                    case Keys.ESCAPE:
                        Main.GameState = gamestate.TITLE_SCREEN;
                        return true;
                    case Keys.ENTER:
                        if (renderer.options_selection == 2) {
                            renderer.options_selection = 0;
                            Main.GameState = gamestate.TITLE_SCREEN;
                        }
                    default:
                        return true;
                    }
            case PAUSE:
                break;
            default:
                break;
        }

        return false;
    }
}