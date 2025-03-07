package application;

import javax.sound.sampled.*;

import logic.GameLogic;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Sound {

	private Clip clip;
	private FloatControl volumeControl;
	private String SoundURL;

	public Sound(String filePath) {
		try {
			this.SoundURL = filePath;
			InputStream audioSrc = getClass().getResourceAsStream(SoundURL);

			BufferedInputStream bufferedIn = new BufferedInputStream(audioSrc); // Fix mark/reset issue
			AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn); // Now works!

			clip = AudioSystem.getClip();
			clip.open(audioStream);

			volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
		} catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
			e.printStackTrace();
		}
	}

	public void play() {
		if (clip != null) {
			clip.loop(Clip.LOOP_CONTINUOUSLY); // Loop the music indefinitely
			clip.start();
		}
	}

	public void playSingleByPart() {

		new Thread(() -> {
			try {
				InputStream audioSrc = getClass().getResourceAsStream(SoundURL);

				BufferedInputStream bufferedIn = new BufferedInputStream(audioSrc); // Fix mark/reset issue
				AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn); // Now works!

				Clip clip = AudioSystem.getClip();
				clip.open(audioStream);

				FloatControl volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
				float min = volume.getMinimum(); // Typically -80.0f
				float max = volume.getMaximum(); // Typically 6.0f
				float currentVolume = (volumeControl != null) ? volumeControl.getValue() : 0.0f; // Get stored volume
				currentVolume = Math.max(min, Math.min(max, currentVolume)); // Ensure valid range
				volume.setValue(currentVolume); // Set volume

				clip.start(); // Play sound once
			} catch (Exception e) {
				e.printStackTrace();
			}
		}).start();
	}

	public void playSingle() {
		if (GameLogic.isGameOver()) {
			return;
		}

		new Thread(() -> {
			try {
				InputStream audioSrc = getClass().getResourceAsStream(SoundURL);

				BufferedInputStream bufferedIn = new BufferedInputStream(audioSrc); // Fix mark/reset issue
				AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn); // Now works!

				Clip clip = AudioSystem.getClip();
				clip.open(audioStream);

				FloatControl volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
				float min = volume.getMinimum(); // Typically -80.0f
				float max = volume.getMaximum(); // Typically 6.0f
				float currentVolume = (volumeControl != null) ? volumeControl.getValue() : 0.0f; // Get stored volume
				currentVolume = Math.max(min, Math.min(max, currentVolume)); // Ensure valid range
				volume.setValue(currentVolume); // Set volume

				clip.start(); // Play sound once
			} catch (Exception e) {
				e.printStackTrace();
			}
		}).start();
	}

	public void stop() {
		if (clip != null) {
			clip.stop();
		}
	}

	public void setVolume(float level) {
		if (volumeControl != null) {
			// Ensure the volume is within the valid range
			float min = volumeControl.getMinimum(); // Usually -80.0f
			float max = volumeControl.getMaximum(); // Usually 6.0f
//	        level = Math.max(min, Math.min(max, level)); // Clamp value

			if (level == 0) {
				volumeControl.setValue(min); // Mute at lowest level
			} else {
				// Convert to logarithmic scale (avoid log(0) error)
				float dB = (float) (Math.log10(level) * 20); // Logarithmic scaling
				dB = Math.max(min, Math.min(max, dB)); // Ensure within range

				volumeControl.setValue(dB);
			}
		} else {
			System.err.println("Volume control is not available.");
		}
	}
}
