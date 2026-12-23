package com.google.android.gms.internal.ads;

import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
final class zzahx implements zzahq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f26883EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgwm f26884zyhKqkFVOX;

    public zzahx(int i, zzgwm zzgwmVar) {
        this.f26883EcrQTnpuWeUzy = i;
        this.f26884zyhKqkFVOX = zzgwmVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzahx m29485EcrQTnpuWeUzy(int i, zzet zzetVar) {
        String str;
        zzahq zzahyVar;
        String str2;
        zzgwj zzgwjVar = new zzgwj();
        int iM35183jtfZsNJMlC = zzetVar.m35183jtfZsNJMlC();
        int iM29474ixm = -2;
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() > 8) {
            int iM35167ixm = zzetVar.m35167ixm();
            int iM35140lCixm = zzetVar.m35140lCixm() + zzetVar.m35167ixm();
            zzetVar.m35153zyhKqkFVO(iM35140lCixm);
            if (iM35167ixm != 1414744396) {
                zzahy zzahyVar2 = null;
                switch (iM35167ixm) {
                    case 1718776947:
                        if (iM29474ixm != 2) {
                            if (iM29474ixm == 1) {
                                int iM35182Cixm = zzetVar.m35182Cixm();
                                if (iM35182Cixm == 1) {
                                    str = "audio/raw";
                                } else if (iM35182Cixm == 85) {
                                    str = "audio/mpeg";
                                } else if (iM35182Cixm == 255) {
                                    str = "audio/mp4a-latm";
                                } else if (iM35182Cixm != 8192) {
                                    str = iM35182Cixm != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str = "audio/ac3";
                                }
                                if (str != null) {
                                    int iM35182Cixm2 = zzetVar.m35182Cixm();
                                    int iM35167ixm2 = zzetVar.m35167ixm();
                                    zzetVar.m35152XoBRSAaYbLdHgw(6);
                                    int iM35670EcrQTnpuWeUzy = zzfl.m35670EcrQTnpuWeUzy(zzetVar.m35182Cixm(), ByteOrder.LITTLE_ENDIAN);
                                    int iM35182Cixm3 = zzetVar.m35173LdHgwGPDjtfZsNJM() > 0 ? zzetVar.m35182Cixm() : 0;
                                    zzt zztVar = new zzt();
                                    zztVar.m40864xm(str);
                                    zztVar.m40884qkFVOXoBRSAaY(iM35182Cixm2);
                                    zztVar.m40871puWeUzyhK(iM35167ixm2);
                                    if (str.equals("audio/raw") && iM35670EcrQTnpuWeUzy != 0) {
                                        zztVar.m40839lCixm(iM35670EcrQTnpuWeUzy);
                                    }
                                    if (str.equals("audio/mp4a-latm") && iM35182Cixm3 > 0) {
                                        byte[] bArr = new byte[iM35182Cixm3];
                                        zzetVar.m35160OXoBRSAa(bArr, 0, iM35182Cixm3);
                                        zztVar.m40875sNJMlC(zzgwm.m37563zyhKqkFVOX(bArr));
                                    }
                                    zzahyVar = new zzahy(zztVar.m40858RSAaYbLdHgwGP());
                                } else {
                                    StringBuilder sb = new StringBuilder(String.valueOf(iM35182Cixm).length() + 43);
                                    sb.append("Ignoring track with unsupported format tag ");
                                    sb.append(iM35182Cixm);
                                    zzeg.m34738ixm("StreamFormatChunk", sb.toString());
                                }
                            } else {
                                zzeg.m34738ixm("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(zzfl.m35690DjtfZsNJMl(iM29474ixm)));
                            }
                            break;
                        } else {
                            zzetVar.m35152XoBRSAaYbLdHgw(4);
                            int iM35167ixm3 = zzetVar.m35167ixm();
                            int iM35167ixm4 = zzetVar.m35167ixm();
                            zzetVar.m35152XoBRSAaYbLdHgw(4);
                            int iM35167ixm5 = zzetVar.m35167ixm();
                            switch (iM35167ixm5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 == null) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(iM35167ixm5).length() + 44);
                                sb2.append("Ignoring track with unsupported compression ");
                                sb2.append(iM35167ixm5);
                                zzeg.m34738ixm("StreamFormatChunk", sb2.toString());
                            } else {
                                zzt zztVar2 = new zzt();
                                zztVar2.m40887Cixm(iM35167ixm3);
                                zztVar2.m40822yhKqkFVOX(iM35167ixm4);
                                zztVar2.m40864xm(str2);
                                zzahyVar2 = new zzahy(zztVar2.m40858RSAaYbLdHgwGP());
                            }
                        }
                        zzahyVar = zzahyVar2;
                        break;
                    case 1751742049:
                        zzahyVar = zzahu.m29471EcrQTnpuWeUzy(zzetVar);
                        break;
                    case 1752331379:
                        zzahyVar = zzahv.m29472EcrQTnpuWeUzy(zzetVar);
                        break;
                    case 1852994675:
                        zzahyVar = zzahz.m29487EcrQTnpuWeUzy(zzetVar);
                        break;
                    default:
                        zzahyVar = zzahyVar2;
                        break;
                }
            } else {
                zzahyVar = m29485EcrQTnpuWeUzy(zzetVar.m35167ixm(), zzetVar);
            }
            if (zzahyVar != null) {
                if (zzahyVar.mo29467zyhKqkFVOX() == 1752331379) {
                    iM29474ixm = ((zzahv) zzahyVar).m29474ixm();
                }
                zzgwjVar.m37550qkFVOXoBRSAaY(zzahyVar);
            }
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            zzetVar.m35153zyhKqkFVO(iM35183jtfZsNJMlC);
        }
        return new zzahx(i, zzgwjVar.m37547fZsNJMl());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzahq m29486ixm(Class cls) {
        zzgwm zzgwmVar = this.f26884zyhKqkFVOX;
        int size = zzgwmVar.size();
        int i = 0;
        while (i < size) {
            zzahq zzahqVar = (zzahq) zzgwmVar.get(i);
            i++;
            if (zzahqVar.getClass() == cls) {
                return zzahqVar;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzahq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo29467zyhKqkFVOX() {
        return this.f26883EcrQTnpuWeUzy;
    }
}
