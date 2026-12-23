package com.google.android.gms.internal.ads;

import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgp {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f41523zyhKqkFVOX = {0, 0, 0, 1};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final float[] f41520EcrQTnpuWeUzy = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f41522ixm = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int[] f41521RSAaYb = new int[10];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m37189EcrQTnpuWeUzy(zzv zzvVar, byte[] bArr, int i) {
        String strM37204zyhKqkFVOX = m37204zyhKqkFVOX(zzvVar);
        if (strM37204zyhKqkFVOX == null) {
            return false;
        }
        int iHashCode = strM37204zyhKqkFVOX.hashCode();
        if (iHashCode != -1662541442) {
            if (iHashCode != 1331836730) {
                return iHashCode == 1331856911 && strM37204zyhKqkFVOX.equals("video/vvc") && ((bArr[5] & 248) >> 3) == 23;
            }
            return strM37204zyhKqkFVOX.equals("video/avc") && (bArr[4] & 31) == 6;
        }
        if (strM37204zyhKqkFVOX.equals("video/hevc") && ((bArr[4] & 126) >> 1) == 39) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static zzgd m37190DjtfZs(zzgw zzgwVar) {
        zzgwVar.m37523zyhKqkFVOX();
        return new zzgd(zzgwVar.m37525jtfZsNJMlC(6), zzgwVar.m37525jtfZsNJMlC(6), zzgwVar.m37525jtfZsNJMlC(3) - 1);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m37191RSAaYb(byte[] bArr, int i, int i2, zzv zzvVar) {
        String str = zzvVar.f44838EcrQTnpuWeU;
        if (Objects.equals(str, "video/avc")) {
            byte b = bArr[4];
            if (((b & 96) >> 5) != 0) {
                return true;
            }
            int i3 = b & 31;
            return (i3 == 1 || i3 == 9 || i3 == 14) ? false : true;
        }
        if (Objects.equals(str, "video/hevc")) {
            zzgd zzgdVarM37190DjtfZs = m37190DjtfZs(new zzgw(bArr, 4, i2 + 4));
            int i4 = zzgdVarM37190DjtfZs.f40481zyhKqkFVOX;
            if (i4 == 35) {
                return false;
            }
            return (i4 <= 14 && i4 % 2 == 0 && zzgdVarM37190DjtfZs.f40480ixm == zzvVar.f44848ZsNJMlCixm + (-1)) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m37192fZsNJMl(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m37193EcrQTnpuWeU(zzgw zzgwVar) {
        int iM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY() + 1;
        zzgwVar.m37517EcrQTnpuWeUzy(8);
        for (int i = 0; i < iM37526qkFVOXoBRSAaY; i++) {
            zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37523zyhKqkFVOX();
        }
        zzgwVar.m37517EcrQTnpuWeUzy(20);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m37194lCixm(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        zzgtj.m37382lCixm(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            m37192fZsNJMl(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            m37192fZsNJMl(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            m37192fZsNJMl(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    m37192fZsNJMl(zArr);
                    return i6;
                }
                i5 = i6;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m37195RSAaYbLdHgwGP(int i, int i2, int i3, int i4) {
        return i - ((i2 == 1 ? 2 : 1) * (i3 + i4));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c A[SYNTHETIC] */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static zzge m37196qkFVOXoB(zzgw zzgwVar, boolean z, int i, zzge zzgeVar) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean zM37527oBRSAaY;
        int iM37525jtfZsNJMlC;
        int i5;
        int i6;
        int[] iArr2 = new int[6];
        if (!z) {
            if (zzgeVar != null) {
                int i7 = zzgeVar.f40625zyhKqkFVOX;
                zM37527oBRSAaY = zzgeVar.f40622EcrQTnpuWeUzy;
                iM37525jtfZsNJMlC = zzgeVar.f40624ixm;
                i5 = zzgeVar.f40623RSAaYb;
                iArr2 = zzgeVar.f40627oBRSAaY;
                i2 = i7;
            } else {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
            }
            int iM37525jtfZsNJMlC2 = zzgwVar.m37525jtfZsNJMlC(8);
            i6 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                if (zzgwVar.m37527oBRSAaY()) {
                    i6 += 88;
                }
                if (zzgwVar.m37527oBRSAaY()) {
                    i6 += 8;
                }
            }
            zzgwVar.m37517EcrQTnpuWeUzy(i6);
            if (i > 0) {
                int i9 = 8 - i;
                zzgwVar.m37517EcrQTnpuWeUzy(i9 + i9);
            }
            return new zzge(i2, z2, i3, i4, iArr, iM37525jtfZsNJMlC2);
        }
        int iM37525jtfZsNJMlC3 = zzgwVar.m37525jtfZsNJMlC(2);
        zM37527oBRSAaY = zzgwVar.m37527oBRSAaY();
        iM37525jtfZsNJMlC = zzgwVar.m37525jtfZsNJMlC(5);
        i5 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (zzgwVar.m37527oBRSAaY()) {
                i5 |= 1 << i10;
            }
        }
        for (int i11 = 0; i11 < 6; i11++) {
            iArr2[i11] = zzgwVar.m37525jtfZsNJMlC(8);
        }
        i2 = iM37525jtfZsNJMlC3;
        iArr = iArr2;
        z2 = zM37527oBRSAaY;
        i3 = iM37525jtfZsNJMlC;
        i4 = i5;
        int iM37525jtfZsNJMlC4 = zzgwVar.m37525jtfZsNJMlC(8);
        i6 = 0;
        while (i8 < i) {
            if (zzgwVar.m37527oBRSAaY()) {
                i6 += 88;
            }
            if (zzgwVar.m37527oBRSAaY()) {
                i6 += 8;
            }
        }
        zzgwVar.m37517EcrQTnpuWeUzy(i6);
        if (i > 0) {
            int i12 = 8 - i;
            zzgwVar.m37517EcrQTnpuWeUzy(i12 + i12);
        }
        return new zzge(i2, z2, i3, i4, iArr, iM37525jtfZsNJMlC4);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m37197ixm(zzv zzvVar) {
        String strM37204zyhKqkFVOX = m37204zyhKqkFVOX(zzvVar);
        if (Objects.equals(strM37204zyhKqkFVOX, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strM37204zyhKqkFVOX, "video/hevc") || Objects.equals(strM37204zyhKqkFVOX, "video/vvc")) ? 2 : 0;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static zzgn m37198puWeUzyhK(byte[] bArr, int i, int i2) {
        zzgw zzgwVar = new zzgw(bArr, 4, i2);
        int iM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY();
        int iM37526qkFVOXoBRSAaY2 = zzgwVar.m37526qkFVOXoBRSAaY();
        zzgwVar.m37523zyhKqkFVOX();
        return new zzgn(iM37526qkFVOXoBRSAaY, iM37526qkFVOXoBRSAaY2, zzgwVar.m37527oBRSAaY());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m37199zyhKqkFVOX(byte[] bArr, int i) {
        int i2;
        synchronized (f41522ixm) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    try {
                        if (i3 >= i - 2) {
                            i3 = i;
                            break;
                        }
                        int i5 = i3 + 1;
                        if (bArr[i3] == 0 && bArr[i5] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3 = i5;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = f41521RSAaYb;
                    int length = iArr.length;
                    if (length <= i4) {
                        f41521RSAaYb = Arrays.copyOf(iArr, length + length);
                    }
                    f41521RSAaYb[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = f41521RSAaYb[i8] - i6;
                System.arraycopy(bArr, i6, bArr, i7, i9);
                int i10 = i7 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i7 = i10 + 2;
                bArr[i11] = 0;
                i6 += i9 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i7, i2 - i7);
        }
        return i2;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static String m37200YbLdHgwGPDjtfZsN(List list) {
        for (int i = 0; i < list.size(); i++) {
            byte[] bArr = (byte[]) list.get(i);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
                zzgwj zzgwjVar = new zzgwj();
                int i2 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i2 >= length2) {
                        break;
                    }
                    int iM37194lCixm = m37194lCixm(bArr, i2, length2, zArr);
                    if (iM37194lCixm != length2) {
                        zzgwjVar.m37550qkFVOXoBRSAaY(Integer.valueOf(iM37194lCixm));
                    }
                    i2 = iM37194lCixm + 3;
                }
                zzgwm zzgwmVarM37547fZsNJMl = zzgwjVar.m37547fZsNJMl();
                for (int i3 = 0; i3 < zzgwmVarM37547fZsNJMl.size(); i3++) {
                    if (((Integer) zzgwmVarM37547fZsNJMl.get(i3)).intValue() + 3 < length) {
                        zzgw zzgwVar = new zzgw(bArr, ((Integer) zzgwmVarM37547fZsNJMl.get(i3)).intValue() + 3, length);
                        zzgd zzgdVarM37190DjtfZs = m37190DjtfZs(zzgwVar);
                        if (zzgdVarM37190DjtfZs.f40481zyhKqkFVOX == 33 && zzgdVarM37190DjtfZs.f40479EcrQTnpuWeUzy == 0) {
                            zzgwVar.m37517EcrQTnpuWeUzy(4);
                            int iM37525jtfZsNJMlC = zzgwVar.m37525jtfZsNJMlC(3);
                            zzgwVar.m37523zyhKqkFVOX();
                            zzge zzgeVarM37196qkFVOXoB = m37196qkFVOXoB(zzgwVar, true, iM37525jtfZsNJMlC, null);
                            return zzdq.m34073ixm(zzgeVarM37196qkFVOXoB.f40625zyhKqkFVOX, zzgeVarM37196qkFVOXoB.f40622EcrQTnpuWeUzy, zzgeVarM37196qkFVOXoB.f40624ixm, zzgeVarM37196qkFVOXoB.f40623RSAaYb, zzgeVarM37196qkFVOXoB.f40627oBRSAaY, zzgeVarM37196qkFVOXoB.f40626jtfZsNJMlC);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m37201zyhKq(int i, int i2, int i3, int i4) {
        int i5 = 2;
        if (i2 != 1 && i2 != 2) {
            i5 = 1;
        }
        return i - (i5 * (i3 + i4));
    }

    /* JADX WARN: Code duplicated, block: B:458:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0152  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzgm m37202jtfZsNJMlC(byte[] bArr, int i, int i2) {
        int i3;
        zzgl zzglVar;
        boolean z;
        int iM37525jtfZsNJMlC;
        int iM37525jtfZsNJMlC2;
        int iM37525jtfZsNJMlC3;
        int iM37525jtfZsNJMlC4;
        int i4;
        int i5;
        int i6;
        boolean[][] zArr;
        int[] iArr;
        boolean[][] zArr2;
        int[] iArr2;
        int i7;
        int i8;
        boolean zM37527oBRSAaY;
        int i9;
        int i10;
        int i11;
        int iM37526qkFVOXoBRSAaY;
        int i12;
        int i13;
        int i14;
        boolean z2;
        boolean z3;
        zzgw zzgwVar = new zzgw(bArr, i, i2);
        zzgd zzgdVarM37190DjtfZs = m37190DjtfZs(zzgwVar);
        zzgwVar.m37517EcrQTnpuWeUzy(4);
        boolean zM37527oBRSAaY2 = zzgwVar.m37527oBRSAaY();
        boolean zM37527oBRSAaY3 = zzgwVar.m37527oBRSAaY();
        int iM37525jtfZsNJMlC5 = zzgwVar.m37525jtfZsNJMlC(6);
        int i15 = iM37525jtfZsNJMlC5 + 1;
        int iM37525jtfZsNJMlC6 = zzgwVar.m37525jtfZsNJMlC(3);
        zzgwVar.m37517EcrQTnpuWeUzy(17);
        zzge zzgeVarM37196qkFVOXoB = m37196qkFVOXoB(zzgwVar, true, iM37525jtfZsNJMlC6, null);
        for (int i16 = true != zzgwVar.m37527oBRSAaY() ? iM37525jtfZsNJMlC6 : 0; i16 <= iM37525jtfZsNJMlC6; i16++) {
            zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37526qkFVOXoBRSAaY();
        }
        int iM37525jtfZsNJMlC7 = zzgwVar.m37525jtfZsNJMlC(6);
        int iM37526qkFVOXoBRSAaY2 = zzgwVar.m37526qkFVOXoBRSAaY() + 1;
        int i17 = 6;
        zzgf zzgfVar = new zzgf(zzgwm.m37563zyhKqkFVOX(zzgeVarM37196qkFVOXoB), new int[1]);
        boolean z4 = i15 >= 2 && iM37526qkFVOXoBRSAaY2 >= 2;
        boolean z5 = zM37527oBRSAaY2 && zM37527oBRSAaY3;
        int i18 = 1;
        int i19 = iM37525jtfZsNJMlC7 + 1;
        if (!z4 || !z5 || i19 < i15) {
            return new zzgm(zzgdVarM37190DjtfZs, null, zzgfVar, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, iM37526qkFVOXoBRSAaY2, i19);
        int[] iArr4 = new int[iM37526qkFVOXoBRSAaY2];
        int[] iArr5 = new int[iM37526qkFVOXoBRSAaY2];
        iArr3[0][0] = 0;
        iArr4[0] = 1;
        iArr5[0] = 0;
        for (int i20 = 1; i20 < iM37526qkFVOXoBRSAaY2; i20++) {
            int i21 = 0;
            for (int i22 = 0; i22 <= iM37525jtfZsNJMlC7; i22++) {
                if (zzgwVar.m37527oBRSAaY()) {
                    iArr3[i20][i21] = i22;
                    iArr5[i20] = i22;
                    i21++;
                }
                iArr4[i20] = i21;
            }
        }
        if (zzgwVar.m37527oBRSAaY()) {
            zzgwVar.m37517EcrQTnpuWeUzy(64);
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37526qkFVOXoBRSAaY();
            }
            int iM37526qkFVOXoBRSAaY3 = zzgwVar.m37526qkFVOXoBRSAaY();
            int i23 = 0;
            while (i23 < iM37526qkFVOXoBRSAaY3) {
                zzgwVar.m37526qkFVOXoBRSAaY();
                if (i23 == 0 || zzgwVar.m37527oBRSAaY()) {
                    boolean zM37527oBRSAaY4 = zzgwVar.m37527oBRSAaY();
                    boolean zM37527oBRSAaY5 = zzgwVar.m37527oBRSAaY();
                    if (zM37527oBRSAaY4 || zM37527oBRSAaY5) {
                        zM37527oBRSAaY = zzgwVar.m37527oBRSAaY();
                        iM37526qkFVOXoBRSAaY3 = iM37526qkFVOXoBRSAaY3;
                        if (zM37527oBRSAaY) {
                            zzgwVar.m37517EcrQTnpuWeUzy(19);
                        }
                        zzgwVar.m37517EcrQTnpuWeUzy(8);
                        if (zM37527oBRSAaY) {
                            zzgwVar.m37517EcrQTnpuWeUzy(4);
                        }
                        zzgwVar.m37517EcrQTnpuWeUzy(15);
                        i10 = zM37527oBRSAaY4;
                        i9 = zM37527oBRSAaY5;
                    } else {
                        z3 = zM37527oBRSAaY4;
                        z2 = zM37527oBRSAaY5;
                    }
                    i11 = 0;
                    while (i11 <= iM37525jtfZsNJMlC6) {
                        if (!zzgwVar.m37527oBRSAaY() || zzgwVar.m37527oBRSAaY()) {
                            zzgwVar.m37526qkFVOXoBRSAaY();
                        } else {
                            if (zzgwVar.m37527oBRSAaY()) {
                                iM37526qkFVOXoBRSAaY = 0;
                            }
                            zzgd zzgdVar = zzgdVarM37190DjtfZs;
                            i12 = i10 + i9;
                            int[][] iArr6 = iArr3;
                            i13 = 0;
                            while (i13 < i12) {
                                int i24 = i12;
                                for (i14 = 0; i14 <= iM37526qkFVOXoBRSAaY; i14++) {
                                    zzgwVar.m37526qkFVOXoBRSAaY();
                                    zzgwVar.m37526qkFVOXoBRSAaY();
                                    if (zM37527oBRSAaY) {
                                        zzgwVar.m37526qkFVOXoBRSAaY();
                                        zzgwVar.m37526qkFVOXoBRSAaY();
                                    }
                                    zzgwVar.m37523zyhKqkFVOX();
                                }
                                i13++;
                                i12 = i24;
                            }
                            i11++;
                            zzgdVarM37190DjtfZs = zzgdVar;
                            iArr3 = iArr6;
                        }
                        iM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY();
                        zzgd zzgdVar2 = zzgdVarM37190DjtfZs;
                        i12 = i10 + i9;
                        int[][] iArr7 = iArr3;
                        i13 = 0;
                        while (i13 < i12) {
                            int i25 = i12;
                            while (i14 <= iM37526qkFVOXoBRSAaY) {
                                zzgwVar.m37526qkFVOXoBRSAaY();
                                zzgwVar.m37526qkFVOXoBRSAaY();
                                if (zM37527oBRSAaY) {
                                    zzgwVar.m37526qkFVOXoBRSAaY();
                                    zzgwVar.m37526qkFVOXoBRSAaY();
                                }
                                zzgwVar.m37523zyhKqkFVOX();
                            }
                            i13++;
                            i12 = i25;
                        }
                        i11++;
                        zzgdVarM37190DjtfZs = zzgdVar2;
                        iArr3 = iArr7;
                    }
                    i23++;
                    iM37526qkFVOXoBRSAaY3 = iM37526qkFVOXoBRSAaY3;
                } else {
                    z3 = false;
                    z2 = false;
                }
                zM37527oBRSAaY = false;
                i10 = z3;
                i9 = z2;
                i11 = 0;
                while (i11 <= iM37525jtfZsNJMlC6) {
                    if (zzgwVar.m37527oBRSAaY()) {
                        zzgwVar.m37526qkFVOXoBRSAaY();
                        iM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY();
                    } else {
                        zzgwVar.m37526qkFVOXoBRSAaY();
                        iM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY();
                    }
                    zzgd zzgdVar3 = zzgdVarM37190DjtfZs;
                    i12 = i10 + i9;
                    int[][] iArr8 = iArr3;
                    i13 = 0;
                    while (i13 < i12) {
                        int i26 = i12;
                        while (i14 <= iM37526qkFVOXoBRSAaY) {
                            zzgwVar.m37526qkFVOXoBRSAaY();
                            zzgwVar.m37526qkFVOXoBRSAaY();
                            if (zM37527oBRSAaY) {
                                zzgwVar.m37526qkFVOXoBRSAaY();
                                zzgwVar.m37526qkFVOXoBRSAaY();
                            }
                            zzgwVar.m37523zyhKqkFVOX();
                        }
                        i13++;
                        i12 = i26;
                    }
                    i11++;
                    zzgdVarM37190DjtfZs = zzgdVar3;
                    iArr3 = iArr8;
                }
                i23++;
                iM37526qkFVOXoBRSAaY3 = iM37526qkFVOXoBRSAaY3;
            }
        }
        zzgd zzgdVar4 = zzgdVarM37190DjtfZs;
        int[][] iArr9 = iArr3;
        if (!zzgwVar.m37527oBRSAaY()) {
            return new zzgm(zzgdVar4, null, zzgfVar, null, null);
        }
        zzgwVar.m37521ixm();
        zzge zzgeVarM37196qkFVOXoB2 = m37196qkFVOXoB(zzgwVar, false, iM37525jtfZsNJMlC6, zzgeVarM37196qkFVOXoB);
        boolean zM37527oBRSAaY6 = zzgwVar.m37527oBRSAaY();
        boolean[] zArr3 = new boolean[16];
        int i27 = 0;
        for (int i28 = 0; i28 < 16; i28++) {
            boolean zM37527oBRSAaY7 = zzgwVar.m37527oBRSAaY();
            zArr3[i28] = zM37527oBRSAaY7;
            if (zM37527oBRSAaY7) {
                i27++;
            }
        }
        if (i27 == 0 || !zArr3[1]) {
            return new zzgm(zzgdVar4, null, zzgfVar, null, null);
        }
        int i29 = i27 + 1;
        int[] iArr10 = new int[i27];
        for (int i30 = 0; i30 < i27 - (zM37527oBRSAaY6 ? 1 : 0); i30++) {
            iArr10[i30] = zzgwVar.m37525jtfZsNJMlC(3);
        }
        int[] iArr11 = new int[i29];
        if (zM37527oBRSAaY6) {
            for (int i31 = 1; i31 < i27; i31++) {
                for (int i32 = 0; i32 < i31; i32++) {
                    iArr11[i31] = iArr11[i31] + iArr10[i32] + 1;
                }
            }
            iArr11[i27] = 6;
        }
        int[][] iArr12 = (int[][]) Array.newInstance((Class<?>) cls, i15, i27);
        int[] iArr13 = new int[i15];
        iArr13[0] = 0;
        boolean zM37527oBRSAaY8 = zzgwVar.m37527oBRSAaY();
        int i33 = 1;
        while (i33 < i15) {
            if (zM37527oBRSAaY8) {
                iArr13[i33] = zzgwVar.m37525jtfZsNJMlC(i17);
            } else {
                iArr13[i33] = i33;
            }
            if (zM37527oBRSAaY6) {
                i8 = i33;
                int i34 = 0;
                while (i34 < i27) {
                    int i35 = i34 + 1;
                    iArr12[i8][i34] = (iArr13[i8] & ((1 << iArr11[i35]) - 1)) >> iArr11[i34];
                    i34 = i35;
                }
            } else {
                int i36 = 0;
                while (i36 < i27) {
                    iArr12[i33][i36] = zzgwVar.m37525jtfZsNJMlC(iArr10[i36] + 1);
                    i36++;
                    i33 = i33;
                }
                i8 = i33;
            }
            i33 = i8 + 1;
            i17 = 6;
        }
        int[] iArr14 = new int[i19];
        int i37 = 1;
        int i38 = 0;
        while (i38 < i15) {
            iArr14[iArr13[i38]] = -1;
            int[] iArr15 = iArr14;
            int i39 = 0;
            int i40 = 0;
            while (i39 < 16) {
                if (zArr3[i39]) {
                    i7 = i18;
                    if (i39 == i7) {
                        iArr15[iArr13[i38]] = iArr12[i38][i40];
                        i39 = i7;
                    }
                    i40++;
                } else {
                    i7 = i18;
                }
                i39 += i7;
                i18 = i7;
            }
            if (i38 > 0) {
                int i41 = 0;
                while (true) {
                    if (i41 >= i38) {
                        i37++;
                        break;
                    }
                    if (iArr15[iArr13[i38]] == iArr15[iArr13[i41]]) {
                        break;
                    }
                    i41++;
                }
            }
            i38++;
            iArr14 = iArr15;
            i18 = 1;
        }
        int[] iArr16 = iArr14;
        int iM37525jtfZsNJMlC8 = zzgwVar.m37525jtfZsNJMlC(4);
        if (i37 < 2 || iM37525jtfZsNJMlC8 == 0) {
            return new zzgm(zzgdVar4, null, zzgfVar, null, null);
        }
        int[] iArr17 = new int[i37];
        for (int i42 = 0; i42 < i37; i42++) {
            iArr17[i42] = zzgwVar.m37525jtfZsNJMlC(iM37525jtfZsNJMlC8);
        }
        int[] iArr18 = new int[i19];
        for (int i43 = 0; i43 < i15; i43++) {
            iArr18[Math.min(iArr13[i43], iM37525jtfZsNJMlC7)] = i43;
        }
        zzgwj zzgwjVar = new zzgwj();
        int i44 = 0;
        while (i44 <= iM37525jtfZsNJMlC7) {
            int[] iArr19 = iArr17;
            int i45 = i37;
            int iMin = Math.min(iArr16[i44], i45 - 1);
            int[] iArr20 = iArr18;
            zzgwjVar.m37550qkFVOXoBRSAaY(new zzgc(iArr20[i44], iMin >= 0 ? iArr19[iMin] : -1));
            i44++;
            i37 = i45;
            iArr17 = iArr19;
            iArr18 = iArr20;
        }
        zzgwm zzgwmVarM37547fZsNJMl = zzgwjVar.m37547fZsNJMl();
        if (((zzgc) zzgwmVarM37547fZsNJMl.get(0)).f40399EcrQTnpuWeUzy == -1) {
            return new zzgm(zzgdVar4, null, zzgfVar, null, null);
        }
        int i46 = 1;
        while (true) {
            zzgd zzgdVar5 = zzgdVar4;
            if (i46 > iM37525jtfZsNJMlC7) {
                zzgdVar4 = zzgdVar5;
                i3 = -1;
                i46 = -1;
                break;
            }
            zzgdVar4 = zzgdVar5;
            i3 = -1;
            if (((zzgc) zzgwmVarM37547fZsNJMl.get(i46)).f40399EcrQTnpuWeUzy != -1) {
                break;
            }
            i46++;
        }
        if (i46 == i3) {
            return new zzgm(zzgdVar4, null, zzgfVar, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i15, i15);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i15, i15);
        int i47 = 1;
        while (i47 < i15) {
            boolean[][] zArr6 = zArr5;
            for (int i48 = 0; i48 < i47; i48++) {
                boolean[] zArr7 = zArr4[i47];
                boolean[] zArr8 = zArr6[i47];
                boolean zM37527oBRSAaY9 = zzgwVar.m37527oBRSAaY();
                zArr8[i48] = zM37527oBRSAaY9;
                zArr7[i48] = zM37527oBRSAaY9;
            }
            i47++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i49 = 1; i49 < i15; i49++) {
            int i50 = 0;
            while (i50 < iM37525jtfZsNJMlC5) {
                int i51 = i50;
                for (int i52 = 0; i52 < i49; i52++) {
                    boolean[] zArr10 = zArr9[i49];
                    if (zArr10[i52] && zArr9[i52][i51]) {
                        zArr10[i51] = true;
                        break;
                    }
                }
                i50 = i51 + 1;
            }
        }
        int[] iArr21 = new int[i19];
        int i53 = 0;
        while (i53 < i15) {
            int[] iArr22 = iArr21;
            int i54 = 0;
            for (int i55 = 0; i55 < i53; i55++) {
                i54 += zArr4[i53][i55] ? 1 : 0;
            }
            iArr22[iArr13[i53]] = i54;
            i53++;
            iArr21 = iArr22;
        }
        int[] iArr23 = iArr21;
        int i56 = 0;
        for (int i57 = 0; i57 < i15; i57++) {
            if (iArr23[iArr13[i57]] == 0) {
                i56++;
            }
        }
        if (i56 > 1) {
            return new zzgm(zzgdVar4, null, zzgfVar, null, null);
        }
        int[] iArr24 = new int[i15];
        int[] iArr25 = new int[iM37526qkFVOXoBRSAaY2];
        if (zzgwVar.m37527oBRSAaY()) {
            int i58 = 0;
            while (i58 < i15) {
                int i59 = i58;
                iArr24[i59] = zzgwVar.m37525jtfZsNJMlC(3);
                i58 = i59 + 1;
            }
        } else {
            Arrays.fill(iArr24, 0, i15, iM37525jtfZsNJMlC6);
        }
        int i60 = 0;
        while (i60 < iM37526qkFVOXoBRSAaY2) {
            int[] iArr26 = iArr24;
            int i61 = i60;
            int[] iArr27 = iArr13;
            int iMax = 0;
            for (int i62 = 0; i62 < iArr4[i61]; i62++) {
                iMax = Math.max(iMax, iArr26[((zzgc) zzgwmVarM37547fZsNJMl.get(iArr9[i61][i62])).f40400zyhKqkFVOX]);
            }
            iArr25[i61] = iMax + 1;
            i60 = i61 + 1;
            iArr24 = iArr26;
            iArr13 = iArr27;
        }
        int[] iArr28 = iArr13;
        if (zzgwVar.m37527oBRSAaY()) {
            int i63 = 0;
            while (i63 < iM37525jtfZsNJMlC5) {
                int i64 = i63 + 1;
                int i65 = i64;
                while (i65 < i15) {
                    if (zArr4[i65][i63]) {
                        zzgwVar.m37517EcrQTnpuWeUzy(3);
                    }
                    i65++;
                    i63 = i63;
                }
                i63 = i64;
            }
        }
        zzgwVar.m37523zyhKqkFVOX();
        int iM37526qkFVOXoBRSAaY4 = zzgwVar.m37526qkFVOXoBRSAaY() + 1;
        zzgwj zzgwjVar2 = new zzgwj();
        zzgwjVar2.m37550qkFVOXoBRSAaY(zzgeVarM37196qkFVOXoB);
        if (iM37526qkFVOXoBRSAaY4 > 1) {
            zzgwjVar2.m37550qkFVOXoBRSAaY(zzgeVarM37196qkFVOXoB2);
            for (int i66 = 2; i66 < iM37526qkFVOXoBRSAaY4; i66++) {
                zzgeVarM37196qkFVOXoB2 = m37196qkFVOXoB(zzgwVar, zzgwVar.m37527oBRSAaY(), iM37525jtfZsNJMlC6, zzgeVarM37196qkFVOXoB2);
                zzgwjVar2.m37550qkFVOXoBRSAaY(zzgeVarM37196qkFVOXoB2);
            }
        }
        zzgwm zzgwmVarM37547fZsNJMl2 = zzgwjVar2.m37547fZsNJMl();
        int iM37526qkFVOXoBRSAaY5 = zzgwVar.m37526qkFVOXoBRSAaY() + iM37526qkFVOXoBRSAaY2;
        if (iM37526qkFVOXoBRSAaY5 > iM37526qkFVOXoBRSAaY2) {
            return new zzgm(zzgdVar4, null, zzgfVar, null, null);
        }
        int iM37525jtfZsNJMlC9 = zzgwVar.m37525jtfZsNJMlC(2);
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) cls2, iM37526qkFVOXoBRSAaY5, i19);
        int[] iArr29 = new int[iM37526qkFVOXoBRSAaY5];
        int i67 = 0;
        int[] iArr30 = new int[iM37526qkFVOXoBRSAaY5];
        int i68 = 0;
        while (i68 < iM37526qkFVOXoBRSAaY2) {
            iArr29[i68] = i67;
            int i69 = i68;
            int i70 = iArr5[i69];
            iArr30[i69] = i70;
            if (iM37525jtfZsNJMlC9 == 0) {
                iArr = iArr5;
                zArr2 = zArr11;
                iArr2 = iArr29;
                Arrays.fill(zArr11[i69], i67, iArr4[i69], true);
                iArr2[i69] = iArr4[i69];
            } else {
                iArr = iArr5;
                zArr2 = zArr11;
                iArr2 = iArr29;
                if (iM37525jtfZsNJMlC9 == 1) {
                    for (int i71 = 0; i71 < iArr4[i69]; i71++) {
                        zArr2[i69][i71] = iArr9[i69][i71] == i70;
                    }
                    iArr2[i69] = 1;
                } else {
                    i67 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i68 = i69 + 1;
                iArr5 = iArr;
                zArr11 = zArr2;
                iArr29 = iArr2;
            }
            i67 = 0;
            i68 = i69 + 1;
            iArr5 = iArr;
            zArr11 = zArr2;
            iArr29 = iArr2;
        }
        boolean[][] zArr12 = zArr11;
        int[] iArr31 = iArr29;
        int[] iArr32 = new int[i19];
        int i72 = 2;
        int[] iArr33 = new int[2];
        iArr33[1] = i19;
        iArr33[i67] = iM37526qkFVOXoBRSAaY5;
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr33);
        int i73 = 1;
        int i74 = 0;
        while (i73 < iM37526qkFVOXoBRSAaY5) {
            if (iM37525jtfZsNJMlC9 == i72) {
                for (int i75 = 0; i75 < iArr4[i73]; i75++) {
                    zArr12[i73][i75] = zzgwVar.m37527oBRSAaY();
                    int i76 = iArr31[i73];
                    boolean z6 = zArr12[i73][i75];
                    iArr31[i73] = i76 + (z6 ? 1 : 0);
                    if (z6) {
                        iArr30[i73] = iArr9[i73][i75];
                    }
                }
            }
            if (i74 == 0) {
                i4 = 0;
                if (iArr9[i73][0] == 0 && zArr12[i73][0]) {
                    i74 = 0;
                    for (int i77 = 1; i77 < iArr4[i73]; i77++) {
                        if (iArr9[i73][i77] == i46 && zArr12[i73][i46]) {
                            i74 = i73;
                        }
                    }
                } else {
                    i74 = 0;
                }
            } else {
                i4 = 0;
            }
            int i78 = i4;
            while (i78 < iArr4[i73]) {
                if (iM37526qkFVOXoBRSAaY4 > 1) {
                    zArr13[i73][i78] = zArr12[i73][i78];
                    zArr = zArr4;
                    i5 = iM37526qkFVOXoBRSAaY4;
                    int iM37683ixm = zzgzw.m37683ixm(iM37526qkFVOXoBRSAaY4, RoundingMode.CEILING);
                    if (zArr13[i73][i78]) {
                        i6 = iM37525jtfZsNJMlC9;
                        break;
                    }
                    int i79 = ((zzgc) zzgwmVarM37547fZsNJMl.get(iArr9[i73][i78])).f40400zyhKqkFVOX;
                    int i80 = i4;
                    while (true) {
                        if (i80 >= i78) {
                            i6 = iM37525jtfZsNJMlC9;
                            break;
                        }
                        i6 = iM37525jtfZsNJMlC9;
                        if (zArr9[i79][((zzgc) zzgwmVarM37547fZsNJMl.get(iArr9[i73][i80])).f40400zyhKqkFVOX]) {
                            zArr13[i73][i78] = true;
                            break;
                        }
                        i80++;
                        iM37525jtfZsNJMlC9 = i6;
                    }
                    if (zArr13[i73][i78]) {
                        if (i74 <= 0 || i73 != i74) {
                            zzgwVar.m37517EcrQTnpuWeUzy(iM37683ixm);
                        } else {
                            iArr32[i78] = zzgwVar.m37525jtfZsNJMlC(iM37683ixm);
                        }
                    }
                } else {
                    i5 = iM37526qkFVOXoBRSAaY4;
                    i6 = iM37525jtfZsNJMlC9;
                    zArr = zArr4;
                }
                i78++;
                zArr4 = zArr;
                iM37526qkFVOXoBRSAaY4 = i5;
                iM37525jtfZsNJMlC9 = i6;
            }
            int i81 = iM37526qkFVOXoBRSAaY4;
            int i82 = iM37525jtfZsNJMlC9;
            boolean[][] zArr14 = zArr4;
            if (iArr31[i73] == 1 && iArr23[iArr30[i73]] > 0) {
                zzgwVar.m37523zyhKqkFVOX();
            }
            i73++;
            zArr4 = zArr14;
            iM37526qkFVOXoBRSAaY4 = i81;
            iM37525jtfZsNJMlC9 = i82;
            i72 = 2;
        }
        boolean[][] zArr15 = zArr4;
        if (i74 == 0) {
            return new zzgm(zzgdVar4, null, zzgfVar, null, null);
        }
        zzgd zzgdVar6 = zzgdVar4;
        int iM37526qkFVOXoBRSAaY6 = zzgwVar.m37526qkFVOXoBRSAaY();
        int i83 = iM37526qkFVOXoBRSAaY6 + 1;
        zzgwj zzgwjVarM37554zyhKqkFVO = zzgwm.m37554zyhKqkFVO(i83);
        int[] iArr34 = new int[i15];
        int i84 = 0;
        while (i84 < i83) {
            int iM37525jtfZsNJMlC10 = zzgwVar.m37525jtfZsNJMlC(16);
            zzgwm zzgwmVar = zzgwmVarM37547fZsNJMl;
            int iM37525jtfZsNJMlC11 = zzgwVar.m37525jtfZsNJMlC(16);
            if (zzgwVar.m37527oBRSAaY()) {
                iM37525jtfZsNJMlC2 = zzgwVar.m37525jtfZsNJMlC(2);
                if (iM37525jtfZsNJMlC2 == 3) {
                    zzgwVar.m37523zyhKqkFVOX();
                }
                iM37525jtfZsNJMlC3 = zzgwVar.m37525jtfZsNJMlC(4);
                iM37525jtfZsNJMlC4 = zzgwVar.m37525jtfZsNJMlC(4);
            } else {
                iM37525jtfZsNJMlC2 = 0;
                iM37525jtfZsNJMlC3 = 0;
                iM37525jtfZsNJMlC4 = 0;
            }
            if (zzgwVar.m37527oBRSAaY()) {
                int iM37526qkFVOXoBRSAaY7 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY8 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY9 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY10 = zzgwVar.m37526qkFVOXoBRSAaY();
                iM37525jtfZsNJMlC10 = m37201zyhKq(iM37525jtfZsNJMlC10, iM37525jtfZsNJMlC2, iM37526qkFVOXoBRSAaY7, iM37526qkFVOXoBRSAaY8);
                iM37525jtfZsNJMlC11 = m37195RSAaYbLdHgwGP(iM37525jtfZsNJMlC11, iM37525jtfZsNJMlC2, iM37526qkFVOXoBRSAaY9, iM37526qkFVOXoBRSAaY10);
            }
            zzgwjVarM37554zyhKqkFVO.m37550qkFVOXoBRSAaY(new zzgg(iM37525jtfZsNJMlC2, iM37525jtfZsNJMlC3, iM37525jtfZsNJMlC4, iM37525jtfZsNJMlC10, iM37525jtfZsNJMlC11));
            i84++;
            zzgwmVarM37547fZsNJMl = zzgwmVar;
            zArr13 = zArr13;
            zzgdVar6 = zzgdVar6;
            zzgwmVarM37547fZsNJMl2 = zzgwmVarM37547fZsNJMl2;
        }
        zzgwm zzgwmVar2 = zzgwmVarM37547fZsNJMl;
        zzgd zzgdVar7 = zzgdVar6;
        zzgwm zzgwmVar3 = zzgwmVarM37547fZsNJMl2;
        boolean[][] zArr16 = zArr13;
        if (i83 <= 1 || !zzgwVar.m37527oBRSAaY()) {
            for (int i85 = 1; i85 < i15; i85++) {
                iArr34[i85] = Math.min(i85, iM37526qkFVOXoBRSAaY6);
            }
        } else {
            int iM37683ixm2 = zzgzw.m37683ixm(i83, RoundingMode.CEILING);
            for (int i86 = 1; i86 < i15; i86++) {
                iArr34[i86] = zzgwVar.m37525jtfZsNJMlC(iM37683ixm2);
            }
        }
        zzgh zzghVar = new zzgh(zzgwjVarM37554zyhKqkFVO.m37547fZsNJMl(), iArr34);
        zzgwVar.m37517EcrQTnpuWeUzy(2);
        for (int i87 = 1; i87 < i15; i87++) {
            if (iArr23[iArr28[i87]] == 0) {
                zzgwVar.m37523zyhKqkFVOX();
            }
        }
        for (int i88 = 1; i88 < iM37526qkFVOXoBRSAaY5; i88++) {
            boolean zM37527oBRSAaY10 = zzgwVar.m37527oBRSAaY();
            int i89 = 0;
            while (i89 < iArr25[i88]) {
                if ((i89 <= 0 || !zM37527oBRSAaY10) ? i89 == 0 : zzgwVar.m37527oBRSAaY()) {
                    for (int i90 = 0; i90 < iArr4[i88]; i90++) {
                        if (zArr16[i88][i90]) {
                            zzgwVar.m37526qkFVOXoBRSAaY();
                        }
                    }
                    zzgwVar.m37526qkFVOXoBRSAaY();
                    zzgwVar.m37526qkFVOXoBRSAaY();
                }
                i89++;
            }
        }
        int iM37526qkFVOXoBRSAaY11 = zzgwVar.m37526qkFVOXoBRSAaY() + 2;
        if (zzgwVar.m37527oBRSAaY()) {
            zzgwVar.m37517EcrQTnpuWeUzy(iM37526qkFVOXoBRSAaY11);
        } else {
            for (int i91 = 1; i91 < i15; i91++) {
                for (int i92 = 0; i92 < i91; i92++) {
                    if (zArr15[i91][i92]) {
                        zzgwVar.m37517EcrQTnpuWeUzy(iM37526qkFVOXoBRSAaY11);
                    }
                }
            }
        }
        int iM37526qkFVOXoBRSAaY12 = zzgwVar.m37526qkFVOXoBRSAaY();
        for (int i93 = 1; i93 <= iM37526qkFVOXoBRSAaY12; i93++) {
            zzgwVar.m37517EcrQTnpuWeUzy(8);
        }
        if (zzgwVar.m37527oBRSAaY()) {
            zzgwVar.m37521ixm();
            if (zzgwVar.m37527oBRSAaY() || zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37523zyhKqkFVOX();
            }
            boolean zM37527oBRSAaY11 = zzgwVar.m37527oBRSAaY();
            boolean zM37527oBRSAaY12 = zzgwVar.m37527oBRSAaY();
            if (zM37527oBRSAaY11 || zM37527oBRSAaY12) {
                for (int i94 = 0; i94 < iM37526qkFVOXoBRSAaY2; i94++) {
                    for (int i95 = 0; i95 < iArr25[i94]; i95++) {
                        boolean zM37527oBRSAaY13 = zM37527oBRSAaY11 ? zzgwVar.m37527oBRSAaY() : false;
                        boolean zM37527oBRSAaY14 = zM37527oBRSAaY12 ? zzgwVar.m37527oBRSAaY() : false;
                        if (zM37527oBRSAaY13) {
                            zzgwVar.m37517EcrQTnpuWeUzy(32);
                        }
                        if (zM37527oBRSAaY14) {
                            zzgwVar.m37517EcrQTnpuWeUzy(18);
                        }
                    }
                }
            }
            boolean zM37527oBRSAaY15 = zzgwVar.m37527oBRSAaY();
            if (zM37527oBRSAaY15) {
                z = true;
                iM37525jtfZsNJMlC = zzgwVar.m37525jtfZsNJMlC(4) + 1;
            } else {
                z = true;
                iM37525jtfZsNJMlC = i15;
            }
            zzgwj zzgwjVarM37554zyhKqkFVO2 = zzgwm.m37554zyhKqkFVO(iM37525jtfZsNJMlC);
            int[] iArr35 = new int[i15];
            int i96 = 0;
            while (i96 < iM37525jtfZsNJMlC) {
                zzgwVar.m37517EcrQTnpuWeUzy(3);
                int i97 = z != zzgwVar.m37527oBRSAaY() ? 2 : 1;
                int iM39145EcrQTnpuWeUzy = zzi.m39145EcrQTnpuWeUzy(zzgwVar.m37525jtfZsNJMlC(8));
                int iM39148ixm = zzi.m39148ixm(zzgwVar.m37525jtfZsNJMlC(8));
                zzgwVar.m37517EcrQTnpuWeUzy(8);
                zzgwjVarM37554zyhKqkFVO2.m37550qkFVOXoBRSAaY(new zzgk(iM39145EcrQTnpuWeUzy, i97, iM39148ixm));
                i96++;
                z = true;
            }
            if (zM37527oBRSAaY15 && iM37525jtfZsNJMlC > 1) {
                for (int i98 = 0; i98 < i15; i98++) {
                    iArr35[i98] = zzgwVar.m37525jtfZsNJMlC(4);
                }
            }
            zzglVar = new zzgl(zzgwjVarM37554zyhKqkFVO2.m37547fZsNJMl(), iArr35);
        } else {
            zzglVar = null;
        }
        return new zzgm(zzgdVar7, zzgwmVar2, new zzgf(zzgwmVar3, iArr32), zzghVar, zzglVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Code duplicated, block: B:195:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static zzgj m37203qkFVOXoBRSAaY(byte[] bArr, int i, int i2, zzgm zzgmVar) {
        boolean z;
        int i3;
        int i4;
        int iM37195RSAaYbLdHgwGP;
        int iM37201zyhKq;
        int iM37526qkFVOXoBRSAaY;
        int i5;
        int i6;
        int i7;
        int i8;
        int iM37526qkFVOXoBRSAaY2;
        int i9;
        int iMax;
        float f;
        int i10;
        int i11;
        int i12;
        int iM39145EcrQTnpuWeUzy;
        int iM39148ixm;
        int i13;
        zzgl zzglVar;
        int i14;
        zzgh zzghVar;
        zzgd zzgdVarM37190DjtfZs = m37190DjtfZs(new zzgw(bArr, i, i2));
        zzgw zzgwVar = new zzgw(bArr, i + 2, i2);
        zzgwVar.m37517EcrQTnpuWeUzy(4);
        int iM37525jtfZsNJMlC = zzgwVar.m37525jtfZsNJMlC(3);
        int i15 = zzgdVarM37190DjtfZs.f40479EcrQTnpuWeUzy;
        if (i15 == 0 || iM37525jtfZsNJMlC != 7) {
            z = false;
        } else {
            iM37525jtfZsNJMlC = 7;
            z = true;
        }
        if (zzgmVar != null) {
            zzgwm zzgwmVar = zzgmVar.f41330zyhKqkFVOX;
            if (zzgwmVar.isEmpty()) {
                i3 = 0;
            } else {
                i3 = ((zzgc) zzgwmVar.get(Math.min(i15, zzgwmVar.size() - 1))).f40400zyhKqkFVOX;
            }
        } else {
            i3 = 0;
        }
        zzge zzgeVarM37196qkFVOXoB = null;
        if (!z) {
            zzgwVar.m37523zyhKqkFVOX();
            zzgeVarM37196qkFVOXoB = m37196qkFVOXoB(zzgwVar, true, iM37525jtfZsNJMlC, null);
        } else if (zzgmVar != null) {
            zzgf zzgfVar = zzgmVar.f41327EcrQTnpuWeUzy;
            int i16 = zzgfVar.f40669EcrQTnpuWeUzy[i3];
            zzgwm zzgwmVar2 = zzgfVar.f40670zyhKqkFVOX;
            if (zzgwmVar2.size() > i16) {
                zzgeVarM37196qkFVOXoB = (zzge) zzgwmVar2.get(i16);
            }
        }
        int iM37526qkFVOXoBRSAaY3 = zzgwVar.m37526qkFVOXoBRSAaY();
        if (z) {
            int iM37525jtfZsNJMlC2 = zzgwVar.m37527oBRSAaY() ? zzgwVar.m37525jtfZsNJMlC(8) : -1;
            if (zzgmVar == null || (zzghVar = zzgmVar.f41329ixm) == null) {
                i6 = 0;
                i8 = 0;
                iM37526qkFVOXoBRSAaY = 0;
                i9 = 0;
                iM37526qkFVOXoBRSAaY2 = 0;
                i5 = 0;
                i7 = 0;
            } else {
                if (iM37525jtfZsNJMlC2 == -1) {
                    iM37525jtfZsNJMlC2 = zzghVar.f40809EcrQTnpuWeUzy[i3];
                }
                if (iM37525jtfZsNJMlC2 != -1) {
                    zzgwm zzgwmVar3 = zzghVar.f40810zyhKqkFVOX;
                    if (zzgwmVar3.size() > iM37525jtfZsNJMlC2) {
                        zzgg zzggVar = (zzgg) zzgwmVar3.get(iM37525jtfZsNJMlC2);
                        int i17 = zzggVar.f40739zyhKqkFVOX;
                        i7 = zzggVar.f40737RSAaYb;
                        i5 = zzggVar.f40740oBRSAaY;
                        iM37526qkFVOXoBRSAaY = zzggVar.f40736EcrQTnpuWeUzy;
                        iM37526qkFVOXoBRSAaY2 = zzggVar.f40738ixm;
                        i9 = i17;
                        i6 = i5;
                        i8 = i7;
                    } else {
                        i6 = 0;
                        i8 = 0;
                        iM37526qkFVOXoBRSAaY = 0;
                        i9 = 0;
                        iM37526qkFVOXoBRSAaY2 = 0;
                        i5 = 0;
                        i7 = 0;
                    }
                } else {
                    i6 = 0;
                    i8 = 0;
                    iM37526qkFVOXoBRSAaY = 0;
                    i9 = 0;
                    iM37526qkFVOXoBRSAaY2 = 0;
                    i5 = 0;
                    i7 = 0;
                }
            }
        } else {
            int iM37526qkFVOXoBRSAaY4 = zzgwVar.m37526qkFVOXoBRSAaY();
            if (iM37526qkFVOXoBRSAaY4 == 3) {
                zzgwVar.m37523zyhKqkFVOX();
                i4 = 3;
            } else {
                i4 = iM37526qkFVOXoBRSAaY4;
            }
            int iM37526qkFVOXoBRSAaY5 = zzgwVar.m37526qkFVOXoBRSAaY();
            int iM37526qkFVOXoBRSAaY6 = zzgwVar.m37526qkFVOXoBRSAaY();
            if (zzgwVar.m37527oBRSAaY()) {
                int iM37526qkFVOXoBRSAaY7 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY8 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY9 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY10 = zzgwVar.m37526qkFVOXoBRSAaY();
                iM37201zyhKq = m37201zyhKq(iM37526qkFVOXoBRSAaY5, i4, iM37526qkFVOXoBRSAaY7, iM37526qkFVOXoBRSAaY8);
                iM37195RSAaYbLdHgwGP = m37195RSAaYbLdHgwGP(iM37526qkFVOXoBRSAaY6, i4, iM37526qkFVOXoBRSAaY9, iM37526qkFVOXoBRSAaY10);
            } else {
                iM37195RSAaYbLdHgwGP = iM37526qkFVOXoBRSAaY6;
                iM37201zyhKq = iM37526qkFVOXoBRSAaY5;
            }
            iM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY();
            i5 = iM37195RSAaYbLdHgwGP;
            i6 = iM37526qkFVOXoBRSAaY6;
            i7 = iM37201zyhKq;
            i8 = iM37526qkFVOXoBRSAaY5;
            iM37526qkFVOXoBRSAaY2 = zzgwVar.m37526qkFVOXoBRSAaY();
            i9 = iM37526qkFVOXoBRSAaY4;
        }
        int iM37526qkFVOXoBRSAaY11 = zzgwVar.m37526qkFVOXoBRSAaY();
        if (z) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i18 = true != zzgwVar.m37527oBRSAaY() ? iM37525jtfZsNJMlC : 0; i18 <= iM37525jtfZsNJMlC; i18++) {
                zzgwVar.m37526qkFVOXoBRSAaY();
                iMax = Math.max(zzgwVar.m37526qkFVOXoBRSAaY(), iMax);
                zzgwVar.m37526qkFVOXoBRSAaY();
            }
        }
        zzgwVar.m37526qkFVOXoBRSAaY();
        zzgwVar.m37526qkFVOXoBRSAaY();
        zzgwVar.m37526qkFVOXoBRSAaY();
        zzgwVar.m37526qkFVOXoBRSAaY();
        zzgwVar.m37526qkFVOXoBRSAaY();
        zzgwVar.m37526qkFVOXoBRSAaY();
        if (zzgwVar.m37527oBRSAaY()) {
            if (z && zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37517EcrQTnpuWeUzy(6);
            } else if (zzgwVar.m37527oBRSAaY()) {
                int i19 = 4;
                int i20 = 0;
                while (i20 < i19) {
                    int i21 = i19;
                    int i22 = iMax;
                    for (int i23 = 0; i23 < 6; i23 += i20 == 3 ? 3 : 1) {
                        if (zzgwVar.m37527oBRSAaY()) {
                            int iMin = Math.min(64, 1 << ((i20 + i20) + 4));
                            if (i20 > 1) {
                                zzgwVar.m37522puWeUzyhK();
                            }
                            for (int i24 = 0; i24 < iMin; i24++) {
                                zzgwVar.m37522puWeUzyhK();
                            }
                        } else {
                            zzgwVar.m37526qkFVOXoBRSAaY();
                        }
                    }
                    i20++;
                    iMax = i22;
                    i19 = i21;
                }
            }
        }
        int i25 = iMax;
        zzgwVar.m37517EcrQTnpuWeUzy(2);
        if (zzgwVar.m37527oBRSAaY()) {
            zzgwVar.m37517EcrQTnpuWeUzy(8);
            zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37523zyhKqkFVOX();
        }
        int iM37526qkFVOXoBRSAaY12 = zzgwVar.m37526qkFVOXoBRSAaY();
        int i26 = 0;
        int[] iArr = new int[0];
        int i27 = iM37525jtfZsNJMlC;
        int[] iArrCopyOf = new int[0];
        int i28 = iM37526qkFVOXoBRSAaY;
        int i29 = -1;
        int i30 = -1;
        while (i26 < iM37526qkFVOXoBRSAaY12) {
            if (i26 == 0 || !zzgwVar.m37527oBRSAaY()) {
                int iM37526qkFVOXoBRSAaY13 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY14 = zzgwVar.m37526qkFVOXoBRSAaY();
                int[] iArr2 = new int[iM37526qkFVOXoBRSAaY13];
                int i31 = 0;
                while (i31 < iM37526qkFVOXoBRSAaY13) {
                    iArr2[i31] = (i31 > 0 ? iArr2[i31 - 1] : 0) - (zzgwVar.m37526qkFVOXoBRSAaY() + 1);
                    zzgwVar.m37523zyhKqkFVOX();
                    i31++;
                }
                int[] iArr3 = new int[iM37526qkFVOXoBRSAaY14];
                int i32 = 0;
                while (i32 < iM37526qkFVOXoBRSAaY14) {
                    iArr3[i32] = (i32 > 0 ? iArr3[i32 - 1] : 0) + zzgwVar.m37526qkFVOXoBRSAaY() + 1;
                    zzgwVar.m37523zyhKqkFVOX();
                    i32++;
                }
                iArr = iArr2;
                iArrCopyOf = iArr3;
                i29 = iM37526qkFVOXoBRSAaY13;
                i30 = iM37526qkFVOXoBRSAaY14;
            } else {
                int i33 = i29 + i30;
                boolean zM37527oBRSAaY = zzgwVar.m37527oBRSAaY();
                boolean z2 = true;
                int iM37526qkFVOXoBRSAaY15 = zzgwVar.m37526qkFVOXoBRSAaY() + 1;
                int i34 = 1 - ((zM37527oBRSAaY ? 1 : 0) + (zM37527oBRSAaY ? 1 : 0));
                int i35 = i33 + 1;
                boolean[] zArr = new boolean[i35];
                int i36 = 0;
                while (i36 <= i33) {
                    if (zzgwVar.m37527oBRSAaY()) {
                        zArr[i36] = z2;
                    } else {
                        zArr[i36] = zzgwVar.m37527oBRSAaY();
                    }
                    i36++;
                    z2 = true;
                }
                int i37 = i30 - 1;
                int[] iArr4 = new int[i35];
                int[] iArr5 = new int[i35];
                int i38 = 0;
                while (true) {
                    i14 = i34 * iM37526qkFVOXoBRSAaY15;
                    if (i37 < 0) {
                        break;
                    }
                    int i39 = iArrCopyOf[i37] + i14;
                    if (i39 < 0 && zArr[i29 + i37]) {
                        iArr4[i38] = i39;
                        i38++;
                    }
                    i37--;
                }
                if (i14 < 0 && zArr[i33]) {
                    iArr4[i38] = i14;
                    i38++;
                }
                int i40 = i38;
                for (int i41 = 0; i41 < i29; i41++) {
                    int i42 = iArr[i41] + i14;
                    if (i42 < 0 && zArr[i41]) {
                        iArr4[i40] = i42;
                        i40++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i40);
                int i43 = 0;
                for (int i44 = i29 - 1; i44 >= 0; i44--) {
                    int i45 = iArr[i44] + i14;
                    if (i45 > 0 && zArr[i44]) {
                        iArr5[i43] = i45;
                        i43++;
                    }
                }
                if (i14 > 0 && zArr[i33]) {
                    iArr5[i43] = i14;
                    i43++;
                }
                int i46 = i43;
                for (int i47 = 0; i47 < i30; i47++) {
                    int i48 = iArrCopyOf[i47] + i14;
                    if (i48 > 0 && zArr[i29 + i47]) {
                        iArr5[i46] = i48;
                        i46++;
                    }
                }
                iArr = iArrCopyOf2;
                iArrCopyOf = Arrays.copyOf(iArr5, i46);
                i29 = i40;
                i30 = i46;
            }
            i26++;
            iM37526qkFVOXoBRSAaY12 = iM37526qkFVOXoBRSAaY12;
            i3 = i3;
            zzgdVarM37190DjtfZs = zzgdVarM37190DjtfZs;
        }
        zzgd zzgdVar = zzgdVarM37190DjtfZs;
        int i49 = i3;
        if (zzgwVar.m37527oBRSAaY()) {
            int iM37526qkFVOXoBRSAaY16 = zzgwVar.m37526qkFVOXoBRSAaY();
            for (int i50 = 0; i50 < iM37526qkFVOXoBRSAaY16; i50++) {
                zzgwVar.m37517EcrQTnpuWeUzy(iM37526qkFVOXoBRSAaY11 + 5);
            }
        }
        zzgwVar.m37517EcrQTnpuWeUzy(2);
        float f2 = 1.0f;
        if (zzgwVar.m37527oBRSAaY()) {
            if (zzgwVar.m37527oBRSAaY()) {
                int iM37525jtfZsNJMlC3 = zzgwVar.m37525jtfZsNJMlC(8);
                if (iM37525jtfZsNJMlC3 == 255) {
                    int iM37525jtfZsNJMlC4 = zzgwVar.m37525jtfZsNJMlC(16);
                    int iM37525jtfZsNJMlC5 = zzgwVar.m37525jtfZsNJMlC(16);
                    if (iM37525jtfZsNJMlC4 != 0 && iM37525jtfZsNJMlC5 != 0) {
                        f2 = iM37525jtfZsNJMlC4 / iM37525jtfZsNJMlC5;
                    }
                } else if (iM37525jtfZsNJMlC3 < 17) {
                    f2 = f41520EcrQTnpuWeUzy[iM37525jtfZsNJMlC3];
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(iM37525jtfZsNJMlC3).length() + 35);
                    sb.append("Unexpected aspect_ratio_idc value: ");
                    sb.append(iM37525jtfZsNJMlC3);
                    zzeg.m34738ixm("NalUnitUtil", sb.toString());
                }
            }
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37523zyhKqkFVOX();
            }
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37517EcrQTnpuWeUzy(3);
                i13 = true != zzgwVar.m37527oBRSAaY() ? 2 : 1;
                if (zzgwVar.m37527oBRSAaY()) {
                    int iM37525jtfZsNJMlC6 = zzgwVar.m37525jtfZsNJMlC(8);
                    int iM37525jtfZsNJMlC7 = zzgwVar.m37525jtfZsNJMlC(8);
                    zzgwVar.m37517EcrQTnpuWeUzy(8);
                    iM39145EcrQTnpuWeUzy = zzi.m39145EcrQTnpuWeUzy(iM37525jtfZsNJMlC6);
                    iM39148ixm = zzi.m39148ixm(iM37525jtfZsNJMlC7);
                } else {
                    iM39145EcrQTnpuWeUzy = -1;
                    iM39148ixm = -1;
                }
            } else if (zzgmVar == null || (zzglVar = zzgmVar.f41328RSAaYb) == null) {
                iM39145EcrQTnpuWeUzy = -1;
                iM39148ixm = -1;
                i13 = -1;
            } else {
                int i51 = zzglVar.f41262EcrQTnpuWeUzy[i49];
                zzgwm zzgwmVar4 = zzglVar.f41263zyhKqkFVOX;
                if (zzgwmVar4.size() > i51) {
                    zzgk zzgkVar = (zzgk) zzgwmVar4.get(i51);
                    int i52 = zzgkVar.f41202zyhKqkFVOX;
                    int i53 = zzgkVar.f41200EcrQTnpuWeUzy;
                    iM39148ixm = zzgkVar.f41201ixm;
                    iM39145EcrQTnpuWeUzy = i52;
                    i13 = i53;
                } else {
                    iM39145EcrQTnpuWeUzy = -1;
                    iM39148ixm = -1;
                    i13 = -1;
                }
            }
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37526qkFVOXoBRSAaY();
                zzgwVar.m37526qkFVOXoBRSAaY();
            }
            zzgwVar.m37523zyhKqkFVOX();
            if (zzgwVar.m37527oBRSAaY()) {
                i5 += i5;
            }
            i10 = iM39145EcrQTnpuWeUzy;
            f = f2;
            i12 = iM39148ixm;
            i11 = i13;
        } else {
            f = 1.0f;
            i10 = -1;
            i11 = -1;
            i12 = -1;
        }
        return new zzgj(zzgdVar, i27, zzgeVarM37196qkFVOXoB, i9, i28, iM37526qkFVOXoBRSAaY2, iM37526qkFVOXoBRSAaY3, i7, i5, i8, i6, f, i25, i10, i11, i12);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static String m37204zyhKqkFVOX(zzv zzvVar) {
        String str;
        String str2 = zzvVar.f44838EcrQTnpuWeU;
        if (Objects.equals(str2, "video/dolby-vision") && (str = zzvVar.f44861YbLdHgwGPDjtfZsN) != null) {
            if (str.startsWith("dva1") || str.startsWith("dvav")) {
                return "video/avc";
            }
            if (str.startsWith("dvh1") || str.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:102:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:116:0x0208  */
    /* JADX WARN: Code duplicated, block: B:117:0x020c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0215  */
    /* JADX WARN: Code duplicated, block: B:123:0x0221  */
    /* JADX WARN: Code duplicated, block: B:126:0x022c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0235  */
    /* JADX WARN: Code duplicated, block: B:132:0x023c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0248  */
    /* JADX WARN: Code duplicated, block: B:137:0x0269  */
    /* JADX WARN: Code duplicated, block: B:142:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0142  */
    /* JADX WARN: Code duplicated, block: B:70:0x0145  */
    /* JADX WARN: Code duplicated, block: B:85:0x016c A[PHI: r2
  0x016c: PHI (r2v6 int) = (r2v4 int), (r2v3 int) binds: [B:87:0x0171, B:83:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x016f A[PHI: r2
  0x016f: PHI (r2v4 int) = (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v7 int) binds: [B:74:0x0156, B:76:0x015a, B:78:0x015e, B:80:0x0162, B:82:0x0166, B:84:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0173  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0184  */
    /* JADX WARN: Code duplicated, block: B:95:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a1  */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzgo m37205oBRSAaY(byte[] bArr, int i, int i2) {
        int iM37526qkFVOXoBRSAaY;
        int i3;
        boolean zM37527oBRSAaY;
        int i4;
        int iM37526qkFVOXoBRSAaY2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iM37522puWeUzyhK;
        int i10;
        int i11;
        int iM37526qkFVOXoBRSAaY3;
        boolean z;
        boolean zM37527oBRSAaY2;
        int i12;
        int i13;
        int i14;
        int iM37526qkFVOXoBRSAaY4;
        float f;
        int i15;
        int i16;
        float f2;
        int i17;
        int i18;
        int iM39145EcrQTnpuWeUzy;
        int iM39148ixm;
        boolean zM37527oBRSAaY3;
        boolean zM37527oBRSAaY4;
        int i19;
        int iM37525jtfZsNJMlC;
        int iM37525jtfZsNJMlC2;
        int iM37525jtfZsNJMlC3;
        int i20;
        int i21;
        zzgw zzgwVar = new zzgw(bArr, i, i2);
        int iM37525jtfZsNJMlC4 = zzgwVar.m37525jtfZsNJMlC(8);
        int iM37525jtfZsNJMlC5 = zzgwVar.m37525jtfZsNJMlC(8);
        int iM37525jtfZsNJMlC6 = zzgwVar.m37525jtfZsNJMlC(8);
        int iM37526qkFVOXoBRSAaY5 = zzgwVar.m37526qkFVOXoBRSAaY();
        if (iM37525jtfZsNJMlC4 == 100 || iM37525jtfZsNJMlC4 == 110 || iM37525jtfZsNJMlC4 == 122 || iM37525jtfZsNJMlC4 == 244 || iM37525jtfZsNJMlC4 == 44 || iM37525jtfZsNJMlC4 == 83 || iM37525jtfZsNJMlC4 == 86 || iM37525jtfZsNJMlC4 == 118 || iM37525jtfZsNJMlC4 == 128) {
            iM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY();
            if (iM37526qkFVOXoBRSAaY == 3) {
                zM37527oBRSAaY = zzgwVar.m37527oBRSAaY();
                i3 = 3;
            } else {
                i3 = iM37526qkFVOXoBRSAaY;
                zM37527oBRSAaY = false;
            }
            i4 = 16;
            int iM37526qkFVOXoBRSAaY6 = zzgwVar.m37526qkFVOXoBRSAaY();
            iM37526qkFVOXoBRSAaY2 = zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37523zyhKqkFVOX();
            if (zzgwVar.m37527oBRSAaY()) {
                if (i3 != 3) {
                    i6 = 8;
                } else {
                    i6 = 12;
                }
                for (i7 = 0; i7 < i6; i7++) {
                    if (!zzgwVar.m37527oBRSAaY()) {
                        if (i7 < 6) {
                            i8 = 16;
                        } else {
                            i8 = 64;
                        }
                        iM37522puWeUzyhK = 8;
                        i10 = 8;
                        for (i9 = 0; i9 < i8; i9++) {
                            if (iM37522puWeUzyhK != 0) {
                                iM37522puWeUzyhK = ((i10 + zzgwVar.m37522puWeUzyhK()) + 256) % 256;
                            }
                            if (iM37522puWeUzyhK != 0) {
                                i10 = iM37522puWeUzyhK;
                            }
                        }
                    }
                }
            }
            i5 = iM37526qkFVOXoBRSAaY6;
        } else if (iM37525jtfZsNJMlC4 == 138) {
            iM37525jtfZsNJMlC4 = 138;
            iM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY();
            if (iM37526qkFVOXoBRSAaY == 3) {
                zM37527oBRSAaY = zzgwVar.m37527oBRSAaY();
                i3 = 3;
            } else {
                i3 = iM37526qkFVOXoBRSAaY;
                zM37527oBRSAaY = false;
            }
            i4 = 16;
            int iM37526qkFVOXoBRSAaY7 = zzgwVar.m37526qkFVOXoBRSAaY();
            iM37526qkFVOXoBRSAaY2 = zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37523zyhKqkFVOX();
            if (zzgwVar.m37527oBRSAaY()) {
                if (i3 != 3) {
                    i6 = 8;
                } else {
                    i6 = 12;
                }
                while (i7 < i6) {
                    if (!zzgwVar.m37527oBRSAaY()) {
                        if (i7 < 6) {
                            i8 = 16;
                        } else {
                            i8 = 64;
                        }
                        iM37522puWeUzyhK = 8;
                        i10 = 8;
                        while (i9 < i8) {
                            if (iM37522puWeUzyhK != 0) {
                                iM37522puWeUzyhK = ((i10 + zzgwVar.m37522puWeUzyhK()) + 256) % 256;
                            }
                            if (iM37522puWeUzyhK != 0) {
                                i10 = iM37522puWeUzyhK;
                            }
                        }
                    }
                }
            }
            i5 = iM37526qkFVOXoBRSAaY7;
        } else {
            iM37526qkFVOXoBRSAaY = 1;
            i4 = 16;
            i5 = 0;
            zM37527oBRSAaY = false;
            iM37526qkFVOXoBRSAaY2 = 0;
        }
        int iM37526qkFVOXoBRSAaY8 = zzgwVar.m37526qkFVOXoBRSAaY() + 4;
        int iM37526qkFVOXoBRSAaY9 = zzgwVar.m37526qkFVOXoBRSAaY();
        if (iM37526qkFVOXoBRSAaY9 != 0) {
            if (iM37526qkFVOXoBRSAaY9 == 1) {
                boolean zM37527oBRSAaY5 = zzgwVar.m37527oBRSAaY();
                zzgwVar.m37522puWeUzyhK();
                zzgwVar.m37522puWeUzyhK();
                long jM37526qkFVOXoBRSAaY = zzgwVar.m37526qkFVOXoBRSAaY();
                for (int i22 = 0; i22 < jM37526qkFVOXoBRSAaY; i22++) {
                    zzgwVar.m37526qkFVOXoBRSAaY();
                }
                z = zM37527oBRSAaY5;
                iM37526qkFVOXoBRSAaY9 = 1;
                i11 = 244;
                iM37526qkFVOXoBRSAaY3 = 0;
            } else {
                i11 = 244;
                iM37526qkFVOXoBRSAaY3 = 0;
            }
            int iM37526qkFVOXoBRSAaY10 = zzgwVar.m37526qkFVOXoBRSAaY();
            zzgwVar.m37523zyhKqkFVOX();
            int iM37526qkFVOXoBRSAaY11 = zzgwVar.m37526qkFVOXoBRSAaY() + 1;
            int iM37526qkFVOXoBRSAaY12 = zzgwVar.m37526qkFVOXoBRSAaY() + 1;
            zM37527oBRSAaY2 = zzgwVar.m37527oBRSAaY();
            i12 = 2 - (zM37527oBRSAaY2 ? 1 : 0);
            if (!zM37527oBRSAaY2) {
                zzgwVar.m37523zyhKqkFVOX();
            }
            zzgwVar.m37523zyhKqkFVOX();
            i13 = iM37526qkFVOXoBRSAaY11 * 16;
            i14 = iM37526qkFVOXoBRSAaY12 * i12 * 16;
            if (zzgwVar.m37527oBRSAaY()) {
                int iM37526qkFVOXoBRSAaY13 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY14 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY15 = zzgwVar.m37526qkFVOXoBRSAaY();
                int iM37526qkFVOXoBRSAaY16 = zzgwVar.m37526qkFVOXoBRSAaY();
                if (iM37526qkFVOXoBRSAaY == 0) {
                    i20 = 1;
                } else {
                    if (iM37526qkFVOXoBRSAaY == 3) {
                        i20 = 1;
                    } else {
                        i20 = 2;
                    }
                    if (iM37526qkFVOXoBRSAaY == 1) {
                        i21 = 2;
                    } else {
                        i21 = 1;
                    }
                    i12 *= i21;
                }
                i13 -= (iM37526qkFVOXoBRSAaY13 + iM37526qkFVOXoBRSAaY14) * i20;
                i14 -= (iM37526qkFVOXoBRSAaY15 + iM37526qkFVOXoBRSAaY16) * i12;
            }
            if (iM37525jtfZsNJMlC4 != 44 || iM37525jtfZsNJMlC4 == 86 || iM37525jtfZsNJMlC4 == 100 || iM37525jtfZsNJMlC4 == 110 || iM37525jtfZsNJMlC4 == 122) {
                if ((iM37525jtfZsNJMlC5 & 16) != 0) {
                    iM37526qkFVOXoBRSAaY4 = 0;
                } else {
                    iM37526qkFVOXoBRSAaY4 = i4;
                }
            } else if (iM37525jtfZsNJMlC4 == i11) {
                iM37525jtfZsNJMlC4 = i11;
                if ((iM37525jtfZsNJMlC5 & 16) != 0) {
                    iM37526qkFVOXoBRSAaY4 = 0;
                } else {
                    iM37526qkFVOXoBRSAaY4 = i4;
                }
            } else {
                iM37526qkFVOXoBRSAaY4 = i4;
            }
            f = 1.0f;
            i15 = -1;
            if (zzgwVar.m37527oBRSAaY()) {
                if (zzgwVar.m37527oBRSAaY()) {
                    iM37525jtfZsNJMlC = zzgwVar.m37525jtfZsNJMlC(8);
                    if (iM37525jtfZsNJMlC == 255) {
                        int i23 = i4;
                        iM37525jtfZsNJMlC2 = zzgwVar.m37525jtfZsNJMlC(i23);
                        iM37525jtfZsNJMlC3 = zzgwVar.m37525jtfZsNJMlC(i23);
                        if (iM37525jtfZsNJMlC2 != 0 && iM37525jtfZsNJMlC3 != 0) {
                            f = iM37525jtfZsNJMlC2 / iM37525jtfZsNJMlC3;
                        }
                    } else if (iM37525jtfZsNJMlC < 17) {
                        f = f41520EcrQTnpuWeUzy[iM37525jtfZsNJMlC];
                    } else {
                        StringBuilder sb = new StringBuilder(String.valueOf(iM37525jtfZsNJMlC).length() + 35);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(iM37525jtfZsNJMlC);
                        zzeg.m34738ixm("NalUnitUtil", sb.toString());
                    }
                }
                if (zzgwVar.m37527oBRSAaY()) {
                    zzgwVar.m37523zyhKqkFVOX();
                }
                if (zzgwVar.m37527oBRSAaY()) {
                    zzgwVar.m37517EcrQTnpuWeUzy(3);
                    if (true != zzgwVar.m37527oBRSAaY()) {
                        i19 = 2;
                    } else {
                        i19 = 1;
                    }
                    if (zzgwVar.m37527oBRSAaY()) {
                        int iM37525jtfZsNJMlC7 = zzgwVar.m37525jtfZsNJMlC(8);
                        int iM37525jtfZsNJMlC8 = zzgwVar.m37525jtfZsNJMlC(8);
                        zzgwVar.m37517EcrQTnpuWeUzy(8);
                        iM39145EcrQTnpuWeUzy = zzi.m39145EcrQTnpuWeUzy(iM37525jtfZsNJMlC7);
                        iM39148ixm = zzi.m39148ixm(iM37525jtfZsNJMlC8);
                    } else {
                        iM39145EcrQTnpuWeUzy = -1;
                        iM39148ixm = -1;
                    }
                    i15 = i19;
                } else {
                    iM39145EcrQTnpuWeUzy = -1;
                    iM39148ixm = -1;
                }
                if (zzgwVar.m37527oBRSAaY()) {
                    zzgwVar.m37526qkFVOXoBRSAaY();
                    zzgwVar.m37526qkFVOXoBRSAaY();
                }
                if (zzgwVar.m37527oBRSAaY()) {
                    zzgwVar.m37517EcrQTnpuWeUzy(65);
                }
                zM37527oBRSAaY3 = zzgwVar.m37527oBRSAaY();
                if (zM37527oBRSAaY3) {
                    m37193EcrQTnpuWeU(zzgwVar);
                }
                zM37527oBRSAaY4 = zzgwVar.m37527oBRSAaY();
                if (zM37527oBRSAaY4) {
                    m37193EcrQTnpuWeU(zzgwVar);
                }
                if (zM37527oBRSAaY3 || zM37527oBRSAaY4) {
                    zzgwVar.m37523zyhKqkFVOX();
                }
                zzgwVar.m37523zyhKqkFVOX();
                if (zzgwVar.m37527oBRSAaY()) {
                    zzgwVar.m37523zyhKqkFVOX();
                    zzgwVar.m37526qkFVOXoBRSAaY();
                    zzgwVar.m37526qkFVOXoBRSAaY();
                    zzgwVar.m37526qkFVOXoBRSAaY();
                    zzgwVar.m37526qkFVOXoBRSAaY();
                    iM37526qkFVOXoBRSAaY4 = zzgwVar.m37526qkFVOXoBRSAaY();
                    zzgwVar.m37526qkFVOXoBRSAaY();
                }
                i18 = iM39148ixm;
                i16 = iM37526qkFVOXoBRSAaY4;
                f2 = f;
                i17 = i15;
                i15 = iM39145EcrQTnpuWeUzy;
            } else {
                i16 = iM37526qkFVOXoBRSAaY4;
                f2 = 1.0f;
                i17 = -1;
                i18 = -1;
            }
            return new zzgo(iM37525jtfZsNJMlC4, iM37525jtfZsNJMlC5, iM37525jtfZsNJMlC6, iM37526qkFVOXoBRSAaY5, iM37526qkFVOXoBRSAaY10, i13, i14, f2, i5, iM37526qkFVOXoBRSAaY2, zM37527oBRSAaY, zM37527oBRSAaY2, iM37526qkFVOXoBRSAaY8, iM37526qkFVOXoBRSAaY9, iM37526qkFVOXoBRSAaY3, z, i15, i17, i18, i16);
        }
        iM37526qkFVOXoBRSAaY3 = zzgwVar.m37526qkFVOXoBRSAaY() + 4;
        i11 = 244;
        z = false;
        int iM37526qkFVOXoBRSAaY17 = zzgwVar.m37526qkFVOXoBRSAaY();
        zzgwVar.m37523zyhKqkFVOX();
        int iM37526qkFVOXoBRSAaY18 = zzgwVar.m37526qkFVOXoBRSAaY() + 1;
        int iM37526qkFVOXoBRSAaY19 = zzgwVar.m37526qkFVOXoBRSAaY() + 1;
        zM37527oBRSAaY2 = zzgwVar.m37527oBRSAaY();
        i12 = 2 - (zM37527oBRSAaY2 ? 1 : 0);
        if (!zM37527oBRSAaY2) {
            zzgwVar.m37523zyhKqkFVOX();
        }
        zzgwVar.m37523zyhKqkFVOX();
        i13 = iM37526qkFVOXoBRSAaY18 * 16;
        i14 = iM37526qkFVOXoBRSAaY19 * i12 * 16;
        if (zzgwVar.m37527oBRSAaY()) {
            int iM37526qkFVOXoBRSAaY110 = zzgwVar.m37526qkFVOXoBRSAaY();
            int iM37526qkFVOXoBRSAaY111 = zzgwVar.m37526qkFVOXoBRSAaY();
            int iM37526qkFVOXoBRSAaY112 = zzgwVar.m37526qkFVOXoBRSAaY();
            int iM37526qkFVOXoBRSAaY113 = zzgwVar.m37526qkFVOXoBRSAaY();
            if (iM37526qkFVOXoBRSAaY == 0) {
                i20 = 1;
            } else {
                if (iM37526qkFVOXoBRSAaY == 3) {
                    i20 = 1;
                } else {
                    i20 = 2;
                }
                if (iM37526qkFVOXoBRSAaY == 1) {
                    i21 = 2;
                } else {
                    i21 = 1;
                }
                i12 *= i21;
            }
            i13 -= (iM37526qkFVOXoBRSAaY110 + iM37526qkFVOXoBRSAaY111) * i20;
            i14 -= (iM37526qkFVOXoBRSAaY112 + iM37526qkFVOXoBRSAaY113) * i12;
        }
        if (iM37525jtfZsNJMlC4 != 44) {
            if ((iM37525jtfZsNJMlC5 & 16) != 0) {
                iM37526qkFVOXoBRSAaY4 = 0;
            } else {
                iM37526qkFVOXoBRSAaY4 = i4;
            }
        } else if ((iM37525jtfZsNJMlC5 & 16) != 0) {
            iM37526qkFVOXoBRSAaY4 = 0;
        } else {
            iM37526qkFVOXoBRSAaY4 = i4;
        }
        f = 1.0f;
        i15 = -1;
        if (zzgwVar.m37527oBRSAaY()) {
            if (zzgwVar.m37527oBRSAaY()) {
                iM37525jtfZsNJMlC = zzgwVar.m37525jtfZsNJMlC(8);
                if (iM37525jtfZsNJMlC == 255) {
                    int i24 = i4;
                    iM37525jtfZsNJMlC2 = zzgwVar.m37525jtfZsNJMlC(i24);
                    iM37525jtfZsNJMlC3 = zzgwVar.m37525jtfZsNJMlC(i24);
                    if (iM37525jtfZsNJMlC2 != 0) {
                        f = iM37525jtfZsNJMlC2 / iM37525jtfZsNJMlC3;
                    }
                } else if (iM37525jtfZsNJMlC < 17) {
                    f = f41520EcrQTnpuWeUzy[iM37525jtfZsNJMlC];
                } else {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM37525jtfZsNJMlC).length() + 35);
                    sb2.append("Unexpected aspect_ratio_idc value: ");
                    sb2.append(iM37525jtfZsNJMlC);
                    zzeg.m34738ixm("NalUnitUtil", sb2.toString());
                }
            }
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37523zyhKqkFVOX();
            }
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37517EcrQTnpuWeUzy(3);
                if (true != zzgwVar.m37527oBRSAaY()) {
                    i19 = 2;
                } else {
                    i19 = 1;
                }
                if (zzgwVar.m37527oBRSAaY()) {
                    int iM37525jtfZsNJMlC9 = zzgwVar.m37525jtfZsNJMlC(8);
                    int iM37525jtfZsNJMlC10 = zzgwVar.m37525jtfZsNJMlC(8);
                    zzgwVar.m37517EcrQTnpuWeUzy(8);
                    iM39145EcrQTnpuWeUzy = zzi.m39145EcrQTnpuWeUzy(iM37525jtfZsNJMlC9);
                    iM39148ixm = zzi.m39148ixm(iM37525jtfZsNJMlC10);
                } else {
                    iM39145EcrQTnpuWeUzy = -1;
                    iM39148ixm = -1;
                }
                i15 = i19;
            } else {
                iM39145EcrQTnpuWeUzy = -1;
                iM39148ixm = -1;
            }
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37526qkFVOXoBRSAaY();
                zzgwVar.m37526qkFVOXoBRSAaY();
            }
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37517EcrQTnpuWeUzy(65);
            }
            zM37527oBRSAaY3 = zzgwVar.m37527oBRSAaY();
            if (zM37527oBRSAaY3) {
                m37193EcrQTnpuWeU(zzgwVar);
            }
            zM37527oBRSAaY4 = zzgwVar.m37527oBRSAaY();
            if (zM37527oBRSAaY4) {
                m37193EcrQTnpuWeU(zzgwVar);
            }
            if (zM37527oBRSAaY3) {
                zzgwVar.m37523zyhKqkFVOX();
            } else {
                zzgwVar.m37523zyhKqkFVOX();
            }
            zzgwVar.m37523zyhKqkFVOX();
            if (zzgwVar.m37527oBRSAaY()) {
                zzgwVar.m37523zyhKqkFVOX();
                zzgwVar.m37526qkFVOXoBRSAaY();
                zzgwVar.m37526qkFVOXoBRSAaY();
                zzgwVar.m37526qkFVOXoBRSAaY();
                zzgwVar.m37526qkFVOXoBRSAaY();
                iM37526qkFVOXoBRSAaY4 = zzgwVar.m37526qkFVOXoBRSAaY();
                zzgwVar.m37526qkFVOXoBRSAaY();
            }
            i18 = iM39148ixm;
            i16 = iM37526qkFVOXoBRSAaY4;
            f2 = f;
            i17 = i15;
            i15 = iM39145EcrQTnpuWeUzy;
        } else {
            i16 = iM37526qkFVOXoBRSAaY4;
            f2 = 1.0f;
            i17 = -1;
            i18 = -1;
        }
        return new zzgo(iM37525jtfZsNJMlC4, iM37525jtfZsNJMlC5, iM37525jtfZsNJMlC6, iM37526qkFVOXoBRSAaY5, iM37526qkFVOXoBRSAaY17, i13, i14, f2, i5, iM37526qkFVOXoBRSAaY2, zM37527oBRSAaY, zM37527oBRSAaY2, iM37526qkFVOXoBRSAaY8, iM37526qkFVOXoBRSAaY9, iM37526qkFVOXoBRSAaY3, z, i15, i17, i18, i16);
    }
}
