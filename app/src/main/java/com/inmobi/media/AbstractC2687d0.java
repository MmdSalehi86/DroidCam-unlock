package com.inmobi.media;

import android.os.Build;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.CrashConfig;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2687d0 {
    public static void a(String str, String str2, AdResponse adResponse, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "adResponse");
        if (c3239y9 == null) {
            return;
        }
        try {
            int i = 0;
            AdSet adSet = adResponse.getAdSets().get(0);
            String requestId = adResponse.getRequestId();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("requestID", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(requestId, "value");
            Xh xh = c3239y9.a;
            if (xh != null) {
                xh.a("requestID", requestId);
            }
            String strValueOf = String.valueOf(adResponse.getPlacementId());
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("placementID", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf, "value");
            Xh xh2 = c3239y9.a;
            if (xh2 != null) {
                xh2.a("placementID", strValueOf);
            }
            String strValueOf2 = String.valueOf(str);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("adType", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf2, "value");
            Xh xh3 = c3239y9.a;
            if (xh3 != null) {
                xh3.a("adType", strValueOf2);
            }
            String strValueOf3 = String.valueOf(str2);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("placementType", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf3, "value");
            Xh xh4 = c3239y9.a;
            if (xh4 != null) {
                xh4.a("placementType", strValueOf3);
            }
            String strValueOf4 = String.valueOf(E1.a);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("bundleID", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf4, "value");
            Xh xh5 = c3239y9.a;
            if (xh5 != null) {
                xh5.a("bundleID", strValueOf4);
            }
            F5.a.getClass();
            String str3 = (String) F5.j.m17685RSAaYb();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("deviceOSVersion", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "value");
            Xh xh6 = c3239y9.a;
            if (xh6 != null) {
                xh6.a("deviceOSVersion", str3);
            }
            String strO = F5.o();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("networkType", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strO, "value");
            Xh xh7 = c3239y9.a;
            if (xh7 != null) {
                xh7.a("networkType", strO);
            }
            String str4 = Build.MODEL;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "MODEL");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("deviceModel", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "value");
            Xh xh8 = c3239y9.a;
            if (xh8 != null) {
                xh8.a("deviceModel", str4);
            }
            String strValueOf5 = String.valueOf(AbstractC2757fj.c);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("publisherID", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf5, "value");
            Xh xh9 = c3239y9.a;
            if (xh9 != null) {
                xh9.a("publisherID", strValueOf5);
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("sdkVersion", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("11.3.0", "value");
            Xh xh10 = c3239y9.a;
            if (xh10 != null) {
                xh10.a("sdkVersion", "11.3.0");
            }
            String strValueOf6 = String.valueOf(AbstractC2783gj.b);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("tpName", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf6, "value");
            Xh xh11 = c3239y9.a;
            if (xh11 != null) {
                xh11.a("tpName", strValueOf6);
            }
            String strValueOf7 = String.valueOf(AbstractC2783gj.a);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("tpVersion", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf7, "value");
            Xh xh12 = c3239y9.a;
            if (xh12 != null) {
                xh12.a("tpVersion", strValueOf7);
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("source", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("sdk_android", "value");
            Xh xh13 = c3239y9.a;
            if (xh13 != null) {
                xh13.a("source", "sdk_android");
            }
            String strA = AbstractC2783gj.a();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("mkVersion", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "value");
            Xh xh14 = c3239y9.a;
            if (xh14 != null) {
                xh14.a("mkVersion", strA);
            }
            String strC = AbstractC2757fj.c();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("webViewUserAgent", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strC, "value");
            Xh xh15 = c3239y9.a;
            if (xh15 != null) {
                xh15.a("webViewUserAgent", strC);
            }
            String strValueOf8 = String.valueOf(adSet.getIsPod());
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("sdkAdPod", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf8, "value");
            Xh xh16 = c3239y9.a;
            if (xh16 != null) {
                xh16.a("sdkAdPod", strValueOf8);
            }
            String strValueOf9 = String.valueOf(adSet.getLogEnabled());
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("isServerSideLogging", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strValueOf9, "value");
            Xh xh17 = c3239y9.a;
            if (xh17 != null) {
                xh17.a("isServerSideLogging", strValueOf9);
            }
            String transactionId = adSet.getTransactionId();
            if (transactionId == null) {
                transactionId = "Not Set";
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("transactionID", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(transactionId, "value");
            Xh xh18 = c3239y9.a;
            if (xh18 != null) {
                xh18.a("transactionID", transactionId);
            }
            String strA2 = a();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("configData", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA2, "value");
            Xh xh19 = c3239y9.a;
            if (xh19 != null) {
                xh19.a("configData", strA2);
            }
            if (adSet.getIsPod()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (adSet.getAds().isEmpty()) {
                    c3239y9.b("AdLogResponseHandler", "no ads. cannot update vitals");
                } else {
                    for (Object obj : adSet.getAds()) {
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
                        }
                        com.inmobi.media.ads.network.common.model.Ad ad = (com.inmobi.media.ads.network.common.model.Ad) obj;
                        arrayList.add(i, ad.getCreativeId());
                        arrayList2.add(i, ad.getImpressionId());
                        i = i2;
                    }
                    String strM25161x6428a58a = AbstractC2183aYbLdHgw.m25161x6428a58a(arrayList, " , ", null, null, 0, null, null, 62, null);
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("creativeID", "key");
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strM25161x6428a58a, "value");
                    Xh xh20 = c3239y9.a;
                    if (xh20 != null) {
                        xh20.a("creativeID", strM25161x6428a58a);
                    }
                    String strM25161x6428a58a2 = AbstractC2183aYbLdHgw.m25161x6428a58a(arrayList2, " , ", null, null, 0, null, null, 62, null);
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("impressionID", "key");
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strM25161x6428a58a2, "value");
                    Xh xh21 = c3239y9.a;
                    if (xh21 != null) {
                        xh21.a("impressionID", strM25161x6428a58a2);
                    }
                }
            } else if (adSet.getAds().isEmpty()) {
                c3239y9.b("AdLogResponseHandler", "no ads. cannot update vitals");
            } else {
                com.inmobi.media.ads.network.common.model.Ad ad2 = adSet.getAds().get(0);
                String creativeId = ad2.getCreativeId();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("creativeID", "key");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(creativeId, "value");
                Xh xh22 = c3239y9.a;
                if (xh22 != null) {
                    xh22.a("creativeID", creativeId);
                }
                String impressionId = ad2.getImpressionId();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("impressionID", "key");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(impressionId, "value");
                Xh xh23 = c3239y9.a;
                if (xh23 != null) {
                    xh23.a("impressionID", impressionId);
                }
            }
        } catch (JSONException e) {
            c3239y9.a("AdLogResponseHandler", "error while update vitals", e);
        }
        a(adResponse, c3239y9);
    }

    public static void a(AdResponse adResponse, C3239y9 c3239y9) {
        try {
            boolean logEnabled = adResponse.getAdSets().get(0).getLogEnabled();
            c3239y9.a("AdLogResponseHandler", "server side logger lever - " + logEnabled);
            c3239y9.a(logEnabled);
        } catch (JSONException e) {
            c3239y9.a("AdLogResponseHandler", "error while setting server-side lever", e);
            c3239y9.a(false);
        }
    }

    public static String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
        C3027q4 c3027q5 = AbstractC2768g4.a;
        jSONObject.put("root", ((RootConfig) c3027q5.a(RootConfig.class)).getLastUpdateTimeStamp());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        jSONObject.put("ads", ((AdConfig) c3027q5.a(AdConfig.class)).getLastUpdateTimeStamp());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
        jSONObject.put("telemetry", ((TelemetryConfig) c3027q5.a(TelemetryConfig.class)).getLastUpdateTimeStamp());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(CrashConfig.class, "clazz");
        jSONObject.put("crashReporting", ((CrashConfig) c3027q5.a(CrashConfig.class)).getLastUpdateTimeStamp());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        jSONObject.put("signals", ((SignalsConfig) c3027q5.a(SignalsConfig.class)).getLastUpdateTimeStamp());
        String string = jSONObject.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }
}
