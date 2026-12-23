package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;

/* JADX INFO: renamed from: com.inmobi.media.nn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2968nn extends AbstractC3045qm {
    public final long a;

    public C2968nn(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2968nn) && this.a == ((C2968nn) obj).a;
    }

    public final int hashCode() {
        return AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.a);
    }

    public final String toString() {
        return "VideoPause(currentPlaybackTime=" + this.a + ")";
    }
}
