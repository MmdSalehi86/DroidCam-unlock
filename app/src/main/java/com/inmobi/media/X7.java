package com.inmobi.media;

import android.widget.FrameLayout;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: loaded from: classes3.dex */
public final class X7 {
    public final C3002p5 a;
    public final K1 b;
    public final ExoPlayer c;
    public final InterfaceC3213x9 d;
    public InterfaceC2784gk e;

    public X7(C3002p5 c3002p5, K1 k1, ExoPlayer exoPlayer, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3002p5, "textureView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(k1, "parentView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(exoPlayer, "mediaPlayer");
        this.a = c3002p5;
        this.b = k1;
        this.c = exoPlayer;
        this.d = interfaceC3213x9;
    }

    public final void a(int i, int i2) {
        InterfaceC3213x9 interfaceC3213x9 = this.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("HtmlPlayerTextureManager", "Video Size Changed: " + i + " x " + i2);
        }
        int i3 = this.c.mo7488RSAaYbLdHgwGP().f7968zyhKqkFVOX;
        int i4 = this.c.mo7488RSAaYbLdHgwGP().f7965EcrQTnpuWeUzy;
        if (i4 == 0) {
            this.a.setAspectRatio(1.0f);
        } else {
            this.a.setAspectRatio(i3 / i4);
        }
    }

    public final void a(InterfaceC2784gk interfaceC2784gk) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2784gk, "surfaceTextureListener");
        this.e = interfaceC2784gk;
        this.b.addView(this.a, new FrameLayout.LayoutParams(-1, -1));
        int i = this.c.mo7488RSAaYbLdHgwGP().f7968zyhKqkFVOX;
        int i2 = this.c.mo7488RSAaYbLdHgwGP().f7965EcrQTnpuWeUzy;
        if (i2 == 0) {
            this.a.setAspectRatio(1.0f);
        } else {
            this.a.setAspectRatio(i / i2);
        }
        this.a.setSurfaceTextureListener(new W7(this));
    }
}
