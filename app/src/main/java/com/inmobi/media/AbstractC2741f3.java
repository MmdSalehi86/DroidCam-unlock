package com.inmobi.media;

import android.content.ContentValues;
import androidx.emoji2.fD.IlwauBJaofeFM;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2741f3 {
    public static final ContentValues a(Z2 z2) {
        String string;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "<this>");
        ContentValues contentValues = new ContentValues();
        contentValues.put(IlwauBJaofeFM.lnvkSzwEIvkA, Integer.valueOf(z2.a));
        contentValues.put("url", z2.b);
        contentValues.put("pending_attempts", Integer.valueOf(z2.f));
        contentValues.put("ts", Long.valueOf(z2.g));
        contentValues.put("created_ts", Long.valueOf(z2.h));
        contentValues.put("follow_redirect", Boolean.valueOf(z2.d));
        contentValues.put("ping_in_webview", Boolean.valueOf(z2.e));
        Map map = z2.c;
        if (map != null && !map.isEmpty()) {
            try {
                Map map2 = z2.c;
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                string = new JSONObject(map2).toString();
            } catch (Exception unused) {
                string = "";
            }
            com.dev47apps.obsdroidcam.N.m18273ixm(string);
            contentValues.put("track_extras", string);
        }
        return contentValues;
    }
}
