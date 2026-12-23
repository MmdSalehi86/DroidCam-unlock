package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.C2985oe;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.inmobi.media.oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2985oe {
    public final RelativeLayout a;
    public final InterfaceC2206gwGPDjtfZsNJM b;
    public final MediaPlayer c;
    public final C3020pn d;
    public final com.dev47apps.obsdroidcam.S8 e;
    public final U1 f;
    public final RelativeLayout g;
    public final float h;
    public boolean i;
    public final C3053r5 j;
    public final C3053r5 k;
    public final An l;

    public C2985oe(RelativeLayout relativeLayout, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, MediaPlayer mediaPlayer, C3020pn c3020pn, com.dev47apps.obsdroidcam.S8 s8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "parentView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "mediaPlayer");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3020pn, "config");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s8, "mediaPlayerFlow");
        this.a = relativeLayout;
        this.b = interfaceC2206gwGPDjtfZsNJM;
        this.c = mediaPlayer;
        this.d = c3020pn;
        this.e = s8;
        Context context = relativeLayout.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        U1 u1 = new U1(context);
        this.f = u1;
        RelativeLayout relativeLayout2 = new RelativeLayout(relativeLayout.getContext());
        this.g = relativeLayout2;
        this.h = R5.b();
        this.l = new An(interfaceC2206gwGPDjtfZsNJM, relativeLayout2, c3020pn.c, s8);
        C2855je c2855je = new C2855je(this);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2855je, "listener");
        u1.c = new WeakReference(c2855je);
        Context context2 = relativeLayout2.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context2, "getContext(...)");
        this.j = new C3053r5(context2, (byte) 9, null);
        Context context3 = relativeLayout2.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context3, "getContext(...)");
        this.k = new C3053r5(context3, (byte) 10, null);
        b();
        relativeLayout2.setWillNotDraw(true);
        relativeLayout2.setBackgroundColor(0);
        AbstractC3046qn.a(mediaPlayer, u1);
    }

    public static final void a(C2985oe c2985oe, View view) {
        X4.a(c2985oe.b, new C2959ne(c2985oe, null));
    }

    public final void b() {
        this.j.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.BA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2985oe.a(this.f16527hKqkFVOX, view);
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.CA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2985oe.b(this.f16610hKqkFVOX, view);
            }
        });
    }

    public static final void b(C2985oe c2985oe, View view) {
        c2985oe.a();
        c2985oe.f.a();
    }

    public final void a() {
        MediaPlayer mediaPlayer = this.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
        try {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } catch (IllegalStateException unused) {
        }
        a(this.j, this.k);
        X4.a(this.e, this.b, new W1(0.0f, true));
        this.i = true;
    }

    public final void a(C3053r5 c3053r5, C3053r5 c3053r6) {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c3053r5.getParent(), this.g)) {
            return;
        }
        this.g.removeView(c3053r6);
        S1 s1 = this.d.d;
        float f = this.h;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3053r5, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s1, "audioConfig");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (s1.b * f), (int) (s1.c * f));
        int i = s1.e;
        if (i == 0) {
            layoutParams.addRule(9, -1);
            layoutParams.addRule(10, -1);
        } else if (i == 1) {
            layoutParams.addRule(11, -1);
            layoutParams.addRule(10, -1);
        } else if (i == 2) {
            layoutParams.addRule(9, -1);
            layoutParams.addRule(12, -1);
        } else if (i == 3) {
            layoutParams.addRule(11, -1);
            layoutParams.addRule(12, -1);
        }
        C2905lc c2905lc = s1.d;
        layoutParams.leftMargin = (int) (c2905lc.a * f);
        layoutParams.topMargin = (int) (c2905lc.b * f);
        layoutParams.rightMargin = (int) (c2905lc.c * f);
        layoutParams.bottomMargin = (int) (c2905lc.d * f);
        c3053r5.setLayoutParams(layoutParams);
        this.g.addView(c3053r5);
    }
}
