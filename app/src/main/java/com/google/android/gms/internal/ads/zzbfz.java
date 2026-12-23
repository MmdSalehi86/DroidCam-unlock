package com.google.android.gms.internal.ads;

import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfz {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m31006EcrQTnpuWeUzy(int i, long j, String str, int i2, PriorityQueue priorityQueue) {
        zzbfy zzbfyVar = new zzbfy(j, str, i2);
        if ((priorityQueue.size() != i || (((zzbfy) priorityQueue.peek()).f29287ixm <= zzbfyVar.f29287ixm && ((zzbfy) priorityQueue.peek()).f29288zyhKqkFVOX <= zzbfyVar.f29288zyhKqkFVOX)) && !priorityQueue.contains(zzbfyVar)) {
            priorityQueue.add(zzbfyVar);
            if (priorityQueue.size() > i) {
                priorityQueue.poll();
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static long m31007RSAaYb(long j, int i) {
        if (i == 1) {
            return j;
        }
        int i2 = i >> 1;
        long j2 = (j * j) % 1073807359;
        return ((i & 1) == 0 ? m31007RSAaYb(j2, i2) : j * (m31007RSAaYb(j2, i2) % 1073807359)) % 1073807359;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m31008ixm(String[] strArr, int i, int i2) {
        int i3 = i2 + i;
        if (strArr.length < i3) {
            int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Unable to construct shingle");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i5 = i3 - 1;
            if (i >= i5) {
                sb.append(strArr[i5]);
                return sb.toString();
            }
            sb.append(strArr[i]);
            sb.append(' ');
            i++;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m31009zyhKqkFVOX(String[] strArr, int i, int i2, PriorityQueue priorityQueue) {
        int length = strArr.length;
        if (length < 6) {
            m31006EcrQTnpuWeUzy(i, m31010oBRSAaY(strArr, 0, length), m31008ixm(strArr, 0, length), length, priorityQueue);
            return;
        }
        long jM31010oBRSAaY = m31010oBRSAaY(strArr, 0, 6);
        m31006EcrQTnpuWeUzy(i, jM31010oBRSAaY, m31008ixm(strArr, 0, 6), 6, priorityQueue);
        int i3 = 1;
        while (true) {
            int length2 = strArr.length;
            if (i3 >= length2 - 5) {
                return;
            }
            long jM31005zyhKqkFVOX = zzbfw.m31005zyhKqkFVOX(strArr[i3 - 1]);
            long jM31005zyhKqkFVOX2 = zzbfw.m31005zyhKqkFVOX(strArr[i3 + 5]);
            String strM31008ixm = m31008ixm(strArr, i3, 6);
            jM31010oBRSAaY = ((((((jM31010oBRSAaY + 1073807359) - ((m31007RSAaYb(16785407L, 5) * ((jM31005zyhKqkFVOX + 2147483647L) % 1073807359)) % 1073807359)) % 1073807359) * 16785407) % 1073807359) + ((jM31005zyhKqkFVOX2 + 2147483647L) % 1073807359)) % 1073807359;
            m31006EcrQTnpuWeUzy(i, jM31010oBRSAaY, strM31008ixm, length2, priorityQueue);
            i3++;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m31010oBRSAaY(String[] strArr, int i, int i2) {
        long jM31005zyhKqkFVOX = (((long) zzbfw.m31005zyhKqkFVOX(strArr[0])) + 2147483647L) % 1073807359;
        for (int i3 = 1; i3 < i2; i3++) {
            jM31005zyhKqkFVOX = (((jM31005zyhKqkFVOX * 16785407) % 1073807359) + ((((long) zzbfw.m31005zyhKqkFVOX(strArr[i3])) + 2147483647L) % 1073807359)) % 1073807359;
        }
        return jM31005zyhKqkFVOX;
    }
}
