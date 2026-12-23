package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafb {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f26627zyhKqkFVOX = {2002, 2000, 1920, 1601, 1600, WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, 1000, 960, 800, 800, 480, Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE, Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE, 2048};

    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzafa m29309EcrQTnpuWeUzy(zzes zzesVar) {
        int i;
        int iM35112fZsNJMl;
        int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(16);
        int iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(16);
        if (iM35112fZsNJMl3 == 65535) {
            iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(24);
            i = 7;
        } else {
            i = 4;
        }
        int i2 = iM35112fZsNJMl3 + i;
        if (iM35112fZsNJMl2 == 44097) {
            i2 += 2;
        }
        int i3 = i2;
        int iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(2);
        int i4 = 0;
        if (iM35112fZsNJMl4 == 3) {
            int i5 = 0;
            while (true) {
                iM35112fZsNJMl = i5 + zzesVar.m35112fZsNJMl(2);
                if (!zzesVar.m35114lCixm()) {
                    break;
                }
                i5 = (iM35112fZsNJMl + 1) << 2;
            }
            iM35112fZsNJMl4 = iM35112fZsNJMl + 3;
        }
        int i6 = iM35112fZsNJMl4;
        int iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(10);
        if (zzesVar.m35114lCixm() && zzesVar.m35112fZsNJMl(3) > 0) {
            zzesVar.m35118puWeUzyhK(2);
        }
        int i7 = 48000;
        if (true != zzesVar.m35114lCixm()) {
            i7 = 44100;
        }
        int iM35112fZsNJMl6 = zzesVar.m35112fZsNJMl(4);
        if (i7 == 44100 && iM35112fZsNJMl6 == 13) {
            i4 = f26627zyhKqkFVOX[13];
        } else if (i7 == 48000 && iM35112fZsNJMl6 < 14) {
            i4 = f26627zyhKqkFVOX[iM35112fZsNJMl6];
            int i8 = iM35112fZsNJMl5 % 5;
            if (i8 == 1) {
                if (iM35112fZsNJMl6 != 3 || iM35112fZsNJMl6 == 8) {
                    i4++;
                }
            } else if (i8 != 2) {
                if (i8 != 3) {
                    if (i8 == 4 && (iM35112fZsNJMl6 == 3 || iM35112fZsNJMl6 == 8 || iM35112fZsNJMl6 == 11)) {
                        i4++;
                    }
                } else if (iM35112fZsNJMl6 != 3) {
                    i4++;
                } else {
                    i4++;
                }
            } else if (iM35112fZsNJMl6 == 8 || iM35112fZsNJMl6 == 11) {
                i4++;
            }
        }
        return new zzafa(i6, 2, i7, i3, i4, null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m29310RSAaYb(zzes zzesVar, zzaez zzaezVar) throws zzat {
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(5);
        zzesVar.m35118puWeUzyhK(2);
        if (zzesVar.m35114lCixm()) {
            zzesVar.m35118puWeUzyhK(5);
        }
        if (iM35112fZsNJMl >= 7 && iM35112fZsNJMl <= 10) {
            zzesVar.m35123qkFVOXoBRSAaY();
        }
        if (zzesVar.m35114lCixm()) {
            int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(3);
            if (zzaezVar.f26612EcrQTnpuWeUzy == -1 && iM35112fZsNJMl >= 0 && iM35112fZsNJMl <= 15 && (iM35112fZsNJMl2 == 0 || iM35112fZsNJMl2 == 1)) {
                zzaezVar.f26612EcrQTnpuWeUzy = iM35112fZsNJMl;
            }
            if (zzesVar.m35114lCixm()) {
                m29313jtfZsNJMlC(zzesVar);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m29311ixm(int i, zzet zzetVar) {
        zzetVar.m35168EcrQTnpuWeUz(7);
        byte[] bArrM35148EcrQTnpuWeU = zzetVar.m35148EcrQTnpuWeU();
        bArrM35148EcrQTnpuWeU[0] = -84;
        bArrM35148EcrQTnpuWeU[1] = 64;
        bArrM35148EcrQTnpuWeU[2] = -1;
        bArrM35148EcrQTnpuWeU[3] = -1;
        bArrM35148EcrQTnpuWeU[4] = (byte) ((i >> 16) & 255);
        bArrM35148EcrQTnpuWeU[5] = (byte) ((i >> 8) & 255);
        bArrM35148EcrQTnpuWeU[6] = (byte) (i & 255);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x021a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0220  */
    /* JADX WARN: Code duplicated, block: B:156:0x0234  */
    /* JADX WARN: Code duplicated, block: B:158:0x0249 A[LOOP:2: B:157:0x0247->B:158:0x0249, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x0258  */
    /* JADX WARN: Code duplicated, block: B:163:0x0260  */
    /* JADX WARN: Code duplicated, block: B:165:0x026a  */
    /* JADX WARN: Code duplicated, block: B:166:0x026f  */
    /* JADX WARN: Code duplicated, block: B:170:0x027a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0280  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:181:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:183:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:184:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:186:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:187:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:188:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:189:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:190:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:191:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:192:0x02df  */
    /* JADX WARN: Code duplicated, block: B:193:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:194:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x02fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:206:0x0304  */
    /* JADX WARN: Code duplicated, block: B:209:0x0308  */
    /* JADX WARN: Code duplicated, block: B:210:0x030b  */
    /* JADX WARN: Code duplicated, block: B:211:0x030f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0314  */
    /* JADX WARN: Code duplicated, block: B:215:0x031b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0322  */
    /* JADX WARN: Code duplicated, block: B:220:0x0326  */
    /* JADX WARN: Code duplicated, block: B:222:0x0329  */
    /* JADX WARN: Code duplicated, block: B:224:0x032c  */
    /* JADX WARN: Code duplicated, block: B:226:0x032f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0332  */
    /* JADX WARN: Code duplicated, block: B:229:0x0357  */
    /* JADX WARN: Code duplicated, block: B:230:0x0359  */
    /* JADX WARN: Code duplicated, block: B:231:0x035b  */
    /* JADX WARN: Code duplicated, block: B:232:0x035e  */
    /* JADX WARN: Code duplicated, block: B:233:0x0360  */
    /* JADX WARN: Code duplicated, block: B:235:0x0363  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b1  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzv m29312zyhKqkFVOX(zzet zzetVar, String str, String str2, zzq zzqVar) throws zzat {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        int i9;
        int i10;
        int i11;
        boolean zM35114lCixm;
        int iM35112fZsNJMl;
        int i12;
        boolean z2;
        int iM35112fZsNJMl2;
        int iM35112fZsNJMl3;
        int i13;
        int i14;
        int i15;
        int i16;
        int iM35117ixm;
        int iM35112fZsNJMl4;
        int i17;
        zzes zzesVar = new zzes();
        zzesVar.m35119zyhKqkFVOX(zzetVar);
        int iM35117ixm2 = zzesVar.m35117ixm();
        int iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(3);
        if (iM35112fZsNJMl5 > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(iM35112fZsNJMl5).length() + 30);
            sb.append("Unsupported AC-4 DSI version: ");
            sb.append(iM35112fZsNJMl5);
            throw zzat.m30125ixm(sb.toString());
        }
        int iM35112fZsNJMl6 = zzesVar.m35112fZsNJMl(7);
        int i18 = true != zzesVar.m35114lCixm() ? 44100 : 48000;
        zzesVar.m35118puWeUzyhK(4);
        int iM35112fZsNJMl7 = zzesVar.m35112fZsNJMl(9);
        if (iM35112fZsNJMl6 > 1) {
            if (iM35112fZsNJMl5 == 0) {
                throw zzat.m30125ixm("Invalid AC-4 DSI version: 0");
            }
            if (zzesVar.m35114lCixm()) {
                zzesVar.m35118puWeUzyhK(16);
                if (zzesVar.m35114lCixm()) {
                    zzesVar.m35118puWeUzyhK(128);
                }
            }
        }
        if (iM35112fZsNJMl5 == 1) {
            if (!m29314qkFVOXoBRSAaY(zzesVar)) {
                throw zzat.m30125ixm("Invalid AC-4 DSI bitrate.");
            }
            zzesVar.m35116qkFVOXoB();
        }
        zzaez zzaezVar = new zzaez(null);
        int i19 = 0;
        while (true) {
            if (i19 < iM35112fZsNJMl7) {
                if (iM35112fZsNJMl5 == 0) {
                    zM35114lCixm = zzesVar.m35114lCixm();
                    iM35112fZsNJMl = 0;
                    i12 = 0;
                    z2 = false;
                    iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(5);
                    iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(5);
                } else {
                    int iM35112fZsNJMl8 = zzesVar.m35112fZsNJMl(8);
                    iM35112fZsNJMl = zzesVar.m35112fZsNJMl(8);
                    if (iM35112fZsNJMl == 255) {
                        iM35112fZsNJMl = zzesVar.m35112fZsNJMl(16) + 255;
                    }
                    if (iM35112fZsNJMl8 > 2) {
                        zzesVar.m35118puWeUzyhK(iM35112fZsNJMl * 8);
                        i19++;
                    } else {
                        int iM35117ixm3 = (iM35117ixm2 - zzesVar.m35117ixm()) / 8;
                        iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(5);
                        iM35112fZsNJMl3 = iM35112fZsNJMl8;
                        z2 = iM35112fZsNJMl2 == 31;
                        i12 = iM35117ixm3;
                        zM35114lCixm = false;
                    }
                }
                zzaezVar.f26616jtfZsNJMlC = iM35112fZsNJMl3;
                if (zM35114lCixm || z2 || iM35112fZsNJMl2 != 6) {
                    zzaezVar.f26617qkFVOXoBRSAaY = zzesVar.m35112fZsNJMl(3);
                    if (zzesVar.m35114lCixm()) {
                        zzesVar.m35118puWeUzyhK(5);
                    }
                    zzesVar.m35118puWeUzyhK(2);
                    if (iM35112fZsNJMl5 == 1) {
                        if (iM35112fZsNJMl3 != 1) {
                            if (iM35112fZsNJMl3 == 2) {
                                iM35112fZsNJMl3 = 2;
                                zzesVar.m35118puWeUzyhK(2);
                            }
                            if (iM35112fZsNJMl3 <= 0) {
                                i2 = 5;
                            } else {
                                if (!zzesVar.m35114lCixm() && !m29314qkFVOXoBRSAaY(zzesVar)) {
                                    throw zzat.m30125ixm("Can't parse bitrate DSI.");
                                }
                                if (zzesVar.m35114lCixm()) {
                                    zzesVar.m35116qkFVOXoB();
                                    zzesVar.m35115RSAaYbLdHgwGP(zzesVar.m35112fZsNJMl(16));
                                    i2 = 5;
                                    iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(5);
                                    for (i17 = 0; i17 < iM35112fZsNJMl4; i17++) {
                                        zzesVar.m35118puWeUzyhK(3);
                                        zzesVar.m35118puWeUzyhK(8);
                                    }
                                } else {
                                    i2 = 5;
                                }
                            }
                            i = 8;
                            zzesVar.m35116qkFVOXoB();
                            if (iM35112fZsNJMl5 == 1) {
                                iM35117ixm = ((i13 - zzesVar.m35117ixm()) / 8) - i12;
                                if (iM35112fZsNJMl < iM35117ixm) {
                                    throw zzat.m30125ixm("pres_bytes is smaller than presentation bytes read.");
                                }
                                zzesVar.m35115RSAaYbLdHgwGP(iM35112fZsNJMl - iM35117ixm);
                            }
                            if (zzaezVar.f26615zyhKqkFVOX) {
                                i4 = -1;
                                if (zzaezVar.f26612EcrQTnpuWeUzy == -1) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(i19).length() + 45);
                                    sb2.append("Can't determine channel mode of presentation ");
                                    sb2.append(i19);
                                    throw zzat.m30125ixm(sb2.toString());
                                }
                            }
                            if (zzaezVar.f26615zyhKqkFVOX) {
                                i8 = zzaezVar.f26612EcrQTnpuWeUzy;
                                z = zzaezVar.f26613RSAaYb;
                                i9 = zzaezVar.f26618oBRSAaY;
                                switch (i8) {
                                    case 0:
                                        i10 = 11;
                                        i11 = 1;
                                        break;
                                    case 1:
                                        i10 = 11;
                                        i11 = 2;
                                        break;
                                    case 2:
                                        i10 = 11;
                                        i11 = 3;
                                        break;
                                    case 3:
                                        i11 = i2;
                                        i10 = 11;
                                        break;
                                    case 4:
                                        i10 = 11;
                                        i11 = 6;
                                        break;
                                    case 5:
                                    case 7:
                                    case 9:
                                        i11 = i3;
                                        i10 = 11;
                                        break;
                                    case 6:
                                    case 8:
                                    case 10:
                                        i11 = i;
                                        i10 = 11;
                                        break;
                                    case 11:
                                        i10 = 11;
                                        i11 = 11;
                                        break;
                                    case 12:
                                        i11 = 12;
                                        i10 = 11;
                                        break;
                                    case 13:
                                        i11 = 13;
                                        i10 = 11;
                                        break;
                                    case 14:
                                        i10 = 11;
                                        i11 = 14;
                                        break;
                                    case 15:
                                        i10 = 11;
                                        i11 = 24;
                                        break;
                                    default:
                                        i11 = i4;
                                        i10 = 11;
                                        break;
                                }
                                if (i8 != i10 || i8 == 12 || i8 == 13 || i8 == 14) {
                                    if (!z) {
                                        i11 -= 2;
                                    }
                                    i7 = i11;
                                    if (i9 == 0) {
                                        i7 -= 4;
                                    } else if (i9 == 1) {
                                        i7 -= 2;
                                    }
                                } else {
                                    i7 = i11;
                                }
                            } else {
                                i5 = zzaezVar.f26614ixm;
                                if (i5 > 0) {
                                    i7 = i5 + 1;
                                    if (zzaezVar.f26617qkFVOXoBRSAaY == 4 && i7 == 17) {
                                        i7 = 21;
                                    }
                                } else {
                                    i6 = zzaezVar.f26617qkFVOXoBRSAaY;
                                    if (i6 == 0) {
                                        i7 = 2;
                                    } else if (i6 != 1) {
                                        i7 = 6;
                                    } else if (i6 != 2) {
                                        i7 = i;
                                    } else if (i6 != 3) {
                                        i7 = 10;
                                    } else if (i6 != 4) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(i6).length() + 33);
                                        sb3.append("AC-4 level ");
                                        sb3.append(i6);
                                        sb3.append(" has not been defined.");
                                        zzeg.m34738ixm("Ac4Util", sb3.toString());
                                        i7 = 2;
                                    } else {
                                        i7 = 12;
                                    }
                                }
                            }
                            if (i7 > 0) {
                                throw zzat.m30125ixm("Cannot determine channel count of presentation.");
                            }
                            Object[] objArr = {Integer.valueOf(iM35112fZsNJMl6), Integer.valueOf(zzaezVar.f26616jtfZsNJMlC), Integer.valueOf(zzaezVar.f26617qkFVOXoBRSAaY)};
                            String str3 = zzfl.f39469zyhKqkFVOX;
                            String str4 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                            zzt zztVar = new zzt();
                            zztVar.m40843VOXoBRSAa(str);
                            zztVar.m40864xm("audio/ac4");
                            zztVar.m40884qkFVOXoBRSAaY(i7);
                            zztVar.m40871puWeUzyhK(i18);
                            zztVar.m40861HgwGPDjtf(zzqVar);
                            zztVar.m40837Cixm(str2);
                            zztVar.m40898jtfZsNJMl(str4);
                            return zztVar.m40858RSAaYbLdHgwGP();
                        }
                        zzesVar.m35118puWeUzyhK(2);
                    }
                    zzesVar.m35118puWeUzyhK(5);
                    zzesVar.m35118puWeUzyhK(10);
                    if (iM35112fZsNJMl5 == 1) {
                        if (iM35112fZsNJMl3 > 0) {
                            zzaezVar.f26615zyhKqkFVOX = zzesVar.m35114lCixm();
                        }
                        if (zzaezVar.f26615zyhKqkFVOX) {
                            if (iM35112fZsNJMl3 != 1) {
                                i14 = 2;
                                if (iM35112fZsNJMl3 == 2) {
                                    i16 = 2;
                                } else {
                                    i13 = iM35117ixm2;
                                    i16 = iM35112fZsNJMl3;
                                }
                                zzesVar.m35118puWeUzyhK(24);
                                i15 = 1;
                            } else {
                                i16 = 1;
                            }
                            i13 = iM35117ixm2;
                            int iM35112fZsNJMl9 = zzesVar.m35112fZsNJMl(5);
                            if (iM35112fZsNJMl9 >= 0 && iM35112fZsNJMl9 <= 15) {
                                zzaezVar.f26612EcrQTnpuWeUzy = iM35112fZsNJMl9;
                            }
                            if (iM35112fZsNJMl9 < 11 || iM35112fZsNJMl9 > 14) {
                                i14 = 2;
                            } else {
                                zzaezVar.f26613RSAaYb = zzesVar.m35114lCixm();
                                i14 = 2;
                                zzaezVar.f26618oBRSAaY = zzesVar.m35112fZsNJMl(2);
                            }
                            zzesVar.m35118puWeUzyhK(24);
                            i15 = 1;
                        } else {
                            i13 = iM35117ixm2;
                            i14 = 2;
                            i15 = 1;
                            i16 = iM35112fZsNJMl3;
                        }
                        if (iM35112fZsNJMl3 == i15 || iM35112fZsNJMl3 == i14) {
                            if (zzesVar.m35114lCixm() && zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(i14);
                            }
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35123qkFVOXoBRSAaY();
                                int i20 = 8;
                                int iM35112fZsNJMl10 = zzesVar.m35112fZsNJMl(8);
                                int i21 = 0;
                                while (i21 < iM35112fZsNJMl10) {
                                    zzesVar.m35118puWeUzyhK(i20);
                                    i21++;
                                    i20 = 8;
                                }
                            }
                        }
                        iM35112fZsNJMl3 = i16;
                    } else {
                        i13 = iM35117ixm2;
                    }
                    if (!zM35114lCixm && !z2) {
                        zzesVar.m35123qkFVOXoBRSAaY();
                        if (iM35112fZsNJMl2 == 0 || iM35112fZsNJMl2 == 1 || iM35112fZsNJMl2 == 2) {
                            if (iM35112fZsNJMl3 == 0) {
                                for (int i22 = 0; i22 < 2; i22++) {
                                    m29310RSAaYb(zzesVar, zzaezVar);
                                }
                                iM35112fZsNJMl3 = 0;
                            } else {
                                for (int i23 = 0; i23 < 2; i23++) {
                                    m29315oBRSAaY(zzesVar, zzaezVar);
                                }
                            }
                        } else if (iM35112fZsNJMl2 == 3 || iM35112fZsNJMl2 == 4) {
                            if (iM35112fZsNJMl3 == 0) {
                                for (int i24 = 0; i24 < 3; i24++) {
                                    m29310RSAaYb(zzesVar, zzaezVar);
                                }
                                iM35112fZsNJMl3 = 0;
                            } else {
                                for (int i25 = 0; i25 < 3; i25++) {
                                    m29315oBRSAaY(zzesVar, zzaezVar);
                                }
                            }
                        } else if (iM35112fZsNJMl2 != 5) {
                            int iM35112fZsNJMl11 = zzesVar.m35112fZsNJMl(7);
                            for (int i26 = 0; i26 < iM35112fZsNJMl11; i26++) {
                                zzesVar.m35118puWeUzyhK(8);
                            }
                        } else if (iM35112fZsNJMl3 == 0) {
                            m29310RSAaYb(zzesVar, zzaezVar);
                            iM35112fZsNJMl3 = 0;
                        } else {
                            int iM35112fZsNJMl12 = zzesVar.m35112fZsNJMl(3);
                            for (int i27 = 0; i27 < iM35112fZsNJMl12 + 2; i27++) {
                                m29315oBRSAaY(zzesVar, zzaezVar);
                            }
                        }
                    } else if (iM35112fZsNJMl3 == 0) {
                        m29310RSAaYb(zzesVar, zzaezVar);
                        iM35112fZsNJMl3 = 0;
                    } else {
                        m29315oBRSAaY(zzesVar, zzaezVar);
                    }
                    zzesVar.m35123qkFVOXoBRSAaY();
                    if (!zzesVar.m35114lCixm()) {
                        i3 = 7;
                    }
                    if (iM35112fZsNJMl3 <= 0) {
                        i2 = 5;
                    } else {
                        if (!zzesVar.m35114lCixm()) {
                        }
                        if (zzesVar.m35114lCixm()) {
                            zzesVar.m35116qkFVOXoB();
                            zzesVar.m35115RSAaYbLdHgwGP(zzesVar.m35112fZsNJMl(16));
                            i2 = 5;
                            iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(5);
                            while (i17 < iM35112fZsNJMl4) {
                                zzesVar.m35118puWeUzyhK(3);
                                zzesVar.m35118puWeUzyhK(8);
                            }
                        } else {
                            i2 = 5;
                        }
                    }
                    i = 8;
                    zzesVar.m35116qkFVOXoB();
                    if (iM35112fZsNJMl5 == 1) {
                        iM35117ixm = ((i13 - zzesVar.m35117ixm()) / 8) - i12;
                        if (iM35112fZsNJMl < iM35117ixm) {
                            throw zzat.m30125ixm("pres_bytes is smaller than presentation bytes read.");
                        }
                        zzesVar.m35115RSAaYbLdHgwGP(iM35112fZsNJMl - iM35117ixm);
                    }
                    if (zzaezVar.f26615zyhKqkFVOX) {
                        i4 = -1;
                        if (zzaezVar.f26612EcrQTnpuWeUzy == -1) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(i19).length() + 45);
                            sb4.append("Can't determine channel mode of presentation ");
                            sb4.append(i19);
                            throw zzat.m30125ixm(sb4.toString());
                        }
                    }
                    if (zzaezVar.f26615zyhKqkFVOX) {
                        i8 = zzaezVar.f26612EcrQTnpuWeUzy;
                        z = zzaezVar.f26613RSAaYb;
                        i9 = zzaezVar.f26618oBRSAaY;
                        switch (i8) {
                            case 0:
                                i10 = 11;
                                i11 = 1;
                                break;
                            case 1:
                                i10 = 11;
                                i11 = 2;
                                break;
                            case 2:
                                i10 = 11;
                                i11 = 3;
                                break;
                            case 3:
                                i11 = i2;
                                i10 = 11;
                                break;
                            case 4:
                                i10 = 11;
                                i11 = 6;
                                break;
                            case 5:
                            case 7:
                            case 9:
                                i11 = i3;
                                i10 = 11;
                                break;
                            case 6:
                            case 8:
                            case 10:
                                i11 = i;
                                i10 = 11;
                                break;
                            case 11:
                                i10 = 11;
                                i11 = 11;
                                break;
                            case 12:
                                i11 = 12;
                                i10 = 11;
                                break;
                            case 13:
                                i11 = 13;
                                i10 = 11;
                                break;
                            case 14:
                                i10 = 11;
                                i11 = 14;
                                break;
                            case 15:
                                i10 = 11;
                                i11 = 24;
                                break;
                            default:
                                i11 = i4;
                                i10 = 11;
                                break;
                        }
                        if (i8 != i10) {
                            if (!z) {
                                i11 -= 2;
                            }
                            i7 = i11;
                            if (i9 == 0) {
                                i7 -= 4;
                            } else if (i9 == 1) {
                                i7 -= 2;
                            }
                        } else {
                            if (!z) {
                                i11 -= 2;
                            }
                            i7 = i11;
                            if (i9 == 0) {
                                i7 -= 4;
                            } else if (i9 == 1) {
                                i7 -= 2;
                            }
                        }
                    } else {
                        i5 = zzaezVar.f26614ixm;
                        if (i5 > 0) {
                            i7 = i5 + 1;
                            if (zzaezVar.f26617qkFVOXoBRSAaY == 4) {
                                i7 = 21;
                            }
                        } else {
                            i6 = zzaezVar.f26617qkFVOXoBRSAaY;
                            if (i6 == 0) {
                                i7 = 2;
                            } else if (i6 != 1) {
                                i7 = 6;
                            } else if (i6 != 2) {
                                i7 = i;
                            } else if (i6 != 3) {
                                i7 = 10;
                            } else if (i6 != 4) {
                                StringBuilder sb5 = new StringBuilder(String.valueOf(i6).length() + 33);
                                sb5.append("AC-4 level ");
                                sb5.append(i6);
                                sb5.append(" has not been defined.");
                                zzeg.m34738ixm("Ac4Util", sb5.toString());
                                i7 = 2;
                            } else {
                                i7 = 12;
                            }
                        }
                    }
                    if (i7 > 0) {
                        throw zzat.m30125ixm("Cannot determine channel count of presentation.");
                    }
                    Object[] objArr2 = {Integer.valueOf(iM35112fZsNJMl6), Integer.valueOf(zzaezVar.f26616jtfZsNJMlC), Integer.valueOf(zzaezVar.f26617qkFVOXoBRSAaY)};
                    String str5 = zzfl.f39469zyhKqkFVOX;
                    String str6 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr2);
                    zzt zztVar2 = new zzt();
                    zztVar2.m40843VOXoBRSAa(str);
                    zztVar2.m40864xm("audio/ac4");
                    zztVar2.m40884qkFVOXoBRSAaY(i7);
                    zztVar2.m40871puWeUzyhK(i18);
                    zztVar2.m40861HgwGPDjtf(zzqVar);
                    zztVar2.m40837Cixm(str2);
                    zztVar2.m40898jtfZsNJMl(str6);
                    return zztVar2.m40858RSAaYbLdHgwGP();
                }
                i13 = iM35117ixm2;
                i3 = 7;
                int iM35112fZsNJMl13 = zzesVar.m35112fZsNJMl(7);
                for (int i28 = 0; i28 < iM35112fZsNJMl13; i28++) {
                    zzesVar.m35118puWeUzyhK(15);
                }
                if (iM35112fZsNJMl3 <= 0) {
                    i2 = 5;
                } else {
                    if (!zzesVar.m35114lCixm()) {
                    }
                    if (zzesVar.m35114lCixm()) {
                        zzesVar.m35116qkFVOXoB();
                        zzesVar.m35115RSAaYbLdHgwGP(zzesVar.m35112fZsNJMl(16));
                        i2 = 5;
                        iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(5);
                        while (i17 < iM35112fZsNJMl4) {
                            zzesVar.m35118puWeUzyhK(3);
                            zzesVar.m35118puWeUzyhK(8);
                        }
                    } else {
                        i2 = 5;
                    }
                }
                i = 8;
                zzesVar.m35116qkFVOXoB();
                if (iM35112fZsNJMl5 == 1) {
                    iM35117ixm = ((i13 - zzesVar.m35117ixm()) / 8) - i12;
                    if (iM35112fZsNJMl < iM35117ixm) {
                        throw zzat.m30125ixm("pres_bytes is smaller than presentation bytes read.");
                    }
                    zzesVar.m35115RSAaYbLdHgwGP(iM35112fZsNJMl - iM35117ixm);
                }
                if (zzaezVar.f26615zyhKqkFVOX) {
                    i4 = -1;
                    if (zzaezVar.f26612EcrQTnpuWeUzy == -1) {
                        StringBuilder sb6 = new StringBuilder(String.valueOf(i19).length() + 45);
                        sb6.append("Can't determine channel mode of presentation ");
                        sb6.append(i19);
                        throw zzat.m30125ixm(sb6.toString());
                    }
                }
                if (zzaezVar.f26615zyhKqkFVOX) {
                    i8 = zzaezVar.f26612EcrQTnpuWeUzy;
                    z = zzaezVar.f26613RSAaYb;
                    i9 = zzaezVar.f26618oBRSAaY;
                    switch (i8) {
                        case 0:
                            i10 = 11;
                            i11 = 1;
                            break;
                        case 1:
                            i10 = 11;
                            i11 = 2;
                            break;
                        case 2:
                            i10 = 11;
                            i11 = 3;
                            break;
                        case 3:
                            i11 = i2;
                            i10 = 11;
                            break;
                        case 4:
                            i10 = 11;
                            i11 = 6;
                            break;
                        case 5:
                        case 7:
                        case 9:
                            i11 = i3;
                            i10 = 11;
                            break;
                        case 6:
                        case 8:
                        case 10:
                            i11 = i;
                            i10 = 11;
                            break;
                        case 11:
                            i10 = 11;
                            i11 = 11;
                            break;
                        case 12:
                            i11 = 12;
                            i10 = 11;
                            break;
                        case 13:
                            i11 = 13;
                            i10 = 11;
                            break;
                        case 14:
                            i10 = 11;
                            i11 = 14;
                            break;
                        case 15:
                            i10 = 11;
                            i11 = 24;
                            break;
                        default:
                            i11 = i4;
                            i10 = 11;
                            break;
                    }
                    if (i8 != i10) {
                        if (!z) {
                            i11 -= 2;
                        }
                        i7 = i11;
                        if (i9 == 0) {
                            i7 -= 4;
                        } else if (i9 == 1) {
                            i7 -= 2;
                        }
                    } else {
                        if (!z) {
                            i11 -= 2;
                        }
                        i7 = i11;
                        if (i9 == 0) {
                            i7 -= 4;
                        } else if (i9 == 1) {
                            i7 -= 2;
                        }
                    }
                } else {
                    i5 = zzaezVar.f26614ixm;
                    if (i5 > 0) {
                        i7 = i5 + 1;
                        if (zzaezVar.f26617qkFVOXoBRSAaY == 4) {
                            i7 = 21;
                        }
                    } else {
                        i6 = zzaezVar.f26617qkFVOXoBRSAaY;
                        if (i6 == 0) {
                            i7 = 2;
                        } else if (i6 != 1) {
                            i7 = 6;
                        } else if (i6 != 2) {
                            i7 = i;
                        } else if (i6 != 3) {
                            i7 = 10;
                        } else if (i6 != 4) {
                            StringBuilder sb7 = new StringBuilder(String.valueOf(i6).length() + 33);
                            sb7.append("AC-4 level ");
                            sb7.append(i6);
                            sb7.append(" has not been defined.");
                            zzeg.m34738ixm("Ac4Util", sb7.toString());
                            i7 = 2;
                        } else {
                            i7 = 12;
                        }
                    }
                }
                if (i7 > 0) {
                    throw zzat.m30125ixm("Cannot determine channel count of presentation.");
                }
                Object[] objArr3 = {Integer.valueOf(iM35112fZsNJMl6), Integer.valueOf(zzaezVar.f26616jtfZsNJMlC), Integer.valueOf(zzaezVar.f26617qkFVOXoBRSAaY)};
                String str7 = zzfl.f39469zyhKqkFVOX;
                String str8 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr3);
                zzt zztVar3 = new zzt();
                zztVar3.m40843VOXoBRSAa(str);
                zztVar3.m40864xm("audio/ac4");
                zztVar3.m40884qkFVOXoBRSAaY(i7);
                zztVar3.m40871puWeUzyhK(i18);
                zztVar3.m40861HgwGPDjtf(zzqVar);
                zztVar3.m40837Cixm(str2);
                zztVar3.m40898jtfZsNJMl(str8);
                return zztVar3.m40858RSAaYbLdHgwGP();
            }
            i = 8;
            i2 = 5;
            i3 = 7;
            i4 = -1;
            if (zzaezVar.f26615zyhKqkFVOX) {
                i8 = zzaezVar.f26612EcrQTnpuWeUzy;
                z = zzaezVar.f26613RSAaYb;
                i9 = zzaezVar.f26618oBRSAaY;
                switch (i8) {
                    case 0:
                        i10 = 11;
                        i11 = 1;
                        break;
                    case 1:
                        i10 = 11;
                        i11 = 2;
                        break;
                    case 2:
                        i10 = 11;
                        i11 = 3;
                        break;
                    case 3:
                        i11 = i2;
                        i10 = 11;
                        break;
                    case 4:
                        i10 = 11;
                        i11 = 6;
                        break;
                    case 5:
                    case 7:
                    case 9:
                        i11 = i3;
                        i10 = 11;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        i11 = i;
                        i10 = 11;
                        break;
                    case 11:
                        i10 = 11;
                        i11 = 11;
                        break;
                    case 12:
                        i11 = 12;
                        i10 = 11;
                        break;
                    case 13:
                        i11 = 13;
                        i10 = 11;
                        break;
                    case 14:
                        i10 = 11;
                        i11 = 14;
                        break;
                    case 15:
                        i10 = 11;
                        i11 = 24;
                        break;
                    default:
                        i11 = i4;
                        i10 = 11;
                        break;
                }
                if (i8 != i10) {
                    if (!z) {
                        i11 -= 2;
                    }
                    i7 = i11;
                    if (i9 == 0) {
                        i7 -= 4;
                    } else if (i9 == 1) {
                        i7 -= 2;
                    }
                } else {
                    if (!z) {
                        i11 -= 2;
                    }
                    i7 = i11;
                    if (i9 == 0) {
                        i7 -= 4;
                    } else if (i9 == 1) {
                        i7 -= 2;
                    }
                }
            } else {
                i5 = zzaezVar.f26614ixm;
                if (i5 > 0) {
                    i7 = i5 + 1;
                    if (zzaezVar.f26617qkFVOXoBRSAaY == 4) {
                        i7 = 21;
                    }
                } else {
                    i6 = zzaezVar.f26617qkFVOXoBRSAaY;
                    if (i6 == 0) {
                        i7 = 2;
                    } else if (i6 != 1) {
                        i7 = 6;
                    } else if (i6 != 2) {
                        i7 = i;
                    } else if (i6 != 3) {
                        i7 = 10;
                    } else if (i6 != 4) {
                        StringBuilder sb8 = new StringBuilder(String.valueOf(i6).length() + 33);
                        sb8.append("AC-4 level ");
                        sb8.append(i6);
                        sb8.append(" has not been defined.");
                        zzeg.m34738ixm("Ac4Util", sb8.toString());
                        i7 = 2;
                    } else {
                        i7 = 12;
                    }
                }
            }
            if (i7 > 0) {
                throw zzat.m30125ixm("Cannot determine channel count of presentation.");
            }
            Object[] objArr4 = {Integer.valueOf(iM35112fZsNJMl6), Integer.valueOf(zzaezVar.f26616jtfZsNJMlC), Integer.valueOf(zzaezVar.f26617qkFVOXoBRSAaY)};
            String str9 = zzfl.f39469zyhKqkFVOX;
            String str10 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr4);
            zzt zztVar4 = new zzt();
            zztVar4.m40843VOXoBRSAa(str);
            zztVar4.m40864xm("audio/ac4");
            zztVar4.m40884qkFVOXoBRSAaY(i7);
            zztVar4.m40871puWeUzyhK(i18);
            zztVar4.m40861HgwGPDjtf(zzqVar);
            zztVar4.m40837Cixm(str2);
            zztVar4.m40898jtfZsNJMl(str10);
            return zztVar4.m40858RSAaYbLdHgwGP();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m29313jtfZsNJMlC(zzes zzesVar) throws zzat {
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(6);
        if (iM35112fZsNJMl < 2 || iM35112fZsNJMl > 42) {
            throw zzat.m30125ixm(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iM35112fZsNJMl)));
        }
        zzesVar.m35118puWeUzyhK(iM35112fZsNJMl * 8);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m29314qkFVOXoBRSAaY(zzes zzesVar) {
        if (zzesVar.m35117ixm() < 66) {
            return false;
        }
        zzesVar.m35118puWeUzyhK(66);
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m29315oBRSAaY(zzes zzesVar, zzaez zzaezVar) throws zzat {
        zzesVar.m35118puWeUzyhK(2);
        boolean zM35114lCixm = zzesVar.m35114lCixm();
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(8);
        for (int i = 0; i < iM35112fZsNJMl; i++) {
            zzesVar.m35118puWeUzyhK(2);
            if (zzesVar.m35114lCixm()) {
                zzesVar.m35118puWeUzyhK(5);
            }
            if (zM35114lCixm) {
                zzesVar.m35118puWeUzyhK(24);
            } else {
                if (zzesVar.m35114lCixm()) {
                    if (!zzesVar.m35114lCixm()) {
                        zzesVar.m35118puWeUzyhK(4);
                    }
                    zzaezVar.f26614ixm = zzesVar.m35112fZsNJMl(6) + 1;
                }
                zzesVar.m35118puWeUzyhK(4);
            }
        }
        if (zzesVar.m35114lCixm()) {
            zzesVar.m35118puWeUzyhK(3);
            if (zzesVar.m35114lCixm()) {
                m29313jtfZsNJMlC(zzesVar);
            }
        }
    }
}
