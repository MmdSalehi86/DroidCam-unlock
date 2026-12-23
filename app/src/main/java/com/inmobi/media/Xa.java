package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Xa implements Zf {
    public CrashConfig a;
    public C3106t6 b;
    public final C2671ca c;
    public final InterfaceC1907DjtfZs d;

    public Xa(CrashConfig crashConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(crashConfig, "crashConfig");
        this.a = crashConfig;
        this.c = new C2671ca(crashConfig);
        this.d = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.js
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Xa.a(this.f19311hKqkFVOX, (com.inmobi.media.N2) obj);
            }
        };
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Xa xa, N2 n2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n2, "it");
        int i = n2.a;
        if (i != 1 && i != 2) {
            switch (i) {
                case 150:
                case 151:
                case ModuleDescriptor.MODULE_VERSION /* 152 */:
                    Map map = n2.c;
                    if (map != null && map.containsKey("data")) {
                        Object obj = n2.c.get("data");
                        com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj, "null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
                        C2645ba c2645ba = (C2645ba) obj;
                        xa.getClass();
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2645ba, "incident");
                        Hl.a(new Wa(xa, c2645ba, null));
                    }
                    break;
            }
        } else {
            C3106t6 c3106t6 = xa.b;
            if (c3106t6 != null) {
                c3106t6.f.set(false);
                c3106t6.g.set(true);
                InterfaceC0912m0 interfaceC0912m0 = c3106t6.j;
                if (interfaceC0912m0 != null) {
                    InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
                }
                c3106t6.j = null;
                c3106t6.i = null;
            }
            xa.b = null;
            ((Kc) AbstractC2757fj.e.getValue()).a(xa.d);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00aa, code lost:
    
        if (r13.a(r15, (com.dev47apps.obsdroidcam.AbstractC1771ixm) r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ff, code lost:
    
        if (r13 == r1) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Xa xa, C2645ba c2645ba, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Sa sa;
        int iIntValue;
        C2645ba c2645ba2;
        String str;
        Object objA;
        xa.getClass();
        if (abstractC1771ixm instanceof Sa) {
            sa = (Sa) abstractC1771ixm;
            int i = sa.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                sa.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                sa = new Sa(xa, abstractC1771ixm);
            }
        } else {
            sa = new Sa(xa, abstractC1771ixm);
        }
        Object objA2 = sa.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = sa.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
            long jCurrentTimeMillis = System.currentTimeMillis() - (xa.a.getEventTTL() * ((long) 1000));
            Y9 y9 = (Y9) AbstractC2619aa.a.getValue();
            sa.a = c2645ba;
            sa.d = 1;
            if (y9.a(jCurrentTimeMillis, sa) != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            c2645ba = sa.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
        } else if (i2 == 2) {
            c2645ba = sa.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
            iIntValue = (((Number) objA2).intValue() + 1) - xa.a.getMaxEventsToPersist();
            if (iIntValue > 0) {
                Y9 y10 = (Y9) AbstractC2619aa.a.getValue();
                sa.a = c2645ba;
                sa.d = 3;
            }
            c2645ba2 = c2645ba;
            Y9 y11 = (Y9) AbstractC2619aa.a.getValue();
            sa.a = null;
            sa.d = 4;
            C3057r9 c3057r9 = y11.b;
            String str2 = y11.a;
            c2645ba2.getClass();
            ContentValues contentValues = new ContentValues();
            contentValues.put("eventId", c2645ba2.e);
            contentValues.put("componentType", c2645ba2.f);
            contentValues.put("eventType", c2645ba2.a);
            str = c2645ba2.b;
            if (str == null) {
                str = "";
            }
            contentValues.put("payload", str);
            contentValues.put("ts", String.valueOf(c2645ba2.c));
            objA = c3057r9.a(str2, contentValues, 4, sa);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else if (i2 == 3) {
            c2645ba2 = sa.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
            Y9 y12 = (Y9) AbstractC2619aa.a.getValue();
            sa.a = null;
            sa.d = 4;
            C3057r9 c3057r10 = y12.b;
            String str3 = y12.a;
            c2645ba2.getClass();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("eventId", c2645ba2.e);
            contentValues2.put("componentType", c2645ba2.f);
            contentValues2.put("eventType", c2645ba2.a);
            str = c2645ba2.b;
            if (str == null) {
                str = "";
            }
            contentValues2.put("payload", str);
            contentValues2.put("ts", String.valueOf(c2645ba2.c));
            objA = c3057r10.a(str3, contentValues2, 4, sa);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA2);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        Y9 y13 = (Y9) AbstractC2619aa.a.getValue();
        sa.a = c2645ba;
        sa.d = 2;
        objA2 = y13.a(sa);
        if (objA2 != objM18390jtfZsNJMlC) {
            iIntValue = (((Number) objA2).intValue() + 1) - xa.a.getMaxEventsToPersist();
            if (iIntValue > 0) {
                Y9 y14 = (Y9) AbstractC2619aa.a.getValue();
                sa.a = c2645ba;
                sa.d = 3;
            }
            c2645ba2 = c2645ba;
            Y9 y15 = (Y9) AbstractC2619aa.a.getValue();
            sa.a = null;
            sa.d = 4;
            C3057r9 c3057r11 = y15.b;
            String str4 = y15.a;
            c2645ba2.getClass();
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("eventId", c2645ba2.e);
            contentValues3.put("componentType", c2645ba2.f);
            contentValues3.put("eventType", c2645ba2.a);
            str = c2645ba2.b;
            if (str == null) {
                str = "";
            }
            contentValues3.put("payload", str);
            contentValues3.put("ts", String.valueOf(c2645ba2.c));
            objA = c3057r11.a(str4, contentValues3, 4, sa);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return objM18390jtfZsNJMlC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(Xa xa, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Va va;
        xa.getClass();
        if (abstractC1771ixm instanceof Va) {
            va = (Va) abstractC1771ixm;
            int i = va.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                va.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                va = new Va(xa, abstractC1771ixm);
            }
        } else {
            va = new Va(xa, abstractC1771ixm);
        }
        Object objA = va.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = va.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            Y9 y9 = (Y9) AbstractC2619aa.a.getValue();
            va.c = 1;
            objA = y9.a(va);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        if (((Number) objA).intValue() > 0) {
            xa.a();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a() {
        Xa xa;
        C2873k6 eventConfig = this.a.getEventConfig();
        eventConfig.k = this.a.getUrl();
        C3106t6 c3106t6 = this.b;
        if (c3106t6 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eventConfig, "eventConfig");
            c3106t6.i = eventConfig;
            xa = this;
        } else {
            xa = this;
            xa.b = new C3106t6("crash", (Y9) AbstractC2619aa.a.getValue(), xa, this.a.getEventConfig(), null);
        }
        C3106t6 c3106t7 = xa.b;
        if (c3106t7 != null) {
            c3106t7.a(false);
        }
    }

    @Override // com.inmobi.media.Zf
    public final Object a(vIEcrQTn viecrqtn) {
        int iA;
        String string;
        F5.a.getClass();
        int iN = F5.n();
        int i = 1;
        if (iN == 0 || iN != 1) {
            iA = this.a.getMobileConfig().a();
        } else {
            iA = this.a.getWifiConfig().a();
        }
        List<C2645ba> list = (List) AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new Ra(iA, null), 1, null);
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC2253ZsNJMlC.m25398RSAaYb(((C2645ba) it.next()).d));
            }
            try {
                HashMap map = new HashMap(F5.a.a(false));
                map.put("im-accid", AbstractC2757fj.c);
                map.put("version", "2.0.0");
                map.put("component", "crash");
                map.put("mk-version", AbstractC2783gj.a());
                map.putAll(E1.e);
                map.put("tp", AbstractC2783gj.b);
                String str = AbstractC2783gj.a;
                if (str == null) {
                    str = "";
                }
                map.put("tpVer", str);
                JSONObject jSONObject = new JSONObject(map);
                JSONArray jSONArray = new JSONArray();
                for (C2645ba c2645ba : list) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("eventId", c2645ba.e);
                    jSONObject2.put("eventType", c2645ba.a);
                    String str2 = c2645ba.b;
                    if (str2 == null) {
                        str2 = "";
                    }
                    int length = str2.length() - i;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 <= length) {
                        boolean z2 = com.dev47apps.obsdroidcam.N.m18279qkFVOXoBRSAaY(str2.charAt(!z ? i2 : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i2++;
                        } else {
                            z = true;
                        }
                    }
                    if (str2.subSequence(i2, length + 1).toString().length() > 0) {
                        String str3 = c2645ba.b;
                        if (str3 == null) {
                            str3 = "";
                        }
                        jSONObject2.put("crash_report", str3);
                    }
                    jSONObject2.put("ts", c2645ba.c);
                    jSONArray.put(jSONObject2);
                    i = 1;
                }
                jSONObject.put("crash", jSONArray);
                string = jSONObject.toString();
            } catch (JSONException unused) {
                string = null;
            }
            if (string != null) {
                return new C2925m6(string, arrayList);
            }
        }
        return null;
    }
}
