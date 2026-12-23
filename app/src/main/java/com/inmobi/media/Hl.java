package com.inmobi.media;

import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.AbstractC2290oBRSAaYb;
import com.dev47apps.obsdroidcam.C0488cf;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.sdk.InMobiSdk;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Hl {
    public static final InterfaceC2206gwGPDjtfZsNJM a;
    public static final C0488cf b;
    public static final Set c;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        a = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC2290oBRSAaYb.m25459EcrQTnpuWeUzy(executorServiceNewSingleThreadExecutor).plus(AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null)));
        b = new C0488cf("com\\.inmobi\\.(adquality|ads|commons|compliance|constants|logging|media|sdk|signals|unification|unifiedId)");
        Method[] declaredMethods = PublisherCallbacks.class.getDeclaredMethods();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            arrayList.add(method.getName());
        }
        c = AbstractC2183aYbLdHgw.m25151AaYbLdH(arrayList);
    }

    public static final String a(Thread thread, Throwable th) {
        String string;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(th, wpHIHuNE.QaCTnGXN);
        JSONObject jSONObject = new JSONObject();
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            com.dev47apps.obsdroidcam.N.m18273ixm(stackTrace);
            boolean zB = b(stackTrace);
            if (!zB) {
                string = "";
            } else if (stackTrace.length >= AbstractC2619aa.a().getCrashConfig().getMaxLengthOfStackTrace()) {
                string = "Did not append stackTrace to avoid potential ANR because of the large size of the stack trace";
            } else {
                StackTraceElement[] stackTrace2 = th.getStackTrace();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(stackTrace2, "getStackTrace(...)");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(stackTrace2, "<this>");
                StringBuilder sb = new StringBuilder();
                for (StackTraceElement stackTraceElement : stackTrace2) {
                    sb.append(stackTraceElement.toString());
                    sb.append('\n');
                }
                string = sb.toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            }
            jSONObject.put("name", th.getClass().getSimpleName());
            jSONObject.put("message", th.getMessage());
            jSONObject.put("stack", string);
            if (thread != null) {
                jSONObject.put("thread", thread.getName());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AbstractC2619aa.a(jSONObject, zB, jCurrentTimeMillis);
            AbstractC3167vf.a(jSONObject, th instanceof OutOfMemoryError, zB, jCurrentTimeMillis);
            String string2 = jSONObject.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
            return string2;
        } catch (OutOfMemoryError unused) {
            return "Did not append stackTrace to avoid potential ANR because of the large size of the stack trace";
        } catch (JSONException e) {
            e.toString();
            return "";
        }
    }

    public static final boolean b(StackTraceElement[] stackTraceElementArr) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(stackTraceElementArr, "<this>");
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length && !a(stackTraceElementArr[i], InMobiInterstitial.a.class.getSuperclass()) && !a(stackTraceElementArr[i], InMobiInterstitial.a.class) && !a(stackTraceElementArr[i], Uc.class) && !a(stackTraceElementArr[i], InMobiBanner.a.class) && !a(stackTraceElementArr[i], InMobiBanner.a.class.getSuperclass()) && (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(stackTraceElementArr[i].getClassName(), InMobiSdk.class.getName()) || !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(stackTraceElementArr[i].getMethodName(), "fireListener")); i++) {
            String className = stackTraceElementArr[i].getClassName();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(className, "getClassName(...)");
            String name = C2614a5.class.getName();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(name, "getName(...)");
            if (com.dev47apps.obsdroidcam.Pk.m18505zyhKq(className, name, false, 2, null)) {
                break;
            }
            String className2 = stackTraceElementArr[i].getClassName();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(className2, "getClassName(...)");
            if (b.m19757zyhKqkFVOX(className2)) {
                return true;
            }
        }
        return false;
    }

    public static final String a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("AppExitEvent", "name");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "message");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "trace");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", "AppExitEvent");
            jSONObject.put("message", str);
            jSONObject.put("stack", str2);
        } catch (JSONException e) {
            e.toString();
        }
        String string = jSONObject.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }

    public static final String a(StackTraceElement[] stackTraceElementArr) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("Blocked", "name");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("MainThreadBlocked", "message");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(stackTraceElementArr, "stackTrace");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", "Blocked");
            jSONObject.put("message", "MainThreadBlocked");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(stackTraceElementArr, "<this>");
            StringBuilder sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                sb.append(stackTraceElement.toString());
                sb.append('\n');
            }
            String string = sb.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            jSONObject.put("stack", string);
        } catch (JSONException e) {
            e.toString();
        }
        String string2 = jSONObject.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
        return string2;
    }

    public static final boolean a(C2645ba c2645ba) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2645ba, "<this>");
        if (c2645ba instanceof C2640b5) {
            StackTraceElement[] stackTraceElementArr = ((C2640b5) c2645ba).g;
            if (stackTraceElementArr == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("stackTrace");
                stackTraceElementArr = null;
            }
            return b(stackTraceElementArr);
        }
        if (c2645ba instanceof D1) {
            D1 d1 = (D1) c2645ba;
            if (d1.g != 6) {
                return false;
            }
            return b.m19757zyhKqkFVOX(d1.h);
        }
        if (c2645ba instanceof C3202wo) {
            return b(((C3202wo) c2645ba).g);
        }
        return false;
    }

    public static final boolean a(StackTraceElement stackTraceElement, Class cls) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(stackTraceElement, "<this>");
        return cls != null && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(stackTraceElement.getClassName(), cls.getName()) && c.contains(stackTraceElement.getMethodName());
    }

    public static final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "runnable");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(a, null, null, new Dl(interfaceC1907DjtfZs, null), 3, null);
    }
}
