package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Hk {
    public static final Map a(G g) {
        String creativeType;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "<this>");
        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("plId", Long.valueOf(g.a.a.a)), AbstractC1393wn.m21734zyhKqkFVOX("plType", g.a.a.h), AbstractC1393wn.m21734zyhKqkFVOX("adType", "native"), AbstractC1393wn.m21734zyhKqkFVOX("markupType", g.c), AbstractC1393wn.m21734zyhKqkFVOX("creativeId", "\"" + g.e + "\""), AbstractC1393wn.m21734zyhKqkFVOX("impressionId", "\"" + g.m.b + "\""), AbstractC1393wn.m21734zyhKqkFVOX("isRewarded", Boolean.valueOf(g.b.a)));
        MetaInfo metaInfo = g.d;
        if (metaInfo != null && (creativeType = metaInfo.getCreativeType()) != null) {
            mapM19178lCixm.put("creativeType", creativeType);
        }
        String str = g.i;
        if (str != null) {
            mapM19178lCixm.put("metadataBlob", str);
        }
        return mapM19178lCixm;
    }

    public static final Map a(C3024q1 c3024q1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3024q1, "<this>");
        return com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("plId", Long.valueOf(c3024q1.a.a)), AbstractC1393wn.m21734zyhKqkFVOX("plType", c3024q1.a.h), AbstractC1393wn.m21734zyhKqkFVOX("adType", "native"));
    }
}
