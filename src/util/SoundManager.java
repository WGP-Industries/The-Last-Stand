package util;

import java.io.*;
import java.util.HashMap;
import javax.sound.sampled.*;

public class SoundManager {

	private HashMap<String, Clip> clips;

	private static SoundManager instance = null;

	private float musicVolume = 1.0f;
	private float sfxVolume = 1.0f;
	private boolean musicMuted = false;
	private boolean sfxMuted = false;

	private SoundManager() {

		clips = new HashMap<String, Clip>();

		Clip clip = loadClip("sounds/background.wav");
		clips.put("background", clip);

		clip = loadClip("sounds/hitSound.wav");
		clips.put("hit", clip);

		clip = loadClip("sounds/hitSound2.wav");
		clips.put("appear", clip);

		clip = loadClip("sounds/ghost_die.wav");
		clips.put("die", clip);

		clip = loadClip("sounds/snake_die.wav");
		clips.put("die2", clip);

		clip = loadClip("sounds/BerserkerOrc_die.wav");
		clips.put("berserker_orc_die", clip);

		clip = loadClip("sounds/FireImp_die.wav");
		clips.put("fire_imp_die", clip);

		clip = loadClip("sounds/Healer_die.wav");
		clips.put("healer_die", clip);

		clip = loadClip("sounds/ShadowWalker_die.wav");
		clips.put("shadow_walker_die", clip);

		clip = loadClip("sounds/ShieldGuardian_die.wav");
		clips.put("shield_guardian_die", clip);

		clip = loadClip("sounds/slime_die.wav");
		clips.put("slime_die", clip);

		clip = loadClip("sounds/player_shoot.wav");
		clips.put("shoot", clip);

		// Apply initial volume
		updateAllVolumes();
	}

	public static SoundManager getInstance() {

		if (instance == null)
			instance = new SoundManager();

		return instance;
	}

	public Clip loadClip(String fileName) {

		AudioInputStream audioIn;
		Clip clip = null;

		try {

			File file = new File(fileName);

			audioIn = AudioSystem.getAudioInputStream(
					file.toURI().toURL());

			clip = AudioSystem.getClip();
			clip.open(audioIn);

		} catch (Exception e) {

			System.out.println("Error opening sound files: " + e);
		}

		return clip;
	}

	public Clip getClip(String title) {
		return clips.get(title);
	}

	public void playClip(String title, boolean looping) {

		Clip clip = getClip(title);

		if (clip != null) {

			clip.setFramePosition(0);

			if (looping)
				clip.loop(Clip.LOOP_CONTINUOUSLY);
			else
				clip.start();
		}
	}

	public void stopClip(String title) {

		Clip clip = getClip(title);

		if (clip != null)
			clip.stop();
	}

	// -----------------------------
	// VOLUME
	// -----------------------------

	public void setMusicVolume(float volume) {

		musicVolume = clamp(volume);
		applyMusicVolume();
	}

	public void setSfxVolume(float volume) {

		sfxVolume = clamp(volume);
		applySfxVolume();
	}

	public float getMusicVolume() {
		return musicVolume;
	}

	public float getSfxVolume() {
		return sfxVolume;
	}

	// -----------------------------
	// MUTE
	// -----------------------------

	// Music and SFX mute separately; slider levels are kept
	public void toggleMusicMuted() {
		musicMuted = !musicMuted;
		applyMusicVolume();
	}

	public void toggleSfxMuted() {
		sfxMuted = !sfxMuted;
		applySfxVolume();
	}

	public boolean isMusicMuted() {
		return musicMuted;
	}

	public boolean isSfxMuted() {
		return sfxMuted;
	}

	private void applyMusicVolume() {
		setClipVolume(clips.get("background"), musicMuted ? 0.0f : musicVolume);
	}

	private void applySfxVolume() {
		float effective = sfxMuted ? 0.0f : sfxVolume;
		for (String title : clips.keySet()) {
			if (!title.equals("background")) {
				setClipVolume(clips.get(title), effective);
			}
		}
	}

	private float clamp(float volume) {

		if (volume < 0.0f)
			return 0.0f;

		if (volume > 1.0f)
			return 1.0f;

		return volume;
	}

	private void setClipVolume(Clip clip, float volume) {

		if (clip == null)
			return;

		try {

			FloatControl gainControl = (FloatControl) clip.getControl(
					FloatControl.Type.MASTER_GAIN);

			if (volume == 0) {

				gainControl.setValue(
						gainControl.getMinimum());

			} else {

				float dB = (float) (20.0 * Math.log10(volume));

				dB = Math.max(
						gainControl.getMinimum(),
						Math.min(
								gainControl.getMaximum(),
								dB));

				gainControl.setValue(dB);
			}

		} catch (Exception e) {

			System.out.println(
					"Unable to change volume: " + e);
		}
	}

	private void updateAllVolumes() {

		applyMusicVolume();
		applySfxVolume();
	}
}