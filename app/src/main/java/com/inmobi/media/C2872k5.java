package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;

/* JADX INFO: renamed from: com.inmobi.media.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2872k5 extends CustomTabsServiceConnection {
    public final /* synthetic */ C2924m5 a;

    public C2872k5(C2924m5 c2924m5) {
        this.a = c2924m5;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(componentName, "name");
        this.a.a = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // androidx.browser.customtabs.CustomTabsServiceConnection
    public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        int iA;
        C2904lb c2904lb;
        C2833ii c2833ii;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(componentName, "name");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(customTabsClient, "client");
        C2924m5 c2924m5 = this.a;
        c2924m5.a = customTabsClient;
        Y2 y2 = c2924m5.c;
        if (y2 != null) {
            try {
                C2924m5 c2924m6 = y2.e;
                CustomTabsSession customTabsSessionM1685oBRSAaY = c2924m6.d;
                if (customTabsSessionM1685oBRSAaY == null) {
                    CustomTabsClient customTabsClient2 = c2924m6.a;
                    customTabsSessionM1685oBRSAaY = customTabsClient2 != null ? customTabsClient2.m1685oBRSAaY(new C2898l5(c2924m6)) : null;
                    c2924m6.d = customTabsSessionM1685oBRSAaY;
                }
                if (customTabsSessionM1685oBRSAaY != null) {
                    Bundle bundle = Bundle.EMPTY;
                    if (customTabsSessionM1685oBRSAaY.m1761puWeUzyhK(bundle)) {
                        customTabsSessionM1685oBRSAaY.m1759qkFVOXoB(y2.a(), bundle);
                    }
                }
            } catch (Throwable unused) {
            }
            try {
                try {
                    Uri uri = Uri.parse(y2.a);
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri, "Uri.parse(this)");
                    y2.a(uri);
                } catch (Exception unused2) {
                    iA = 9;
                    c2904lb = y2.c;
                    if (c2904lb != null) {
                        c2904lb.f = "EX_NATIVE";
                    }
                    if (iA != 0 || iA == 1) {
                        c2833ii = (C2833ii) y2.i.get();
                        if (c2833ii != null) {
                            O2.a(c2833ii, Za.LPStartSuccess, y2.c);
                        }
                    }
                    C2833ii c2833ii2 = (C2833ii) y2.i.get();
                    if (c2833ii2 != null) {
                        Za za = Za.LPBrowserOpenFailed;
                        C2904lb c2904lb2 = y2.c;
                        Integer numValueOf = Integer.valueOf(iA);
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za, "landingPageFunnelState");
                        c2833ii2.a.getLandingPageHandler().a(za, c2904lb2, numValueOf);
                    }
                }
            } catch (Throwable unused3) {
                Context context = y2.f;
                String str = y2.a;
                Object obj = y2.j.get();
                com.dev47apps.obsdroidcam.N.m18273ixm(obj);
                iA = F3.a(context, str, (Eh) obj, y2.d);
                c2904lb = y2.c;
                if (c2904lb != null) {
                    c2904lb.f = "EX_NATIVE";
                }
                if (iA != 0) {
                }
                c2833ii = (C2833ii) y2.i.get();
                if (c2833ii != null) {
                    O2.a(c2833ii, Za.LPStartSuccess, y2.c);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        C2924m5 c2924m5 = this.a;
        c2924m5.a = null;
        Y2 y2 = c2924m5.c;
        if (y2 != null) {
            C2904lb c2904lb = y2.c;
            if (c2904lb != null) {
                c2904lb.f = "IN_NATIVE";
            }
            C2833ii c2833ii = (C2833ii) y2.i.get();
            if (c2833ii != null) {
                Za za = Za.LPBrowserOpenFailed;
                C2904lb c2904lb2 = y2.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za, "landingPageFunnelState");
                c2833ii.a.getLandingPageHandler().a(za, c2904lb2, (Integer) 8009);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(componentName, "name");
        this.a.a = null;
    }
}
