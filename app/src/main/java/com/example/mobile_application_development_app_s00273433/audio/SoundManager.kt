package com.example.mobile_application_development_app_s00273433.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import com.example.mobile_application_development_app_s00273433.R
import com.example.mobile_application_development_app_s00273433.game.GameEngine
import com.example.mobile_application_development_app_s00273433.game.GameEngine.GameEvent


class SoundManager(context: Context) {
    //sound works in a very similar way to Unity
    //mediaplayer for songs and soundpool for effects

    private val soundPool = SoundPool.Builder()
        .setMaxStreams(8) //caps simultaneous plays allowed but reserves memory
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
        )
        .build()

    private val soundIds: Map<GameEngine.GameEvent, Int> = mapOf(
        GameEngine.GameEvent.DROP to soundPool.load(context, R.raw.sfx_drop, 1),
        GameEngine.GameEvent.DELIVER to soundPool.load(context, R.raw.sfx_deliver, 1),
        GameEngine.GameEvent.MISS to soundPool.load(context, R.raw.sfx_miss, 1),
        GameEngine.GameEvent.HIT to soundPool.load(context, R.raw.sfx_hit, 1),
        GameEngine.GameEvent.CRASH to soundPool.load(context, R.raw.sfx_crash, 1),
    )

    private val music: MediaPlayer? = MediaPlayer.create(context, R.raw.music)?.apply {isLooping = true
    }

    var musicVolume = 0.7f
        set(value) {
            field = value
            music?.setVolume(value, value)
        }

    var sfxVolume = 1f

    fun playSound(event: GameEngine.GameEvent) {
        soundIds[event]?.let { soundId ->
            soundPool.play(soundId, sfxVolume, sfxVolume, 1, 0, 1f)
        }
    }

    fun startMusic(){
        music?.let {
            it.setVolume(musicVolume, musicVolume)
            if(!it.isPlaying) it.start()
        }
    }

    fun pauseMusic() {
        music?.let {if (it.isPlaying) it.pause()}
    }

    fun release() {
        music?.release()
        soundPool.release()
    }
}
