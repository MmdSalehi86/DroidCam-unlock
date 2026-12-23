package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajn {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzajk f27029zyhKqkFVOX = new zzajk() { // from class: com.google.android.gms.internal.ads.zzajl
    };

    /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m29518EcrQTnpuWeUzy(zzet zzetVar, int i, int i2, boolean z) {
        boolean z2;
        int iM35184Cixm;
        long jM35184Cixm;
        int iM35161YbLdHgwGPDjtfZsN;
        int i3;
        int iM35140lCixm = zzetVar.m35140lCixm();
        while (true) {
            try {
                z2 = true;
                z2 = true;
                int i4 = 1;
                int i5 = 1;
                if (zzetVar.m35173LdHgwGPDjtfZsNJM() >= i2) {
                    if (i >= 3) {
                        iM35184Cixm = zzetVar.m35138EcrQTnpuWeUzy();
                        jM35184Cixm = zzetVar.m35185tfZsNJMlCixm();
                        iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
                    } else {
                        iM35184Cixm = zzetVar.m35184Cixm();
                        jM35184Cixm = zzetVar.m35184Cixm();
                        iM35161YbLdHgwGPDjtfZsN = 0;
                    }
                    if (iM35184Cixm != 0 || jM35184Cixm != 0 || iM35161YbLdHgwGPDjtfZsN != 0) {
                        if (i != 4 || z) {
                            if (i == 4) {
                                if ((iM35161YbLdHgwGPDjtfZsN & 64) != 0) {
                                    i4 = 0;
                                }
                                int i6 = i4;
                                i5 = iM35161YbLdHgwGPDjtfZsN & 1;
                                i3 = i6;
                            } else if (i == 3) {
                                if ((iM35161YbLdHgwGPDjtfZsN & 32) != 0) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if ((iM35161YbLdHgwGPDjtfZsN & 128) != 0) {
                                    i5 = 0;
                                }
                            } else {
                                i3 = 0;
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                i3 += 4;
                            }
                            if (jM35184Cixm >= i3 && zzetVar.m35173LdHgwGPDjtfZsNJM() >= jM35184Cixm) {
                                zzetVar.m35152XoBRSAaYbLdHgw((int) jM35184Cixm);
                            }
                        } else if ((8421504 & jM35184Cixm) == 0) {
                            long j = ((jM35184Cixm >> 16) & 255) << 14;
                            jM35184Cixm = ((jM35184Cixm >> 24) << 21) | j | (jM35184Cixm & 255) | (((jM35184Cixm >> 8) & 255) << 7);
                            if (i == 4) {
                                if ((iM35161YbLdHgwGPDjtfZsN & 64) != 0) {
                                    i4 = 0;
                                }
                                int i7 = i4;
                                i5 = iM35161YbLdHgwGPDjtfZsN & 1;
                                i3 = i7;
                            } else if (i == 3) {
                                if ((iM35161YbLdHgwGPDjtfZsN & 32) != 0) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if ((iM35161YbLdHgwGPDjtfZsN & 128) != 0) {
                                    i5 = 0;
                                }
                            } else {
                                i3 = 0;
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                i3 += 4;
                            }
                            if (jM35184Cixm >= i3) {
                                zzetVar.m35152XoBRSAaYbLdHgw((int) jM35184Cixm);
                            }
                        }
                        z2 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th) {
                zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                throw th;
            }
        }
        zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
        return z2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static String m29519DjtfZs(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzgwm m29520RSAaYb(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return zzgwm.m37563zyhKqkFVOX("");
        }
        zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
        zzgwj zzgwjVar = new zzgwj();
        int iM29524puWeUzyhK = m29524puWeUzyhK(bArr, i2, i);
        while (i2 < iM29524puWeUzyhK) {
            zzgwjVar.m37550qkFVOXoBRSAaY(new String(bArr, i2, iM29524puWeUzyhK - i2, m29527jtfZsNJMlC(i)));
            i2 = m29521fZsNJMl(i) + iM29524puWeUzyhK;
            iM29524puWeUzyhK = m29524puWeUzyhK(bArr, i2, i);
        }
        zzgwm zzgwmVarM37547fZsNJMl = zzgwjVar.m37547fZsNJMl();
        return zzgwmVarM37547fZsNJMl.isEmpty() ? zzgwm.m37563zyhKqkFVOX("") : zzgwmVarM37547fZsNJMl;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m29521fZsNJMl(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m29522lCixm(byte[] bArr, int i) {
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return length;
            }
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0278  */
    /* JADX WARN: Code duplicated, block: B:148:0x027c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0283  */
    /* JADX WARN: Code duplicated, block: B:153:0x0287  */
    /* JADX WARN: Code duplicated, block: B:155:0x028d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x02a7 A[Catch: all -> 0x013e, Exception -> 0x0262, OutOfMemoryError -> 0x0267, TRY_LEAVE, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:200:0x03a6, B:203:0x03b7, B:204:0x03bf, B:206:0x03c5, B:208:0x03cc, B:210:0x03d1, B:218:0x03f7, B:222:0x0422, B:224:0x042d, B:225:0x0462, B:226:0x046f, B:228:0x0475, B:230:0x047c, B:231:0x0480, B:235:0x0496, B:243:0x04a9, B:245:0x04d3, B:246:0x04e2, B:247:0x04ed), top: B:260:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:170:0x02cf A[Catch: all -> 0x013e, Exception -> 0x02c9, OutOfMemoryError -> 0x02cc, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:200:0x03a6, B:203:0x03b7, B:204:0x03bf, B:206:0x03c5, B:208:0x03cc, B:210:0x03d1, B:218:0x03f7, B:222:0x0422, B:224:0x042d, B:225:0x0462, B:226:0x046f, B:228:0x0475, B:230:0x047c, B:231:0x0480, B:235:0x0496, B:243:0x04a9, B:245:0x04d3, B:246:0x04e2, B:247:0x04ed), top: B:260:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:172:0x02e9 A[Catch: all -> 0x013e, Exception -> 0x02c9, OutOfMemoryError -> 0x02cc, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:200:0x03a6, B:203:0x03b7, B:204:0x03bf, B:206:0x03c5, B:208:0x03cc, B:210:0x03d1, B:218:0x03f7, B:222:0x0422, B:224:0x042d, B:225:0x0462, B:226:0x046f, B:228:0x0475, B:230:0x047c, B:231:0x0480, B:235:0x0496, B:243:0x04a9, B:245:0x04d3, B:246:0x04e2, B:247:0x04ed), top: B:260:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:173:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:178:0x031b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0362 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x0364  */
    /* JADX WARN: Code duplicated, block: B:212:0x03eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:236:0x049b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x049d  */
    /* JADX WARN: Code duplicated, block: B:254:0x050e  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzajo m29523ixm(int i, zzet zzetVar, boolean z, int i2, zzajk zzajkVar) {
        int iM35170puWeUzyhK;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        zzajo zzajoVar;
        int i5;
        zzajo zzajfVar;
        zzajo zzajrVar;
        zzajo zzajiVar;
        byte[] bArr;
        int iM29522lCixm;
        String strM37360zyhKqkFVOX;
        String strConcat;
        int iM35147zyhKq = zzetVar.m35147zyhKq();
        int iM35147zyhKq2 = zzetVar.m35147zyhKq();
        int iM35147zyhKq3 = zzetVar.m35147zyhKq();
        int i6 = 0;
        int iM35147zyhKq4 = i >= 3 ? zzetVar.m35147zyhKq() : 0;
        if (i == 4) {
            iM35170puWeUzyhK = zzetVar.m35170puWeUzyhK();
            if (!z) {
                iM35170puWeUzyhK = ((iM35170puWeUzyhK >> 24) << 21) | (iM35170puWeUzyhK & 255) | (((iM35170puWeUzyhK >> 8) & 255) << 7) | (((iM35170puWeUzyhK >> 16) & 255) << 14);
            }
        } else {
            iM35170puWeUzyhK = i == 3 ? zzetVar.m35170puWeUzyhK() : zzetVar.m35184Cixm();
        }
        int iM35161YbLdHgwGPDjtfZsN = i >= 3 ? zzetVar.m35161YbLdHgwGPDjtfZsN() : 0;
        if (iM35147zyhKq == 0 && iM35147zyhKq2 == 0 && iM35147zyhKq3 == 0 && iM35147zyhKq4 == 0 && iM35170puWeUzyhK == 0 && iM35161YbLdHgwGPDjtfZsN == 0) {
            zzetVar.m35156ZsNJMlCixm(zzetVar.m35183jtfZsNJMlC());
            return null;
        }
        int iM35140lCixm = zzetVar.m35140lCixm() + iM35170puWeUzyhK;
        String str = "Id3Decoder";
        if (iM35140lCixm > zzetVar.m35183jtfZsNJMlC()) {
            zzeg.m34738ixm("Id3Decoder", "Frame size exceeds remaining tag data");
            zzetVar.m35156ZsNJMlCixm(zzetVar.m35183jtfZsNJMlC());
            return null;
        }
        if (zzajkVar != null) {
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            return null;
        }
        if (i == 3) {
            int i7 = iM35161YbLdHgwGPDjtfZsN & 64;
            i3 = (iM35161YbLdHgwGPDjtfZsN & 128) != 0 ? 1 : 0;
            iM35147zyhKq = 0;
            z3 = i7 != 0;
            z2 = (iM35161YbLdHgwGPDjtfZsN & 32) != 0;
            i4 = i3;
        } else if (i == 4) {
            boolean z4 = (iM35161YbLdHgwGPDjtfZsN & 64) != 0;
            int i8 = (iM35161YbLdHgwGPDjtfZsN & 8) != 0 ? 1 : 0;
            z3 = (iM35161YbLdHgwGPDjtfZsN & 4) != 0;
            iM35147zyhKq = (iM35161YbLdHgwGPDjtfZsN & 2) != 0 ? 1 : 0;
            i4 = iM35161YbLdHgwGPDjtfZsN & 1;
            int i9 = i8;
            z2 = z4;
            i3 = i9;
        } else {
            i3 = 0;
            i4 = 0;
            z2 = false;
            z3 = false;
            iM35147zyhKq = 0;
        }
        if (i3 != 0 || z3) {
            zzeg.m34738ixm("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            return null;
        }
        if (z2) {
            zzetVar.m35152XoBRSAaYbLdHgw(1);
            iM35170puWeUzyhK--;
        }
        if (i4 != 0) {
            zzetVar.m35152XoBRSAaYbLdHgw(4);
            iM35170puWeUzyhK -= 4;
        }
        if (iM35147zyhKq != 0) {
            iM35170puWeUzyhK = m29529oBRSAaY(zzetVar, iM35170puWeUzyhK);
        }
        try {
            try {
                if (iM35147zyhKq == 84 && iM35147zyhKq2 == 88 && iM35147zyhKq3 == 88 && (i == 2 || iM35147zyhKq4 == 88)) {
                    if (iM35170puWeUzyhK <= 0) {
                        iM35147zyhKq = iM35147zyhKq;
                        str = "Id3Decoder";
                        zzajiVar = null;
                    } else {
                        int iM35147zyhKq5 = zzetVar.m35147zyhKq();
                        int i10 = iM35170puWeUzyhK - 1;
                        byte[] bArr2 = new byte[i10];
                        zzetVar.m35160OXoBRSAa(bArr2, 0, i10);
                        int iM29524puWeUzyhK = m29524puWeUzyhK(bArr2, 0, iM35147zyhKq5);
                        zzajiVar = new zzajt("TXXX", new String(bArr2, 0, iM29524puWeUzyhK, m29527jtfZsNJMlC(iM35147zyhKq5)), m29520RSAaYb(bArr2, iM35147zyhKq5, iM29524puWeUzyhK + m29521fZsNJMl(iM35147zyhKq5)));
                        str = "Id3Decoder";
                    }
                } else if (iM35147zyhKq == 84) {
                    String strM29528qkFVOXoBRSAaY = m29528qkFVOXoBRSAaY(i, 84, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                    if (iM35170puWeUzyhK <= 0) {
                        iM35147zyhKq = iM35147zyhKq;
                        str = "Id3Decoder";
                        zzajiVar = null;
                    } else {
                        int iM35147zyhKq6 = zzetVar.m35147zyhKq();
                        int i11 = iM35170puWeUzyhK - 1;
                        byte[] bArr3 = new byte[i11];
                        zzetVar.m35160OXoBRSAa(bArr3, 0, i11);
                        zzajiVar = new zzajt(strM29528qkFVOXoBRSAaY, null, m29520RSAaYb(bArr3, iM35147zyhKq6, 0));
                        str = "Id3Decoder";
                    }
                } else {
                    if (iM35147zyhKq == 87) {
                        if (iM35147zyhKq2 != 88 || iM35147zyhKq3 != 88 || (i != 2 && iM35147zyhKq4 != 88)) {
                            i5 = 87;
                        }
                        if (iM35170puWeUzyhK <= 0) {
                            iM35147zyhKq = iM35147zyhKq;
                            str = "Id3Decoder";
                            zzajiVar = null;
                        } else {
                            int iM35147zyhKq7 = zzetVar.m35147zyhKq();
                            int i12 = iM35170puWeUzyhK - 1;
                            byte[] bArr4 = new byte[i12];
                            zzetVar.m35160OXoBRSAa(bArr4, 0, i12);
                            int iM29524puWeUzyhK2 = m29524puWeUzyhK(bArr4, 0, iM35147zyhKq7);
                            String str2 = new String(bArr4, 0, iM29524puWeUzyhK2, m29527jtfZsNJMlC(iM35147zyhKq7));
                            int iM29521fZsNJMl = iM29524puWeUzyhK2 + m29521fZsNJMl(iM35147zyhKq7);
                            zzajiVar = new zzaju("WXXX", str2, m29519DjtfZs(bArr4, iM29521fZsNJMl, m29522lCixm(bArr4, iM29521fZsNJMl), StandardCharsets.ISO_8859_1));
                            str = "Id3Decoder";
                        }
                    } else {
                        i5 = iM35147zyhKq;
                    }
                    if (i5 == 87) {
                        String strM29528qkFVOXoBRSAaY2 = m29528qkFVOXoBRSAaY(i, 87, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                        byte[] bArr5 = new byte[iM35170puWeUzyhK];
                        zzetVar.m35160OXoBRSAa(bArr5, 0, iM35170puWeUzyhK);
                        zzajiVar = new zzaju(strM29528qkFVOXoBRSAaY2, null, new String(bArr5, 0, m29522lCixm(bArr5, 0), StandardCharsets.ISO_8859_1));
                    } else {
                        if (i5 == 80) {
                            if (iM35147zyhKq2 == 82 && iM35147zyhKq3 == 73 && iM35147zyhKq4 == 86) {
                                byte[] bArr6 = new byte[iM35170puWeUzyhK];
                                zzetVar.m35160OXoBRSAa(bArr6, 0, iM35170puWeUzyhK);
                                int iM29522lCixm2 = m29522lCixm(bArr6, 0);
                                zzajiVar = new zzajs(new String(bArr6, 0, iM29522lCixm2, StandardCharsets.ISO_8859_1), m29526YbLdHgwGPDjtfZsN(bArr6, iM29522lCixm2 + 1, iM35170puWeUzyhK));
                            } else {
                                i5 = 80;
                            }
                        }
                        try {
                            if (i5 != 71) {
                                try {
                                    if (i != 2) {
                                        if (i5 != 65 && iM35147zyhKq2 == 80 && iM35147zyhKq3 == 73 && iM35147zyhKq4 == 67) {
                                            int iM35147zyhKq8 = zzetVar.m35147zyhKq();
                                            Charset charsetM29527jtfZsNJMlC = m29527jtfZsNJMlC(iM35147zyhKq8);
                                            int i13 = iM35170puWeUzyhK - 1;
                                            bArr = new byte[i13];
                                            zzetVar.m35160OXoBRSAa(bArr, 0, i13);
                                            if (i == 2) {
                                                iM35147zyhKq = iM35147zyhKq;
                                                strConcat = "image/".concat(String.valueOf(zzgss.m37360zyhKqkFVOX(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                                if ("image/jpg".equals(strConcat)) {
                                                    strConcat = "image/jpeg";
                                                }
                                                iM29522lCixm = 2;
                                            } else {
                                                iM35147zyhKq = iM35147zyhKq;
                                                iM29522lCixm = m29522lCixm(bArr, 0);
                                                strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(new String(bArr, 0, iM29522lCixm, StandardCharsets.ISO_8859_1));
                                                if (strM37360zyhKqkFVOX.indexOf(47) == -1) {
                                                    strConcat = "image/".concat(strM37360zyhKqkFVOX);
                                                } else {
                                                    strConcat = strM37360zyhKqkFVOX;
                                                }
                                            }
                                            int i14 = bArr[iM29522lCixm + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                            int i15 = iM29522lCixm + 2;
                                            int iM29524puWeUzyhK3 = m29524puWeUzyhK(bArr, i15, iM35147zyhKq8);
                                            zzajfVar = new zzaje(strConcat, new String(bArr, i15, iM29524puWeUzyhK3 - i15, charsetM29527jtfZsNJMlC), i14, m29526YbLdHgwGPDjtfZsN(bArr, iM29524puWeUzyhK3 + m29521fZsNJMl(iM35147zyhKq8), i13));
                                        } else {
                                            iM35147zyhKq = iM35147zyhKq;
                                            if (i5 == 67) {
                                                if (i5 != 67) {
                                                    if (i5 != 67) {
                                                        if (i5 != 77) {
                                                        }
                                                        String strM29528qkFVOXoBRSAaY3 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                        byte[] bArr7 = new byte[iM35170puWeUzyhK];
                                                        zzetVar.m35160OXoBRSAa(bArr7, 0, iM35170puWeUzyhK);
                                                        zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY3, bArr7);
                                                    } else {
                                                        if (i5 != 77) {
                                                        }
                                                        String strM29528qkFVOXoBRSAaY4 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                        byte[] bArr8 = new byte[iM35170puWeUzyhK];
                                                        zzetVar.m35160OXoBRSAa(bArr8, 0, iM35170puWeUzyhK);
                                                        zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY4, bArr8);
                                                    }
                                                } else if (i5 != 67) {
                                                    if (i5 != 77) {
                                                    }
                                                    String strM29528qkFVOXoBRSAaY5 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                    byte[] bArr9 = new byte[iM35170puWeUzyhK];
                                                    zzetVar.m35160OXoBRSAa(bArr9, 0, iM35170puWeUzyhK);
                                                    zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY5, bArr9);
                                                } else {
                                                    if (i5 != 77) {
                                                    }
                                                    String strM29528qkFVOXoBRSAaY6 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                    byte[] bArr10 = new byte[iM35170puWeUzyhK];
                                                    zzetVar.m35160OXoBRSAa(bArr10, 0, iM35170puWeUzyhK);
                                                    zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY6, bArr10);
                                                }
                                                zzajiVar = zzajrVar;
                                            } else {
                                                if (i5 != 67) {
                                                    if (i5 != 67) {
                                                        if (i5 != 77) {
                                                        }
                                                        String strM29528qkFVOXoBRSAaY7 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                        byte[] bArr11 = new byte[iM35170puWeUzyhK];
                                                        zzetVar.m35160OXoBRSAa(bArr11, 0, iM35170puWeUzyhK);
                                                        zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY7, bArr11);
                                                    } else {
                                                        if (i5 != 77) {
                                                        }
                                                        String strM29528qkFVOXoBRSAaY8 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                        byte[] bArr12 = new byte[iM35170puWeUzyhK];
                                                        zzetVar.m35160OXoBRSAa(bArr12, 0, iM35170puWeUzyhK);
                                                        zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY8, bArr12);
                                                    }
                                                } else if (i5 != 67) {
                                                    if (i5 != 77) {
                                                    }
                                                    String strM29528qkFVOXoBRSAaY9 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                    byte[] bArr13 = new byte[iM35170puWeUzyhK];
                                                    zzetVar.m35160OXoBRSAa(bArr13, 0, iM35170puWeUzyhK);
                                                    zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY9, bArr13);
                                                } else {
                                                    if (i5 != 77) {
                                                    }
                                                    String strM29528qkFVOXoBRSAaY10 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                    byte[] bArr14 = new byte[iM35170puWeUzyhK];
                                                    zzetVar.m35160OXoBRSAa(bArr14, 0, iM35170puWeUzyhK);
                                                    zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY10, bArr14);
                                                }
                                                zzajiVar = zzajrVar;
                                            }
                                        }
                                        zzajiVar = zzajfVar;
                                    } else if (i5 != 80 && iM35147zyhKq2 == 73 && iM35147zyhKq3 == 67) {
                                        int iM35147zyhKq9 = zzetVar.m35147zyhKq();
                                        Charset charsetM29527jtfZsNJMlC2 = m29527jtfZsNJMlC(iM35147zyhKq9);
                                        int i16 = iM35170puWeUzyhK - 1;
                                        bArr = new byte[i16];
                                        zzetVar.m35160OXoBRSAa(bArr, 0, i16);
                                        if (i == 2) {
                                            iM35147zyhKq = iM35147zyhKq;
                                            strConcat = "image/".concat(String.valueOf(zzgss.m37360zyhKqkFVOX(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                            if ("image/jpg".equals(strConcat)) {
                                                strConcat = "image/jpeg";
                                            }
                                            iM29522lCixm = 2;
                                        } else {
                                            iM35147zyhKq = iM35147zyhKq;
                                            iM29522lCixm = m29522lCixm(bArr, 0);
                                            strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(new String(bArr, 0, iM29522lCixm, StandardCharsets.ISO_8859_1));
                                            if (strM37360zyhKqkFVOX.indexOf(47) == -1) {
                                                strConcat = "image/".concat(strM37360zyhKqkFVOX);
                                            } else {
                                                strConcat = strM37360zyhKqkFVOX;
                                            }
                                        }
                                        int i17 = bArr[iM29522lCixm + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                        int i18 = iM29522lCixm + 2;
                                        int iM29524puWeUzyhK4 = m29524puWeUzyhK(bArr, i18, iM35147zyhKq9);
                                        zzajfVar = new zzaje(strConcat, new String(bArr, i18, iM29524puWeUzyhK4 - i18, charsetM29527jtfZsNJMlC2), i17, m29526YbLdHgwGPDjtfZsN(bArr, iM29524puWeUzyhK4 + m29521fZsNJMl(iM35147zyhKq9), i16));
                                        zzajiVar = zzajfVar;
                                    } else {
                                        iM35147zyhKq = iM35147zyhKq;
                                        if (i5 == 67 || iM35147zyhKq2 != 79 || iM35147zyhKq3 != 77 || (iM35147zyhKq4 != 77 && i != 2)) {
                                            if (i5 != 67 && iM35147zyhKq2 == 72 && iM35147zyhKq3 == 65 && iM35147zyhKq4 == 80) {
                                                int iM35140lCixm2 = zzetVar.m35140lCixm();
                                                int iM29522lCixm3 = m29522lCixm(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm2);
                                                String str3 = new String(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm2, iM29522lCixm3 - iM35140lCixm2, StandardCharsets.ISO_8859_1);
                                                zzetVar.m35156ZsNJMlCixm(iM29522lCixm3 + 1);
                                                int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
                                                int iM35138EcrQTnpuWeUzy2 = zzetVar.m35138EcrQTnpuWeUzy();
                                                if (iM35138EcrQTnpuWeUzy > iM35138EcrQTnpuWeUzy2) {
                                                    zzajiVar = null;
                                                } else {
                                                    long jM35185tfZsNJMlCixm = zzetVar.m35185tfZsNJMlCixm();
                                                    if (jM35185tfZsNJMlCixm == 4294967295L) {
                                                        jM35185tfZsNJMlCixm = -1;
                                                    }
                                                    long j = jM35185tfZsNJMlCixm;
                                                    long jM35185tfZsNJMlCixm2 = zzetVar.m35185tfZsNJMlCixm();
                                                    if (jM35185tfZsNJMlCixm2 == 4294967295L) {
                                                        jM35185tfZsNJMlCixm2 = -1;
                                                    }
                                                    long j2 = jM35185tfZsNJMlCixm2;
                                                    ArrayList arrayList = new ArrayList();
                                                    int i19 = iM35140lCixm2 + iM35170puWeUzyhK;
                                                    while (zzetVar.m35140lCixm() < i19) {
                                                        zzajo zzajoVarM29523ixm = m29523ixm(i, zzetVar, z, i2, null);
                                                        if (zzajoVarM29523ixm != null) {
                                                            arrayList.add(zzajoVarM29523ixm);
                                                        }
                                                        i6 = 0;
                                                    }
                                                    zzajrVar = new zzajg(str3, iM35138EcrQTnpuWeUzy, iM35138EcrQTnpuWeUzy2, j, j2, (zzajo[]) arrayList.toArray(new zzajo[i6]));
                                                }
                                            } else if (i5 != 67 && iM35147zyhKq2 == 84 && iM35147zyhKq3 == 79 && iM35147zyhKq4 == 67) {
                                                int iM35140lCixm3 = zzetVar.m35140lCixm();
                                                int iM29522lCixm4 = m29522lCixm(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm3);
                                                String str4 = new String(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm3, iM29522lCixm4 - iM35140lCixm3, StandardCharsets.ISO_8859_1);
                                                zzetVar.m35156ZsNJMlCixm(iM29522lCixm4 + 1);
                                                int iM35147zyhKq10 = zzetVar.m35147zyhKq();
                                                boolean z5 = (iM35147zyhKq10 & 2) != 0;
                                                int i20 = iM35147zyhKq10 & 1;
                                                int iM35147zyhKq11 = zzetVar.m35147zyhKq();
                                                String[] strArr = new String[iM35147zyhKq11];
                                                int i21 = 0;
                                                while (i21 < iM35147zyhKq11) {
                                                    int iM35140lCixm4 = zzetVar.m35140lCixm();
                                                    int i22 = iM35140lCixm3;
                                                    int iM29522lCixm5 = m29522lCixm(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm4);
                                                    String[] strArr2 = strArr;
                                                    strArr2[i21] = new String(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm4, iM29522lCixm5 - iM35140lCixm4, StandardCharsets.ISO_8859_1);
                                                    zzetVar.m35156ZsNJMlCixm(iM29522lCixm5 + 1);
                                                    i21++;
                                                    iM35140lCixm3 = i22;
                                                    iM35147zyhKq11 = iM35147zyhKq11;
                                                    str4 = str4;
                                                    strArr = strArr2;
                                                }
                                                int i23 = iM35140lCixm3;
                                                String str5 = str4;
                                                String[] strArr3 = strArr;
                                                ArrayList arrayList2 = new ArrayList();
                                                int i24 = i23 + iM35170puWeUzyhK;
                                                while (zzetVar.m35140lCixm() < i24) {
                                                    zzajo zzajoVarM29523ixm2 = m29523ixm(i, zzetVar, z, i2, null);
                                                    if (zzajoVarM29523ixm2 != null) {
                                                        arrayList2.add(zzajoVarM29523ixm2);
                                                    }
                                                }
                                                zzajrVar = new zzajh(str5, z5, 1 == i20, strArr3, (zzajo[]) arrayList2.toArray(new zzajo[0]));
                                            } else if (i5 != 77 && iM35147zyhKq2 == 76 && iM35147zyhKq3 == 76 && iM35147zyhKq4 == 84) {
                                                int iM35161YbLdHgwGPDjtfZsN2 = zzetVar.m35161YbLdHgwGPDjtfZsN();
                                                int iM35184Cixm = zzetVar.m35184Cixm();
                                                int iM35184Cixm2 = zzetVar.m35184Cixm();
                                                int iM35147zyhKq12 = zzetVar.m35147zyhKq();
                                                int iM35147zyhKq13 = zzetVar.m35147zyhKq();
                                                zzes zzesVar = new zzes();
                                                zzesVar.m35119zyhKqkFVOX(zzetVar);
                                                int i25 = ((iM35170puWeUzyhK - 10) * 8) / (iM35147zyhKq12 + iM35147zyhKq13);
                                                int[] iArr = new int[i25];
                                                int[] iArr2 = new int[i25];
                                                for (int i26 = 0; i26 < i25; i26++) {
                                                    int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(iM35147zyhKq12);
                                                    int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(iM35147zyhKq13);
                                                    iArr[i26] = iM35112fZsNJMl;
                                                    iArr2[i26] = iM35112fZsNJMl2;
                                                }
                                                zzajrVar = new zzajr(iM35161YbLdHgwGPDjtfZsN2, iM35184Cixm, iM35184Cixm2, iArr, iArr2);
                                            } else {
                                                String strM29528qkFVOXoBRSAaY11 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr15 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr15, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY11, bArr15);
                                                zzajiVar = zzajfVar;
                                            }
                                            zzajiVar = zzajrVar;
                                        } else if (iM35170puWeUzyhK < 4) {
                                            zzajiVar = null;
                                        } else {
                                            int iM35147zyhKq14 = zzetVar.m35147zyhKq();
                                            Charset charsetM29527jtfZsNJMlC3 = m29527jtfZsNJMlC(iM35147zyhKq14);
                                            byte[] bArr16 = new byte[3];
                                            zzetVar.m35160OXoBRSAa(bArr16, 0, 3);
                                            String str6 = new String(bArr16, 0, 3);
                                            int i27 = iM35170puWeUzyhK - 4;
                                            byte[] bArr17 = new byte[i27];
                                            zzetVar.m35160OXoBRSAa(bArr17, 0, i27);
                                            int iM29524puWeUzyhK5 = m29524puWeUzyhK(bArr17, 0, iM35147zyhKq14);
                                            String str7 = new String(bArr17, 0, iM29524puWeUzyhK5, charsetM29527jtfZsNJMlC3);
                                            int iM29521fZsNJMl2 = iM29524puWeUzyhK5 + m29521fZsNJMl(iM35147zyhKq14);
                                            zzajiVar = new zzaji(str6, str7, m29519DjtfZs(bArr17, iM29521fZsNJMl2, m29524puWeUzyhK(bArr17, iM29521fZsNJMl2, iM35147zyhKq14), charsetM29527jtfZsNJMlC3));
                                        }
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                                    zzajoVar = null;
                                } catch (OutOfMemoryError e2) {
                                    e = e2;
                                    zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                                    zzajoVar = null;
                                }
                                if (zzajoVar == null) {
                                    String strM29528qkFVOXoBRSAaY12 = m29528qkFVOXoBRSAaY(i, iM35147zyhKq, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                    StringBuilder sb = new StringBuilder(String.valueOf(strM29528qkFVOXoBRSAaY12).length() + 39 + String.valueOf(iM35170puWeUzyhK).length());
                                    sb.append("Failed to decode frame: id=");
                                    sb.append(strM29528qkFVOXoBRSAaY12);
                                    sb.append(", frameSize=");
                                    sb.append(iM35170puWeUzyhK);
                                    zzeg.m34737RSAaYb(str, sb.toString(), e);
                                }
                                return zzajoVar;
                            }
                            if (iM35147zyhKq2 != 69 || iM35147zyhKq3 != 79) {
                                i5 = 71;
                                if (i != 2) {
                                    if (i5 != 80) {
                                    }
                                    iM35147zyhKq = iM35147zyhKq;
                                    if (i5 == 67) {
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY13 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr18 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr18, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY13, bArr18);
                                                zzajiVar = zzajfVar;
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY14 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr19 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr19, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY14, bArr19);
                                                zzajiVar = zzajfVar;
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY15 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr110 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr110, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY15, bArr110);
                                            zzajiVar = zzajfVar;
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY16 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr111 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr111, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY16, bArr111);
                                            zzajiVar = zzajfVar;
                                        }
                                        zzajiVar = zzajrVar;
                                    } else {
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY17 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr112 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr112, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY17, bArr112);
                                                zzajiVar = zzajfVar;
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY18 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr113 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr113, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY18, bArr113);
                                                zzajiVar = zzajfVar;
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY19 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr114 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr114, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY19, bArr114);
                                            zzajiVar = zzajfVar;
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY110 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr115 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr115, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY110, bArr115);
                                            zzajiVar = zzajfVar;
                                        }
                                        zzajiVar = zzajrVar;
                                    }
                                } else {
                                    if (i5 != 65) {
                                    }
                                    iM35147zyhKq = iM35147zyhKq;
                                    if (i5 == 67) {
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY111 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr116 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr116, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY111, bArr116);
                                                zzajiVar = zzajfVar;
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY112 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr117 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr117, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY112, bArr117);
                                                zzajiVar = zzajfVar;
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY113 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr118 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr118, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY113, bArr118);
                                            zzajiVar = zzajfVar;
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY114 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr119 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr119, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY114, bArr119);
                                            zzajiVar = zzajfVar;
                                        }
                                        zzajiVar = zzajrVar;
                                    } else {
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY115 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr1110 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr1110, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY115, bArr1110);
                                                zzajiVar = zzajfVar;
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY116 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr1111 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr1111, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY116, bArr1111);
                                                zzajiVar = zzajfVar;
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY117 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr1112 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr1112, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY117, bArr1112);
                                            zzajiVar = zzajfVar;
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY118 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr1113 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr1113, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY118, bArr1113);
                                            zzajiVar = zzajfVar;
                                        }
                                        zzajiVar = zzajrVar;
                                    }
                                }
                                if (zzajoVar == null) {
                                    String strM29528qkFVOXoBRSAaY119 = m29528qkFVOXoBRSAaY(i, iM35147zyhKq, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(strM29528qkFVOXoBRSAaY119).length() + 39 + String.valueOf(iM35170puWeUzyhK).length());
                                    sb2.append("Failed to decode frame: id=");
                                    sb2.append(strM29528qkFVOXoBRSAaY119);
                                    sb2.append(", frameSize=");
                                    sb2.append(iM35170puWeUzyhK);
                                    zzeg.m34737RSAaYb(str, sb2.toString(), e);
                                }
                                return zzajoVar;
                            }
                            if (iM35147zyhKq4 != 66 && i != 2) {
                                i5 = 71;
                                if (i != 2) {
                                    if (i5 != 80) {
                                    }
                                    iM35147zyhKq = iM35147zyhKq;
                                    if (i5 == 67) {
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY1110 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr1114 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr1114, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1110, bArr1114);
                                                zzajiVar = zzajfVar;
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY1111 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr1115 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr1115, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1111, bArr1115);
                                                zzajiVar = zzajfVar;
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY1112 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr1116 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr1116, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1112, bArr1116);
                                            zzajiVar = zzajfVar;
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY1113 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr1117 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr1117, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1113, bArr1117);
                                            zzajiVar = zzajfVar;
                                        }
                                        zzajiVar = zzajrVar;
                                    } else {
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY1114 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr1118 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr1118, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1114, bArr1118);
                                                zzajiVar = zzajfVar;
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY1115 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr1119 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr1119, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1115, bArr1119);
                                                zzajiVar = zzajfVar;
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY1116 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr11110 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr11110, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1116, bArr11110);
                                            zzajiVar = zzajfVar;
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY1117 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr11111 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr11111, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1117, bArr11111);
                                            zzajiVar = zzajfVar;
                                        }
                                        zzajiVar = zzajrVar;
                                    }
                                } else {
                                    if (i5 != 65) {
                                    }
                                    iM35147zyhKq = iM35147zyhKq;
                                    if (i5 == 67) {
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY1118 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr11112 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr11112, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1118, bArr11112);
                                                zzajiVar = zzajfVar;
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY1119 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr11113 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr11113, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY1119, bArr11113);
                                                zzajiVar = zzajfVar;
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY11110 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr11114 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr11114, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY11110, bArr11114);
                                            zzajiVar = zzajfVar;
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY11111 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr11115 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr11115, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY11111, bArr11115);
                                            zzajiVar = zzajfVar;
                                        }
                                        zzajiVar = zzajrVar;
                                    } else {
                                        if (i5 != 67) {
                                            if (i5 != 67) {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY11112 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr11116 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr11116, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY11112, bArr11116);
                                                zzajiVar = zzajfVar;
                                            } else {
                                                if (i5 != 77) {
                                                }
                                                String strM29528qkFVOXoBRSAaY11113 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                                byte[] bArr11117 = new byte[iM35170puWeUzyhK];
                                                zzetVar.m35160OXoBRSAa(bArr11117, 0, iM35170puWeUzyhK);
                                                zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY11113, bArr11117);
                                                zzajiVar = zzajfVar;
                                            }
                                        } else if (i5 != 67) {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY11114 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr11118 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr11118, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY11114, bArr11118);
                                            zzajiVar = zzajfVar;
                                        } else {
                                            if (i5 != 77) {
                                            }
                                            String strM29528qkFVOXoBRSAaY11115 = m29528qkFVOXoBRSAaY(i, i5, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                            byte[] bArr11119 = new byte[iM35170puWeUzyhK];
                                            zzetVar.m35160OXoBRSAa(bArr11119, 0, iM35170puWeUzyhK);
                                            zzajfVar = new zzajf(strM29528qkFVOXoBRSAaY11115, bArr11119);
                                            zzajiVar = zzajfVar;
                                        }
                                        zzajiVar = zzajrVar;
                                    }
                                }
                                if (zzajoVar == null) {
                                    String strM29528qkFVOXoBRSAaY1120 = m29528qkFVOXoBRSAaY(i, iM35147zyhKq, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(strM29528qkFVOXoBRSAaY1120).length() + 39 + String.valueOf(iM35170puWeUzyhK).length());
                                    sb3.append("Failed to decode frame: id=");
                                    sb3.append(strM29528qkFVOXoBRSAaY1120);
                                    sb3.append(", frameSize=");
                                    sb3.append(iM35170puWeUzyhK);
                                    zzeg.m34737RSAaYb(str, sb3.toString(), e);
                                }
                                return zzajoVar;
                            }
                            try {
                                int iM35147zyhKq15 = zzetVar.m35147zyhKq();
                                Charset charsetM29527jtfZsNJMlC4 = m29527jtfZsNJMlC(iM35147zyhKq15);
                                int i28 = iM35170puWeUzyhK - 1;
                                byte[] bArr20 = new byte[i28];
                                zzetVar.m35160OXoBRSAa(bArr20, 0, i28);
                                int iM29522lCixm6 = m29522lCixm(bArr20, 0);
                                str = "Id3Decoder";
                                String strM30067puWeUzyhK = zzas.m30067puWeUzyhK(new String(bArr20, 0, iM29522lCixm6, StandardCharsets.ISO_8859_1));
                                int i29 = iM29522lCixm6 + 1;
                                int iM29524puWeUzyhK6 = m29524puWeUzyhK(bArr20, i29, iM35147zyhKq15);
                                String strM29519DjtfZs = m29519DjtfZs(bArr20, i29, iM29524puWeUzyhK6, charsetM29527jtfZsNJMlC4);
                                int iM29521fZsNJMl3 = iM29524puWeUzyhK6 + m29521fZsNJMl(iM35147zyhKq15);
                                int iM29524puWeUzyhK7 = m29524puWeUzyhK(bArr20, iM29521fZsNJMl3, iM35147zyhKq15);
                                iM35147zyhKq = iM35147zyhKq;
                                zzajiVar = new zzajj(strM30067puWeUzyhK, strM29519DjtfZs, m29519DjtfZs(bArr20, iM29521fZsNJMl3, iM29524puWeUzyhK7, charsetM29527jtfZsNJMlC4), m29526YbLdHgwGPDjtfZsN(bArr20, iM29524puWeUzyhK7 + m29521fZsNJMl(iM35147zyhKq15), i28));
                            } catch (Exception e3) {
                                e = e3;
                                str = "Id3Decoder";
                                iM35147zyhKq = iM35147zyhKq;
                                zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                                zzajoVar = null;
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                str = "Id3Decoder";
                                iM35147zyhKq = iM35147zyhKq;
                                zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                                zzajoVar = null;
                            }
                        } catch (Exception e5) {
                            e = e5;
                        } catch (OutOfMemoryError e6) {
                            e = e6;
                        }
                    }
                    str = "Id3Decoder";
                }
                zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                zzajoVar = zzajiVar;
                e = null;
            } catch (Throwable th) {
                zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            iM35147zyhKq = iM35147zyhKq;
            str = "Id3Decoder";
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            zzajoVar = null;
            if (zzajoVar == null) {
                String strM29528qkFVOXoBRSAaY1121 = m29528qkFVOXoBRSAaY(i, iM35147zyhKq, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                StringBuilder sb4 = new StringBuilder(String.valueOf(strM29528qkFVOXoBRSAaY1121).length() + 39 + String.valueOf(iM35170puWeUzyhK).length());
                sb4.append("Failed to decode frame: id=");
                sb4.append(strM29528qkFVOXoBRSAaY1121);
                sb4.append(", frameSize=");
                sb4.append(iM35170puWeUzyhK);
                zzeg.m34737RSAaYb(str, sb4.toString(), e);
            }
            return zzajoVar;
        } catch (OutOfMemoryError e8) {
            e = e8;
            iM35147zyhKq = iM35147zyhKq;
            str = "Id3Decoder";
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            zzajoVar = null;
            if (zzajoVar == null) {
                String strM29528qkFVOXoBRSAaY1122 = m29528qkFVOXoBRSAaY(i, iM35147zyhKq, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
                StringBuilder sb5 = new StringBuilder(String.valueOf(strM29528qkFVOXoBRSAaY1122).length() + 39 + String.valueOf(iM35170puWeUzyhK).length());
                sb5.append("Failed to decode frame: id=");
                sb5.append(strM29528qkFVOXoBRSAaY1122);
                sb5.append(", frameSize=");
                sb5.append(iM35170puWeUzyhK);
                zzeg.m34737RSAaYb(str, sb5.toString(), e);
            }
            return zzajoVar;
        }
        if (zzajoVar == null) {
            String strM29528qkFVOXoBRSAaY1123 = m29528qkFVOXoBRSAaY(i, iM35147zyhKq, iM35147zyhKq2, iM35147zyhKq3, iM35147zyhKq4);
            StringBuilder sb6 = new StringBuilder(String.valueOf(strM29528qkFVOXoBRSAaY1123).length() + 39 + String.valueOf(iM35170puWeUzyhK).length());
            sb6.append("Failed to decode frame: id=");
            sb6.append(strM29528qkFVOXoBRSAaY1123);
            sb6.append(", frameSize=");
            sb6.append(iM35170puWeUzyhK);
            zzeg.m34737RSAaYb(str, sb6.toString(), e);
        }
        return zzajoVar;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m29524puWeUzyhK(byte[] bArr, int i, int i2) {
        int iM29522lCixm = m29522lCixm(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iM29522lCixm;
        }
        while (true) {
            int length = bArr.length;
            if (iM29522lCixm >= length - 1) {
                return length;
            }
            int i3 = iM29522lCixm + 1;
            if ((iM29522lCixm - i) % 2 == 0 && bArr[i3] == 0) {
                return iM29522lCixm;
            }
            iM29522lCixm = m29522lCixm(bArr, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0112 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzap m29525zyhKqkFVOX(byte[] bArr, int i, zzajk zzajkVar, zzaiy zzaiyVar) {
        boolean z;
        zzajm zzajmVar;
        int i2;
        boolean zM29515EcrQTnpuWeUzy;
        int iM29516ixm;
        zzajo zzajoVarM29523ixm;
        ArrayList arrayList = new ArrayList();
        zzet zzetVar = new zzet(bArr, i);
        boolean z2 = false;
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() < 10) {
            zzeg.m34738ixm("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iM35184Cixm = zzetVar.m35184Cixm();
            if (iM35184Cixm == 4801587) {
                int iM35147zyhKq = zzetVar.m35147zyhKq();
                zzetVar.m35152XoBRSAaYbLdHgw(1);
                int iM35147zyhKq2 = zzetVar.m35147zyhKq();
                int iM35177qkFVOXoBRSAaY = zzetVar.m35177qkFVOXoBRSAaY();
                if (iM35147zyhKq != 2) {
                    if (iM35147zyhKq == 3) {
                        if ((iM35147zyhKq2 & 64) != 0) {
                            int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
                            zzetVar.m35152XoBRSAaYbLdHgw(iM35138EcrQTnpuWeUzy);
                            iM35177qkFVOXoBRSAaY -= iM35138EcrQTnpuWeUzy + 4;
                        }
                    } else if (iM35147zyhKq == 4) {
                        if ((iM35147zyhKq2 & 64) != 0) {
                            int iM35177qkFVOXoBRSAaY2 = zzetVar.m35177qkFVOXoBRSAaY();
                            zzetVar.m35152XoBRSAaYbLdHgw(iM35177qkFVOXoBRSAaY2 - 4);
                            iM35177qkFVOXoBRSAaY -= iM35177qkFVOXoBRSAaY2;
                        }
                        if ((iM35147zyhKq2 & 16) != 0) {
                            iM35177qkFVOXoBRSAaY -= 10;
                        }
                    } else {
                        StringBuilder sb = new StringBuilder(String.valueOf(iM35147zyhKq).length() + 46);
                        sb.append("Skipped ID3 tag with unsupported majorVersion=");
                        sb.append(iM35147zyhKq);
                        zzeg.m34738ixm("Id3Decoder", sb.toString());
                    }
                    if (iM35147zyhKq < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zzajmVar = new zzajm(iM35147zyhKq, z, iM35177qkFVOXoBRSAaY);
                } else if ((iM35147zyhKq2 & 64) != 0) {
                    zzeg.m34738ixm("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iM35147zyhKq < 4 || (iM35147zyhKq2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zzajmVar = new zzajm(iM35147zyhKq, z, iM35177qkFVOXoBRSAaY);
                }
                if (zzajmVar == null) {
                    return null;
                }
                int iM35140lCixm = zzetVar.m35140lCixm();
                i2 = zzajmVar.m29517zyhKqkFVOX() == 2 ? 6 : 10;
                zM29515EcrQTnpuWeUzy = zzajmVar.m29515EcrQTnpuWeUzy();
                iM29516ixm = zzajmVar.m29516ixm();
                if (zM29515EcrQTnpuWeUzy) {
                    iM29516ixm = m29529oBRSAaY(zzetVar, zzajmVar.m29516ixm());
                }
                zzetVar.m35153zyhKqkFVO(iM35140lCixm + iM29516ixm);
                if (!m29518EcrQTnpuWeUzy(zzetVar, zzajmVar.m29517zyhKqkFVOX(), i2, false)) {
                    if (zzajmVar.m29517zyhKqkFVOX() == 4 || !m29518EcrQTnpuWeUzy(zzetVar, 4, i2, true)) {
                        int iM29517zyhKqkFVOX = zzajmVar.m29517zyhKqkFVOX();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM29517zyhKqkFVOX).length() + 45);
                        sb2.append("Failed to validate ID3 tag with majorVersion=");
                        sb2.append(iM29517zyhKqkFVOX);
                        zzeg.m34738ixm("Id3Decoder", sb2.toString());
                        return null;
                    }
                    z2 = true;
                }
                while (zzetVar.m35173LdHgwGPDjtfZsNJM() >= i2) {
                    zzajoVarM29523ixm = m29523ixm(zzajmVar.m29517zyhKqkFVOX(), zzetVar, z2, i2, zzajkVar);
                    if (zzajoVarM29523ixm != null) {
                        arrayList.add(zzajoVarM29523ixm);
                    }
                }
                return new zzap(arrayList);
            }
            zzeg.m34738ixm("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iM35184Cixm))));
        }
        zzajmVar = null;
        if (zzajmVar == null) {
            return null;
        }
        int iM35140lCixm2 = zzetVar.m35140lCixm();
        if (zzajmVar.m29517zyhKqkFVOX() == 2) {
        }
        zM29515EcrQTnpuWeUzy = zzajmVar.m29515EcrQTnpuWeUzy();
        iM29516ixm = zzajmVar.m29516ixm();
        if (zM29515EcrQTnpuWeUzy) {
            iM29516ixm = m29529oBRSAaY(zzetVar, zzajmVar.m29516ixm());
        }
        zzetVar.m35153zyhKqkFVO(iM35140lCixm2 + iM29516ixm);
        if (!m29518EcrQTnpuWeUzy(zzetVar, zzajmVar.m29517zyhKqkFVOX(), i2, false)) {
            if (zzajmVar.m29517zyhKqkFVOX() == 4) {
            }
            int iM29517zyhKqkFVOX2 = zzajmVar.m29517zyhKqkFVOX();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iM29517zyhKqkFVOX2).length() + 45);
            sb3.append("Failed to validate ID3 tag with majorVersion=");
            sb3.append(iM29517zyhKqkFVOX2);
            zzeg.m34738ixm("Id3Decoder", sb3.toString());
            return null;
        }
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() >= i2) {
            zzajoVarM29523ixm = m29523ixm(zzajmVar.m29517zyhKqkFVOX(), zzetVar, z2, i2, zzajkVar);
            if (zzajoVarM29523ixm != null) {
                arrayList.add(zzajoVarM29523ixm);
            }
        }
        return new zzap(arrayList);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static byte[] m29526YbLdHgwGPDjtfZsN(byte[] bArr, int i, int i2) {
        return i2 <= i ? zzfl.f39464EcrQTnpuWeUzy : Arrays.copyOfRange(bArr, i, i2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Charset m29527jtfZsNJMlC(int i) {
        if (i == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i != 2) {
            return i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m29528qkFVOXoBRSAaY(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m29529oBRSAaY(zzet zzetVar, int i) {
        byte[] bArrM35148EcrQTnpuWeU = zzetVar.m35148EcrQTnpuWeU();
        int iM35140lCixm = zzetVar.m35140lCixm();
        int i2 = iM35140lCixm;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iM35140lCixm + i) {
                return i;
            }
            if ((bArrM35148EcrQTnpuWeU[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255 && bArrM35148EcrQTnpuWeU[i3] == 0) {
                System.arraycopy(bArrM35148EcrQTnpuWeU, i2 + 2, bArrM35148EcrQTnpuWeU, i3, (i - (i2 - iM35140lCixm)) - 2);
                i--;
            }
            i2 = i3;
        }
    }
}
