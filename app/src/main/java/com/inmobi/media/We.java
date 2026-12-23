package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class We {
    public final long a;
    public final Map b;
    public final int c;
    public final String d;

    public We(long j, Map map, int i, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "headers");
        this.a = j;
        this.b = map;
        this.c = i;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof We)) {
            return false;
        }
        We we = (We) obj;
        return this.a == we.a && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, we.b) && this.c == we.c && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, we.d);
    }

    public final int hashCode() {
        int iA = Ai.a(this.c, (this.b.hashCode() + (AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.a) * 31)) * 31, 31);
        String str = this.d;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "NetworkMetaData(timeTaken=" + this.a + ", headers=" + this.b + ", contentLength=" + this.c + ", contentType=" + this.d + ")";
    }
}
