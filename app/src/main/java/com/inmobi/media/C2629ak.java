package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1713RSAaYbLdHgwGPDjt;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import java.util.Comparator;

/* JADX INFO: renamed from: com.inmobi.media.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2629ak implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return AbstractC1713RSAaYbLdHgwGPDjt.m23182zyhKqkFVOX(Integer.valueOf(((Image) obj2).getWidth()), Integer.valueOf(((Image) obj).getWidth()));
    }
}
