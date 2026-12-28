package com.radio.simulator;

import android.content.Intent;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionService;

public class RadioService extends MediaSessionService {

    private ExoPlayer player;
    private MediaSession session;

    @Override
    public void onCreate() {
        super.onCreate();
        player = new ExoPlayer.Builder(this).build();
        session = new MediaSession.Builder(this, player).build();
    }

    @Override
    public MediaSession onGetSession(MediaSession.ControllerInfo controllerInfo) {
        return session;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && "ACTION_PLAY".equals(intent.getAction())) {
            String url = intent.getStringExtra("url");
            String name = intent.getStringExtra("name");

            if (url != null) {
                MediaItem mediaItem = new MediaItem.Builder()
                        .setUri(url)
                        .setMediaMetadata(
                                new MediaMetadata.Builder()
                                        .setTitle(name)
                                        .build()
                        )
                        .build();

                player.setMediaItem(mediaItem);
                player.prepare();
                player.setPlayWhenReady(true);
                player.play();
            }
        } else if (intent != null && "ACTION_STOP".equals(intent.getAction())) {
            player.pause();
            player.stop();
        }

        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public void onDestroy() {
        if (session != null) {
            session.release();
        }
        if (player != null) {
            player.release();
        }
        super.onDestroy();
    }
}
