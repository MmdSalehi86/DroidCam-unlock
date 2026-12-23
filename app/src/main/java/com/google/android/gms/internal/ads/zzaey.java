package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.Utf8;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaey {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f26609zyhKqkFVOX = {1, 2, 3, 6};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int[] f26606EcrQTnpuWeUzy = {48000, 44100, 32000};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int[] f26608ixm = {24000, 22050, 16000};

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int[] f26607RSAaYb = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int[] f26611oBRSAaY = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 256, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int[] f26610jtfZsNJMlC = {69, 87, 104, 121, 139, 174, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzv m29303EcrQTnpuWeUzy(zzet zzetVar, String str, String str2, zzq zzqVar) {
        String str3;
        zzes zzesVar = new zzes();
        zzesVar.m35119zyhKqkFVOX(zzetVar);
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(13) * 1000;
        zzesVar.m35118puWeUzyhK(3);
        int i = f26606EcrQTnpuWeUzy[zzesVar.m35112fZsNJMl(2)];
        zzesVar.m35118puWeUzyhK(10);
        int i2 = f26607RSAaYb[zzesVar.m35112fZsNJMl(3)];
        if (zzesVar.m35112fZsNJMl(1) != 0) {
            i2++;
        }
        zzesVar.m35118puWeUzyhK(3);
        int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(4);
        zzesVar.m35118puWeUzyhK(1);
        if (iM35112fZsNJMl2 > 0) {
            zzesVar.m35118puWeUzyhK(6);
            if (zzesVar.m35112fZsNJMl(1) != 0) {
                i2 += 2;
            }
            zzesVar.m35118puWeUzyhK(1);
        }
        if (zzesVar.m35117ixm() > 7) {
            zzesVar.m35118puWeUzyhK(7);
            if (zzesVar.m35112fZsNJMl(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        zzesVar.m35116qkFVOXoB();
        zzetVar.m35156ZsNJMlCixm(zzesVar.m35125oBRSAaY());
        zzt zztVar = new zzt();
        zztVar.m40843VOXoBRSAa(str);
        zztVar.m40864xm(str3);
        zztVar.m40884qkFVOXoBRSAaY(i2);
        zztVar.m40871puWeUzyhK(i);
        zztVar.m40861HgwGPDjtf(zzqVar);
        zztVar.m40837Cixm(str2);
        zztVar.m40826hKqkFVOXoB(iM35112fZsNJMl);
        return zztVar.m40858RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m29304RSAaYb(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) <= 10) {
            byte b = bArr[4];
            return m29307jtfZsNJMlC((b & 192) >> 6, b & Utf8.REPLACEMENT_BYTE);
        }
        int i = bArr[2] & 7;
        int i2 = ((bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (i << 8)) + 1;
        return i2 + i2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzaex m29305ixm(zzes zzesVar) {
        int iM29307jtfZsNJMlC;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iM35111RSAaYb = zzesVar.m35111RSAaYb();
        zzesVar.m35118puWeUzyhK(40);
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(5);
        zzesVar.m35122jtfZsNJMlC(iM35111RSAaYb);
        int i9 = -1;
        if (iM35112fZsNJMl > 10) {
            zzesVar.m35118puWeUzyhK(16);
            int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(2);
            if (iM35112fZsNJMl2 == 0) {
                i9 = 0;
            } else if (iM35112fZsNJMl2 == 1) {
                i9 = 1;
            } else if (iM35112fZsNJMl2 == 2) {
                i9 = 2;
            }
            zzesVar.m35118puWeUzyhK(3);
            int iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(11) + 1;
            int iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(2);
            if (iM35112fZsNJMl4 == 3) {
                i = f26608ixm[zzesVar.m35112fZsNJMl(2)];
                i6 = 6;
                i5 = 3;
            } else {
                int iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(2);
                int i10 = f26609zyhKqkFVOX[iM35112fZsNJMl5];
                i5 = iM35112fZsNJMl5;
                i = f26606EcrQTnpuWeUzy[iM35112fZsNJMl4];
                i6 = i10;
            }
            iM29307jtfZsNJMlC = iM35112fZsNJMl3 + iM35112fZsNJMl3;
            int i11 = (iM29307jtfZsNJMlC * i) / (i6 * 32);
            int iM35112fZsNJMl6 = zzesVar.m35112fZsNJMl(3);
            boolean zM35114lCixm = zzesVar.m35114lCixm();
            i2 = f26607RSAaYb[iM35112fZsNJMl6] + (zM35114lCixm ? 1 : 0);
            zzesVar.m35118puWeUzyhK(10);
            if (zzesVar.m35114lCixm()) {
                zzesVar.m35118puWeUzyhK(8);
            }
            if (iM35112fZsNJMl6 == 0) {
                zzesVar.m35118puWeUzyhK(5);
                if (zzesVar.m35114lCixm()) {
                    zzesVar.m35118puWeUzyhK(8);
                }
                i7 = 0;
                iM35112fZsNJMl6 = 0;
            } else {
                i7 = iM35112fZsNJMl6;
            }
            if (i9 == 1) {
                if (zzesVar.m35114lCixm()) {
                    zzesVar.m35118puWeUzyhK(16);
                }
                i8 = 1;
            } else {
                i8 = i9;
            }
            if (zzesVar.m35114lCixm()) {
                if (i7 > 2) {
                    zzesVar.m35118puWeUzyhK(2);
                }
                if ((i7 & 1) != 0 && i7 > 2) {
                    zzesVar.m35118puWeUzyhK(6);
                }
                if ((i7 & 4) != 0) {
                    zzesVar.m35118puWeUzyhK(6);
                }
                if (zM35114lCixm && zzesVar.m35114lCixm()) {
                    zzesVar.m35118puWeUzyhK(5);
                }
                if (i8 == 0) {
                    if (zzesVar.m35114lCixm()) {
                        zzesVar.m35118puWeUzyhK(6);
                    }
                    if (i7 == 0 && zzesVar.m35114lCixm()) {
                        zzesVar.m35118puWeUzyhK(6);
                    }
                    if (zzesVar.m35114lCixm()) {
                        zzesVar.m35118puWeUzyhK(6);
                    }
                    int iM35112fZsNJMl7 = zzesVar.m35112fZsNJMl(2);
                    if (iM35112fZsNJMl7 == 1) {
                        zzesVar.m35118puWeUzyhK(5);
                    } else if (iM35112fZsNJMl7 == 2) {
                        zzesVar.m35118puWeUzyhK(12);
                    } else if (iM35112fZsNJMl7 == 3) {
                        int iM35112fZsNJMl8 = zzesVar.m35112fZsNJMl(5);
                        if (zzesVar.m35114lCixm()) {
                            zzesVar.m35118puWeUzyhK(5);
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(4);
                            }
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(4);
                            }
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(4);
                            }
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(4);
                            }
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(4);
                            }
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(4);
                            }
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(4);
                            }
                            if (zzesVar.m35114lCixm()) {
                                if (zzesVar.m35114lCixm()) {
                                    zzesVar.m35118puWeUzyhK(4);
                                }
                                if (zzesVar.m35114lCixm()) {
                                    zzesVar.m35118puWeUzyhK(4);
                                }
                            }
                        }
                        if (zzesVar.m35114lCixm()) {
                            zzesVar.m35118puWeUzyhK(5);
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(7);
                                if (zzesVar.m35114lCixm()) {
                                    zzesVar.m35118puWeUzyhK(8);
                                }
                            }
                        }
                        zzesVar.m35118puWeUzyhK((iM35112fZsNJMl8 + 2) * 8);
                        zzesVar.m35116qkFVOXoB();
                    }
                    if (i7 < 2) {
                        if (zzesVar.m35114lCixm()) {
                            zzesVar.m35118puWeUzyhK(14);
                        }
                        if (iM35112fZsNJMl6 == 0 && zzesVar.m35114lCixm()) {
                            zzesVar.m35118puWeUzyhK(14);
                        }
                    }
                    if (!zzesVar.m35114lCixm()) {
                        i8 = 0;
                    } else if (i5 == 0) {
                        zzesVar.m35118puWeUzyhK(5);
                        i8 = 0;
                        i5 = 0;
                    } else {
                        for (int i12 = 0; i12 < i6; i12++) {
                            if (zzesVar.m35114lCixm()) {
                                zzesVar.m35118puWeUzyhK(5);
                            }
                        }
                        i8 = 0;
                    }
                }
            }
            if (zzesVar.m35114lCixm()) {
                zzesVar.m35118puWeUzyhK(5);
                if (i7 == 2) {
                    zzesVar.m35118puWeUzyhK(4);
                    i7 = 2;
                }
                if (i7 >= 6) {
                    zzesVar.m35118puWeUzyhK(2);
                }
                if (zzesVar.m35114lCixm()) {
                    zzesVar.m35118puWeUzyhK(8);
                }
                if (i7 == 0 && zzesVar.m35114lCixm()) {
                    zzesVar.m35118puWeUzyhK(8);
                }
                if (iM35112fZsNJMl4 < 3) {
                    zzesVar.m35123qkFVOXoBRSAaY();
                }
            }
            if (i8 == 0 && i5 != 3) {
                zzesVar.m35123qkFVOXoBRSAaY();
            }
            if (i8 == 2 && (i5 == 3 || zzesVar.m35114lCixm())) {
                zzesVar.m35118puWeUzyhK(6);
            }
            i3 = i6 * 256;
            str = (zzesVar.m35114lCixm() && zzesVar.m35112fZsNJMl(6) == 1 && zzesVar.m35112fZsNJMl(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = i11;
        } else {
            zzesVar.m35118puWeUzyhK(32);
            int iM35112fZsNJMl9 = zzesVar.m35112fZsNJMl(2);
            String str2 = iM35112fZsNJMl9 == 3 ? null : "audio/ac3";
            int iM35112fZsNJMl10 = zzesVar.m35112fZsNJMl(6);
            int i13 = f26611oBRSAaY[iM35112fZsNJMl10 / 2] * 1000;
            iM29307jtfZsNJMlC = m29307jtfZsNJMlC(iM35112fZsNJMl9, iM35112fZsNJMl10);
            zzesVar.m35118puWeUzyhK(8);
            int iM35112fZsNJMl11 = zzesVar.m35112fZsNJMl(3);
            if ((iM35112fZsNJMl11 & 1) != 0 && iM35112fZsNJMl11 != 1) {
                zzesVar.m35118puWeUzyhK(2);
            }
            if ((iM35112fZsNJMl11 & 4) != 0) {
                zzesVar.m35118puWeUzyhK(2);
            }
            if (iM35112fZsNJMl11 == 2) {
                zzesVar.m35118puWeUzyhK(2);
            }
            i = iM35112fZsNJMl9 < 3 ? f26606EcrQTnpuWeUzy[iM35112fZsNJMl9] : -1;
            i2 = f26607RSAaYb[iM35112fZsNJMl11] + (zzesVar.m35114lCixm() ? 1 : 0);
            i3 = 1536;
            str = str2;
            i4 = i13;
        }
        return new zzaex(str, i9, i2, i, iM29307jtfZsNJMlC, i3, i4, null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzv m29306zyhKqkFVOX(zzet zzetVar, String str, String str2, zzq zzqVar) {
        zzes zzesVar = new zzes();
        zzesVar.m35119zyhKqkFVOX(zzetVar);
        int i = f26606EcrQTnpuWeUzy[zzesVar.m35112fZsNJMl(2)];
        zzesVar.m35118puWeUzyhK(8);
        int i2 = f26607RSAaYb[zzesVar.m35112fZsNJMl(3)];
        if (zzesVar.m35112fZsNJMl(1) != 0) {
            i2++;
        }
        int i3 = f26611oBRSAaY[zzesVar.m35112fZsNJMl(5)] * 1000;
        zzesVar.m35116qkFVOXoB();
        zzetVar.m35156ZsNJMlCixm(zzesVar.m35125oBRSAaY());
        zzt zztVar = new zzt();
        zztVar.m40843VOXoBRSAa(str);
        zztVar.m40864xm("audio/ac3");
        zztVar.m40884qkFVOXoBRSAaY(i2);
        zztVar.m40871puWeUzyhK(i);
        zztVar.m40861HgwGPDjtf(zzqVar);
        zztVar.m40837Cixm(str2);
        zztVar.m40829EcrQTnpuW(i3);
        zztVar.m40826hKqkFVOXoB(i3);
        return zztVar.m40858RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m29307jtfZsNJMlC(int i, int i2) {
        int i3;
        if (i < 0 || i >= 3 || i2 < 0 || (i3 = i2 >> 1) >= 19) {
            return -1;
        }
        int i4 = f26606EcrQTnpuWeUzy[i];
        if (i4 == 44100) {
            int i5 = f26610jtfZsNJMlC[i3] + (i2 & 1);
            return i5 + i5;
        }
        int i6 = f26611oBRSAaY[i3];
        return i4 == 32000 ? i6 * 6 : i6 * 4;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m29308oBRSAaY(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f26609zyhKqkFVOX[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }
}
