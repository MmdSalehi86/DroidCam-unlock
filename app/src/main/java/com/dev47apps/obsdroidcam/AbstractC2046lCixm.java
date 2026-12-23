package com.dev47apps.obsdroidcam;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ㅋlᆺþᮓù㦵òᗴÿᚤCᐤµ㜵ñᥕåᤕiᖒx㰩mᵅË㸤ëᓱㆠὀ㼮㜂㑥ἲ㳨㢋ᡊỌᢣ㢿ḃ㙫ョ㷵㶉ᖞ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2046lCixm {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final boolean m24615EcrQTnpuWeUzy(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char cCharAt = str.charAt(i5);
                if (N.m18279qkFVOXoBRSAaY(cCharAt, 48) < 0 || N.m18279qkFVOXoBRSAaY(cCharAt, 57) > 0) {
                    break;
                }
                if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i5++;
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String m24616RSAaYb(byte[] bArr) {
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4 && i6 >= 4) {
                i = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
        while (i2 < bArr.length) {
            if (i2 == i) {
                obrsaaybldh.writeByte(58);
                i2 += i4;
                if (i2 == 16) {
                    obrsaaybldh.writeByte(58);
                }
            } else {
                if (i2 > 0) {
                    obrsaaybldh.writeByte(58);
                }
                obrsaaybldh.writeHexadecimalUnsignedLong((Jp.m17802RSAaYb(bArr[i2], 255) << 8) | Jp.m17802RSAaYb(bArr[i2 + 1], 255));
                i2 += 2;
            }
        }
        return obrsaaybldh.readUtf8();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[LOOP:1: B:30:0x0064->B:34:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0077 A[EDGE_INSN: B:55:0x0077->B:35:0x0077 BREAK  A[LOOP:1: B:30:0x0064->B:34:0x0071], SYNTHETIC] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final InetAddress m24617ixm(String str, int i, int i2) {
        int i3;
        int i4;
        int iM17826Cixm;
        byte[] bArr = new byte[16];
        int i5 = i;
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        while (i5 < i2) {
            if (i6 == 16) {
                return null;
            }
            int i9 = i5 + 2;
            if (i9 <= i2 && Mk.m18200eUzyhK(str, "::", i5, false, 4, null)) {
                if (i7 != -1) {
                    return null;
                }
                i6 += 2;
                if (i9 == i2) {
                    i7 = i6;
                    break;
                }
                i7 = i6;
                i8 = i9;
                i3 = 0;
                i5 = i8;
                while (i5 < i2) {
                    iM17826Cixm = Jp.m17826Cixm(str.charAt(i5));
                    if (iM17826Cixm == -1) {
                        break;
                        break;
                    }
                    i3 = (i3 << 4) + iM17826Cixm;
                    i5++;
                }
                i4 = i5 - i8;
                if (i4 != 0) {
                }
                return null;
            }
            if (i6 != 0) {
                if (!Mk.m18200eUzyhK(str, ":", i5, false, 4, null)) {
                    if (!Mk.m18200eUzyhK(str, ".", i5, false, 4, null) || !m24615EcrQTnpuWeUzy(str, i8, i2, bArr, i6 - 2)) {
                        return null;
                    }
                    i6 += 2;
                    break;
                }
                i5++;
            }
            i8 = i5;
            i3 = 0;
            i5 = i8;
            while (i5 < i2) {
                iM17826Cixm = Jp.m17826Cixm(str.charAt(i5));
                if (iM17826Cixm == -1) {
                    break;
                }
                i3 = (i3 << 4) + iM17826Cixm;
                i5++;
            }
            i4 = i5 - i8;
            if (i4 != 0 || i4 > 4) {
                return null;
            }
            int i10 = i6 + 1;
            bArr[i6] = (byte) ((i3 >>> 8) & 255);
            i6 += 2;
            bArr[i10] = (byte) (i3 & 255);
        }
        if (i6 != 16) {
            if (i7 == -1) {
                return null;
            }
            int i11 = i6 - i7;
            System.arraycopy(bArr, i7, bArr, 16 - i11, i11);
            Arrays.fill(bArr, i7, (16 - i6) + i7, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final boolean m24618zyhKqkFVOX(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (N.m18279qkFVOXoBRSAaY(cCharAt, 31) <= 0 || N.m18279qkFVOXoBRSAaY(cCharAt, 127) >= 0 || Pk.m18519Cixm(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
            i = i2;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String m24619oBRSAaY(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        if (!Pk.m18505zyhKq(str, ":", false, 2, null)) {
            try {
                String ascii = IDN.toASCII(str);
                N.m18281oBRSAaY(ascii, "toASCII(host)");
                Locale locale = Locale.US;
                N.m18281oBRSAaY(locale, "US");
                String lowerCase = ascii.toLowerCase(locale);
                N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0 || m24618zyhKqkFVOX(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressM24617ixm = (Mk.m18203OXoBRSAa(str, "[", false, 2, null) && Mk.m18210hKqkFVOX(str, "]", false, 2, null)) ? m24617ixm(str, 1, str.length() - 1) : m24617ixm(str, 0, str.length());
        if (inetAddressM24617ixm == null) {
            return null;
        }
        byte[] address = inetAddressM24617ixm.getAddress();
        if (address.length == 16) {
            N.m18281oBRSAaY(address, "address");
            return m24616RSAaYb(address);
        }
        if (address.length == 4) {
            return inetAddressM24617ixm.getHostAddress();
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
