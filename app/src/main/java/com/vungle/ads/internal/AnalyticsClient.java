package com.vungle.ads.internal;

import android.os.Build;
import com.dev47apps.obsdroidcam.N;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/vungle/ads/internal/AnalyticsClient;", "", "<init>", "()V", "Lcom/dev47apps/obsdroidcam/Ho;", "report", "com/vungle/ads/internal/w", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class AnalyticsClient {
    public static VungleApiClient e;
    public static com.vungle.ads.internal.executor.j f;
    public static boolean g;
    public static final AnalyticsClient INSTANCE = new AnalyticsClient();
    public static final LinkedBlockingQueue a = new LinkedBlockingQueue();
    public static final LinkedBlockingQueue b = new LinkedBlockingQueue();
    public static final LinkedBlockingQueue c = new LinkedBlockingQueue();
    public static final LinkedBlockingQueue d = new LinkedBlockingQueue();
    public static int h = 2;
    public static boolean i = true;
    public static final AtomicBoolean j = new AtomicBoolean(false);

    private AnalyticsClient() {
    }

    public static void a(AnalyticsClient analyticsClient, t1 t1Var, com.vungle.ads.internal.util.s sVar) throws Throwable {
        analyticsClient.a(t1Var, sVar, t1Var.b);
    }

    public static final void b(Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.s sVar) {
        N.m18278jtfZsNJMlC(reason, "$reason");
        N.m18278jtfZsNJMlC(str, "$message");
        AnalyticsClient analyticsClient = INSTANCE;
        synchronized (analyticsClient) {
            if (h != 1) {
                try {
                    Sdk.SDKError.Builder builderA = a(reason, str, sVar);
                    LinkedBlockingQueue linkedBlockingQueue = a;
                    linkedBlockingQueue.put(builderA);
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", new z(reason, str, builderA));
                    if (linkedBlockingQueue.size() >= 20) {
                        analyticsClient.report();
                    }
                } catch (Exception e2) {
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", "Cannot logError", e2);
                }
            }
        }
    }

    private final synchronized void report() {
        VungleApiClient vungleApiClient;
        VungleApiClient vungleApiClient2;
        try {
            if (h != 1) {
                LinkedBlockingQueue linkedBlockingQueue = a;
                if (linkedBlockingQueue.size() > 0) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Sending ");
                    sbA.append(linkedBlockingQueue.size());
                    sbA.append(" errors");
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", sbA.toString());
                    LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
                    linkedBlockingQueue.drainTo(linkedBlockingQueue2);
                    if (!linkedBlockingQueue2.isEmpty() && (vungleApiClient2 = e) != null) {
                        vungleApiClient2.a(linkedBlockingQueue2, new x(linkedBlockingQueue2));
                    }
                }
            }
            if (g) {
                LinkedBlockingQueue linkedBlockingQueue3 = b;
                if (linkedBlockingQueue3.size() > 0) {
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Sending ");
                    sbA2.append(linkedBlockingQueue3.size());
                    sbA2.append(" metrics");
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", sbA2.toString());
                    LinkedBlockingQueue linkedBlockingQueue4 = new LinkedBlockingQueue();
                    linkedBlockingQueue3.drainTo(linkedBlockingQueue4);
                    if (!linkedBlockingQueue4.isEmpty() && (vungleApiClient = e) != null) {
                        vungleApiClient.a(linkedBlockingQueue4, new y(linkedBlockingQueue4));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(final Sdk.SDKError.Reason reason, final String str, final com.vungle.ads.internal.util.s sVar) {
        N.m18278jtfZsNJMlC(reason, "reason");
        N.m18278jtfZsNJMlC(str, "message");
        try {
            com.vungle.ads.internal.executor.j jVar = f;
            if (jVar != null) {
                jVar.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnalyticsClient.b(reason, str, sVar);
                    }
                });
            } else {
                c.put(a(reason, str, sVar));
            }
        } catch (Exception e2) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("AnalyticsClient", "Cannot logError " + reason + ", " + str + ", " + sVar, e2);
        }
    }

    public final synchronized void a(VungleApiClient vungleApiClient, final com.vungle.ads.internal.executor.j jVar, int i2, boolean z) {
        try {
            N.m18278jtfZsNJMlC(vungleApiClient, "vungleApiClient");
            N.m18278jtfZsNJMlC(jVar, "executor");
            h = t.a(i2);
            g = z;
            if (i2 == u.a(3)) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.u.a = true;
            } else if (i2 == u.a(2) || i2 == u.a(1)) {
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.u.a = false;
            }
            if (j.getAndSet(true)) {
                boolean z4 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "AnalyticsClient already initialized");
                return;
            }
            f = jVar;
            e = vungleApiClient;
            try {
                LinkedBlockingQueue linkedBlockingQueue = c;
                if (!linkedBlockingQueue.isEmpty()) {
                    linkedBlockingQueue.drainTo(a);
                }
            } catch (Exception e2) {
                boolean z5 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "Failed to add pendingErrors to errors queue.", e2);
            }
            try {
                LinkedBlockingQueue linkedBlockingQueue2 = d;
                if (!linkedBlockingQueue2.isEmpty()) {
                    linkedBlockingQueue2.drainTo(b);
                }
            } catch (Exception e3) {
                boolean z6 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "Failed to add pendingMetrics to metrics queue.", e3);
            }
            if (i) {
                Executors.newSingleThreadScheduledExecutor().scheduleWithFixedDelay(new Runnable() { // from class: com.dev47apps.obsdroidcam.㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnalyticsClient.a(jVar);
                    }
                }, 5000L, 5000L, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j2, com.vungle.ads.internal.util.s sVar, String str) {
        final Sdk.SDKMetric.SDKMetricType sDKMetricType2;
        final long j3;
        final com.vungle.ads.internal.util.s sVar2;
        final String str2;
        N.m18278jtfZsNJMlC(sDKMetricType, "metricType");
        try {
            com.vungle.ads.internal.executor.j jVar = f;
            if (jVar == null) {
                d.put(a(sDKMetricType, j2, sVar, str));
                return;
            }
            sDKMetricType2 = sDKMetricType;
            j3 = j2;
            sVar2 = sVar;
            str2 = str;
            try {
                jVar.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnalyticsClient.b(sDKMetricType2, j3, sVar2, str2);
                    }
                });
            } catch (Exception e2) {
                e = e2;
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AnalyticsClient", "Cannot logMetric " + sDKMetricType2 + ", " + j3 + ", " + sVar2 + ", " + str2, e);
            }
        } catch (Exception e3) {
            e = e3;
            sDKMetricType2 = sDKMetricType;
            j3 = j2;
            sVar2 = sVar;
            str2 = str;
        }
    }

    public static final void b(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j2, com.vungle.ads.internal.util.s sVar, String str) {
        N.m18278jtfZsNJMlC(sDKMetricType, "$metricType");
        AnalyticsClient analyticsClient = INSTANCE;
        synchronized (analyticsClient) {
            if (g) {
                try {
                    Sdk.SDKMetric.Builder builderA = a(sDKMetricType, j2, sVar, str);
                    LinkedBlockingQueue linkedBlockingQueue = b;
                    linkedBlockingQueue.put(builderA);
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", new a0(sDKMetricType, j2, sVar, builderA));
                    if (linkedBlockingQueue.size() >= 20) {
                        analyticsClient.report();
                    }
                } catch (Exception e2) {
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a("AnalyticsClient", "Cannot logMetrics", e2);
                }
            }
        }
    }

    public static final void a(com.vungle.ads.internal.executor.j jVar) {
        N.m18278jtfZsNJMlC(jVar, "$executor");
        jVar.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä
            @Override // java.lang.Runnable
            public final void run() {
                AnalyticsClient.a();
            }
        });
    }

    public static final void a() {
        INSTANCE.report();
    }

    public static Sdk.SDKError.Builder a(Sdk.SDKError.Reason reason, String str, com.vungle.ads.internal.util.s sVar) {
        String strL;
        String strG;
        String strH;
        String strC;
        String strM;
        String strD;
        String string;
        String strI;
        Long lA;
        Boolean boolB;
        Boolean boolF;
        Boolean boolK;
        String strE;
        h hVarD;
        Sdk.SDKError.Builder builderNewBuilder = Sdk.SDKError.newBuilder();
        String str2 = Build.MANUFACTURER;
        Sdk.SDKError.Builder at = builderNewBuilder.setOs(N.m18265EcrQTnpuWeUzy("Amazon", str2) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT)).setMake(str2).setModel(Build.MODEL).setReason(reason).setMessage(str).setAt(System.currentTimeMillis());
        String str3 = "";
        if (sVar == null || (strL = sVar.l()) == null) {
            strL = "";
        }
        Sdk.SDKError.Builder placementReferenceId = at.setPlacementReferenceId(strL);
        if (sVar == null || (strG = sVar.g()) == null) {
            strG = "";
        }
        Sdk.SDKError.Builder creativeId = placementReferenceId.setCreativeId(strG);
        if (sVar == null || (strH = sVar.h()) == null) {
            strH = "";
        }
        Sdk.SDKError.Builder eventId = creativeId.setEventId(strH);
        if (sVar == null || (strC = sVar.c()) == null) {
            strC = "";
        }
        Sdk.SDKError.Builder adSource = eventId.setAdSource(strC);
        if (sVar == null || (strM = sVar.m()) == null) {
            strM = "";
        }
        Sdk.SDKError.Builder vmVersion = adSource.setVmVersion(strM);
        if (sVar == null || (strD = sVar.j()) == null) {
            strD = com.vungle.ads.internal.network.d0.d();
        }
        Sdk.SDKError.Builder mediationName = vmVersion.setMediationName(strD);
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        Sdk.SDKError.Builder appState = mediationName.setAppState(com.vungle.ads.internal.util.a.a() ? 0L : 2L);
        if (sVar == null || (hVarD = sVar.d()) == null || (string = hVarD.toString()) == null) {
            string = "";
        }
        Sdk.SDKError.Builder adState = appState.setAdState(string);
        if (sVar == null || (strI = sVar.i()) == null) {
            strI = "";
        }
        Sdk.SDKError.Builder experiments = adState.setExperiments(strI);
        if (sVar != null && (strE = sVar.e()) != null) {
            str3 = strE;
        }
        Sdk.SDKError.Builder adapterAdFormat = experiments.setAdapterAdFormat(str3);
        if (sVar != null && (boolK = sVar.k()) != null) {
            adapterAdFormat.setIsPartialDownloadEnabled(boolK.booleanValue());
        }
        if (sVar != null && (boolF = sVar.f()) != null) {
            adapterAdFormat.setIsAdoEnabled(boolF.booleanValue());
        }
        if (sVar != null && (boolB = sVar.b()) != null) {
            adapterAdFormat.setIsAdPodding(boolB.booleanValue());
        }
        if (sVar != null && (lA = sVar.a()) != null) {
            adapterAdFormat.setAdLoadType(lA.longValue());
        }
        N.m18281oBRSAaY(adapterAdFormat, "newBuilder()\n           …dType(it) }\n            }");
        return adapterAdFormat;
    }

    public static /* synthetic */ void a(AnalyticsClient analyticsClient, Sdk.SDKMetric.SDKMetricType sDKMetricType, long j2, com.vungle.ads.internal.util.s sVar, String str, int i2) {
        if ((i2 & 2) != 0) {
            j2 = 0;
        }
        analyticsClient.c(sDKMetricType, j2, (i2 & 4) != 0 ? null : sVar, (i2 & 8) != 0 ? null : str);
    }

    public static Sdk.SDKMetric.Builder a(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j2, com.vungle.ads.internal.util.s sVar, String str) {
        String strL;
        String strG;
        String strH;
        String strD;
        String strC;
        String strM;
        String string;
        String strI;
        Long lA;
        Boolean boolB;
        Boolean boolF;
        Boolean boolK;
        String strE;
        h hVarD;
        Sdk.SDKMetric.Builder value = Sdk.SDKMetric.newBuilder().setType(sDKMetricType).setValue(j2);
        String str2 = Build.MANUFACTURER;
        Sdk.SDKMetric.Builder osVersion = value.setMake(str2).setModel(Build.MODEL).setOs(N.m18265EcrQTnpuWeUzy("Amazon", str2) ? "amazon" : MQgzfL.CqPw).setOsVersion(String.valueOf(Build.VERSION.SDK_INT));
        String str3 = "";
        if (sVar == null || (strL = sVar.l()) == null) {
            strL = "";
        }
        Sdk.SDKMetric.Builder placementReferenceId = osVersion.setPlacementReferenceId(strL);
        if (sVar == null || (strG = sVar.g()) == null) {
            strG = "";
        }
        Sdk.SDKMetric.Builder creativeId = placementReferenceId.setCreativeId(strG);
        if (sVar == null || (strH = sVar.h()) == null) {
            strH = "";
        }
        Sdk.SDKMetric.Builder eventId = creativeId.setEventId(strH);
        if (str == null) {
            str = "";
        }
        Sdk.SDKMetric.Builder meta = eventId.setMeta(str);
        if (sVar == null || (strD = sVar.j()) == null) {
            strD = com.vungle.ads.internal.network.d0.d();
        }
        Sdk.SDKMetric.Builder mediationName = meta.setMediationName(strD);
        if (sVar == null || (strC = sVar.c()) == null) {
            strC = "";
        }
        Sdk.SDKMetric.Builder adSource = mediationName.setAdSource(strC);
        if (sVar == null || (strM = sVar.m()) == null) {
            strM = "";
        }
        Sdk.SDKMetric.Builder vmVersion = adSource.setVmVersion(strM);
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        Sdk.SDKMetric.Builder appState = vmVersion.setAppState(com.vungle.ads.internal.util.a.a() ? 0L : 2L);
        if (sVar == null || (hVarD = sVar.d()) == null || (string = hVarD.toString()) == null) {
            string = "";
        }
        Sdk.SDKMetric.Builder adState = appState.setAdState(string);
        if (sVar == null || (strI = sVar.i()) == null) {
            strI = "";
        }
        Sdk.SDKMetric.Builder experiments = adState.setExperiments(strI);
        if (sVar != null && (strE = sVar.e()) != null) {
            str3 = strE;
        }
        Sdk.SDKMetric.Builder adapterAdFormat = experiments.setAdapterAdFormat(str3);
        if (sVar != null && (boolK = sVar.k()) != null) {
            adapterAdFormat.setIsPartialDownloadEnabled(boolK.booleanValue());
        }
        if (sVar != null && (boolF = sVar.f()) != null) {
            adapterAdFormat.setIsAdoEnabled(boolF.booleanValue());
        }
        if (sVar != null && (boolB = sVar.b()) != null) {
            adapterAdFormat.setIsAdPodding(boolB.booleanValue());
        }
        if (sVar != null && (lA = sVar.a()) != null) {
            adapterAdFormat.setAdLoadType(lA.longValue());
        }
        N.m18281oBRSAaY(adapterAdFormat, "newBuilder()\n           …dType(it) }\n            }");
        return adapterAdFormat;
    }

    public static void a(AnalyticsClient analyticsClient, m2 m2Var, com.vungle.ads.internal.util.s sVar, int i2) throws Throwable {
        AnalyticsClient analyticsClient2;
        com.vungle.ads.internal.util.s sVar2 = (i2 & 2) != 0 ? null : sVar;
        String strA = (i2 & 4) != 0 ? m2Var.a() : null;
        synchronized (analyticsClient) {
            try {
                N.m18278jtfZsNJMlC(m2Var, "singleValueMetric");
                analyticsClient2 = analyticsClient;
                try {
                    analyticsClient2.c(m2Var.b(), m2Var.c(), sVar2, strA);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                analyticsClient2 = analyticsClient;
            }
        }
    }

    public final synchronized void a(m2 m2Var, com.vungle.ads.internal.util.s sVar, String str) throws Throwable {
        try {
            try {
                N.m18278jtfZsNJMlC(m2Var, "singleValueMetric");
                c(m2Var.b(), m2Var.c(), sVar, str);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public static void a(AnalyticsClient analyticsClient, s1 s1Var, com.vungle.ads.internal.util.s sVar) throws Throwable {
        AnalyticsClient analyticsClient2;
        String strA = s1Var.a();
        synchronized (analyticsClient) {
            try {
                N.m18278jtfZsNJMlC(s1Var, "oneShotSingleValueMetric");
                if (s1Var.d()) {
                    analyticsClient2 = analyticsClient;
                } else {
                    try {
                        synchronized (analyticsClient) {
                            try {
                                N.m18278jtfZsNJMlC(s1Var, "singleValueMetric");
                                analyticsClient2 = analyticsClient;
                                try {
                                    analyticsClient2.c(s1Var.b(), s1Var.c(), sVar, strA);
                                    s1Var.e();
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                analyticsClient2 = analyticsClient;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                return;
            } catch (Throwable th5) {
                th = th5;
            }
        }
        throw th;
    }

    public static void a(AnalyticsClient analyticsClient, n2 n2Var, com.vungle.ads.internal.util.s sVar, int i2) throws Throwable {
        AnalyticsClient analyticsClient2;
        com.vungle.ads.internal.util.s sVar2 = (i2 & 2) != 0 ? null : sVar;
        String strA = (i2 & 4) != 0 ? n2Var.a() : null;
        synchronized (analyticsClient) {
            try {
                N.m18278jtfZsNJMlC(n2Var, "timeIntervalMetric");
                analyticsClient2 = analyticsClient;
                try {
                    analyticsClient2.c(n2Var.b(), n2Var.c(), sVar2, strA);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                analyticsClient2 = analyticsClient;
            }
        }
    }

    public final synchronized void a(n2 n2Var, com.vungle.ads.internal.util.s sVar, String str) throws Throwable {
        try {
            try {
                N.m18278jtfZsNJMlC(n2Var, "timeIntervalMetric");
                c(n2Var.b(), n2Var.c(), sVar, str);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void a(t1 t1Var, com.vungle.ads.internal.util.s sVar, String str) throws Throwable {
        try {
            try {
                N.m18278jtfZsNJMlC(t1Var, "oneShotTimeIntervalMetric");
                if (!t1Var.f()) {
                    synchronized (this) {
                        try {
                            N.m18278jtfZsNJMlC(t1Var, "timeIntervalMetric");
                            try {
                                c(t1Var.b(), t1Var.c(), sVar, str);
                                t1Var.g();
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
