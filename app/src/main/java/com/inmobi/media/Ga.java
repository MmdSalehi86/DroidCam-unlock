package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;

/* JADX INFO: loaded from: classes3.dex */
public final class Ga extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Ha a;
    public final /* synthetic */ VideoViewPosition b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ga(Ha ha, VideoViewPosition videoViewPosition, String str, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = ha;
        this.b = videoViewPosition;
        this.c = str;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ga(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Ga) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a.a;
        VideoViewPosition videoViewPosition = this.b;
        String str = this.c;
        gestureDetectorOnGestureListenerC3222xi.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoViewPosition, "videoViewPosition");
        D8 d8 = gestureDetectorOnGestureListenerC3222xi.Z0;
        if (d8 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoViewPosition, "newVideoViewPosition");
            if (!d8.g.get()) {
                A8[] a8Arr = {A8.LOADED, A8.PLAYING, A8.f, A8.COMPLETED};
                EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
                if (D8.a(d8, a8Arr, "updateVideoPlayerPosition", "updateVideoPosition", null, 8)) {
                    d8.k.a(videoViewPosition);
                }
            }
            gestureDetectorOnGestureListenerC3222xi.a(EnumC3212x8.VIDEO_PLAYER_POSITION_UPDATED, str);
        } else {
            EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_COMMAND_ERROR;
            EnumC2824i8[] enumC2824i8Arr2 = EnumC2824i8.a;
            C2746f8 c2746f8 = new C2746f8((Object) str);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2746f8, "obj");
            gestureDetectorOnGestureListenerC3222xi.a(enumC3212x8, AbstractC3240ya.a(c2746f8, C2746f8.class));
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
