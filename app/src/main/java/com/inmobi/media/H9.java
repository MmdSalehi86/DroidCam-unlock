package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.location.Location;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class H9 {
    public final String a;

    public H9(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        this.a = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public static void a(LinkedHashMap linkedHashMap) {
        boolean z;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (AbstractC2976o5.a(AbstractC2757fj.a) != null) {
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
            if (((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getCctEnabled()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        linkedHashMap.put("cct-enabled", String.valueOf(z));
    }

    public static void c(LinkedHashMap linkedHashMap) {
        SharedPreferences sharedPreferencesA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        String strValueOf = "";
        if (AbstractC2757fj.a != null && (sharedPreferencesA = AbstractC3042qj.a()) != null && sharedPreferencesA.contains("IABGPP_HDR_GppString")) {
            strValueOf = String.valueOf(sharedPreferencesA.getString("IABGPP_HDR_GppString", ""));
        }
        if (N3.a(strValueOf)) {
            linkedHashMap.put("gpp", strValueOf);
        }
    }

    public static void d(LinkedHashMap linkedHashMap) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        C3267zb c3267zb = C3267zb.a;
        HashMap map = new HashMap();
        Hh hh = AbstractC3223xj.a;
        Location locationA = (AbstractC2757fj.b() == null || AbstractC3223xj.a().getLocationEnabled()) ? C3267zb.a() : null;
        HashMap mapA = locationA != null ? C3267zb.a(locationA, true, AbstractC2625ag.a(AbstractC2757fj.a, "android.permission.ACCESS_FINE_LOCATION") ? C3267zb.a(1, 3) : null) : C3267zb.a(AbstractC2884kh.b(), false, null);
        for (Map.Entry entry : mapA.entrySet()) {
            map.put((String) entry.getKey(), entry.getValue().toString());
        }
        linkedHashMap.putAll(map);
        C3267zb c3267zb2 = C3267zb.a;
        HashMap map2 = new HashMap();
        String str = "DENIED";
        if (C3267zb.d() && C3267zb.e()) {
            str = "AUTHORISED";
        }
        Locale locale = Locale.ENGLISH;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase, "toLowerCase(...)");
        map2.put("loc-consent-status", lowerCase);
        linkedHashMap.putAll(map2);
    }

    public static void e(LinkedHashMap linkedHashMap) {
        JSONObject jSONObject;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        C2938mj c2938mj = C2938mj.a;
        c2938mj.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (C2938mj.a(0)) {
            linkedHashMap2.put("st", Long.valueOf(C2938mj.f));
        }
        if (C2938mj.a(5)) {
            M1 m1 = C2938mj.j;
            com.dev47apps.obsdroidcam.R1[] r1Arr = C2938mj.b;
            if (((Number) m1.getValue(c2938mj, r1Arr[0])).intValue() != -1) {
                linkedHashMap2.put("cnt", Integer.valueOf(((Number) m1.getValue(c2938mj, r1Arr[0])).intValue()));
            }
        }
        if (C2938mj.a(6)) {
            M1 m2 = C2938mj.k;
            com.dev47apps.obsdroidcam.R1[] r1Arr2 = C2938mj.b;
            if (((Number) m2.getValue(c2938mj, r1Arr2[1])).intValue() != -1) {
                linkedHashMap2.put("u-ret", Integer.valueOf(((Number) m2.getValue(c2938mj, r1Arr2[1])).intValue()));
            }
        }
        List listM25178jtfZsNJMl = AbstractC2183aYbLdHgw.m25178jtfZsNJMl(C2938mj.g);
        if (!C2938mj.a(1)) {
            listM25178jtfZsNJMl.set(0, -1);
        }
        if (!C2938mj.a(2)) {
            listM25178jtfZsNJMl.set(1, -1);
        }
        if (!C2938mj.a(3)) {
            listM25178jtfZsNJMl.set(2, -1);
        }
        if (!C2938mj.a(4)) {
            listM25178jtfZsNJMl.set(3, -1);
        }
        if (!AbstractC0361Ya.m19411zyhKqkFVOX(listM25178jtfZsNJMl) || !listM25178jtfZsNJMl.isEmpty()) {
            Iterator it = listM25178jtfZsNJMl.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() != -1) {
                    linkedHashMap2.put("dep", listM25178jtfZsNJMl);
                    break;
                }
            }
        }
        try {
            jSONObject = new JSONObject(linkedHashMap2);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.length() > 0) {
            String string = jSONObject.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            linkedHashMap.put("sData", string);
        }
    }

    public static void b(LinkedHashMap linkedHashMap) {
        C0239Ib c0239Ib;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        F5.a.getClass();
        C0239Ib c0239IbK = F5.k();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239IbK != null) {
            linkedHashMap.put(c0239IbK.m17686ixm(), c0239IbK.m17685RSAaYb());
        }
        C0239Ib c0239IbM = F5.m();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239IbM != null) {
            linkedHashMap.put(c0239IbM.m17686ixm(), c0239IbM.m17685RSAaYb());
        }
        C0239Ib c0239Ib2 = F5.j;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239Ib2 != null) {
            linkedHashMap.put(c0239Ib2.m17686ixm(), c0239Ib2.m17685RSAaYb());
        }
        Context context = AbstractC2757fj.a;
        C0239Ib c0239Ib3 = null;
        if (context == null) {
            c0239Ib = null;
        } else {
            Intent intentA = N3.a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            c0239Ib = new C0239Ib("d-bat-chrg", (intentA != null ? intentA.getIntExtra("status", -1) : -1) == 2 ? "1" : "0");
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239Ib != null) {
            linkedHashMap.put(c0239Ib.m17686ixm(), c0239Ib.m17685RSAaYb());
        }
        C0239Ib c0239IbQ = F5.q();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239IbQ != null) {
            linkedHashMap.put(c0239IbQ.m17686ixm(), c0239IbQ.m17685RSAaYb());
        }
        C0239Ib c0239IbH = F5.h();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239IbH != null) {
            linkedHashMap.put(c0239IbH.m17686ixm(), c0239IbH.m17685RSAaYb());
        }
        Context context2 = AbstractC2757fj.a;
        if (context2 != null) {
            Intent intentA2 = N3.a(context2, (BroadcastReceiver) null, new IntentFilter("android.intent.action.HEADSET_PLUG"));
            String str = xBrkh.WRWmRiby;
            c0239Ib3 = (intentA2 == null || intentA2.getIntExtra("state", 0) != 1) ? new C0239Ib(str, "0") : new C0239Ib(str, "1");
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239Ib3 != null) {
            linkedHashMap.put(c0239Ib3.m17686ixm(), c0239Ib3.m17685RSAaYb());
        }
        C0239Ib c0239IbI = F5.i();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239IbI != null) {
            linkedHashMap.put(c0239IbI.m17686ixm(), c0239IbI.m17685RSAaYb());
        }
        C0239Ib c0239IbJ = F5.j();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239IbJ != null) {
            linkedHashMap.put(c0239IbJ.m17686ixm(), c0239IbJ.m17685RSAaYb());
        }
        C0239Ib c0239IbF = F5.f();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239IbF != null) {
            linkedHashMap.put(c0239IbF.m17686ixm(), c0239IbF.m17685RSAaYb());
        }
        C0239Ib c0239IbL = F5.l();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        if (c0239IbL != null) {
            linkedHashMap.put(c0239IbL.m17686ixm(), c0239IbL.m17685RSAaYb());
        }
    }

    public static JSONObject a(String str) throws JSONException {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, UnvuQm.mElOXwmxDyMbM)) {
            return C2773g9.c.a();
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", str)) {
            C2696d9 c2696d9 = C2696d9.c;
            JSONObject jSONObject = new JSONObject();
            long j = c2696d9.a / 1000;
            if (j != 0) {
                jSONObject.put("a-lastAudioPlayedTs", String.valueOf(j));
            }
            int i = c2696d9.b;
            if (i > 0) {
                jSONObject.put("a-audioFreq", String.valueOf(i));
            }
            Context context = AbstractC2757fj.a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa qaA = Pa.a(context, "audio_pref_file");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_mute_count", "key");
                int i2 = qaA.a.getInt("user_mute_count", -1);
                if (i2 > 0) {
                    jSONObject.put("a-umc", String.valueOf(i2));
                }
            }
            return jSONObject;
        }
        return new JSONObject();
    }
}
