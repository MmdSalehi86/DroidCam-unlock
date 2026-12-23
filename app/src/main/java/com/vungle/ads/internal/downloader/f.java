package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.s;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.vungle.ads.internal.task.j {
    public final /* synthetic */ h a;
    public final /* synthetic */ k b;
    public final /* synthetic */ d c;

    public f(k kVar, h hVar, com.vungle.ads.internal.load.c cVar) {
        this.a = hVar;
        this.b = kVar;
        this.c = cVar;
    }

    @Override // com.vungle.ads.internal.task.j
    public final int a() {
        return this.b.a.a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        k kVar = this.b;
        d dVar = this.c;
        if (dVar != null) {
            hVar.getClass();
            ((com.vungle.ads.internal.load.c) dVar).a(kVar);
        }
        b bVarA = hVar.a(kVar, dVar);
        while (bVarA != null) {
            if (!kVar.e.get()) {
                Integer num = kVar.b.e;
                if (num != null && num.intValue() < 100) {
                    boolean z = u.a;
                    t.a("AssetDownloader", "Partial download asset (percentage=" + num + "), not retrying");
                    break;
                }
                if (kVar.f.get() >= kVar.d) {
                    boolean z2 = u.a;
                    StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Max retry attempts reached (");
                    sbA.append(kVar.d);
                    sbA.append(')');
                    t.a("AssetDownloader", sbA.toString());
                    break;
                }
                if (!a.a(bVarA)) {
                    boolean z3 = u.a;
                    StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Error reason ");
                    sbA2.append(bVarA.c);
                    sbA2.append(" is not retryable");
                    t.a("AssetDownloader", sbA2.toString());
                    break;
                }
                kVar.f.incrementAndGet();
                kVar.a("Error: " + bVarA.b.getMessage() + ", Code: " + bVarA.a + ", Reason: " + bVarA.c);
                boolean z4 = u.a;
                StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("Download failed, retrying immediately. Attempt ");
                sbA3.append(kVar.f.get());
                sbA3.append('/');
                sbA3.append(kVar.d);
                sbA3.append(". URL: ");
                sbA3.append(kVar.b.b);
                sbA3.append(", Error: ");
                sbA3.append(bVarA.b.getMessage());
                t.c("AssetDownloader", sbA3.toString());
                bVarA = hVar.a(kVar, dVar);
            } else {
                boolean z5 = u.a;
                t.a("AssetDownloader", "Download cancelled, not retrying");
                break;
            }
        }
        if (bVarA != null) {
            boolean z6 = u.a;
            StringBuilder sbA4 = com.iab.omid.library.vungle.internal.l.a("Download failed after ");
            sbA4.append(kVar.f.get() + 1);
            sbA4.append(" attempts. URL: ");
            sbA4.append(kVar.b.b);
            sbA4.append(". Retry history: ");
            sbA4.append(kVar.d());
            t.b("AssetDownloader", sbA4.toString());
            if (kVar.f.get() > 0) {
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS;
                s sVar = kVar.c;
                StringBuilder sbA5 = com.iab.omid.library.vungle.internal.l.a("retryCount=");
                sbA5.append(kVar.f.get());
                sbA5.append(" url=");
                sbA5.append(kVar.b.b);
                analyticsClient.c(sDKMetricType, 2L, sVar, sbA5.toString());
            }
            if (dVar != null) {
                ((com.vungle.ads.internal.load.c) dVar).a(bVarA, kVar);
            }
        }
    }
}
