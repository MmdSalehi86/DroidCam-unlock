package com.inmobi.media;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.webkit.URLUtil;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.fragment.app.zb.TmKfQlOa;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.inmobi.ads.listeners.MDga.pMSxj;
import com.inmobi.ads.rendering.InMobiInAppBrowserActivity;
import com.inmobi.media.C2801hb;
import com.inmobi.media.ads.network.common.model.InlineParams;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.inmobi.media.hb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2801hb {
    public static final /* synthetic */ int j = 0;
    public final Context a;
    public final C2827ib b;
    public final C2833ii c;
    public final Ya d;
    public final Eh e;
    public final C2930mb f;
    public final InterfaceC3213x9 g;
    public final WeakReference h;
    public int i;

    public /* synthetic */ C2801hb(Context context, C2827ib c2827ib, C3139ud c3139ud, Eh eh, C2930mb c2930mb, InterfaceC3213x9 interfaceC3213x9, int i) {
        this(context, c2827ib, null, (i & 8) != 0 ? null : c3139ud, eh, c2930mb, interfaceC3213x9, null);
    }

    public static /* synthetic */ C2775gb a(C2801hb c2801hb, String str, String str2, String str3, C2904lb c2904lb, int i) {
        if ((i & 8) != 0) {
            c2904lb = null;
        }
        return c2801hb.a(str, str2, str3, c2904lb, (i & 16) == 0);
    }

    public final C2775gb b(String str, String str2, String str3, C2904lb c2904lb) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).c("hb", "In processInMobiNativeBrowserScheme");
        }
        String queryParameter = Uri.parse(str3).getQueryParameter("url");
        if (queryParameter == null || queryParameter.length() == 0) {
            Ya ya = this.d;
            if (ya != null) {
                ya.a(str2, "Invalid URL", str);
            }
            InterfaceC3213x9 interfaceC3213x10 = this.g;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x10).c("hb", "InMobiNativeBrowserScheme url is Empty or null");
            }
            a(Za.e, c2904lb, (Integer) 8001);
            return new C2775gb(3, 8001);
        }
        if (c2904lb != null) {
            c2904lb.f = "EX_NATIVE";
        }
        boolean zA = AbstractC3105t5.a(str3, this.a, this.e, this.g);
        InterfaceC3213x9 interfaceC3213x11 = this.g;
        if (interfaceC3213x11 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x11).c("hb", "openDefaultApplication result = " + zA + " for url = " + str3);
        }
        if (zA) {
            a(Za.LPStartSuccess, c2904lb, (Integer) null);
            c(str, str2, str3);
            InterfaceC3213x9 interfaceC3213x12 = this.g;
            if (interfaceC3213x12 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x12).c("hb", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new C2775gb(1);
        }
        InterfaceC3213x9 interfaceC3213x13 = this.g;
        if (interfaceC3213x13 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x13).c("hb", "Trying appLinkOrDeepLinkHandled with urlEndpoint = " + queryParameter);
        }
        int iA = AbstractC3105t5.a(this.a, queryParameter, this.e, str, this.g);
        if (iA == 0 || iA == 1) {
            a(Za.LPStartSuccess, c2904lb, (Integer) null);
            c(str, str2, str3);
            InterfaceC3213x9 interfaceC3213x14 = this.g;
            if (interfaceC3213x14 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x14).c("hb", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new C2775gb(1);
        }
        Ya ya2 = this.d;
        if (ya2 != null) {
            ya2.a(str2, "Invalid URL", str);
        }
        InterfaceC3213x9 interfaceC3213x15 = this.g;
        if (interfaceC3213x15 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x15).c("hb", "processedResult = " + iA);
        }
        InterfaceC3213x9 interfaceC3213x16 = this.g;
        if (interfaceC3213x16 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x16).c("hb", "InmobiNativeBrowser scheme url handling failed");
        }
        a(Za.LPBrowserOpenFailed, c2904lb, Integer.valueOf(iA));
        return new C2775gb(2, Integer.valueOf(iA));
    }

    public final int c(String str, String str2, String str3, C2904lb c2904lb) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).a("hb", "In processInternalNativeRequest");
        }
        try {
            return d(str, str2, str3, c2904lb);
        } catch (Exception e) {
            Ya ya = this.d;
            if (ya != null) {
                ya.a(str2, "Unexpected error", "open");
            }
            Xb.a((byte) 1, pMSxj.tXziigeYJryfynt, "Failed to open URL SDK encountered unexpected error");
            InterfaceC3213x9 interfaceC3213x10 = this.g;
            if (interfaceC3213x10 == null) {
                return 9;
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x10).b("hb", "SDK encountered unexpected error in handling open() request from creative " + e.getMessage());
            return 9;
        }
    }

    public final int d(String str, String str2, String str3, C2904lb c2904lb) {
        String strA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).c("hb", "processOpenCCTRequest - url - " + str3);
        }
        if (c2904lb != null) {
            c2904lb.f = "IN_NATIVE";
        }
        if (str3 == null || (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str3, "http", false, 2, null) && !URLUtil.isValidUrl(str3))) {
            InterfaceC3213x9 interfaceC3213x10 = this.g;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x10).c("hb", str + " called with invalid url (" + str3 + ")");
            }
            Ya ya = this.d;
            if (ya != null) {
                ya.a(str2, "Invalid URL", str);
            }
            a(Za.e, c2904lb, (Integer) 3);
            return 3;
        }
        String strA2 = AbstractC2976o5.a(this.a);
        try {
            try {
                boolean z = this.b.c;
                if (strA2 != null && z) {
                    Y2 y2 = new Y2(str3, null, this.a, this.c, this.e, c2904lb, str);
                    C2924m5 c2924m5 = y2.e;
                    Context context = y2.f;
                    if (c2924m5.a == null && context != null && (strA = AbstractC2976o5.a(context)) != null) {
                        C2872k5 c2872k5 = new C2872k5(c2924m5);
                        c2924m5.b = c2872k5;
                        CustomTabsClient.m1681zyhKqkFVOX(context, strA, c2872k5);
                    }
                    InterfaceC3213x9 interfaceC3213x11 = this.g;
                    if (interfaceC3213x11 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                        ((C3239y9) interfaceC3213x11).c("hb", "Default and Internal Native handled successfully");
                    }
                    return 0;
                }
                InterfaceC3213x9 interfaceC3213x12 = this.g;
                if (interfaceC3213x12 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x12).a("hb", "ChromeCustomTab fallback to Embedded");
                }
                if (c2904lb != null) {
                    c2904lb.f = "IN_CUSTOM";
                }
                return a(str3, str, c2904lb);
            } catch (Exception e) {
                InterfaceC3213x9 interfaceC3213x13 = this.g;
                if (interfaceC3213x13 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x13).a("hb", "Exception occurred while opening External ", e);
                }
                return 9;
            }
        } catch (Exception unused) {
            int iA = F3.a(this.a, str3, this.e, str);
            if (iA != 0 && iA != 1) {
                return iA;
            }
            c(str, str2, str3);
            if (c2904lb != null) {
                c2904lb.f = "EX_NATIVE";
            }
            a(Za.LPStartSuccess, c2904lb, (Integer) null);
            return iA;
        }
    }

    public final int e(String str, String str2, String str3, C2904lb c2904lb) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).a("hb", "In processOpenExternalNativeRequest");
        }
        int iA = AbstractC3105t5.a(this.a, str3, this.e, str, this.g);
        if (iA != 0 && iA != 1) {
            return d(str, str2, str3, c2904lb);
        }
        if (c2904lb != null) {
            c2904lb.f = "EX_NATIVE";
        }
        a(Za.LPStartSuccess, c2904lb, (Integer) null);
        c(str, str2, str3);
        InterfaceC3213x9 interfaceC3213x10 = this.g;
        if (interfaceC3213x10 == null) {
            return 0;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
        ((C3239y9) interfaceC3213x10).c("hb", "External Native handled successfully");
        return 0;
    }

    public final void f(String str, String str2, String str3, C2904lb c2904lb) {
        String strEncode;
        try {
            try {
                try {
                    int iA = F3.a(this.a, str2, this.e, "openExternal");
                    if (iA != 0 && iA != 1) {
                        a(Za.LPBrowserOpenFailed, c2904lb, Integer.valueOf(iA));
                        Ya ya = this.d;
                        if (ya != null) {
                            try {
                                strEncode = URLEncoder.encode(str2, "UTF-8");
                                com.dev47apps.obsdroidcam.N.m18273ixm(strEncode);
                            } catch (UnsupportedEncodingException unused) {
                                strEncode = str2;
                            }
                            ya.a(str, "Cannot resolve URI (" + strEncode + ")", "openExternal");
                            return;
                        }
                        return;
                    }
                    a(Za.LPStartSuccess, c2904lb, (Integer) null);
                    c("openExternal", str, str2);
                } catch (ActivityNotFoundException e) {
                    e = e;
                    a(this, str, str2, str3, c2904lb, e);
                } catch (URISyntaxException e2) {
                    e = e2;
                    a(this, str, str2, str3, c2904lb, e);
                }
            } catch (NullPointerException e3) {
                a(this, str, str2, str3, c2904lb, e3);
            } catch (Exception e4) {
                a(Za.LPBrowserOpenFailed, c2904lb, (Integer) 9);
                Ya ya2 = this.d;
                if (ya2 != null) {
                    ya2.a(str, "Unexpected error", "openExternal");
                }
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                Xb.a((byte) 1, "hb", "Could not open URL SDK encountered an unexpected error");
                InterfaceC3213x9 interfaceC3213x9 = this.g;
                if (interfaceC3213x9 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x9).b("hb", "SDK encountered unexpected error in handling openExternal() request from creative " + e4.getMessage());
                }
            }
        } catch (ActivityNotFoundException e5) {
            e = e5;
        } catch (URISyntaxException e6) {
            e = e6;
        }
    }

    public C2801hb(Context context, C2827ib c2827ib, C2833ii c2833ii, Ya ya, Eh eh, C2930mb c2930mb, InterfaceC3213x9 interfaceC3213x9, WeakReference weakReference) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2827ib, "landingPageState");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eh, "redirectionValidator");
        this.a = context;
        this.b = c2827ib;
        this.c = c2833ii;
        this.d = ya;
        this.e = eh;
        this.f = c2930mb;
        this.g = interfaceC3213x9;
        this.h = weakReference;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:105:0x01da  */
    /* JADX WARN: Code duplicated, block: B:107:0x01de  */
    /* JADX WARN: Code duplicated, block: B:15:0x005c  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b0  */
    public final C2775gb a(String str, String str2, String str3, C2904lb c2904lb, boolean z) {
        C2904lb c2904lb2;
        int iC;
        InterfaceC3213x9 interfaceC3213x9;
        C2930mb c2930mb;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
        InterfaceC3213x9 interfaceC3213x10 = this.g;
        if (interfaceC3213x10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x10).c("hb", "processing URL - " + str3);
        }
        if (z) {
            c2904lb2 = null;
        } else if (c2904lb != null) {
            c2904lb2 = c2904lb;
        } else if (this.b.a || (c2930mb = this.f) == null) {
            c2904lb2 = null;
        } else {
            String strA = AbstractC2672cb.a(str3);
            int i = this.i + 1;
            this.i = i;
            c2904lb2 = new C2904lb(c2930mb, strA, i, SystemClock.elapsedRealtime());
        }
        a(Za.LPClickStart, c2904lb2, (Integer) null);
        if (str3 == null || str3.length() == 0) {
            C2904lb c2904lb3 = c2904lb2;
            InterfaceC3213x9 interfaceC3213x11 = this.g;
            if (interfaceC3213x11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x11).c("hb", "url is empty");
            }
            a(Za.e, c2904lb3, (Integer) 2);
            b(str, str2, str3);
            return new C2775gb(3, 2);
        }
        Uri uri = Uri.parse(str3);
        String scheme = uri.getScheme();
        if (scheme == null || scheme.length() == 0) {
            C2904lb c2904lb4 = c2904lb2;
            InterfaceC3213x9 interfaceC3213x12 = this.g;
            if (interfaceC3213x12 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x12).c("hb", "url scheme is empty");
            }
            a(Za.e, c2904lb4, (Integer) 4);
            b(str, str2, str3);
            return new C2775gb(3, 4);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b.b, "SKSTORE") && !z) {
            InterfaceC3213x9 interfaceC3213x13 = this.g;
            if (interfaceC3213x13 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x13).c("hb", "inline installer");
            }
            return a(str, str2, str3, (String) null, c2904lb2);
        }
        C2904lb c2904lb5 = c2904lb2;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(uri.getScheme(), "inmobinativebrowser")) {
            InterfaceC3213x9 interfaceC3213x14 = this.g;
            if (interfaceC3213x14 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x14).c("hb", "inmobi native browser scheme");
            }
            return b(str, str2, str3, c2904lb5);
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(uri.getScheme(), "inmobideeplink")) {
            InterfaceC3213x9 interfaceC3213x15 = this.g;
            if (interfaceC3213x15 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x15).c("hb", "inmobi deeplink scheme");
            }
            return a(str, str2, str3, c2904lb5);
        }
        if (J1.a(this.a, str3, this.e, str, this.g) || AbstractC3105t5.a(str3, this.a, this.e, this.g)) {
            InterfaceC3213x9 interfaceC3213x16 = this.g;
            if (interfaceC3213x16 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x16).c("hb", "appstore link");
            }
            c(str, str2, str3);
            if (c2904lb5 != null) {
                c2904lb5.f = "EX_NATIVE";
            }
            a(Za.LPStartSuccess, c2904lb5, (Integer) null);
            return new C2775gb(1);
        }
        com.dev47apps.obsdroidcam.N.m18273ixm(uri);
        if (!F3.a(uri)) {
            int iA = AbstractC3105t5.a(this.a, str3, this.e, str, this.g);
            if (c2904lb5 != null) {
                c2904lb5.f = "EX_NATIVE";
            }
            if (iA == 0 || iA == 1) {
                a(Za.LPStartSuccess, c2904lb5, (Integer) null);
                c(str, str2, str3);
                InterfaceC3213x9 interfaceC3213x17 = this.g;
                if (interfaceC3213x17 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x17).c("hb", "Deeplink url handled successfully");
                }
                return new C2775gb(1);
            }
            InterfaceC3213x9 interfaceC3213x18 = this.g;
            if (interfaceC3213x18 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x18).c("hb", "In processOpenRequest else");
            }
            b(str, str2, str3);
            a(Za.LPBrowserOpenFailed, c2904lb5, Integer.valueOf(iA));
            return new C2775gb(2, Integer.valueOf(iA));
        }
        InterfaceC3213x9 interfaceC3213x19 = this.g;
        if (interfaceC3213x19 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x19).c("hb", "http link");
        }
        C2827ib c2827ib = this.b;
        if (c2827ib.a) {
            return new C2775gb(0);
        }
        switch (c2827ib.b) {
            case "DEFAULT":
                InterfaceC3213x9 interfaceC3213x20 = this.g;
                if (interfaceC3213x20 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x20).c("hb", "default - internal native");
                }
                iC = c(str, str2, str3, c2904lb5);
                break;
            case "SKSTORE":
            case "EX_NATIVE":
                InterfaceC3213x9 interfaceC3213x21 = this.g;
                if (interfaceC3213x21 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x21).c("hb", "open external native");
                }
                iC = e(str, str2, str3, c2904lb5);
                break;
            case "IN_CUSTOM":
                InterfaceC3213x9 interfaceC3213x22 = this.g;
                if (interfaceC3213x22 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x22).c("hb", "open internal custom");
                }
                InterfaceC3213x9 interfaceC3213x23 = this.g;
                if (interfaceC3213x23 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x23).a("hb", "In processOpenInternalCustomRequest");
                }
                iC = a(str3, str, c2904lb5);
                if ((iC == 0 || iC == 1) && (interfaceC3213x9 = this.g) != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x9).c("hb", "Internal Custom handled successfully");
                }
                break;
            case "IN_NATIVE":
                InterfaceC3213x9 interfaceC3213x24 = this.g;
                if (interfaceC3213x24 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x24).c("hb", "default - internal native");
                }
                iC = c(str, str2, str3, c2904lb5);
                break;
            default:
                InterfaceC3213x9 interfaceC3213x25 = this.g;
                if (interfaceC3213x25 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x25).c("hb", "invalid scheme - open internal native");
                }
                iC = c(str, str2, str3, c2904lb5);
                break;
        }
        if (iC == 0 || iC == 1) {
            return new C2775gb(1);
        }
        if (c2904lb5 != null) {
            c2904lb5.f = this.b.b;
        }
        a(Za.LPBrowserOpenFailed, c2904lb5, Integer.valueOf(iC));
        return new C2775gb(2, Integer.valueOf(iC));
    }

    public final void c(String str, String str2, String str3) {
        Ya ya = this.d;
        if (ya != null) {
            ya.a();
        }
        Ya ya2 = this.d;
        if (ya2 != null) {
            ya2.b(str, str2, str3);
        }
    }

    public final void b(String str, String str2, String str3) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).c("hb", str + " called with invalid url (" + str3 + ")");
        }
        Ya ya = this.d;
        if (ya != null) {
            ya.a(str2, "Invalid URL", str);
        }
    }

    public final boolean a(String str, String str2, C2904lb c2904lb, U2 u2) {
        String strA;
        try {
            if (this.b.d && u2 != null) {
                String strA2 = AbstractC2976o5.a(this.a);
                if (strA2 != null) {
                    try {
                        boolean zB = Uf.b(Uf.a(R5.g()));
                        Class cls = Integer.TYPE;
                        if (zB) {
                            CustomTabsIntent.Builder.class.getDeclaredMethod("ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í", cls);
                        } else {
                            CustomTabsIntent.Builder.class.getDeclaredMethod("㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N", cls);
                        }
                        Y2 y2 = new Y2(str2, u2, this.a, this.c, this.e, c2904lb, str);
                        C2924m5 c2924m5 = y2.e;
                        Context context = y2.f;
                        if (c2924m5.a == null && context != null && (strA = AbstractC2976o5.a(context)) != null) {
                            C2872k5 c2872k5 = new C2872k5(c2924m5);
                            c2924m5.b = c2872k5;
                            CustomTabsClient.m1681zyhKqkFVOX(context, strA, c2872k5);
                        }
                        return true;
                    } catch (Error | Exception unused) {
                    }
                }
                InterfaceC3213x9 interfaceC3213x9 = this.g;
                if (interfaceC3213x9 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x9).c("hb", "Partial tabs not supported: packageName - " + strA2);
                }
            }
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x10 = this.g;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x10).c("hb", "Error while opening partial tab: " + e.getMessage());
            }
        }
        return false;
    }

    public final int a(String str, String str2, String str3, C2904lb c2904lb, U2 u2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
        if (str3 != null && str3.length() != 0) {
            Uri uri = Uri.parse(str3);
            String scheme = uri.getScheme();
            if (scheme != null && scheme.length() != 0) {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(uri.getScheme(), "inmobinativebrowser")) {
                    b(str, str2, str3, c2904lb);
                    return 2;
                }
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(uri.getScheme(), "inmobideeplink")) {
                    return a(str, str2, str3, c2904lb).a == 1 ? 2 : 4;
                }
                if (J1.a(this.a, str3, this.e, str, this.g) | AbstractC3105t5.a(str3, this.a, this.e, this.g)) {
                    c(str, str2, str3);
                    if (c2904lb != null) {
                        c2904lb.f = "EX_NATIVE";
                    }
                    a(Za.LPStartSuccess, c2904lb, (Integer) null);
                    return 2;
                }
                com.dev47apps.obsdroidcam.N.m18273ixm(uri);
                if (F3.a(uri) && a(str, str3, c2904lb, u2)) {
                    return 5;
                }
                if (F3.a(uri)) {
                    return 3;
                }
                int iA = AbstractC3105t5.a(this.a, str3, this.e, str, this.g);
                if (c2904lb != null) {
                    c2904lb.f = "EX_NATIVE";
                }
                if (iA != 0 && iA != 1) {
                    InterfaceC3213x9 interfaceC3213x9 = this.g;
                    if (interfaceC3213x9 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                        ((C3239y9) interfaceC3213x9).b("hb", "CustomExpand handling failed");
                    }
                    a(Za.j, c2904lb, (Integer) null);
                    return 4;
                }
                c(str, str2, str3);
                a(Za.LPStartSuccess, c2904lb, (Integer) null);
                InterfaceC3213x9 interfaceC3213x10 = this.g;
                if (interfaceC3213x10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x10).c("hb", "Deeplink url handled successfully");
                }
                return 2;
            }
            b(str, str2, str3);
            a(Za.e, c2904lb, (Integer) 4);
            return 1;
        }
        b(str, str2, str3);
        a(Za.e, c2904lb, (Integer) 2);
        return 1;
    }

    public final C2775gb a(String str, String str2, String str3, C2904lb c2904lb) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).a("hb", "In processInMobiDeepLinkScheme");
        }
        Uri uri = Uri.parse(str3);
        int iA = a(str, uri.getQueryParameter("primaryUrl"), uri.getQueryParameter("primaryTrackingUrl"));
        if (iA != 0 && iA != 1) {
            int iA2 = a(str, uri.getQueryParameter("fallbackUrl"), uri.getQueryParameter("fallbackTrackingUrl"));
            if (c2904lb != null) {
                c2904lb.f = "EX_NATIVE";
            }
            if (iA2 != 0 && iA2 != 1) {
                Ya ya = this.d;
                if (ya != null) {
                    ya.a(str2, "Invalid URL", str);
                }
                InterfaceC3213x9 interfaceC3213x10 = this.g;
                if (interfaceC3213x10 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x10).c("hb", "InMobiDeepLinkScheme Fallback Url handling failed");
                }
                a(Za.LPBrowserOpenFailed, c2904lb, Integer.valueOf(iA2));
                return new C2775gb(2, Integer.valueOf(iA2));
            }
            InterfaceC3213x9 interfaceC3213x11 = this.g;
            if (interfaceC3213x11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x11).c("hb", "InMobiDeepLinkScheme Fallback Url handled successfully");
            }
            a(Za.LPStartSuccess, c2904lb, (Integer) null);
            c(str, str2, str3);
            return new C2775gb(1);
        }
        InterfaceC3213x9 interfaceC3213x12 = this.g;
        if (interfaceC3213x12 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x12).c("hb", "InMobiDeepLinkScheme Primary Url handled successfully");
        }
        if (c2904lb != null) {
            c2904lb.f = "EX_NATIVE";
        }
        a(Za.LPStartSuccess, c2904lb, (Integer) null);
        c(str, str2, str3);
        return new C2775gb(1);
    }

    public final int a(String str, String str2, String str3) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).c("hb", "inMobiDeepLinkSchemeUrlHandled - url - " + str2 + " trackingUrl " + str3);
        }
        if (str2 != null && str2.length() != 0) {
            if (AbstractC3105t5.a(str2, this.a, this.e, this.g)) {
                if (N3.a(str3)) {
                    E3 e3 = E3.a;
                    com.dev47apps.obsdroidcam.N.m18273ixm(str3);
                    InterfaceC3213x9 interfaceC3213x10 = this.g;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "url");
                    E3.a(str3, true, interfaceC3213x10);
                } else {
                    InterfaceC3213x9 interfaceC3213x11 = this.g;
                    if (interfaceC3213x11 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                        ((C3239y9) interfaceC3213x11).b("hb", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                    }
                }
                InterfaceC3213x9 interfaceC3213x12 = this.g;
                if (interfaceC3213x12 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x12).c("hb", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
                }
                return 0;
            }
            int iA = AbstractC3105t5.a(this.a, str2, this.e, str, this.g);
            if (iA != 0 && iA != 1) {
                InterfaceC3213x9 interfaceC3213x13 = this.g;
                if (interfaceC3213x13 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x13).c("hb", "InMobiDeepLinkScheme scheme applink/http url handling failed");
                }
                return iA;
            }
            if (N3.a(str3)) {
                E3 e4 = E3.a;
                com.dev47apps.obsdroidcam.N.m18273ixm(str3);
                InterfaceC3213x9 interfaceC3213x14 = this.g;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "url");
                E3.a(str3, true, interfaceC3213x14);
            } else {
                InterfaceC3213x9 interfaceC3213x15 = this.g;
                if (interfaceC3213x15 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                    ((C3239y9) interfaceC3213x15).b("hb", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                }
            }
            InterfaceC3213x9 interfaceC3213x16 = this.g;
            if (interfaceC3213x16 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x16).c("hb", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
            }
            return 0;
        }
        InterfaceC3213x9 interfaceC3213x17 = this.g;
        if (interfaceC3213x17 == null) {
            return 2;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
        ((C3239y9) interfaceC3213x17).b("hb", "InMobiDeepLinkScheme url is Empty or null");
        return 2;
    }

    public final int a(String str, String str2, C2904lb c2904lb) {
        C2904lb c2904lbA;
        C2904lb c2904lbA2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "api");
        if (c2904lb != null) {
            c2904lb.f = "IN_CUSTOM";
        }
        int length = str.length();
        String str3 = TmKfQlOa.ftGwPSL;
        if (length == 0) {
            InterfaceC3213x9 interfaceC3213x9 = this.g;
            if (interfaceC3213x9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
                ((C3239y9) interfaceC3213x9).b(str3, "processOpenEmbeddedRequest failed due to empty URL");
            }
            a(Za.e, c2904lb, (Integer) null);
            return 2;
        }
        Uri uri = Uri.parse(str);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri, FVRkcAUBdBL.MyWm);
        if (F3.a(uri)) {
            Intent intent = new Intent(this.a, (Class<?>) InMobiInAppBrowserActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", str);
            intent.putExtra("viewTouchTimestamp", this.e.getViewTouchTimestamp());
            if (c2904lb != null) {
                c2904lbA = C2904lb.a(c2904lb);
                Za za = Za.LPClickStart;
                c2904lbA.e = 2;
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            } else {
                c2904lbA = null;
            }
            intent.putExtra("lpTelemetryControlInfo", c2904lbA);
            if (c2904lb != null) {
                c2904lbA2 = C2904lb.a(c2904lb);
                Za za2 = Za.LPClickStart;
                c2904lbA2.e = 2;
                com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            } else {
                c2904lbA2 = null;
            }
            intent.putExtra("lpTelemetryControlInfo", c2904lbA2);
            InterfaceC3213x9 interfaceC3213x10 = this.g;
            if (interfaceC3213x10 != null) {
                String string = UUID.randomUUID().toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                HashMap map = Y8.a;
                String string2 = string.toString();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string2, "key");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC3213x10, "obj");
                Y8.a.put(string2, new WeakReference(interfaceC3213x10));
                intent.putExtra("loggerCacheKey", string.toString());
            }
            Ya ya = this.d;
            if (ya != null) {
                ya.a(intent);
            }
            a(Za.LPStartSuccess, c2904lb, (Integer) null);
            Ya ya2 = this.d;
            if (ya2 == null) {
                return 1;
            }
            ya2.b(null, null, str);
            return 1;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.g;
        if (interfaceC3213x11 == null) {
            return 10;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "TAG");
        ((C3239y9) interfaceC3213x11).b(str3, NucPvexsjct.wDOmKApSNTIpao + str);
        return 10;
    }

    public final C2775gb a(String str, String str2, String str3, String str4, C2904lb c2904lb) {
        Activity fullScreenActivity;
        AbstractC2749fb c2698db;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).a("hb", "inline installer called with clickThroughUrl: " + str3 + ", inlineInstallUrl: " + str4);
        }
        if (c2904lb != null) {
            c2904lb.f = "SKSTORE";
        }
        InlineParams inlineParams = this.b.e;
        if (inlineParams == null) {
            c2698db = new C2698db(8700);
        } else {
            WeakReference weakReference = this.h;
            if (weakReference == null || (gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) weakReference.get()) == null) {
                fullScreenActivity = null;
            } else {
                fullScreenActivity = gestureDetectorOnGestureListenerC3222xi.getFullScreenActivity();
                if (fullScreenActivity == null) {
                    fullScreenActivity = gestureDetectorOnGestureListenerC3222xi.getBannerHolderActivity().get();
                }
            }
            String targetBundleId = inlineParams.getTargetBundleId();
            if (!N3.a(str4)) {
                str4 = inlineParams.getUrl();
            }
            if (targetBundleId == null || targetBundleId.length() == 0) {
                c2698db = new C2698db(8702);
            } else if (fullScreenActivity == null) {
                c2698db = new C2698db(8704);
            } else if (str4 != null && str4.length() != 0) {
                String string = Uri.parse(str4).buildUpon().appendQueryParameter("id", targetBundleId).build().toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                c2698db = new C2723eb(fullScreenActivity, string);
            } else {
                c2698db = new C2698db(2);
            }
        }
        if (c2698db instanceof C2723eb) {
            return a(str, str2, c2904lb, str3, (C2723eb) c2698db, inlineParams != null ? inlineParams.getPingMode() : 2);
        }
        if (c2698db instanceof C2698db) {
            return a(str3, str, str2, c2904lb, ((C2698db) c2698db).a);
        }
        throw new C0572ea();
    }

    public final C2775gb a(String str, String str2, String str3, C2904lb c2904lb, int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).a("hb", "Executing inline installer fallback flow for URL: " + str);
        }
        a(i, c2904lb);
        if (c2904lb != null) {
            c2904lb.f = "EX_NATIVE";
        }
        if (str != null && str.length() != 0) {
            if (J1.a(this.a, str, this.e, str2, this.g)) {
                a(Za.LPStartSuccess, c2904lb, (Integer) null);
                c(str2, str3, str);
                return new C2775gb(1);
            }
            if (AbstractC3105t5.a(str, this.a, this.e, this.g)) {
                a(Za.LPStartSuccess, c2904lb, (Integer) null);
                c(str2, str3, str);
                return new C2775gb(1);
            }
            int iE = e(str2, str3, str, c2904lb);
            if (iE != 0 && iE != 1) {
                a(Za.LPBrowserOpenFailed, c2904lb, Integer.valueOf(iE));
                Ya ya = this.d;
                if (ya != null) {
                    ya.a(str3, "Launch failed", str2);
                }
                return new C2775gb(2, Integer.valueOf(iE));
            }
            return new C2775gb(1);
        }
        a(Za.LPBrowserOpenFailed, c2904lb, (Integer) 2);
        Ya ya2 = this.d;
        if (ya2 != null) {
            ya2.a(str3, "Launch failed", str2);
        }
        return new C2775gb(2, 2);
    }

    public final C2775gb a(String str, String str2, C2904lb c2904lb, String str3, C2723eb c2723eb, int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).a("hb", "Executing inline installer flow for URL: " + str3);
        }
        int iA = F3.a(c2723eb);
        if (iA != 0 && iA != 1) {
            InterfaceC3213x9 interfaceC3213x10 = this.g;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x10).a("hb", "Inline installer launch failed; executing fallback for URL: " + str3 + ", errorCode: " + iA);
            }
            return a(str3, str, str2, c2904lb, iA);
        }
        if (str3 != null) {
            InterfaceC3213x9 interfaceC3213x11 = this.g;
            if (interfaceC3213x11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
                ((C3239y9) interfaceC3213x11).a("hb", "Inline installer launch succeeded for URL: " + str3);
            }
            if (i != 0) {
                if (i != 1) {
                    E3 e3 = E3.a;
                    InterfaceC3213x9 interfaceC3213x12 = this.g;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "url");
                    Ug.a(Rg.REGULAR, new C3207x3(str3, true, interfaceC3213x12, null));
                } else {
                    E3 e4 = E3.a;
                    InterfaceC3213x9 interfaceC3213x13 = this.g;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "url");
                    E3.a(str3, true, interfaceC3213x13);
                }
            }
        }
        a(Za.LPStartSuccess, c2904lb, (Integer) null);
        Ya ya = this.d;
        if (ya != null) {
            ya.b(str, str2, str3);
        }
        return new C2775gb(1);
    }

    public final void a(int i, C2904lb c2904lb) {
        Object objM17575EcrQTnpuWeUzy;
        InterfaceC3213x9 interfaceC3213x9;
        C2930mb c2930mb;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            if (c2904lb == null || (c2930mb = c2904lb.a) == null) {
                c2930mb = this.f;
            }
            Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Integer.valueOf(i)));
            if (c2930mb != null) {
                mapM19178lCixm.put("plType", c2930mb.c);
                mapM19178lCixm.put("impressionId", c2930mb.b);
                mapM19178lCixm.put("plId", Long.valueOf(c2930mb.a));
                mapM19178lCixm.put("adType", c2930mb.d);
                mapM19178lCixm.put("markupType", c2930mb.e);
                mapM19178lCixm.put("creativeType", c2930mb.f);
                mapM19178lCixm.put("metadataBlob", c2930mb.g);
                mapM19178lCixm.put("isRewarded", Boolean.valueOf(c2930mb.h));
            }
            if (c2904lb != null) {
                String str = c2904lb.f;
                if (str == null) {
                    str = c2904lb.a.i;
                }
                mapM19178lCixm.put("trigger", str);
                mapM19178lCixm.put("urlType", c2904lb.b);
                long j2 = c2904lb.d;
                if (j2 != 0) {
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
                    mapM19178lCixm.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
                }
            }
            mapM19178lCixm.put("networkType", F5.g());
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("InlineInstallFailed", mapM19178lCixm, EnumC3276zk.SDK);
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY == null || (interfaceC3213x9 = this.g) == null) {
            return;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
        ((C3239y9) interfaceC3213x9).b("hb", FVRkcAUBdBL.DIxdFto + thM17583oBRSAaY.getMessage());
    }

    public static final void a(C2801hb c2801hb, String str, String str2, String str3, C2904lb c2904lb, Exception exc) {
        InterfaceC3213x9 interfaceC3213x9 = c2801hb.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("hb", "TAG");
            ((C3239y9) interfaceC3213x9).b("hb", "Error message in processing openExternal: " + exc.getMessage());
        }
        Ya ya = c2801hb.d;
        if (ya != null) {
            try {
                String strEncode = URLEncoder.encode(str2, "UTF-8");
                com.dev47apps.obsdroidcam.N.m18273ixm(strEncode);
                str2 = strEncode;
            } catch (UnsupportedEncodingException unused) {
            }
            ya.a(str, "Cannot resolve URI (" + str2 + ")", "openExternal");
        }
        if (str3 != null) {
            c2801hb.f(str, str3, null, c2904lb);
        }
    }

    public final void a(Za za, C2904lb c2904lb, Integer num) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za, "funnelState");
        AbstractC2672cb.a(za, c2904lb, num, new InterfaceC1999vIEcrQ() { // from class: com.dev47apps.obsdroidcam.fx
            @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
            public final Object invoke(Object obj, Object obj2) {
                return C2801hb.a(this.f19027hKqkFVOX, (String) obj, (Map) obj2);
            }
        });
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2801hb c2801hb, String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        Ya ya = c2801hb.d;
        if (ya != null) {
            ya.a(str, map);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
