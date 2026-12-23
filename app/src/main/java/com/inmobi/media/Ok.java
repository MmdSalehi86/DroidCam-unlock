package com.inmobi.media;

import androidx.fragment.app.zb.TmKfQlOa;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;

/* JADX INFO: loaded from: classes3.dex */
public final class Ok {
    public final long a;
    public final long b;
    public final long c;

    public Ok(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ok)) {
            return false;
        }
        Ok ok = (Ok) obj;
        return this.a == ok.a && this.b == ok.b && this.c == ok.c;
    }

    public final int hashCode() {
        return AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.c) + ((AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.b) + (AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "TimeoutConfig(connectTimeoutInSec=" + this.a + ", readTimeoutInSec=" + this.b + TmKfQlOa.UfLBooPck + this.c + ")";
    }
}
