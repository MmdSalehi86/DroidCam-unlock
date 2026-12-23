package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f36027zyhKqkFVOX = {0, 0, 0, 1};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String[] f36025EcrQTnpuWeUzy = {GbCuehJmsKna.GvnIWcolBVswfqe, "A", "B", "C"};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Pattern f36026ixm = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m34070EcrQTnpuWeUzy(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m34071RSAaYb(byte[] bArr) {
        int length = bArr.length;
        zzgtj.m37379RSAaYb(length >= 17, "Invalid APV CSD length: %s", length);
        byte b = bArr[0];
        zzgtj.m37379RSAaYb(b == 1, "Invalid APV CSD version: %s", b);
        Object[] objArr = {Integer.valueOf(bArr[5]), Integer.valueOf(bArr[6]), Integer.valueOf(bArr[7])};
        String str = zzfl.f39469zyhKqkFVOX;
        return String.format(Locale.US, "apv1.apvf%d.apvl%d.apvb%d", objArr);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m34072lCixm(int i, int i2) {
        switch (i) {
            case 30:
                if (i2 == 0) {
                    return 257;
                }
                if (i2 == 1) {
                    return 258;
                }
                if (i2 == 2) {
                    return 260;
                }
                if (i2 == 3) {
                    return 264;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 23);
                sb.append("Unrecognized APV band: ");
                sb.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb.toString());
                return -1;
            case 33:
                if (i2 == 0) {
                    return 513;
                }
                if (i2 == 1) {
                    return 514;
                }
                if (i2 == 2) {
                    return 516;
                }
                if (i2 == 3) {
                    return 520;
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb2.append("Unrecognized APV band: ");
                sb2.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb2.toString());
                return -1;
            case 60:
                if (i2 == 0) {
                    return 1025;
                }
                if (i2 == 1) {
                    return 1026;
                }
                if (i2 == 2) {
                    return 1028;
                }
                if (i2 == 3) {
                    return 1032;
                }
                StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb3.append("Unrecognized APV band: ");
                sb3.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb3.toString());
                return -1;
            case 63:
                if (i2 == 0) {
                    return 2049;
                }
                if (i2 == 1) {
                    return 2050;
                }
                if (i2 == 2) {
                    return 2052;
                }
                if (i2 == 3) {
                    return 2056;
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb4.append("Unrecognized APV band: ");
                sb4.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb4.toString());
                return -1;
            case 90:
                if (i2 == 0) {
                    return 4097;
                }
                if (i2 == 1) {
                    return 4098;
                }
                if (i2 == 2) {
                    return 4100;
                }
                if (i2 == 3) {
                    return 4104;
                }
                StringBuilder sb5 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb5.append("Unrecognized APV band: ");
                sb5.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb5.toString());
                return -1;
            case 93:
                if (i2 == 0) {
                    return 8193;
                }
                if (i2 == 1) {
                    return 8194;
                }
                if (i2 == 2) {
                    return 8196;
                }
                if (i2 == 3) {
                    return 8200;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb6.append("Unrecognized APV band: ");
                sb6.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb6.toString());
                return -1;
            case 120:
                if (i2 == 0) {
                    return 16385;
                }
                if (i2 == 1) {
                    return 16386;
                }
                if (i2 == 2) {
                    return 16388;
                }
                if (i2 == 3) {
                    return 16392;
                }
                StringBuilder sb7 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb7.append("Unrecognized APV band: ");
                sb7.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb7.toString());
                return -1;
            case 123:
                if (i2 == 0) {
                    return 32769;
                }
                if (i2 == 1) {
                    return 32770;
                }
                if (i2 == 2) {
                    return 32772;
                }
                if (i2 == 3) {
                    return 32776;
                }
                StringBuilder sb8 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb8.append("Unrecognized APV band: ");
                sb8.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb8.toString());
                return -1;
            case 150:
                if (i2 == 0) {
                    return 65537;
                }
                if (i2 == 1) {
                    return 65538;
                }
                if (i2 == 2) {
                    return 65540;
                }
                if (i2 == 3) {
                    return 65544;
                }
                StringBuilder sb9 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb9.append("Unrecognized APV band: ");
                sb9.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb9.toString());
                return -1;
            case 153:
                if (i2 == 0) {
                    return 131073;
                }
                if (i2 == 1) {
                    return 131074;
                }
                if (i2 == 2) {
                    return 131076;
                }
                if (i2 == 3) {
                    return 131080;
                }
                StringBuilder sb10 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb10.append("Unrecognized APV band: ");
                sb10.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb10.toString());
                return -1;
            case 180:
                if (i2 == 0) {
                    return 262145;
                }
                if (i2 == 1) {
                    return 262146;
                }
                if (i2 == 2) {
                    return 262148;
                }
                if (i2 == 3) {
                    return 262152;
                }
                StringBuilder sb11 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb11.append("Unrecognized APV band: ");
                sb11.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb11.toString());
                return -1;
            case 183:
                if (i2 == 0) {
                    return 524289;
                }
                if (i2 == 1) {
                    return 524290;
                }
                if (i2 == 2) {
                    return 524292;
                }
                if (i2 == 3) {
                    return 524296;
                }
                StringBuilder sb12 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb12.append("Unrecognized APV band: ");
                sb12.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb12.toString());
                return -1;
            case AD_NOT_LOADED_VALUE:
                if (i2 == 0) {
                    return 1048577;
                }
                if (i2 == 1) {
                    return 1048578;
                }
                if (i2 == 2) {
                    return 1048580;
                }
                if (i2 == 3) {
                    return 1048584;
                }
                StringBuilder sb13 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb13.append("Unrecognized APV band: ");
                sb13.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb13.toString());
                return -1;
            case INVALID_ADUNIT_BID_PAYLOAD_VALUE:
                if (i2 == 0) {
                    return 2097153;
                }
                if (i2 == 1) {
                    return 2097154;
                }
                if (i2 == 2) {
                    return 2097156;
                }
                if (i2 == 3) {
                    return 2097160;
                }
                StringBuilder sb14 = new StringBuilder(String.valueOf(i2).length() + 23);
                sb14.append("Unrecognized APV band: ");
                sb14.append(i2);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb14.toString());
                return -1;
            default:
                StringBuilder sb15 = new StringBuilder(String.valueOf(i).length() + 30);
                sb15.append("Unrecognized APV level index: ");
                sb15.append(i);
                zzeg.m34738ixm("CodecSpecificDataUtil", sb15.toString());
                return -1;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m34073ixm(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        Object[] objArr = {f36025EcrQTnpuWeUzy[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(true != z ? 'L' : 'H'), Integer.valueOf(i4)};
        String str = zzfl.f39469zyhKqkFVOX;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i5 = 6;
        while (i5 > 0) {
            int i6 = i5 - 1;
            if (iArr[i6] != 0) {
                break;
            }
            i5 = i6;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i7])));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static byte[] m34074puWeUzyhK(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2 + 4];
        System.arraycopy(f36027zyhKqkFVOX, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        return bArr2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgwm m34075zyhKqkFVOX(byte b, byte b2, byte b3, byte b4) {
        return zzgwm.m37563zyhKqkFVOX(new byte[]{1, 1, b, 2, 1, b2, 3, 1, b3, 4, 1, b4});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:113:0x0206  */
    /* JADX WARN: Code duplicated, block: B:117:0x021a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0225  */
    /* JADX WARN: Code duplicated, block: B:125:0x022d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0230  */
    /* JADX WARN: Code duplicated, block: B:128:0x0234  */
    /* JADX WARN: Code duplicated, block: B:132:0x0240  */
    /* JADX WARN: Code duplicated, block: B:134:0x0248  */
    /* JADX WARN: Code duplicated, block: B:135:0x0250  */
    /* JADX WARN: Code duplicated, block: B:137:0x0258  */
    /* JADX WARN: Code duplicated, block: B:138:0x0260  */
    /* JADX WARN: Code duplicated, block: B:140:0x0268  */
    /* JADX WARN: Code duplicated, block: B:141:0x0270  */
    /* JADX WARN: Code duplicated, block: B:143:0x0278  */
    /* JADX WARN: Code duplicated, block: B:144:0x0280  */
    /* JADX WARN: Code duplicated, block: B:146:0x0288  */
    /* JADX WARN: Code duplicated, block: B:147:0x0290  */
    /* JADX WARN: Code duplicated, block: B:149:0x0298  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:164:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:165:0x02df  */
    /* JADX WARN: Code duplicated, block: B:167:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:168:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:170:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:173:0x0300  */
    /* JADX WARN: Code duplicated, block: B:174:0x0304  */
    /* JADX WARN: Code duplicated, block: B:176:0x030c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0310  */
    /* JADX WARN: Code duplicated, block: B:179:0x0318  */
    /* JADX WARN: Code duplicated, block: B:180:0x031b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0323  */
    /* JADX WARN: Code duplicated, block: B:183:0x0326  */
    /* JADX WARN: Code duplicated, block: B:185:0x032e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0335  */
    /* JADX WARN: Code duplicated, block: B:188:0x033d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0344  */
    /* JADX WARN: Code duplicated, block: B:191:0x034c  */
    /* JADX WARN: Code duplicated, block: B:192:0x034e  */
    /* JADX WARN: Code duplicated, block: B:194:0x0356  */
    /* JADX WARN: Code duplicated, block: B:195:0x0358  */
    /* JADX WARN: Code duplicated, block: B:197:0x0360  */
    /* JADX WARN: Code duplicated, block: B:198:0x0362  */
    /* JADX WARN: Code duplicated, block: B:200:0x036a  */
    /* JADX WARN: Code duplicated, block: B:201:0x036c  */
    /* JADX WARN: Code duplicated, block: B:203:0x0370  */
    /* JADX WARN: Code duplicated, block: B:205:0x037c  */
    /* JADX WARN: Code duplicated, block: B:207:0x0386  */
    /* JADX WARN: Code duplicated, block: B:413:0x0715  */
    /* JADX WARN: Code duplicated, block: B:433:0x0769  */
    /* JADX WARN: Code duplicated, block: B:435:0x0772  */
    /* JADX WARN: Code duplicated, block: B:439:0x0786 A[Catch: NumberFormatException -> 0x0887, TryCatch #0 {NumberFormatException -> 0x0887, blocks: (B:437:0x077e, B:439:0x0786, B:442:0x07a4, B:495:0x086a), top: B:621:0x077e }] */
    /* JADX WARN: Code duplicated, block: B:440:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:442:0x07a4 A[Catch: NumberFormatException -> 0x0887, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0887, blocks: (B:437:0x077e, B:439:0x0786, B:442:0x07a4, B:495:0x086a), top: B:621:0x077e }] */
    /* JADX WARN: Code duplicated, block: B:445:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:447:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:449:0x07be  */
    /* JADX WARN: Code duplicated, block: B:451:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:453:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:455:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:457:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:458:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:459:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:460:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:461:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:462:0x07db  */
    /* JADX WARN: Code duplicated, block: B:463:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:464:0x07df  */
    /* JADX WARN: Code duplicated, block: B:466:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:468:0x0803  */
    /* JADX WARN: Code duplicated, block: B:469:0x0806  */
    /* JADX WARN: Code duplicated, block: B:470:0x0809  */
    /* JADX WARN: Code duplicated, block: B:471:0x080c  */
    /* JADX WARN: Code duplicated, block: B:472:0x080f  */
    /* JADX WARN: Code duplicated, block: B:473:0x0812  */
    /* JADX WARN: Code duplicated, block: B:474:0x0814  */
    /* JADX WARN: Code duplicated, block: B:475:0x0817  */
    /* JADX WARN: Code duplicated, block: B:476:0x081b  */
    /* JADX WARN: Code duplicated, block: B:477:0x081e  */
    /* JADX WARN: Code duplicated, block: B:478:0x0821  */
    /* JADX WARN: Code duplicated, block: B:479:0x0824  */
    /* JADX WARN: Code duplicated, block: B:480:0x0827  */
    /* JADX WARN: Code duplicated, block: B:481:0x082a  */
    /* JADX WARN: Code duplicated, block: B:482:0x082d  */
    /* JADX WARN: Code duplicated, block: B:483:0x0830  */
    /* JADX WARN: Code duplicated, block: B:484:0x0833  */
    /* JADX WARN: Code duplicated, block: B:485:0x0836  */
    /* JADX WARN: Code duplicated, block: B:486:0x0839  */
    /* JADX WARN: Code duplicated, block: B:487:0x083b  */
    /* JADX WARN: Code duplicated, block: B:488:0x083e  */
    /* JADX WARN: Code duplicated, block: B:489:0x0840  */
    /* JADX WARN: Code duplicated, block: B:491:0x0843  */
    /* JADX WARN: Code duplicated, block: B:493:0x0864  */
    /* JADX WARN: Code duplicated, block: B:495:0x086a A[Catch: NumberFormatException -> 0x0887, TRY_ENTER, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0887, blocks: (B:437:0x077e, B:439:0x0786, B:442:0x07a4, B:495:0x086a), top: B:621:0x077e }] */
    /* JADX WARN: Code duplicated, block: B:588:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:621:0x077e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:? A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x062a, code lost:
    
        if (r2.equals("mp4a") != true) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0651, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0669, code lost:
    
        if (r2.equals("ipcm") != true) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x06a6, code lost:
    
        if (r2.equals("fLaC") != true) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x06e0, code lost:
    
        if (r2.equals("Opus") != true) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0744, code lost:
    
        if (r5.equals("hvc1") != false) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x074d, code lost:
    
        if (r5.equals("hev1") != false) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0757, code lost:
    
        return m34077qkFVOXoBRSAaY(r30.f44861YbLdHgwGPDjtfZsN, r13, r30.f44834lCixm);
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0166, code lost:
    
        if (r0.equals("09") != true) goto L652;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0170, code lost:
    
        if (r0.equals("08") != true) goto L653;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017a, code lost:
    
        if (r0.equals("07") != true) goto L654;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0184, code lost:
    
        if (r0.equals("06") != true) goto L655;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x018f, code lost:
    
        if (r0.equals("05") != true) goto L656;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019a, code lost:
    
        if (r0.equals("04") != true) goto L657;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a5, code lost:
    
        if (r0.equals("03") != true) goto L658;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b0, code lost:
    
        if (r0.equals("02") != true) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01bb, code lost:
    
        if (r0.equals("01") != true) goto L660;
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v120 int, still in use, count: 1, list:
  (r1v120 int) from 0x0099: IF  (r1v120 int) != (1567 int)  -> B:17:0x009b A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v120 int, still in use, count: 1, list:
  (r1v120 int) from 0x0099: IF  (r1v120 int) != (1567 int)  -> B:17:0x009b A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1091)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static com.google.android.gms.internal.ads.zzdp m34076jtfZsNJMlC(com.google.android.gms.internal.ads.zzv r30) {
        /*
            Method dump skipped, instruction units count: 3200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdq.m34076jtfZsNJMlC(com.google.android.gms.internal.ads.zzv):com.google.android.gms.internal.ads.zzdp");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static zzdp m34077qkFVOXoBRSAaY(String str, String[] strArr, zzi zziVar) {
        int i;
        Integer numValueOf = null;
        if (strArr.length < 4) {
            zzeg.m34738ixm("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        Matcher matcher = f36026ixm.matcher(strArr[1]);
        if (!matcher.matches()) {
            zzeg.m34738ixm("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i = 1;
        } else {
            if (!"2".equals(strGroup)) {
                zzeg.m34738ixm("CodecSpecificDataUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                return zzdp.f35910RSAaYb;
            }
            i = (zziVar == null || zziVar.f43180ixm != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        switch (str2.hashCode()) {
            case 70821:
                if (str2.equals("H30")) {
                    numValueOf = 2;
                }
                break;
            case 70914:
                if (str2.equals("H60")) {
                    numValueOf = 8;
                }
                break;
            case 70917:
                if (str2.equals("H63")) {
                    numValueOf = 32;
                }
                break;
            case 71007:
                if (str2.equals("H90")) {
                    numValueOf = 128;
                }
                break;
            case 71010:
                if (str2.equals("H93")) {
                    numValueOf = 512;
                }
                break;
            case 74665:
                if (str2.equals("L30")) {
                    numValueOf = 1;
                }
                break;
            case 74758:
                if (str2.equals("L60")) {
                    numValueOf = 4;
                }
                break;
            case 74761:
                if (str2.equals("L63")) {
                    numValueOf = 16;
                }
                break;
            case 74851:
                if (str2.equals("L90")) {
                    numValueOf = 64;
                }
                break;
            case 74854:
                if (str2.equals("L93")) {
                    numValueOf = 256;
                }
                break;
            case 2193639:
                if (str2.equals("H120")) {
                    numValueOf = 2048;
                }
                break;
            case 2193642:
                if (str2.equals("H123")) {
                    numValueOf = Integer.valueOf(Segment.SIZE);
                }
                break;
            case 2193732:
                if (str2.equals("H150")) {
                    numValueOf = 32768;
                }
                break;
            case 2193735:
                if (str2.equals("H153")) {
                    numValueOf = 131072;
                }
                break;
            case 2193738:
                if (str2.equals("H156")) {
                    numValueOf = 524288;
                }
                break;
            case 2193825:
                if (str2.equals("H180")) {
                    numValueOf = 2097152;
                }
                break;
            case 2193828:
                if (str2.equals("H183")) {
                    numValueOf = 8388608;
                }
                break;
            case 2193831:
                if (str2.equals("H186")) {
                    numValueOf = 33554432;
                }
                break;
            case 2312803:
                if (str2.equals("L120")) {
                    numValueOf = Integer.valueOf(Segment.SHARE_MINIMUM);
                }
                break;
            case 2312806:
                if (str2.equals("L123")) {
                    numValueOf = Integer.valueOf(Buffer.SEGMENTING_THRESHOLD);
                }
                break;
            case 2312896:
                if (str2.equals("L150")) {
                    numValueOf = Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE);
                }
                break;
            case 2312899:
                if (str2.equals("L153")) {
                    numValueOf = 65536;
                }
                break;
            case 2312902:
                if (str2.equals("L156")) {
                    numValueOf = 262144;
                }
                break;
            case 2312989:
                if (str2.equals("L180")) {
                    numValueOf = 1048576;
                }
                break;
            case 2312992:
                if (str2.equals("L183")) {
                    numValueOf = 4194304;
                }
                break;
            case 2312995:
                if (str2.equals("L186")) {
                    numValueOf = Integer.valueOf(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
                }
                break;
        }
        if (numValueOf != null) {
            return new zzdp(i, numValueOf.intValue());
        }
        zzeg.m34738ixm("CodecSpecificDataUtil", "Unknown HEVC level string: ".concat(str2));
        return zzdp.f35910RSAaYb;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Pair m34078oBRSAaY(zzv zzvVar) {
        zzdp zzdpVarM34076jtfZsNJMlC = m34076jtfZsNJMlC(zzvVar);
        if (zzdpVarM34076jtfZsNJMlC == null || !zzdpVarM34076jtfZsNJMlC.m33936ixm()) {
            return null;
        }
        return new Pair(Integer.valueOf(zzdpVarM34076jtfZsNJMlC.m33937zyhKqkFVOX()), Integer.valueOf(zzdpVarM34076jtfZsNJMlC.m33935EcrQTnpuWeUzy()));
    }
}
