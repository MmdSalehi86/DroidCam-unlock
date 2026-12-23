package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.internal.http2.Settings;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafx {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f26708zyhKqkFVOX = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int[] f26703EcrQTnpuWeUzy = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int[] f26706ixm = {64, 112, 128, 192, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 256, 384, 448, 512, 640, 768, 896, Segment.SHARE_MINIMUM, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, Buffer.SEGMENTING_THRESHOLD, 6144, 7680};

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int[] f26704RSAaYb = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int[] f26711oBRSAaY = {5, 8, 10, 12};

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int[] f26709jtfZsNJMlC = {6, 9, 12, 15};

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final int[] f26710qkFVOXoBRSAaY = {2, 4, 6, 8};

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final int[] f26707puWeUzyhK = {9, 11, 13, 16};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final int[] f26705lCixm = {5, 8, 10, 12};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzv m29394EcrQTnpuWeUzy(byte[] bArr, String str, String str2, int i, String str3, zzq zzqVar) {
        zzes zzesVarM29396lCixm = m29396lCixm(bArr);
        zzesVarM29396lCixm.m35118puWeUzyhK(60);
        int i2 = f26708zyhKqkFVOX[zzesVarM29396lCixm.m35112fZsNJMl(6)];
        int i3 = f26703EcrQTnpuWeUzy[zzesVarM29396lCixm.m35112fZsNJMl(4)];
        int iM35112fZsNJMl = zzesVarM29396lCixm.m35112fZsNJMl(5);
        int i4 = iM35112fZsNJMl >= 29 ? -1 : (f26706ixm[iM35112fZsNJMl] * 1000) / 2;
        zzesVarM29396lCixm.m35118puWeUzyhK(10);
        int i5 = i2 + (zzesVarM29396lCixm.m35112fZsNJMl(2) > 0 ? 1 : 0);
        zzt zztVar = new zzt();
        zztVar.m40843VOXoBRSAa(str);
        zztVar.m40897oBRSAaYb("video/mp2t");
        zztVar.m40864xm("audio/vnd.dts");
        zztVar.m40829EcrQTnpuW(i4);
        zztVar.m40884qkFVOXoBRSAaY(i5);
        zztVar.m40871puWeUzyhK(i3);
        zztVar.m40861HgwGPDjtf(null);
        zztVar.m40837Cixm(str2);
        zztVar.m40848kFVOXoBRSAaY(i);
        return zztVar.m40858RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzafw m29395RSAaYb(byte[] bArr) throws zzat {
        int iM35112fZsNJMl;
        int i;
        long jM35691x6428a58a;
        int i2;
        zzes zzesVarM29396lCixm = m29396lCixm(bArr);
        zzesVarM29396lCixm.m35118puWeUzyhK(40);
        int iM35112fZsNJMl2 = zzesVarM29396lCixm.m35112fZsNJMl(2);
        boolean zM35114lCixm = zzesVarM29396lCixm.m35114lCixm();
        int i3 = true != zM35114lCixm ? 16 : 20;
        zzesVarM29396lCixm.m35118puWeUzyhK(true != zM35114lCixm ? 8 : 12);
        int iM35112fZsNJMl3 = zzesVarM29396lCixm.m35112fZsNJMl(i3) + 1;
        boolean zM35114lCixm2 = zzesVarM29396lCixm.m35114lCixm();
        int iM35112fZsNJMl4 = -1;
        int i4 = 0;
        if (zM35114lCixm2) {
            iM35112fZsNJMl = zzesVarM29396lCixm.m35112fZsNJMl(2);
            int iM35112fZsNJMl5 = zzesVarM29396lCixm.m35112fZsNJMl(3) + 1;
            if (zzesVarM29396lCixm.m35114lCixm()) {
                zzesVarM29396lCixm.m35118puWeUzyhK(36);
            }
            int iM35112fZsNJMl6 = zzesVarM29396lCixm.m35112fZsNJMl(3) + 1;
            int iM35112fZsNJMl7 = zzesVarM29396lCixm.m35112fZsNJMl(3) + 1;
            if (iM35112fZsNJMl6 != 1 || iM35112fZsNJMl7 != 1) {
                throw zzat.m30125ixm("Multiple audio presentations or assets not supported");
            }
            int i5 = iM35112fZsNJMl2 + 1;
            int iM35112fZsNJMl8 = zzesVarM29396lCixm.m35112fZsNJMl(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                if (((iM35112fZsNJMl8 >> i6) & 1) == 1) {
                    zzesVarM29396lCixm.m35118puWeUzyhK(8);
                }
            }
            int i7 = iM35112fZsNJMl5 * 512;
            if (zzesVarM29396lCixm.m35114lCixm()) {
                zzesVarM29396lCixm.m35118puWeUzyhK(2);
                int iM35112fZsNJMl9 = (zzesVarM29396lCixm.m35112fZsNJMl(2) + 1) << 2;
                int iM35112fZsNJMl10 = zzesVarM29396lCixm.m35112fZsNJMl(2) + 1;
                while (i4 < iM35112fZsNJMl10) {
                    zzesVarM29396lCixm.m35118puWeUzyhK(iM35112fZsNJMl9);
                    i4++;
                }
            }
            i4 = i7;
        } else {
            iM35112fZsNJMl = -1;
        }
        zzesVarM29396lCixm.m35118puWeUzyhK(i3);
        zzesVarM29396lCixm.m35118puWeUzyhK(12);
        if (zM35114lCixm2) {
            if (zzesVarM29396lCixm.m35114lCixm()) {
                zzesVarM29396lCixm.m35118puWeUzyhK(4);
            }
            if (zzesVarM29396lCixm.m35114lCixm()) {
                zzesVarM29396lCixm.m35118puWeUzyhK(24);
            }
            if (zzesVarM29396lCixm.m35114lCixm()) {
                zzesVarM29396lCixm.m35115RSAaYbLdHgwGP(zzesVarM29396lCixm.m35112fZsNJMl(10) + 1);
            }
            zzesVarM29396lCixm.m35118puWeUzyhK(5);
            i = f26704RSAaYb[zzesVarM29396lCixm.m35112fZsNJMl(4)];
            iM35112fZsNJMl4 = zzesVarM29396lCixm.m35112fZsNJMl(8) + 1;
        } else {
            i = -2147483647;
        }
        int i8 = i;
        if (zM35114lCixm2) {
            if (iM35112fZsNJMl == 0) {
                i2 = 32000;
            } else if (iM35112fZsNJMl == 1) {
                i2 = 44100;
            } else {
                if (iM35112fZsNJMl != 2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iM35112fZsNJMl).length() + 51);
                    sb.append("Unsupported reference clock code in DTS HD header: ");
                    sb.append(iM35112fZsNJMl);
                    throw zzat.m30124EcrQTnpuWeUzy(sb.toString(), null);
                }
                i2 = 48000;
            }
            jM35691x6428a58a = zzfl.m35691x6428a58a(i4, 1000000L, i2, RoundingMode.DOWN);
        } else {
            jM35691x6428a58a = -9223372036854775807L;
        }
        return new zzafw("audio/vnd.dts.hd;profile=lbr", iM35112fZsNJMl4, i8, iM35112fZsNJMl3, jM35691x6428a58a, 0, null);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static zzes m29396lCixm(byte[] bArr) {
        byte b = bArr[0];
        if (b == 127 || b == 100 || b == 64 || b == 113) {
            return new zzes(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b2 = bArrCopyOf[0];
        if (b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24) {
            for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                byte b3 = bArrCopyOf[i];
                int i2 = i + 1;
                bArrCopyOf[i] = bArrCopyOf[i2];
                bArrCopyOf[i2] = b3;
            }
        }
        int length = bArrCopyOf.length;
        zzes zzesVar = new zzes(bArrCopyOf, length);
        if (bArrCopyOf[0] == 31) {
            zzes zzesVar2 = new zzes(bArrCopyOf, length);
            while (zzesVar2.m35117ixm() >= 16) {
                zzesVar2.m35118puWeUzyhK(2);
                zzesVar.m35113EcrQTnpuWeU(zzesVar2.m35112fZsNJMl(14), 14);
            }
        }
        zzesVar.m35109EcrQTnpuWeUzy(bArrCopyOf, bArrCopyOf.length);
        return zzesVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005e  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m29397ixm(byte[] bArr) {
        int i;
        int i2;
        byte b;
        int i3;
        int i4;
        int i5;
        byte b2;
        boolean z = false;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i4 = (bArr[7] & 3) << 12;
                i5 = (bArr[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
                b2 = bArr[9];
            } else if (b3 != 31) {
                i = (bArr[5] & 3) << 12;
                i2 = (bArr[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
                b = bArr[7];
            } else {
                i4 = (bArr[6] & 3) << 12;
                i5 = (bArr[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
                b2 = bArr[8];
            }
            i3 = (((b2 & 60) >> 2) | i4 | i5) + 1;
            z = true;
            if (z) {
                return (i3 * 16) / 14;
            }
            return i3;
        }
        i = (bArr[4] & 3) << 12;
        i2 = (bArr[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
        b = bArr[6];
        i3 = (((b & 240) >> 4) | i | i2) + 1;
        if (z) {
            return (i3 * 16) / 14;
        }
        return i3;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m29398puWeUzyhK(zzes zzesVar, int[] iArr, boolean z) {
        int i = 0;
        for (int i2 = 0; i2 < 3 && zzesVar.m35114lCixm(); i2++) {
            i++;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += 1 << iArr[i4];
        }
        return i3 + zzesVar.m35112fZsNJMl(iArr[i]);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m29399zyhKqkFVOX(int i) {
        if (i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368) {
            return 1;
        }
        if (i == 1683496997 || i == 622876772) {
            return 2;
        }
        if (i == 1078008818 || i == -233094848) {
            return 3;
        }
        return (i == 1908687592 || i == -398277519) ? 4 : 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzafw m29400jtfZsNJMlC(byte[] bArr, AtomicInteger atomicInteger) throws zzat {
        long jM35691x6428a58a;
        int iM35112fZsNJMl;
        AtomicInteger atomicInteger2;
        int i;
        int i2;
        zzes zzesVarM29396lCixm = m29396lCixm(bArr);
        int iM35112fZsNJMl2 = zzesVarM29396lCixm.m35112fZsNJMl(32);
        int iM29398puWeUzyhK = m29398puWeUzyhK(zzesVarM29396lCixm, f26711oBRSAaY, true);
        int i3 = iM29398puWeUzyhK + 1;
        char c = iM35112fZsNJMl2 == 1078008818 ? (char) 1 : (char) 0;
        if (c == 0) {
            jM35691x6428a58a = -9223372036854775807L;
            iM35112fZsNJMl = -2147483647;
        } else {
            if (!zzesVarM29396lCixm.m35114lCixm()) {
                throw zzat.m30125ixm("Only supports full channel mask-based audio presentation");
            }
            int i4 = iM29398puWeUzyhK - 1;
            if (((bArr[iM29398puWeUzyhK] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((char) (bArr[i4] << 8))) != zzfl.m35704YbLdHgwGPDjtfZsN(bArr, 0, i4, Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
                throw zzat.m30124EcrQTnpuWeUzy("CRC check failed", null);
            }
            int iM35112fZsNJMl3 = zzesVarM29396lCixm.m35112fZsNJMl(2);
            if (iM35112fZsNJMl3 == 0) {
                i = 512;
            } else if (iM35112fZsNJMl3 == 1) {
                i = 480;
            } else {
                if (iM35112fZsNJMl3 != 2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iM35112fZsNJMl3).length() + 51);
                    sb.append("Unsupported base duration index in DTS UHD header: ");
                    sb.append(iM35112fZsNJMl3);
                    throw zzat.m30124EcrQTnpuWeUzy(sb.toString(), null);
                }
                i = 384;
            }
            int iM35112fZsNJMl4 = zzesVarM29396lCixm.m35112fZsNJMl(3) + 1;
            int iM35112fZsNJMl5 = zzesVarM29396lCixm.m35112fZsNJMl(2);
            if (iM35112fZsNJMl5 == 0) {
                i2 = 32000;
            } else if (iM35112fZsNJMl5 == 1) {
                i2 = 44100;
            } else {
                if (iM35112fZsNJMl5 != 2) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iM35112fZsNJMl5).length() + 48);
                    sb2.append("Unsupported clock rate index in DTS UHD header: ");
                    sb2.append(iM35112fZsNJMl5);
                    throw zzat.m30124EcrQTnpuWeUzy(sb2.toString(), null);
                }
                i2 = 48000;
            }
            if (zzesVarM29396lCixm.m35114lCixm()) {
                zzesVarM29396lCixm.m35118puWeUzyhK(36);
            }
            iM35112fZsNJMl = (1 << zzesVarM29396lCixm.m35112fZsNJMl(2)) * i2;
            jM35691x6428a58a = zzfl.m35691x6428a58a(i * iM35112fZsNJMl4, 1000000L, i2, RoundingMode.DOWN);
        }
        int i5 = iM35112fZsNJMl;
        long j = jM35691x6428a58a;
        int iM29398puWeUzyhK2 = 0;
        for (char c2 = 0; c2 < c; c2 = 1) {
            iM29398puWeUzyhK2 += m29398puWeUzyhK(zzesVarM29396lCixm, f26709jtfZsNJMlC, true);
        }
        for (int i6 = 0; i6 <= 0; i6++) {
            if (c != 0) {
                atomicInteger2 = atomicInteger;
                atomicInteger2.set(m29398puWeUzyhK(zzesVarM29396lCixm, f26710qkFVOXoBRSAaY, true));
            } else {
                atomicInteger2 = atomicInteger;
            }
            iM29398puWeUzyhK2 += atomicInteger2.get() != 0 ? m29398puWeUzyhK(zzesVarM29396lCixm, f26707puWeUzyhK, true) : 0;
        }
        return new zzafw("audio/vnd.dts.uhd;profile=p2", 2, i5, i3 + iM29398puWeUzyhK2, j, 0, null);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m29401qkFVOXoBRSAaY(byte[] bArr) {
        zzes zzesVarM29396lCixm = m29396lCixm(bArr);
        zzesVarM29396lCixm.m35118puWeUzyhK(32);
        return m29398puWeUzyhK(zzesVarM29396lCixm, f26705lCixm, true) + 1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m29402oBRSAaY(byte[] bArr) {
        zzes zzesVarM29396lCixm = m29396lCixm(bArr);
        zzesVarM29396lCixm.m35118puWeUzyhK(42);
        return zzesVarM29396lCixm.m35112fZsNJMl(true != zzesVarM29396lCixm.m35114lCixm() ? 8 : 12) + 1;
    }
}
