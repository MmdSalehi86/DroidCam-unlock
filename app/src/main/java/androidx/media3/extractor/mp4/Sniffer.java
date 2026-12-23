package androidx.media3.extractor.mp4;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.SniffFailure;

/* JADX INFO: loaded from: classes.dex */
final class Sniffer {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f12528zyhKqkFVOX = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private Sniffer() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static SniffFailure m12698EcrQTnpuWeUzy(ExtractorInput extractorInput) {
        return m12700ixm(extractorInput, true, false);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static SniffFailure m12699RSAaYb(ExtractorInput extractorInput, boolean z) {
        return m12700ixm(extractorInput, false, z);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0132  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e A[RETURN] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static SniffFailure m12700ixm(ExtractorInput extractorInput, boolean z, boolean z2) {
        SniffFailure sniffFailure;
        int i;
        int i2;
        int i3;
        int[] iArr;
        long length = extractorInput.getLength();
        long j = -1;
        long j2 = 4096;
        if (length != -1 && length <= 4096) {
            j2 = length;
        }
        int i4 = (int) j2;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i5 = 0;
        int i6 = 0;
        boolean z3 = false;
        while (true) {
            if (i6 < i4) {
                parsableByteArray.m8251sNJMlCixm(8);
                boolean z4 = true;
                if (extractorInput.mo12097oBRSAaY(parsableByteArray.m8269oBRSAaY(), i5, 8, true)) {
                    long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
                    int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
                    if (jM8239XoBRSAaYbLdHgw == 1) {
                        j = j;
                        extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 8, 8);
                        i2 = 16;
                        parsableByteArray.m8271Cixm(16);
                        jM8239XoBRSAaYbLdHgw = parsableByteArray.m8237VOXoBRSAa();
                        i6 = i6;
                    } else {
                        j = j;
                        if (jM8239XoBRSAaYbLdHgw == 0) {
                            long length2 = extractorInput.getLength();
                            if (length2 != j) {
                                jM8239XoBRSAaYbLdHgw = (length2 - extractorInput.mo12093jtfZsNJMlC()) + ((long) 8);
                            }
                        }
                        i2 = 8;
                    }
                    long j3 = jM8239XoBRSAaYbLdHgw;
                    long j4 = i2;
                    if (j3 < j4) {
                        return new AtomSizeTooSmallSniffFailure(iM8268zyhKqkFVOX, j3, i2);
                    }
                    int i7 = i6 + i2;
                    sniffFailure = null;
                    if (iM8268zyhKqkFVOX == 1836019574) {
                        i4 += (int) j3;
                        if (length != -1 && i4 > length) {
                            i4 = (int) length;
                        }
                        i6 = i7;
                        i5 = 0;
                    } else if (iM8268zyhKqkFVOX == 1836019558 || iM8268zyhKqkFVOX == 1836475768) {
                        i = 1;
                    } else {
                        if (iM8268zyhKqkFVOX == 1835295092) {
                            z3 = true;
                        }
                        long j5 = length;
                        if ((((long) i7) + j3) - j4 >= i4) {
                            i = 0;
                        } else {
                            int i8 = (int) (j3 - j4);
                            i6 = i7 + i8;
                            if (iM8268zyhKqkFVOX != 1718909296) {
                                i3 = 0;
                                if (i8 != 0) {
                                    extractorInput.mo12094qkFVOXoBRSAaY(i8);
                                }
                            } else {
                                if (i8 < 8) {
                                    return new AtomSizeTooSmallSniffFailure(iM8268zyhKqkFVOX, i8, 8);
                                }
                                parsableByteArray.m8251sNJMlCixm(i8);
                                i3 = 0;
                                extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, i8);
                                int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
                                if (m12701zyhKqkFVOX(iM8268zyhKqkFVOX2, z2)) {
                                    z3 = true;
                                }
                                parsableByteArray.m8261ixm(4);
                                int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX() / 4;
                                if (!z3 && iM8258zyhKqkFVOX > 0) {
                                    iArr = new int[iM8258zyhKqkFVOX];
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= iM8258zyhKqkFVOX) {
                                            z4 = z3;
                                            break;
                                        }
                                        int iM8268zyhKqkFVOX3 = parsableByteArray.m8268zyhKqkFVOX();
                                        iArr[i9] = iM8268zyhKqkFVOX3;
                                        if (m12701zyhKqkFVOX(iM8268zyhKqkFVOX3, z2)) {
                                            break;
                                        }
                                        i9++;
                                    }
                                } else {
                                    z4 = z3;
                                    iArr = null;
                                }
                                if (!z4) {
                                    return new UnsupportedBrandsSniffFailure(iM8268zyhKqkFVOX2, iArr);
                                }
                                z3 = z4;
                            }
                            i5 = i3;
                            length = j5;
                        }
                    }
                }
                if (!z3) {
                    return NoDeclaredBrandSniffFailure.f12515zyhKqkFVOX;
                }
                if (z != i) {
                    return i != 0 ? IncorrectFragmentationSniffFailure.f12479EcrQTnpuWeUzy : IncorrectFragmentationSniffFailure.f12480ixm;
                }
                return sniffFailure;
            }
            sniffFailure = null;
            i = i5;
            if (!z3) {
                return NoDeclaredBrandSniffFailure.f12515zyhKqkFVOX;
            }
            if (z != i) {
                if (i != 0) {
                }
            }
            return sniffFailure;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m12701zyhKqkFVOX(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : f12528zyhKqkFVOX) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
