package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1959MlCi;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.V4;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.p0;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.r1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public final Context a;
    public final x b;
    public final h0 c;
    public final com.vungle.ads.internal.platform.f d;
    public Long e;
    public a f;
    public final InterfaceC1049p2 g;
    public AlertDialog h;
    public final InterfaceC1049p2 i;
    public final LinkedHashMap j;
    public final Map k;
    public final LinkedHashMap l;
    public final Map m;
    public com.vungle.ads.internal.omsdk.b n;
    public p0 o;

    public w(Context context, r1 r1Var, h0 h0Var, com.vungle.ads.internal.platform.f fVar) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(r1Var, "delegate");
        N.m18278jtfZsNJMlC(h0Var, "advertisement");
        N.m18278jtfZsNJMlC(fVar, "platform");
        this.a = context;
        this.b = r1Var;
        this.c = h0Var;
        this.d = fVar;
        this.g = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new v(context));
        this.i = AbstractC1274u2.m21561zyhKqkFVOX(new t(this));
        this.j = new LinkedHashMap();
        Boolean bool = Boolean.TRUE;
        this.k = V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("video.mute", bool), AbstractC1393wn.m21734zyhKqkFVOX("video.unmute", bool));
        this.l = new LinkedHashMap();
        this.m = V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX(8, bool), AbstractC1393wn.m21734zyhKqkFVOX(9, bool), AbstractC1393wn.m21734zyhKqkFVOX(10, bool));
        this.o = new p0(context, h0Var);
    }

    public final com.vungle.ads.internal.util.s a() {
        return (com.vungle.ads.internal.util.s) this.i.getValue();
    }

    public final com.vungle.ads.internal.network.r b() {
        return (com.vungle.ads.internal.network.r) this.g.getValue();
    }

    public final void c() {
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.k()) {
            PrivacyManager.INSTANCE.getClass();
            if (N.m18265EcrQTnpuWeUzy(AppLovinMediationProvider.UNKNOWN, PrivacyManager.b())) {
                d();
            }
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.a("start", null, ((r1) this.b).q());
        }
        this.e = Long.valueOf(System.currentTimeMillis());
    }

    public final void d() {
        PrivacyManager.INSTANCE.getClass();
        PrivacyManager.a("opted_out_by_timeout", "vungle_modal", null);
        if (!(this.a instanceof Activity)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("NativeAdPresenter", "We can not show GDPR dialog with application context.");
            return;
        }
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.aD
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                com.vungle.ads.internal.presenter.w.a(this.f18417hKqkFVOX, dialogInterface, i);
            }
        };
        ConfigManager.INSTANCE.getClass();
        String strJ = ConfigManager.j();
        String strI = ConfigManager.i();
        String strG = ConfigManager.g();
        String strH = ConfigManager.h();
        Context context = this.a;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(context, ((Activity) context).getApplicationInfo().theme));
        if (strJ != null && strJ.length() != 0) {
            builder.setTitle(strJ);
        }
        if (strI != null && strI.length() != 0) {
            builder.setMessage(strI);
        }
        builder.setPositiveButton(strG, onClickListener);
        builder.setNegativeButton(strH, onClickListener);
        builder.setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.dev47apps.obsdroidcam.bD
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                com.vungle.ads.internal.presenter.w.a(this.f18467hKqkFVOX, dialogInterface);
            }
        });
        this.h = alertDialogCreate;
        alertDialogCreate.show();
    }

    public final void a(a aVar) {
        this.f = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x011c  */
    public final void a(String str, String str2, String str3) {
        List listB;
        a aVar;
        N.m18278jtfZsNJMlC(str, "action");
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("NativeAdPresenter", "processCommand: action=" + str + " event=" + str2 + " value=" + str3);
        int iHashCode = str.hashCode();
        if (iHashCode != -511324706) {
            if (iHashCode != 3566511) {
                if (iHashCode == 1427818632 && str.equals("download")) {
                    a("tpat", "clickUrl", (String) null);
                    a("tpat", "cta_url", str3);
                    com.vungle.ads.internal.model.i iVarK = this.c.k();
                    String str4 = iVarK != null ? iVarK.f : null;
                    boolean zA = com.vungle.ads.internal.util.l.a(str4, str3, this.a, a(), new u(str4, this));
                    a aVar2 = this.f;
                    if (aVar2 != null) {
                        aVar2.a("open", "adClick", ((r1) this.b).q());
                    }
                    if (!zA || (aVar = this.f) == null) {
                        return;
                    }
                    aVar.a("open", "adLeftApplication", ((r1) this.b).q());
                    return;
                }
            } else if (str.equals("tpat")) {
                if (str2 != null && str2.length() != 0) {
                    Object obj = this.k.get(str2);
                    Boolean bool = Boolean.TRUE;
                    if (!N.m18265EcrQTnpuWeUzy(obj, bool) && N.m18265EcrQTnpuWeUzy(this.j.get(str2), bool)) {
                        com.vungle.ads.internal.util.t.a("NativeAdPresenter", "Ignore this already fired TPAT: " + str2);
                        return;
                    }
                    this.j.put(str2, bool);
                    int iHashCode2 = str2.hashCode();
                    if (iHashCode2 != -2125915830) {
                        if (iHashCode2 != -747709511) {
                            if (iHashCode2 == 1082060480 && str2.equals("cta_url")) {
                                listB = str3 != null ? AbstractC1959MlCi.m24248RSAaYb(str3) : null;
                            } else {
                                listB = h0.a(this.c, str2, (String) null, 6);
                            }
                        } else if (str2.equals("video.length")) {
                            listB = h0.a(this.c, str2, str3, 4);
                        } else {
                            listB = h0.a(this.c, str2, (String) null, 6);
                        }
                    } else if (!str2.equals("checkpoint.0")) {
                        listB = h0.a(this.c, str2, (String) null, 6);
                    } else {
                        listB = this.c.b(str2, ((com.vungle.ads.internal.platform.c) this.d).e(), String.valueOf(((com.vungle.ads.internal.platform.c) this.d).k()));
                    }
                    if (listB != null && !listB.isEmpty()) {
                        Iterator it = listB.iterator();
                        while (it.hasNext()) {
                            b().a(new com.vungle.ads.internal.network.p((String) it.next()).b(str2).a(a()).a(), false);
                        }
                    } else {
                        new TpatError(Sdk.SDKError.Reason.INVALID_TPAT_KEY, "Empty urls for tpat: " + str2 + " value=" + str3).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                    }
                    if (N.m18265EcrQTnpuWeUzy(str2, "checkpoint.0")) {
                        AnalyticsClient.a(AnalyticsClient.INSTANCE, new m2(Sdk.SDKMetric.SDKMetricType.AD_START_EVENT), a(), 4);
                        a aVar3 = this.f;
                        if (aVar3 != null) {
                            aVar3.a("adViewed", null, ((r1) this.b).q());
                            return;
                        }
                        return;
                    }
                    return;
                }
                new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key").setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                return;
            }
        } else if (str.equals("openPrivacy")) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, new m2(Sdk.SDKMetric.SDKMetricType.PRIVACY_URL_OPENED), a(), 4);
            if (str3 != null) {
                if (com.vungle.ads.internal.util.n.a(str3)) {
                    if (com.vungle.ads.internal.util.l.a(null, str3, this.a, a(), null)) {
                        a aVar4 = this.f;
                        if (aVar4 != null) {
                            aVar4.a("open", "adLeftApplication", ((r1) this.b).q());
                            return;
                        }
                        return;
                    }
                    new PrivacyUrlError(str3).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                new PrivacyUrlError(str3).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                return;
            }
            return;
        }
        com.vungle.ads.internal.util.t.c("NativeAdPresenter", "Unknown native ad action: " + str);
    }

    public final void a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("NativeAdPresenter", "user interaction on Native ad");
            this.o.a(motionEvent);
        }
    }

    public static final void a(w wVar, DialogInterface dialogInterface, int i) {
        String value;
        N.m18278jtfZsNJMlC(wVar, "this$0");
        if (i == -2) {
            value = PrivacyConsent.OPT_OUT.getValue();
        } else if (i != -1) {
            value = "opted_out_by_timeout";
        } else {
            value = PrivacyConsent.OPT_IN.getValue();
        }
        PrivacyManager.INSTANCE.getClass();
        PrivacyManager.a(value, "vungle_modal", null);
        wVar.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.k()) {
            if (N.m18265EcrQTnpuWeUzy(DkmxfR.imKyrwmXe, PrivacyManager.b())) {
                wVar.d();
            }
        }
    }

    public static final void a(w wVar, DialogInterface dialogInterface) {
        N.m18278jtfZsNJMlC(wVar, "this$0");
        wVar.h = null;
    }

    public final void a(View view, String str) {
        N.m18278jtfZsNJMlC(view, "view");
        N.m18278jtfZsNJMlC(str, "omSdkData");
        boolean zC = this.c.C();
        if (str.length() <= 0 || !zC) {
            return;
        }
        String strA = ((com.vungle.ads.internal.omsdk.c) AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new s(this.a)).getValue()).a();
        if (strA != null) {
            com.vungle.ads.internal.omsdk.b bVar = new com.vungle.ads.internal.omsdk.b(str, strA, ((r1) this.b).t());
            bVar.a(view);
            this.n = bVar;
        }
    }

    public final void a(int i, Map map) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("NativeAdPresenter", "onOMEvent: event=" + i + " value=" + map);
        Object obj = this.m.get(Integer.valueOf(i));
        Boolean bool = Boolean.TRUE;
        if (!N.m18265EcrQTnpuWeUzy(obj, bool) && N.m18265EcrQTnpuWeUzy(this.l.get(Integer.valueOf(i)), bool)) {
            com.vungle.ads.internal.util.t.a("NativeAdPresenter", "Ignore this already fired om event: " + i);
        }
        this.l.put(Integer.valueOf(i), bool);
        switch (i) {
            case 1:
                com.vungle.ads.internal.omsdk.b bVar = this.n;
                if (bVar != null) {
                    bVar.d();
                }
                break;
            case 2:
                com.vungle.ads.internal.omsdk.b bVar2 = this.n;
                if (bVar2 != null) {
                    bVar2.c();
                }
                break;
            case 3:
                com.vungle.ads.internal.omsdk.b bVar3 = this.n;
                if (bVar3 != null) {
                    bVar3.b();
                }
                break;
            case 4:
                Object obj2 = map != null ? map.get("OM_KEY_DURATION") : null;
                Number number = obj2 instanceof Number ? (Number) obj2 : null;
                float fFloatValue = number != null ? number.floatValue() : 0.0f;
                Object obj3 = map != null ? map.get("OM_KEY_VOLUME") : null;
                Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
                float fFloatValue2 = number2 != null ? number2.floatValue() : 0.0f;
                com.vungle.ads.internal.omsdk.b bVar4 = this.n;
                if (bVar4 != null) {
                    bVar4.a(fFloatValue, fFloatValue2);
                }
                break;
            case 5:
            case 6:
            case 7:
                com.vungle.ads.internal.omsdk.b bVar5 = this.n;
                if (bVar5 != null) {
                    bVar5.a(i);
                }
                break;
            case 8:
                com.vungle.ads.internal.omsdk.b bVar6 = this.n;
                if (bVar6 != null) {
                    bVar6.e();
                }
                break;
            case 9:
                com.vungle.ads.internal.omsdk.b bVar7 = this.n;
                if (bVar7 != null) {
                    bVar7.a(true);
                }
                break;
            case 10:
                com.vungle.ads.internal.omsdk.b bVar8 = this.n;
                if (bVar8 != null) {
                    bVar8.a(false);
                }
                break;
            case 11:
                com.vungle.ads.internal.omsdk.b bVar9 = this.n;
                if (bVar9 != null) {
                    bVar9.a();
                }
                break;
        }
    }
}
