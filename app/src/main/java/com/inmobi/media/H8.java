package com.inmobi.media;

import java.util.Calendar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class H8 {
    public static HashMap a() {
        String str;
        HashMap map = new HashMap();
        try {
            map.put("mk-version", AbstractC2783gj.a());
            C3205x1 c3205x1 = Yk.a;
            Boolean bool = c3205x1 != null ? c3205x1.c : null;
            if (bool != null) {
                map.put("u-id-adt", bool.booleanValue() ? "1" : "0");
            }
            map.put("ts", String.valueOf(Calendar.getInstance().getTimeInMillis()));
            Calendar calendar = Calendar.getInstance();
            map.put("tz", String.valueOf(calendar.get(16) + calendar.get(15)));
            C2938mj.a.getClass();
            HashMap map2 = new HashMap();
            if (C2938mj.e && (str = C2938mj.d) != null) {
                map2.put("u-s-id", str);
            }
            map.putAll(map2);
            return map;
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("H8", "TAG");
            e.getMessage();
            return map;
        }
    }
}
