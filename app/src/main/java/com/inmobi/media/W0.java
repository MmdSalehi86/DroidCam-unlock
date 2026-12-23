package com.inmobi.media;

import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public abstract class W0 {
    public static void a(AdResponse adResponse, C3239y9 c3239y9, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        MetaInfo metaInfo;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "adResponse");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onFetchEvent");
        Objects.toString(adResponse);
        AdSet adSet = (AdSet) AbstractC2183aYbLdHgw.m25148xb13f1487(adResponse.getAdSets(), 0);
        if (com.dev47apps.obsdroidcam.Pk.m18515XoBRSAaYbLdH(adResponse.getRequestId()).toString().length() == 0) {
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 2208))));
        }
        if (adResponse.getAdSets().isEmpty()) {
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), new C2912lj((short) 54));
        }
        if (adSet == null) {
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2912lj((short) 2364));
        }
        if (adSet.getAds().isEmpty()) {
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), new C2912lj((short) 54));
        }
        com.inmobi.media.ads.network.common.model.Ad ad = (com.inmobi.media.ads.network.common.model.Ad) AbstractC2183aYbLdHgw.m25148xb13f1487(adSet.getAds(), 0);
        String creativeType = (ad == null || (metaInfo = ad.getMetaInfo()) == null) ? null : metaInfo.getCreativeType();
        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("isRewarded", Boolean.valueOf(adSet.getIsRewarded())));
        if (creativeType != null) {
            mapM19178lCixm.put("creativeType", creativeType);
        }
        interfaceC1907DjtfZs.invoke(new C2886kj(mapM19178lCixm));
        a(adSet.getAdSetId(), adSet.getIsRewarded());
        a(adSet, c3239y9);
    }

    public static void a(String str, boolean z) {
        if (str.length() == 0) {
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 2231), AbstractC1393wn.m21734zyhKqkFVOX("isRewarded", Boolean.valueOf(z)))));
        }
    }

    public static void a(AdSet adSet, C3239y9 c3239y9) {
        Objects.toString(adSet);
        int i = 0;
        if (adSet.getAds().peekFirst() != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj : adSet.getAds()) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
                }
                com.inmobi.media.ads.network.common.model.Ad ad = (com.inmobi.media.ads.network.common.model.Ad) obj;
                if (i == 0) {
                    a(ad);
                } else {
                    try {
                        a(ad);
                        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    } catch (Y e) {
                        if (c3239y9 != null) {
                            c3239y9.b("AdResponseValidator", "validateAdObjects Exception: (Index: " + i + ") - " + e);
                        }
                        linkedHashSet.add(ad);
                    }
                }
                i = i2;
            }
            adSet.getAds().removeAll(linkedHashSet);
            return;
        }
        throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 2116), AbstractC1393wn.m21734zyhKqkFVOX("isRewarded", Boolean.valueOf(adSet.getIsRewarded())))));
    }

    public static void a(com.inmobi.media.ads.network.common.model.Ad ad) {
        Objects.toString(ad);
        if (ad.getImpressionId().length() != 0) {
            String markupType = ad.getMarkupType();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(markupType, "type");
            if ((com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(markupType, "html") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(markupType, "inmobiJson") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(markupType, "htmlUrl")) && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(ad.getMarkupType(), AppLovinMediationProvider.UNKNOWN)) {
                try {
                    ad.getPubContent().a();
                    return;
                } catch (IllegalArgumentException unused) {
                    throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 2163))));
                }
            }
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 2163))));
        }
        HashMap map = new HashMap();
        map.put("errorCode", (short) 2230);
        throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(map));
    }
}
