package com.inmobi.media;

import android.view.OrientationEventListener;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.C1642zyhKq;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class X8 extends OrientationEventListener {
    public static final /* synthetic */ com.dev47apps.obsdroidcam.R1[] d = {AbstractC0399af.m19665oBRSAaY(new com.dev47apps.obsdroidcam.P8(X8.class, "currentOrientation", "getCurrentOrientation()Lcom/inmobi/ads/rendering/orientation/Orientation;", 0))};
    public final InMobiAdActivity a;
    public final HashSet b;
    public final W8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X8(InMobiAdActivity inMobiAdActivity) {
        super(inMobiAdActivity);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdActivity, "activity");
        this.a = inMobiAdActivity;
        this.b = new HashSet();
        C1642zyhKq c1642zyhKq = C1642zyhKq.f20912zyhKqkFVOX;
        this.c = new W8(Uf.a(R5.g()), this);
    }

    public final void a(Vf vf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vf, "orientationProperties");
        try {
            if (vf.a) {
                this.a.setRequestedOrientation(13);
                return;
            }
            String str = vf.b;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "landscape")) {
                this.a.setRequestedOrientation(6);
            } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "portrait")) {
                this.a.setRequestedOrientation(7);
            } else {
                this.a.setRequestedOrientation(13);
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void b() {
        int i = this.a.getResources().getConfiguration().orientation;
        byte bG = R5.g();
        int i2 = 1;
        if (bG != 1 && bG != 2 && (bG == 3 || bG == 4)) {
            i2 = 2;
        }
        if (i == i2) {
            this.c.setValue(this, d[0], Uf.a(R5.g()));
        }
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        b();
    }

    public final void a() {
        if (this.b.isEmpty()) {
            disable();
        } else {
            enable();
        }
    }
}
