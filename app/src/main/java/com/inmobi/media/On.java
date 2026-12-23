package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.Surface;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class On {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final MediaPlayer b;
    public final C3239y9 c;
    public final AtomicBoolean d;
    public final ArrayList e;
    public final C2830ie f;
    public Surface g;
    public InterfaceC2810hk h;
    public final C3175vn i;
    public final Nn j;

    public On(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, MediaPlayer mediaPlayer, RelativeLayout relativeLayout, C3020pn c3020pn, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "mediaPlayer");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "mediaPlayerLayout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3020pn, "config");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = mediaPlayer;
        this.c = c3239y9;
        this.d = new AtomicBoolean(false);
        this.e = new ArrayList();
        Context context = relativeLayout.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        C3002p5 c3002p5 = new C3002p5(context);
        this.f = new C2830ie(c3002p5, relativeLayout, mediaPlayer, c3239y9);
        this.i = new C3175vn(interfaceC2206gwGPDjtfZsNJM, c3002p5, c3020pn.e);
        this.j = new Nn(this);
    }

    public final void a() {
        if (this.g != null && this.d.get()) {
            Ng ng = (Ng) this.i.d.getValue();
            ng.f.set(false);
            ng.a();
        } else {
            Ng ng2 = (Ng) this.i.d.getValue();
            ng2.b.setValue(EnumC2943mo.HIDDEN);
            ng2.f.set(true);
            P6.a(ng2.e);
            ng2.e = null;
        }
    }

    public final void b() {
        X4.a(this.e);
        C2830ie c2830ie = this.f;
        c2830ie.e = null;
        c2830ie.a.setSurfaceTextureListener(null);
        c2830ie.c.setOnVideoSizeChangedListener(null);
        Ng ng = (Ng) this.i.d.getValue();
        ng.f.set(true);
        P6.a(ng.e);
        ng.e = null;
        Surface surface = this.g;
        if (surface != null) {
            surface.release();
        }
        this.g = null;
        this.h = null;
    }
}
