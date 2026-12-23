package com.google.android.gms.internal.ads;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.applovin.shadow.okio.Segment;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhdp implements zzhed {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Charset f42113EcrQTnpuWeUzy = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InputStream f42114zyhKqkFVOX;

    public zzhdp(InputStream inputStream) {
        this.f42114zyhKqkFVOX = inputStream;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m37866ixm(zzibg zzibgVar) throws IOException {
        if (!(zzibgVar instanceof zzibk)) {
            throw new IOException("invalid key id: not a JSON primitive");
        }
        if (!zzibgVar.m39200qkFVOXoBRSAaY().zzc()) {
            throw new IOException("invalid key id: not a JSON number");
        }
        try {
            long jM38218ixm = zzhlm.m38218ixm(zzibgVar.m39200qkFVOXoBRSAaY().m39209qkFVOXoB());
            if (jM38218ixm > 4294967295L || jM38218ixm < -2147483648L) {
                throw new IOException("invalid key id");
            }
            return (int) jM38218ixm;
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzhdp m37867zyhKqkFVOX(String str) {
        return new zzhdp(new ByteArrayInputStream(str.getBytes(f42113EcrQTnpuWeUzy)));
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01e5 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01dd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114 A[Catch: all -> 0x0033, IllegalStateException -> 0x0036, zzibj -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0014, B:4:0x0023, B:6:0x002d, B:13:0x003c, B:15:0x0053, B:17:0x005b, B:19:0x0065, B:21:0x006f, B:23:0x007b, B:25:0x0081, B:27:0x008f, B:29:0x0095, B:31:0x009b, B:33:0x00a1, B:35:0x00a9, B:51:0x00eb, B:56:0x0114, B:69:0x0138, B:71:0x0145, B:73:0x014b, B:75:0x0151, B:80:0x0192, B:93:0x01b5, B:84:0x019d, B:88:0x01a8, B:92:0x01b3, B:94:0x01d3, B:95:0x01dc, B:96:0x01dd, B:97:0x01e4, B:60:0x0120, B:64:0x012b, B:68:0x0136, B:98:0x01e5, B:99:0x01ee, B:100:0x01ef, B:101:0x01f8, B:102:0x01f9, B:103:0x0201, B:104:0x0202, B:105:0x0209, B:106:0x020a, B:109:0x0216, B:110:0x021d, B:111:0x021e, B:112:0x0225, B:113:0x0226, B:114:0x022d, B:115:0x022e, B:116:0x0233), top: B:119:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:60:0x0120 A[Catch: all -> 0x0033, IllegalStateException -> 0x0036, zzibj -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0014, B:4:0x0023, B:6:0x002d, B:13:0x003c, B:15:0x0053, B:17:0x005b, B:19:0x0065, B:21:0x006f, B:23:0x007b, B:25:0x0081, B:27:0x008f, B:29:0x0095, B:31:0x009b, B:33:0x00a1, B:35:0x00a9, B:51:0x00eb, B:56:0x0114, B:69:0x0138, B:71:0x0145, B:73:0x014b, B:75:0x0151, B:80:0x0192, B:93:0x01b5, B:84:0x019d, B:88:0x01a8, B:92:0x01b3, B:94:0x01d3, B:95:0x01dc, B:96:0x01dd, B:97:0x01e4, B:60:0x0120, B:64:0x012b, B:68:0x0136, B:98:0x01e5, B:99:0x01ee, B:100:0x01ef, B:101:0x01f8, B:102:0x01f9, B:103:0x0201, B:104:0x0202, B:105:0x0209, B:106:0x020a, B:109:0x0216, B:110:0x021d, B:111:0x021e, B:112:0x0225, B:113:0x0226, B:114:0x022d, B:115:0x022e, B:116:0x0233), top: B:119:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0123  */
    /* JADX WARN: Code duplicated, block: B:64:0x012b A[Catch: all -> 0x0033, IllegalStateException -> 0x0036, zzibj -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0014, B:4:0x0023, B:6:0x002d, B:13:0x003c, B:15:0x0053, B:17:0x005b, B:19:0x0065, B:21:0x006f, B:23:0x007b, B:25:0x0081, B:27:0x008f, B:29:0x0095, B:31:0x009b, B:33:0x00a1, B:35:0x00a9, B:51:0x00eb, B:56:0x0114, B:69:0x0138, B:71:0x0145, B:73:0x014b, B:75:0x0151, B:80:0x0192, B:93:0x01b5, B:84:0x019d, B:88:0x01a8, B:92:0x01b3, B:94:0x01d3, B:95:0x01dc, B:96:0x01dd, B:97:0x01e4, B:60:0x0120, B:64:0x012b, B:68:0x0136, B:98:0x01e5, B:99:0x01ee, B:100:0x01ef, B:101:0x01f8, B:102:0x01f9, B:103:0x0201, B:104:0x0202, B:105:0x0209, B:106:0x020a, B:109:0x0216, B:110:0x021d, B:111:0x021e, B:112:0x0225, B:113:0x0226, B:114:0x022d, B:115:0x022e, B:116:0x0233), top: B:119:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x012e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0136 A[Catch: all -> 0x0033, IllegalStateException -> 0x0036, zzibj -> 0x0039, TRY_ENTER, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0014, B:4:0x0023, B:6:0x002d, B:13:0x003c, B:15:0x0053, B:17:0x005b, B:19:0x0065, B:21:0x006f, B:23:0x007b, B:25:0x0081, B:27:0x008f, B:29:0x0095, B:31:0x009b, B:33:0x00a1, B:35:0x00a9, B:51:0x00eb, B:56:0x0114, B:69:0x0138, B:71:0x0145, B:73:0x014b, B:75:0x0151, B:80:0x0192, B:93:0x01b5, B:84:0x019d, B:88:0x01a8, B:92:0x01b3, B:94:0x01d3, B:95:0x01dc, B:96:0x01dd, B:97:0x01e4, B:60:0x0120, B:64:0x012b, B:68:0x0136, B:98:0x01e5, B:99:0x01ee, B:100:0x01ef, B:101:0x01f8, B:102:0x01f9, B:103:0x0201, B:104:0x0202, B:105:0x0209, B:106:0x020a, B:109:0x0216, B:110:0x021d, B:111:0x021e, B:112:0x0225, B:113:0x0226, B:114:0x022d, B:115:0x022e, B:116:0x0233), top: B:119:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0145 A[Catch: all -> 0x0033, IllegalStateException -> 0x0036, zzibj -> 0x0039, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0014, B:4:0x0023, B:6:0x002d, B:13:0x003c, B:15:0x0053, B:17:0x005b, B:19:0x0065, B:21:0x006f, B:23:0x007b, B:25:0x0081, B:27:0x008f, B:29:0x0095, B:31:0x009b, B:33:0x00a1, B:35:0x00a9, B:51:0x00eb, B:56:0x0114, B:69:0x0138, B:71:0x0145, B:73:0x014b, B:75:0x0151, B:80:0x0192, B:93:0x01b5, B:84:0x019d, B:88:0x01a8, B:92:0x01b3, B:94:0x01d3, B:95:0x01dc, B:96:0x01dd, B:97:0x01e4, B:60:0x0120, B:64:0x012b, B:68:0x0136, B:98:0x01e5, B:99:0x01ee, B:100:0x01ef, B:101:0x01f8, B:102:0x01f9, B:103:0x0201, B:104:0x0202, B:105:0x0209, B:106:0x020a, B:109:0x0216, B:110:0x021d, B:111:0x021e, B:112:0x0225, B:113:0x0226, B:114:0x022d, B:115:0x022e, B:116:0x0233), top: B:119:0x0014 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzhed
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzhsz mo37859EcrQTnpuWeUzy() throws IOException {
        int i;
        String strMo39196ixm;
        zzhtm zzhtmVar;
        zzibi zzibiVarM39198RSAaYb;
        zzhsp zzhspVar;
        String str = "status";
        String str2 = "keyData";
        try {
            try {
                InputStream inputStream = this.f42114zyhKqkFVOX;
                int i2 = zzheo.f42144zyhKqkFVOX;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    InputStream inputStream2 = inputStream;
                    if (i3 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                    inputStream = inputStream2;
                }
                zzibi zzibiVarM39198RSAaYb2 = zzhlm.m38217EcrQTnpuWeUzy(new String(byteArrayOutputStream.toByteArray(), f42113EcrQTnpuWeUzy)).m39198RSAaYb();
                if (!zzibiVarM39198RSAaYb2.m39204zyhKq("key")) {
                    throw new zzibj("invalid keyset: no key");
                }
                zzibg zzibgVarM39202RSAaYbLdHgwGP = zzibiVarM39198RSAaYb2.m39202RSAaYbLdHgwGP("key");
                if (!(zzibgVarM39202RSAaYbLdHgwGP instanceof zzibf)) {
                    throw new zzibj("invalid keyset: key must be an array");
                }
                zzibf zzibfVarM39199jtfZsNJMlC = zzibgVarM39202RSAaYbLdHgwGP.m39199jtfZsNJMlC();
                if (zzibfVarM39199jtfZsNJMlC.m39195qkFVOXoB() == 0) {
                    throw new zzibj("invalid keyset: key is empty");
                }
                zzhsw zzhswVarM38706EcrQTnpuW = zzhsz.m38706EcrQTnpuW();
                if (zzibiVarM39198RSAaYb2.m39204zyhKq("primaryKeyId")) {
                    zzhswVarM38706EcrQTnpuW.m38689Cixm(m37866ixm(zzibiVarM39198RSAaYb2.m39202RSAaYbLdHgwGP("primaryKeyId")));
                }
                int i4 = 0;
                while (i4 < zzibfVarM39199jtfZsNJMlC.m39195qkFVOXoB()) {
                    zzibi zzibiVarM39198RSAaYb3 = zzibfVarM39199jtfZsNJMlC.m39197zyhKq(i4).m39198RSAaYb();
                    if (!zzibiVarM39198RSAaYb3.m39204zyhKq(str2) || !zzibiVarM39198RSAaYb3.m39204zyhKq(str) || !zzibiVarM39198RSAaYb3.m39204zyhKq("keyId") || !zzibiVarM39198RSAaYb3.m39204zyhKq("outputPrefixType")) {
                        throw new zzibj("invalid key");
                    }
                    zzibg zzibgVarM39202RSAaYbLdHgwGP2 = zzibiVarM39198RSAaYb3.m39202RSAaYbLdHgwGP(str2);
                    if (!(zzibgVarM39202RSAaYbLdHgwGP2 instanceof zzibi)) {
                        throw new zzibj(SqRlGGiSd.cJYlJ);
                    }
                    zzhsx zzhsxVarM38695kFVOXoBRSAaY = zzhsy.m38695kFVOXoBRSAaY();
                    String strMo39196ixm2 = zzibiVarM39198RSAaYb3.m39202RSAaYbLdHgwGP(str).mo39196ixm();
                    String str3 = str;
                    int iHashCode = strMo39196ixm2.hashCode();
                    String str4 = str2;
                    if (iHashCode == -891611359) {
                        if (!strMo39196ixm2.equals("ENABLED")) {
                            throw new zzibj("unknown status: ".concat(strMo39196ixm2));
                        }
                        i = 3;
                        zzhsxVarM38695kFVOXoBRSAaY.m38690OXoBRS(i);
                        zzhsxVarM38695kFVOXoBRSAaY.m38692eUzyhK(m37866ixm(zzibiVarM39198RSAaYb3.m39202RSAaYbLdHgwGP("keyId")));
                        strMo39196ixm = zzibiVarM39198RSAaYb3.m39202RSAaYbLdHgwGP("outputPrefixType").mo39196ixm();
                        switch (strMo39196ixm.hashCode()) {
                            case -2053249079:
                                if (strMo39196ixm.equals("LEGACY")) {
                                    zzhtmVar = zzhtm.LEGACY;
                                    zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                    zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                    if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                    }
                                    throw new zzibj("invalid keyData");
                                }
                                break;
                            case 80904:
                                if (strMo39196ixm.equals("RAW")) {
                                    zzhtmVar = zzhtm.RAW;
                                    zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                    zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                    if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                    }
                                    throw new zzibj("invalid keyData");
                                }
                                break;
                            case 2575090:
                                if (strMo39196ixm.equals(pMSxj.UyCbUW)) {
                                    zzhtmVar = zzhtm.TINK;
                                    zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                    zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                    if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                    }
                                    throw new zzibj("invalid keyData");
                                }
                                break;
                            case 1761684556:
                                if (strMo39196ixm.equals("CRUNCHY")) {
                                    zzhtmVar = zzhtm.CRUNCHY;
                                    zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                    zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                    if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                    }
                                    throw new zzibj("invalid keyData");
                                }
                                break;
                        }
                        throw new zzibj("unknown output prefix type: ".concat(strMo39196ixm));
                    }
                    if (iHashCode == 478389753) {
                        if (!strMo39196ixm2.equals("DESTROYED")) {
                            throw new zzibj("unknown status: ".concat(strMo39196ixm2));
                        }
                        i = 5;
                        zzhsxVarM38695kFVOXoBRSAaY.m38690OXoBRS(i);
                        zzhsxVarM38695kFVOXoBRSAaY.m38692eUzyhK(m37866ixm(zzibiVarM39198RSAaYb3.m39202RSAaYbLdHgwGP("keyId")));
                        strMo39196ixm = zzibiVarM39198RSAaYb3.m39202RSAaYbLdHgwGP("outputPrefixType").mo39196ixm();
                        switch (strMo39196ixm.hashCode()) {
                            case -2053249079:
                                if (strMo39196ixm.equals("LEGACY")) {
                                    zzhtmVar = zzhtm.LEGACY;
                                    zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                    zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                    if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                    }
                                    throw new zzibj("invalid keyData");
                                }
                                break;
                            case 80904:
                                if (strMo39196ixm.equals("RAW")) {
                                    zzhtmVar = zzhtm.RAW;
                                    zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                    zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                    if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                    }
                                    throw new zzibj("invalid keyData");
                                }
                                break;
                            case 2575090:
                                if (strMo39196ixm.equals(pMSxj.UyCbUW)) {
                                    zzhtmVar = zzhtm.TINK;
                                    zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                    zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                    if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                    }
                                    throw new zzibj("invalid keyData");
                                }
                                break;
                            case 1761684556:
                                if (strMo39196ixm.equals("CRUNCHY")) {
                                    zzhtmVar = zzhtm.CRUNCHY;
                                    zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                    zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                    if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                    }
                                    throw new zzibj("invalid keyData");
                                }
                                break;
                        }
                        throw new zzibj("unknown output prefix type: ".concat(strMo39196ixm));
                    }
                    if (iHashCode != 1053567612 || !strMo39196ixm2.equals("DISABLED")) {
                        throw new zzibj("unknown status: ".concat(strMo39196ixm2));
                    }
                    i = 4;
                    zzhsxVarM38695kFVOXoBRSAaY.m38690OXoBRS(i);
                    zzhsxVarM38695kFVOXoBRSAaY.m38692eUzyhK(m37866ixm(zzibiVarM39198RSAaYb3.m39202RSAaYbLdHgwGP("keyId")));
                    strMo39196ixm = zzibiVarM39198RSAaYb3.m39202RSAaYbLdHgwGP("outputPrefixType").mo39196ixm();
                    switch (strMo39196ixm.hashCode()) {
                        case -2053249079:
                            if (strMo39196ixm.equals("LEGACY")) {
                                zzhtmVar = zzhtm.LEGACY;
                                zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl") || !zzibiVarM39198RSAaYb.m39204zyhKq("value") || !zzibiVarM39198RSAaYb.m39204zyhKq("keyMaterialType")) {
                                    throw new zzibj("invalid keyData");
                                }
                                byte[] bArrM39126zyhKqkFVOX = zzhzk.m39126zyhKqkFVOX(zzibiVarM39198RSAaYb.m39202RSAaYbLdHgwGP("value").mo39196ixm(), 2);
                                zzhso zzhsoVarM38663RSAaYbLdHg = zzhsq.m38663RSAaYbLdHg();
                                zzhsoVarM38663RSAaYbLdHg.m38662Cixm(zzibiVarM39198RSAaYb.m39202RSAaYbLdHgwGP("typeUrl").mo39196ixm());
                                zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
                                zzhsoVarM38663RSAaYbLdHg.m38660XoBRSAaYbLdHgw(zzida.m39347LdHgwGPDjtfZsNJM(bArrM39126zyhKqkFVOX, 0, bArrM39126zyhKqkFVOX.length));
                                String strMo39196ixm3 = zzibiVarM39198RSAaYb.m39202RSAaYbLdHgwGP("keyMaterialType").mo39196ixm();
                                switch (strMo39196ixm3.hashCode()) {
                                    case -1881281466:
                                        if (!strMo39196ixm3.equals("REMOTE")) {
                                            throw new zzibj("unknown key material type: ".concat(strMo39196ixm3));
                                        }
                                        zzhspVar = zzhsp.REMOTE;
                                        break;
                                        break;
                                    case -1609477353:
                                        if (!strMo39196ixm3.equals("SYMMETRIC")) {
                                            throw new zzibj("unknown key material type: ".concat(strMo39196ixm3));
                                        }
                                        zzhspVar = zzhsp.SYMMETRIC;
                                        break;
                                        break;
                                    case 249237018:
                                        if (!strMo39196ixm3.equals("ASYMMETRIC_PRIVATE")) {
                                            throw new zzibj("unknown key material type: ".concat(strMo39196ixm3));
                                        }
                                        zzhspVar = zzhsp.ASYMMETRIC_PRIVATE;
                                        break;
                                        break;
                                    case 1534613202:
                                        if (!strMo39196ixm3.equals("ASYMMETRIC_PUBLIC")) {
                                            throw new zzibj("unknown key material type: ".concat(strMo39196ixm3));
                                        }
                                        zzhspVar = zzhsp.ASYMMETRIC_PUBLIC;
                                        break;
                                        break;
                                    default:
                                        throw new zzibj("unknown key material type: ".concat(strMo39196ixm3));
                                }
                                zzhsoVarM38663RSAaYbLdHg.m38661eUzyhK(zzhspVar);
                                zzhsxVarM38695kFVOXoBRSAaY.m38693Cixm((zzhsq) zzhsoVarM38663RSAaYbLdHg.m39587LdHgwGPDjtfZsNJM());
                                zzhswVarM38706EcrQTnpuW.m38688XoBRSAaYbLdHgw((zzhsy) zzhsxVarM38695kFVOXoBRSAaY.m39587LdHgwGPDjtfZsNJM());
                                i4++;
                                str = str3;
                                str2 = str4;
                            }
                            break;
                        case 80904:
                            if (strMo39196ixm.equals("RAW")) {
                                zzhtmVar = zzhtm.RAW;
                                zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                }
                                throw new zzibj("invalid keyData");
                            }
                            break;
                        case 2575090:
                            if (strMo39196ixm.equals(pMSxj.UyCbUW)) {
                                zzhtmVar = zzhtm.TINK;
                                zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                }
                                throw new zzibj("invalid keyData");
                            }
                            break;
                        case 1761684556:
                            if (strMo39196ixm.equals("CRUNCHY")) {
                                zzhtmVar = zzhtm.CRUNCHY;
                                zzhsxVarM38695kFVOXoBRSAaY.m38694YbLdHgw(zzhtmVar);
                                zzibiVarM39198RSAaYb = zzibgVarM39202RSAaYbLdHgwGP2.m39198RSAaYb();
                                if (zzibiVarM39198RSAaYb.m39204zyhKq("typeUrl")) {
                                }
                                throw new zzibj("invalid keyData");
                            }
                            break;
                    }
                    throw new zzibj("unknown output prefix type: ".concat(strMo39196ixm));
                }
                zzhsz zzhszVar = (zzhsz) zzhswVarM38706EcrQTnpuW.m39587LdHgwGPDjtfZsNJM();
                this.f42114zyhKqkFVOX.close();
                return zzhszVar;
            } catch (Throwable th) {
                this.f42114zyhKqkFVOX.close();
                throw th;
            }
        } catch (zzibj e) {
            e = e;
            throw new IOException(e);
        } catch (IllegalStateException e2) {
            e = e2;
            throw new IOException(e);
        }
    }
}
