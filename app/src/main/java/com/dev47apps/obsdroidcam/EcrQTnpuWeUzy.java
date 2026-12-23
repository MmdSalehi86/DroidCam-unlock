package com.dev47apps.obsdroidcam;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.EOFException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EcrQTnpuWeUzy {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f20465zyhKqkFVOX = Cs.m17211zyhKqkFVOX("0123456789abcdef");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String m22064EcrQTnpuWeUzy(oBRSAaYbLdH obrsaaybldh, long j) throws EOFException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (obrsaaybldh.m24319xb13f1487(j2) == 13) {
                String utf8 = obrsaaybldh.readUtf8(j2);
                obrsaaybldh.skip(2L);
                return utf8;
            }
        }
        String utf9 = obrsaaybldh.readUtf8(j);
        obrsaaybldh.skip(1L);
        return utf9;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ int m22065RSAaYb(oBRSAaYbLdH obrsaaybldh, C0708hb c0708hb, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m22066ixm(obrsaaybldh, c0708hb, z);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int m22066ixm(oBRSAaYbLdH obrsaaybldh, C0708hb c0708hb, boolean z) {
        int i;
        int i2;
        C0758ih c0758ih;
        int i3;
        int i4;
        N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
        N.m18278jtfZsNJMlC(c0708hb, "options");
        C0758ih c0758ih2 = obrsaaybldh.f22092hKqkFVOX;
        if (c0758ih2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = c0758ih2.f19218zyhKqkFVOX;
        int i5 = c0758ih2.f19215EcrQTnpuWeUzy;
        int i6 = c0758ih2.f19217ixm;
        int[] trie$okio = c0708hb.getTrie$okio();
        C0758ih c0758ih3 = c0758ih2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = trie$okio[i8];
            int i11 = i8 + 2;
            int i12 = trie$okio[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (c0758ih3 == null) {
                break;
            }
            if (i10 >= 0) {
                i = i5 + 1;
                int i13 = bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int i14 = i11 + i10;
                while (i11 != i14) {
                    if (i13 == trie$okio[i11]) {
                        i2 = trie$okio[i11 + i10];
                        if (i == i6) {
                            c0758ih3 = c0758ih3.f19219jtfZsNJMlC;
                            N.m18273ixm(c0758ih3);
                            i = c0758ih3.f19215EcrQTnpuWeUzy;
                            bArr = c0758ih3.f19218zyhKqkFVOX;
                            i6 = c0758ih3.f19217ixm;
                            if (c0758ih3 == c0758ih2) {
                                c0758ih3 = null;
                            }
                        }
                        if (i2 >= 0) {
                            return i2;
                        }
                        i8 = -i2;
                        i5 = i;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i15 = i11 + (i10 * (-1));
            while (true) {
                int i16 = i5 + 1;
                int i17 = i11 + 1;
                if ((bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == trie$okio[i11]) {
                    boolean z2 = i17 == i15;
                    if (i16 == i6) {
                        N.m18273ixm(c0758ih3);
                        C0758ih c0758ih4 = c0758ih3.f19219jtfZsNJMlC;
                        N.m18273ixm(c0758ih4);
                        i4 = c0758ih4.f19215EcrQTnpuWeUzy;
                        byte[] bArr2 = c0758ih4.f19218zyhKqkFVOX;
                        i3 = c0758ih4.f19217ixm;
                        if (c0758ih4 != c0758ih2) {
                            c0758ih = c0758ih4;
                            bArr = bArr2;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr2;
                            c0758ih = null;
                        }
                    } else {
                        c0758ih = c0758ih3;
                        i3 = i6;
                        i4 = i16;
                    }
                    if (z2) {
                        i2 = trie$okio[i17];
                        i = i4;
                        i6 = i3;
                        c0758ih3 = c0758ih;
                        break;
                    }
                    i5 = i4;
                    i6 = i3;
                    c0758ih3 = c0758ih;
                    i11 = i17;
                }
                return i7;
            }
            if (i2 >= 0) {
                return i2;
            }
            i8 = -i2;
            i5 = i;
        }
        if (z) {
            return -2;
        }
        return i7;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] m22067zyhKqkFVOX() {
        return f20465zyhKqkFVOX;
    }
}
