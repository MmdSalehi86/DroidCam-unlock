package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;

/* JADX INFO: renamed from: com.inmobi.media.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2752fe implements InterfaceC2810hk {
    public final /* synthetic */ C2778ge a;

    public C2752fe(C2778ge c2778ge) {
        this.a = c2778ge;
    }

    @Override // com.inmobi.media.InterfaceC2810hk
    public final void a() {
        C2778ge c2778ge = this.a;
        Jg jg = c2778ge.g;
        if (jg == Jg.STATE_PAUSED || jg == Jg.STATE_PREPARED) {
            Context context = c2778ge.i.getContext();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
            if (AbstractC3046qn.a(context, c2778ge.b.a)) {
                C2985oe c2985oe = c2778ge.k;
                X4.a(c2985oe.b, new C2933me(c2985oe, null));
                c2778ge.l.b();
                MediaPlayer mediaPlayer = c2778ge.j;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
                try {
                    mediaPlayer.start();
                } catch (IllegalStateException unused) {
                }
                X4.a(c2778ge.h, c2778ge.a, new Gn(c2778ge.j.getCurrentPosition()));
                c2778ge.g = Jg.STATE_PLAYING;
            }
        }
    }

    @Override // com.inmobi.media.InterfaceC2810hk
    public final void b() {
        C2778ge c2778ge = this.a;
        if (c2778ge.g != Jg.STATE_PLAYING) {
            return;
        }
        MediaPlayer mediaPlayer = c2778ge.j;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
        try {
            mediaPlayer.pause();
        } catch (IllegalStateException unused) {
        }
        c2778ge.l.c();
        C2985oe c2985oe = c2778ge.k;
        X4.a(c2985oe.b, new C2907le(c2985oe, null));
        X4.a(c2778ge.h, c2778ge.a, new C2968nn(c2778ge.j.getCurrentPosition()));
        c2778ge.g = Jg.STATE_PAUSED;
    }

    @Override // com.inmobi.media.InterfaceC2810hk
    public final void c() {
        C2778ge c2778ge = this.a;
        if (c2778ge.g != Jg.STATE_PLAYBACK_COMPLETED) {
            return;
        }
        MediaPlayer mediaPlayer = c2778ge.j;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
        try {
            mediaPlayer.seekTo(0);
        } catch (IllegalStateException unused) {
        }
    }
}
