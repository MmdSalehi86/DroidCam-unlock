package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public abstract class J1 {
    public static boolean a(Context context, String str, Eh eh, String str2, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eh, "redirectionValidator");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "api");
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("AppstoreLinkHandler", "In appStoreLinkHandled");
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        if (str.length() != 0) {
            Uri uri = Uri.parse(str);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("market", uri.getScheme()) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("play.google.com", uri.getHost()) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("market.android.com", uri.getHost())) {
                Uri uri2 = Uri.parse(str);
                if (context != null) {
                    try {
                        context.getPackageManager().getPackageInfo("com.android.vending", 0);
                        if (!eh.c()) {
                            eh.a("EX_" + str2);
                            return false;
                        }
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", uri2);
                            intent.setPackage("com.android.vending");
                            intent.addFlags(268435456);
                            context.startActivity(intent);
                            if (interfaceC3213x9 != null) {
                                ((C3239y9) interfaceC3213x9).c("AppstoreLinkHandler", "Playstore link handled successfully");
                            }
                            return true;
                        } catch (IllegalArgumentException e) {
                            if (interfaceC3213x9 != null) {
                                ((C3239y9) interfaceC3213x9).c("AppstoreLinkHandler", "IllegalArgumentException: Processing appStoreLinkHandling: " + e.getMessage());
                            }
                            return false;
                        } catch (Exception e2) {
                            if (interfaceC3213x9 != null) {
                                ((C3239y9) interfaceC3213x9).c("AppstoreLinkHandler", "ActivityNotFoundException: Processing appStoreLinkHandling: " + e2.getMessage());
                            }
                            return false;
                        }
                    } catch (PackageManager.NameNotFoundException e3) {
                        e3.printStackTrace();
                    }
                }
                int iA = AbstractC3105t5.a(context, str, eh, str2, interfaceC3213x9);
                if (iA != 0 && iA != 1) {
                    return false;
                }
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).c("AppstoreLinkHandler", "Playstore link handled successfully");
                }
                return true;
            }
        }
        return false;
    }
}
