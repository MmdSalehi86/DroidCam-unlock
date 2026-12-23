package com.inmobi.media;

import android.media.MediaPlayer;

/* JADX INFO: renamed from: com.inmobi.media.je, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2855je implements T1 {
    public final /* synthetic */ C2985oe a;

    public C2855je(C2985oe c2985oe) {
        this.a = c2985oe;
    }

    @Override // com.inmobi.media.T1
    public final void a() {
        this.a.a();
    }

    @Override // com.inmobi.media.T1
    public final void b() {
        C2985oe c2985oe = this.a;
        MediaPlayer mediaPlayer = c2985oe.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
        try {
            mediaPlayer.setVolume(1.0f, 1.0f);
        } catch (IllegalStateException unused) {
        }
        c2985oe.a(c2985oe.k, c2985oe.j);
        X4.a(c2985oe.e, c2985oe.b, new W1(1.0f, false));
        c2985oe.i = false;
    }
}
