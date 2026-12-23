package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.media.core.config.models.Config;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.i4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2820i4 {
    public final C3057r9 a;

    public C2820i4(C3057r9 c3057r9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.a = c3057r9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2794h4 c2794h4;
        Config config;
        if (abstractC1771ixm instanceof C2794h4) {
            c2794h4 = (C2794h4) abstractC1771ixm;
            int i = c2794h4.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2794h4.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2794h4 = new C2794h4(this, abstractC1771ixm);
            }
        } else {
            c2794h4 = new C2794h4(this, abstractC1771ixm);
        }
        Object objA = c2794h4.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2794h4.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            c2794h4.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM config_db", null), c2794h4);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        ((List) objA).toString();
        ArrayList arrayList = new ArrayList();
        for (ContentValues contentValues : (Iterable) objA) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(contentValues, "<this>");
            String asString = contentValues.getAsString("config_value");
            Long asLong = contentValues.getAsLong("update_ts");
            try {
                JSONObject jSONObject = new JSONObject(asString);
                String asString2 = contentValues.getAsString("config_type");
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asString2, "getAsString(...)");
                com.dev47apps.obsdroidcam.N.m18273ixm(asLong);
                long jLongValue = asLong.longValue();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(asString2, "configType");
                Class clsA = B4.a(asString2);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(clsA, "type");
                config = (Config) clsA.cast(AbstractC3240ya.a(jSONObject, clsA, null, null));
                if (config != null) {
                    config.setLastUpdateTimeStamp(jLongValue);
                } else {
                    config = null;
                }
            } catch (Exception unused) {
            }
            String.valueOf(config);
            if (config != null) {
                arrayList.add(config);
            }
        }
        return arrayList;
    }
}
