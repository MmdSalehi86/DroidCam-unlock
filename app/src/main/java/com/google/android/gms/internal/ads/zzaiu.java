package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
final class zzaiu {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String[] f26971zyhKqkFVOX = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", KLiisXuGtUW.TnoSZLIYWPPyvM};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String[] f26969EcrQTnpuWeUzy = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String[] f26970ixm = {"Camera:MicroVideoOffset", KLiisXuGtUW.QsF};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m29508EcrQTnpuWeUzy(String str) {
        if (str == null) {
            return false;
        }
        String[] strArr = f26971zyhKqkFVOX;
        for (int i = 0; i < 4; i++) {
            if (str.contains(String.valueOf(strArr[i]).concat("=\"1\""))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzgwm m29509ixm(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
        zzgwj zzgwjVar = new zzgwj();
        do {
            String strConcat = str.concat(":Item");
            xmlPullParser.next();
            if (zzft.m36187EcrQTnpuWeUzy(xmlPullParser, strConcat)) {
                String strConcat2 = str2.concat(":Mime");
                String strConcat3 = str2.concat(":Semantic");
                String strConcat4 = str2.concat(":Length");
                String strConcat5 = str2.concat(":Padding");
                String strM36188ixm = zzft.m36188ixm(xmlPullParser, strConcat2);
                String strM36188ixm2 = zzft.m36188ixm(xmlPullParser, strConcat3);
                String strM36188ixm3 = zzft.m36188ixm(xmlPullParser, strConcat4);
                String strM36188ixm4 = zzft.m36188ixm(xmlPullParser, strConcat5);
                if (strM36188ixm == null || strM36188ixm2 == null) {
                    return zzgwm.m37552EcrQTnpuWeU();
                }
                zzgwjVar.m37550qkFVOXoBRSAaY(new zzais(strM36188ixm, strM36188ixm2, strM36188ixm3 != null ? Long.parseLong(strM36188ixm3) : 0L, strM36188ixm4 != null ? Long.parseLong(strM36188ixm4) : 0L));
            }
        } while (!zzft.m36189zyhKqkFVOX(xmlPullParser, str.concat(":Directory")));
        return zzgwjVar.m37547fZsNJMl();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzait m29510zyhKqkFVOX(String str) {
        long j;
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            xmlPullParserNewPullParser.next();
            if (!zzft.m36187EcrQTnpuWeUzy(xmlPullParserNewPullParser, "x:xmpmeta")) {
                throw zzat.m30124EcrQTnpuWeUzy("Couldn't find xmp metadata", null);
            }
            zzgwm zzgwmVarM37552EcrQTnpuWeU = zzgwm.m37552EcrQTnpuWeU();
            long j2 = -9223372036854775807L;
            do {
                xmlPullParserNewPullParser.next();
                if (zzft.m36187EcrQTnpuWeUzy(xmlPullParserNewPullParser, KLiisXuGtUW.JqXCbRZXTcMSOq)) {
                    String[] strArr = f26971zyhKqkFVOX;
                    int i = 0;
                    for (int i2 = 0; i2 < 4; i2++) {
                        String strM36188ixm = zzft.m36188ixm(xmlPullParserNewPullParser, strArr[i2]);
                        if (strM36188ixm != null) {
                            if (Integer.parseInt(strM36188ixm) != 1) {
                                return null;
                            }
                            String[] strArr2 = f26969EcrQTnpuWeUzy;
                            int i3 = 0;
                            while (true) {
                                if (i3 < 4) {
                                    String strM36188ixm2 = zzft.m36188ixm(xmlPullParserNewPullParser, strArr2[i3]);
                                    if (strM36188ixm2 != null) {
                                        j = Long.parseLong(strM36188ixm2);
                                        if (j != -1) {
                                            break;
                                        }
                                        break;
                                    }
                                    i3++;
                                }
                                j = -9223372036854775807L;
                                break;
                            }
                            String[] strArr3 = f26970ixm;
                            while (true) {
                                if (i >= 2) {
                                    zzgwmVarM37552EcrQTnpuWeU = zzgwm.m37552EcrQTnpuWeU();
                                    break;
                                }
                                String strM36188ixm3 = zzft.m36188ixm(xmlPullParserNewPullParser, strArr3[i]);
                                if (strM36188ixm3 != null) {
                                    zzgwmVarM37552EcrQTnpuWeU = zzgwm.m37562OXoBRSAaYbL(new zzais("image/jpeg", "Primary", 0L, 0L), new zzais("video/mp4", "MotionPhoto", Long.parseLong(strM36188ixm3), 0L));
                                    break;
                                }
                                i++;
                            }
                            j2 = j;
                        }
                    }
                    return null;
                }
                if (zzft.m36187EcrQTnpuWeUzy(xmlPullParserNewPullParser, "Container:Directory")) {
                    zzgwmVarM37552EcrQTnpuWeU = m29509ixm(xmlPullParserNewPullParser, "Container", "Item");
                } else if (zzft.m36187EcrQTnpuWeUzy(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    zzgwmVarM37552EcrQTnpuWeU = m29509ixm(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
                }
            } while (!zzft.m36189zyhKqkFVOX(xmlPullParserNewPullParser, "x:xmpmeta"));
            if (zzgwmVarM37552EcrQTnpuWeU.isEmpty()) {
                return null;
            }
            return new zzait(j2, zzgwmVarM37552EcrQTnpuWeU);
        } catch (zzat | NumberFormatException | XmlPullParserException unused) {
            zzeg.m34738ixm("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }
}
