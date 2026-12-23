package com.inmobi.media;

import android.view.Surface;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlaybackState;

/* JADX INFO: loaded from: classes3.dex */
public final class H7 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ V7 a;
    public final /* synthetic */ C2953n8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H7(vIEcrQTn viecrqtn, V7 v7, C2953n8 c2953n8) {
        super(2, viecrqtn);
        this.a = v7;
        this.b = c2953n8;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new H7(viecrqtn, this.a, this.b);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new H7((vIEcrQTn) obj2, this.a, this.b).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Surface surface;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        this.a.l.set(Jg.STATE_PREPARED);
        this.a.p.mo7341OXoBRSAaYbL(0L);
        C3186w8 c3186w8 = this.a.z;
        if (!c3186w8.g && (surface = c3186w8.e) != null) {
            c3186w8.g = true;
            c3186w8.b.mo7490puWeUzyhK(surface);
        }
        V7 v7 = this.a;
        HtmlVideoPlaybackState htmlVideoPlaybackState = new HtmlVideoPlaybackState();
        htmlVideoPlaybackState.setDuration(this.b.b / 1000.0f);
        htmlVideoPlaybackState.setVideoUrl(this.b.a);
        htmlVideoPlaybackState.setLatency(AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - this.a.u));
        htmlVideoPlaybackState.setMuted(this.a.y.e);
        EnumC3056r8[] enumC3056r8Arr = EnumC3056r8.a;
        htmlVideoPlaybackState.setState("ready");
        htmlVideoPlaybackState.setTime(this.a.p.getCurrentPosition() / 1000.0f);
        v7.a(new C2979o8(htmlVideoPlaybackState, this.b.c));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
