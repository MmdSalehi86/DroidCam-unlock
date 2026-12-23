package com.inmobi.media;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2800ha {
    public final JSONObject a;
    public final JSONArray b;
    public final Db c;

    public C2800ha(JSONObject jSONObject, JSONArray jSONArray, Db db) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "vitals");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONArray, "logs");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(db, "data");
        this.a = jSONObject;
        this.b = jSONArray;
        this.c = db;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2800ha)) {
            return false;
        }
        C2800ha c2800ha = (C2800ha) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2800ha.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2800ha.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, c2800ha.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "IncompleteLogData(vitals=" + this.a + ", logs=" + this.b + ", data=" + this.c + ")";
    }
}
