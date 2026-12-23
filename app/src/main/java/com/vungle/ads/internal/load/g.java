package com.vungle.ads.internal.load;

import android.content.Context;
import android.webkit.URLUtil;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0218Fe;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdPayloadError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.InvalidEventIdError;
import com.vungle.ads.InvalidTemplateURLError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.OmSdkJsError;
import com.vungle.ads.PlacementMismatchError;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.o;
import com.vungle.ads.internal.model.v;
import com.vungle.ads.internal.model.v2;
import com.vungle.ads.internal.n2;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.network.p;
import com.vungle.ads.internal.network.r;
import com.vungle.ads.internal.presenter.e0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.s;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public final Context a;
    public final VungleApiClient b;
    public final com.vungle.ads.internal.executor.a c;
    public final com.vungle.ads.internal.omsdk.c d;
    public final com.vungle.ads.internal.downloader.m e;
    public final PathProvider f;
    public final b g;
    public final AtomicLong h;
    public final LinkedHashSet i;
    public a j;
    public AtomicBoolean k;
    public AtomicBoolean l;
    public final ArrayList m;
    public h0 n;
    public AtomicBoolean o;
    public AtomicBoolean p;
    public final n2 q;
    public m2 r;
    public m2 s;
    public n2 t;
    public n2 u;
    public n2 v;
    public n2 w;
    public s x;
    public long y;

    public g(Context context, VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.d dVar, com.vungle.ads.internal.omsdk.c cVar, com.vungle.ads.internal.downloader.m mVar, PathProvider pathProvider, b bVar) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(vungleApiClient, "vungleApiClient");
        N.m18278jtfZsNJMlC(dVar, "sdkExecutors");
        N.m18278jtfZsNJMlC(cVar, "omInjector");
        N.m18278jtfZsNJMlC(mVar, "downloader");
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        N.m18278jtfZsNJMlC(bVar, "adRequest");
        this.a = context;
        this.b = vungleApiClient;
        this.c = dVar;
        this.d = cVar;
        this.e = mVar;
        this.f = pathProvider;
        this.g = bVar;
        this.h = new AtomicLong(0L);
        this.i = new LinkedHashSet();
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new ArrayList();
        this.o = new AtomicBoolean(true);
        this.p = new AtomicBoolean(true);
        this.q = new n2(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS);
        this.r = new m2(Sdk.SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
        this.s = new m2(Sdk.SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
        this.t = new n2(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
        this.u = new n2(Sdk.SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS);
        this.v = new n2(Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS);
        this.w = new n2(Sdk.SDKMetric.SDKMetricType.AD_PRELOAD_TO_READY_DURATION_MS);
    }

    public final com.vungle.ads.internal.executor.a g() {
        return this.c;
    }

    public final VungleApiClient h() {
        return this.b;
    }

    public abstract void i();

    public final void j() {
        h0 h0Var = this.n;
        if (h0Var == null || this.l.get() || !this.k.compareAndSet(false, true)) {
            return;
        }
        if (h0Var.G()) {
            this.w.e();
            String strValueOf = String.valueOf(h0Var.p());
            boolean z = u.a;
            t.c("BaseAdLoader", "start preloading");
            long jCurrentTimeMillis = System.currentTimeMillis() - this.y;
            ReentrantLock reentrantLock = e0.a;
            e0.a(this.a, h0Var, this.g.c(), strValueOf, h0Var.v(), new e(this, h0Var), Long.valueOf(jCurrentTimeMillis));
        } else {
            i();
            a aVar = this.j;
            if (aVar != null) {
                aVar.onSuccess(h0Var);
            }
        }
        ((com.vungle.ads.internal.task.s) ((com.vungle.ads.internal.task.h) AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new f(this.a)).getValue())).a(com.vungle.ads.internal.task.k.a());
    }

    public abstract void k();

    public static final void a(g gVar, b bVar) throws Throwable {
        gVar.getClass();
        boolean z = u.a;
        t.a("BaseAdLoader", "All download completed " + bVar);
        h0 h0Var = gVar.n;
        if (h0Var != null) {
            h0Var.f = true;
        }
        gVar.j();
        gVar.t.d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, gVar.t, gVar.x, 4);
        gVar.v.d();
        AnalyticsClient.a(analyticsClient, gVar.v, gVar.x, 4);
    }

    public static final void g(g gVar) throws Throwable {
        gVar.u.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, gVar.u, gVar.x, 4);
        gVar.j();
    }

    public static final void h(g gVar) {
        N.m18278jtfZsNJMlC(gVar, "this$0");
        gVar.q.e();
        gVar.k();
    }

    public final b b() {
        return this.g;
    }

    public final h0 c() {
        return this.n;
    }

    public final Context d() {
        return this.a;
    }

    public final s e() {
        return this.x;
    }

    public final PathProvider f() {
        return this.f;
    }

    public static final boolean a(g gVar, com.vungle.ads.internal.model.b bVar, h0 h0Var) {
        gVar.getClass();
        if (h0Var != null && bVar.i() && bVar.c.length() != 0) {
            File file = new File(bVar.c);
            if (file.exists() && file.length() == bVar.h) {
                File fileB = gVar.f.b(h0Var.h());
                if (fileB != null && fileB.isDirectory()) {
                    com.vungle.ads.internal.util.m mVar = com.vungle.ads.internal.util.n.a;
                    return true;
                }
                boolean z = u.a;
                t.b("BaseAdLoader", "Unable to access Destination Directory");
            }
        }
        return false;
    }

    public final void a(s sVar) {
        this.x = sVar;
    }

    public final void a(com.vungle.ads.internal.s sVar) {
        N.m18278jtfZsNJMlC(sVar, "adLoaderCallback");
        this.j = sVar;
        this.y = System.currentTimeMillis();
        ((com.vungle.ads.internal.executor.d) this.c).b().execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.kw
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.load.g.h(this.f19378hKqkFVOX);
            }
        });
    }

    public final void a() {
        com.vungle.ads.internal.downloader.h hVar = (com.vungle.ads.internal.downloader.h) this.e;
        for (com.vungle.ads.internal.downloader.k kVar : hVar.d) {
            if (kVar != null && !kVar.e.get()) {
                kVar.e.set(true);
            }
        }
        hVar.d.clear();
    }

    public final void a(VungleError vungleError) {
        boolean z;
        N.m18278jtfZsNJMlC(vungleError, "error");
        if (this.k.get()) {
            return;
        }
        boolean z2 = true;
        if (this.l.compareAndSet(false, true)) {
            h0 h0Var = this.n;
            if (h0Var != null && h0Var.A()) {
                ArrayList arrayList = this.m;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((com.vungle.ads.internal.model.b) obj).k()) {
                        arrayList2.add(obj);
                    } else {
                        arrayList3.add(obj);
                    }
                }
                C0239Ib c0239Ib = new C0239Ib(arrayList2, arrayList3);
                List list = (List) c0239Ib.m17687zyhKqkFVOX();
                List list2 = (List) c0239Ib.m17684EcrQTnpuWeUzy();
                if (!AbstractC0361Ya.m19411zyhKqkFVOX(list) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        } else if (((com.vungle.ads.internal.model.b) it.next()).i()) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                if (!AbstractC0361Ya.m19411zyhKqkFVOX(list2) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (!((com.vungle.ads.internal.model.b) it2.next()).i()) {
                            z2 = false;
                            break;
                        }
                    }
                }
                if (z && z2) {
                    this.l.set(false);
                    j();
                    return;
                }
            }
            a aVar = this.j;
            if (aVar != null) {
                aVar.onFailure(vungleError);
            }
        }
    }

    public final void a(h0 h0Var, m2 m2Var) throws Throwable {
        com.vungle.ads.internal.downloader.j jVar;
        com.vungle.ads.internal.model.i iVarC;
        Integer numF;
        List listE;
        N.m18278jtfZsNJMlC(h0Var, "advertisement");
        this.n = h0Var;
        if (h0Var != null) {
            h0Var.E();
        }
        h0Var.a(this.x);
        s sVar = this.x;
        if (sVar != null) {
            sVar.d(h0Var.h());
        }
        s sVar2 = this.x;
        if (sVar2 != null) {
            sVar2.c(h0Var.n());
        }
        s sVar3 = this.x;
        if (sVar3 != null) {
            sVar3.b(h0Var.l());
        }
        s sVar4 = this.x;
        if (sVar4 != null) {
            sVar4.f(h0Var.t());
        }
        s sVar5 = this.x;
        if (sVar5 != null) {
            sVar5.h(h0Var.u());
        }
        s sVar6 = this.x;
        if (sVar6 != null) {
            sVar6.c(Boolean.valueOf(h0Var.B()));
        }
        s sVar7 = this.x;
        if (sVar7 != null) {
            sVar7.b(Boolean.valueOf(h0Var.b()));
        }
        s sVar8 = this.x;
        if (sVar8 != null) {
            sVar8.a(Boolean.valueOf(h0Var.y()));
        }
        s sVar9 = this.x;
        if (sVar9 != null) {
            sVar9.e(h0Var.o());
        }
        this.q.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.q, this.x, 4);
        v2 v2VarF = h0Var.f();
        int i = 0;
        if (v2VarF != null) {
            ConfigManager.INSTANCE.a(this.a, v2VarF, false, m2Var);
        }
        VungleError vungleErrorA = a(h0Var);
        if (vungleErrorA != null) {
            a(vungleErrorA.setLogEntry$vungle_ads_release(this.x).logError$vungle_ads_release());
            return;
        }
        File fileB = this.f.b(h0Var.h());
        if (fileB != null && fileB.isDirectory() && fileB.exists()) {
            h0 h0Var2 = this.n;
            if (h0Var2 != null && h0Var2.C()) {
                try {
                    this.d.b();
                    this.d.a(this.f.getVmDir());
                } catch (Exception e) {
                    boolean z = u.a;
                    StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to inject OMSDK: ");
                    sbA.append(e.getMessage());
                    t.b("BaseAdLoader", sbA.toString());
                    Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED;
                    StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Failed to inject OMSDK: ");
                    sbA2.append(e.getMessage());
                    new OmSdkJsError(reason, sbA2.toString()).setLogEntry$vungle_ads_release(this.x).logErrorNoReturnValue$vungle_ads_release();
                }
            }
            InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new d(this.a));
            com.vungle.ads.internal.model.i iVarC2 = h0Var.c();
            if (iVarC2 != null && (listE = iVarC2.e()) != null) {
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    ((r) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).a(new p((String) it.next()).b("load_ad").a(this.x).a(), false);
                }
            }
            if (!this.m.isEmpty()) {
                this.m.clear();
            }
            this.m.addAll(h0Var.a(fileB));
            if (this.m.isEmpty()) {
                j();
                return;
            }
            this.t.e();
            this.u.e();
            this.v.e();
            this.h.set(this.m.size());
            h0 h0Var3 = this.n;
            int iM17452RSAaYb = AbstractC0218Fe.m17452RSAaYb((h0Var3 == null || (iVarC = h0Var3.c()) == null || (numF = iVarC.f()) == null) ? 0 : numF.intValue(), 5);
            ArrayList arrayList = this.m;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                com.vungle.ads.internal.model.b bVar = (com.vungle.ads.internal.model.b) obj;
                if (bVar.d) {
                    jVar = com.vungle.ads.internal.downloader.j.CRITICAL;
                } else {
                    jVar = com.vungle.ads.internal.downloader.j.HIGHEST;
                }
                com.vungle.ads.internal.downloader.k kVar = new com.vungle.ads.internal.downloader.k(jVar, bVar, this.x, iM17452RSAaYb);
                if (bVar.j()) {
                    kVar.g();
                }
                if (bVar.n()) {
                    this.i.add(bVar.h());
                }
                ((com.vungle.ads.internal.downloader.h) this.e).a(kVar, new c(this));
            }
            return;
        }
        a(new AssetWriteError("Invalid directory. " + fileB).setLogEntry$vungle_ads_release(this.x).logError$vungle_ads_release());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0174  */
    /* JADX WARN: Code duplicated, block: B:104:0x0182  */
    /* JADX WARN: Code duplicated, block: B:106:0x0192  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01bb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x013c  */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    public VungleError a(h0 h0Var) {
        VungleError invalidTemplateURLError;
        Iterator it;
        String str;
        o oVar;
        String str2;
        o oVar2;
        o oVar3;
        N.m18278jtfZsNJMlC(h0Var, "adPayload");
        com.vungle.ads.internal.model.i iVarC = h0Var.c();
        if (iVarC != null && iVarC.i() != null) {
            com.vungle.ads.internal.model.i iVarC2 = h0Var.c();
            Integer numB = iVarC2 != null ? iVarC2.b() : null;
            com.vungle.ads.internal.model.i iVarC3 = h0Var.c();
            Integer numI = iVarC3 != null ? iVarC3.i() : null;
            com.vungle.ads.internal.model.i iVarC4 = h0Var.c();
            String str3 = "Response error: " + numI + ", Request failed with error: " + numB + ", " + (iVarC4 != null ? iVarC4.d() : null);
            if ((numB != null && numB.intValue() == 10001) || ((numB != null && numB.intValue() == 10002) || ((numB != null && numB.intValue() == 20001) || ((numB != null && numB.intValue() == 30001) || (numB != null && numB.intValue() == 30002))))) {
                Sdk.SDKError.Reason reasonForNumber = Sdk.SDKError.Reason.forNumber(numB.intValue());
                N.m18281oBRSAaY(reasonForNumber, "forNumber(errorCode)");
                return new AdPayloadError(reasonForNumber, str3);
            }
            return new AdPayloadError(Sdk.SDKError.Reason.PLACEMENT_SLEEP, str3);
        }
        String strB = this.g.c().b();
        h0 h0Var2 = this.n;
        if (!N.m18265EcrQTnpuWeUzy(strB, h0Var2 != null ? h0Var2.D() : null)) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Waterfall request and responses placement don't match ");
            h0 h0Var3 = this.n;
            sbA.append(h0Var3 != null ? h0Var3.D() : null);
            sbA.append('.');
            return new PlacementMismatchError(sbA.toString());
        }
        com.vungle.ads.internal.model.i iVarK = h0Var.k();
        v vVar = iVarK != null ? iVarK.u : null;
        if (vVar == null) {
            invalidTemplateURLError = new AdResponseEmptyError("Missing template settings");
        } else {
            Map map = vVar.b;
            if (h0Var.A()) {
                if (((map == null || (oVar3 = (o) map.get("MAIN_IMAGE")) == null) ? null : oVar3.a) == null) {
                    if (((map == null || (oVar2 = (o) map.get("MAIN_VIDEO")) == null) ? null : oVar2.a) == null) {
                        invalidTemplateURLError = new NativeAssetError("Unable to load null main asset.");
                    } else {
                        oVar = (o) map.get("VUNGLE_PRIVACY_ICON_URL");
                        if (oVar != null) {
                            str2 = oVar.a;
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            invalidTemplateURLError = new NativeAssetError("Unable to load null privacy image.");
                        } else if (map != null) {
                            it = map.entrySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    str = ((o) entry.getValue()).a;
                                    if (str == null) {
                                    }
                                    StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("None asset URL for ");
                                    sbA2.append((String) entry.getKey());
                                    invalidTemplateURLError = new InvalidAssetUrlError(sbA2.toString());
                                } else {
                                    invalidTemplateURLError = null;
                                }
                            }
                        } else {
                            invalidTemplateURLError = null;
                        }
                    }
                } else {
                    oVar = (o) map.get("VUNGLE_PRIVACY_ICON_URL");
                    if (oVar != null) {
                        str2 = oVar.a;
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        invalidTemplateURLError = new NativeAssetError("Unable to load null privacy image.");
                    } else if (map != null) {
                        it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it.next();
                                str = ((o) entry2.getValue()).a;
                                if (str == null && str.length() != 0) {
                                    if (str == null || str.length() == 0 || (!URLUtil.isHttpsUrl(str) && !URLUtil.isHttpUrl(str))) {
                                        invalidTemplateURLError = new InvalidAssetUrlError(com.iab.omid.library.vungle.d.a("Invalid asset URL ", str));
                                    }
                                } else {
                                    StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("None asset URL for ");
                                    sbA3.append((String) entry2.getKey());
                                    invalidTemplateURLError = new InvalidAssetUrlError(sbA3.toString());
                                }
                            } else {
                                invalidTemplateURLError = null;
                            }
                        }
                    } else {
                        invalidTemplateURLError = null;
                    }
                }
            } else {
                com.vungle.ads.internal.model.i iVarK2 = h0Var.k();
                String str4 = iVarK2 != null ? iVarK2.n : null;
                if (str4 != null && str4.length() != 0) {
                    if (str4 == null || str4.length() == 0 || !(URLUtil.isHttpsUrl(str4) || URLUtil.isHttpUrl(str4))) {
                        invalidTemplateURLError = new InvalidTemplateURLError(com.iab.omid.library.vungle.d.a("Failed to load vm url: ", str4));
                    } else if (map != null) {
                        it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry entry3 = (Map.Entry) it.next();
                                str = ((o) entry3.getValue()).a;
                                if (str == null) {
                                }
                                StringBuilder sbA4 = com.iab.omid.library.vungle.internal.l.a("None asset URL for ");
                                sbA4.append((String) entry3.getKey());
                                invalidTemplateURLError = new InvalidAssetUrlError(sbA4.toString());
                            } else {
                                invalidTemplateURLError = null;
                            }
                        }
                    } else {
                        invalidTemplateURLError = null;
                    }
                } else {
                    invalidTemplateURLError = new InvalidTemplateURLError("Failed to prepare null vmURL for downloading.");
                }
            }
        }
        if (invalidTemplateURLError != null) {
            return invalidTemplateURLError;
        }
        if (h0Var.x()) {
            StringBuilder sbA5 = com.iab.omid.library.vungle.internal.l.a("The ad markup has expired for playback. Ad expiry: ");
            com.vungle.ads.internal.model.i iVarC5 = h0Var.c();
            sbA5.append(iVarC5 != null ? iVarC5.c() : null);
            sbA5.append(", device: ");
            sbA5.append(System.currentTimeMillis());
            return new AdExpiredError(sbA5.toString());
        }
        String strH = h0Var.h();
        if (strH == null || strH.length() == 0) {
            return new InvalidEventIdError("Event id is invalid.");
        }
        return null;
    }
}
