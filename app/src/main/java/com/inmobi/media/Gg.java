package com.inmobi.media;

import android.content.ContentValues;
import com.applovin.sdk.AppLovinMediationProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Gg {
    public static final ContentValues a(C2806hg c2806hg) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2806hg, "<this>");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", c2806hg.b);
        contentValues.put("url", c2806hg.a);
        Map map = c2806hg.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        contentValues.put("headers", jSONObject.toString());
        contentValues.put("allow_redirects", String.valueOf(c2806hg.d));
        contentValues.put("priority", c2806hg.e);
        contentValues.put("ack_required", String.valueOf(c2806hg.f));
        contentValues.put("time_created", Long.valueOf(c2806hg.i));
        contentValues.put("retry_count", Integer.valueOf(c2806hg.g));
        contentValues.put("owner", c2806hg.h);
        Long l = c2806hg.j;
        contentValues.put("retryAfter", Long.valueOf(l != null ? l.longValue() : 0L));
        Bi bi = c2806hg.k;
        if (bi != null) {
            String string = new JSONObject().put("plType", bi.a.f).put("plId", bi.a.a).put("adType", bi.a.e).put("markupType", bi.b).put("networkType", F5.g()).put("creativeType", bi.f).put("creativeId", bi.g).put("isRewarded", bi.h).put("adPosition", bi.i).put("metadataBlob", bi.d).put("impressionId", bi.c).toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            contentValues.put("telemetry_metadata", string);
        }
        return contentValues;
    }

    public static final C2806hg a(ContentValues contentValues) throws JSONException {
        String str;
        Bi bi;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(contentValues, "<this>");
        String asString = contentValues.getAsString("id");
        String asString2 = contentValues.getAsString("url");
        JSONObject jSONObject = new JSONObject(contentValues.getAsString("headers"));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(itKeys, "keys(...)");
        while (true) {
            String str2 = "";
            if (!itKeys.hasNext()) {
                break;
            }
            String next = itKeys.next();
            String string = jSONObject.getString(next);
            if (string != null) {
                str2 = string;
            }
            linkedHashMap.put(next, str2);
        }
        boolean z = Boolean.parseBoolean(contentValues.getAsString("allow_redirects"));
        String asString3 = contentValues.getAsString("priority");
        boolean z2 = Boolean.parseBoolean(contentValues.getAsString("ack_required"));
        Integer asInteger = contentValues.getAsInteger("retry_count");
        int iIntValue = asInteger != null ? asInteger.intValue() : 0;
        String asString4 = contentValues.getAsString("owner");
        if (asString4 == null) {
            asString4 = AppLovinMediationProvider.UNKNOWN;
        }
        String str3 = asString4;
        Long asLong = contentValues.getAsLong("retryAfter");
        Long asLong2 = contentValues.getAsLong("time_created");
        com.dev47apps.obsdroidcam.N.m18273ixm(asString2);
        com.dev47apps.obsdroidcam.N.m18273ixm(asString);
        com.dev47apps.obsdroidcam.N.m18273ixm(asString3);
        com.dev47apps.obsdroidcam.N.m18273ixm(asLong2);
        long jLongValue = asLong2.longValue();
        String asString5 = contentValues.getAsString("telemetry_metadata");
        if (asString5 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(asString5, "json");
            try {
                JSONObject jSONObject2 = new JSONObject(asString5);
                String string2 = jSONObject2.getString("adType");
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "getString(...)");
                C3126u0 c3126u0 = new C3126u0(string2);
                str = asString2;
                try {
                    c3126u0.b = jSONObject2.getLong("plId");
                    C3178w0 c3178w0A = c3126u0.a();
                    String string3 = jSONObject2.getString("markupType");
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string3, "getString(...)");
                    String string4 = jSONObject2.getString("impressionId");
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string4, "getString(...)");
                    String strOptString = jSONObject2.optString("metadataBlob", "");
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strOptString, "optString(...)");
                    String string5 = jSONObject2.getString("creativeType");
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string5, "getString(...)");
                    String string6 = jSONObject2.getString("creativeId");
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string6, "getString(...)");
                    bi = new Bi(c3178w0A, string3, string4, strOptString, 0, string5, string6, jSONObject2.getBoolean("isRewarded"), jSONObject2.getInt("adPosition"), null, null, null, null);
                } catch (JSONException unused) {
                    bi = null;
                }
            } catch (JSONException unused2) {
                str = asString2;
            }
        } else {
            str = asString2;
            bi = null;
        }
        return new C2806hg(str, asString, linkedHashMap, z, asString3, z2, iIntValue, str3, jLongValue, asLong, bi);
    }
}
