package com.vungle.ads.internal;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.Kk;
import com.dev47apps.obsdroidcam.Lk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.Pk;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.InvalidAdStateError;
import com.vungle.ads.NativeAd$adPlayCallback$1;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.nativead.NativeVideoOptions;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 extends s implements com.vungle.ads.internal.presenter.x {
    public final View.OnTouchListener A;
    public final InterfaceC1049p2 q;
    public final AtomicBoolean r;
    public final InterfaceC1049p2 s;
    public com.vungle.ads.internal.presenter.w t;
    public LinkedHashMap u;
    public final InterfaceC1049p2 v;
    public final InterfaceC1049p2 w;
    public float x;
    public final InterfaceC1049p2 y;
    public com.vungle.ads.internal.ui.a0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(Context context) {
        super(context);
        N.m18278jtfZsNJMlC(context, "context");
        this.q = AbstractC1274u2.m21561zyhKqkFVOX(new l1(context));
        this.r = new AtomicBoolean(false);
        A2 a2 = A2.SYNCHRONIZED;
        this.s = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new o1(context));
        this.v = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new p1(context));
        this.w = AbstractC1274u2.m21561zyhKqkFVOX(new k1(this));
        this.y = AbstractC1274u2.m21561zyhKqkFVOX(q1.a);
        this.A = new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.vB
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.vungle.ads.internal.r1.a(this.f20149hKqkFVOX, view, motionEvent);
            }
        };
    }

    @Override // com.vungle.ads.internal.s
    public final boolean a(VungleAdSize vungleAdSize) {
        return true;
    }

    @Override // com.vungle.ads.internal.s
    public final VungleAdSize b() {
        return null;
    }

    public final void c(ImageView imageView) {
        String str;
        LinkedHashMap linkedHashMap = this.u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("VUNGLE_PRIVACY_ICON_URL")) == null) {
            str = "";
        }
        ((com.vungle.ads.internal.util.p) this.w.getValue()).a(str, new j1(imageView));
    }

    @Override // com.vungle.ads.internal.s
    public final InvalidAdStateError j() {
        if (this.b == h.c || i()) {
            return null;
        }
        return new InvalidAdStateError(Sdk.SDKError.Reason.AD_NOT_LOADED, this.b + " can not play native ad.");
    }

    public final Double m() {
        String str;
        LinkedHashMap linkedHashMap = this.u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_RATING_VALUE")) == null) {
            return null;
        }
        return Kk.m17946RSAaYbLdHgwGP(str);
    }

    public final f1 n() {
        return (f1) this.q.getValue();
    }

    public final String o() {
        String str;
        LinkedHashMap linkedHashMap = this.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("MAIN_VIDEO")) == null) ? "" : str;
    }

    public final String p() {
        String str;
        LinkedHashMap linkedHashMap = this.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("ORIGINAL_VIDEO_URL")) == null) ? "" : str;
    }

    public final String q() {
        i3 i3Var = this.d;
        if (i3Var != null) {
            return i3Var.a;
        }
        return null;
    }

    public final NativeVideoOptions r() {
        return (NativeVideoOptions) this.y.getValue();
    }

    public final boolean s() {
        return o().length() > 0;
    }

    public final boolean t() {
        return s();
    }

    public final boolean u() {
        boolean zBooleanValue;
        String str;
        Boolean boolM18530npuWeUzy;
        if (!((com.vungle.ads.internal.platform.c) ((com.vungle.ads.internal.platform.f) this.s.getValue())).o()) {
            Boolean startMuted = r().getStartMuted();
            if (startMuted != null) {
                zBooleanValue = startMuted.booleanValue();
            } else {
                LinkedHashMap linkedHashMap = this.u;
                zBooleanValue = (linkedHashMap == null || (str = (String) linkedHashMap.get("START_MUTED")) == null || (boolM18530npuWeUzy = Pk.m18530npuWeUzy(str)) == null) ? true : boolM18530npuWeUzy.booleanValue();
            }
            if (!zBooleanValue) {
                return false;
            }
        }
        return true;
    }

    public final void v() {
        String str;
        com.vungle.ads.internal.presenter.w wVar = this.t;
        if (wVar != null) {
            LinkedHashMap linkedHashMap = this.u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("VUNGLE_PRIVACY_URL")) == null) {
                str = "";
            }
            wVar.a("openPrivacy", (String) null, str);
        }
    }

    public final void w() {
        String str;
        a(8, (Map) null);
        com.vungle.ads.internal.presenter.w wVar = this.t;
        if (wVar != null) {
            LinkedHashMap linkedHashMap = this.u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_URL")) == null) {
                str = "";
            }
            wVar.a("download", (String) null, str);
        }
    }

    public final void a(String str) {
        N.m18278jtfZsNJMlC("video.length", "event");
        com.vungle.ads.internal.presenter.w wVar = this.t;
        if (wVar != null) {
            wVar.a("tpat", "video.length", str);
        }
    }

    public final void b(ImageView imageView) {
        String str;
        LinkedHashMap linkedHashMap = this.u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("MAIN_IMAGE")) == null) {
            str = "";
        }
        ((com.vungle.ads.internal.util.p) this.w.getValue()).a(str, new j1(imageView));
    }

    public static final com.vungle.ads.internal.executor.a a(r1 r1Var) {
        return (com.vungle.ads.internal.executor.a) r1Var.v.getValue();
    }

    @Override // com.vungle.ads.internal.s
    public final void b(com.vungle.ads.internal.model.h0 h0Var) {
        String str;
        Object objM17575EcrQTnpuWeUzy;
        Object objM17575EcrQTnpuWeUzy2;
        Throwable thM17583oBRSAaY;
        Object objM17575EcrQTnpuWeUzy3;
        Integer numM18046zyhKqkFVOX;
        Integer numM18046zyhKqkFVOX2;
        N.m18278jtfZsNJMlC(h0Var, "advertisement");
        this.u = h0Var.s();
        com.vungle.ads.internal.util.s sVarE = e();
        Long lA = sVarE != null ? sVarE.a() : null;
        if ((lA != null && lA.longValue() == 3) || (lA != null && lA.longValue() == 4)) {
            l();
        }
        if (s()) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                Context contextD = d();
                Uri uri = Uri.parse(o());
                N.m18281oBRSAaY(uri, "parse(this)");
                mediaMetadataRetriever.setDataSource(contextD, uri);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                int iIntValue = 0;
                int iIntValue2 = (strExtractMetadata == null || (numM18046zyhKqkFVOX2 = Lk.m18046zyhKqkFVOX(strExtractMetadata)) == null) ? 0 : numM18046zyhKqkFVOX2.intValue();
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                if (strExtractMetadata2 != null && (numM18046zyhKqkFVOX = Lk.m18046zyhKqkFVOX(strExtractMetadata2)) != null) {
                    iIntValue = numM18046zyhKqkFVOX.intValue();
                }
                if (iIntValue2 > 0 && iIntValue > 0) {
                    this.x = iIntValue2 / iIntValue;
                }
                try {
                    C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                    mediaMetadataRetriever.release();
                    objM17575EcrQTnpuWeUzy3 = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
                } catch (Throwable th) {
                    C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                    objM17575EcrQTnpuWeUzy3 = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
                }
                thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy3);
                if (thM17583oBRSAaY == null) {
                    return;
                }
            } catch (Throwable th2) {
                try {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.b("NativeAd", "Failed to retrieve video metadata: " + th2.getLocalizedMessage());
                    try {
                        C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
                        mediaMetadataRetriever.release();
                        objM17575EcrQTnpuWeUzy2 = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
                    } catch (Throwable th3) {
                        C0227Gf.zyhKqkFVOX zyhkqkfvox4 = C0227Gf.f16917EcrQTnpuWeUz;
                        objM17575EcrQTnpuWeUzy2 = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th3));
                    }
                    thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy2);
                    if (thM17583oBRSAaY == null) {
                        return;
                    }
                } catch (Throwable th4) {
                    try {
                        C0227Gf.zyhKqkFVOX zyhkqkfvox5 = C0227Gf.f16917EcrQTnpuWeUz;
                        mediaMetadataRetriever.release();
                        objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
                    } catch (Throwable th5) {
                        C0227Gf.zyhKqkFVOX zyhkqkfvox6 = C0227Gf.f16917EcrQTnpuWeUz;
                        objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th5));
                    }
                    Throwable thM17583oBRSAaY2 = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
                    if (thM17583oBRSAaY2 != null) {
                        boolean z2 = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.a("NativeAdInternal", "Failed to release metadata retriever", thM17583oBRSAaY2);
                        throw th4;
                    }
                    throw th4;
                }
            }
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("NativeAdInternal", "Failed to release metadata retriever", thM17583oBRSAaY);
            return;
        }
        com.vungle.ads.internal.util.p pVar = (com.vungle.ads.internal.util.p) this.w.getValue();
        LinkedHashMap linkedHashMap = this.u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("MAIN_IMAGE")) == null) {
            str = "";
        }
        n1 n1Var = new n1(this);
        pVar.getClass();
        com.vungle.ads.internal.util.p.a(str, n1Var);
    }

    public static final boolean a(r1 r1Var, View view, MotionEvent motionEvent) {
        N.m18278jtfZsNJMlC(r1Var, "this$0");
        com.vungle.ads.internal.presenter.w wVar = r1Var.t;
        if (wVar == null) {
            return false;
        }
        wVar.a(motionEvent);
        return false;
    }

    @Override // com.vungle.ads.internal.s
    public final boolean a(i3 i3Var) {
        N.m18278jtfZsNJMlC(i3Var, "placement");
        return i3Var.i();
    }

    public final void a(ImageView imageView) {
        String str;
        LinkedHashMap linkedHashMap = this.u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_ICON")) == null) {
            str = "";
        }
        ((com.vungle.ads.internal.util.p) this.w.getValue()).a(str, new j1(imageView));
    }

    public final void a(int i, Map map) {
        com.vungle.ads.internal.presenter.w wVar = this.t;
        if (wVar != null) {
            wVar.a(i, map);
        }
    }

    public static void a(r1 r1Var, String str) {
        r1Var.getClass();
        N.m18278jtfZsNJMlC(str, "event");
        com.vungle.ads.internal.presenter.w wVar = r1Var.t;
        if (wVar != null) {
            wVar.a("tpat", str, (String) null);
        }
    }

    public final void a(ViewGroup viewGroup, String str) {
        N.m18278jtfZsNJMlC(viewGroup, "rootView");
        if (str == null) {
            return;
        }
        if (this.z == null) {
            Context context = viewGroup.getContext();
            N.m18281oBRSAaY(context, "rootView.context");
            this.z = new com.vungle.ads.internal.ui.a0(context, str);
        }
        com.vungle.ads.internal.ui.a0 a0Var = this.z;
        if (a0Var == null || N.m18265EcrQTnpuWeUzy(a0Var.getParent(), viewGroup)) {
            return;
        }
        ViewParent parent = a0Var.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(a0Var);
        }
        viewGroup.addView(a0Var);
        a0Var.bringToFront();
    }

    public final void a(View view, NativeAd$adPlayCallback$1 nativeAd$adPlayCallback$1) {
        String str;
        N.m18278jtfZsNJMlC(view, "rootView");
        com.vungle.ads.internal.model.h0 h0VarC = c();
        if (h0VarC == null) {
            VungleError vungleErrorLogError$vungle_ads_release = new AdNotLoadedCantPlay("Ad is null").setLogEntry$vungle_ads_release(e()).logError$vungle_ads_release();
            if (nativeAd$adPlayCallback$1 != null) {
                nativeAd$adPlayCallback$1.onFailure(vungleErrorLogError$vungle_ads_release);
                return;
            }
            return;
        }
        if (this.t == null) {
            com.vungle.ads.internal.presenter.w wVar = new com.vungle.ads.internal.presenter.w(d(), this, h0VarC, (com.vungle.ads.internal.platform.f) this.s.getValue());
            this.t = wVar;
            wVar.a(new com.vungle.ads.internal.presenter.a(nativeAd$adPlayCallback$1, f()));
        }
        com.vungle.ads.internal.presenter.w wVar2 = this.t;
        if (wVar2 != null) {
            LinkedHashMap linkedHashMap = this.u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("OM_SDK_DATA")) == null) {
                str = "";
            }
            wVar2.a(view, str);
        }
        n().a(view, new m1(this));
        com.vungle.ads.internal.presenter.w wVar3 = this.t;
        if (wVar3 != null) {
            wVar3.c();
        }
    }

    public final void a(View view) {
        N.m18278jtfZsNJMlC(view, "view");
        com.vungle.ads.internal.model.h0 h0VarC = c();
        if (h0VarC == null || !h0VarC.z()) {
            return;
        }
        view.setOnTouchListener(this.A);
    }
}
