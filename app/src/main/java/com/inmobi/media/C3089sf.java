package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3089sf {
    public final String a;
    public final String b;

    public C3089sf(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "hyperId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("i6i", "sspId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "spHost");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("inmobi", "pubId");
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3089sf)) {
            return false;
        }
        C3089sf c3089sf = (C3089sf) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c3089sf.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("i6i", "i6i") && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3089sf.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("inmobi", "inmobi");
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (((this.a.hashCode() * 31) + 102684) * 31)) * 31) - 1183962098;
    }

    public final String toString() {
        return "NovatiqData(hyperId=" + this.a + ", sspId=i6i, spHost=" + this.b + ", pubId=inmobi)";
    }
}
