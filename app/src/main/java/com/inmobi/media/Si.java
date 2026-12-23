package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.MainLink;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Si {
    public final LinkedHashMap a;
    public final MainLink b;
    public final List c;

    public Si(LinkedHashMap linkedHashMap, MainLink mainLink, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "assetIdToLinkMap");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "responseClickTrackers");
        this.a = linkedHashMap;
        this.b = mainLink;
        this.c = list;
    }
}
