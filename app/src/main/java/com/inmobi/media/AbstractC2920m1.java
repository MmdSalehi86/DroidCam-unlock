package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.TextView;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.fragment.app.zb.TmKfQlOa;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.Partner;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.core.JI.hMPwF;
import com.inmobi.media.AbstractC2920m1;
import com.inmobi.media.EnumC2822i6;
import com.inmobi.media.ads.network.common.model.AdQualityControl;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.ads.network.common.model.InlineParams;
import com.inmobi.media.ads.network.common.model.LandingPageParam;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.common.model.OmSdkInfo;
import com.inmobi.media.ads.network.common.model.Viewability;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.TelemetryConfig;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2920m1 extends AbstractC3274zi implements J2, Lk, InterfaceC3204x0, Qo {
    public static final /* synthetic */ int E = 0;
    public WatermarkData A;
    public final InterfaceC1049p2 B;
    public boolean C;
    public final InterfaceC1049p2 D;
    public final String a;
    public volatile byte b;
    public final AdConfig c;
    public WeakReference d;
    public TimeoutConfigurations e;
    public WeakReference f;
    public final Ka g;
    public CopyOnWriteArrayList h;
    public C3239y9 i;
    public Handler j;
    public boolean k;
    public C3178w0 l;
    public AdResponse m;
    public Nk n;
    public int o;
    public int p;
    public long q;
    public final TreeSet r;
    public boolean s;
    public String t;
    public C2635b0 u;
    public C3058ra v;
    public Ac w;
    public final Handler x;
    public final LinkedHashMap y;
    public final C3075s1 z;

    public AbstractC2920m1(Context context, C3178w0 c3178w0, AbstractC2682cl abstractC2682cl) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3178w0, "adPlacement");
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        this.a = string;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        this.c = (AdConfig) AbstractC2768g4.a.a(AdConfig.class);
        this.g = (Ka) La.a.getValue();
        this.h = new CopyOnWriteArrayList();
        this.l = c3178w0;
        this.q = -1L;
        this.r = new TreeSet();
        this.x = new Handler(Looper.getMainLooper());
        this.y = new LinkedHashMap();
        this.z = new C3075s1(this);
        this.B = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Fz
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return AbstractC2920m1.d(this.f16889hKqkFVOX);
            }
        });
        this.d = new WeakReference(context);
        this.f = new WeakReference(abstractC2682cl);
        Nb nb = AbstractC2627ai.a;
        AbstractC2627ai.a(abstractC2682cl, this.i);
        WeakReference weakReference = this.f;
        String strM = m();
        AdSet adSetS = s();
        this.u = new C2635b0(weakReference, strM, adSetS != null ? adSetS.getIsRewarded() : false);
        M();
        this.D = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Gz
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return AbstractC2920m1.e(this.f16959hKqkFVOX);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023 A[Catch: Exception -> 0x0037, TryCatch #0 {Exception -> 0x0037, blocks: (B:8:0x0017, B:10:0x001d, B:13:0x0028, B:12:0x0023), top: B:21:0x0017, outer: #1 }] */
    public static final void c(AbstractC2920m1 abstractC2920m1) {
        AdConfig.OmidConfig omidConfig;
        Sf sf = Rf.a;
        Context contextO = abstractC2920m1.o();
        AdConfig adConfig = abstractC2920m1.c;
        sf.getClass();
        try {
            if (!Omid.isActive()) {
                Omid.activate(contextO);
                return;
            }
            if (adConfig != null) {
                try {
                    AdConfig.ViewabilityConfig viewability = adConfig.getViewability();
                    if (viewability == null || (omidConfig = viewability.getOmidConfig()) == null) {
                        omidConfig = new AdConfig.OmidConfig();
                    }
                } catch (Exception e) {
                    InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                    AbstractC2619aa.a(new Q2(e));
                    return;
                }
            } else {
                omidConfig = new AdConfig.OmidConfig();
            }
            sf.b = Partner.createPartner(omidConfig.getPartnerKey(), sf.a());
        } catch (Exception e2) {
            InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
            AbstractC3109t9.a(e2);
        }
    }

    public static final Jo d(AbstractC2920m1 abstractC2920m1) {
        return new Jo(abstractC2920m1.i);
    }

    public final boolean A() {
        AdConfig.CacheConfig cacheConfig;
        C3239y9 c3239y9;
        boolean z = false;
        com.inmobi.media.ads.network.common.model.Ad adB = b(0);
        if (adB == null) {
            return false;
        }
        AdConfig adConfig = this.c;
        if (adConfig != null && (cacheConfig = adConfig.getCacheConfig(m())) != null) {
            z = ((adB.getExpiryTimestampInMillis() > (-1L) ? 1 : (adB.getExpiryTimestampInMillis() == (-1L) ? 0 : -1)) == 0 ? TimeUnit.SECONDS.toMillis(cacheConfig.getTimeToLive()) + adB.getInsertionTimestampInMillis() : adB.getExpiryTimestampInMillis()) - System.currentTimeMillis() < 0;
            if (z && (c3239y9 = this.i) != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y9.b("m1", "Top ad has expired, failing show of ad.");
            }
        }
        return z;
    }

    public final void B() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "initTelemetry " + this);
        }
        this.y.put("AdImpressionSuccessful", this.z);
    }

    public final boolean C() throws JSONException {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "isBlockingStateForLoadWithResponse getter " + this + " state=" + ((int) this.b));
        }
        if (!AbstractC2719e7.a()) {
            d();
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), true, (short) 2141);
            return true;
        }
        if (F()) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.b("m1", "Some of the dependency libraries for " + m() + " not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return true;
        }
        byte b = this.b;
        if (b == 1) {
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y11.b("m1", "load with reasponse called while loading");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING), false, (short) 2001);
            return true;
        }
        if (b != 7) {
            return false;
        }
        C3239y9 c3239y12 = this.i;
        if (c3239y12 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y12.b("m1", "ad active before load");
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2003);
        return true;
    }

    public void D() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "load  " + this);
        }
        C3075s1 c3075s1 = this.z;
        c3075s1.getClass();
        c3075s1.c = SystemClock.elapsedRealtime();
        a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Cz
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return AbstractC2920m1.a(this.f16650hKqkFVOX);
            }
        }, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Dz
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return AbstractC2920m1.a(this.f16747hKqkFVOX, (EnumC2822i6) obj);
            }
        });
    }

    public final void E() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "makeUnitActive " + this);
        }
        this.k = false;
    }

    public boolean F() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "missingPrerequisitesForAd " + this);
        }
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(CustomTabsClient.class).mo17399RSAaYb();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    public final Ze H() {
        boolean z;
        Integer num;
        Integer num2;
        Integer num3;
        AdConfig.RenderingConfig rendering;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "prepareAdRequest " + this);
        }
        Context contextO = o();
        C3115tf c3115tf = contextO != null ? new C3115tf(contextO, this.i) : null;
        String str = this.l.g;
        com.dev47apps.obsdroidcam.N.m18273ixm(str);
        this.l.getClass();
        C3178w0 c3178w0 = this.l;
        Map map = c3178w0.c;
        long j = c3178w0.a;
        String str2 = c3178w0.k;
        String strM = m();
        HashMap mapL = l();
        String str3 = this.l.d;
        AdConfig adConfig = this.c;
        if (adConfig != null && (rendering = adConfig.getRendering()) != null) {
            z = rendering.getEnablePubMuteControl() && AbstractC2757fj.f;
        }
        C2945n0 c2945n0 = new C2945n0(str, map, j, str2, strM, mapL, str3, z);
        Ac ac = this.w;
        int iIntValue = TimeoutConfigurations.DEFAULT_TIMEOUT;
        long jIntValue = (ac == null || (num3 = ac.d) == null) ? 15000 : num3.intValue();
        Ac ac2 = this.w;
        long jIntValue2 = (ac2 == null || (num2 = ac2.d) == null) ? 15000 : num2.intValue();
        Ac ac3 = this.w;
        if (ac3 != null && (num = ac3.d) != null) {
            iIntValue = num.intValue();
        }
        Ok ok = new Ok(jIntValue, jIntValue2, iIntValue);
        AdConfig adConfig2 = this.c;
        String url = adConfig2 != null ? adConfig2.getUrl() : null;
        AdConfig adConfig3 = this.c;
        com.dev47apps.obsdroidcam.N.m18273ixm(adConfig3);
        Zk zk = new Zk(adConfig3.getIncludeIds());
        C3063rf c3063rfA = c3115tf != null ? c3115tf.a() : null;
        C3239y9 c3239y10 = this.i;
        AdConfig adConfig4 = this.c;
        return new C2997p0(url, zk, c2945n0, ok, c3063rfA, c3239y10, adConfig4 != null ? adConfig4.getApplyGzipReq() : false).a();
    }

    public final void I() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "printPublisherTestId " + this);
        }
        Yk.b();
    }

    public void J() throws JSONException {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "resetContainersForNextAd " + this);
        }
        int size = this.h.size();
        int i = this.p;
        if (size <= i || this.h.get(i) == null) {
            return;
        }
        a(this.p, false);
    }

    public final void K() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.d("m1", "AdUnit " + this + " state - FAILED");
        }
        c((byte) 3);
        b((byte) 1);
    }

    public void L() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("activity", "monetizationContext");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "setMonetizationContext " + this);
        }
        C3178w0 c3178w0 = this.l;
        c3178w0.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("activity", "<set-?>");
        c3178w0.k = "activity";
    }

    public final void M() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
        toString();
        this.e = z();
        c((byte) 0);
        this.j = new Handler(Looper.getMainLooper());
        this.n = new Nk(this);
    }

    public final boolean N() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "shouldBlockLoadAd " + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(0);
        if (adB != null && 4 == this.b && !A()) {
            AbstractC2791h1 abstractC2791h1N = n();
            if (abstractC2791h1N != null) {
                C3239y9 c3239y10 = this.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y10.a("m1", "ad is ready - load success");
                }
                d(abstractC2791h1N);
            } else {
                c((short) 2188);
            }
            return true;
        }
        if (adB == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2131);
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y11.b("m1", "ad no longer available");
            }
            return true;
        }
        if (2 == this.b) {
            if (!A()) {
                return false;
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2133);
            C3239y9 c3239y12 = this.i;
            if (c3239y12 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y12.b("m1", "ad is expired");
            }
            return true;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2132);
        C3239y9 c3239y13 = this.i;
        if (c3239y13 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y13.b("m1", "ad no longer available. state - " + ((int) this.b));
        }
        return true;
    }

    public final void P() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitAdLoadCalled " + this);
        }
        HashMap map = new HashMap();
        c(map);
        c("AdLoadCalled", map);
    }

    public final void Q() {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitAdLoadSuccessfulEvent ADunit markuptype : " + t() + " " + this);
        }
        HashMap map = new HashMap();
        long j = this.z.c;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adP = p();
        if (adP == null || (impressionId = adP.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adP2 = p();
        if (adP2 != null && (metaInfo = adP2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        C3058ra c3058ra = this.v;
        if (c3058ra != null) {
            map.put("retryCount", Integer.valueOf(c3058ra.b));
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        c(map);
        c("AdLoadSuccessful", map);
    }

    public final void S() {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitAdShowSuccess " + this);
        }
        HashMap map = new HashMap();
        long j = this.z.f;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null && (metaInfo = adQ2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        c(map);
        c("AdShowSuccessful", map);
    }

    public final void T() {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitRenderSuccessEvent ADunit markuptype : " + t() + " " + this);
        }
        HashMap map = new HashMap();
        long j = this.z.g;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null && (metaInfo = adQ2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        C3058ra c3058ra = this.v;
        if (c3058ra != null) {
            map.put("retryCount", Integer.valueOf(c3058ra.b));
        }
        map.put("plType", Byte.valueOf(u()));
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        c(map);
        a(q(), map);
        c("RenderSuccess", map);
    }

    public final long U() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "timeSincePodShow " + this);
        }
        if (this.s) {
            return System.currentTimeMillis() - this.q;
        }
        return -1L;
    }

    public final void V() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.b("m1", "ad unloaded with current state - " + ((int) this.b));
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.d("m1", "AdUnit " + this + " state - UNLOADED");
        }
        c((byte) 8);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onRenderProcessGone didCrash=" + z + " state=" + ((int) this.b));
        }
        byte b = this.b;
        if (b == 0) {
            short s = z ? (short) 2214 : (short) 2213;
            K();
            gestureDetectorOnGestureListenerC3222xi.a(z, s);
            return;
        }
        if (b == 1) {
            short s2 = z ? (short) 2216 : (short) 2215;
            K();
            c(s2);
            AbstractC2791h1 abstractC2791h1N = n();
            if (abstractC2791h1N != null) {
                abstractC2791h1N.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (b == 3) {
            gestureDetectorOnGestureListenerC3222xi.a(z, z ? (short) 2226 : (short) 2225);
            return;
        }
        if (b == 2) {
            K();
            c(z ? (short) 2218 : (short) 2217);
            AbstractC2791h1 abstractC2791h1N2 = n();
            if (abstractC2791h1N2 != null) {
                abstractC2791h1N2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (b == 4 || b == 6 || b == 7 || b != 8) {
            return;
        }
        gestureDetectorOnGestureListenerC3222xi.a(z, z ? (short) 2240 : (short) 2241);
    }

    public final com.inmobi.media.ads.network.common.model.Ad b(int i) {
        Iterable iterableM24801fZsNJMl;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads2;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads3;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
        toString();
        AdSet adSetS = s();
        if (adSetS == null || (ads3 = adSetS.getAds()) == null || (iterableM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24808YbLdHgwGPDjtfZsN(ads3)) == null) {
            iterableM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        if (AbstractC2183aYbLdHgw.m25144lCixm(iterableM24801fZsNJMl, Integer.valueOf(i))) {
            AdSet adSetS2 = s();
            if (adSetS2 == null || (ads2 = adSetS2.getAds()) == null) {
                return null;
            }
            return ads2.get(i);
        }
        AdSet adSetS3 = s();
        if (adSetS3 == null || (ads = adSetS3.getAds()) == null) {
            return null;
        }
        return ads.peekFirst();
    }

    public final void e(AbstractC2791h1 abstractC2791h1) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "adUnitEventListener setter " + this);
        }
        WeakReference weakReference = new WeakReference(abstractC2791h1);
        this.f = weakReference;
        AdSet adSetS = s();
        C2635b0 c2635b0 = new C2635b0(weakReference, "int", adSetS != null ? adSetS.getIsRewarded() : false);
        this.u = c2635b0;
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3239y10, "logger");
            c2635b0.f = c3239y10;
        }
    }

    public final void f() throws JSONException {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "destroyAllContainer " + this);
        }
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            a(i, true);
        }
    }

    public final void g() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "doAdLoadWork " + this);
        }
        try {
            c((byte) 1);
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.d("m1", "AdUnit " + this + " state - LOADING");
            }
            I();
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
            if (((RootConfig) AbstractC2768g4.a.a(RootConfig.class)).getMonetizationDisabled()) {
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), (short) 2012);
                C3239y9 c3239y11 = this.i;
                if (c3239y11 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y11.b("m1", "Monetization is Disabled");
                    return;
                }
                return;
            }
            if (d((byte) 0)) {
                this.g.a(this.a, new C2817i1(this, null));
                C3239y9 c3239y12 = this.i;
                if (c3239y12 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y12.a("m1", "Fresh ad requested");
                }
            }
        } catch (Exception e) {
            C3239y9 c3239y13 = this.i;
            if (c3239y13 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y13.b("m1", "Load failed with unexpected error: " + e.getMessage());
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2000);
        }
    }

    public final void h() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "fireAdServedBeacon " + this);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiJ = j();
        if (gestureDetectorOnGestureListenerC3222xiJ == null) {
            return;
        }
        gestureDetectorOnGestureListenerC3222xiJ.t();
    }

    public abstract void i();

    @Override // com.inmobi.media.AbstractC3274zi
    public void i(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "RenderView visible, for index " + this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) + " " + this);
        }
    }

    public final GestureDetectorOnGestureListenerC3222xi j() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "adMarkupContainer getter " + this);
        }
        byte b = this.b;
        String strT = t();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strT, "html")) {
            if (b == 0 || 1 == b || 3 == b || 8 == b) {
                return null;
            }
            return r();
        }
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strT, "htmlUrl") || b == 0 || 1 == b || 3 == b || 8 == b) {
            return null;
        }
        return r();
    }

    public final AdMetaInfo k() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "adMetaInfo getter " + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(0);
        if (adB != null) {
            return new AdMetaInfo(adB.getCreativeId(), adB.getTransaction());
        }
        return null;
    }

    public HashMap l() {
        return new HashMap();
    }

    public abstract String m();

    public void m(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        Xh xh;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "Render view signaled ad ready, for index " + this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) + " " + this);
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.a("m1", "==== CHECKPOINT REACHED - LOAD SUCCESS ====");
        }
        C3239y9 c3239y11 = this.i;
        if (c3239y11 == null || (xh = c3239y11.a) == null) {
            return;
        }
        xh.a();
    }

    public final AbstractC2791h1 n() {
        C3239y9 c3239y9;
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.c("m1", "adUnitEventListener getter " + this);
        }
        AbstractC2791h1 abstractC2791h1 = (AbstractC2791h1) this.f.get();
        if (abstractC2791h1 == null && (c3239y9 = this.i) != null) {
            c3239y9.b("InMobi", "Listener was garbage collected. Unable to give callback");
        }
        return abstractC2791h1;
    }

    public final Context o() {
        WeakReference weakReference = this.d;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public final com.inmobi.media.ads.network.common.model.Ad p() {
        return this.s ? b(this.o) : b(0);
    }

    public final com.inmobi.media.ads.network.common.model.Ad q() {
        return this.s ? b(this.p) : b(0);
    }

    public abstract GestureDetectorOnGestureListenerC3222xi r();

    public final AdSet s() {
        List<AdSet> adSets;
        AdResponse adResponse = this.m;
        if (adResponse == null || (adSets = adResponse.getAdSets()) == null) {
            return null;
        }
        return (AdSet) AbstractC2183aYbLdHgw.m25150OXoBRS(adSets);
    }

    public final String t() {
        String markupType;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "markupType getter " + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(0);
        return (adB == null || (markupType = adB.getMarkupType()) == null) ? AppLovinMediationProvider.UNKNOWN : markupType;
    }

    public abstract byte u();

    public final String v() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "getPodAdContext " + this);
        }
        if (this.s) {
            return this.t;
        }
        return null;
    }

    public final JSONArray w() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "getRenderableAdIndexes " + this);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.r.iterator();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(next, "next(...)");
            jSONArray.put(((Number) next).intValue());
        }
        return jSONArray;
    }

    public final long x() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "getShowTimeStamp " + this);
        }
        if (this.s) {
            return this.q;
        }
        return -1L;
    }

    public final String y() {
        String telemetryMetadataBlob;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        AdSet adSetS = s();
        com.inmobi.media.ads.network.common.model.Ad ad = (adSetS == null || (ads = adSetS.getAds()) == null) ? null : (com.inmobi.media.ads.network.common.model.Ad) AbstractC2183aYbLdHgw.m25150OXoBRS(ads);
        return (ad == null || (telemetryMetadataBlob = ad.getTelemetryMetadataBlob()) == null) ? "" : telemetryMetadataBlob;
    }

    public final TimeoutConfigurations z() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "timeOutConfiguration getter " + this);
        }
        AdConfig adConfig = this.c;
        com.dev47apps.obsdroidcam.N.m18273ixm(adConfig);
        return adConfig.getTimeouts();
    }

    public void G() {
        MetaInfo metaInfo;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            String str = TmKfQlOa.VxJOQVWVsyV;
            String str2 = SnuEYR.xZtLTOA;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, str);
            c3239y9.c(str2, "onDidParseAfterFetch " + this);
        }
        if (this.l.j) {
            int crH = 0;
            com.inmobi.media.ads.network.common.model.Ad adB = b(0);
            if (adB != null && (metaInfo = adB.getMetaInfo()) != null) {
                crH = metaInfo.getCrH();
            }
            C0239Ib c0239IbB = b(this.l.i);
            C0239Ib c0239IbB2 = b(this.l.h);
            if (crH > 0 && c0239IbB != null) {
                C3178w0 c3178w0 = this.l;
                String str3 = c0239IbB.m17686ixm() + "x" + Math.min(((Number) c0239IbB.m17685RSAaYb()).intValue(), crH);
                c3178w0.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "<set-?>");
                c3178w0.i = str3;
            } else if (c0239IbB2 != null) {
                C3178w0 c3178w1 = this.l;
                String str4 = c0239IbB2.m17686ixm() + "x" + c0239IbB2.m17685RSAaYb();
                c3178w1.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "<set-?>");
                c3178w1.i = str4;
            }
        }
        c((byte) 2);
        Handler handler = this.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.xz
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC2920m1.c(this.f20320hKqkFVOX);
                }
            });
        }
    }

    public final void O() {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        com.inmobi.media.ads.network.common.model.Ad ad;
        int i;
        C3239y9 c3239y9 = this.i;
        String str = NIUmUeJA.msAnIgPmq;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            c3239y9.c(str, "startLoadingHTMLAd " + this);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = null;
        try {
            AdSet adSetS = s();
            com.inmobi.media.ads.network.common.model.Ad ad2 = (adSetS == null || (i = this.o) < 0 || i >= adSetS.getAds().size()) ? null : adSetS.getAds().get(this.o);
            d(this.o);
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                AdSet adSetS2 = s();
                c3239y10.a(str, "Loading ad with impressionId : " + ((adSetS2 == null || (ads = adSetS2.getAds()) == null || (ad = ads.get(this.o)) == null) ? null : ad.getImpressionId()));
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) this.h.get(this.o);
            if (ad2 != null) {
                Xg pubContent = ad2.getPubContent();
                if (pubContent instanceof C2669c8) {
                    C3239y9 c3239y11 = this.i;
                    if (c3239y11 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                        c3239y11.a(str, "Loading HTML content into WebView");
                    }
                    if (gestureDetectorOnGestureListenerC3222xi2 != null) {
                        gestureDetectorOnGestureListenerC3222xi2.i(((C2669c8) pubContent).a);
                    }
                } else if (pubContent instanceof C2695d8) {
                    String string = com.dev47apps.obsdroidcam.Pk.m18515XoBRSAaYbLdH(((C2695d8) pubContent).a).toString();
                    C3239y9 c3239y12 = this.i;
                    if (c3239y12 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                        c3239y12.a(str, "Loading HTML URL into WebView");
                    }
                    if (gestureDetectorOnGestureListenerC3222xi2 != null) {
                        gestureDetectorOnGestureListenerC3222xi2.a(string, this.c.getRendering().getEnableHtmlUrlPrefetch());
                    }
                }
            }
            if (gestureDetectorOnGestureListenerC3222xi2 == null || !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(t(), "htmlUrl")) {
                return;
            }
            k(gestureDetectorOnGestureListenerC3222xi2);
        } catch (Exception e) {
            C3239y9 c3239y13 = this.i;
            if (c3239y13 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                c3239y13.a(str, "Loading ad markup into container encountered an unexpected error: " + e.getMessage());
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
            int i2 = this.o;
            if (i2 >= 0 && i2 < this.h.size()) {
                gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) this.h.get(this.o);
            }
            a(gestureDetectorOnGestureListenerC3222xi, (short) 2135, e((short) 2135));
        }
    }

    public final void R() {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitAdShowCalled " + this);
        }
        C3075s1 c3075s1 = this.z;
        c3075s1.getClass();
        c3075s1.f = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        long j = this.z.i;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null && (metaInfo = adQ2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put(IlwauBJaofeFM.mGQyR, Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        c(map);
        c("AdShowCalled", map);
    }

    public final int l(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "getCurrentRenderingPodAdIndex " + this);
        }
        if (!this.s) {
            return -1;
        }
        int iIndexOf = this.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.c("m1", "getCurrentRenderingPodAdIndex " + iIndexOf);
        }
        return iIndexOf;
    }

    public void o(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onAdUnloadedAfterShowSuccess");
        }
        gestureDetectorOnGestureListenerC3222xi.n();
        b((byte) 4);
    }

    public final void d(int i) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "initializeHtmlAdContainer " + this);
        }
        Context contextO = o();
        if (contextO == null) {
            return;
        }
        try {
            if (this.h.get(i) != null && ((gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) this.h.get(i)) == null || !gestureDetectorOnGestureListenerC3222xi.N.get())) {
                return;
            }
            com.inmobi.media.ads.network.common.model.Ad adB = b(i);
            C2971o0 c2971o0A = a(i);
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = ((Jo) this.B.getValue()).a(new Yi("adUnit-" + i, "default"), contextO, (short) 0, c2971o0A, this.c);
            a(gestureDetectorOnGestureListenerC3222xiA, c2971o0A.p);
            this.h.set(i, gestureDetectorOnGestureListenerC3222xiA);
            gestureDetectorOnGestureListenerC3222xiA.a(this);
            gestureDetectorOnGestureListenerC3222xiA.a(adB);
        } catch (Exception e) {
            a((GestureDetectorOnGestureListenerC3222xi) this.h.get(this.o), (short) 2136, e((short) 2136));
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.a("m1", "Exception while initializing WebView", e);
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    public static String p(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        InterfaceC0912m0 interfaceC0912m0 = gestureDetectorOnGestureListenerC3222xi.z;
        return e((interfaceC0912m0 == null || !interfaceC0912m0.mo20345ixm()) ? (short) 3103 : (short) 3102);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void h(final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "onRenderViewSignaledAdReady " + this);
        }
        if (!this.k && o() != null) {
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.yz
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2920m1.a(this.f20384hKqkFVOX, gestureDetectorOnGestureListenerC3222xi);
                    }
                });
                return;
            } else {
                c((short) 2187);
                return;
            }
        }
        c((short) 2186);
    }

    public final void k(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        int iIndexOf = this.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "fireLoadAdTokenUrlSuccessful : " + iIndexOf + " " + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(iIndexOf);
        if (adB != null) {
            for (String str : Ti.a(adB, "load_ad_token_url")) {
                E3 e3 = E3.a;
                C3239y9 c3239y10 = this.i;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
                E3.a(str, true, c3239y10);
            }
        }
    }

    public void n(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        int iL;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onAdUnloadedAfterLoadSuccess");
        }
        if (this.s && (iL = l(gestureDetectorOnGestureListenerC3222xi)) > this.p) {
            this.r.remove(Integer.valueOf(iL));
        } else {
            V();
        }
    }

    public final void b(AbstractC2791h1 abstractC2791h1) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "onAdShowFailed " + this);
        }
        d((short) 85);
        abstractC2791h1.b();
    }

    public static C0239Ib b(String str) {
        List listM18514hKqkFVO;
        if (str != null && (listM18514hKqkFVO = com.dev47apps.obsdroidcam.Pk.m18514hKqkFVO(str, new String[]{SnuEYR.hcxk}, false, 2, 2, null)) != null) {
            String str2 = (String) AbstractC2183aYbLdHgw.m25148xb13f1487(listM18514hKqkFVO, 0);
            Integer numM18046zyhKqkFVOX = str2 != null ? com.dev47apps.obsdroidcam.Lk.m18046zyhKqkFVOX(str2) : null;
            String str3 = (String) AbstractC2183aYbLdHgw.m25148xb13f1487(listM18514hKqkFVO, 1);
            Integer numM18046zyhKqkFVOX2 = str3 != null ? com.dev47apps.obsdroidcam.Lk.m18046zyhKqkFVOX(str3) : null;
            if (numM18046zyhKqkFVOX != null && numM18046zyhKqkFVOX2 != null) {
                return AbstractC1393wn.m21734zyhKqkFVOX(numM18046zyhKqkFVOX, numM18046zyhKqkFVOX2);
            }
        }
        return null;
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void j(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        byte b = this.b;
        if (b == 2) {
            V();
            b((byte) 1);
            AbstractC2791h1 abstractC2791h1N = n();
            InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
            if (abstractC2791h1N != null) {
                abstractC2791h1N.a(this, inMobiAdRequestStatus);
            } else {
                C3239y9 c3239y9 = this.i;
                if (c3239y9 != null) {
                    c3239y9.a();
                }
            }
            c((short) 2238);
            gestureDetectorOnGestureListenerC3222xi.b();
            return;
        }
        if (b == 4) {
            n(gestureDetectorOnGestureListenerC3222xi);
            gestureDetectorOnGestureListenerC3222xi.b();
            b((byte) 4);
        } else {
            if (b != 6 && b != 7) {
                C3239y9 c3239y10 = this.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y10.b("m1", "onUnloadCalled - invalid state - " + ((int) this.b));
                    return;
                }
                return;
            }
            o(gestureDetectorOnGestureListenerC3222xi);
        }
    }

    public final void e() throws JSONException {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "clearAdPods " + this);
        }
        if (this.s) {
            f();
            this.h.clear();
            this.o = 0;
            this.p = 0;
            this.r.clear();
        }
    }

    public final void b(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "requestStatus");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "onAdFetchFailed " + this);
        }
        if (!this.k && o() != null && this.b != 3) {
            a(inMobiAdRequestStatus, s);
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.b("m1", "callback ignored - isDestroyed - " + this.k + " context - " + o() + " state- " + ((int) this.b));
        }
    }

    public final void c(byte b) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.d("m1", "STATE UPDATE: from " + ((int) this.b) + " to " + ((int) b));
        }
        this.b = b;
    }

    public final boolean c(int i) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", RUOsaeAVubb.gnqumc);
            c3239y9.c("m1", "getAllowAutoRedirectionForIndex " + this + " index - " + i);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(i);
        return adB != null && adB.getAllowAutoRedirection();
    }

    public final void c(AbstractC2791h1 abstractC2791h1) {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2791h1, "listener");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onFetchSuccess " + this);
        }
        HashMap map = new HashMap();
        c(map);
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adP = p();
        if (adP == null || (impressionId = adP.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        long j = this.z.h;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("metadataBlob", y());
        C3058ra c3058ra = this.v;
        if (c3058ra != null) {
            map.put("retryCount", Integer.valueOf(c3058ra.b));
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        com.inmobi.media.ads.network.common.model.Ad adP2 = p();
        if (adP2 != null && (metaInfo = adP2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        c("ParseSuccess", map);
        AdMetaInfo adMetaInfoK = k();
        if (adMetaInfoK == null) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.b("m1", "ad meta info null. fail");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2106);
            return;
        }
        C3239y9 c3239y11 = this.i;
        if (c3239y11 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y11.a("m1", "callback - onAdFetchSuccess");
        }
        abstractC2791h1.b(adMetaInfoK);
    }

    public final void e(int i) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "resetCurrentRenderingIndex " + this);
        }
        this.p = i;
    }

    public static final void a(AbstractC2920m1 abstractC2920m1, W w) {
        abstractC2920m1.getClass();
        if (w instanceof C3111tb) {
            C3075s1 c3075s1 = abstractC2920m1.z;
            c3075s1.getClass();
            c3075s1.d = SystemClock.elapsedRealtime();
            return;
        }
        if (w instanceof Yf) {
            C3075s1 c3075s2 = abstractC2920m1.z;
            c3075s2.getClass();
            c3075s2.h = SystemClock.elapsedRealtime();
        } else {
            if (w instanceof C2886kj) {
                Map map = ((C2886kj) w).a;
                Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("latency", Long.valueOf(SystemClock.elapsedRealtime() - abstractC2920m1.z.d)), AbstractC1393wn.m21734zyhKqkFVOX("networkType", F5.g()), AbstractC1393wn.m21734zyhKqkFVOX("plId", Long.valueOf(abstractC2920m1.l.a)));
                mapM19178lCixm.putAll(map);
                String str = abstractC2920m1.l.f;
                if (str != null) {
                    mapM19178lCixm.put("plType", str);
                }
                String str2 = abstractC2920m1.l.e;
                if (str2 != null) {
                    mapM19178lCixm.put("adType", str2);
                }
                abstractC2920m1.b("ServerFill", mapM19178lCixm);
                return;
            }
            throw new C0572ea();
        }
    }

    public static String e(short s) {
        return "SDK_" + ((int) s);
    }

    public final void b(InMobiAdRequestStatus inMobiAdRequestStatus, boolean z, short s) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "requestStatus");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.b("m1", "handleAdLoadFailure " + this + QoFXof.YJJesmUTBzIy + ((int) s));
        }
        if (this.b == 1 && z) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.b("m1", "load failed - " + ((int) s));
            }
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y11.d("m1", "AdUnit " + this + " state - FAILED");
            }
            c((byte) 3);
            b((byte) 1);
        }
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.a(this, inMobiAdRequestStatus);
        } else {
            C3239y9 c3239y12 = this.i;
            if (c3239y12 != null) {
                c3239y12.a();
            }
        }
        if (s != 0) {
            c(s);
        }
    }

    public static final Oo e(AbstractC2920m1 abstractC2920m1) {
        com.inmobi.media.ads.network.common.model.Ad adB = abstractC2920m1.b(0);
        if (adB == null || abstractC2920m1.A()) {
            adB = null;
        }
        C3239y9 c3239y9 = abstractC2920m1.i;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
        return new Oo(adB, c3239y9);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void g(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "RenderView completed loading ad content, for index " + this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) + " " + this);
        }
    }

    public final void d(AbstractC2791h1 abstractC2791h1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2791h1, "listener");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "onLoadSuccess " + this);
        }
        AdMetaInfo adMetaInfoK = k();
        if (adMetaInfoK == null) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.b("m1", "load success - ad unit null");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2107);
            return;
        }
        b((byte) 1);
        C3239y9 c3239y11 = this.i;
        if (c3239y11 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y11.a("m1", "callback - onAdLoadSucceeded");
        }
        abstractC2791h1.c(adMetaInfoK);
    }

    public static final void b(AbstractC2920m1 abstractC2920m1) {
        if (6 == abstractC2920m1.b) {
            abstractC2920m1.a((short) 2158);
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void b(HashMap map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "rewards");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onAdRewardActionCompleted " + this);
        }
        if (this.k || o() == null) {
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.a("m1", "Ad reward action completed. Params:" + map);
        }
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.b(map);
        }
    }

    public void d() throws JSONException {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "clear " + this);
        }
        if (this.k) {
            return;
        }
        this.k = true;
        Handler handler = this.j;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        e();
        C3058ra c3058ra = this.v;
        if (c3058ra != null) {
            c3058ra.b = 0;
        }
        J();
        c((byte) 0);
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.d("m1", "AdUnit " + this + " state - CREATED");
        }
        Ka ka = this.g;
        String str = this.a;
        ka.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
        try {
            List list = (List) ka.c.get(str);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX((InterfaceC0912m0) it.next(), null, 1, null);
                }
            }
            List list2 = (List) ka.c.remove(str);
            if (list2 != null) {
                list2.clear();
            }
        } catch (Exception unused) {
        }
        this.m = null;
        this.s = false;
    }

    public final void b(short s) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitAdLoadDroppedAtSDK " + this);
        }
        HashMap map = new HashMap();
        map.put("errorCode", Short.valueOf(s));
        c(map);
        c("AdLoadDroppedAtSDK", map);
    }

    public final void b(Map map) {
        MetaInfo metaInfo;
        String creativeType;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.z.d));
        map.put("networkType", F5.g());
        map.put("plId", Long.valueOf(this.l.a));
        AdSet adSetS = s();
        map.put("isRewarded", Boolean.valueOf(adSetS != null ? adSetS.getIsRewarded() : false));
        String str = this.l.e;
        if (str != null) {
            map.put("adType", str);
        }
        String str2 = this.l.f;
        if (str2 != null) {
            map.put("plType", str2);
        }
        C3058ra c3058ra = this.v;
        if (c3058ra != null) {
            map.put("retryCount", Integer.valueOf(c3058ra.b));
        }
        com.inmobi.media.ads.network.common.model.Ad adP = p();
        if (adP != null && (metaInfo = adP.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        a(p(), map);
        b("ServerError", map);
    }

    public final void c(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "podAdContext");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "setPodAdContext " + this);
        }
        if (this.s) {
            this.t = str;
        }
    }

    public final void a(Context context, C3178w0 c3178w0, AbstractC2682cl abstractC2682cl) {
        C3178w0 c3178w1;
        String str;
        String str2;
        C3239y9 c3239y9;
        C3239y9 c3239y10;
        C3239y9 c3239y11;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3178w0, "adPlacement");
        String str3 = wOsbJFEvz.miIhwdIiDMK;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
        toString();
        a(context);
        this.f = new WeakReference(abstractC2682cl);
        Nb nb = AbstractC2627ai.a;
        AbstractC2627ai.a(abstractC2682cl, this.i);
        WeakReference weakReference = this.f;
        String strM = m();
        AdSet adSetS = s();
        this.u = new C2635b0(weakReference, strM, adSetS != null ? adSetS.getIsRewarded() : false);
        this.l = c3178w0;
        B();
        C3239y9 c3239y12 = this.i;
        if (c3239y12 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            c3239y12.c(str3, "initInternetAvailabilityAdRetry");
        }
        if (this.c == null && (c3239y11 = this.i) != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            c3239y11.c(str3, "adConfig is null");
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (this.l.f == null && (c3239y10 = this.i) != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            c3239y10.c(str3, "placement.placementType is null");
            com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (this.l.e == null && (c3239y9 = this.i) != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
            c3239y9.c(str3, "placement.adType is null");
            com.dev47apps.obsdroidcam.Ho ho3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AdConfig adConfig = this.c;
        if (adConfig != null && (str = (c3178w1 = this.l).f) != null && (str2 = c3178w1.e) != null) {
            Ac acA = AbstractC3268zc.a(adConfig.getTimeouts().a0(), str, str2, AbstractC2783gj.b);
            this.v = new C3058ra(acA);
            this.w = acA;
        }
        if (R5.h != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
        } else {
            R5.h = Float.valueOf(new TextView(context).getTextSize());
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("R5", "TAG");
        }
        M();
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void c() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onAdScreenDisplayFailed " + this);
        }
        if (this.k || o() == null) {
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.b("m1", "Ad failed to display");
        }
        Handler handler = this.j;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Ez
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC2920m1.b(this.f16816hKqkFVOX);
                }
            });
        }
    }

    public final void c(HashMap map) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "constructTelemetryPayload " + this);
        }
        map.put("adType", m());
        map.put("networkType", F5.g());
        map.put("plId", Long.valueOf(this.l.a));
        String str = this.l.f;
        if (str != null) {
            map.put("plType", str);
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void d(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        if (this.C) {
            return;
        }
        this.C = true;
        Hi hi = gestureDetectorOnGestureListenerC3222xi.e0;
        if (hi != null) {
            Map mapA = hi.a();
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("AttachedToWindow", mapA, EnumC3276zk.SDK);
        }
    }

    public final void d(short s) {
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitAdShowFailed " + this);
        }
        HashMap map = new HashMap();
        long j = this.z.f;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adQ = q();
        if (adQ == null || (impressionId = adQ.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adQ2 = q();
        if (adQ2 != null && (metaInfo = adQ2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        c(map);
        a(q(), map);
        c("AdShowFailed", map);
    }

    public final void c(short s) {
        long j;
        long jElapsedRealtime;
        String impressionId;
        MetaInfo metaInfo;
        String creativeType;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitAdLoadFailedEvent " + this);
        }
        HashMap map = new HashMap();
        if (s == 2138 || s == 2109) {
            j = this.z.e;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else if (s == 2139) {
            j = this.z.g;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = Hl.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            j = this.z.c;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM3 = Hl.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        map.put("latency", Long.valueOf(jElapsedRealtime - j));
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", t());
        com.inmobi.media.ads.network.common.model.Ad adP = p();
        if (adP == null || (impressionId = adP.getImpressionId()) == null) {
            impressionId = "";
        }
        map.put("impressionId", impressionId);
        com.inmobi.media.ads.network.common.model.Ad adP2 = p();
        if (adP2 != null && (metaInfo = adP2.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
            map.put("creativeType", creativeType);
        }
        C3058ra c3058ra = this.v;
        if (c3058ra != null) {
            map.put("retryCount", Integer.valueOf(c3058ra.b));
        }
        AdSet adSetS = s();
        if (adSetS != null) {
            map.put("isRewarded", Boolean.valueOf(adSetS.getIsRewarded()));
        }
        if (y().length() > 0) {
            map.put("metadataBlob", y());
        }
        c(map);
        a(p(), map);
        c("AdLoadFailed", map);
    }

    public final void b(String str, Map map) {
        com.inmobi.media.ads.network.common.model.Ad adP;
        MetaInfo metaInfo;
        String creativeType;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onTelemetryEvent " + this + " adState=" + ((int) this.b));
        }
        if (this.b != 3) {
            a(str, map);
            if ((com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "ServerFill") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "ServerError")) && (adP = p()) != null && (metaInfo = adP.getMetaInfo()) != null && (creativeType = metaInfo.getCreativeType()) != null) {
                map.put("creativeType", creativeType);
            }
            c(str, map);
        }
    }

    public final void b(com.inmobi.media.ads.network.common.model.Ad ad) {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "updateAd " + this);
        }
        AdSet adSetS = s();
        if (adSetS == null || (ads = adSetS.getAds()) == null) {
            return;
        }
        ads.set(0, ad);
    }

    public final void b(byte b) {
        Nk nk;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "cancelTimer " + this);
        }
        if (b == 1 && (nk = this.n) != null) {
            nk.a((byte) 2);
        }
        Nk nk2 = this.n;
        if (nk2 != null) {
            nk2.a(b);
        }
    }

    public final void b(int i, boolean z) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "fireAdPodShowResult " + this);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.h;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(copyOnWriteArrayList, "list");
        if (i < 0 || i >= copyOnWriteArrayList.size() || (gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) this.h.get(i)) == null) {
            return;
        }
        gestureDetectorOnGestureListenerC3222xi.b(z);
    }

    public final void a(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "setContext " + this);
        }
        this.d = new WeakReference(context);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x030a  */
    /* JADX WARN: Code duplicated, block: B:134:0x030d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0315  */
    /* JADX WARN: Code duplicated, block: B:138:0x0318  */
    /* JADX WARN: Code duplicated, block: B:141:0x031e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0323  */
    /* JADX WARN: Code duplicated, block: B:151:0x033b  */
    /* JADX WARN: Code duplicated, block: B:158:0x034d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0355  */
    /* JADX WARN: Code duplicated, block: B:162:0x035c  */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [int] */
    /* JADX WARN: Type inference failed for: r37v2 */
    public final C2971o0 a(int i) {
        String str;
        String str2;
        String markupType;
        int i2;
        String openMode;
        boolean z;
        String impressionId;
        String str3;
        String telemetryMetadataBlob;
        String str4;
        C3058ra c3058ra;
        ?? r37;
        com.inmobi.media.ads.network.common.model.Ad adP;
        String str5;
        com.inmobi.media.ads.network.common.model.Ad adP2;
        String str6;
        AdSet adSetS;
        boolean isRewarded;
        String creativeId;
        MetaInfo metaInfo;
        String creativeType;
        List<LandingPageParam> landingPageParams;
        List<LandingPageParam> landingPageParams2;
        LandingPageParam landingPageParam;
        AdConfig.ViewabilityConfig viewability;
        AdConfig.OmidConfig omidConfig;
        MetaInfo metaInfo2;
        com.inmobi.media.ads.network.common.model.Ad adB = b(i);
        String str7 = "audio";
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.l.e, "banner") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.l.e, "audio")) {
            C3178w0 c3178w0 = this.l;
            if (c3178w0.j && c3178w0.i.length() > 0) {
                str = this.l.i;
            } else {
                str = this.l.h;
            }
            str2 = str;
        } else {
            str2 = null;
        }
        if (adB == null || (markupType = adB.getMarkupType()) == null) {
            markupType = "html";
        }
        String str8 = markupType;
        String str9 = this.l.e;
        boolean zA = a(adB);
        long j = this.l.a;
        boolean zC = c(i);
        String str10 = this.l.m;
        String creativeType2 = (adB == null || (metaInfo2 = adB.getMetaInfo()) == null) ? null : metaInfo2.getCreativeType();
        AdMetaInfo adMetaInfoK = k();
        String creativeID = adMetaInfoK != null ? adMetaInfoK.getCreativeID() : null;
        boolean z2 = this.l.l;
        String str11 = creativeType2;
        LinkedHashMap linkedHashMap = this.y;
        WatermarkData watermarkData = this.A;
        AdQualityControl adQualityControl = adB != null ? adB.getAdQualityControl() : null;
        byte bU = u();
        com.dev47apps.obsdroidcam.N.m18273ixm(adB);
        AdConfig adConfig = this.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adB, "ad");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        MetaInfo metaInfo3 = adB.getMetaInfo();
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((adConfig == null || (viewability = adConfig.getViewability()) == null || (omidConfig = viewability.getOmidConfig()) == null) ? null : Boolean.valueOf(omidConfig.isOmidEnabled()), Boolean.TRUE)) {
            i2 = 0;
        } else if ((metaInfo3 != null ? metaInfo3.getOmsdkInfo() : null) != null) {
            OmSdkInfo omsdkInfo = metaInfo3.getOmsdkInfo();
            if (omsdkInfo.getOmidEnabled()) {
                i2 = 0;
                Vk vk = new Vk((byte) 3);
                boolean isolateVerificationScripts = omsdkInfo.getIsolateVerificationScripts();
                String customReferenceData = omsdkInfo.getCustomReferenceData();
                HashMap<String, String> macros = omsdkInfo.getMacros();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(macros, "obj");
                JSONObject jSONObjectA = AbstractC3240ya.a(macros, macros.getClass());
                byte impressionType = omsdkInfo.getImpressionType();
                String creativeType3 = metaInfo3.getCreativeType();
                int iHashCode = creativeType3.hashCode();
                if (iHashCode != 93166550) {
                    if (iHashCode == 112202875) {
                        str7 = "video";
                        if (!creativeType3.equals("video")) {
                            str7 = AppLovinMediationProvider.UNKNOWN;
                        }
                    } else if (iHashCode != 1425678798) {
                        str7 = AppLovinMediationProvider.UNKNOWN;
                    } else {
                        str7 = "nonvideo";
                        if (!creativeType3.equals("nonvideo")) {
                            str7 = AppLovinMediationProvider.UNKNOWN;
                        }
                    }
                } else if (!creativeType3.equals("audio")) {
                    str7 = AppLovinMediationProvider.UNKNOWN;
                }
                HashMap map = new HashMap();
                if (jSONObjectA != null) {
                    for (Iterator<String> itKeys = jSONObjectA.keys(); itKeys.hasNext(); itKeys = itKeys) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectA.optString(next));
                    }
                }
                HashMap mapM19185qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.V4.m19185qkFVOXoBRSAaY(AbstractC1393wn.m21734zyhKqkFVOX("creativeType", str7), AbstractC1393wn.m21734zyhKqkFVOX("customReferenceData", customReferenceData), AbstractC1393wn.m21734zyhKqkFVOX("impressionType", Byte.valueOf(impressionType)), AbstractC1393wn.m21734zyhKqkFVOX("macros", map), AbstractC1393wn.m21734zyhKqkFVOX("isolateVerificationScripts", Boolean.valueOf(isolateVerificationScripts)));
                if (!AbstractC0361Ya.m19411zyhKqkFVOX(mapM19185qkFVOXoBRSAaY)) {
                    mapM19185qkFVOXoBRSAaY = null;
                }
                if (mapM19185qkFVOXoBRSAaY == null) {
                    mapM19185qkFVOXoBRSAaY = new HashMap();
                }
                vk.b = mapM19185qkFVOXoBRSAaY;
                linkedHashSet.add(vk);
            } else {
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        for (Viewability viewability2 : adB.getViewability()) {
            if (viewability2.getInmobi() != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int iA = Wk.a(viewability2.getInmobi().getTime());
                if (iA != -1) {
                    linkedHashMap2.put("time", Integer.valueOf(iA));
                }
                int iA2 = Wk.a(viewability2.getInmobi().getView());
                if (iA2 != -1) {
                    linkedHashMap2.put("view", Integer.valueOf(iA2));
                }
                int iA3 = Wk.a(viewability2.getInmobi().getPixel());
                if (iA3 != -1) {
                    linkedHashMap2.put("pixel", Integer.valueOf(iA3));
                }
                byte type = viewability2.getInmobi().getType();
                linkedHashMap2.put("type", Integer.valueOf(type));
                if (type == 2) {
                    if (viewability2.getInmobi().getFrame().length == 4) {
                        linkedHashMap2.put("frame", viewability2.getInmobi().getFrame());
                    } else {
                        linkedHashMap2.put("frame", new JSONArray("[0,0,0,0]"));
                    }
                }
                Vk vk2 = new Vk((byte) 2);
                vk2.b = linkedHashMap2;
                linkedHashSet.add(vk2);
                break;
            }
        }
        com.inmobi.media.ads.network.common.model.Ad adB2 = b(i);
        String impressionId2 = adB2 != null ? adB2.getImpressionId() : null;
        MetaInfo metaInfo4 = adB.getMetaInfo();
        if (metaInfo4 == null || (landingPageParams2 = metaInfo4.getLandingPageParams()) == null || (landingPageParam = (LandingPageParam) AbstractC2183aYbLdHgw.m25148xb13f1487(landingPageParams2, i2)) == null || (openMode = landingPageParam.getOpenMode()) == null) {
            openMode = "DEFAULT";
        }
        String str12 = openMode;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
        Gi gi = new Gi(((TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class)).getMaxTemplateEvents());
        MetaInfo metaInfo5 = adB.getMetaInfo();
        if (metaInfo5 != null && (landingPageParams = metaInfo5.getLandingPageParams()) != null) {
            z = false;
            LandingPageParam landingPageParam2 = (LandingPageParam) AbstractC2183aYbLdHgw.m25148xb13f1487(landingPageParams, 0);
            if (landingPageParam2 == null || (inlineParams = landingPageParam2.getAParams()) == null) {
            }
            inlineParams.setTargetBundleId(adB.getBidBundle());
            inlineParams.setPingMode(this.c.getInlineInstaller().getEffectivePingMode());
            C3178w0 c3178w1 = this.l;
            String strT = t();
            impressionId = adB.getImpressionId();
            if (impressionId == null) {
                str3 = "";
            } else {
                str3 = impressionId;
            }
            telemetryMetadataBlob = adB.getTelemetryMetadataBlob();
            if (telemetryMetadataBlob == null) {
                str4 = "";
            } else {
                str4 = telemetryMetadataBlob;
            }
            c3058ra = this.v;
            if (c3058ra != null) {
                r37 = c3058ra.b;
            } else {
                r37 = z;
            }
            adP = p();
            if (adP != null || (metaInfo = adP.getMetaInfo()) == null || (creativeType = metaInfo.getCreativeType()) == null) {
                str5 = "";
            } else {
                str5 = creativeType;
            }
            adP2 = p();
            if (adP2 != null || (creativeId = adP2.getCreativeId()) == null) {
                str6 = "";
            } else {
                str6 = creativeId;
            }
            adSetS = s();
            if (adSetS != null) {
                isRewarded = adSetS.getIsRewarded();
            } else {
                isRewarded = z;
            }
            return new C2971o0(str9, zA, j, zC, creativeID, str11, str8, str2, this, str10, linkedHashMap, Boolean.valueOf(z2), watermarkData, adQualityControl, bU, linkedHashSet, impressionId2, str12, new Bi(c3178w1, strT, str3, str4, r37, str5, str6, isRewarded, i, this.z.j, gi, "default", inlineParams), this.i);
        }
        z = false;
        InlineParams inlineParams = new InlineParams(null, null, 0, 7, null);
        inlineParams.setTargetBundleId(adB.getBidBundle());
        inlineParams.setPingMode(this.c.getInlineInstaller().getEffectivePingMode());
        C3178w0 c3178w2 = this.l;
        String strT2 = t();
        impressionId = adB.getImpressionId();
        if (impressionId == null) {
            str3 = "";
        } else {
            str3 = impressionId;
        }
        telemetryMetadataBlob = adB.getTelemetryMetadataBlob();
        if (telemetryMetadataBlob == null) {
            str4 = "";
        } else {
            str4 = telemetryMetadataBlob;
        }
        c3058ra = this.v;
        if (c3058ra != null) {
            r37 = c3058ra.b;
        } else {
            r37 = z;
        }
        adP = p();
        if (adP != null) {
            str5 = "";
        } else {
            str5 = "";
        }
        adP2 = p();
        if (adP2 != null) {
            str6 = "";
        } else {
            str6 = "";
        }
        adSetS = s();
        if (adSetS != null) {
            isRewarded = adSetS.getIsRewarded();
        } else {
            isRewarded = z;
        }
        return new C2971o0(str9, zA, j, zC, creativeID, str11, str8, str2, this, str10, linkedHashMap, Boolean.valueOf(z2), watermarkData, adQualityControl, bU, linkedHashSet, impressionId2, str12, new Bi(c3178w2, strT2, str3, str4, r37, str5, str6, isRewarded, i, this.z.j, gi, "default", inlineParams), this.i);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    public final boolean d(byte b) {
        int iB0;
        Integer num;
        long j;
        Integer num2;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "startTimer " + this);
        }
        if (b == 0) {
            Ac ac = this.w;
            if (ac == null || (num2 = ac.d) == null) {
                j = 15000;
            } else {
                iB0 = num2.intValue();
                j = iB0;
            }
        } else if (b == 1) {
            Ac ac2 = this.w;
            if (ac2 != null) {
                iB0 = ac2.c;
                j = iB0;
            } else {
                j = 15000;
            }
        } else {
            if (b == 2) {
                Ac ac3 = this.w;
                if (ac3 == null || (num = ac3.e) == null) {
                    j = 15000;
                } else {
                    iB0 = num.intValue();
                }
            } else if (b == 4) {
                TimeoutConfigurations timeoutConfigurations = this.e;
                com.dev47apps.obsdroidcam.N.m18273ixm(timeoutConfigurations);
                iB0 = timeoutConfigurations.b0();
            } else {
                C3239y9 c3239y10 = this.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y10.b("m1", "Invalid value for timeOutScenario passed!. Please pass a valid value");
                }
                return false;
            }
            j = iB0;
        }
        Nk nk = this.n;
        return nk != null && nk.a(b, j);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void b(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        MetaInfo metaInfo;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "fireClickTracker " + this);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.inmobi.media.ads.network.common.model.Ad adB = b(this.h.indexOf(gestureDetectorOnGestureListenerC3222xi));
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((adB == null || (metaInfo = adB.getMetaInfo()) == null) ? null : metaInfo.getCreativeType(), "video") || adB == null) {
            return;
        }
        for (String str : Ti.a(adB, "click")) {
            E3 e3 = E3.a;
            C3239y9 c3239y10 = this.i;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
            E3.a(str, true, c3239y10);
        }
    }

    public final void b(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "errorCode");
        int iIndexOf = this.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.b("m1", "fireLoadAdTokenUrlFailed : " + iIndexOf + " " + this + " errorCode: " + str);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(iIndexOf);
        if (adB != null) {
            List<String> listA = Ti.a(adB, "load_ad_token_url_failure");
            boolean zContains = this.c.getDisableAppendingKeysForBeacons().contains("load_ad_token_url_failure");
            for (String string : listA) {
                if (!zContains) {
                    Uri uri = Uri.parse(string);
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri, "Uri.parse(this)");
                    string = uri.buildUpon().appendQueryParameter("error", str).build().toString();
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                }
                E3 e3 = E3.a;
                C3239y9 c3239y10 = this.i;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "url");
                E3.a(string, true, c3239y10);
            }
        }
    }

    public final void c(String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "kv");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "submitTelemetryEvent " + this);
        }
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b(str, map, EnumC3276zk.SDK);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void c(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        MetaInfo metaInfo;
        String str = hMPwF.xxn;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, str);
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "fireImpressionTracker " + this);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, str);
        com.inmobi.media.ads.network.common.model.Ad adB = b(this.h.indexOf(gestureDetectorOnGestureListenerC3222xi));
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((adB == null || (metaInfo = adB.getMetaInfo()) == null) ? null : metaInfo.getCreativeType(), "video") || adB == null) {
            return;
        }
        for (String str2 : Ti.a(adB, "impression")) {
            Fk telemetryOnAdImpression = gestureDetectorOnGestureListenerC3222xi.getTelemetryOnAdImpression();
            telemetryOnAdImpression.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("adResponseTracker", "<set-?>");
            telemetryOnAdImpression.f = "adResponseTracker";
            E3 e3 = E3.a;
            C2609a0 c2609a0 = new C2609a0(this.u, telemetryOnAdImpression);
            C3239y9 c3239y10 = this.i;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
            Ug.a(Rg.HIGHEST, new C3181w3(str2, c3239y10, c2609a0, null));
        }
    }

    public final boolean a(com.inmobi.media.ads.network.common.model.Ad ad) {
        Short sh;
        C0239Ib c0239Ib;
        P0 features;
        boolean enableImmersive = this.c.getRendering().getEnableImmersive();
        boolean z = R5.i;
        boolean zA = (ad == null || (features = ad.getFeatures()) == null) ? false : features.a(false);
        boolean z2 = enableImmersive && z && zA;
        if (!z2) {
            StringBuilder sb = new StringBuilder("Immersive not supported on");
            BitSet bitSet = new BitSet(3);
            ArrayList arrayList = new ArrayList();
            if (!enableImmersive) {
                arrayList.add(" config");
                bitSet.set(0);
            }
            if (!z) {
                arrayList.add(" device");
                bitSet.set(1);
            }
            if (!zA) {
                arrayList.add(" ad");
                bitSet.set(2);
            }
            sb.append(AbstractC2183aYbLdHgw.m25161x6428a58a(arrayList, ",", null, null, 0, null, null, 62, null));
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bitSet, "bitSet");
            if (bitSet.get(0) && bitSet.get(1) && bitSet.get(2)) {
                sh = (short) 2202;
            } else if (bitSet.get(0) && bitSet.get(1)) {
                sh = (short) 2200;
            } else if (bitSet.get(0) && bitSet.get(2)) {
                sh = (short) 2199;
            } else if (bitSet.get(1) && bitSet.get(2)) {
                sh = (short) 2201;
            } else if (bitSet.get(0)) {
                sh = (short) 2196;
            } else if (bitSet.get(1)) {
                sh = (short) 2197;
            } else {
                sh = bitSet.get(2) ? (short) 2198 : null;
            }
            short sShortValue = sh != null ? sh.shortValue() : (short) -1;
            if (sShortValue == -1) {
                c0239Ib = new C0239Ib("Invalid Reason", (short) -1);
            } else {
                c0239Ib = new C0239Ib(sb.toString(), Short.valueOf(sShortValue));
            }
            String str = (String) c0239Ib.m17687zyhKqkFVOX();
            short sShortValue2 = ((Number) c0239Ib.m17684EcrQTnpuWeUzy()).shortValue();
            HashMap map = new HashMap();
            map.put("reason", str);
            map.put("errorCode", Short.valueOf(sShortValue2));
            c("ImmersiveNotSupported", map);
        }
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "Immersive support - config, device, adResponse - (" + enableImmersive + " " + z + " " + zA + ")");
        }
        return z2;
    }

    public final void a(AbstractC2791h1 abstractC2791h1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2791h1, "listener");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onAdDisplayed " + this);
        }
        AdMetaInfo adMetaInfoK = k();
        if (adMetaInfoK == null) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.b("m1", "callback onAdDisplayed failed. ad meta info is null");
            }
            b(abstractC2791h1);
            return;
        }
        C3239y9 c3239y11 = this.i;
        if (c3239y11 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y11.a("m1", "callback - onAdDisplayed");
        }
        abstractC2791h1.a(adMetaInfoK);
    }

    public final void a(AdResponse adResponse) {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "adResponse");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "handleAdFetchSuccessful " + this);
        }
        if (!this.k && o() != null) {
            if (this.b == 1) {
                this.m = adResponse;
                AdSet adSetS = s();
                this.s = adSetS != null ? adSetS.getIsPod() : false;
                this.h = new CopyOnWriteArrayList();
                AdSet adSetS2 = s();
                if (adSetS2 != null && (ads = adSetS2.getAds()) != null) {
                    for (com.inmobi.media.ads.network.common.model.Ad ad : ads) {
                        this.h.add(null);
                    }
                }
                G();
                return;
            }
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.b("m1", "incorrect state - " + ((int) this.b));
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2118);
            return;
        }
        c((short) 2185);
        C3239y9 c3239y11 = this.i;
        if (c3239y11 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y11.b("m1", "adUnit is destroyed");
        }
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "handleMarkupFetchFailure " + this);
        }
        try {
            if (this.b == 1) {
                C3239y9 c3239y10 = this.i;
                if (c3239y10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y10.b("m1", bSkeQy.albYsvsRVr + this.l + ", reason - " + inMobiAdRequestStatus.getMessage());
                }
                String str = "MarkupFetch failed reason is: " + inMobiAdRequestStatus.getMessage();
                C3239y9 c3239y11 = this.i;
                if (c3239y11 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y11.b("m1", str);
                }
                C3239y9 c3239y12 = this.i;
                if (c3239y12 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y12.d("m1", "AdUnit " + this + " state - FAILED");
                }
                c((byte) 3);
                b((byte) 1);
                if (s != 0) {
                    b(s);
                }
                AbstractC2791h1 abstractC2791h1N = n();
                if (abstractC2791h1N != null) {
                    abstractC2791h1N.a(inMobiAdRequestStatus);
                    return;
                }
                C3239y9 c3239y13 = this.i;
                if (c3239y13 != null) {
                    c3239y13.a();
                }
            }
        } catch (Exception e) {
            C3239y9 c3239y14 = this.i;
            if (c3239y14 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y14.a("m1", "onAdFetchFailed with error: ", e);
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    public final void a(short s) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.b("m1", "handleAdShowFailure " + this + " errorCode - " + ((int) s));
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.d("m1", "AdUnit " + this + " state - FAILED");
        }
        c((byte) 3);
        b((byte) 4);
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.b();
        }
        if (s != 0) {
            d(s);
        }
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, boolean z, short s) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "requestStatus");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.b("m1", "handleAdFetchFailure " + this + " errorCode - " + ((int) s));
        }
        if (this.b == 3 && z) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.d("m1", "AdUnit " + this + " state - FAILED");
            }
            c((byte) 3);
            b((byte) 1);
        }
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.a(this, inMobiAdRequestStatus);
        }
        if (s != 0) {
            b(s);
        }
    }

    public final void a(Map map) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "setPublisherSuppliedExtras " + this + " - " + map);
        }
        this.l.c = map;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(AbstractC2920m1 abstractC2920m1) {
        C3075s1 c3075s1 = abstractC2920m1.z;
        c3075s1.getClass();
        c3075s1.e = SystemClock.elapsedRealtime();
        abstractC2920m1.g();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    public static final com.dev47apps.obsdroidcam.Ho a(AbstractC2920m1 abstractC2920m1, EnumC2822i6 enumC2822i6) {
        short s;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2822i6, "it");
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2822i6, "errorCode");
        int iOrdinal = enumC2822i6.ordinal();
        if (iOrdinal == 0) {
            s = 2100;
        } else if (iOrdinal != 21) {
            switch (iOrdinal) {
                case 12:
                    s = 2101;
                    break;
                case 13:
                    s = 2102;
                    break;
                case 14:
                    s = 2103;
                    break;
                case 15:
                    s = 2104;
                    break;
                case 16:
                    s = 2105;
                    break;
                default:
                    s = 2100;
                    break;
            }
        } else {
            s = 2228;
        }
        abstractC2920m1.a(inMobiAdRequestStatus, true, s);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(final gwGPDjtfZ gwgpdjtfz, final InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "onSuccess");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onMaxRetryReached");
        C3239y9 c3239y9 = this.i;
        Object c2802hc = null;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            C3058ra c3058ra = this.v;
            c3239y9.c("m1", "loadWithRetry " + (c3058ra != null ? Integer.valueOf(c3058ra.b) : null));
        }
        C3058ra c3058ra2 = this.v;
        if (c3058ra2 != null) {
            EnumC2822i6 enumC2822i6A = AbstractC2753ff.a();
            if (enumC2822i6A == null) {
                c2802hc = Xf.a;
            } else {
                int i = c3058ra2.b + 1;
                c3058ra2.b = i;
                if (i >= c3058ra2.a.b) {
                    c2802hc = new C2802hc(enumC2822i6A);
                } else {
                    c2802hc = Dh.a;
                }
            }
        }
        if (c2802hc instanceof C2802hc) {
            interfaceC1907DjtfZs.invoke(((C2802hc) c2802hc).a);
            return;
        }
        if (c2802hc instanceof Xf) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.c("m1", "load with retry success");
            }
            gwgpdjtfz.invoke();
            return;
        }
        if (!(c2802hc instanceof Dh)) {
            if (c2802hc == null) {
                C3239y9 c3239y11 = this.i;
                if (c3239y11 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y11.c("m1", "shouldProceedToLoad result null. starting as if we have internet.");
                }
                gwgpdjtfz.invoke();
                return;
            }
            throw new C0572ea();
        }
        C3239y9 c3239y12 = this.i;
        if (c3239y12 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y12.c("m1", "load failed, retrying");
        }
        Handler handler = this.x;
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.Bz
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2920m1.a(this.f16592hKqkFVOX, gwgpdjtfz, interfaceC1907DjtfZs);
            }
        };
        Ac ac = this.w;
        handler.postDelayed(runnable, ac != null ? ac.a : 1000L);
    }

    public static final void a(AbstractC2920m1 abstractC2920m1, gwGPDjtfZ gwgpdjtfz, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        C3239y9 c3239y9 = abstractC2920m1.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            C3058ra c3058ra = abstractC2920m1.v;
            c3239y9.c("m1", "Loading from retry Handler " + (c3058ra != null ? Integer.valueOf(c3058ra.b) : null));
        }
        abstractC2920m1.a(gwgpdjtfz, interfaceC1907DjtfZs);
    }

    public void a(byte[] bArr) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "load response " + this);
        }
        C3075s1 c3075s1 = this.z;
        c3075s1.getClass();
        c3075s1.c = SystemClock.elapsedRealtime();
        if (C()) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.a("m1", "isBlockingStateForLoadWithResponse - blocking");
                return;
            }
            return;
        }
        if (bArr != null && bArr.length != 0) {
            c((byte) 1);
            C3239y9 c3239y11 = this.i;
            if (c3239y11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y11.d("m1", "AdUnit " + this + " state - LOADING");
            }
            this.g.a(this.a, new C2868k1(bArr, this, null));
            return;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD), true, (short) 2143);
        C3239y9 c3239y12 = this.i;
        if (c3239y12 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y12.a("m1", "null response. failing");
        }
    }

    public static final void a(AbstractC2920m1 abstractC2920m1, Y y) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
        Objects.toString(y);
        V v = y.b;
        if (v instanceof C2912lj) {
            abstractC2920m1.getClass();
            Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("latency", Long.valueOf(SystemClock.elapsedRealtime() - abstractC2920m1.z.d)), AbstractC1393wn.m21734zyhKqkFVOX("networkType", F5.g()), AbstractC1393wn.m21734zyhKqkFVOX("plId", Long.valueOf(abstractC2920m1.l.a)));
            String str = abstractC2920m1.l.f;
            if (str != null) {
                mapM19178lCixm.put("plType", str);
            }
            String str2 = abstractC2920m1.l.e;
            if (str2 != null) {
                mapM19178lCixm.put("adType", str2);
            }
            abstractC2920m1.b("ServerNoFill", mapM19178lCixm);
            abstractC2920m1.b(y.a, (short) 0);
            return;
        }
        if (v instanceof R6) {
            abstractC2920m1.b(y.a, ((R6) v).a);
            return;
        }
        if (v instanceof S6) {
            abstractC2920m1.b(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Integer.valueOf(((S6) v).a))));
            abstractC2920m1.b(y.a, (short) 2205);
        } else {
            if (v instanceof C2860jj) {
                abstractC2920m1.b(((C2860jj) v).a);
                abstractC2920m1.b(y.a, (short) 0);
                return;
            }
            throw new C0572ea();
        }
    }

    public static final void a(AbstractC2920m1 abstractC2920m1, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        abstractC2920m1.m(gestureDetectorOnGestureListenerC3222xi);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, final String str) {
        Handler handler;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "errorCode");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "onRenderViewSignaledAdFailed " + this);
        }
        if (this.k || o() == null || (handler = this.j) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Az
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2920m1.a(this.f16517hKqkFVOX, gestureDetectorOnGestureListenerC3222xi, str);
            }
        });
    }

    public static final void a(AbstractC2920m1 abstractC2920m1, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) {
        abstractC2920m1.a(gestureDetectorOnGestureListenerC3222xi, (short) 2137, str);
    }

    public void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, short s, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "failureErrorCode");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.b("m1", "Render view signaled ad failed, for index " + this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) + " " + this);
        }
        if (gestureDetectorOnGestureListenerC3222xi == null || !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(gestureDetectorOnGestureListenerC3222xi.getMarkupType(), "htmlUrl")) {
            return;
        }
        b(gestureDetectorOnGestureListenerC3222xi, str);
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(HashMap map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onAdInteraction " + this);
        }
        if (this.k || o() == null) {
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.a("m1", wOsbJFEvz.adnjPnwa + map);
        }
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.a(map);
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(final Fk fk) {
        Gk gk;
        AtomicBoolean atomicBoolean;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fk, "telemetryOnAdImpression");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", SqRlGGiSd.pmaGiXuIsPX + this);
        }
        fk.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("imraid_impressionFired", "<set-?>");
        fk.f = "imraid_impressionFired";
        if (!this.k && o() != null) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.a("m1", "onImpressionFiredFromTemplate");
            }
            Handler handler = this.j;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.zz
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2920m1.a(this.f20452hKqkFVOX, fk);
                    }
                });
                return;
            }
            return;
        }
        C3075s1 c3075s1 = fk.a;
        if (c3075s1 == null || (gk = c3075s1.b) == null || (atomicBoolean = gk.a) == null || !atomicBoolean.getAndSet(true)) {
            LinkedHashMap linkedHashMapA = fk.a();
            linkedHashMapA.put("networkType", F5.g());
            linkedHashMapA.put("errorCode", (short) 2180);
            String str = fk.d;
            if (str == null) {
                str = "";
            }
            linkedHashMapA.put("impressionId", str);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("AdImpressionSuccessful", linkedHashMapA, EnumC3276zk.SDK);
        }
    }

    public static final void a(AbstractC2920m1 abstractC2920m1, Fk fk) {
        abstractC2920m1.u.a(fk);
    }

    @Override // com.inmobi.media.AbstractC3274zi, com.inmobi.media.InterfaceC3277zl
    public final void a() {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onUserLeaveApplication " + this);
        }
        if (this.k || o() == null) {
            return;
        }
        C3239y9 c3239y10 = this.i;
        if (c3239y10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y10.a("m1", "User left application");
        }
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.e();
        }
    }

    public final void a(com.inmobi.media.ads.network.common.model.Ad ad, Map map) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "updateIdsInTelemetryPayload " + this);
        }
        if (ad != null) {
            map.put("creativeId", ad.getCreativeId());
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(String str, HashMap map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "kv");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "onRenderViewRequestedAction " + this);
        }
        c(str, map);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(String str, Map map) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "addRetryCountToTelemetryEvent event - " + str);
        }
        switch (str.hashCode()) {
            case -1959333523:
                if (!str.equals("RenderSuccess")) {
                    return;
                }
                break;
            case 167123846:
                if (!str.equals("ServerFill")) {
                    return;
                }
                break;
            case 885222501:
                if (!str.equals("ServerError")) {
                    return;
                }
                break;
            case 925075267:
                if (!str.equals("AdLoadSuccessful")) {
                    return;
                }
                break;
            case 1881615718:
                if (!str.equals("AdLoadFailed")) {
                    return;
                }
                break;
            case 1925668903:
                if (!str.equals("ServerNoFill")) {
                    return;
                }
                break;
            default:
                return;
        }
        C3058ra c3058ra = this.v;
        if (c3058ra != null) {
            map.put("retryCount", Integer.valueOf(c3058ra.b));
        }
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, LinkedHashSet linkedHashSet) {
        AdConfig.ViewabilityConfig viewability;
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "omidSessionForHtmlMarkup " + this);
        }
        AdConfig adConfig = this.c;
        AdConfig.OmidConfig omidConfig = (adConfig == null || (viewability = adConfig.getViewability()) == null) ? null : viewability.getOmidConfig();
        if (omidConfig == null || omidConfig.isOmidEnabled()) {
            Rf.a.getClass();
            if (Omid.isActive()) {
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    Vk vk = (Vk) it.next();
                    if (3 == vk.a) {
                        try {
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("creativeType", "key");
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(String.class, "classType");
                            Object obj = vk.b.get("creativeType");
                            String str = (String) (String.class.isInstance(obj) ? String.class.cast(obj) : null);
                            String str2 = RUOsaeAVubb.TTVUUsQtlBqyuj;
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "key");
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(String.class, "classType");
                            Object obj2 = vk.b.get(str2);
                            String str3 = (String) (String.class.isInstance(obj2) ? String.class.cast(obj2) : null);
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("isolateVerificationScripts", "key");
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(Boolean.class, "classType");
                            Object obj3 = vk.b.get("isolateVerificationScripts");
                            Boolean bool = (Boolean) (Boolean.class.isInstance(obj3) ? Boolean.class.cast(obj3) : null);
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("impressionType", "key");
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(Byte.class, "classType");
                            Object obj4 = vk.b.get("impressionType");
                            Byte b = (Byte) (Byte.class.isInstance(obj4) ? Byte.class.cast(obj4) : null);
                            C3219xf c3219xfA = (str == null || bool == null || b == null) ? null : If.a(str, gestureDetectorOnGestureListenerC3222xi, bool.booleanValue(), this.l.m, b.byteValue(), str3);
                            if (c3219xfA != null) {
                                vk.b.put("omidAdSession", c3219xfA);
                                vk.b.put("deferred", Boolean.TRUE);
                                C3239y9 c3239y10 = this.i;
                                if (c3239y10 != null) {
                                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                                    c3239y10.a("m1", "OMID ad session created and WebView container registered with OMID");
                                }
                            } else {
                                C3239y9 c3239y11 = this.i;
                                if (c3239y11 != null) {
                                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                                    c3239y11.a("m1", "Ignoring IAB meta data for this ad markup");
                                }
                            }
                        } catch (Exception e) {
                            C3239y9 c3239y12 = this.i;
                            if (c3239y12 != null) {
                                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                                c3239y12.b("m1", "Setting up impression tracking for IAB encountered an unexpected error: " + e.getMessage());
                            }
                            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                            AbstractC3109t9.a(e);
                        }
                    }
                }
            }
        }
    }

    public final void a(com.inmobi.media.ads.network.common.model.Ad ad, String str) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "updateAdForBlob " + this);
        }
        ad.setWebVast(str);
        b(ad);
    }

    public final void a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "blob");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "saveBlob " + this);
        }
        this.g.a(this.a, new C2894l1(this, str2, str, null));
    }

    public final void a(String str, String str2, K2 k2, String str3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "jsCallbackNamespace");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "callback");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(k2, "receiver");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "getBlob " + this);
        }
        this.g.a(this.a, new C2842j1(this, str3, k2, str, str2, null));
    }

    public void a(int i, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", Rmgpdv.LYnBulaFW + i + " from creative: " + this.h.indexOf(gestureDetectorOnGestureListenerC3222xi) + " " + this);
        }
        if (i >= 0) {
            this.p = i;
        } else {
            this.p++;
        }
    }

    @Override // com.inmobi.media.InterfaceC3204x0
    public void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.c("m1", "closeCurrentPodAd " + this);
        }
    }

    @Override // com.inmobi.media.InterfaceC3204x0
    public boolean a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 == null) {
            return false;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
        c3239y9.c("m1", "hasNextAdInAdPod " + this);
        return false;
    }

    @Override // com.inmobi.media.Lk
    public void a(byte b) {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "onTimeOut " + this);
        }
        if (b == 0) {
            C3239y9 c3239y10 = this.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y10.a("m1", "AdRequestTimeOut by timer, Adstate=" + ((int) this.b));
            }
            if (this.b != 3) {
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), (short) 2109);
                return;
            }
            return;
        }
        if (b != 2 && b != 1) {
            if (b == 4) {
                C3239y9 c3239y11 = this.i;
                if (c3239y11 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                    c3239y11.a("m1", "Show RequestTimeOut by show timer");
                }
                AbstractC2791h1 abstractC2791h1N = n();
                if (abstractC2791h1N != null) {
                    abstractC2791h1N.d();
                    return;
                }
                return;
            }
            C3239y9 c3239y12 = this.i;
            if (c3239y12 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y12.a("m1", "Unknown TimeOut ignored");
                return;
            }
            return;
        }
        C3239y9 c3239y13 = this.i;
        if (c3239y13 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y13.a("m1", "Internal LoadTimeOut by timer, Adstate=" + ((int) this.b));
        }
        if (this.b != 3) {
            this.x.removeCallbacksAndMessages(null);
            C3239y9 c3239y14 = this.i;
            if (c3239y14 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
                c3239y14.a("m1", "adUnitEventListener=" + n() + ", Adstate=" + ((int) this.b));
            }
            if (2 == this.b) {
                K();
                i();
                c(AbstractC2753ff.a() == null ? (short) 2139 : (short) 2203);
                AbstractC2791h1 abstractC2791h1N2 = n();
                if (abstractC2791h1N2 != null) {
                    abstractC2791h1N2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    return;
                }
                return;
            }
            if (1 == this.b) {
                K();
                c((short) 2138);
                AbstractC2791h1 abstractC2791h1N3 = n();
                if (abstractC2791h1N3 != null) {
                    abstractC2791h1N3.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT));
                }
            }
        }
    }

    public final void a(int i, boolean z) throws JSONException {
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "Destroying container for index " + i + dlDaqGe.yjydUaQ + this);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.h;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(copyOnWriteArrayList, "list");
        if (i < 0 || i >= copyOnWriteArrayList.size()) {
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) this.h.get(i);
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.J0.set(z);
            gestureDetectorOnGestureListenerC3222xi.stopLoading();
            gestureDetectorOnGestureListenerC3222xi.b();
        }
        this.h.set(i, null);
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Integer num, int i) {
        int iIntValue;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            iIntValue = this.h.indexOf(gestureDetectorOnGestureListenerC3222xi);
        } else if (num == null) {
            return;
        } else {
            iIntValue = num.intValue();
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(iIntValue);
        if (adB != null) {
            Iterator it = Ti.a(adB, "pod_abort").iterator();
            while (it.hasNext()) {
                String strM18194EcrQTnpuWeU = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU((String) it.next(), "$PODINDEX", String.valueOf(iIntValue), false, 4, null), "$REASON", String.valueOf(i), false, 4, null);
                E3 e3 = E3.a;
                C3239y9 c3239y9 = this.i;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strM18194EcrQTnpuWeU, "url");
                E3.a(strM18194EcrQTnpuWeU, true, c3239y9);
            }
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        C3239y9 c3239y9 = this.i;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y9.a("m1", "fireLandingPageTracker " + str + " " + this);
        }
        com.inmobi.media.ads.network.common.model.Ad adB = b(this.h.indexOf(gestureDetectorOnGestureListenerC3222xi));
        if (adB != null) {
            for (String str2 : Ti.a(adB, str)) {
                String strM18194EcrQTnpuWeU = str2;
                for (Map.Entry entry : map.entrySet()) {
                    strM18194EcrQTnpuWeU = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
                }
                E3 e3 = E3.a;
                C3239y9 c3239y10 = this.i;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strM18194EcrQTnpuWeU, "url");
                E3.a(strM18194EcrQTnpuWeU, true, c3239y10);
            }
            return;
        }
        C3239y9 c3239y11 = this.i;
        if (c3239y11 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "TAG");
            c3239y11.a("m1", "fireLandingPageTracker failed");
        }
    }

    @Override // com.inmobi.media.AbstractC3274zi
    public final void a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "log");
        AbstractC2791h1 abstractC2791h1N = n();
        if (abstractC2791h1N != null) {
            abstractC2791h1N.a(str);
        }
    }

    @Override // com.inmobi.media.Qo
    public final String a(int i, double d) {
        return ((Qo) this.D.getValue()).a(i, d);
    }

    @Override // com.inmobi.media.Qo
    public final String a(double d) {
        return ((Qo) this.D.getValue()).a(d);
    }
}
