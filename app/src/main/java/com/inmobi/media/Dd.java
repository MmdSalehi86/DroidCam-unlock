package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiNative;
import com.inmobi.media.ads.nativeAd.InMobiNativeImage;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;
import com.inmobi.media.ads.network.inmobiJson.model.AppMetrics;
import com.inmobi.media.ads.network.inmobiJson.model.CTA;
import com.inmobi.media.ads.network.inmobiJson.model.Description;
import com.inmobi.media.ads.network.inmobiJson.model.Icon;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import com.inmobi.media.ads.network.inmobiJson.model.Sponsored;
import com.inmobi.media.ads.network.inmobiJson.model.Title;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Dd extends AbstractC3229y implements Bj, Ih, InterfaceC2737f {
    public final MediaView b;
    public final View c;
    public final AbstractC2739f1 d;
    public final C2622ad e;
    public final Rc f;
    public final Wc g;
    public final L4 h;

    /* JADX WARN: Illegal instructions before constructor call */
    public Dd(MediaView mediaView, View view, AbstractC2739f1 abstractC2739f1, C2622ad c2622ad, Rc rc, Wc wc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2739f1, "adSessionManager");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2622ad, "nativeBeaconProcessor");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(wc, "stateMachine");
        C3203x c3203x = rc.a;
        super(c3203x);
        this.b = mediaView;
        this.c = view;
        this.d = abstractC2739f1;
        this.e = c2622ad;
        this.f = rc;
        this.g = wc;
        G g = c3203x.b;
        this.h = new L4(g.h, g.a.a.a);
    }

    @Override // com.inmobi.media.Bj
    public final void a() throws JSONException {
        NativeMedia media;
        AppMetrics appMetrics;
        Sponsored sponsored;
        CTA cta;
        Description description;
        Title title;
        Icon icon;
        AppMetrics appMetrics2;
        AppMetrics appMetrics3;
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeLoadedState", "Initialize Called");
        }
        Qc qc = (Qc) this.f.f.getValue();
        Map mapA = Hk.a(qc.a);
        long j = qc.b.a;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("AdLoadSuccessful", mapA, EnumC3276zk.SDK);
        this.e.b.b.a(C2805hf.a);
        JsonAssetObject assetsObject = this.f.b.getAssetsObject();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(InMobiNative.APP_INSTALLS, (assetsObject == null || (appMetrics3 = assetsObject.getAppMetrics()) == null) ? null : appMetrics3.getDownloads());
        jSONObject.put(InMobiNative.LIKES, (assetsObject == null || (appMetrics2 = assetsObject.getAppMetrics()) == null) ? null : appMetrics2.getLikes());
        C3011pe c3011pe = new C3011pe((assetsObject == null || (title = assetsObject.getTitle()) == null) ? null : title.getText(), (assetsObject == null || (description = assetsObject.getDescription()) == null) ? null : description.getText(), new InMobiNativeImage((assetsObject == null || (icon = assetsObject.getIcon()) == null) ? null : icon.getUrl()), (assetsObject == null || (cta = assetsObject.getCta()) == null) ? null : cta.getText(), jSONObject, (assetsObject == null || (sponsored = assetsObject.getSponsored()) == null) ? null : sponsored.getText(), (assetsObject == null || (appMetrics = assetsObject.getAppMetrics()) == null) ? null : appMetrics.getRating(), com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((assetsObject == null || (media = assetsObject.getMedia()) == null) ? null : media.getType(), "video"), this.b, this.c);
        Nc nc = this.f.c;
        nc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3011pe, "pubData");
        Bj bj = nc.c;
        Pd pd = bj instanceof Pd ? (Pd) bj : null;
        if (pd != null) {
            pd.a(c3011pe);
        }
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.Ih
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeLoadedState", "registerViewForTracking - parentView: " + inMobiNativeViewData.getParentView() + ", isAttachedToWindow: " + inMobiNativeViewData.getParentView().isAttachedToWindow());
        }
        G g = this.a.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "<this>");
        long timeToLive = g.a.b.getCacheConfig("native").getTimeToLive();
        long millis = g.k;
        if (millis == -1) {
            millis = g.j + TimeUnit.SECONDS.toMillis(timeToLive);
        }
        if (millis - System.currentTimeMillis() < 0) {
            InterfaceC3213x9 interfaceC3213x9L2 = l();
            if (interfaceC3213x9L2 != null) {
                ((C3239y9) interfaceC3213x9L2).a("NativeLoadedState", "Ad-Expired");
            }
            Map mapA = Hk.a(((Qc) this.f.f.getValue()).a);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("AdExpired", mapA, EnumC3276zk.SDK);
        }
        this.h.a();
        C2661c0 c2661c0 = this.a.a.d;
        c2661c0.getClass();
        c2661c0.d = SystemClock.elapsedRealtime();
        this.e.b.d.a(C2805hf.a);
        Map mapA2 = Hk.a(((Qc) this.f.f.getValue()).a);
        C3172vk c3172vk2 = C3172vk.a;
        C3172vk.b("StartTracking", mapA2, EnumC3276zk.SDK);
        this.g.a(new He(new Ie(new Ni(), new C2858jh(inMobiNativeViewData, this.b, this.c), this.h, this.d, this.e, this.f), this.g), this);
    }

    @Override // com.inmobi.media.InterfaceC2737f
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeLoadedState", "onDestroy");
        }
        Object objA = this.g.a(new C2829id(), this, (AbstractC1771ixm) viecrqtn);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
