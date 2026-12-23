package com.inmobi.media;

import android.content.Context;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlayer;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.inmobi.media.w8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3186w8 {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final ExoPlayer b;
    public final ArrayList c;
    public final X7 d;
    public Surface e;
    public InterfaceC2810hk f;
    public boolean g;
    public final C3160v8 h;

    public C3186w8(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, ExoPlayer exoPlayer, K1 k1, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(exoPlayer, "mediaPlayer");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(k1, "mediaPlayerLayout");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = exoPlayer;
        this.c = new ArrayList();
        Context context = k1.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        this.d = new X7(new C3002p5(context), k1, exoPlayer, interfaceC3213x9);
        this.h = new C3160v8(this);
    }

    public final void a() {
        X4.a(this.c);
        X7 x7 = this.d;
        x7.e = null;
        x7.a.setSurfaceTextureListener(null);
        Surface surface = this.e;
        if (surface != null) {
            surface.release();
        }
        this.e = null;
        this.f = null;
    }
}
