package com.inmobi.media;

import android.content.ContentValues;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2690d3 {
    public final C3057r9 a;

    public C2690d3(C3057r9 c3057r9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.a = c3057r9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(int i, int i2, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2612a3 c2612a3;
        if (abstractC1771ixm instanceof C2612a3) {
            c2612a3 = (C2612a3) abstractC1771ixm;
            int i3 = c2612a3.c;
            if ((i3 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2612a3.c = i3 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2612a3 = new C2612a3(this, abstractC1771ixm);
            }
        } else {
            c2612a3 = new C2612a3(this, abstractC1771ixm);
        }
        Object objA = c2612a3.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i4 = c2612a3.c;
        if (i4 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            String str = "SELECT * FROM click WHERE ts < " + (System.currentTimeMillis() - ((long) i2)) + " ORDER BY ts ASC LIMIT " + i;
            C3057r9 c3057r9 = this.a;
            c2612a3.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, str, null), c2612a3);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        Iterable<ContentValues> iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 10));
        for (ContentValues contentValues : iterable) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(contentValues, "<this>");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String asString = contentValues.getAsString("track_extras");
            if (asString != null) {
                try {
                    JSONObject jSONObject = new JSONObject(asString);
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "<this>");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject.get(next);
                        com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj, "null cannot be cast to non-null type kotlin.String");
                        linkedHashMap2.put(next, (String) obj);
                    }
                    linkedHashMap.putAll(linkedHashMap2);
                } catch (Exception unused) {
                }
            }
            Integer asInteger = contentValues.getAsInteger("id");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asInteger, "getAsInteger(...)");
            int iIntValue = asInteger.intValue();
            String asString2 = contentValues.getAsString("url");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asString2, "getAsString(...)");
            Boolean asBoolean = contentValues.getAsBoolean("follow_redirect");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asBoolean, "getAsBoolean(...)");
            boolean zBooleanValue = asBoolean.booleanValue();
            Boolean asBoolean2 = contentValues.getAsBoolean("ping_in_webview");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asBoolean2, "getAsBoolean(...)");
            boolean zBooleanValue2 = asBoolean2.booleanValue();
            Integer asInteger2 = contentValues.getAsInteger("pending_attempts");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asInteger2, "getAsInteger(...)");
            int iIntValue2 = asInteger2.intValue();
            Long asLong = contentValues.getAsLong("ts");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asLong, "getAsLong(...)");
            long jLongValue = asLong.longValue();
            Long asLong2 = contentValues.getAsLong(FVRkcAUBdBL.vUKWBdSy);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asLong2, "getAsLong(...)");
            arrayList.add(new Z2(iIntValue, asString2, linkedHashMap, zBooleanValue, zBooleanValue2, iIntValue2, jLongValue, asLong2.longValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2638b3 c2638b3;
        if (abstractC1771ixm instanceof C2638b3) {
            c2638b3 = (C2638b3) abstractC1771ixm;
            int i = c2638b3.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2638b3.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2638b3 = new C2638b3(this, abstractC1771ixm);
            }
        } else {
            c2638b3 = new C2638b3(this, abstractC1771ixm);
        }
        Object objA = c2638b3.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2638b3.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            c2638b3.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2825i9(c3057r9, "SELECT COUNT(*) FROM click", null), c2638b3);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(((Number) objA).intValue() != 0);
    }
}
