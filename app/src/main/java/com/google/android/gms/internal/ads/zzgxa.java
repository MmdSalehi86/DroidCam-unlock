package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgxa {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Object m37607EcrQTnpuWeUzy(Iterable iterable, Object obj) {
        zzgza it = ((zzgyr) iterable).iterator();
        return it.hasNext() ? it.next() : obj;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m37608RSAaYb(List list, zzgtk zzgtkVar, int i, int i2) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i2) {
                break;
            } else if (zzgtkVar.mo28890RSAaYb(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i2--;
            if (i2 < i) {
                return;
            } else {
                list.remove(i2);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m37609ixm(List list, zzgtk zzgtkVar) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (!zzgtkVar.mo28890RSAaYb(obj)) {
                if (i > i2) {
                    try {
                        list.set(i2, obj);
                    } catch (IllegalArgumentException unused) {
                        m37608RSAaYb(list, zzgtkVar, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m37608RSAaYb(list, zzgtkVar, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m37610zyhKqkFVOX(Iterable iterable, zzgtk zzgtkVar) {
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            zzgtkVar.getClass();
            return m37609ixm((List) iterable, zzgtkVar);
        }
        Iterator it = iterable.iterator();
        zzgtkVar.getClass();
        boolean z = false;
        while (it.hasNext()) {
            if (zzgtkVar.mo28890RSAaYb(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }
}
