package com.inmobi.media;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C2955na;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2955na implements InterfaceC2877ka {
    public final C2800ha a;

    public C2955na(C2800ha c2800ha) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2800ha, "incompleteLogData");
        this.a = c2800ha;
    }

    public final void a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("IncompleteLogFinalizer", "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "message");
        try {
            JSONArray jSONArray = this.a.b;
            Nb nb = Nb.ERROR;
            SimpleDateFormat simpleDateFormat = Qb.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nb, "logLevel");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("IncompleteLogFinalizer", "tag");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "message");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scope", "ERROR");
            jSONObject.put("timestamp", Qb.a.format(new Date()));
            jSONObject.put("tag", "IncompleteLogFinalizer");
            jSONObject.put("data", str);
            jSONArray.put(jSONObject);
        } catch (Exception unused) {
        }
    }

    public final void b(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("IncompleteLogFinalizer", "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("exitReason", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "value");
        try {
            this.a.a.put("exitReason", str);
        } catch (Exception unused) {
        }
    }

    public final Object b() {
        final String str = "IncompleteLogFinalizer";
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("IncompleteLogFinalizer", "tag");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            JSONObject jSONObject = this.a.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "<this>");
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(jSONObject.toString(), JsonUtils.EMPTY_JSON)) {
                JSONArray jSONArray = this.a.b;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONArray, "<this>");
                if (jSONArray.length() != 0) {
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
                    AbstractC2724ec.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.rA
                        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                        public final Object invoke() {
                            return C2955na.a(this.f19942hKqkFVOX, str);
                        }
                    });
                }
            }
            return C0227Gf.m17575EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            return C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2955na c2955na, String str) throws JSONException {
        C2800ha c2800ha = c2955na.a;
        JSONObject jSONObject = c2800ha.a;
        JSONArray jSONArray = c2800ha.b;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("vitals", jSONObject);
        jSONObject2.put("log", jSONArray);
        String string = jSONObject2.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        AbstractC2776gc.a(str, string, c2955na.a.c.a);
        String str2 = c2955na.a.c.a;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        Db db = c2955na.a.c;
        AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2929ma(new Db(str2, timeInMillis, 0, db.d, true, db.f), null), 1, null);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final Object a() {
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
            return C0227Gf.m17575EcrQTnpuWeUzy(C0227Gf.m17580zyhKqkFVOX(AbstractC2724ec.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.sA
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return C2955na.a(this.f19986hKqkFVOX);
                }
            })));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            return C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2955na c2955na) {
        AbstractC2776gc.a(c2955na.a.c.a);
        AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2903la(c2955na, null), 1, null);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
