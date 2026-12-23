package com.inmobi.media;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2290oBRSAaYb;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.ads.core.JI.hMPwF;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.RootConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class E3 {
    public static final E3 a = new E3();
    public static final InterfaceC1049p2 b;
    public static InterfaceC2206gwGPDjtfZsNJM c;
    public static HandlerC2974o3 d;
    public static HandlerThread e;
    public static List f;
    public static final AtomicBoolean g;
    public static final AtomicBoolean h;
    public static final Object i;
    public static final LinkedHashMap j;
    public static final InterfaceC1907DjtfZs k;
    public static final B3 l;

    static {
        String simpleName = E3.class.getSimpleName();
        b = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㳂x㥐m㡞Ëᛕë㔣㸢Ṓ㚀ჲ㸁㸥㳉ᢂ㝮ᏠᦓᴿᮒḏᢺⲵᲾ㑤Ⴣთሡ㳪ጨ㪾
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.E3.b();
            }
        });
        f = new ArrayList();
        g = new AtomicBoolean(false);
        h = new AtomicBoolean(true);
        i = new Object();
        j = new LinkedHashMap();
        k = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ᖈU㷄ÈዔÉᥝÚ㐅z㾹ûⴻy㰈ÅრÃᐅÄ㬘ïᥧÝẕh㶣ôኒK㪮ÏᖳÂㅭqᬩÍᴉkㅽFⳎV㼶ç㑱OጭÕ㴢ØᄅXᮍÞ㼲ö㡁Ò
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.E3.a((com.inmobi.media.N2) obj);
            }
        };
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(simpleName, "TAG");
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.Åç㭜OᦶÕ㚚ØẊXᵄÞᗸöᥖÒ㤖ä㤸oῈB㰛íⲚüナÎቜÔᜦý㖰RㅵSῑA㞤Ñήa㔐êᶷã㗓æ㥣YሸÐ
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.E3.a();
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
        l = new B3();
    }

    public static final com.dev47apps.obsdroidcam.Ho a(N2 n2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n2, "event");
        int i2 = n2.a;
        String str = SqRlGGiSd.GtgxDsP;
        if (i2 == 1 || i2 == 2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            h.set(false);
        } else if (i2 != 10) {
            if (i2 != 11) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            } else if (!Boolean.parseBoolean(n2.b)) {
                f();
            }
        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("available", n2.b)) {
            f();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final void b(Z2 z2) {
        int i2 = z2.f;
        if (i2 > 0) {
            z2.f = i2 - 1;
            z2.g = System.currentTimeMillis();
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new D3(z2, null), 1, null);
        }
    }

    public static AdConfig.ImaiConfig c() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        return ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getImai();
    }

    public static void d() {
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("E3", "name");
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, timeUnit, linkedBlockingQueue, new M9("E3", false));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            c = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC2290oBRSAaYb.m25459EcrQTnpuWeUzy(threadPoolExecutor).plus(AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null)));
            HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
            e = handlerThread;
            P6.a(handlerThread, "pingHandlerThread");
            HandlerThread handlerThread2 = e;
            com.dev47apps.obsdroidcam.N.m18273ixm(handlerThread2);
            Looper looper = handlerThread2.getLooper();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(looper, "getLooper(...)");
            d = new HandlerC2974o3(looper);
            ((Kc) AbstractC2757fj.e.getValue()).a(new int[]{10, 11, 2, 1}, k);
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
            e2.getMessage();
        }
    }

    public static boolean e() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
        return !((RootConfig) AbstractC2768g4.a.a(RootConfig.class)).getMonetizationDisabled();
    }

    public static void f() {
        HandlerThread handlerThread;
        try {
            if (AbstractC2753ff.a() != null) {
                return;
            }
            synchronized (i) {
                try {
                    if (g.compareAndSet(false, true)) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
                        if (e == null) {
                            HandlerThread handlerThread2 = new HandlerThread("pingHandlerThread");
                            e = handlerThread2;
                            P6.a(handlerThread2, "pingHandlerThread");
                        }
                        if (d == null && (handlerThread = e) != null) {
                            Looper looper = handlerThread.getLooper();
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(looper, "getLooper(...)");
                            d = new HandlerC2974o3(looper);
                        }
                        AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C3(null), 1, null);
                    }
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
            e2.getMessage();
        }
    }

    public static void g() {
        try {
            AtomicBoolean atomicBoolean = g;
            atomicBoolean.set(false);
            synchronized (i) {
                try {
                    if (!atomicBoolean.get()) {
                        HandlerThread handlerThread = e;
                        if (handlerThread != null) {
                            handlerThread.getLooper().quit();
                            handlerThread.interrupt();
                        }
                        e = null;
                        d = null;
                    }
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", hMPwF.rMwfKHyMMjac);
            e2.getMessage();
        }
    }

    public static final C2690d3 b() {
        return new C2690d3(AbstractC3083s9.b());
    }

    public static final HashMap a(Z2 z2) {
        HashMap map = new HashMap();
        try {
            int maxRetries = (c().getMaxRetries() - z2.f) + 1;
            if (maxRetries > 0) {
                map.put("X-im-retry-count", String.valueOf(maxRetries));
            }
            return map;
        } catch (Exception unused) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
            return map;
        }
    }

    public static final void a() {
        d();
    }

    public static void a(String str, boolean z, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, NSeizlmZ.GbzojMKltOBOOR);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
        Ug.a(Rg.REGULAR, new C3129u3(str, z, interfaceC3213x9, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object a(Z2 z2, C2609a0 c2609a0, InterfaceC3213x9 interfaceC3213x9, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3233y3 c3233y3;
        C2609a0 c2609a1;
        Z2 z3 = z2;
        InterfaceC3213x9 interfaceC3213x10 = interfaceC3213x9;
        if (abstractC1771ixm instanceof C3233y3) {
            c3233y3 = (C3233y3) abstractC1771ixm;
            int i2 = c3233y3.f;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3233y3.f = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3233y3 = new C3233y3(this, abstractC1771ixm);
            }
        } else {
            c3233y3 = new C3233y3(this, abstractC1771ixm);
        }
        Object obj = c3233y3.d;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c3233y3.f;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
                ((C3239y9) interfaceC3213x10).c("E3", "record Click");
            }
            C2690d3 c2690d3 = (C2690d3) b.getValue();
            int maxDbEvents = c().getMaxDbEvents();
            c3233y3.a = z3;
            c2609a1 = c2609a0;
            c3233y3.b = c2609a1;
            c3233y3.c = interfaceC3213x10;
            c3233y3.f = 1;
            C3057r9 c3057r9 = c2690d3.a;
            C2664c3 c2664c3 = new C2664c3(maxDbEvents, c2690d3, z3, null);
            c3057r9.getClass();
            Object objA = c3057r9.a(new C3032q9(c3057r9, c2664c3, null), c3233y3);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException(WjRk.oGLNGRUJXKrM);
            }
            InterfaceC3213x9 interfaceC3213x11 = c3233y3.c;
            C2609a0 c2609a2 = c3233y3.b;
            Z2 z4 = c3233y3.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            c2609a1 = c2609a2;
            interfaceC3213x10 = interfaceC3213x11;
            z3 = z4;
        }
        if (c2609a1 != null) {
            j.put(Integer.valueOf(z3.a), c2609a1);
        }
        if (AbstractC2753ff.a() != null) {
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
                ((C3239y9) interfaceC3213x10).b("E3", "No network available. Saving click for later processing ...");
            }
            g.set(false);
            g();
        } else {
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "TAG");
                ((C3239y9) interfaceC3213x10).a("E3", "submit click - " + z3.a);
            }
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = c;
            if (interfaceC2206gwGPDjtfZsNJM != null) {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new C3259z3(z3, interfaceC3213x10, null), 3, null);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static void a(Z2 z2, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "click");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "error");
        LinkedHashMap linkedHashMap = j;
        C2609a0 c2609a0 = (C2609a0) linkedHashMap.get(Integer.valueOf(z2.a));
        if (c2609a0 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "click");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "error");
            Fk fk = c2609a0.b;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "reason");
            LinkedHashMap linkedHashMapA = fk.a();
            linkedHashMapA.put("networkType", F5.g());
            linkedHashMapA.put("errorCode", (short) 2178);
            linkedHashMapA.put("reason", str);
            String str2 = fk.d;
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMapA.put("impressionId", str2);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("AdImpressionSuccessful", linkedHashMapA, EnumC3276zk.SDK);
        }
        linkedHashMap.remove(Integer.valueOf(z2.a));
    }
}
