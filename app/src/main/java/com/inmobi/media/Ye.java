package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Ye extends AbstractC2624af {
    public final String a;
    public final Ok b;

    public Ye(String str, Ok ok) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        this.a = str;
        this.b = ok;
    }

    @Override // com.inmobi.media.AbstractC2624af
    public final Map a() {
        return null;
    }

    @Override // com.inmobi.media.AbstractC2624af
    public final Vi b() {
        return null;
    }

    @Override // com.inmobi.media.AbstractC2624af
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ye)) {
            return false;
        }
        Ye ye = (Ye) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, ye.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(null, null) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, ye.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(null, null);
    }

    public final int hashCode() {
        return AbstractC1606lCixm.m22674zyhKqkFVOX(true) + ((this.b.hashCode() + (this.a.hashCode() * 961)) * 961);
    }

    public final String toString() {
        return "HeadRequest(url=" + this.a + ", headers=" + ((Object) null) + ", timeouts=" + this.b + ", retryPolicy=" + ((Object) null) + ", followRedirects=true)";
    }
}
