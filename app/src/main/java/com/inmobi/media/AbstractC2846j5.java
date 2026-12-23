package com.inmobi.media;

import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;

/* JADX INFO: renamed from: com.inmobi.media.j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2846j5 {
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public static void a(Context context, CustomTabsIntent customTabsIntent, Uri uri, C2833ii c2833ii, C2904lb c2904lb, Eh eh, String str) {
        int iA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(customTabsIntent, "customTabsIntent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uri, "uri");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eh, "redirectionValidator");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
        String strA = AbstractC2976o5.a(context);
        try {
            try {
                if (strA == null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m5", "access$getLOG_TAG$cp(...)");
                    if (c2833ii != null) {
                        String string = uri.toString();
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "url");
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
                        c2833ii.a.getLandingPageHandler().a(string, str, c2904lb);
                        return;
                    }
                    return;
                }
                customTabsIntent.f1937zyhKqkFVOX.setFlags(268435456);
                customTabsIntent.f1937zyhKqkFVOX.setPackage(strA);
                customTabsIntent.m1697zyhKqkFVOX(context, uri);
                if (c2904lb != null) {
                    c2904lb.f = "IN_NATIVE";
                }
                if (c2833ii != null) {
                    O2.a(c2833ii, Za.LPStartSuccess, c2904lb);
                }
            } catch (Exception unused) {
                String string2 = uri.toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
                iA = F3.a(context, string2, eh, str);
                if (c2904lb != null) {
                    c2904lb.f = "EX_NATIVE";
                }
                if (iA != 0 || iA == 1) {
                    if (c2833ii != null) {
                        O2.a(c2833ii, Za.LPStartSuccess, c2904lb);
                    }
                } else if (c2833ii != null) {
                    Za za = Za.LPBrowserOpenFailed;
                    Integer numValueOf = Integer.valueOf(iA);
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za, "landingPageFunnelState");
                    c2833ii.a.getLandingPageHandler().a(za, c2904lb, numValueOf);
                }
            }
        } catch (Exception unused2) {
            iA = 9;
            if (c2904lb != null) {
                c2904lb.f = "EX_NATIVE";
            }
            if (iA != 0) {
            }
            if (c2833ii != null) {
                O2.a(c2833ii, Za.LPStartSuccess, c2904lb);
            }
        }
    }
}
