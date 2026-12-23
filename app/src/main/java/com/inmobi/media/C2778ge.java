package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC1298ui;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2778ge implements InterfaceC3060rc {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final C3020pn b;
    public final C3239y9 c;
    public final ArrayList d;
    public final InterfaceC2206gwGPDjtfZsNJM e;
    public final AtomicBoolean f;
    public Jg g;
    public final com.dev47apps.obsdroidcam.S8 h;
    public final RelativeLayout i;
    public final MediaPlayer j;
    public final C2985oe k;
    public final En l;
    public final On m;
    public final C2752fe n;
    public final com.dev47apps.obsdroidcam.S8 o;

    public C2778ge(Context context, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, C3020pn c3020pn, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3020pn, "config");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = c3020pn;
        this.c = c3239y9;
        this.d = new ArrayList();
        this.e = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null).plus(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy()));
        this.f = new AtomicBoolean(false);
        this.g = Jg.STATE_INITIALIZED;
        com.dev47apps.obsdroidcam.S8 s8M21604EcrQTnpuWeUzy = AbstractC1298ui.m21604EcrQTnpuWeUzy(0, 0, null, 7, null);
        this.h = s8M21604EcrQTnpuWeUzy;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.i = relativeLayout;
        Context context2 = relativeLayout.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context2, "getContext(...)");
        MediaPlayer mediaPlayerA = AbstractC3046qn.a(context2);
        this.j = mediaPlayerA;
        this.k = new C2985oe(relativeLayout, interfaceC2206gwGPDjtfZsNJM, mediaPlayerA, c3020pn, s8M21604EcrQTnpuWeUzy);
        this.l = new En(mediaPlayerA, interfaceC2206gwGPDjtfZsNJM, c3020pn.c.f, s8M21604EcrQTnpuWeUzy);
        this.m = new On(interfaceC2206gwGPDjtfZsNJM, mediaPlayerA, relativeLayout, c3020pn, c3239y9);
        this.n = new C2752fe(this);
        this.o = s8M21604EcrQTnpuWeUzy;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ArrayList arrayList, AbstractC1771ixm abstractC1771ixm) {
        C2726ee c2726ee;
        if (abstractC1771ixm instanceof C2726ee) {
            c2726ee = (C2726ee) abstractC1771ixm;
            int i = c2726ee.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2726ee.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2726ee = new C2726ee(this, abstractC1771ixm);
            }
        } else {
            c2726ee = new C2726ee(this, abstractC1771ixm);
        }
        Object objA = c2726ee.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2726ee.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            if (this.g != Jg.STATE_INITIALIZED) {
                throw new C3035qc();
            }
            this.g = Jg.STATE_PREPARING;
            X4.a(this.h, this.a, C2632an.a);
            C3239y9 c3239y9 = this.c;
            if (c3239y9 != null) {
                c3239y9.a("NativeMediaPlayer", "Media Player Load started");
            }
            MediaPlayer mediaPlayer = this.j;
            C3239y9 c3239y10 = this.c;
            c2726ee.c = 1;
            objA = AbstractC2916ln.a(mediaPlayer, arrayList, c3239y10, c2726ee);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        AbstractC2658bn abstractC2658bn = (AbstractC2658bn) objA;
        C3239y9 c3239y11 = this.c;
        if (c3239y11 != null) {
            c3239y11.a("NativeMediaPlayer", "Media Player Load Status " + abstractC2658bn);
        }
        if (!(abstractC2658bn instanceof C2684cn)) {
            if (!(abstractC2658bn instanceof Ym)) {
                throw new C0572ea();
            }
            this.g = Jg.STATE_ERROR;
            X4.a(this.h, this.a, new C3019pm());
            throw new C3035qc();
        }
        X4.a(this.h, this.a, new C2710dn(((C2684cn) abstractC2658bn).a));
        this.g = Jg.STATE_PREPARED;
        MediaPlayer mediaPlayer2 = this.j;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer2, "<this>");
        try {
            mediaPlayer2.seekTo(0);
        } catch (IllegalStateException unused) {
        }
        On on = this.m;
        C2752fe c2752fe = this.n;
        on.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2752fe, "surfaceViewabilityListener");
        X4.a(on.a, new Kn(on, c2752fe, null));
        C2985oe c2985oe = this.k;
        X4.a(c2985oe.b, new C2881ke(c2985oe, null));
        return this.i;
    }

    public final void a() {
        if (this.f.compareAndSet(false, true)) {
            C3239y9 c3239y9 = this.c;
            if (c3239y9 != null) {
                c3239y9.a("NativeMediaPlayer", "destroy called");
            }
            this.g = Jg.STATE_DESTROYED;
            X4.a(this.d);
            this.m.b();
            C2985oe c2985oe = this.k;
            c2985oe.g.removeAllViews();
            c2985oe.f.d();
            this.l.c();
            this.i.removeAllViews();
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.e, null, null, new C2675ce(this, null), 3, null);
        }
    }
}
