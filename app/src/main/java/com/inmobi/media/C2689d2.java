package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2689d2 extends AbstractC2663c2 {
    public final BannerAdEventListener a;

    public C2689d2(BannerAdEventListener bannerAdEventListener) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bannerAdEventListener, "adEventListener");
        this.a = bannerAdEventListener;
    }

    @Override // com.inmobi.media.J
    public final void a(Object obj, Map map) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
        this.a.onAdClicked(inMobiBanner, map);
    }

    @Override // com.inmobi.media.J
    public final void b(Object obj, AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        this.a.onAdLoadSucceeded(inMobiBanner, adMetaInfo);
    }

    @Override // com.inmobi.media.J
    public final void a(Object obj, AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        this.a.onAdFetchSuccessful(inMobiBanner, adMetaInfo);
    }

    @Override // com.inmobi.media.J
    public final void a(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(AbstractC2663c2.class.getSimpleName(), "getSimpleName(...)");
        this.a.onAdLoadFailed(inMobiBanner, inMobiAdRequestStatus);
    }

    @Override // com.inmobi.media.J
    public final void a(Object obj, String str) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiBanner, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", BannerAdEventListener.class, InMobiBanner.class, String.class);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), this.a, inMobiBanner, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
