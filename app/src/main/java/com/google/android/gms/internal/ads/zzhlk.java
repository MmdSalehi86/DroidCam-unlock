package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
final class zzhlk extends zzibm {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzibg m38214EcrQTnpuWeUzy(zzicd zzicdVar, int i) throws IOException {
        int i2 = i - 1;
        if (i2 == 5) {
            String strM39235VOXoBRSAa = zzicdVar.m39235VOXoBRSAa();
            if (zzhlm.m38219zyhKqkFVOX(strM39235VOXoBRSAa)) {
                return new zzibk(strM39235VOXoBRSAa);
            }
            throw new IOException("illegal characters in string");
        }
        if (i2 == 6) {
            return new zzibk(new zzhll(zzicdVar.m39235VOXoBRSAa()));
        }
        if (i2 == 7) {
            return new zzibk(Boolean.valueOf(zzicdVar.m39237RSAaY()));
        }
        if (i2 != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(zzice.m39251zyhKqkFVOX(i)));
        }
        zzicdVar.m39238ZsNJMlCixm();
        return zzibh.f43244hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzibg m38215ixm(zzicd zzicdVar, int i) throws IOException {
        int i2 = i - 1;
        if (i2 == 0) {
            zzicdVar.m39242ixm();
            return new zzibf();
        }
        if (i2 != 2) {
            return null;
        }
        zzicdVar.m39248oBRSAaY();
        return new zzibi();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzibg m38216zyhKqkFVOX(zzicd zzicdVar) throws IOException {
        String strM39243EcrQTnpuWeUz;
        int iM39244YbLdHgw = zzicdVar.m39244YbLdHgw();
        zzibg zzibgVarM38215ixm = m38215ixm(zzicdVar, iM39244YbLdHgw);
        if (zzibgVarM38215ixm == null) {
            return m38214EcrQTnpuWeUzy(zzicdVar, iM39244YbLdHgw);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (zzicdVar.m39231fZsNJMl()) {
                if (zzibgVarM38215ixm instanceof zzibi) {
                    strM39243EcrQTnpuWeUz = zzicdVar.m39243EcrQTnpuWeUz();
                    if (!zzhlm.m38219zyhKqkFVOX(strM39243EcrQTnpuWeUz)) {
                        throw new IOException("illegal characters in string");
                    }
                } else {
                    strM39243EcrQTnpuWeUz = null;
                }
                int iM39244YbLdHgw2 = zzicdVar.m39244YbLdHgw();
                zzibg zzibgVarM38215ixm2 = m38215ixm(zzicdVar, iM39244YbLdHgw2);
                zzibg zzibgVarM38214EcrQTnpuWeUzy = zzibgVarM38215ixm2 == null ? m38214EcrQTnpuWeUzy(zzicdVar, iM39244YbLdHgw2) : zzibgVarM38215ixm2;
                if (zzibgVarM38215ixm instanceof zzibf) {
                    ((zzibf) zzibgVarM38215ixm).m39194DjtfZs(zzibgVarM38214EcrQTnpuWeUzy);
                } else {
                    zzibi zzibiVar = (zzibi) zzibgVarM38215ixm;
                    if (zzibiVar.m39204zyhKq(strM39243EcrQTnpuWeUz)) {
                        throw new IOException("duplicate key: ".concat(String.valueOf(strM39243EcrQTnpuWeUz)));
                    }
                    zzibiVar.m39201DjtfZs(strM39243EcrQTnpuWeUz, zzibgVarM38214EcrQTnpuWeUzy);
                }
                if (zzibgVarM38215ixm2 != null) {
                    arrayDeque.addLast(zzibgVarM38215ixm);
                    if (arrayDeque.size() > 100) {
                        throw new IOException("too many recursions");
                    }
                    zzibgVarM38215ixm = zzibgVarM38214EcrQTnpuWeUzy;
                } else {
                    continue;
                }
            } else {
                if (zzibgVarM38215ixm instanceof zzibf) {
                    zzicdVar.m39229RSAaYb();
                } else {
                    zzicdVar.m39234lCixm();
                }
                if (arrayDeque.isEmpty()) {
                    return zzibgVarM38215ixm;
                }
                zzibgVarM38215ixm = (zzibg) arrayDeque.removeLast();
            }
        }
    }
}
