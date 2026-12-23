package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzfcv implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f38873EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f38874RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzeeb f38875ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f38876zyhKqkFVOX;

    public zzfcv(zzhcg zzhcgVar, Context context, zzeeb zzeebVar, String str) {
        this.f38876zyhKqkFVOX = zzhcgVar;
        this.f38873EcrQTnpuWeUzy = context;
        this.f38875ixm = zzeebVar;
        this.f38874RSAaYb = str;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ResolveInfo m35404RSAaYb(PackageManager packageManager, String str) {
        return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 38;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0137 A[PHI: r1
  0x0137: PHI (r1v17 java.lang.String) = (r1v7 java.lang.String), (r1v7 java.lang.String), (r1v7 java.lang.String), (r1v8 java.lang.String) binds: [B:36:0x0135, B:39:0x0153, B:40:0x0155, B:79:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x01bc  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfct m35405ixm() {
        ActivityInfo activityInfo;
        boolean z;
        String string;
        String string2;
        String str;
        boolean zEquals;
        boolean z2;
        Context context = this.f38873EcrQTnpuWeUzy;
        PackageManager packageManager = context.getPackageManager();
        Locale locale = Locale.getDefault();
        ResolveInfo resolveInfoM35404RSAaYb = m35404RSAaYb(packageManager, "geo:0,0?q=donuts");
        ResolveInfo resolveInfoM35404RSAaYb2 = m35404RSAaYb(packageManager, "http://www.google.com");
        String country = locale.getCountry();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        boolean zM26993lCixm = com.google.android.gms.ads.internal.util.client.zzf.m26993lCixm();
        boolean zM28751ixm = DeviceProperties.m28751ixm(context);
        boolean zM28748RSAaYb = DeviceProperties.m28748RSAaYb(context);
        String language = locale.getLanguage();
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList localeList = LocaleList.getDefault();
            for (int i = 0; i < localeList.size(); i++) {
                arrayList.add(localeList.get(i).getLanguage());
            }
        }
        ResolveInfo resolveInfoM35404RSAaYb3 = m35404RSAaYb(packageManager, "market://details?id=com.google.android.gms.ads");
        if (resolveInfoM35404RSAaYb3 == null || (activityInfo = resolveInfoM35404RSAaYb3.activityInfo) == null) {
            string = null;
            z = true;
        } else {
            try {
                z = true;
                try {
                    PackageInfo packageInfoM28794jtfZsNJMlC = Wrappers.m28797zyhKqkFVOX(context).m28794jtfZsNJMlC(activityInfo.packageName, 0);
                    if (packageInfoM28794jtfZsNJMlC != null) {
                        int i2 = packageInfoM28794jtfZsNJMlC.versionCode;
                        String str2 = activityInfo.packageName;
                        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 1 + String.valueOf(str2).length());
                        sb.append(i2);
                        sb.append(".");
                        sb.append(str2);
                        string = sb.toString();
                    } else {
                        string = null;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                z = true;
            }
        }
        try {
            PackageInfo packageInfoM28794jtfZsNJMlC2 = Wrappers.m28797zyhKqkFVOX(this.f38873EcrQTnpuWeUzy).m28794jtfZsNJMlC("com.android.vending", 128);
            if (packageInfoM28794jtfZsNJMlC2 != null) {
                int i3 = packageInfoM28794jtfZsNJMlC2.versionCode;
                String str3 = packageInfoM28794jtfZsNJMlC2.packageName;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 1 + String.valueOf(str3).length());
                sb2.append(i3);
                sb2.append(".");
                sb2.append(str3);
                string2 = sb2.toString();
            } else {
                string2 = null;
            }
        } catch (Exception unused3) {
        }
        String strM27263zyhKqkFVOX = null;
        String str4 = Build.FINGERPRINT;
        String language2 = Locale.getDefault().getLanguage();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30082eUzyhKqkFVOX)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzq zzqVarM27304ixm = com.google.android.gms.ads.internal.util.zzs.m27304ixm(this.f38873EcrQTnpuWeUzy);
            language2 = zzqVarM27304ixm.m27262EcrQTnpuWeUzy();
            strM27263zyhKqkFVOX = zzqVarM27304ixm.m27263zyhKqkFVOX();
        } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30322xf6e04fed)).booleanValue()) {
            language2 = com.google.android.gms.ads.internal.util.zzs.m27304ixm(this.f38873EcrQTnpuWeUzy).m27262EcrQTnpuWeUzy();
        }
        String str5 = strM27263zyhKqkFVOX;
        String str6 = language2;
        Context context2 = this.f38873EcrQTnpuWeUzy;
        if (packageManager == null) {
            str = string2;
            zEquals = false;
            break;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities == null || resolveInfoResolveActivity == null) {
            str = string2;
            zEquals = false;
            break;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= listQueryIntentActivities.size()) {
                str = string2;
                zEquals = false;
                break;
            }
            str = string2;
            if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i4).activityInfo.name)) {
                zEquals = resolveInfoResolveActivity.activityInfo.packageName.equals(zzink.m40072zyhKqkFVOX(context2));
                break;
            }
            i4++;
            string2 = str;
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30045Cixm)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            if (com.google.android.gms.ads.internal.util.zzs.m27313oBRSAaY(context2)) {
                z2 = z;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return new zzfct(resolveInfoM35404RSAaYb != null ? z : false, resolveInfoM35404RSAaYb2 != null ? z : false, country, zM26993lCixm, zM28751ixm, zM28748RSAaYb, language, arrayList, string, str, str4, zEquals, Build.MODEL, availableBytes, z2, ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30217eUzyhKqkFVO)).booleanValue() ? ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29827oBRSAaYbL)).booleanValue() ? this.f38874RSAaYb : com.google.android.gms.ads.internal.util.client.zzf.m27011zyhKqkFVOX(context2) : "", Build.VERSION.SDK_INT, str6, str5, this.f38875ixm.m34677zyhKqkFVOX());
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return this.f38876zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzfcu
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f38872zyhKqkFVOX.m35405ixm();
            }
        });
    }
}
