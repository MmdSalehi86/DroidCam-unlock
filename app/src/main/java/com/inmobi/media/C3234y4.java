package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;

/* JADX INFO: renamed from: com.inmobi.media.y4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3234y4 extends AbstractC3208x4 {
    public final int a;
    public final Config b;

    public C3234y4(int i, Config config) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "config");
        this.a = i;
        this.b = config;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3234y4)) {
            return false;
        }
        C3234y4 c3234y4 = (C3234y4) obj;
        return this.a == c3234y4.a && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3234y4.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ConfigSuccess(statusCode=" + this.a + ", config=" + this.b + ")";
    }
}
