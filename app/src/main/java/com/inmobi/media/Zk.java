package com.inmobi.media;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Zk {
    public final C2722ea a;

    public Zk(C2722ea c2722ea) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2722ea, "mConfigIncludeIdMaskMap");
        this.a = c2722ea;
    }

    public final HashMap a() {
        C3205x1 c3205x1;
        String str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            if (this.a.a() && (c3205x1 = Yk.a) != null && (str = c3205x1.b) != null) {
                com.dev47apps.obsdroidcam.N.m18273ixm(str);
                map2.put("GPID", str);
            }
        } catch (Exception unused) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Zk.class.getSimpleName(), "getSimpleName(...)");
        }
        String string = new JSONObject(map2).toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        map.put("u-id-map", string);
        return map;
    }
}
