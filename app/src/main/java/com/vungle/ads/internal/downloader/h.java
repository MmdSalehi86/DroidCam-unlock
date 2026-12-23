package com.vungle.ads.internal.downloader;

import com.dev47apps.obsdroidcam.AaYbLdHgwGP;
import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.AbstractC0340Va;
import com.dev47apps.obsdroidcam.AbstractC0347Wa;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C0330Te;
import com.dev47apps.obsdroidcam.C0333Ua;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.C2552wGPDjtfZsNJ;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX;
import com.dev47apps.obsdroidcam.InterfaceC2377fZsNJMl;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.NoSpaceError;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.n;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements m {
    public final com.vungle.ads.internal.executor.j a;
    public final PathProvider b;
    public final InterfaceC1049p2 c;
    public final CopyOnWriteArrayList d;

    public h(com.vungle.ads.internal.executor.j jVar, PathProvider pathProvider) {
        N.m18278jtfZsNJMlC(jVar, "downloadExecutor");
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        this.a = jVar;
        this.b = pathProvider;
        this.c = AbstractC1274u2.m21561zyhKqkFVOX(new g(this));
        this.d = new CopyOnWriteArrayList();
    }

    public final void a(final k kVar, final com.vungle.ads.internal.load.c cVar) {
        this.d.add(kVar);
        this.a.a(new f(kVar, this, cVar), new Runnable() { // from class: com.dev47apps.obsdroidcam.Dw
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.downloader.h.a(kVar, this, cVar);
            }
        });
    }

    public static final void a(k kVar, h hVar, d dVar) {
        N.m18278jtfZsNJMlC(hVar, "this$0");
        b bVar = new b(-1, new OutOfMemory("Failed to execute download request: " + kVar.a().h()), 4);
        hVar.getClass();
        if (dVar != null) {
            ((com.vungle.ads.internal.load.c) dVar).a(bVar, kVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:167:0x0421  */
    /* JADX WARN: Code duplicated, block: B:168:0x0426  */
    /* JADX WARN: Code duplicated, block: B:170:0x0429  */
    /* JADX WARN: Code duplicated, block: B:174:0x0436  */
    /* JADX WARN: Code duplicated, block: B:179:0x045f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:183:0x0466  */
    /* JADX WARN: Code duplicated, block: B:185:0x047c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0484  */
    /* JADX WARN: Code duplicated, block: B:188:0x049a  */
    /* JADX WARN: Code duplicated, block: B:191:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:196:0x04da  */
    /* JADX WARN: Code duplicated, block: B:197:0x04df  */
    /* JADX WARN: Code duplicated, block: B:199:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:203:0x04ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:183:0x0466, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:186:0x0484, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:191:0x04a7, please report this as an issue */
    public final b a(k kVar, d dVar) {
        InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOXM19199ixm;
        AaYbLdHgwGP aaYbLdHgwGPSource;
        InterfaceC2377fZsNJMl interfaceC2377fZsNJMlMo18975zyhKqkFVOX;
        C0187Bf c0187BfExecute;
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX;
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX2;
        b bVar;
        int iB;
        int iB2;
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX3;
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX4;
        long jContentLength;
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX5;
        com.vungle.ads.internal.model.b bVarA = kVar.a();
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("launch request in thread: ");
        sbA.append(Thread.currentThread().getId());
        sbA.append(" request: ");
        sbA.append(bVarA.h());
        t.a("AssetDownloader", sbA.toString());
        if (kVar.e()) {
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Request ");
            sbA2.append(bVarA.h());
            sbA2.append(" is cancelled before starting");
            t.a("AssetDownloader", sbA2.toString());
            new c().b(3);
            return null;
        }
        c cVar = new c();
        cVar.c(System.currentTimeMillis());
        String strH = bVarA.h();
        String strC = bVarA.c();
        int iM17015lCixm = -1;
        if (strH.length() == 0 || !n.a(strH)) {
            return new b(-1, new InvalidAssetUrlError(com.iab.omid.library.vungle.d.a("invalid url: ", strH)).setLogEntry$vungle_ads_release(kVar.c()).logError$vungle_ads_release(), 4);
        }
        if (strC.length() == 0) {
            return new b(-1, new AssetWriteError(com.iab.omid.library.vungle.d.a("invalid path: ", strC)).setLogEntry$vungle_ads_release(kVar.c()).logError$vungle_ads_release(), 3);
        }
        String absolutePath = this.b.c().getAbsolutePath();
        N.m18281oBRSAaY(absolutePath, "pathProvider.getVungleDir().absolutePath");
        long jA = PathProvider.a(absolutePath);
        if (jA < 20971520) {
            new NoSpaceError("Insufficient space " + jA).setLogEntry$vungle_ads_release(kVar.c()).logErrorNoReturnValue$vungle_ads_release();
            return new b(-1, new NoSpaceError(null, 1, null).setLogEntry$vungle_ads_release(kVar.c()).logError$vungle_ads_release(), 2);
        }
        File file = new File(strC);
        if (file.exists()) {
            StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("Deleting existing file before download: ");
            sbA3.append(file.getAbsolutePath());
            t.a("AssetDownloader", sbA3.toString());
            if (!file.delete()) {
                return new b(-1, new AssetWriteError("Cannot delete partial file for restart").setLogEntry$vungle_ads_release(kVar.c()).logError$vungle_ads_release(), 2);
            }
        }
        try {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    try {
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                    } catch (Exception e) {
                        e = e;
                        interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                        aaYbLdHgwGPSource = null;
                        interfaceC2377fZsNJMlMo18975zyhKqkFVOX = null;
                        c0187BfExecute = null;
                        cVar = cVar;
                        boolean z2 = u.a;
                        t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                        cVar.b(7);
                        bVar = new b(iM17015lCixm, e, 1);
                        if (c0187BfExecute != null) {
                            abstractC0195CfM17025zyhKqkFVOX3 = c0187BfExecute.m17025zyhKqkFVOX();
                        } else {
                            abstractC0195CfM17025zyhKqkFVOX3 = null;
                        }
                        if (abstractC0195CfM17025zyhKqkFVOX3 != null) {
                            abstractC0195CfM17025zyhKqkFVOX4.close();
                            Ho ho = Ho.f16996zyhKqkFVOX;
                        }
                        if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                            interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                            Ho ho2 = Ho.f16996zyhKqkFVOX;
                        }
                        n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                        n.a(aaYbLdHgwGPSource);
                        t.a("AssetDownloader", "download status: " + cVar.b());
                        iB = cVar.b();
                        if (iB == 7) {
                            if (iB == 3) {
                                t.a("AssetDownloader", "On cancel " + kVar);
                                if (dVar != null) {
                                    ((com.vungle.ads.internal.load.c) dVar).a(cVar, kVar);
                                }
                            } else {
                                t.a("AssetDownloader", "On success " + kVar);
                                if (dVar != null) {
                                    ((com.vungle.ads.internal.load.c) dVar).a(file, kVar);
                                }
                                iB2 = kVar.b();
                                if (iB2 > 0) {
                                    AnalyticsClient.INSTANCE.c(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, kVar.c(), "retryCount=" + iB2 + " url=" + kVar.a().h());
                                }
                            }
                            return null;
                        }
                        return bVar;
                    } catch (Throwable th) {
                        th = th;
                        interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                        aaYbLdHgwGPSource = null;
                        interfaceC2377fZsNJMlMo18975zyhKqkFVOX = null;
                        c0187BfExecute = null;
                        cVar = cVar;
                        if (c0187BfExecute != null) {
                            abstractC0195CfM17025zyhKqkFVOX = c0187BfExecute.m17025zyhKqkFVOX();
                        } else {
                            abstractC0195CfM17025zyhKqkFVOX = null;
                        }
                        if (abstractC0195CfM17025zyhKqkFVOX != null) {
                            abstractC0195CfM17025zyhKqkFVOX2.close();
                            Ho ho3 = Ho.f16996zyhKqkFVOX;
                        }
                        if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                            interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                            Ho ho4 = Ho.f16996zyhKqkFVOX;
                        }
                        n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                        n.a(aaYbLdHgwGPSource);
                        boolean z3 = u.a;
                        StringBuilder sbA4 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                        sbA4.append(cVar.b());
                        t.a("AssetDownloader", sbA4.toString());
                        throw th;
                    }
                }
                interfaceC2377fZsNJMlMo18975zyhKqkFVOX = ((C0333Ua) this.c.getValue()).mo18975zyhKqkFVOX(new C1250tf.zyhKqkFVOX().m21470lCixm(strH).m21464EcrQTnpuWeUzy());
                try {
                    c0187BfExecute = interfaceC2377fZsNJMlMo18975zyhKqkFVOX.execute();
                    try {
                        try {
                            iM17015lCixm = c0187BfExecute.m17015lCixm();
                            try {
                                if (c0187BfExecute.m17024YbLdHgw()) {
                                    if (c0187BfExecute.m17011RSAaYb() != null) {
                                        try {
                                            AnalyticsClient.INSTANCE.a(new m2(Sdk.SDKMetric.SDKMetricType.CACHED_ASSETS_USED), kVar.c(), strH);
                                            Ho ho5 = Ho.f16996zyhKqkFVOX;
                                        } catch (Exception e2) {
                                            e = e2;
                                            interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                                            aaYbLdHgwGPSource = null;
                                            cVar = cVar;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                                            aaYbLdHgwGPSource = null;
                                            cVar = cVar;
                                            if (c0187BfExecute != null) {
                                                abstractC0195CfM17025zyhKqkFVOX = c0187BfExecute.m17025zyhKqkFVOX();
                                            } else {
                                                abstractC0195CfM17025zyhKqkFVOX = null;
                                            }
                                            if (abstractC0195CfM17025zyhKqkFVOX != null) {
                                                abstractC0195CfM17025zyhKqkFVOX2.close();
                                                Ho ho6 = Ho.f16996zyhKqkFVOX;
                                            }
                                            if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                                                interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                                                Ho ho7 = Ho.f16996zyhKqkFVOX;
                                            }
                                            n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                                            n.a(aaYbLdHgwGPSource);
                                            boolean z4 = u.a;
                                            StringBuilder sbA5 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                            sbA5.append(cVar.b());
                                            t.a("AssetDownloader", sbA5.toString());
                                            throw th;
                                        }
                                    }
                                    AbstractC0195Cf abstractC0195CfA = a(c0187BfExecute);
                                    String strM17009RSAaY = C0187Bf.m17009RSAaY(c0187BfExecute, "Content-Type", null, 2, null);
                                    if (strM17009RSAaY != null) {
                                        kVar.a().a(strM17009RSAaY);
                                        Ho ho8 = Ho.f16996zyhKqkFVOX;
                                    }
                                    aaYbLdHgwGPSource = abstractC0195CfA != null ? abstractC0195CfA.source() : null;
                                    try {
                                        t.a("AssetDownloader", "Start download from url: " + strH + " mimeType=" + strM17009RSAaY);
                                        interfaceC2087eUzyhKqkFVOXM19199ixm = AbstractC0340Va.m19199ixm(AbstractC0347Wa.m19274qkFVOXoBRSAaY(file, false, 1, null));
                                        if (abstractC0195CfA != null) {
                                            try {
                                                jContentLength = abstractC0195CfA.contentLength();
                                            } catch (Exception e3) {
                                                e = e3;
                                                bVarA = bVarA;
                                                cVar = cVar;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                cVar = cVar;
                                                if (c0187BfExecute != null) {
                                                    abstractC0195CfM17025zyhKqkFVOX = c0187BfExecute.m17025zyhKqkFVOX();
                                                } else {
                                                    abstractC0195CfM17025zyhKqkFVOX = null;
                                                }
                                                if (abstractC0195CfM17025zyhKqkFVOX != null) {
                                                    abstractC0195CfM17025zyhKqkFVOX2.close();
                                                    Ho ho9 = Ho.f16996zyhKqkFVOX;
                                                }
                                                if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                                                    interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                                                    Ho ho10 = Ho.f16996zyhKqkFVOX;
                                                }
                                                n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                                                n.a(aaYbLdHgwGPSource);
                                                boolean z5 = u.a;
                                                StringBuilder sbA6 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                                sbA6.append(cVar.b());
                                                t.a("AssetDownloader", sbA6.toString());
                                                throw th;
                                            }
                                        } else {
                                            jContentLength = 0;
                                        }
                                        cVar = cVar;
                                        int i = 0;
                                        try {
                                            cVar.b(0);
                                            cVar.b(jContentLength);
                                            try {
                                                try {
                                                    cVar.a(0L);
                                                    cVar.a(0);
                                                    bVarA.a(jContentLength);
                                                    if (dVar != null) {
                                                        ((com.vungle.ads.internal.load.c) dVar).a(cVar, kVar);
                                                    }
                                                    long j = 0;
                                                    while (true) {
                                                        long j2 = aaYbLdHgwGPSource != null ? aaYbLdHgwGPSource.read(interfaceC2087eUzyhKqkFVOXM19199ixm.getBuffer(), 8192L) : -1L;
                                                        Ho ho11 = Ho.f16996zyhKqkFVOX;
                                                        if (j2 <= 0) {
                                                            break;
                                                        }
                                                        if (kVar.e()) {
                                                            cVar.b(3);
                                                            break;
                                                        }
                                                        if (file.exists()) {
                                                            cVar.b(1);
                                                            interfaceC2087eUzyhKqkFVOXM19199ixm.emit();
                                                            interfaceC2087eUzyhKqkFVOXM19199ixm.flush();
                                                            j += j2;
                                                            cVar.a(j);
                                                            Long lF = bVarA.f();
                                                            long jLongValue = lF != null ? lF.longValue() : bVarA.g();
                                                            if (!bVarA.o() || j < jLongValue) {
                                                                bVarA = bVarA;
                                                            } else {
                                                                boolean z6 = u.a;
                                                                StringBuilder sb = new StringBuilder();
                                                                bVarA = bVarA;
                                                                try {
                                                                    sb.append("Downloader totalRead=");
                                                                    sb.append(j);
                                                                    sb.append(" requiredBytes=");
                                                                    sb.append(jLongValue);
                                                                    t.b("AssetDownloader", sb.toString());
                                                                    bVarA.p();
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                }
                                                            }
                                                            if (jContentLength > 0) {
                                                                i = (int) ((((long) 100) * j) / jContentLength);
                                                            }
                                                            while (cVar.a() + 1 <= Math.min(i, 100)) {
                                                                cVar.b(1);
                                                                cVar.a(cVar.a() + 1);
                                                                if (cVar.a() >= 100) {
                                                                    cVar.b(4);
                                                                }
                                                                if (dVar != null) {
                                                                    ((com.vungle.ads.internal.load.c) dVar).a(cVar, kVar);
                                                                }
                                                            }
                                                            jContentLength = jContentLength;
                                                            bVarA = bVarA;
                                                        } else {
                                                            new AssetWriteError("Asset save error " + strH).setLogEntry$vungle_ads_release(kVar.c()).logErrorNoReturnValue$vungle_ads_release();
                                                            throw new l("File is not existing");
                                                        }
                                                        interfaceC2377fZsNJMlMo18975zyhKqkFVOX = interfaceC2377fZsNJMlMo18975zyhKqkFVOX;
                                                        iM17015lCixm = iM17015lCixm;
                                                        boolean z7 = u.a;
                                                        t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
                                                        cVar.b(7);
                                                        bVar = new b(iM17015lCixm, e, 1);
                                                        if (c0187BfExecute != null) {
                                                            abstractC0195CfM17025zyhKqkFVOX3 = c0187BfExecute.m17025zyhKqkFVOX();
                                                        } else {
                                                            abstractC0195CfM17025zyhKqkFVOX3 = null;
                                                        }
                                                        if (abstractC0195CfM17025zyhKqkFVOX3 != null && (abstractC0195CfM17025zyhKqkFVOX4 = c0187BfExecute.m17025zyhKqkFVOX()) != null) {
                                                            abstractC0195CfM17025zyhKqkFVOX4.close();
                                                            Ho ho12 = Ho.f16996zyhKqkFVOX;
                                                        }
                                                        if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                                                            interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                                                            Ho ho13 = Ho.f16996zyhKqkFVOX;
                                                        }
                                                        n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                                                        n.a(aaYbLdHgwGPSource);
                                                        t.a("AssetDownloader", "download status: " + cVar.b());
                                                        iB = cVar.b();
                                                        if (iB == 7 || iB == 0) {
                                                            return bVar;
                                                        }
                                                        if (iB == 3) {
                                                            t.a("AssetDownloader", "On cancel " + kVar);
                                                            if (dVar != null) {
                                                                ((com.vungle.ads.internal.load.c) dVar).a(cVar, kVar);
                                                            }
                                                        } else {
                                                            t.a("AssetDownloader", "On success " + kVar);
                                                            if (dVar != null) {
                                                                ((com.vungle.ads.internal.load.c) dVar).a(file, kVar);
                                                            }
                                                            iB2 = kVar.b();
                                                            if (iB2 > 0) {
                                                                AnalyticsClient.INSTANCE.c(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, kVar.c(), "retryCount=" + iB2 + " url=" + kVar.a().h());
                                                            }
                                                        }
                                                        return null;
                                                    }
                                                    interfaceC2087eUzyhKqkFVOXM19199ixm.flush();
                                                    if (cVar.b() == 1) {
                                                        cVar.b(4);
                                                        if (dVar != null) {
                                                            ((com.vungle.ads.internal.load.c) dVar).a(cVar, kVar);
                                                        }
                                                    }
                                                    if (c0187BfExecute.m17025zyhKqkFVOX() != null && (abstractC0195CfM17025zyhKqkFVOX5 = c0187BfExecute.m17025zyhKqkFVOX()) != null) {
                                                        abstractC0195CfM17025zyhKqkFVOX5.close();
                                                    }
                                                    interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                                                    n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                                                    n.a(aaYbLdHgwGPSource);
                                                    boolean z8 = u.a;
                                                    StringBuilder sbA7 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                                    sbA7.append(cVar.b());
                                                    t.a("AssetDownloader", sbA7.toString());
                                                    bVar = null;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    interfaceC2377fZsNJMlMo18975zyhKqkFVOX = interfaceC2377fZsNJMlMo18975zyhKqkFVOX;
                                                    if (c0187BfExecute != null) {
                                                        abstractC0195CfM17025zyhKqkFVOX = c0187BfExecute.m17025zyhKqkFVOX();
                                                    } else {
                                                        abstractC0195CfM17025zyhKqkFVOX = null;
                                                    }
                                                    if (abstractC0195CfM17025zyhKqkFVOX != null) {
                                                        abstractC0195CfM17025zyhKqkFVOX2.close();
                                                        Ho ho14 = Ho.f16996zyhKqkFVOX;
                                                    }
                                                    if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                                                        interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                                                        Ho ho15 = Ho.f16996zyhKqkFVOX;
                                                    }
                                                    n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                                                    n.a(aaYbLdHgwGPSource);
                                                    boolean z9 = u.a;
                                                    StringBuilder sbA8 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                                    sbA8.append(cVar.b());
                                                    t.a("AssetDownloader", sbA8.toString());
                                                    throw th;
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                bVarA = bVarA;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            bVarA = bVarA;
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        bVarA = bVarA;
                                        cVar = cVar;
                                        interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cVar = cVar;
                                        interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                                    }
                                    iB = cVar.b();
                                    if (iB == 7) {
                                        if (iB == 3) {
                                            t.a("AssetDownloader", "On cancel " + kVar);
                                            if (dVar != null) {
                                                ((com.vungle.ads.internal.load.c) dVar).a(cVar, kVar);
                                            }
                                        } else {
                                            t.a("AssetDownloader", "On success " + kVar);
                                            if (dVar != null) {
                                                ((com.vungle.ads.internal.load.c) dVar).a(file, kVar);
                                            }
                                            iB2 = kVar.b();
                                            if (iB2 > 0) {
                                                AnalyticsClient.INSTANCE.c(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, kVar.c(), "retryCount=" + iB2 + " url=" + kVar.a().h());
                                            }
                                        }
                                        return null;
                                    }
                                    return bVar;
                                }
                                bVarA = bVarA;
                                cVar = cVar;
                                try {
                                    throw new l(c0187BfExecute.m17014OXoBRS());
                                } catch (Exception e8) {
                                    e = e8;
                                    interfaceC2377fZsNJMlMo18975zyhKqkFVOX = interfaceC2377fZsNJMlMo18975zyhKqkFVOX;
                                    iM17015lCixm = iM17015lCixm;
                                } catch (Throwable th7) {
                                    th = th7;
                                    interfaceC2377fZsNJMlMo18975zyhKqkFVOX = interfaceC2377fZsNJMlMo18975zyhKqkFVOX;
                                    interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                                    aaYbLdHgwGPSource = null;
                                    if (c0187BfExecute != null) {
                                        abstractC0195CfM17025zyhKqkFVOX = c0187BfExecute.m17025zyhKqkFVOX();
                                    } else {
                                        abstractC0195CfM17025zyhKqkFVOX = null;
                                    }
                                    if (abstractC0195CfM17025zyhKqkFVOX != null) {
                                        abstractC0195CfM17025zyhKqkFVOX2.close();
                                        Ho ho16 = Ho.f16996zyhKqkFVOX;
                                    }
                                    if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                                        interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                                        Ho ho17 = Ho.f16996zyhKqkFVOX;
                                    }
                                    n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                                    n.a(aaYbLdHgwGPSource);
                                    boolean z10 = u.a;
                                    StringBuilder sbA9 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                    sbA9.append(cVar.b());
                                    t.a("AssetDownloader", sbA9.toString());
                                    throw th;
                                }
                            } catch (Exception e9) {
                                e = e9;
                            }
                        } catch (Exception e10) {
                            e = e10;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        cVar = cVar;
                    }
                    interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                    aaYbLdHgwGPSource = null;
                } catch (Exception e11) {
                    e = e11;
                    interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                    aaYbLdHgwGPSource = null;
                    c0187BfExecute = null;
                } catch (Throwable th9) {
                    th = th9;
                    interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                    aaYbLdHgwGPSource = null;
                    c0187BfExecute = null;
                    if (c0187BfExecute != null) {
                        abstractC0195CfM17025zyhKqkFVOX = c0187BfExecute.m17025zyhKqkFVOX();
                    } else {
                        abstractC0195CfM17025zyhKqkFVOX = null;
                    }
                    if (abstractC0195CfM17025zyhKqkFVOX != null) {
                        abstractC0195CfM17025zyhKqkFVOX2.close();
                        Ho ho18 = Ho.f16996zyhKqkFVOX;
                    }
                    if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                        interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                        Ho ho19 = Ho.f16996zyhKqkFVOX;
                    }
                    n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
                    n.a(aaYbLdHgwGPSource);
                    boolean z11 = u.a;
                    StringBuilder sbA10 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                    sbA10.append(cVar.b());
                    t.a("AssetDownloader", sbA10.toString());
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                aaYbLdHgwGPSource = null;
                interfaceC2377fZsNJMlMo18975zyhKqkFVOX = null;
            } catch (Throwable th10) {
                th = th10;
                interfaceC2087eUzyhKqkFVOXM19199ixm = null;
                aaYbLdHgwGPSource = null;
                interfaceC2377fZsNJMlMo18975zyhKqkFVOX = null;
            }
            boolean z12 = u.a;
            t.b("AssetDownloader", "Download exception for " + bVarA.h() + ": " + e);
            cVar.b(7);
            bVar = new b(iM17015lCixm, e, 1);
            if (c0187BfExecute != null) {
                abstractC0195CfM17025zyhKqkFVOX3 = c0187BfExecute.m17025zyhKqkFVOX();
            } else {
                abstractC0195CfM17025zyhKqkFVOX3 = null;
            }
            if (abstractC0195CfM17025zyhKqkFVOX3 != null) {
                abstractC0195CfM17025zyhKqkFVOX4.close();
                Ho ho110 = Ho.f16996zyhKqkFVOX;
            }
            if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                Ho ho111 = Ho.f16996zyhKqkFVOX;
            }
            n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
            n.a(aaYbLdHgwGPSource);
            t.a("AssetDownloader", "download status: " + cVar.b());
            iB = cVar.b();
            if (iB == 7) {
                if (iB == 3) {
                    t.a("AssetDownloader", "On cancel " + kVar);
                    if (dVar != null) {
                        ((com.vungle.ads.internal.load.c) dVar).a(cVar, kVar);
                    }
                } else {
                    t.a("AssetDownloader", "On success " + kVar);
                    if (dVar != null) {
                        ((com.vungle.ads.internal.load.c) dVar).a(file, kVar);
                    }
                    iB2 = kVar.b();
                    if (iB2 > 0) {
                        AnalyticsClient.INSTANCE.c(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, kVar.c(), "retryCount=" + iB2 + " url=" + kVar.a().h());
                    }
                }
                return null;
            }
            return bVar;
        } catch (Throwable th11) {
            th = th11;
            if (c0187BfExecute != null) {
                abstractC0195CfM17025zyhKqkFVOX = c0187BfExecute.m17025zyhKqkFVOX();
            } else {
                abstractC0195CfM17025zyhKqkFVOX = null;
            }
            if (abstractC0195CfM17025zyhKqkFVOX != null && (abstractC0195CfM17025zyhKqkFVOX2 = c0187BfExecute.m17025zyhKqkFVOX()) != null) {
                abstractC0195CfM17025zyhKqkFVOX2.close();
                Ho ho112 = Ho.f16996zyhKqkFVOX;
            }
            if (interfaceC2377fZsNJMlMo18975zyhKqkFVOX != null) {
                interfaceC2377fZsNJMlMo18975zyhKqkFVOX.cancel();
                Ho ho113 = Ho.f16996zyhKqkFVOX;
            }
            n.a(interfaceC2087eUzyhKqkFVOXM19199ixm);
            n.a(aaYbLdHgwGPSource);
            boolean z13 = u.a;
            StringBuilder sbA11 = com.iab.omid.library.vungle.internal.l.a("download status: ");
            sbA11.append(cVar.b());
            t.a("AssetDownloader", sbA11.toString());
            throw th;
        }
    }

    public static AbstractC0195Cf a(C0187Bf c0187Bf) {
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187Bf.m17025zyhKqkFVOX();
        if (!Mk.m18205EcrQTnpuWeUz("gzip", C0187Bf.m17009RSAaY(c0187Bf, "Content-Encoding", null, 2, null), true) || abstractC0195CfM17025zyhKqkFVOX == null) {
            return abstractC0195CfM17025zyhKqkFVOX;
        }
        return new C0330Te(C0187Bf.m17009RSAaY(c0187Bf, "Content-Type", null, 2, null), -1L, AbstractC0340Va.m19196RSAaYb(new C2552wGPDjtfZsNJ(abstractC0195CfM17025zyhKqkFVOX.source())));
    }
}
