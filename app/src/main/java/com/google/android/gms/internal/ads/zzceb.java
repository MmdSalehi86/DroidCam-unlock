package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzceb {
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m32220RSAaYb(String str, Context context) {
        String strM32205puWeUzyhK = com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32205puWeUzyhK(context);
        String strM32197lCixm = com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32197lCixm(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(strM32205puWeUzyhK)) {
            str = m32221ixm(str, "gmp_app_id", strM32205puWeUzyhK).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(strM32197lCixm)) ? str : m32221ixm(str, "fbs_aiid", strM32197lCixm).toString();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Uri m32221ixm(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i = iIndexOf + 1;
        return Uri.parse(str.substring(0, i) + str2 + "=" + str3 + "&" + str.substring(i));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m32222zyhKqkFVOX(String str, Context context, boolean z, Map map) {
        String strM32195fZsNJMl;
        if ((((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30172sNJMlCi)).booleanValue() && !z) || !com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32206zyhKqkFVOX(context) || TextUtils.isEmpty(str) || (strM32195fZsNJMl = com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32195fZsNJMl(context)) == null) {
            return str;
        }
        String str2 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29878RSAaYbLdHgwGPDjt);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29911qkFVOXoBRSAaY)).booleanValue() && str.contains(str2)) {
            if (com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27320YbLdHgwGPDjtfZsN(str)) {
                com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32207YbLdHgwGPDjtfZsN(context, strM32195fZsNJMl, (Map) map.get("_ac"));
                return m32220RSAaYb(str, context).replace(str2, strM32195fZsNJMl);
            }
            if (!com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27324Cixm(str)) {
                return str;
            }
            com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32193DjtfZs(context, strM32195fZsNJMl, (Map) map.get("_ai"));
            return m32220RSAaYb(str, context).replace(str2, strM32195fZsNJMl);
        }
        if (str.contains("fbs_aeid")) {
            return str;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29822XoBRSAaYbLdH)).booleanValue()) {
            return str;
        }
        if (com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27320YbLdHgwGPDjtfZsN(str)) {
            com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32207YbLdHgwGPDjtfZsN(context, strM32195fZsNJMl, (Map) map.get("_ac"));
            return m32221ixm(m32220RSAaYb(str, context), "fbs_aeid", strM32195fZsNJMl).toString();
        }
        if (!com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27324Cixm(str)) {
            return str;
        }
        com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32193DjtfZs(context, strM32195fZsNJMl, (Map) map.get("_ai"));
        return m32221ixm(m32220RSAaYb(str, context), "fbs_aeid", strM32195fZsNJMl).toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m32219EcrQTnpuWeUzy(Uri uri, Context context, Map map) {
        if (!com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32206zyhKqkFVOX(context)) {
            return uri.toString();
        }
        String strM32195fZsNJMl = com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32195fZsNJMl(context);
        if (strM32195fZsNJMl == null) {
            return uri.toString();
        }
        String str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29878RSAaYbLdHgwGPDjt);
        String string = uri.toString();
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29911qkFVOXoBRSAaY)).booleanValue();
        String str2 = QoFXof.YosXfTuVHrkm;
        if (zBooleanValue && string.contains(str)) {
            com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32207YbLdHgwGPDjtfZsN(context, strM32195fZsNJMl, (Map) map.get(str2));
            return m32220RSAaYb(string, context).replace(str, strM32195fZsNJMl);
        }
        if (TextUtils.isEmpty(uri.getQueryParameter("fbs_aeid"))) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29822XoBRSAaYbLdH)).booleanValue()) {
                String string2 = m32221ixm(m32220RSAaYb(string, context), "fbs_aeid", strM32195fZsNJMl).toString();
                com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32207YbLdHgwGPDjtfZsN(context, strM32195fZsNJMl, (Map) map.get(str2));
                return string2;
            }
        }
        return string;
    }
}
