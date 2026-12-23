package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
final class zzbja extends zzbjb {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String m31402EcrQTnpuWeUzy(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < str.length() && str.charAt(i2) == ',') {
            i2++;
        }
        while (length > 0) {
            int i3 = length - 1;
            if (str.charAt(i3) != ',') {
                break;
            }
            length = i3;
        }
        if (length < i2) {
            return null;
        }
        if (i2 != 0) {
            i = i2;
        } else if (length == str.length()) {
            return str;
        }
        return str.substring(i, length);
    }

    @Override // com.google.android.gms.internal.ads.zzbjb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final String mo31401zyhKqkFVOX(String str, String str2) {
        String strM31402EcrQTnpuWeUzy = m31402EcrQTnpuWeUzy(str);
        String strM31402EcrQTnpuWeUzy2 = m31402EcrQTnpuWeUzy(str2);
        if (TextUtils.isEmpty(strM31402EcrQTnpuWeUzy)) {
            return strM31402EcrQTnpuWeUzy2;
        }
        if (TextUtils.isEmpty(strM31402EcrQTnpuWeUzy2)) {
            return strM31402EcrQTnpuWeUzy;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(strM31402EcrQTnpuWeUzy).length() + 1 + String.valueOf(strM31402EcrQTnpuWeUzy2).length());
        sb.append(strM31402EcrQTnpuWeUzy);
        sb.append(",");
        sb.append(strM31402EcrQTnpuWeUzy2);
        return sb.toString();
    }
}
