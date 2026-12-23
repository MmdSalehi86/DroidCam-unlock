package com.inmobi.media;

import android.content.Context;
import android.util.Log;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.core.content.ContextCompat;
import com.dev47apps.obsdroidcam.AaYbLdHgwGP;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0333Ua;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtf;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.iab.omid.library.inmobi.Omid;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3225xl {
    public static boolean b;
    public static final C3225xl a = new C3225xl();
    public static final C3069rl c = new C3069rl();

    public static boolean a() {
        int i;
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(C0333Ua.class).mo17399RSAaYb();
            i = 0;
        } catch (NoClassDefFoundError e) {
            Log.d("xl", "Missing required dependency: com.squareup.okhttp3:okhttp (OkHttpClient)", e);
            i = 1;
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(AaYbLdHgwGP.class).mo17399RSAaYb();
        } catch (NoClassDefFoundError e2) {
            i++;
            Log.d("xl", "Missing required dependency: com.squareup.okio:okio (BufferedSource)", e2);
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(InterfaceC2206gwGPDjtfZsNJM.class).mo17399RSAaYb();
        } catch (NoClassDefFoundError e3) {
            i++;
            Log.d("xl", "Missing required dependency: org.jetbrains.kotlinx:kotlinx-coroutines-android (CoroutineScope)", e3);
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(C2350wGPDjtfZsNJMl.class).mo17399RSAaYb();
        } catch (NoClassDefFoundError e4) {
            i++;
            Log.d("xl", "Missing required dependency: org.jetbrains.kotlinx:kotlinx-coroutines-android (Dispatchers)", e4);
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(AdvertisingIdClient.class).mo17399RSAaYb();
        } catch (NoClassDefFoundError e5) {
            i++;
            Log.d("xl", "Missing required dependency: com.google.android.gms:play-services-ads-identifier (AdvertisingIdClient)", e5);
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(ContextCompat.class).mo17399RSAaYb();
        } catch (NoClassDefFoundError e6) {
            i++;
            Log.d("xl", "Missing required dependency: androidx.core:core-ktx (ContextCompat)", e6);
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(RSAaYbLdHgwGPDjtf.class).mo17399RSAaYb();
        } catch (NoClassDefFoundError e7) {
            i++;
            Log.d("xl", "Missing required dependency: Kotlin stdlib (EnumEntries) - upgrade Kotlin version", e7);
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(CustomTabsClient.class).mo17399RSAaYb();
        } catch (NoClassDefFoundError e8) {
            i++;
            Log.d("xl", "Missing required dependency: androidx.browser:browser (CustomTabsClient)", e8);
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(Omid.class).mo17399RSAaYb();
        } catch (NoClassDefFoundError e9) {
            i++;
            Log.d("xl", "Missing required dependency: com.iab.omid.library.inmobi:omsdk-android (Omid)", e9);
        }
        if (i > 0) {
            Log.d("xl", "Total no missing dependencies = " + i);
        }
        return i > 0;
    }

    public static boolean b(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qaA = Pa.a(context, "sdk_version_store");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("sdk_version", "key");
        if (qaA.a.getString("sdk_version", null) == null) {
            return true;
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        Qa qaA2 = Pa.a(context, "sdk_version_store");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("sdk_version", "key");
        return !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(qaA2.a.getString("sdk_version", null), "11.3.0");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
    
        if (r8.a(r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3121tl c3121tl;
        if (abstractC1771ixm instanceof C3121tl) {
            c3121tl = (C3121tl) abstractC1771ixm;
            int i = c3121tl.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3121tl.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3121tl = new C3121tl(this, abstractC1771ixm);
            }
        } else {
            c3121tl = new C3121tl(this, abstractC1771ixm);
        }
        Object obj = c3121tl.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3121tl.c;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                Yk.a();
                AppSetIdInfo appSetIdInfo = F1.a;
                E3.f();
                c3121tl.c = 1;
                if (C3172vk.b(c3121tl) == objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else if (i2 == 2) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                Io io = Io.a;
                AbstractC2627ai.c.set(true);
                AbstractC2627ai.b();
                ((Kc) AbstractC2757fj.e.getValue()).a(new int[]{2, 1, 100, 151, 150, ModuleDescriptor.MODULE_VERSION}, AbstractC2627ai.f);
                C3027q4 c3027q4 = AbstractC2768g4.a;
                AbstractC2768g4.a("telemetry", AbstractC2627ai.d);
                C2883kg c2883kg = C2883kg.a;
                c3121tl.c = 3;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            AbstractC2619aa.c();
            HashMap map = new HashMap();
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("SessionStarted", map, EnumC3276zk.SDK);
            AbstractC2887kk.b();
            Mc.a();
            Qf.a(E1.c);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            Hh hh = AbstractC3223xj.a;
            c3121tl.c = 2;
            Object objA = N3.a(AbstractC3223xj.a, new C3171vj(null), c3121tl);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA != objM18390jtfZsNJMlC) {
                Io io2 = Io.a;
                AbstractC2627ai.c.set(true);
                AbstractC2627ai.b();
                ((Kc) AbstractC2757fj.e.getValue()).a(new int[]{2, 1, 100, 151, 150, ModuleDescriptor.MODULE_VERSION}, AbstractC2627ai.f);
                C3027q4 c3027q5 = AbstractC2768g4.a;
                AbstractC2768g4.a("telemetry", AbstractC2627ai.d);
                C2883kg c2883kg2 = C2883kg.a;
                c3121tl.c = 3;
            }
            return objM18390jtfZsNJMlC;
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("xl", "TAG");
            e.getMessage();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("xl", "TAG");
            Xb.a((byte) 2, "xl", "SDK encountered unexpected error while starting internal components");
        }
    }

    public static void a(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        try {
            if (b(context)) {
                AbstractC2642b7.a(context);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa.a(Pa.a(context, "sdk_version_store"), "db_deletion_failed", true);
                Context context2 = AbstractC2757fj.a;
                Context applicationContext = context.getApplicationContext();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(applicationContext, "getApplicationContext(...)");
                AbstractC2757fj.a(applicationContext);
            }
        } catch (Exception e) {
            Log.d("xl", "Error in cleaning cache directory", e);
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r7.b(r0) == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3095sl c3095sl;
        if (abstractC1771ixm instanceof C3095sl) {
            c3095sl = (C3095sl) abstractC1771ixm;
            int i = c3095sl.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3095sl.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3095sl = new C3095sl(abstractC1771ixm);
            }
        } else {
            c3095sl = new C3095sl(abstractC1771ixm);
        }
        Object obj = c3095sl.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3095sl.b;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                C3172vk.f.set(false);
                C3106t6 c3106t6 = C3172vk.g;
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
                C3172vk.g = null;
                C3172vk.j = null;
                ((Kc) AbstractC2757fj.e.getValue()).a(C3172vk.i);
                Hh hh = AbstractC3223xj.a;
                c3095sl.b = 1;
                Object objA = N3.a(AbstractC3223xj.a, new C3197wj(null), c3095sl);
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA == objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            C5 c5 = AbstractC2619aa.c;
            if (c5 != null) {
                Iterator it = c5.c.iterator();
                while (it.hasNext()) {
                    ((B5) it.next()).b();
                }
            }
            Xa xa = AbstractC2619aa.d;
            C3106t6 c3106t7 = xa.b;
            if (c3106t7 != null) {
                c3106t7.f.set(false);
                c3106t7.g.set(true);
                InterfaceC0912m0 interfaceC0912m1 = c3106t7.j;
                if (interfaceC0912m1 != null) {
                    InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m1, null, 1, null);
                }
                c3106t7.j = null;
                c3106t7.i = null;
            }
            xa.b = null;
            ((Kc) AbstractC2757fj.e.getValue()).a(xa.d);
            AbstractC2887kk.a();
            Mc.a.compareAndSet(true, false);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            AbstractC2627ai.c.set(false);
            ((Kc) AbstractC2757fj.e.getValue()).a(AbstractC2627ai.f);
            AbstractC2627ai.b = null;
            C2883kg c2883kg = C2883kg.a;
            c3095sl.b = 2;
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("xl", "TAG");
            e.getMessage();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("xl", "TAG");
            Xb.a((byte) 1, "xl", "SDK encountered unexpected error while stopping internal components");
        }
    }
}
