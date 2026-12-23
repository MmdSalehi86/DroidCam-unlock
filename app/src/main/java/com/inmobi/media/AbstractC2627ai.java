package com.inmobi.media;

import android.content.Context;
import androidx.coordinatorlayout.vvWU.tyUi;
import com.dev47apps.obsdroidcam.AbstractC1438xn;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.inmobi.media.AbstractC2627ai;
import com.inmobi.media.core.config.models.CrashConfig;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: renamed from: com.inmobi.media.ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2627ai {
    public static Wb b;
    public static final Nb a = Nb.ERROR;
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final Zh d = new Zh();
    public static final ReentrantLock e = new ReentrantLock();
    public static final InterfaceC1907DjtfZs f = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ut
        @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
        public final Object invoke(Object obj) {
            return AbstractC2627ai.a((com.inmobi.media.N2) obj);
        }
    };
    public static final ReferenceQueue g = new ReferenceQueue();
    public static final ConcurrentHashMap h = new ConcurrentHashMap();
    public static final AtomicBoolean i = new AtomicBoolean(false);

    public static final com.dev47apps.obsdroidcam.Ho a(N2 n2) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n2, "it");
        int i2 = n2.a;
        if (i2 != 1 && i2 != 2) {
            switch (i2) {
                case 150:
                case 151:
                case ModuleDescriptor.MODULE_VERSION /* 152 */:
                    Map map = n2.c;
                    if (map != null && map.containsKey("data")) {
                        Object obj = n2.c.get("data");
                        com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj, "null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
                        a((C2645ba) obj);
                    }
                    break;
            }
        } else {
            a(i2);
            c.set(false);
            ((Kc) AbstractC2757fj.e.getValue()).a(f);
            b = null;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static void b() {
        if (b == null && e.tryLock()) {
            try {
                if (b == null && c.get()) {
                    Context context = AbstractC2757fj.a;
                    if (context != null) {
                        C3027q4 c3027q4 = AbstractC2768g4.a;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
                        TelemetryConfig.LoggingConfig loggingConfig = ((TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class)).getLoggingConfig();
                        b = new Wb(context, loggingConfig.getLoggingUrl(), loggingConfig.getRetryInterval() * ((long) 1000), loggingConfig.getExpiry(), loggingConfig.getMaxRetries(), loggingConfig.getMaxNoOfEntries());
                    }
                    Wb wb = b;
                    if (wb != null) {
                        B9.a(wb);
                    }
                }
            } finally {
                e.unlock();
            }
        }
    }

    public static final void c() throws InterruptedException {
        while (c.get()) {
            a();
        }
    }

    public static void a(Object obj, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obj, "obj");
        try {
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
            if (((TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class)).getLoggingConfig().getEnabled()) {
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("RemoteLoggerComponent", "starting to track reference of " + obj);
                }
                if (interfaceC3213x9 != null) {
                    h.put(new PhantomReference(obj, g), new C0239Ib(obj.toString(), new WeakReference(interfaceC3213x9)));
                    if (i.getAndSet(true)) {
                        return;
                    }
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
                    Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.tt
                        @Override // java.lang.Runnable
                        public final void run() throws InterruptedException {
                            AbstractC2627ai.c();
                        }
                    };
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("RemoteLoggerComponent", "tag");
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
                    try {
                        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(AbstractC2750fc.a, null, null, new C2647bc(runnable, null), 3, null);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e2) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static double b(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (!str.equals("banner")) {
                    return 0.01d;
                }
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "AB")) {
                    return loggingConfig.getBanner().getAb().getSamplePercent();
                }
                return loggingConfig.getBanner().getNonAb().getSamplePercent();
            case -1052618729:
                if (!str.equals("native")) {
                    return 0.01d;
                }
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "AB")) {
                    return loggingConfig.getNative().getAb().getSamplePercent();
                }
                return loggingConfig.getNative().getNonAb().getSamplePercent();
            case -171121434:
                if (!str.equals("intNative")) {
                    return 0.01d;
                }
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "AB")) {
                    return loggingConfig.getInt_native().getAb().getSamplePercent();
                }
                return loggingConfig.getInt_native().getNonAb().getSamplePercent();
            case 93166550:
                if (str.equals("audio")) {
                    return loggingConfig.getAudio().getNonAb().getSamplePercent();
                }
                return 0.01d;
            case 1957200954:
                if (!str.equals("intHtml")) {
                    return 0.01d;
                }
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "AB")) {
                    return loggingConfig.getInt_html().getAb().getSamplePercent();
                }
                return loggingConfig.getInt_html().getNonAb().getSamplePercent();
            case 1966366787:
                if (str.equals("getToken")) {
                    return loggingConfig.getGetToken().getSamplePercent();
                }
                return 0.01d;
            default:
                return 0.01d;
        }
    }

    public static C3239y9 a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "logType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "placementType");
        Context context = AbstractC2757fj.a;
        if (context != null) {
            try {
                b();
                C3027q4 c3027q4 = AbstractC2768g4.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
                TelemetryConfig.LoggingConfig loggingConfig = ((TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class)).getLoggingConfig();
                double dB = b(str, str2, loggingConfig);
                Nb nbA = a(str, str2, loggingConfig);
                boolean z = !loggingConfig.getEnabled();
                long expiry = loggingConfig.getExpiry() * ((long) 1000);
                int maxNoOfEntries = loggingConfig.getMaxNoOfEntries();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nbA, "logLevel");
                return new C3239y9(context, dB, nbA, z, maxNoOfEntries, expiry);
            } catch (Exception e2) {
                InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                AbstractC3109t9.a(e2);
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Nb a(String str, String str2, TelemetryConfig.LoggingConfig loggingConfig) {
        switch (str.hashCode()) {
            case -1396342996:
                if (str.equals("banner")) {
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "AB")) {
                        return Ob.a(loggingConfig.getBanner().getAb().getLogLevel());
                    }
                    return Ob.a(loggingConfig.getBanner().getNonAb().getLogLevel());
                }
                break;
            case -1052618729:
                if (str.equals("native")) {
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "AB")) {
                        return Ob.a(loggingConfig.getNative().getAb().getLogLevel());
                    }
                    return Ob.a(loggingConfig.getNative().getNonAb().getLogLevel());
                }
                break;
            case -171121434:
                if (str.equals("intNative")) {
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "AB")) {
                        return Ob.a(loggingConfig.getInt_native().getAb().getLogLevel());
                    }
                    return Ob.a(loggingConfig.getInt_native().getNonAb().getLogLevel());
                }
                break;
            case 93166550:
                if (str.equals("audio")) {
                    return Ob.a(loggingConfig.getAudio().getNonAb().getLogLevel());
                }
                break;
            case 1957200954:
                if (str.equals("intHtml")) {
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "AB")) {
                        return Ob.a(loggingConfig.getInt_html().getAb().getLogLevel());
                    }
                    return Ob.a(loggingConfig.getInt_html().getNonAb().getLogLevel());
                }
                break;
            case 1966366787:
                if (str.equals("getToken")) {
                    return Ob.a(loggingConfig.getGetToken().getLogLevel());
                }
                break;
        }
        return a;
    }

    public static void a() throws InterruptedException {
        WeakReference weakReference;
        InterfaceC3213x9 interfaceC3213x9;
        Reference referenceRemove = g.remove();
        ConcurrentHashMap concurrentHashMap = h;
        if (AbstractC2183aYbLdHgw.m25144lCixm(concurrentHashMap.keySet(), referenceRemove)) {
            C0239Ib c0239Ib = (C0239Ib) concurrentHashMap.get(referenceRemove);
            if (c0239Ib != null && (weakReference = (WeakReference) c0239Ib.m17685RSAaYb()) != null && (interfaceC3213x9 = (InterfaceC3213x9) weakReference.get()) != null) {
                ((C3239y9) interfaceC3213x9).a("ReferenceTracker", " reference " + c0239Ib.m17686ixm() + " reference is GCed.");
            }
            AbstractC1438xn.m21906ixm(concurrentHashMap).remove(referenceRemove);
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (((WeakReference) ((C0239Ib) entry.getValue()).m17685RSAaYb()).get() == null) {
                h.remove(entry.getKey());
            }
        }
    }

    public static void a(C2645ba c2645ba) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2645ba, "incident");
        if (!(c2645ba instanceof C2640b5) && !(c2645ba instanceof C3202wo)) {
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(CrashConfig.class, "clazz");
            C3027q4 c3027q5 = AbstractC2768g4.a;
            if (((CrashConfig) c3027q5.a(CrashConfig.class)).getAnr().getAppExitReason().getReportToLogs() && (c2645ba instanceof D1)) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(CrashConfig.class, "clazz");
                C2851ja c2851ja = new C2851ja(((CrashConfig) c3027q5.a(CrashConfig.class)).getAnr().getAppExitReason().getIncompleteLogThresholdTime());
                String str = c2645ba.a;
                String str2 = c2645ba.b;
                String str3 = str2 == null ? "" : str2;
                int i2 = ((D1) c2645ba).g;
                long j = c2645ba.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "message");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "exitData");
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
                AbstractC2724ec.a(new C2826ia(c2851ja, j, str, i2, str3, null));
                return;
            }
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = B9.a;
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = Zb.a;
        ArrayList arrayListA = Yb.a();
        int size = arrayListA.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListA.get(i4);
            i4++;
            arrayList.add(new Zi((Xh) obj));
        }
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            Zi zi = (Zi) obj2;
            Nb nb = Nb.ERROR;
            String str4 = c2645ba.a;
            long j2 = c2645ba.c;
            String str5 = c2645ba.b;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = "TYPE - " + str4 + ", TIMESTAMP - " + j2 + tyUi.QBcEZfBxveQPthn + str5;
            zi.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nb, "logLevel");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("LOGGER CRASH", "tag");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str6, "message");
            zi.a.a(nb, "LOGGER CRASH", str6);
            if (c2645ba instanceof C2640b5) {
                zi.a.b();
            }
        }
    }

    public static void a(int i2) throws JSONException {
        CopyOnWriteArrayList copyOnWriteArrayList = B9.a;
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = Zb.a;
        ArrayList arrayListA = Yb.a();
        int size = arrayListA.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListA.get(i3);
            i3++;
            arrayList.add(new Zi((Xh) obj));
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            Zi zi = (Zi) obj2;
            Nb nb = Nb.ERROR;
            String str = "SYSTEM SHUTDOWN RECEIVED - " + i2;
            zi.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nb, "logLevel");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("LOGGER CRASH", "tag");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "message");
            zi.a.a(nb, "LOGGER CRASH", str);
            zi.a.b();
        }
        c.set(false);
        ((Kc) AbstractC2757fj.e.getValue()).a(f);
        b = null;
    }
}
