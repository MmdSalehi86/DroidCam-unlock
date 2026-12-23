package com.inmobi.media;

import android.content.Context;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Xh {
    public final Context a;
    public final long b;
    public final int c;
    public boolean d;
    public final Pb e;
    public final C2680cj f;
    public final List g;
    public final ConcurrentHashMap h;
    public final AtomicBoolean i;
    public String j;
    public final AtomicInteger k;

    public Xh(Context context, double d, Nb nb, long j, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nb, "logLevel");
        this.a = context;
        this.b = j;
        this.c = i;
        this.d = false;
        this.e = new Pb(nb);
        this.f = new C2680cj(d);
        this.g = Collections.synchronizedList(new ArrayList());
        this.h = new ConcurrentHashMap();
        this.i = new AtomicBoolean(false);
        this.j = "";
        this.k = new AtomicInteger(0);
    }

    public final void a(Nb nb, String str, String str2) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nb, "logLevel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        if (this.i.get()) {
            return;
        }
        SimpleDateFormat simpleDateFormat = Qb.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nb, "logLevel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scope", nb.name());
        jSONObject.put("timestamp", Qb.a.format(new Date()));
        jSONObject.put("tag", str);
        jSONObject.put("data", str2);
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
        AbstractC2724ec.a(new Vh(this, nb, jSONObject, null));
    }

    public final void b() {
        Objects.toString(this.i);
        if ((this.d || this.f.a()) && !this.i.getAndSet(true)) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
            AbstractC2724ec.a(new Uh(this, null));
        }
    }

    public final String c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        synchronized (this.h) {
            try {
                for (Map.Entry entry : this.h.entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
        jSONObject.put("vitals", jSONObject2);
        jSONObject.put("log", d());
        String string = jSONObject.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }

    public final JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        List list = this.g;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(list, "logData");
        synchronized (list) {
            try {
                List list2 = this.g;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(list2, "logData");
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    jSONArray.put((JSONObject) it.next());
                }
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONArray;
    }

    public final boolean e() throws JSONException {
        if (this.g.isEmpty() || this.h.isEmpty()) {
            return true;
        }
        String strC = c();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strC, "<this>");
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strC, JsonUtils.EMPTY_JSON);
    }

    public final void b(boolean z) {
        Objects.toString(this.i);
        if (this.i.get()) {
            return;
        }
        this.d = z;
    }

    public final void a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "value");
        Objects.toString(this.i);
        if (this.i.get()) {
            return;
        }
        this.h.put(str, str2);
    }

    public final void a() {
        Objects.toString(this.i);
        if ((this.d || this.f.a()) && !this.i.get()) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
            AbstractC2724ec.a(new Th(this, null));
        }
    }

    public final void a(final boolean z) {
        Objects.toString(this.i);
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
        if (C0227Gf.m17583oBRSAaY(AbstractC2724ec.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ks
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Xh.a(this.f19367hKqkFVOX, z);
            }
        })) != null) {
            try {
                C0227Gf.m17575EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Xh xh, boolean z) {
        if (xh.e()) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (xh.j.length() == 0) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
            xh.j = AbstractC2724ec.a(xh.a, timeInMillis);
        }
        if (xh.a(xh.j)) {
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new Wh(xh, timeInMillis, z, null), 1, null);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final boolean a(String str) {
        return AbstractC2776gc.a("RemoteLogger", c(), str);
    }
}
