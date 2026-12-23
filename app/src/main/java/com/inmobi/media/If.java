package com.inmobi.media;

import com.applovin.sdk.AppLovinMediationProvider;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.ImpressionType;

/* JADX INFO: loaded from: classes3.dex */
public abstract class If {
    public static C3219xf a(String str, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, boolean z, String str2, byte b, String str3) {
        ImpressionType impressionType;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "creativeType");
        Sf sf = Rf.a;
        sf.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "webView");
        AdSessionContext adSessionContextCreateHtmlAdSessionContext = AdSessionContext.createHtmlAdSessionContext(sf.b, gestureDetectorOnGestureListenerC3222xi, str2, str3);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(adSessionContextCreateHtmlAdSessionContext, "createHtmlAdSessionContext(...)");
        if (b == 1) {
            impressionType = ImpressionType.DEFINED_BY_JAVASCRIPT;
        } else if (b == 2) {
            impressionType = ImpressionType.UNSPECIFIED;
        } else if (b == 3) {
            impressionType = ImpressionType.LOADED;
        } else if (b == 4) {
            impressionType = ImpressionType.BEGIN_TO_RENDER;
        } else if (b == 5) {
            impressionType = ImpressionType.ONE_PIXEL;
        } else if (b == 6) {
            impressionType = ImpressionType.VIEWABLE;
        } else if (b == 7) {
            impressionType = ImpressionType.AUDIBLE;
        } else {
            impressionType = b == 0 ? ImpressionType.OTHER : ImpressionType.OTHER;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -284840886) {
            if (iHashCode != 93166550) {
                if (iHashCode != 112202875) {
                    if (iHashCode == 1425678798 && str.equals("nonvideo")) {
                        return new C3219xf("html_display_ad", impressionType, adSessionContextCreateHtmlAdSessionContext, false);
                    }
                } else if (str.equals("video")) {
                    return new C3219xf("html_video_ad", impressionType, adSessionContextCreateHtmlAdSessionContext, z);
                }
            } else if (str.equals("audio")) {
                return new C3219xf("html_audio_ad", impressionType, adSessionContextCreateHtmlAdSessionContext, z);
            }
        } else if (str.equals(AppLovinMediationProvider.UNKNOWN)) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "access$getTAG$cp(...)");
            return null;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "access$getTAG$cp(...)");
        return null;
    }
}
