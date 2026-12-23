package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.GE;
import com.dev47apps.obsdroidcam.HE;

/* JADX INFO: loaded from: classes2.dex */
final class zzaqj {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzaqi m29982EcrQTnpuWeUzy(zzes zzesVar) throws zzat {
        int iM35112fZsNJMl;
        int i;
        char c;
        int i2;
        int i3;
        int iM35112fZsNJMl2;
        char c2;
        int iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(8);
        int i4 = 5;
        int iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(5);
        if (iM35112fZsNJMl4 != 31) {
            switch (iM35112fZsNJMl4) {
                case 0:
                    iM35112fZsNJMl = 96000;
                    break;
                case 1:
                    iM35112fZsNJMl = 88200;
                    break;
                case 2:
                    iM35112fZsNJMl = 64000;
                    break;
                case 3:
                    iM35112fZsNJMl = 48000;
                    break;
                case 4:
                    iM35112fZsNJMl = 44100;
                    break;
                case 5:
                    iM35112fZsNJMl = 32000;
                    break;
                case 6:
                    iM35112fZsNJMl = 24000;
                    break;
                case 7:
                    iM35112fZsNJMl = 22050;
                    break;
                case 8:
                    iM35112fZsNJMl = 16000;
                    break;
                case 9:
                    iM35112fZsNJMl = 12000;
                    break;
                case 10:
                    iM35112fZsNJMl = 11025;
                    break;
                case 11:
                    iM35112fZsNJMl = 8000;
                    break;
                case 12:
                    iM35112fZsNJMl = 7350;
                    break;
                case 13:
                case 14:
                default:
                    StringBuilder sb = new StringBuilder(String.valueOf(iM35112fZsNJMl4).length() + 32);
                    sb.append("Unsupported sampling rate index ");
                    sb.append(iM35112fZsNJMl4);
                    throw zzat.m30125ixm(sb.toString());
                case 15:
                    iM35112fZsNJMl = 57600;
                    break;
                case 16:
                    iM35112fZsNJMl = 51200;
                    break;
                case 17:
                    iM35112fZsNJMl = 40000;
                    break;
                case 18:
                    iM35112fZsNJMl = 38400;
                    break;
                case 19:
                    iM35112fZsNJMl = 34150;
                    break;
                case 20:
                    iM35112fZsNJMl = 28800;
                    break;
                case 21:
                    iM35112fZsNJMl = 25600;
                    break;
                case 22:
                    iM35112fZsNJMl = 20000;
                    break;
                case 23:
                    iM35112fZsNJMl = 19200;
                    break;
                case 24:
                    iM35112fZsNJMl = 17075;
                    break;
                case 25:
                    iM35112fZsNJMl = 14400;
                    break;
                case 26:
                    iM35112fZsNJMl = 12800;
                    break;
                case 27:
                    iM35112fZsNJMl = 9600;
                    break;
            }
        } else {
            iM35112fZsNJMl = zzesVar.m35112fZsNJMl(24);
        }
        int iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(3);
        int i5 = 1;
        if (iM35112fZsNJMl5 == 0) {
            i = 768;
        } else if (iM35112fZsNJMl5 == 1) {
            i = Segment.SHARE_MINIMUM;
        } else if (iM35112fZsNJMl5 == 2 || iM35112fZsNJMl5 == 3) {
            i = 2048;
        } else {
            if (iM35112fZsNJMl5 != 4) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(iM35112fZsNJMl5).length() + 36);
                sb2.append("Unsupported coreSbrFrameLengthIndex ");
                sb2.append(iM35112fZsNJMl5);
                throw zzat.m30125ixm(sb2.toString());
            }
            i = Buffer.SEGMENTING_THRESHOLD;
        }
        if (iM35112fZsNJMl5 == 0 || iM35112fZsNJMl5 == 1) {
            c = 0;
        } else if (iM35112fZsNJMl5 == 2) {
            c = 2;
        } else if (iM35112fZsNJMl5 == 3) {
            c = 3;
        } else {
            if (iM35112fZsNJMl5 != 4) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(iM35112fZsNJMl5).length() + 36);
                sb3.append("Unsupported coreSbrFrameLengthIndex ");
                sb3.append(iM35112fZsNJMl5);
                throw zzat.m30125ixm(sb3.toString());
            }
            c = 1;
        }
        zzesVar.m35118puWeUzyhK(2);
        m29984ixm(zzesVar);
        int iM35112fZsNJMl6 = zzesVar.m35112fZsNJMl(5);
        int i6 = 0;
        int iM29986jtfZsNJMlC = 0;
        while (true) {
            int i7 = 16;
            if (i6 < iM35112fZsNJMl6 + 1) {
                int iM35112fZsNJMl7 = zzesVar.m35112fZsNJMl(3);
                iM29986jtfZsNJMlC += m29986jtfZsNJMlC(zzesVar, 5, 8, 16) + 1;
                if ((iM35112fZsNJMl7 == 0 || iM35112fZsNJMl7 == 2) && zzesVar.m35114lCixm()) {
                    m29984ixm(zzesVar);
                }
                i6++;
            } else {
                int iM29986jtfZsNJMlC2 = m29986jtfZsNJMlC(zzesVar, 4, 8, 16) + 1;
                zzesVar.m35123qkFVOXoBRSAaY();
                int i8 = 0;
                while (true) {
                    double d = 2.0d;
                    if (i8 >= iM29986jtfZsNJMlC2) {
                        int i9 = iM35112fZsNJMl3;
                        byte[] bArr = null;
                        if (zzesVar.m35114lCixm()) {
                            int iM29986jtfZsNJMlC3 = m29986jtfZsNJMlC(zzesVar, 2, 4, 8) + 1;
                            for (int i10 = 0; i10 < iM29986jtfZsNJMlC3; i10++) {
                                int iM29986jtfZsNJMlC4 = m29986jtfZsNJMlC(zzesVar, 4, 8, 16);
                                int iM29986jtfZsNJMlC5 = m29986jtfZsNJMlC(zzesVar, 4, 8, 16);
                                if (iM29986jtfZsNJMlC4 == 7) {
                                    int iM35112fZsNJMl8 = zzesVar.m35112fZsNJMl(4) + 1;
                                    zzesVar.m35118puWeUzyhK(4);
                                    byte[] bArr2 = new byte[iM35112fZsNJMl8];
                                    for (int i11 = 0; i11 < iM35112fZsNJMl8; i11++) {
                                        bArr2[i11] = (byte) zzesVar.m35112fZsNJMl(8);
                                    }
                                    bArr = bArr2;
                                } else {
                                    zzesVar.m35118puWeUzyhK(iM29986jtfZsNJMlC5 * 8);
                                }
                            }
                        }
                        byte[] bArr3 = bArr;
                        switch (iM35112fZsNJMl) {
                            case 14700:
                            case 16000:
                                d = 3.0d;
                                break;
                            case 22050:
                            case 24000:
                                break;
                            case 29400:
                            case 32000:
                            case 58800:
                            case 64000:
                                d = 1.5d;
                                break;
                            case 44100:
                            case 48000:
                            case 88200:
                            case 96000:
                                d = 1.0d;
                                break;
                            default:
                                StringBuilder sb4 = new StringBuilder(String.valueOf(iM35112fZsNJMl).length() + 26);
                                sb4.append("Unsupported sampling rate ");
                                sb4.append(iM35112fZsNJMl);
                                throw zzat.m30125ixm(sb4.toString());
                        }
                        return new zzaqi(i9, (int) (((double) iM35112fZsNJMl) * d), (int) (((double) i) * d), bArr3, null);
                    }
                    int iM35112fZsNJMl9 = zzesVar.m35112fZsNJMl(2);
                    if (iM35112fZsNJMl9 == 0) {
                        i2 = iM35112fZsNJMl3;
                        i3 = i5;
                        m29983RSAaYb(zzesVar);
                        if (c > 0) {
                            m29987oBRSAaY(zzesVar);
                        }
                    } else if (iM35112fZsNJMl9 == i5) {
                        i3 = i5;
                        if (m29983RSAaYb(zzesVar)) {
                            zzesVar.m35123qkFVOXoBRSAaY();
                        }
                        if (c > 0) {
                            m29987oBRSAaY(zzesVar);
                            iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(2);
                            c2 = c;
                        } else {
                            iM35112fZsNJMl2 = 0;
                            c2 = 0;
                        }
                        if (iM35112fZsNJMl2 > 0) {
                            zzesVar.m35118puWeUzyhK(6);
                            int iM35112fZsNJMl10 = zzesVar.m35112fZsNJMl(2);
                            zzesVar.m35118puWeUzyhK(4);
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(i4);
                            }
                            if (iM35112fZsNJMl2 == 2 || iM35112fZsNJMl2 == 3) {
                                zzesVar.m35118puWeUzyhK(6);
                            }
                            if (iM35112fZsNJMl10 == 2) {
                                zzesVar.m35123qkFVOXoBRSAaY();
                            }
                        }
                        i2 = iM35112fZsNJMl3;
                        int iFloor = ((int) Math.floor(Math.log(iM29986jtfZsNJMlC - 1) / Math.log(2.0d))) + 1;
                        int iM35112fZsNJMl11 = zzesVar.m35112fZsNJMl(2);
                        if (iM35112fZsNJMl11 > 0 && zzesVar.m35114lCixm()) {
                            zzesVar.m35118puWeUzyhK(iFloor);
                        }
                        if (zzesVar.m35114lCixm()) {
                            zzesVar.m35118puWeUzyhK(iFloor);
                        }
                        if (c2 == 0 && iM35112fZsNJMl11 == 0) {
                            zzesVar.m35123qkFVOXoBRSAaY();
                        }
                    } else if (iM35112fZsNJMl9 != 3) {
                        i2 = iM35112fZsNJMl3;
                        i3 = i5;
                    } else {
                        m29986jtfZsNJMlC(zzesVar, 4, 8, i7);
                        int iM29986jtfZsNJMlC6 = m29986jtfZsNJMlC(zzesVar, 4, 8, i7);
                        i3 = i5;
                        if (zzesVar.m35114lCixm()) {
                            m29986jtfZsNJMlC(zzesVar, 8, i7, 0);
                        }
                        zzesVar.m35123qkFVOXoBRSAaY();
                        if (iM29986jtfZsNJMlC6 > 0) {
                            zzesVar.m35118puWeUzyhK(iM29986jtfZsNJMlC6 * 8);
                        }
                        i2 = iM35112fZsNJMl3;
                    }
                    i8++;
                    iM35112fZsNJMl3 = i2;
                    i5 = i3;
                    i4 = 5;
                    i7 = 16;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m29983RSAaYb(zzes zzesVar) {
        zzesVar.m35118puWeUzyhK(3);
        boolean zM35114lCixm = zzesVar.m35114lCixm();
        if (zM35114lCixm) {
            zzesVar.m35118puWeUzyhK(13);
        }
        return zM35114lCixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m29984ixm(zzes zzesVar) {
        int iM35112fZsNJMl;
        int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(2);
        if (iM35112fZsNJMl2 == 0) {
            zzesVar.m35118puWeUzyhK(6);
            return;
        }
        int iM29986jtfZsNJMlC = m29986jtfZsNJMlC(zzesVar, 5, 8, 16) + 1;
        if (iM35112fZsNJMl2 == 1) {
            zzesVar.m35118puWeUzyhK(iM29986jtfZsNJMlC * 7);
            return;
        }
        if (iM35112fZsNJMl2 == 2) {
            boolean zM35114lCixm = zzesVar.m35114lCixm();
            int i = true != zM35114lCixm ? 5 : 1;
            int i2 = true == zM35114lCixm ? 7 : 5;
            int i3 = true == zM35114lCixm ? 8 : 6;
            int i4 = 0;
            while (i4 < iM29986jtfZsNJMlC) {
                if (zzesVar.m35114lCixm()) {
                    zzesVar.m35118puWeUzyhK(7);
                    iM35112fZsNJMl = 0;
                } else {
                    if (zzesVar.m35112fZsNJMl(2) == 3 && zzesVar.m35112fZsNJMl(i2) * i != 0) {
                        zzesVar.m35123qkFVOXoBRSAaY();
                    }
                    iM35112fZsNJMl = zzesVar.m35112fZsNJMl(i3) * i;
                    if (iM35112fZsNJMl != 0 && iM35112fZsNJMl != 180) {
                        zzesVar.m35123qkFVOXoBRSAaY();
                    }
                    zzesVar.m35123qkFVOXoBRSAaY();
                }
                if (iM35112fZsNJMl != 0 && iM35112fZsNJMl != 180 && zzesVar.m35114lCixm()) {
                    i4++;
                }
                i4++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m29985zyhKqkFVOX(zzes zzesVar, zzaqh zzaqhVar) throws zzat {
        long jM35120YbLdHgwGPDjtfZsN;
        zzesVar.m35125oBRSAaY();
        int iM29986jtfZsNJMlC = m29986jtfZsNJMlC(zzesVar, 3, 8, 8);
        zzaqhVar.f28123zyhKqkFVOX = iM29986jtfZsNJMlC;
        if (iM29986jtfZsNJMlC == -1) {
            return false;
        }
        zzgtj.m37387zyhKqkFVOX(Math.max(Math.max(2, 8), 32) <= 63);
        GE.m17552zyhKqkFVOX(GE.m17552zyhKqkFVOX(3L, 255L), 4294967296L);
        if (zzesVar.m35117ixm() < 2) {
            jM35120YbLdHgwGPDjtfZsN = -1;
        } else {
            jM35120YbLdHgwGPDjtfZsN = zzesVar.m35120YbLdHgwGPDjtfZsN(2);
            if (jM35120YbLdHgwGPDjtfZsN == 3) {
                if (zzesVar.m35117ixm() < 8) {
                    jM35120YbLdHgwGPDjtfZsN = -1;
                } else {
                    long jM35120YbLdHgwGPDjtfZsN2 = zzesVar.m35120YbLdHgwGPDjtfZsN(8);
                    long j = jM35120YbLdHgwGPDjtfZsN2 + 3;
                    if (jM35120YbLdHgwGPDjtfZsN2 != 255) {
                        jM35120YbLdHgwGPDjtfZsN = j;
                    } else if (zzesVar.m35117ixm() < 32) {
                        jM35120YbLdHgwGPDjtfZsN = -1;
                    } else {
                        jM35120YbLdHgwGPDjtfZsN = j + zzesVar.m35120YbLdHgwGPDjtfZsN(32);
                    }
                }
            }
        }
        zzaqhVar.f28121EcrQTnpuWeUzy = jM35120YbLdHgwGPDjtfZsN;
        if (jM35120YbLdHgwGPDjtfZsN == -1) {
            return false;
        }
        if (jM35120YbLdHgwGPDjtfZsN > 16) {
            StringBuilder sb = new StringBuilder(String.valueOf(jM35120YbLdHgwGPDjtfZsN).length() + 49);
            sb.append("Contains sub-stream with an invalid packet label ");
            sb.append(jM35120YbLdHgwGPDjtfZsN);
            throw zzat.m30125ixm(sb.toString());
        }
        if (jM35120YbLdHgwGPDjtfZsN == 0) {
            int i = zzaqhVar.f28123zyhKqkFVOX;
            if (i == 1) {
                throw zzat.m30124EcrQTnpuWeUzy("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i == 2) {
                throw zzat.m30124EcrQTnpuWeUzy("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i == 17) {
                throw zzat.m30124EcrQTnpuWeUzy("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iM29986jtfZsNJMlC2 = m29986jtfZsNJMlC(zzesVar, 11, 24, 24);
        zzaqhVar.f28122ixm = iM29986jtfZsNJMlC2;
        return iM29986jtfZsNJMlC2 != -1;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m29986jtfZsNJMlC(zzes zzesVar, int i, int i2, int i3) {
        zzgtj.m37387zyhKqkFVOX(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        HE.m17625zyhKqkFVOX(HE.m17625zyhKqkFVOX(i4, i5), 1 << i3);
        if (zzesVar.m35117ixm() < i) {
            return -1;
        }
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(i);
        if (iM35112fZsNJMl != i4) {
            return iM35112fZsNJMl;
        }
        if (zzesVar.m35117ixm() < i2) {
            return -1;
        }
        int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(i2);
        int i6 = iM35112fZsNJMl + iM35112fZsNJMl2;
        if (iM35112fZsNJMl2 != i5) {
            return i6;
        }
        if (zzesVar.m35117ixm() < i3) {
            return -1;
        }
        return i6 + zzesVar.m35112fZsNJMl(i3);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m29987oBRSAaY(zzes zzesVar) {
        zzesVar.m35118puWeUzyhK(3);
        zzesVar.m35118puWeUzyhK(8);
        boolean zM35114lCixm = zzesVar.m35114lCixm();
        boolean zM35114lCixm2 = zzesVar.m35114lCixm();
        if (zM35114lCixm) {
            zzesVar.m35118puWeUzyhK(5);
        }
        if (zM35114lCixm2) {
            zzesVar.m35118puWeUzyhK(6);
        }
    }
}
