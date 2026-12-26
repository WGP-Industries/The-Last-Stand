package util;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import javax.sound.sampled.*;

public class SoundManager {

	// clip name, file
	private static final String[][] SOUNDS = {
			{ "background", "sounds/background.wav" },
			{ "hit", "sounds/HitSound.wav" },
			{ "appear", "sounds/HitSound2.wav" },
			{ "die", "sounds/ghost_die.wav" },
			{ "die2", "sounds/snake_die.wav" },
			{ "berserker_orc_die", "sounds/BerserkerOrc_die.wav" },
			{ "fire_imp_die", "sounds/FireImp_die.wav" },
			{ "healer_die", "sounds/Healer_die.wav" },
			{ "shadow_walker_die", "sounds/ShadowWalker_die.wav" },
			{ "shield_guardian_die", "sounds/ShieldGuardian_die.wav" },
			{ "slime_die", "sounds/slime_die.wav" },
			{ "shoot", "sounds/player_shoot.wav" },
			{ "heal", "sounds/Healer_die.wav" },
	};

	private final Map<String, Clip> clips = new HashMap<>();

	private static SoundManager instance = null;

	private float musicVolume = 1.0f;
	private float sfxVolume = 1.0f;
	private boolean musicMuted = false;
	private boolean sfxMuted = false;

	private SoundManager() {

		for (String[] sound : SOUNDS)
			clips.put(sound[0], loadClip(sound[1]));

		// Apply initial volume
		updateAllVolumes();
	}

	public static SoundManager getInstance() {

		if (instance == null)
			instance = new SoundManager();

		return instance;
	}

	private Clip loadClip(String fileName) {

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

	private Clip getClip(String title) {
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