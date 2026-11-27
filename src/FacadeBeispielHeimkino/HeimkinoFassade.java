package FacadeBeispielHeimkino;

public class HeimkinoFassade {
    private final Fernseher fernseher;
    private final Soundsystem soundsystem;
    private final BluRayPlayer player;

    public HeimkinoFassade(Fernseher fernseher, Soundsystem soundsystem, BluRayPlayer player) {
        this.fernseher = fernseher;
        this.soundsystem = soundsystem;
        this.player = player;
    }

    public void filmStarten(String film) {
        fernseher.einschalten();
        soundsystem.einschalten();
        soundsystem.lautstaerkeSetzen(20);
        player.einschalten();
        player.filmAbspielen(film);
    }
}
