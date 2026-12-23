package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1138r1;
import com.dev47apps.obsdroidcam.C0645g1;
import com.dev47apps.obsdroidcam.C1345vk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.N0;
import com.dev47apps.obsdroidcam.P0;
import com.dev47apps.obsdroidcam.vIEcrQTnpu;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends AbstractC1138r1 {
    public static final w a = new w();

    /* JADX WARN: Illegal instructions before constructor call */
    public w() {
        C1345vk c1345vk = C1345vk.f20184zyhKqkFVOX;
        super(vIEcrQTnpu.m22618YbLdHgwGPDjtfZsN(vIEcrQTnpu.m22619LdHgwGPDjtfZsNJM(c1345vk), vIEcrQTnpu.m22616puWeUzyhK(vIEcrQTnpu.m22619LdHgwGPDjtfZsNJM(c1345vk))));
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1138r1
    public final N0 transformDeserialize(N0 n0) {
        N.m18278jtfZsNJMlC(n0, "element");
        C0645g1 c0645g1M18400YbLdHgwGPDjtfZsN = P0.m18400YbLdHgwGPDjtfZsN(n0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : c0645g1M18400YbLdHgwGPDjtfZsN.entrySet()) {
            if (!N.m18265EcrQTnpuWeUzy((String) entry.getKey(), "moat")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new C0645g1(linkedHashMap);
    }
}
