package com.inmobi.media;

import android.app.KeyguardManager;
import android.content.Context;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.PowerManager;
import com.dev47apps.obsdroidcam.AbstractC1013oB;

/* JADX INFO: renamed from: com.inmobi.media.qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3046qn {
    public static final boolean a(Context context, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "<this>");
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager == null) {
            return false;
        }
        Object systemService2 = context.getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService2 instanceof KeyguardManager ? (KeyguardManager) systemService2 : null;
        if (keyguardManager == null) {
            return false;
        }
        return powerManager.isInteractive() && (z || !keyguardManager.isKeyguardLocked());
    }

    public static final MediaPlayer a(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC1013oB.m21013zyhKqkFVOX(context);
        }
        return new MediaPlayer();
    }

    public static final void a(MediaPlayer mediaPlayer, U1 u1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(u1, "audioFocusManager");
        if (Build.VERSION.SDK_INT >= 26) {
            mediaPlayer.setAudioAttributes(u1.d);
        } else {
            mediaPlayer.setAudioStreamType(3);
        }
    }
}
