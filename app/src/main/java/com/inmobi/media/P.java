package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1713RSAaYbLdHgwGPDjt;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class P implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        N6 n6 = (N6) obj2;
        N6 n7 = (N6) obj;
        return AbstractC1713RSAaYbLdHgwGPDjt.m23182zyhKqkFVOX(Integer.valueOf(n6.c * n6.d), Integer.valueOf(n7.c * n7.d));
    }
}
