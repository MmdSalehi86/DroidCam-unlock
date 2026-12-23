package com.dev47apps.obsdroidcam;

import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.vungle.ads.internal.util.fsu.Rmgpdv;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㲀ù㱤ò㨯ÿ㲙C㦐µ㬎ñᛙå㰤i㥋xソmᒆËỡë㑖㷖ᑨ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2418Cixm {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String[] f23326oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C2418Cixm f23325zyhKqkFVOX = new C2418Cixm();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C0100 f23322EcrQTnpuWeUzy = C0100.f23351RSAaY.m25770RSAaYb("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String[] f23324ixm = {"DATA", "HEADERS", NIUmUeJA.GIpvvqBSk, "RST_STREAM", "SETTINGS", "PUSH_PROMISE", Rmgpdv.pZLJJD, "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String[] f23323RSAaYb = new String[64];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m25742EcrQTnpuWeUzy(int i) {
        String[] strArr = f23324ixm;
        return i < strArr.length ? strArr[i] : Jp.m17827ixm("0x%02x", Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m25743ixm(boolean z, int i, int i2, int i3, int i4) {
        return Jp.m17827ixm("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), m25742EcrQTnpuWeUzy(i3), m25744zyhKqkFVOX(i3, i4));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m25744zyhKqkFVOX(int i, int i2) {
        String str;
        if (i2 == 0) {
            return "";
        }
        if (i != 2 && i != 3) {
            if (i == 4 || i == 6) {
                return i2 == 1 ? "ACK" : f23326oBRSAaY[i2];
            }
            if (i != 7 && i != 8) {
                String[] strArr = f23323RSAaYb;
                if (i2 < strArr.length) {
                    str = strArr[i2];
                    N.m18273ixm(str);
                } else {
                    str = f23326oBRSAaY[i2];
                }
                String str2 = str;
                if (i != 5 || (i2 & 4) == 0) {
                    return (i != 0 || (i2 & 32) == 0) ? str2 : Mk.m18194EcrQTnpuWeU(str2, "PRIORITY", "COMPRESSED", false, 4, null);
                }
                return Mk.m18194EcrQTnpuWeU(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return f23326oBRSAaY[i2];
    }

    static {
        String[] strArr = new String[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            String binaryString = Integer.toBinaryString(i2);
            N.m18281oBRSAaY(binaryString, "toBinaryString(it)");
            strArr[i2] = Mk.m18201ZsNJMlCixm(Jp.m17827ixm("%8s", binaryString), ' ', '0', false, 4, null);
        }
        f23326oBRSAaY = strArr;
        String[] strArr2 = f23323RSAaYb;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i3 = iArr[0];
        strArr2[i3 | 8] = N.m18266DjtfZs(strArr2[i3], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i4 = 0;
        while (i4 < 3) {
            int i5 = iArr2[i4];
            i4++;
            int i6 = iArr[0];
            String[] strArr3 = f23323RSAaYb;
            int i7 = i6 | i5;
            StringBuilder sb = new StringBuilder();
            sb.append((Object) strArr3[i6]);
            sb.append('|');
            sb.append((Object) strArr3[i5]);
            strArr3[i7] = sb.toString();
            strArr3[i7 | 8] = ((Object) strArr3[i6]) + '|' + ((Object) strArr3[i5]) + "|PADDED";
        }
        int length = f23323RSAaYb.length;
        while (i < length) {
            int i8 = i + 1;
            String[] strArr4 = f23323RSAaYb;
            if (strArr4[i] == null) {
                strArr4[i] = f23326oBRSAaY[i];
            }
            i = i8;
        }
    }
}
