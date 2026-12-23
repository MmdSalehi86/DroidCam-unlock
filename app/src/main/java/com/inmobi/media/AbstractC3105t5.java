package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.net.URISyntaxException;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3105t5 {
    public static int a(Context context, String str, Eh eh, String str2, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eh, "redirectionValidator");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "api");
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("DeeplinkHandler", "In appLinkOrDeepLinkHandled");
        }
        if (str.length() == 0) {
            if (interfaceC3213x9 == null) {
                return 2;
            }
            ((C3239y9) interfaceC3213x9).c("DeeplinkHandler", "AppLink url is Empty or null");
            return 2;
        }
        try {
            List listA = F3.a(context, str);
            if (listA.isEmpty()) {
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).c("DeeplinkHandler", " Resolve Info Empty");
                }
                return b(context, str, eh, str2, interfaceC3213x9);
            }
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).c("DeeplinkHandler", "Resolve Info " + ((ResolveInfo) listA.get(0)).activityInfo.name);
            }
            return a(context, str, (ResolveInfo) listA.get(0), eh, str2, interfaceC3213x9);
        } catch (URISyntaxException unused) {
            if (interfaceC3213x9 == null) {
                return 5;
            }
            ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "URISyntaxException for url: " + str);
            return 5;
        }
    }

    public static int b(Context context, String str, Eh eh, String str2, InterfaceC3213x9 interfaceC3213x9) {
        try {
            return F3.a(context, str, eh, str2);
        } catch (ActivityNotFoundException unused) {
            return a(context, str, null, eh, str2, interfaceC3213x9);
        } catch (NullPointerException unused2) {
            return a(context, str, null, eh, str2, interfaceC3213x9);
        } catch (SecurityException unused3) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "SecurityException");
            }
            return 12;
        } catch (URISyntaxException unused4) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "uriSyntaxException");
            }
            return 5;
        } catch (Exception e) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "Exception: " + e);
            }
            return 9;
        }
    }

    public static boolean a(String str, Context context, Eh eh, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eh, "redirectionValidator");
        F5.a.getClass();
        if (!F5.t() || !eh.a()) {
            return false;
        }
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
        if (!((TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class)).getLpConfig().getUniversalLinkEnabled()) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri, "Uri.parse(this)");
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "<this>");
            intent.addCategory("android.intent.category.BROWSABLE");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "<this>");
            intent.setFlags(268436992);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
            context.startActivity(intent);
            if (interfaceC3213x9 == null) {
                return true;
            }
            ((C3239y9) interfaceC3213x9).a("DeeplinkHandler", "openDefaultApplication: SUCCESS");
            return true;
        } catch (ActivityNotFoundException unused) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "openDefaultApplication: ActivityNotFoundException");
            }
            return false;
        } catch (NullPointerException unused2) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "openDefaultApplication: NullPointerException");
            }
            return false;
        }
    }

    public static int a(Context context, String str, ResolveInfo resolveInfo, Eh eh, String str2, InterfaceC3213x9 interfaceC3213x9) {
        try {
            return F3.a(context, str, resolveInfo, eh, str2);
        } catch (ActivityNotFoundException unused) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "ActivityNotFoundException for url: " + str);
            }
            return 6;
        } catch (NullPointerException unused2) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "NullPointerException for url: " + str);
            }
            return 13;
        } catch (SecurityException unused3) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "SecurityException for url: " + str);
            }
            return 12;
        } catch (URISyntaxException unused4) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "URISyntaxException for url: " + str);
            }
            return 5;
        } catch (Exception e) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("DeeplinkHandler", "Exception: " + e);
            }
            return 9;
        }
    }
}
