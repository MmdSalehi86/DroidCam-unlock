package com.inmobi.media;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class F3 {
    public static final /* synthetic */ int a = 0;

    public static int a(Context context, String str, ResolveInfo resolveInfo, Eh eh, String str2) throws URISyntaxException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eh, "redirectionValidator");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "api");
        if (context == null) {
            return 7;
        }
        if (!eh.c()) {
            eh.a("EX_" + str2);
            return 8;
        }
        Intent uri = Intent.parseUri(str, 3);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri, IYMZFCeqcg.ZvwuOMBotbK);
        F5.a.getClass();
        if (F5.v() && uri.getAction() == null) {
            uri.setAction("android.intent.action.VIEW");
        }
        if ((resolveInfo != null ? resolveInfo.activityInfo : null) != null) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if ((activityInfo != null ? activityInfo.packageName : null) != null) {
                if ((activityInfo != null ? activityInfo.name : null) != null) {
                    uri.setClassName(activityInfo.packageName, activityInfo.name);
                }
            }
        }
        uri.setFlags(268435456);
        context.startActivity(uri);
        return 0;
    }

    public static int a(Context context, String str, Eh eh, String str2) throws URISyntaxException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eh, "redirectionValidator");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "api");
        if (context == null) {
            return 7;
        }
        if (!eh.c()) {
            eh.a("EX_" + str2);
            return 8;
        }
        try {
            Intent uri = Intent.parseUri(str, 0);
            uri.setFlags(268435456);
            F5.a.getClass();
            if (F5.v() && uri.getAction() == null) {
                uri.setAction("android.intent.action.VIEW");
            }
            context.startActivity(uri);
            return 0;
        } catch (ActivityNotFoundException e) {
            Uri uri2 = Uri.parse(str);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri2, "Uri.parse(this)");
            String strA = a(str);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("intent", uri2.getScheme()) && strA != null && strA.length() != 0) {
                return a(context, strA, eh, str2);
            }
            throw e;
        } catch (NullPointerException e2) {
            Uri uri3 = Uri.parse(str);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri3, "Uri.parse(this)");
            String strA2 = a(str);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("intent", uri3.getScheme()) && strA2 != null && strA2.length() != 0) {
                return a(context, strA2, eh, str2);
            }
            throw e2;
        }
    }

    public static String a(String str) {
        try {
            Intent uri = Intent.parseUri(str, 1);
            F5.a.getClass();
            if (F5.v() && uri.getAction() == null) {
                uri.setAction("android.intent.action.VIEW");
            }
            return uri.getStringExtra("browser_fallback_url");
        } catch (URISyntaxException e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("F3", "TAG");
            e.getMessage();
            return null;
        }
    }

    public static boolean a(Uri uri) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uri, "uri");
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("http", uri.getScheme()) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("https", uri.getScheme());
    }

    public static List a(Context context, String str) throws URISyntaxException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        if (str.length() == 0 || context == null) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        Intent uri = Intent.parseUri(str, 3);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri, "parseUri(...)");
        F5.a.getClass();
        if (F5.v() && uri.getAction() == null) {
            uri.setAction("android.intent.action.VIEW");
        }
        List<ResolveInfo> listQueryIntentActivityOptions = context.getPackageManager().queryIntentActivityOptions((ComponentName) null, (Intent[]) null, uri, 0);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(listQueryIntentActivityOptions, "queryIntentActivityOptions(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQueryIntentActivityOptions) {
            if (((ResolveInfo) obj).activityInfo.exported) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static int a(C2723eb c2723eb) {
        PackageManager packageManager;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2723eb, "validationResult");
        Activity activity = c2723eb.a;
        String str = c2723eb.b;
        if (com.dev47apps.obsdroidcam.Pk.m18528zyhK(str)) {
            return 2;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("F3", "TAG");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.vending");
        intent.setData(Uri.parse(str));
        try {
            packageManager = activity.getPackageManager();
        } catch (Exception unused) {
            packageManager = null;
        }
        if (packageManager == null || intent.resolveActivity(packageManager) == null) {
            return 6;
        }
        try {
            activity.startActivityForResult(intent, 0);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("F3", "TAG");
            intent.toString();
            return 0;
        } catch (ActivityNotFoundException unused2) {
            return 6;
        } catch (NullPointerException unused3) {
            return 13;
        } catch (SecurityException unused4) {
            return 12;
        } catch (URISyntaxException unused5) {
            return 5;
        } catch (Exception unused6) {
            return 9;
        }
    }
}
