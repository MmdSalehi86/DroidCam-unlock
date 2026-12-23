package com.inmobi.media;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2959ne extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2985oe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2959ne(C2985oe c2985oe, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2985oe;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2959ne(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2959ne(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        if (this.a.f.e()) {
            C2985oe c2985oe = this.a;
            MediaPlayer mediaPlayer = c2985oe.c;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
            try {
                mediaPlayer.setVolume(1.0f, 1.0f);
            } catch (IllegalStateException unused) {
            }
            c2985oe.a(c2985oe.k, c2985oe.j);
            X4.a(c2985oe.e, c2985oe.b, new W1(1.0f, false));
            c2985oe.i = false;
        } else {
            this.a.a();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
