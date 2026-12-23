package com.google.android.gms.internal.ads;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaub {
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static SimpleDateFormat m30189RSAaYb(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m30190ixm(long j) {
        return m30189RSAaYb("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzasn m30191zyhKqkFVOX(zzata zzataVar) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = zzataVar.f28341ixm;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        long jM30188EcrQTnpuWeUzy = str != null ? m30188EcrQTnpuWeUzy(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z = false;
            j2 = 0;
            j3 = 0;
            while (i < strArrSplit.length) {
                String strTrim = strArrSplit[i].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j3 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j2 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z = true;
                }
                i++;
            }
            j = 0;
            i = 1;
        } else {
            j = 0;
            z = false;
            j2 = 0;
            j3 = 0;
        }
        String str3 = (String) map.get("Expires");
        long jM30188EcrQTnpuWeUzy2 = str3 != null ? m30188EcrQTnpuWeUzy(str3) : j;
        String str4 = (String) map.get("Last-Modified");
        long jM30188EcrQTnpuWeUzy3 = str4 != null ? m30188EcrQTnpuWeUzy(str4) : j;
        String str5 = (String) map.get("ETag");
        if (i != 0) {
            long j6 = (j3 * 1000) + jCurrentTimeMillis;
            if (z) {
                j5 = j6;
            } else {
                Long.signum(j2);
                j5 = (j2 * 1000) + j6;
            }
            j4 = j6;
        } else {
            j4 = (jM30188EcrQTnpuWeUzy <= j || jM30188EcrQTnpuWeUzy2 < jM30188EcrQTnpuWeUzy) ? j : (jM30188EcrQTnpuWeUzy2 - jM30188EcrQTnpuWeUzy) + jCurrentTimeMillis;
            j5 = j4;
        }
        zzasn zzasnVar = new zzasn();
        zzasnVar.f28310zyhKqkFVOX = zzataVar.f28339EcrQTnpuWeUzy;
        zzasnVar.f28306EcrQTnpuWeUzy = str5;
        zzasnVar.f28311jtfZsNJMlC = j4;
        zzasnVar.f28313oBRSAaY = j5;
        zzasnVar.f28308ixm = jM30188EcrQTnpuWeUzy;
        zzasnVar.f28307RSAaYb = jM30188EcrQTnpuWeUzy3;
        zzasnVar.f28312qkFVOXoBRSAaY = map;
        zzasnVar.f28309puWeUzyhK = zzataVar.f28340RSAaYb;
        return zzasnVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static long m30188EcrQTnpuWeUzy(String str) {
        try {
            return m30189RSAaYb("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException e) {
            if (SqRlGGiSd.lURz.equals(str) || "-1".equals(str)) {
                zzatq.m30165zyhKqkFVOX("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            zzatq.m30163RSAaYb(e, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }
}
