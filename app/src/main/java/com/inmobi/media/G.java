package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.ContextData;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class G {
    public final /* synthetic */ C3024q1 a;
    public final D b;
    public final String c;
    public final MetaInfo d;
    public final String e;
    public final List f;
    public final List g;
    public final ContextData h;
    public final String i;
    public final long j;
    public final long k;
    public final JSONObject l;
    public final F m;
    public final E n;

    public G(D d, String str, MetaInfo metaInfo, String str2, String str3, List list, List list2, ContextData contextData, String str4, long j, long j2, JSONObject jSONObject, F f, E e, C3024q1 c3024q1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(d, "adSetContext");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "markupType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "creativeId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "tracking");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "trackers");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list2, "trackingInfo");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "transactionInfo");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(f, "viewability");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(e, "mrc50");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3024q1, "adManagerContext");
        this.a = c3024q1;
        this.b = d;
        this.c = str;
        this.d = metaInfo;
        this.e = str2;
        this.f = list;
        this.g = list2;
        this.h = contextData;
        this.i = str4;
        this.j = j;
        this.k = j2;
        this.l = jSONObject;
        this.m = f;
        this.n = e;
    }
}
