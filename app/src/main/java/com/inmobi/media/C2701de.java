package com.inmobi.media;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.de, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2701de extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2778ge a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2701de(C2778ge c2778ge, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2778ge;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2701de(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2701de(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C2778ge c2778ge = this.a;
        if (c2778ge.b.b) {
            En en = c2778ge.l;
            en.c();
            en.g = -1;
            en.b();
            MediaPlayer mediaPlayer = this.a.j;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
            try {
                mediaPlayer.seekTo(0);
            } catch (IllegalStateException unused) {
            }
            MediaPlayer mediaPlayer2 = this.a.j;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer2, "<this>");
            try {
                mediaPlayer2.start();
            } catch (IllegalStateException unused2) {
            }
        } else {
            c2778ge.l.c();
            Ng ng = (Ng) this.a.m.i.d.getValue();
            ng.f.set(true);
            P6.a(ng.e);
            ng.e = null;
            this.a.g = Jg.STATE_PLAYBACK_COMPLETED;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
