package com.inmobi.media;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2907le extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2985oe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2907le(C2985oe c2985oe, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2985oe;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2907le(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2907le(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        this.a.g.setActivated(false);
        this.a.g.setFocusable(false);
        MediaPlayer mediaPlayer = this.a.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
        try {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } catch (IllegalStateException unused) {
        }
        this.a.f.a();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
