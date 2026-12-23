package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;

/* JADX INFO: renamed from: com.inmobi.media.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3130u4 {
    public final String a;
    public final Config b;

    public C3130u4(String str, Config config) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "availableConfig");
        this.a = str;
        this.b = config;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3130u4) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b.getType(), ((C3130u4) obj).b.getType());
    }

    public final int hashCode() {
        return this.b.getType().hashCode();
    }
}
