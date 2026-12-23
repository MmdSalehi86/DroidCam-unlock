package com.inmobi.media;

import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public abstract class U4 {
    public static JSONArray a(T4 t4, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t4, "it");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        JSONArray jSONArray = new JSONArray();
        List list2 = T4.j;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ac", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("ac")) {
            jSONArray.put(t4.a);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("bid", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("bid")) {
            jSONArray.put(t4.b);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("its", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("its")) {
            jSONArray.put(t4.c);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("vtm", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("vtm")) {
            jSONArray.put(t4.d);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("plid", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("plid")) {
            jSONArray.put(t4.e);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("catid", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("catid")) {
            jSONArray.put(t4.f);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("hcd", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("hcd")) {
            jSONArray.put(t4.g);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("hsv", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("hsv")) {
            jSONArray.put(t4.h);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("hcv", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "skipList");
        if (!list.contains("hcv")) {
            jSONArray.put(t4.i);
        }
        return jSONArray;
    }
}
