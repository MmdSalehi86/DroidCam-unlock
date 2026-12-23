package com.inmobi.media;

import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3179w1 {
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    public static C3127u1 a(String str, Map map) {
        C3153v1 c3153v1;
        List listM18514hKqkFVO;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "placementType");
        Map mapM19177EcrQTnpuWeU = map != null ? com.dev47apps.obsdroidcam.V4.m19177EcrQTnpuWeU(map) : null;
        if (mapM19177EcrQTnpuWeU == null || mapM19177EcrQTnpuWeU.isEmpty() || !N3.a((String) mapM19177EcrQTnpuWeU.get("ab-type")) || !N3.a((String) mapM19177EcrQTnpuWeU.get("ab-ad-slot"))) {
            return new C3127u1(mapM19177EcrQTnpuWeU, null);
        }
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        TimeoutConfigurations.MediationConfig mediationConfigA0 = ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getTimeouts().a0();
        if (!(com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "AB") ? mediationConfigA0.getAb().getBanner().isAdaptiveBannerEnabled((String) mapM19177EcrQTnpuWeU.get("tp")) : mediationConfigA0.getNonAb().getBanner().isAdaptiveBannerEnabled((String) mapM19177EcrQTnpuWeU.get("tp")))) {
            Map mapM19186OXoBRSAaYbL = com.dev47apps.obsdroidcam.V4.m19186OXoBRSAaYbL(mapM19177EcrQTnpuWeU);
            mapM19186OXoBRSAaYbL.remove("ab-type");
            mapM19186OXoBRSAaYbL.remove("ab-ad-slot");
            return new C3127u1(mapM19186OXoBRSAaYbL, null);
        }
        String str2 = (String) mapM19177EcrQTnpuWeU.get("ab-type");
        if (!(com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "inline") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, wpHIHuNE.VWxRbMHEktIpoMN))) {
            return new C3127u1(mapM19177EcrQTnpuWeU, null);
        }
        String str3 = (String) mapM19177EcrQTnpuWeU.get("ab-ad-slot");
        if (str3 == null || (listM18514hKqkFVO = com.dev47apps.obsdroidcam.Pk.m18514hKqkFVO(str3, new String[]{"x"}, false, 2, 2, null)) == null) {
            c3153v1 = null;
        } else {
            if (listM18514hKqkFVO.size() != 2) {
                listM18514hKqkFVO = null;
            }
            if (listM18514hKqkFVO != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = listM18514hKqkFVO.iterator();
                while (it.hasNext()) {
                    Integer numM18046zyhKqkFVOX = com.dev47apps.obsdroidcam.Lk.m18046zyhKqkFVOX((String) it.next());
                    if (numM18046zyhKqkFVOX != null) {
                        arrayList.add(numM18046zyhKqkFVOX);
                    }
                }
                if (arrayList.size() == 2) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            if (((Number) obj).intValue() <= 0) {
                                arrayList = null;
                                break;
                            }
                        }
                    }
                } else {
                    arrayList = null;
                    break;
                }
                if (arrayList != null) {
                    c3153v1 = new C3153v1(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue());
                } else {
                    c3153v1 = null;
                }
            } else {
                c3153v1 = null;
            }
        }
        if (c3153v1 != null) {
            return new C3127u1(mapM19177EcrQTnpuWeU, c3153v1);
        }
        Map mapM19186OXoBRSAaYbL2 = com.dev47apps.obsdroidcam.V4.m19186OXoBRSAaYbL(mapM19177EcrQTnpuWeU);
        mapM19186OXoBRSAaYbL2.remove("ab-type");
        mapM19186OXoBRSAaYbL2.remove("ab-ad-slot");
        return new C3127u1(mapM19186OXoBRSAaYbL2, null);
    }
}
