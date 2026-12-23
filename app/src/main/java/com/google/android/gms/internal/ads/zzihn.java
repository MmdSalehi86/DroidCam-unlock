package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.K1;
import com.dev47apps.obsdroidcam.N;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzihn extends zzihk implements Set, K1 {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Set f43628EcrQTnpuWeUz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihn(Set set) {
        super(set);
        N.m18278jtfZsNJMlC(set, "delegate");
        this.f43628EcrQTnpuWeUz = set;
    }

    @Override // com.google.android.gms.internal.ads.zzihk, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return super.contains((Map.Entry) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzihk, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new zzihm(this.f43628EcrQTnpuWeUz.iterator());
    }
}
