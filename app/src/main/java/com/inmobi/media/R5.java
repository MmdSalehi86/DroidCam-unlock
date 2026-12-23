package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;
import com.dev47apps.obsdroidcam.C0488cf;
import com.dev47apps.obsdroidcam.C0572ea;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class R5 {
    public static String c;
    public static JSONObject f;
    public static Integer g;
    public static Float h;
    public static final boolean i;
    public static final T5 a = new T5(0, 0, 2.0f);
    public static final Q5 b = new Q5(0, 0);
    public static float d = -1.0f;
    public static boolean e = true;

    static {
        F5.a.getClass();
        i = F5.w();
    }

    public static String a() {
        Display displayA;
        Context context = AbstractC2757fj.a;
        if (context == null || (displayA = a(context)) == null) {
            return "0x0";
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getMetrics(displayMetrics);
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    public static float b() {
        Display displayA;
        if (d == -1.0f) {
            Context context = AbstractC2757fj.a;
            if (context == null || (displayA = a(context)) == null) {
                return 2.0f;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayA.getMetrics(displayMetrics);
            float f2 = displayMetrics.density;
            if (f2 == 0.0f) {
                return 2.0f;
            }
            d = f2;
        }
        return d;
    }

    public static HashMap c() {
        HashMap map = new HashMap();
        try {
            map.put("d-device-screen-density", String.valueOf(b()));
            map.put("d-device-screen-size", e());
            map.put("d-density-dependent-screen-size", a());
            map.put("d-orientation", String.valueOf((int) g()));
            Float f2 = h;
            map.put("d-textsize", String.valueOf(f2 != null ? f2.floatValue() : 37.0f));
            return map;
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
            e2.getMessage();
            return map;
        }
    }

    public static T5 d() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return a;
        }
        Display displayA = a(context);
        if (displayA == null) {
            return a;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        return new T5((int) (displayMetrics.widthPixels / f2), (int) (displayMetrics.heightPixels / f2), f2);
    }

    public static String e() {
        T5 t5D = d();
        return t5D.a + "X" + t5D.b;
    }

    public static Integer f() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return null;
        }
        int i2 = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", -1);
        if (i2 == 0 || i2 == 1) {
            return 0;
        }
        return i2 != 2 ? null : 1;
    }

    public static byte g() {
        Display displayA;
        int rotation;
        Context context = AbstractC2757fj.a;
        if (context == null || (displayA = a(context)) == null || (rotation = displayA.getRotation()) == 0) {
            return (byte) 1;
        }
        if (rotation == 1) {
            return (byte) 3;
        }
        if (rotation == 2) {
            return (byte) 2;
        }
        if (rotation == 3) {
            return (byte) 4;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
        return (byte) 1;
    }

    public static T5 h() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return a;
        }
        Display displayA = a(context);
        if (displayA == null) {
            return a;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getRealMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        return new T5((int) (displayMetrics.widthPixels / f2), (int) (displayMetrics.heightPixels / f2), f2);
    }

    public static void i() {
        if (i) {
            if (f() != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
                return;
            }
            Context context = AbstractC2757fj.a;
            if (context == null) {
                return;
            }
            ConcurrentHashMap concurrentHashMap = Qa.b;
            Qa qaA = Pa.a(context, "display_info_store");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("nav_bar_type", "key");
            int i2 = qaA.a.getInt("nav_bar_type", -1);
            Integer numValueOf = Integer.valueOf(i2);
            g = numValueOf;
            if (i2 == -1) {
                numValueOf = null;
            }
            g = numValueOf;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
        }
    }

    public static void j() {
        Context context;
        if (i && (context = AbstractC2757fj.a) != null) {
            ConcurrentHashMap concurrentHashMap = Qa.b;
            Qa qaA = Pa.a(context, "display_info_store");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("safe_area", "key");
            JSONObject jSONObject = null;
            String string = qaA.a.getString("safe_area", null);
            if (string != null) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
                }
            }
            f = jSONObject;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
            Objects.toString(f);
        }
    }

    public static final void b(WindowInsets windowInsets, Context context) {
        try {
            String string = windowInsets.getSystemGestureInsets().toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            String[] strArr = (String[]) new C0488cf("Insets").m19755RSAaYb(string, 0).toArray(new String[0]);
            StringBuffer stringBuffer = new StringBuffer();
            if (strArr.length > 1) {
                String[] strArr2 = (String[]) new C0488cf(",").m19755RSAaYb(new C0488cf("[^0-9,=a-zA-Z]*").m19756ixm(strArr[1], ""), 0).toArray(new String[0]);
                stringBuffer.append("{");
                int length = strArr2.length;
                for (int i2 = 0; i2 < length; i2++) {
                    String[] strArr3 = (String[]) new C0488cf("=").m19755RSAaYb(strArr2[i2], 0).toArray(new String[0]);
                    if (strArr3.length == 2) {
                        stringBuffer.append("\"" + strArr3[0] + "\"");
                        stringBuffer.append(":");
                        stringBuffer.append(N3.b(((float) Integer.parseInt(strArr3[1])) / b()));
                        if (i2 < strArr2.length - 1) {
                            stringBuffer.append(", ");
                        }
                    }
                }
                stringBuffer.append("}");
            }
            if (stringBuffer.length() > 0) {
                c = stringBuffer.toString();
                ConcurrentHashMap concurrentHashMap = Qa.b;
                com.dev47apps.obsdroidcam.N.m18273ixm(context);
                Pa.a(context, "display_info_store").a("gesture_margin", stringBuffer.toString(), false);
            }
        } catch (Exception unused) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
        }
    }

    public static void a(final Integer num) {
        final Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.we
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.R5.a(num, context);
            }
        };
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void c(Context context) {
        Window window;
        WindowInsets rootWindowInsets;
        if (e || !(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return;
        }
        a(rootWindowInsets, context);
    }

    public static void a(final LinkedHashMap linkedHashMap) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "value");
        final Context context = AbstractC2757fj.a;
        if (context == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ye
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                com.inmobi.media.R5.a(linkedHashMap, context);
            }
        };
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static void a(final WindowInsets windowInsets, final Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "insets");
        if (e) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.xe
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.R5.b(windowInsets, context);
            }
        };
        Context context2 = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static Display a(Context context) {
        F5.a.getClass();
        Object systemService = context.getSystemService("display");
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        if (displayManager != null) {
            return displayManager.getDisplay(0);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public static int a(WindowInsets windowInsets) {
        int i2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "insets");
        F5.a.getClass();
        if (F5.t()) {
            Tf tfA = Uf.a(g());
            Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.m5289qkFVOXoBRSAaY());
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(insets, "getInsets(...)");
            int iOrdinal = tfA.ordinal();
            i2 = 1;
            if (iOrdinal == 0) {
                if (insets.left == 0 && insets.right == 0) {
                    i2 = 0;
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        if (insets.right == 0 && insets.bottom == 0) {
                            i2 = 0;
                        }
                    } else {
                        throw new C0572ea();
                    }
                } else if (insets.left == 0) {
                    i2 = 0;
                }
            } else if (insets.left == 0 && insets.bottom == 0) {
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
        return i2;
    }

    public static final void a(Map map, Context context) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
        Objects.toString(map);
        if (f == null) {
            f = new JSONObject();
        }
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            JSONObject jSONObject = f;
            if (jSONObject != null) {
                jSONObject.put(String.valueOf(iIntValue), map.get(Integer.valueOf(iIntValue)));
            }
        }
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qaA = Pa.a(context, "display_info_store");
        JSONObject jSONObject2 = f;
        qaA.a("safe_area", jSONObject2 != null ? jSONObject2.toString() : null, false);
    }

    public static Q5 b(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        Display displayA = a(context);
        if (displayA == null) {
            return b;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getRealMetrics(displayMetrics);
        return new Q5(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static final void a(Integer num, Context context) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
        g = num;
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Pa.a(context, "display_info_store").a("nav_bar_type", num != null ? num.intValue() : -1, false);
    }
}
