package com.inmobi.media;

import android.app.Activity;

/* JADX INFO: renamed from: com.inmobi.media.eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2723eb extends AbstractC2749fb {
    public final Activity a;
    public final String b;

    public C2723eb(Activity activity, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "finalUrl");
        this.a = activity;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2723eb)) {
            return false;
        }
        C2723eb c2723eb = (C2723eb) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2723eb.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2723eb.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Valid(activity=" + this.a + ", finalUrl=" + this.b + ")";
    }
}
