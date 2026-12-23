package com.inmobi.media;

import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.videoPlayer.model.HtmlVideoFile;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Ba extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Ha a;
    public final /* synthetic */ HtmlVideoPlayerRequest b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ba(Ha ha, HtmlVideoPlayerRequest htmlVideoPlayerRequest, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = ha;
        this.b = htmlVideoPlayerRequest;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ba(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Ba(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0178  */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC3213x9 interfaceC3213x9;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a.a;
        HtmlVideoPlayerRequest htmlVideoPlayerRequest = this.b;
        gestureDetectorOnGestureListenerC3222xi.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlayerRequest, "requestConfig");
        InterfaceC3213x9 interfaceC3213x10 = gestureDetectorOnGestureListenerC3222xi.i;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).b("HtmlVideoPlayer", "loadVideoPlayer");
        }
        if (gestureDetectorOnGestureListenerC3222xi.getAdConfig().getHybridNative().getIsEnabled()) {
            String maxSupportedPlayerVersion = gestureDetectorOnGestureListenerC3222xi.getAdConfig().getHybridNative().getMaxSupportedPlayerVersion();
            Hi hi = gestureDetectorOnGestureListenerC3222xi.e0;
            try {
                AbstractC3071rn.a(maxSupportedPlayerVersion);
                gestureDetectorOnGestureListenerC3222xi.a1 = true;
                gestureDetectorOnGestureListenerC3222xi.Z0 = new D8(gestureDetectorOnGestureListenerC3222xi, gestureDetectorOnGestureListenerC3222xi.getAdConfig().getHybridNative(), htmlVideoPlayerRequest, gestureDetectorOnGestureListenerC3222xi.b1, gestureDetectorOnGestureListenerC3222xi.e0, gestureDetectorOnGestureListenerC3222xi.i);
                EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_PLAYER_CREATED;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlayerRequest, "obj");
                gestureDetectorOnGestureListenerC3222xi.a(enumC3212x8, AbstractC3240ya.a(htmlVideoPlayerRequest, HtmlVideoPlayerRequest.class));
                D8 d8 = gestureDetectorOnGestureListenerC3222xi.Z0;
                if (d8 != null) {
                    C3015pi c3015pi = new C3015pi(gestureDetectorOnGestureListenerC3222xi);
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3015pi, "videoLoadListener");
                    if (!d8.g.get()) {
                        HtmlVideoPlayerRequest htmlVideoPlayerRequest2 = d8.a;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(htmlVideoPlayerRequest2, "obj");
                        String strValueOf = String.valueOf(AbstractC3240ya.a(htmlVideoPlayerRequest2, HtmlVideoPlayerRequest.class));
                        A8[] a8Arr = {A8.INIT};
                        EnumC2824i8[] enumC2824i8Arr = EnumC2824i8.a;
                        if (d8.a(a8Arr, "createVideoPlayer", strValueOf, A8.LOADING)) {
                            InterfaceC3213x9 interfaceC3213x11 = d8.c;
                            if (interfaceC3213x11 != null) {
                                ((C3239y9) interfaceC3213x11).b("HybridVideoPlayerHandler", "load called with video files");
                            }
                            d8.m = c3015pi;
                            if (d8.f == null) {
                                d8.f = jtfZsNJMl.m22699zyhKqkFVOX(jtfZsNJMl.m22689ixm(d8.k.C, new B8(d8, null)), d8.e);
                            }
                            V7 v7 = d8.k;
                            if (!v7.h.get()) {
                                v7.a(new C2901l8(v7.a));
                                if (v7.b() == Jg.STATE_INITIALIZED) {
                                    v7.l.set(Jg.STATE_PREPARING);
                                    v7.s.clear();
                                    v7.s.addAll(v7.a.getVideoFiles());
                                    List list = v7.s;
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((HtmlVideoFile) it.next()).getUrl());
                                    }
                                    if (arrayList.isEmpty()) {
                                        v7.a(new C2875k8(Zm.NO_URL_FOUND));
                                    } else {
                                        v7.v = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(v7.c, null, null, new K7(v7, arrayList, null), 3, null);
                                    }
                                } else {
                                    v7.a(new C2875k8(Zm.INVALID_STATE));
                                }
                            }
                        }
                    }
                }
                gestureDetectorOnGestureListenerC3222xi.getViewableAd();
            } catch (Ig e) {
                if (hi != null) {
                    hi.a(e.a);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(OinyKsWeRKQE.KccsYiEXKmywc, "Hybrid video is not supported on this device.");
                EnumC2824i8[] enumC2824i8Arr2 = EnumC2824i8.a;
                jSONObject.put("jsCommand", "createVideoPlayer");
                gestureDetectorOnGestureListenerC3222xi.a(EnumC3212x8.VIDEO_COMMAND_ERROR, jSONObject);
                interfaceC3213x9 = gestureDetectorOnGestureListenerC3222xi.i;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).b("HtmlVideoPlayer", "Cannot play hybrid video");
                }
            }
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(OinyKsWeRKQE.KccsYiEXKmywc, "Hybrid video is not supported on this device.");
            EnumC2824i8[] enumC2824i8Arr3 = EnumC2824i8.a;
            jSONObject2.put("jsCommand", "createVideoPlayer");
            gestureDetectorOnGestureListenerC3222xi.a(EnumC3212x8.VIDEO_COMMAND_ERROR, jSONObject2);
            interfaceC3213x9 = gestureDetectorOnGestureListenerC3222xi.i;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("HtmlVideoPlayer", "Cannot play hybrid video");
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
