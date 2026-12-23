package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzige {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final void m39751EcrQTnpuWeUzy(zzida zzidaVar, ArrayDeque arrayDeque) {
        byte[] bArr;
        if (!zzidaVar.mo39336AaYbLdHgwGPDjtfZ()) {
            if (!(zzidaVar instanceof zzigg)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzidaVar.getClass())));
            }
            zzigg zziggVar = (zzigg) zzidaVar;
            m39751EcrQTnpuWeUzy(zziggVar.m39760VOXoBRSAaYb(), arrayDeque);
            m39751EcrQTnpuWeUzy(zziggVar.m39759XoBRSAaYbLdHgw(), arrayDeque);
            return;
        }
        int iM39752ixm = m39752ixm(zzidaVar.mo39329qkFVOXoB(), arrayDeque);
        int iM39756OXoBRS = zzigg.m39756OXoBRS(iM39752ixm + 1);
        if (arrayDeque.isEmpty() || ((zzida) arrayDeque.peek()).mo39329qkFVOXoB() >= iM39756OXoBRS) {
            arrayDeque.push(zzidaVar);
            return;
        }
        int iM39756OXoBRS2 = zzigg.m39756OXoBRS(iM39752ixm);
        zzida zziggVar2 = (zzida) arrayDeque.pop();
        while (true) {
            bArr = null;
            if (arrayDeque.isEmpty() || ((zzida) arrayDeque.peek()).mo39329qkFVOXoB() >= iM39756OXoBRS2) {
                break;
            } else {
                zziggVar2 = new zzigg((zzida) arrayDeque.pop(), zziggVar2, bArr);
            }
        }
        zzigg zziggVar3 = new zzigg(zziggVar2, zzidaVar, bArr);
        while (!arrayDeque.isEmpty()) {
            if (((zzida) arrayDeque.peek()).mo39329qkFVOXoB() >= zzigg.m39756OXoBRS(m39752ixm(zziggVar3.mo39329qkFVOXoB(), arrayDeque) + 1)) {
                break;
            } else {
                zziggVar3 = new zzigg((zzida) arrayDeque.pop(), zziggVar3, bArr);
            }
        }
        arrayDeque.push(zziggVar3);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int m39752ixm(int i, ArrayDeque arrayDeque) {
        int iBinarySearch = Arrays.binarySearch(zzigg.f43552lCixm, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final /* synthetic */ zzida m39753zyhKqkFVOX(zzida zzidaVar, zzida zzidaVar2, ArrayDeque arrayDeque) {
        m39751EcrQTnpuWeUzy(zzidaVar, arrayDeque);
        m39751EcrQTnpuWeUzy(zzidaVar2, arrayDeque);
        zzida zziggVar = (zzida) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            zziggVar = new zzigg((zzida) arrayDeque.pop(), zziggVar, null);
        }
        return zziggVar;
    }
}
