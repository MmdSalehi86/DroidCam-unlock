package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3136ua extends AbstractC3110ta {
    public final InterstitialAdEventListener a;

    public C3136ua(InterstitialAdEventListener interstitialAdEventListener) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interstitialAdEventListener, "adEventListener");
        this.a = interstitialAdEventListener;
    }

    @Override // com.inmobi.media.J
    public final void a(Object obj, Map map) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiInterstitial, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
        this.a.onAdClicked(inMobiInterstitial, map);
    }

    @Override // com.inmobi.media.J
    public final void b(Object obj, AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiInterstitial, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        this.a.onAdLoadSucceeded(inMobiInterstitial, adMetaInfo);
    }

    @Override // com.inmobi.media.J
    public final void a(Object obj, AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiInterstitial, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adMetaInfo, "info");
        this.a.onAdFetchSuccessful(inMobiInterstitial, adMetaInfo);
    }

    @Override // com.inmobi.media.J
    public final void a(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiInterstitial, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        this.a.onAdLoadFailed(inMobiInterstitial, inMobiAdRequestStatus);
    }

    @Override // com.inmobi.media.J
    public final void a(Object obj, String str) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiInterstitial, "ad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", InterstitialAdEventListener.class, InMobiInterstitial.class, String.class);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), this.a, inMobiInterstitial, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
