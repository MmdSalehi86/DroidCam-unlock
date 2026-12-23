package com.inmobi.media;

import android.webkit.URLUtil;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.ads.network.common.model.MRC50Params;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.common.model.Trackers;
import com.inmobi.media.ads.network.common.model.TrackingInfo;
import com.inmobi.media.ads.network.common.model.Viewability;
import com.inmobi.media.ads.network.common.model.ViewabilityParams;
import com.inmobi.media.ads.network.inmobiJson.model.Icon;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeImage;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import com.inmobi.media.ads.network.inmobiJson.model.NativeVideo;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class T0 {
    /* JADX WARN: Code duplicated, block: B:119:0x0325  */
    /* JADX WARN: Code duplicated, block: B:144:0x0376  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:158:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:160:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:161:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:166:0x03d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v31 */
    public static final void a(C2998p1 c2998p1, AdResponse adResponse, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        List listM24801fZsNJMl;
        String creativeType;
        short s;
        F f;
        E e;
        String creativeType2;
        E e2;
        MRC50Params mrc50;
        String creativeType3;
        ViewabilityParams inmobi;
        long millis;
        NativeVideo video;
        ?? required;
        short s2;
        String str;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        com.inmobi.media.ads.network.common.model.Ad ad;
        Xg pubContent;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "adResponse");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ, "onSuccess");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onFailure");
        C3024q1 c3024q1 = c2998p1.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "adResponse");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3024q1, "adManagerContext");
        AdSet adSet = (AdSet) AbstractC2183aYbLdHgw.m25150OXoBRS(adResponse.getAdSets());
        int i = 10;
        String str2 = "native";
        String str3 = "video";
        short s3 = 0;
        if (adSet == null) {
            listM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        } else {
            AdConfig adConfig = c3024q1.b;
            adSet.getIsPod();
            D d = new D(adSet.getAdSetId(), adResponse.getRequestId(), adSet.getIsRewarded());
            LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads2 = adSet.getAds();
            ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(ads2, 10));
            Iterator it = ads2.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
                }
                com.inmobi.media.ads.network.common.model.Ad ad2 = (com.inmobi.media.ads.network.common.model.Ad) next;
                MetaInfo metaInfo = ad2.getMetaInfo();
                String str4 = AppLovinMediationProvider.UNKNOWN;
                if (metaInfo == null || (creativeType = metaInfo.getCreativeType()) == null) {
                    creativeType = AppLovinMediationProvider.UNKNOWN;
                }
                Viewability viewability = (Viewability) AbstractC2183aYbLdHgw.m25148xb13f1487(ad2.getViewability(), s3);
                if (viewability == null || (inmobi = viewability.getInmobi()) == null) {
                    s = 0;
                    f = new F(adConfig.getNative().getViewabilityConfig().getImpressionConfig().getImpressionType(), ad2.getImpressionId(), H.b(creativeType, str2, adConfig), H.a(creativeType, str2, adConfig), new int[0]);
                } else {
                    int iA = H.a(inmobi.getTime());
                    int iA2 = H.a(inmobi.getView());
                    H.a(inmobi.getPixel());
                    if (iA == -1) {
                        iA = H.b(creativeType, str2, adConfig);
                    }
                    int i4 = iA;
                    if (iA2 == -1) {
                        iA2 = H.a(creativeType, str2, adConfig);
                    }
                    f = new F(inmobi.getType(), ad2.getImpressionId(), i4, iA2, inmobi.getFrame());
                    s = 0;
                }
                Viewability viewability2 = (Viewability) AbstractC2183aYbLdHgw.m25148xb13f1487(ad2.getViewability(), s);
                if (viewability2 == null || (mrc50 = viewability2.getMrc50()) == null) {
                    MetaInfo metaInfo2 = ad2.getMetaInfo();
                    if (metaInfo2 != null && (creativeType2 = metaInfo2.getCreativeType()) != null) {
                        str4 = creativeType2;
                    }
                    e = new E(com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str4, str3) ? adConfig.getNative().getViewabilityConfig().getMrc50Config().getVideoMinTimeViewed() : adConfig.getNative().getViewabilityConfig().getMrc50Config().getMinTimeViewed(), 50);
                } else {
                    int iA3 = H.a(mrc50.getTime());
                    int iA4 = H.a(mrc50.getView());
                    if (iA3 == -1 || iA4 == -1) {
                        MetaInfo metaInfo3 = ad2.getMetaInfo();
                        if (metaInfo3 != null && (creativeType3 = metaInfo3.getCreativeType()) != null) {
                            str4 = creativeType3;
                        }
                        e = new E(com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str4, str3) ? adConfig.getNative().getViewabilityConfig().getMrc50Config().getVideoMinTimeViewed() : adConfig.getNative().getViewabilityConfig().getMrc50Config().getMinTimeViewed(), 50);
                    } else {
                        e2 = new E(iA3, iA4);
                    }
                    String str5 = str3;
                    String markupType = ad2.getMarkupType();
                    MetaInfo metaInfo4 = ad2.getMetaInfo();
                    AdConfig adConfig2 = adConfig;
                    String creativeId = ad2.getCreativeId();
                    String str6 = str2;
                    D d2 = d;
                    String tracking = ad2.getTracking();
                    ArrayList arrayList2 = arrayList;
                    List<Trackers> trackers$media_release = ad2.getTrackers$media_release();
                    List<TrackingInfo> trackingInfo$media_release = ad2.getTrackingInfo$media_release();
                    ad2.getAllowAutoRedirection();
                    C3024q1 c3024q2 = c3024q1;
                    arrayList2.add(new G(d2, markupType, metaInfo4, creativeId, tracking, trackers$media_release, trackingInfo$media_release, ad2.getContextData(), ad2.getTelemetryMetadataBlob(), ad2.getInsertionTimestampInMillis(), ad2.getExpiryTimestampInMillis(), ad2.getTransaction(), f, e2, c3024q2));
                    s3 = s;
                    arrayList = arrayList2;
                    i = 10;
                    d = d2;
                    c3024q1 = c3024q2;
                    i2 = i3;
                    it = it;
                    adConfig = adConfig2;
                    str2 = str6;
                    str3 = str5;
                }
                e2 = e;
                String str7 = str3;
                String markupType2 = ad2.getMarkupType();
                MetaInfo metaInfo5 = ad2.getMetaInfo();
                AdConfig adConfig3 = adConfig;
                String creativeId2 = ad2.getCreativeId();
                String str8 = str2;
                D d3 = d;
                String tracking2 = ad2.getTracking();
                ArrayList arrayList3 = arrayList;
                List<Trackers> trackers$media_release2 = ad2.getTrackers$media_release();
                List<TrackingInfo> trackingInfo$media_release2 = ad2.getTrackingInfo$media_release();
                ad2.getAllowAutoRedirection();
                C3024q1 c3024q3 = c3024q1;
                arrayList3.add(new G(d3, markupType2, metaInfo5, creativeId2, tracking2, trackers$media_release2, trackingInfo$media_release2, ad2.getContextData(), ad2.getTelemetryMetadataBlob(), ad2.getInsertionTimestampInMillis(), ad2.getExpiryTimestampInMillis(), ad2.getTransaction(), f, e2, c3024q3));
                s3 = s;
                arrayList = arrayList3;
                i = 10;
                d = d3;
                c3024q1 = c3024q3;
                i2 = i3;
                it = it;
                adConfig = adConfig3;
                str2 = str8;
                str3 = str7;
            }
            listM24801fZsNJMl = arrayList;
        }
        String str9 = str2;
        String str10 = str3;
        short s4 = s3;
        ArrayList arrayList4 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(listM24801fZsNJMl, i));
        Iterator it2 = listM24801fZsNJMl.iterator();
        while (it2.hasNext()) {
            arrayList4.add(new C3203x(c2998p1, (G) it2.next()));
        }
        C3203x c3203x = (C3203x) AbstractC2183aYbLdHgw.m25150OXoBRS(arrayList4);
        AdSet adSet2 = (AdSet) AbstractC2183aYbLdHgw.m25150OXoBRS(adResponse.getAdSets());
        Object objB = (adSet2 == null || (ads = adSet2.getAds()) == null || (ad = (com.inmobi.media.ads.network.common.model.Ad) AbstractC2183aYbLdHgw.m25148xb13f1487(ads, s4)) == null || (pubContent = ad.getPubContent()) == null) ? null : pubContent.b();
        C2661c0 c2661c0 = c2998p1.d;
        G g = (G) AbstractC2183aYbLdHgw.m25150OXoBRS(listM24801fZsNJMl);
        if (g != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "<this>");
            long timeToLive = g.a.b.getCacheConfig(str9).getTimeToLive();
            millis = g.k;
            if (millis == -1) {
                millis = g.j + TimeUnit.SECONDS.toMillis(timeToLive);
            }
        } else {
            millis = 0;
        }
        c2661c0.h = millis;
        if (c3203x == null) {
            interfaceC1907DjtfZs.invoke((short) 55);
            return;
        }
        if (!(objB instanceof InMobiJsonResponse)) {
            interfaceC1907DjtfZs.invoke((short) 56);
            return;
        }
        InMobiJsonResponse inMobiJsonResponse = (InMobiJsonResponse) objB;
        JsonAssetObject assetsObject = inMobiJsonResponse.getAssetsObject();
        if (assetsObject == null) {
            s2 = 2300;
        } else {
            JsonAssetObject assetsObject2 = inMobiJsonResponse.getAssetsObject();
            if (assetsObject2.getIcon() == null && assetsObject2.getMedia() == null) {
                s2 = 2301;
            } else {
                JsonAssetObject assetsObject3 = inMobiJsonResponse.getAssetsObject();
                Icon icon = assetsObject3.getIcon();
                ?? required2 = icon != null ? icon.getRequired() : s4;
                NativeMedia media = assetsObject3.getMedia();
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(media != null ? media.getType() : null, "static")) {
                    NativeImage image = assetsObject3.getMedia().getImage();
                    if (image != null) {
                        required = image.getRequired();
                    } else {
                        required = s4;
                    }
                } else {
                    NativeMedia media2 = assetsObject3.getMedia();
                    if (media2 == null || (video = media2.getVideo()) == null) {
                        required = s4;
                    } else {
                        required = video.getRequired();
                    }
                }
                if (required2 == 0 && required == 0) {
                    s2 = 2302;
                } else {
                    Icon icon2 = assetsObject.getIcon();
                    if (icon2 == null || !icon2.getRequired() || URLUtil.isNetworkUrl(icon2.getUrl())) {
                        NativeMedia media3 = assetsObject.getMedia();
                        if (media3 == null) {
                            s2 = s4;
                        } else if (media3.getType().length() != 0) {
                            if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(media3.getType(), "static", true)) {
                                str = str10;
                            } else {
                                str = str10;
                                if (!com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(media3.getType(), str, true)) {
                                    s2 = 2306;
                                }
                            }
                            if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(media3.getType(), "static", true)) {
                                if (media3.getImage() == null) {
                                    s2 = 2304;
                                } else if (media3.getImage().getRequired() && media3.getImage().getAssets().isEmpty()) {
                                    s2 = 2307;
                                } else if (!com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(media3.getType(), str, true)) {
                                    s2 = s4;
                                } else if (media3.getVideo() == null) {
                                    s2 = 2305;
                                } else if (media3.getVideo().getRequired()) {
                                    s2 = s4;
                                } else {
                                    s2 = s4;
                                }
                            } else if (!com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(media3.getType(), str, true)) {
                                s2 = s4;
                            } else if (media3.getVideo() == null) {
                                s2 = 2305;
                            } else if (media3.getVideo().getRequired() || media3.getVideo().getVastTag().length() != 0) {
                                s2 = s4;
                            } else {
                                s2 = 2308;
                            }
                        } else {
                            s2 = 2306;
                        }
                    } else {
                        s2 = 2303;
                    }
                }
            }
        }
        if (s2 != 0) {
            interfaceC1907DjtfZs.invoke(Short.valueOf(s2));
        } else {
            interfaceC1999vIEcrQ.invoke(c3203x, objB);
        }
    }
}
