package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzaon {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzaoo m29824zyhKqkFVOX(zzaoo zzaooVar, String[] strArr, Map map) {
        int length;
        int i = 0;
        if (zzaooVar == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (zzaoo) map.get(strArr[0]);
            }
            if (length2 > 1) {
                zzaoo zzaooVar2 = new zzaoo();
                while (i < length2) {
                    zzaooVar2.m29827lCixm((zzaoo) map.get(strArr[i]));
                    i++;
                }
                return zzaooVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                zzaooVar.m29827lCixm((zzaoo) map.get(strArr[0]));
                return zzaooVar;
            }
            if (strArr != null && (length = strArr.length) > 1) {
                while (i < length) {
                    zzaooVar.m29827lCixm((zzaoo) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return zzaooVar;
    }
}
