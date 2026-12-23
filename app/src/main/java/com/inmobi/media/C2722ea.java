package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;

/* JADX INFO: renamed from: com.inmobi.media.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2722ea {
    private final boolean GPID;

    public C2722ea() {
        this(false, 1, null);
    }

    public final boolean a() {
        return this.GPID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2722ea) && this.GPID == ((C2722ea) obj).GPID;
    }

    public final int hashCode() {
        return AbstractC1606lCixm.m22674zyhKqkFVOX(this.GPID);
    }

    public final String toString() {
        return "IncludeIdParams(GPID=" + this.GPID + ")";
    }

    public C2722ea(boolean z) {
        this.GPID = z;
    }

    public /* synthetic */ C2722ea(boolean z, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this((i & 1) != 0 ? true : z);
    }
}
