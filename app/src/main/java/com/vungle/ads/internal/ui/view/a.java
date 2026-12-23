package com.vungle.ads.internal.ui.view;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.N;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {
    public final WeakReference a;

    public a(d dVar) {
        N.m18278jtfZsNJMlC(dVar, "adVideoView");
        this.a = new WeakReference(dVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaPlayer mediaPlayer;
        d dVar = (d) this.a.get();
        if (dVar == null) {
            return;
        }
        dVar.b();
        if (!dVar.i.get() || (mediaPlayer = dVar.g) == null || !mediaPlayer.isPlaying() || dVar.q) {
            return;
        }
        dVar.w.postDelayed(this, 1000L);
    }
}
