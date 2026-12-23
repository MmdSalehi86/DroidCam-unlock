package com.vungle.ads.internal.load;

import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.N;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.vungle.ads.AssetRequestError;
import com.vungle.ads.PrivacyIconFallbackError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.vungle.ads.internal.downloader.d {
    public boolean a;
    public final /* synthetic */ g b;

    public c(g gVar) {
        this.b = gVar;
    }

    public final void a(com.vungle.ads.internal.downloader.k kVar) {
        N.m18278jtfZsNJMlC(kVar, "downloadRequest");
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onStart called: ");
        sbA.append(kVar.a().h());
        t.c("BaseAdLoader", sbA.toString());
        kVar.f();
    }

    public final void a(com.vungle.ads.internal.downloader.c cVar, com.vungle.ads.internal.downloader.k kVar) throws Throwable {
        N.m18278jtfZsNJMlC(cVar, "progress");
        N.m18278jtfZsNJMlC(kVar, MQgzfL.yIyIPGoJQj);
        final com.vungle.ads.internal.model.b bVarA = kVar.a();
        Integer numE = bVarA.e();
        boolean z = u.a;
        t.a("BaseAdLoader", "Download progress: " + cVar + " url: " + bVarA.h());
        if (this.a || numE == null || cVar.a() < numE.intValue()) {
            return;
        }
        this.a = true;
        if (new C1451y(1, 99).m21920zyhKq(numE.intValue())) {
            kVar.h();
        }
        t.c("BaseAdLoader", "Download progress: hit chunk percentage=" + numE + " for url: " + bVarA.h());
        if (bVarA.n()) {
            com.vungle.ads.internal.executor.j jVarB = ((com.vungle.ads.internal.executor.d) this.b.g()).b();
            final g gVar = this.b;
            jVarB.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ou
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    com.vungle.ads.internal.load.c.a(gVar, bVarA);
                }
            });
        }
    }

    public static final void a(g gVar, com.vungle.ads.internal.model.b bVar) throws Throwable {
        N.m18278jtfZsNJMlC(gVar, "this$0");
        N.m18278jtfZsNJMlC(bVar, "$adAsset");
        gVar.i.remove(bVar.h());
        if (gVar.i.isEmpty()) {
            if (gVar.p.get()) {
                g.g(gVar);
            } else {
                gVar.a();
                gVar.a(new AssetRequestError("Failed to download required assets."));
            }
        }
    }

    public final void a(final com.vungle.ads.internal.downloader.b bVar, final com.vungle.ads.internal.downloader.k kVar) {
        N.m18278jtfZsNJMlC(kVar, "downloadRequest");
        boolean z = u.a;
        t.b("BaseAdLoader", "onError called: " + bVar);
        com.vungle.ads.internal.executor.j jVarB = ((com.vungle.ads.internal.executor.d) this.b.g()).b();
        final g gVar = this.b;
        jVarB.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ku
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.load.c.a(kVar, gVar, this, bVar);
            }
        });
    }

    public static final void a(com.vungle.ads.internal.downloader.k kVar, g gVar, c cVar, com.vungle.ads.internal.downloader.b bVar) {
        N.m18278jtfZsNJMlC(kVar, "$downloadRequest");
        N.m18278jtfZsNJMlC(gVar, "this$0");
        N.m18278jtfZsNJMlC(cVar, "this$1");
        com.vungle.ads.internal.model.b bVarA = kVar.a();
        if (bVarA.m()) {
            File fileA = com.vungle.ads.internal.downloader.i.a(gVar.f().getVmDir());
            if (fileA != null && fileA.exists()) {
                cVar.a(fileA, kVar);
                return;
            }
            new PrivacyIconFallbackError("Failed to inject default privacy icon").setLogEntry$vungle_ads_release(gVar.e()).logErrorNoReturnValue$vungle_ads_release();
        }
        bVarA.a(com.vungle.ads.internal.model.a.DOWNLOAD_FAILED);
        gVar.o.set(false);
        if (bVarA.n()) {
            gVar.p.set(false);
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to download assets ");
        sbA.append(bVarA.h());
        sbA.append(". error: ");
        sbA.append(bVar);
        sbA.append(" errorType=");
        sbA.append(com.vungle.ads.internal.platform.e.a(bVar != null ? bVar.a() : null));
        sbA.append(" proxyEnabled=");
        sbA.append(com.vungle.ads.internal.platform.e.e(gVar.d()));
        sbA.append(" privateDns=");
        sbA.append(com.vungle.ads.internal.platform.e.b(gVar.d()));
        sbA.append(" network=");
        sbA.append(com.vungle.ads.internal.platform.e.a(gVar.d()));
        new AssetRequestError(sbA.toString()).setLogEntry$vungle_ads_release(gVar.e()).logErrorNoReturnValue$vungle_ads_release();
        if (bVarA.n()) {
            gVar.i.remove(kVar.a().h());
            if (gVar.i.isEmpty()) {
                gVar.a();
                gVar.a(new AssetRequestError("Error: Failed to download required assets."));
                return;
            }
        }
        if (gVar.h.decrementAndGet() <= 0) {
            gVar.a(new AssetRequestError("Error: Failed to download assets."));
        }
    }

    public final void a(final File file, final com.vungle.ads.internal.downloader.k kVar) {
        N.m18278jtfZsNJMlC(file, "file");
        N.m18278jtfZsNJMlC(kVar, "downloadRequest");
        com.vungle.ads.internal.executor.j jVarB = ((com.vungle.ads.internal.executor.d) this.b.g()).b();
        final g gVar = this.b;
        jVarB.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.qu
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                com.vungle.ads.internal.load.c.a(file, this, kVar, gVar);
            }
        });
    }

    public static final void a(File file, c cVar, com.vungle.ads.internal.downloader.k kVar, g gVar) throws Throwable {
        N.m18278jtfZsNJMlC(file, "$file");
        N.m18278jtfZsNJMlC(cVar, "this$0");
        N.m18278jtfZsNJMlC(kVar, "$downloadRequest");
        N.m18278jtfZsNJMlC(gVar, "this$1");
        if (!file.exists()) {
            cVar.a(new com.vungle.ads.internal.downloader.b(-1, new IOException("Downloaded file not found!"), 3), kVar);
            return;
        }
        com.vungle.ads.internal.model.b bVarA = kVar.a();
        bVarA.b(file.length());
        bVarA.a(com.vungle.ads.internal.model.a.DOWNLOAD_SUCCESS);
        Integer numE = bVarA.e();
        if (numE == null || numE.intValue() == 0 || numE.intValue() == 100) {
            kVar.h();
        }
        if (bVarA.j()) {
            kVar.i();
            gVar.s.a(Long.valueOf(file.length()));
            AnalyticsClient.INSTANCE.a(gVar.s, gVar.e(), bVarA.h());
        } else if (bVarA.l()) {
            gVar.r.a(Long.valueOf(file.length()));
            AnalyticsClient.INSTANCE.a(gVar.r, gVar.e(), bVarA.h());
        }
        h0 h0VarC = gVar.c();
        if (h0VarC != null) {
            h0VarC.a(file, bVarA.a());
        }
        if (bVarA.j() && !g.a(gVar, bVarA, gVar.c())) {
            gVar.o.set(false);
            if (bVarA.n()) {
                gVar.p.set(false);
            }
        }
        if (bVarA.n()) {
            gVar.i.remove(bVarA.h());
            if (gVar.i.isEmpty()) {
                if (gVar.p.get()) {
                    g.g(gVar);
                } else {
                    gVar.a();
                    gVar.a(new AssetRequestError("Failed to download required assets."));
                    return;
                }
            }
        }
        if (gVar.h.decrementAndGet() <= 0) {
            if (gVar.o.get()) {
                g.a(gVar, gVar.b());
            } else {
                gVar.a(new AssetRequestError("Failed to download assets."));
            }
        }
    }
}
