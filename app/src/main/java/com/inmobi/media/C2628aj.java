package com.inmobi.media;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2628aj {
    public final C3224xk a;
    public final double b;
    public final List c;

    public C2628aj(C3224xk c3224xk, double d, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3224xk, "telemetryConfigMetaData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "samplingEvents");
        this.a = c3224xk;
        this.b = d;
        this.c = list;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(C2628aj.class.getSimpleName(), "getSimpleName(...)");
    }

    public final boolean a(String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "keyValueMap");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        C3224xk c3224xk = this.a;
        if (c3224xk.e && !c3224xk.f.contains(str)) {
            return false;
        }
        if (map.isEmpty() || !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "AssetDownloaded") || !map.containsKey("assetType")) {
            return true;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("image", map.get("assetType")) && !this.a.b) {
            C3172vk c3172vk = C3172vk.a;
            return false;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("gif", map.get("assetType")) && !this.a.c) {
            C3172vk c3172vk2 = C3172vk.a;
            return false;
        }
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("video", map.get("assetType")) || this.a.d) {
            return true;
        }
        C3172vk c3172vk3 = C3172vk.a;
        return false;
    }

    public final int a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        if (!this.c.contains(str)) {
            return 1;
        }
        if (this.b < this.a.g) {
            C3172vk c3172vk = C3172vk.a;
            return 2;
        }
        C3172vk c3172vk2 = C3172vk.a;
        return 0;
    }
}
