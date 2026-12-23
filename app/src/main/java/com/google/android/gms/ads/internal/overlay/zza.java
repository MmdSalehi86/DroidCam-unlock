package com.google.android.gms.ads.internal.overlay;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzdzl;

/* JADX INFO: loaded from: classes2.dex */
public final class zza {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final boolean m26904EcrQTnpuWeUzy(Context context, zzc zzcVar, zzad zzadVar, zzaa zzaaVar, zzdzl zzdzlVar, String str) {
        int i = 0;
        if (zzcVar == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("No intent data for launcher overlay.");
            return false;
        }
        zzbiq.m31383zyhKqkFVOX(context);
        Intent intent = zzcVar.f24261lCixm;
        if (intent != null) {
            return m26906zyhKqkFVOX(context, intent, zzadVar, zzaaVar, zzcVar.f24262EcrQTnpuWeU, zzdzlVar, str, zzcVar.f24267Cixm);
        }
        Intent intent2 = new Intent();
        String str2 = zzcVar.f24268EcrQTnpuWeUz;
        if (TextUtils.isEmpty(str2)) {
            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Open GMSG did not contain a URL.");
            return false;
        }
        String str3 = zzcVar.f24263VOXoBRSAa;
        if (TextUtils.isEmpty(str3)) {
            intent2.setData(Uri.parse(str2));
        } else {
            intent2.setDataAndType(Uri.parse(str2), str3);
        }
        intent2.setAction("android.intent.action.VIEW");
        String str4 = zzcVar.f24264RSAaY;
        if (!TextUtils.isEmpty(str4)) {
            intent2.setPackage(str4);
        }
        String str5 = zzcVar.f24269LdHgwGPDjtfZsNJM;
        if (!TextUtils.isEmpty(str5)) {
            String[] strArrSplit = str5.split("/", 2);
            if (strArrSplit.length < 2) {
                int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not parse component name from open GMSG: ".concat(str5));
                return false;
            }
            intent2.setClassName(strArrSplit[0], strArrSplit[1]);
        }
        String str6 = zzcVar.f24270jtfZsNJMlC;
        if (!TextUtils.isEmpty(str6)) {
            try {
                i = Integer.parseInt(str6);
            } catch (NumberFormatException unused) {
                int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not parse intent flags.");
            }
            intent2.addFlags(i);
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30132EcrQTn)).booleanValue()) {
            intent2.addFlags(268435456);
            intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
        } else {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29680zyhKq)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                com.google.android.gms.ads.internal.util.zzs.m27271(context, intent2);
            }
        }
        return m26906zyhKqkFVOX(context, intent2, zzadVar, zzaaVar, zzcVar.f24262EcrQTnpuWeU, zzdzlVar, str, zzcVar.f24267Cixm);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean m26905ixm(Context context, Uri uri, zzad zzadVar, zzaa zzaaVar, Bundle bundle) {
        int iM27326tfZsNJMlCixm;
        try {
            iM27326tfZsNJMlCixm = com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27326tfZsNJMlCixm(context, uri, bundle);
            if (zzadVar != null) {
                zzadVar.mo26926lCixm();
            }
        } catch (ActivityNotFoundException e) {
            String message = e.getMessage();
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(message);
            iM27326tfZsNJMlCixm = 6;
        }
        if (zzaaVar != null) {
            zzaaVar.mo26907EcrQTnpuWeUzy(iM27326tfZsNJMlCixm);
        }
        return iM27326tfZsNJMlCixm == 5;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final boolean m26906zyhKqkFVOX(Context context, Intent intent, zzad zzadVar, zzaa zzaaVar, boolean z, zzdzl zzdzlVar, String str, Bundle bundle) {
        if (z) {
            return m26905ixm(context, intent.getData(), zzadVar, zzaaVar, bundle);
        }
        try {
            String uri = intent.toURI();
            StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 21);
            sb.append("Launching an intent: ");
            sb.append(uri);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29891RSAaYbLdHgwGPDjt)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                com.google.android.gms.ads.internal.util.zzs.m27314jtfZsNJMlC(context, intent, zzdzlVar, str);
            } else {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                com.google.android.gms.ads.internal.util.zzs.m27315hKqkFVOX(context, intent);
            }
            if (zzadVar != null) {
                zzadVar.mo26926lCixm();
            }
            if (zzaaVar != null) {
                zzaaVar.mo26908AaYbLdH(true);
            }
            return true;
        } catch (ActivityNotFoundException e) {
            String message = e.getMessage();
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(message);
            if (zzaaVar != null) {
                zzaaVar.mo26908AaYbLdH(false);
            }
            return false;
        }
    }
}
