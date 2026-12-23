package com.inmobi.media;

import android.media.MediaPlayer;
import android.widget.RelativeLayout;
import com.inmobi.media.C2830ie;

/* JADX INFO: renamed from: com.inmobi.media.ie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2830ie {
    public final C3002p5 a;
    public final RelativeLayout b;
    public final MediaPlayer c;
    public final C3239y9 d;
    public InterfaceC2784gk e;

    public C2830ie(C3002p5 c3002p5, RelativeLayout relativeLayout, MediaPlayer mediaPlayer, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3002p5, "textureView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "parentView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "mediaPlayer");
        this.a = c3002p5;
        this.b = relativeLayout;
        this.c = mediaPlayer;
        this.d = c3239y9;
    }

    public final void a(InterfaceC2784gk interfaceC2784gk) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2784gk, "surfaceTextureListener");
        this.e = interfaceC2784gk;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        this.b.addView(this.a, layoutParams);
        a();
        int videoWidth = this.c.getVideoWidth();
        int videoHeight = this.c.getVideoHeight();
        if (videoHeight == 0) {
            this.a.setAspectRatio(1.0f);
        } else {
            this.a.setAspectRatio(videoWidth / videoHeight);
        }
        this.a.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC2804he(this));
    }

    public final void a() {
        this.c.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.dev47apps.obsdroidcam.ux
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                C2830ie.a(this.f20135hKqkFVOX, mediaPlayer, i, i2);
            }
        });
    }

    public static final void a(C2830ie c2830ie, MediaPlayer mediaPlayer, int i, int i2) {
        C3239y9 c3239y9 = c2830ie.d;
        if (c3239y9 != null) {
            c3239y9.a("NativePlayerTextureManager", "Video Size Changed: " + i + " x " + i2);
        }
        int videoWidth = c2830ie.c.getVideoWidth();
        int videoHeight = c2830ie.c.getVideoHeight();
        if (videoHeight == 0) {
            c2830ie.a.setAspectRatio(1.0f);
        } else {
            c2830ie.a.setAspectRatio(videoWidth / videoHeight);
        }
    }
}
