package com.inmobi.media;

import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class B8 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public /* synthetic */ Object a;
    public final /* synthetic */ D8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B8(D8 d8, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = d8;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        B8 b8 = new B8(this.b, viecrqtn);
        b8.a = obj;
        return b8;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        B8 b8 = new B8(this.b, (vIEcrQTn) obj2);
        b8.a = (AbstractC3045qm) obj;
        return b8.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jLongValue;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        AbstractC3045qm abstractC3045qm = (AbstractC3045qm) this.a;
        this.b.a(abstractC3045qm);
        Hi hi = this.b.b;
        if (hi != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3045qm, "mediaEvent");
            boolean z = abstractC3045qm instanceof C2901l8;
            String str = JmghxPSwNM.Plb;
            if (z) {
                HtmlVideoPlayerRequest htmlVideoPlayerRequest = ((C2901l8) abstractC3045qm).a;
                Map mapA = hi.a();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, htmlVideoPlayerRequest.getVideoFiles());
                jSONObject.put("autoplay", htmlVideoPlayerRequest.getConfig().getAutoplay());
                jSONObject.put("muted", htmlVideoPlayerRequest.getConfig().getMuted());
                mapA.put("payload", jSONObject.toString());
                C3172vk c3172vk = C3172vk.a;
                C3172vk.b("VideoLoadStarted", mapA, EnumC3276zk.SDK);
            } else if (abstractC3045qm instanceof C2979o8) {
                C2979o8 c2979o8 = (C2979o8) abstractC3045qm;
                Map mapA2 = hi.a();
                Long latency = c2979o8.a.getLatency();
                if (latency != null) {
                    jLongValue = latency.longValue();
                } else {
                    jLongValue = -1;
                }
                mapA2.put("latency", Long.valueOf(jLongValue));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("videoUrl", c2979o8.a.getVideoUrl());
                jSONObject2.put("cacheProgress", c2979o8.b);
                mapA2.put("payload", jSONObject2.toString());
                C3172vk c3172vk2 = C3172vk.a;
                C3172vk.b("VideoLoadSuccess", mapA2, EnumC3276zk.SDK);
            } else if (abstractC3045qm instanceof Jn) {
                Map mapA3 = hi.a();
                C3172vk c3172vk3 = C3172vk.a;
                C3172vk.b("VideoStart", mapA3, EnumC3276zk.SDK);
            } else if (abstractC3045qm instanceof Wm) {
                Map mapA4 = hi.a();
                C3172vk c3172vk4 = C3172vk.a;
                C3172vk.b("VideoFirstQuartile", mapA4, EnumC3276zk.SDK);
            } else if (abstractC3045qm instanceof Hn) {
                Map mapA5 = hi.a();
                C3172vk c3172vk5 = C3172vk.a;
                C3172vk.b("VideoSecondQuartile", mapA5, EnumC3276zk.SDK);
            } else if (abstractC3045qm instanceof Qn) {
                Map mapA6 = hi.a();
                C3172vk c3172vk6 = C3172vk.a;
                C3172vk.b("VideoThirdQuartile", mapA6, EnumC3276zk.SDK);
            } else if (abstractC3045qm instanceof C2993om) {
                Map mapA7 = hi.a();
                C3172vk c3172vk7 = C3172vk.a;
                C3172vk.b("VideoComplete", mapA7, EnumC3276zk.SDK);
            } else if (abstractC3045qm instanceof C2849j8) {
                C2849j8 c2849j8 = (C2849j8) abstractC3045qm;
                Map mapA8 = hi.a();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(str, c2849j8.a.getVideoFiles());
                mapA8.put("payload", jSONObject3.toString());
                mapA8.put("errorCode", Short.valueOf(c2849j8.b));
                C3172vk c3172vk8 = C3172vk.a;
                C3172vk.b("VideoLoadFailure", mapA8, EnumC3276zk.SDK);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
