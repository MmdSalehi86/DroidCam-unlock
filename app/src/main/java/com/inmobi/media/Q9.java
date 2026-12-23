package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Q9 {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static boolean c;
    public static boolean d;
    public static JSONObject e;
    public static JSONObject f;

    public static final void a(JSONObject jSONObject) {
        synchronized (b) {
            try {
                Objects.toString(f);
                Objects.toString(jSONObject);
                f = jSONObject;
                d = true;
                Context context = AbstractC2757fj.a;
                if (context != null) {
                    ConcurrentHashMap concurrentHashMap = Qa.b;
                    Qa qaA = Pa.a(context, "unified_id_info_store");
                    JSONObject jSONObject2 = f;
                    if (jSONObject2 == null) {
                        qaA.a("publisher_provided_unified_id");
                    } else {
                        qaA.a("publisher_provided_unified_id", String.valueOf(jSONObject2), false);
                        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final JSONObject b() {
        synchronized (a) {
            if (c) {
                return e;
            }
            c = true;
            Context context = AbstractC2757fj.a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa qaA = Pa.a(context, "unified_id_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ufids", "key");
                String string = qaA.a.getString("ufids", null);
                if (string != null) {
                    try {
                        e = new JSONObject(string);
                    } catch (JSONException e2) {
                        e2.getMessage();
                    }
                    return e;
                }
            }
            return null;
        }
    }

    public static final JSONObject a() {
        synchronized (b) {
            if (d) {
                Objects.toString(f);
                return f;
            }
            d = true;
            Context context = AbstractC2757fj.a;
            String string = null;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa qaA = Pa.a(context, "unified_id_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("publisher_provided_unified_id", "key");
                string = qaA.a.getString("publisher_provided_unified_id", null);
            }
            try {
                try {
                    f = new JSONObject(string);
                } catch (JSONException e2) {
                    e2.getMessage();
                }
            } catch (NullPointerException e3) {
                e3.getMessage();
            }
            Objects.toString(f);
            return f;
        }
    }

    public static final void b(JSONObject jSONObject) {
        synchronized (a) {
            try {
                e = jSONObject;
                c = true;
                Context context = AbstractC2757fj.a;
                if (context != null) {
                    ConcurrentHashMap concurrentHashMap = Qa.b;
                    Qa qaA = Pa.a(context, "unified_id_info_store");
                    JSONObject jSONObject2 = e;
                    if (jSONObject2 == null) {
                        qaA.a("ufids");
                    } else {
                        qaA.a("ufids", String.valueOf(jSONObject2), false);
                    }
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
                    JSONObject jSONObject3 = e;
                    if (jSONObject3 == null) {
                        editorEdit.remove("InMobi_unifiedId");
                    } else {
                        editorEdit.putString(DkmxfR.yCiLMAcWwo, String.valueOf(jSONObject3));
                    }
                    editorEdit.apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
