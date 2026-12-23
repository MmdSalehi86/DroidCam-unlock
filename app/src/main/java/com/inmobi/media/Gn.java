package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;

/* JADX INFO: loaded from: classes3.dex */
public final class Gn extends AbstractC3045qm {
    public final long a;

    public Gn(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Gn) && this.a == ((Gn) obj).a;
    }

    public final int hashCode() {
        return AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.a);
    }

    public final String toString() {
        return "VideoResume(currentPlaybackTime=" + this.a + ")";
    }
}
