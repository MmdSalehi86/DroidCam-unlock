package com.inmobi.media;

import androidx.media3.database.KFkI.NSeizlmZ;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import com.dev47apps.obsdroidcam.Zp;

/* JADX INFO: loaded from: classes3.dex */
public final class Vi {
    public final int a;
    public final long b;

    public Vi(int i, long j, int i2) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vi)) {
            return false;
        }
        Vi vi = (Vi) obj;
        return this.a == vi.a && this.b == vi.b && Double.compare(1.0d, 1.0d) == 0;
    }

    public final int hashCode() {
        return Zp.m19554zyhKqkFVOX(1.0d) + ((AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.b) + (this.a * 31)) * 31);
    }

    public Vi(long j, int i) {
        this.a = i;
        this.b = j;
    }

    public final String toString() {
        return "RetryPolicy(maxRetries=" + this.a + ", retryInterval=" + this.b + NSeizlmZ.zlszPCfQZM + "1.0)";
    }
}
