package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public final class Nn implements InterfaceC2784gk {
    public final /* synthetic */ On a;

    public Nn(On on) {
        this.a = on;
    }

    @Override // com.inmobi.media.InterfaceC2784gk
    public final void a(SurfaceTexture surfaceTexture) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(surfaceTexture, "surface");
        Surface surface = new Surface(surfaceTexture);
        On on = this.a;
        on.g = surface;
        MediaPlayer mediaPlayer = on.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
        try {
            mediaPlayer.setSurface(surface);
        } catch (IllegalStateException unused) {
        }
        this.a.a();
        InterfaceC2810hk interfaceC2810hk = this.a.h;
        if (interfaceC2810hk != null) {
            interfaceC2810hk.c();
        }
    }

    @Override // com.inmobi.media.InterfaceC2784gk
    public final void a() {
        Surface surface = this.a.g;
        if (surface != null) {
            surface.release();
        }
        On on = this.a;
        on.g = null;
        MediaPlayer mediaPlayer = on.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
        try {
            mediaPlayer.setSurface(null);
        } catch (IllegalStateException unused) {
        }
        this.a.a();
    }
}
