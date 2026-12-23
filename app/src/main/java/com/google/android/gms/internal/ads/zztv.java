package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zztv {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzgww f44735zyhKqkFVOX;

    static {
        f44735zyhKqkFVOX = Build.VERSION.SDK_INT < 32 ? zzgww.m37593DjtfZsNJMl(12, 252, 6396, 4) : zzgww.m37590lCixm(12, 252, 6396, 4, 3145980, 82172, 737532, 9126140, 33904892, 202070268, 744444, 67108860, 743676, 3152124, 88316, 81980, 205215996, 3890172);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m40986EcrQTnpuWeUzy(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            if (f44735zyhKqkFVOX.contains(num)) {
                return iIntValue;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m40987zyhKqkFVOX(zzqh zzqhVar) {
        int iM40986EcrQTnpuWeUzy = m40986EcrQTnpuWeUzy(zzqhVar.m40641oBRSAaY());
        if (iM40986EcrQTnpuWeUzy != 0) {
            return iM40986EcrQTnpuWeUzy;
        }
        int iM40986EcrQTnpuWeUzy2 = m40986EcrQTnpuWeUzy(zzqhVar.m40639RSAaYb());
        if (iM40986EcrQTnpuWeUzy2 != 0) {
            return iM40986EcrQTnpuWeUzy2;
        }
        return 12;
    }
}
