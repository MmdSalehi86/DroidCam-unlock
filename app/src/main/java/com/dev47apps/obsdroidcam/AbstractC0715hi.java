package com.dev47apps.obsdroidcam;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.hi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0715hi extends AbstractC0670gi {
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Set m20425oBRSAaY(Set set, Iterable iterable) {
        int size;
        N.m18278jtfZsNJMlC(set, "<this>");
        N.m18278jtfZsNJMlC(iterable, "elements");
        Integer numM24610lCixm = RSAaYbLdHgwGPDjtfZ.m24610lCixm(iterable);
        if (numM24610lCixm != null) {
            size = set.size() + numM24610lCixm.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(U4.m18932EcrQTnpuWeUzy(size));
        linkedHashSet.addAll(set);
        AbstractC2273HgwGPDjt.m25433AaYbLdHgwGPDjtfZ(linkedHashSet, iterable);
        return linkedHashSet;
    }
}
