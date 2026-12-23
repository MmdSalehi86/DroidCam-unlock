package com.google.android.gms.internal.ads;

import android.text.Layout;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaol implements zzanl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final XmlPullParserFactory f27743zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Pattern f27735EcrQTnpuWeUzy = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Pattern f27738ixm = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f27736RSAaYb = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Pattern f27742oBRSAaY = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Pattern f27740jtfZsNJMlC = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Pattern f27741qkFVOXoBRSAaY = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Pattern f27739puWeUzyhK = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final zzaoj f27737lCixm = new zzaoj(30.0f, 1, 1);

    public zzaol() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f27743zyhKqkFVOX = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String[] m29819ixm(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        String str2 = zzfl.f39469zyhKqkFVOX;
        return strTrim.split("\\s+", -1);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Layout.Alignment m29820jtfZsNJMlC(String str) {
        String strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(str);
        switch (strM37360zyhKqkFVOX.hashCode()) {
            case -1364013995:
                if (strM37360zyhKqkFVOX.equals("center")) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                return null;
            case 100571:
                if (!strM37360zyhKqkFVOX.equals("end")) {
                    return null;
                }
                break;
            case 3317767:
                if (!strM37360zyhKqkFVOX.equals("left")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 108511772:
                if (!strM37360zyhKqkFVOX.equals("right")) {
                    return null;
                }
                break;
            case 109757538:
                if (!strM37360zyhKqkFVOX.equals("start")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
        return Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static long m29821qkFVOXoBRSAaY(String str, zzaoj zzaojVar) throws zzanh {
        double d;
        double d2;
        Matcher matcher = f27735EcrQTnpuWeUzy.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j2 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d3 = j + j2;
            double d4 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d5 = 0.0d;
            double d6 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d7 = d3 + d4;
            String strGroup5 = matcher.group(5);
            double d8 = strGroup5 != null ? Long.parseLong(strGroup5) / zzaojVar.f27732zyhKqkFVOX : 0.0d;
            double d9 = d7 + d6;
            String strGroup6 = matcher.group(6);
            if (strGroup6 != null) {
                d5 = (Long.parseLong(strGroup6) / ((double) zzaojVar.f27730EcrQTnpuWeUzy)) / ((double) zzaojVar.f27732zyhKqkFVOX);
            }
            return (long) ((d9 + d8 + d5) * 1000000.0d);
        }
        Matcher matcher2 = f27738ixm.matcher(str);
        if (!matcher2.matches()) {
            throw new zzanh("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d10 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        int iHashCode = strGroup8.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode == 115) {
                            strGroup8.equals("s");
                        } else if (iHashCode == 116 && strGroup8.equals("t")) {
                            d = zzaojVar.f27731ixm;
                            d10 /= d;
                        }
                    } else if (strGroup8.equals("ms")) {
                        d = 1000.0d;
                        d10 /= d;
                    }
                } else if (strGroup8.equals("m")) {
                    d2 = 60.0d;
                    d10 *= d2;
                }
            } else if (strGroup8.equals("h")) {
                d2 = 3600.0d;
                d10 *= d2;
            }
        } else if (strGroup8.equals("f")) {
            d = zzaojVar.f27732zyhKqkFVOX;
            d10 /= d;
        }
        return (long) (d10 * 1000000.0d);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzaoo m29822oBRSAaY(zzaoo zzaooVar) {
        return zzaooVar == null ? new zzaoo() : zzaooVar;
    }

    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        zzanf.m29767zyhKqkFVOX(m29823EcrQTnpuWeUzy(bArr, i, i2), zzankVar, zzdtVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:119:0x0289  */
    /* JADX WARN: Code duplicated, block: B:128:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:186:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0127 A[Catch: zzanh -> 0x0190, TryCatch #3 {zzanh -> 0x0190, blocks: (B:35:0x00b0, B:37:0x00cc, B:40:0x00e2, B:42:0x00e8, B:44:0x00ee, B:53:0x0106, B:62:0x0121, B:64:0x0127, B:65:0x0130, B:66:0x0131, B:67:0x014e, B:57:0x0112, B:61:0x011e, B:68:0x014f, B:69:0x0150, B:70:0x016d, B:39:0x00d5, B:71:0x016e, B:72:0x018f), top: B:177:0x00b0 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzaoo m29818RSAaYb(XmlPullParser xmlPullParser, zzaoo zzaooVar) {
        Matcher matcher;
        String strGroup;
        int attributeCount = xmlPullParser.getAttributeCount();
        zzaoo zzaooVarM29822oBRSAaY = zzaooVar;
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29838lCixm("italic".equalsIgnoreCase(attributeValue));
                        continue;
                    }
                    break;
                case -1289044182:
                    if (attributeName.equals("extent")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29845qkFVOXoB(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29841sNJMlCixm(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29831OXoBRS(m29820jtfZsNJMlC(attributeValue));
                    } else {
                        continue;
                    }
                    break;
                case -1008619738:
                    if (attributeName.equals("origin")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29853YbLdHgwGPDjtfZsN(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        String strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(attributeValue);
                        switch (strM37360zyhKqkFVOX.hashCode()) {
                            case -1461280213:
                                if (strM37360zyhKqkFVOX.equals("nounderline")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29842DjtfZsNJMl(false);
                                }
                                break;
                            case -1026963764:
                                if (strM37360zyhKqkFVOX.equals("underline")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29842DjtfZsNJMl(true);
                                }
                                break;
                            case 913457136:
                                if (strM37360zyhKqkFVOX.equals("nolinethrough")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29861zyhKqkFVOX(false);
                                }
                                break;
                            case 1679736913:
                                if (strM37360zyhKqkFVOX.equals("linethrough")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29861zyhKqkFVOX(true);
                                }
                                break;
                        }
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29847ixm("bold".equalsIgnoreCase(attributeValue));
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id") && "style".equals(xmlPullParser.getName())) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29840ZsNJMlCixm(attributeValue);
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        String strM37360zyhKqkFVOX2 = zzgss.m37360zyhKqkFVOX(attributeValue);
                        switch (strM37360zyhKqkFVOX2.hashCode()) {
                            case -618561360:
                                if (strM37360zyhKqkFVOX2.equals("baseContainer")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29846Cixm(2);
                                }
                                break;
                            case -410956671:
                                if (strM37360zyhKqkFVOX2.equals("container")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29846Cixm(1);
                                }
                                break;
                            case -250518009:
                                if (strM37360zyhKqkFVOX2.equals("delimiter")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29846Cixm(4);
                                }
                                break;
                            case -136074796:
                                if (strM37360zyhKqkFVOX2.equals("textContainer")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29846Cixm(3);
                                }
                                break;
                            case 3016401:
                                if (strM37360zyhKqkFVOX2.equals("base")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29846Cixm(2);
                                }
                                break;
                            case 3556653:
                                if (strM37360zyhKqkFVOX2.equals("text")) {
                                    zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                    zzaooVarM29822oBRSAaY.m29846Cixm(3);
                                }
                                break;
                        }
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        try {
                            zzaooVarM29822oBRSAaY.m29864hKqkFVOX(zzdr.m34143zyhKqkFVOX(attributeValue));
                        } catch (IllegalArgumentException unused) {
                            zzeg.m34738ixm("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                        }
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        zzaoo zzaooVarM29822oBRSAaY2 = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        Matcher matcher2 = f27742oBRSAaY.matcher(attributeValue);
                        float fMin = Float.MAX_VALUE;
                        if (matcher2.matches()) {
                            try {
                                String strGroup2 = matcher2.group(1);
                                if (strGroup2 == null) {
                                    throw null;
                                }
                                fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup2)));
                            } catch (NumberFormatException e) {
                                zzeg.m34737RSAaYb("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e);
                            }
                        } else {
                            zzeg.m34738ixm("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                        }
                        zzaooVarM29822oBRSAaY2.m29863jtfZsNJMlC(fMin);
                        zzaooVarM29822oBRSAaY = zzaooVarM29822oBRSAaY2;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        String strM37360zyhKqkFVOX3 = zzgss.m37360zyhKqkFVOX(attributeValue);
                        int iHashCode = strM37360zyhKqkFVOX3.hashCode();
                        if (iHashCode == 96673) {
                            if (strM37360zyhKqkFVOX3.equals("all")) {
                                zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                zzaooVarM29822oBRSAaY.m29828RSAaYb(true);
                            }
                        } else if (iHashCode == 3387192 && strM37360zyhKqkFVOX3.equals("none")) {
                            zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                            zzaooVarM29822oBRSAaY.m29828RSAaYb(false);
                        }
                        break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        try {
                            zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                            String str = zzfl.f39469zyhKqkFVOX;
                            String[] strArrSplit = attributeValue.split("\\s+", -1);
                            int length = strArrSplit.length;
                            if (length == 1) {
                                matcher = f27736RSAaYb.matcher(attributeValue);
                            } else {
                                if (length != 2) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 41);
                                    sb.append("Invalid number of entries for fontSize: ");
                                    sb.append(length);
                                    sb.append(".");
                                    throw new zzanh(sb.toString());
                                }
                                matcher = f27736RSAaYb.matcher(strArrSplit[1]);
                                zzeg.m34738ixm("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                            }
                            if (!matcher.matches()) {
                                StringBuilder sb2 = new StringBuilder(attributeValue.length() + 36);
                                sb2.append("Invalid expression for fontSize: '");
                                sb2.append(attributeValue);
                                sb2.append("'.");
                                throw new zzanh(sb2.toString());
                            }
                            String strGroup3 = matcher.group(3);
                            if (strGroup3 == null) {
                                throw null;
                            }
                            int iHashCode2 = strGroup3.hashCode();
                            if (iHashCode2 == 37) {
                                if (!strGroup3.equals("%")) {
                                    StringBuilder sb3 = new StringBuilder(strGroup3.length() + 30);
                                    sb3.append("Invalid unit for fontSize: '");
                                    sb3.append(strGroup3);
                                    sb3.append("'.");
                                    throw new zzanh(sb3.toString());
                                }
                                zzaooVarM29822oBRSAaY.m29851puWeUzyhK(3);
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                zzaooVarM29822oBRSAaY.m29859qkFVOXoBRSAaY(Float.parseFloat(strGroup));
                            } else if (iHashCode2 == 3240) {
                                if (!strGroup3.equals("em")) {
                                    StringBuilder sb4 = new StringBuilder(strGroup3.length() + 30);
                                    sb4.append("Invalid unit for fontSize: '");
                                    sb4.append(strGroup3);
                                    sb4.append("'.");
                                    throw new zzanh(sb4.toString());
                                }
                                zzaooVarM29822oBRSAaY.m29851puWeUzyhK(2);
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                zzaooVarM29822oBRSAaY.m29859qkFVOXoBRSAaY(Float.parseFloat(strGroup));
                            } else {
                                if (iHashCode2 != 3592 || !strGroup3.equals("px")) {
                                    StringBuilder sb5 = new StringBuilder(strGroup3.length() + 30);
                                    sb5.append("Invalid unit for fontSize: '");
                                    sb5.append(strGroup3);
                                    sb5.append("'.");
                                    throw new zzanh(sb5.toString());
                                }
                                zzaooVarM29822oBRSAaY.m29851puWeUzyhK(1);
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                zzaooVarM29822oBRSAaY.m29859qkFVOXoBRSAaY(Float.parseFloat(strGroup));
                            }
                        } catch (zzanh unused2) {
                            zzeg.m34738ixm("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                        }
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29857jtfZsNJMlC(zzaoh.m29804zyhKqkFVOX(attributeValue));
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals(UnvuQm.SdTyjDSvElM)) {
                        String strM37360zyhKqkFVOX4 = zzgss.m37360zyhKqkFVOX(attributeValue);
                        int iHashCode3 = strM37360zyhKqkFVOX4.hashCode();
                        if (iHashCode3 != -1392885889) {
                            if (iHashCode3 == 92734940 && strM37360zyhKqkFVOX4.equals("after")) {
                                zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                                zzaooVarM29822oBRSAaY.m29839eUzyhK(2);
                            }
                        } else if (strM37360zyhKqkFVOX4.equals("before")) {
                            zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                            zzaooVarM29822oBRSAaY.m29839eUzyhK(1);
                        }
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        try {
                            zzaooVarM29822oBRSAaY.m29835RSAaY(zzdr.m34143zyhKqkFVOX(attributeValue));
                        } catch (IllegalArgumentException unused3) {
                            zzeg.m34738ixm("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                        }
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        zzaooVarM29822oBRSAaY = m29822oBRSAaY(zzaooVarM29822oBRSAaY);
                        zzaooVarM29822oBRSAaY.m29825EcrQTnpuWeUzy(m29820jtfZsNJMlC(attributeValue));
                    }
                    break;
            }
        }
        return zzaooVarM29822oBRSAaY;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x030d A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0323  */
    /* JADX WARN: Code duplicated, block: B:156:0x032c A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x0344, TryCatch #4 {NumberFormatException -> 0x0344, blocks: (B:154:0x0326, B:156:0x032c, B:158:0x0339, B:159:0x0342, B:160:0x0343), top: B:397:0x0326, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0339 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x0344, TryCatch #4 {NumberFormatException -> 0x0344, blocks: (B:154:0x0326, B:156:0x032c, B:158:0x0339, B:159:0x0342, B:160:0x0343), top: B:397:0x0326, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x034f A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0357 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x0359 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0361  */
    /* JADX WARN: Code duplicated, block: B:171:0x0368 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x0387, TryCatch #0 {NumberFormatException -> 0x0387, blocks: (B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386), top: B:391:0x0362, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0373 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x0387, TryCatch #0 {NumberFormatException -> 0x0387, blocks: (B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386), top: B:391:0x0362, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x038f A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0397  */
    /* JADX WARN: Code duplicated, block: B:187:0x03bb A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d4 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x03ee, TryCatch #13 {NumberFormatException -> 0x03ee, blocks: (B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:195:0x03ec, B:196:0x03ed), top: B:408:0x03ce, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x03e1 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x03ee, TryCatch #13 {NumberFormatException -> 0x03ee, blocks: (B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:195:0x03ec, B:196:0x03ed), top: B:408:0x03ce, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x03fb A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0401 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x0403 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0410  */
    /* JADX WARN: Code duplicated, block: B:206:0x0417 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x0438, TryCatch #10 {NumberFormatException -> 0x0438, blocks: (B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437), top: B:403:0x0411, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0422 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x0438, TryCatch #10 {NumberFormatException -> 0x0438, blocks: (B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437), top: B:403:0x0411, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0445 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0452  */
    /* JADX WARN: Code duplicated, block: B:216:0x045e A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x046b  */
    /* JADX WARN: Code duplicated, block: B:225:0x0480  */
    /* JADX WARN: Code duplicated, block: B:227:0x0488  */
    /* JADX WARN: Code duplicated, block: B:228:0x0492  */
    /* JADX WARN: Code duplicated, block: B:232:0x04a3 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0083, B:16:0x008b, B:23:0x009b, B:25:0x00a3, B:29:0x00b9, B:31:0x00d4, B:33:0x00de, B:34:0x00e2, B:36:0x00ee, B:37:0x00f2, B:67:0x0167, B:85:0x01c2, B:88:0x01d6, B:90:0x01dc, B:92:0x01e4, B:94:0x01ec, B:96:0x01f4, B:98:0x01fc, B:100:0x0204, B:102:0x020a, B:104:0x0212, B:106:0x021a, B:108:0x0220, B:110:0x0226, B:112:0x022c, B:114:0x0234, B:117:0x023d, B:379:0x0704, B:119:0x026b, B:121:0x0271, B:123:0x027a, B:125:0x0289, B:127:0x0296, B:129:0x02ac, B:131:0x02b2, B:268:0x0538, B:134:0x02bd, B:137:0x02c9, B:252:0x04e8, B:140:0x02e8, B:142:0x02f0, B:144:0x02f8, B:146:0x0300, B:151:0x030d, B:154:0x0326, B:156:0x032c, B:158:0x0339, B:179:0x03a1, B:181:0x03a7, B:183:0x03ad, B:185:0x03b5, B:187:0x03bb, B:190:0x03ce, B:192:0x03d4, B:194:0x03e1, B:214:0x0456, B:216:0x045e, B:230:0x0499, B:232:0x04a3, B:250:0x04db, B:195:0x03ec, B:196:0x03ed, B:197:0x03ee, B:198:0x03fb, B:201:0x0403, B:204:0x0411, B:206:0x0417, B:208:0x0422, B:209:0x0436, B:210:0x0437, B:211:0x0438, B:212:0x0445, B:159:0x0342, B:160:0x0343, B:161:0x0344, B:163:0x034f, B:166:0x0359, B:169:0x0362, B:171:0x0368, B:173:0x0373, B:174:0x0385, B:175:0x0386, B:176:0x0387, B:177:0x038f, B:255:0x04fb, B:257:0x0508, B:259:0x0513, B:261:0x0519, B:263:0x0525, B:273:0x0552, B:275:0x0575, B:317:0x0627, B:280:0x059c, B:283:0x05a5, B:354:0x0696, B:294:0x05c7, B:300:0x05e1, B:306:0x05f7, B:310:0x060b, B:314:0x061f, B:320:0x0638, B:324:0x0644, B:328:0x064d, B:336:0x065f, B:339:0x0668, B:343:0x0673, B:345:0x067f, B:347:0x0684, B:70:0x0174, B:72:0x0180, B:75:0x0189, B:77:0x018f, B:79:0x019a, B:80:0x01a6, B:81:0x01a7, B:82:0x01a8, B:41:0x010b, B:43:0x0117, B:46:0x0121, B:48:0x0127, B:50:0x012e, B:52:0x0134, B:59:0x0149, B:66:0x015f, B:62:0x0156, B:65:0x015e, B:358:0x06b7, B:360:0x06c4, B:363:0x06c8, B:365:0x06d2, B:367:0x06dc, B:371:0x06e4, B:369:0x06e1, B:374:0x06f9, B:378:0x0701, B:384:0x0720), top: B:409:0x0008, inners: #0, #1, #4, #10, #13 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x04af  */
    /* JADX WARN: Code duplicated, block: B:237:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:243:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:246:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:248:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:249:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:271:0x0544 A[LOOP:1: B:121:0x0271->B:271:0x0544, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:415:0x0343 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x03ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x0437 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x053e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:276:0x0581. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v64, types: [com.google.android.gms.internal.ads.zzaom, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.google.android.gms.internal.ads.zzaok] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r47v1, types: [com.google.android.gms.internal.ads.zzaoo, java.lang.Throwable] */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzang m29823EcrQTnpuWeUzy(byte[] bArr, int i, int i2) {
        String str;
        String str2;
        HashMap map;
        ArrayDeque arrayDeque;
        zzaoj zzaojVar;
        ?? r17;
        ?? zzaokVar;
        zzaoj zzaojVar2;
        zzaoi zzaoiVar;
        zzaoi zzaoiVar2;
        long j;
        Object obj;
        String str3;
        String str4;
        String strM36188ixm;
        String str5;
        String strM29826DjtfZs;
        String str6;
        HashMap map2;
        String str7;
        float f;
        float f2;
        ?? zzaomVar;
        String strM36188ixm2;
        float f3;
        float f4;
        String strM36188ixm3;
        int i3;
        float f5;
        String strM36188ixm4;
        int i4;
        String strM37360zyhKqkFVOX;
        int iHashCode;
        String strM37360zyhKqkFVOX2;
        int iHashCode2;
        Matcher matcher;
        Matcher matcher2;
        String strGroup;
        int i5;
        String strGroup2;
        String strGroup3;
        float f6;
        String strGroup4;
        String strM36188ixm5;
        zzaoo zzaooVar;
        Matcher matcher3;
        Matcher matcher4;
        String strGroup5;
        int i6;
        String strGroup6;
        String strGroup7;
        float f7;
        String strGroup8;
        zzaoo zzaooVar2;
        String str8;
        float f8;
        boolean z;
        String str9 = "";
        String str10 = "http://www.w3.org/ns/ttml#parameter";
        String str11 = "Ignoring unsupported tag: ";
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f27743zyhKqkFVOX.newPullParser();
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            map4.put("", new zzaom("", -3.4028235E38f, -3.4028235E38f, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, -3.4028235E38f, -3.4028235E38f, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, -3.4028235E38f, BRSAaYbLdHgw.MUTABLE_FLAG_MASK));
            Object obj2 = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque2 = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            zzaoj zzaojVar3 = f27737lCixm;
            zzaop zzaopVar = null;
            ?? r18 = 0;
            zzaoj zzaojVar4 = zzaojVar3;
            int i7 = 0;
            int i8 = 15;
            while (eventType != 1) {
                zzaoi zzaoiVar3 = (zzaoi) arrayDeque2.peek();
                ?? r47 = obj2;
                if (i7 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    str = str9;
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(str10, "frameRate");
                            int i9 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            zzaopVar = zzaopVar;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str10, "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                String str12 = zzfl.f39469zyhKqkFVOX;
                                String[] strArrSplit = attributeValue2.split(" ", -1);
                                zzgtj.m37377EcrQTnpuWeUzy(strArrSplit.length == 2, "frameRateMultiplier doesn't have 2 parts");
                                f8 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
                            } else {
                                f8 = 1.0f;
                            }
                            int i10 = zzaojVar3.f27730EcrQTnpuWeUzy;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str10, "subFrameRate");
                            if (attributeValue3 != null) {
                                i10 = Integer.parseInt(attributeValue3);
                            }
                            int i11 = zzaojVar3.f27731ixm;
                            zzaojVar = zzaojVar3;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str10, "tickRate");
                            if (attributeValue4 != null) {
                                i11 = Integer.parseInt(attributeValue4);
                            }
                            zzaojVar4 = new zzaoj(i9 * f8, i10, i11);
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str10, "cellResolution");
                            if (attributeValue5 == null) {
                                str2 = str10;
                                zzaojVar4 = zzaojVar4;
                                i8 = 15;
                            } else {
                                Matcher matcher5 = f27739puWeUzyhK.matcher(attributeValue5);
                                if (matcher5.matches()) {
                                    try {
                                        String strGroup9 = matcher5.group(1);
                                        if (strGroup9 == null) {
                                            throw r47;
                                        }
                                        int i12 = Integer.parseInt(strGroup9);
                                        str2 = str10;
                                        try {
                                            String strGroup10 = matcher5.group(2);
                                            if (strGroup10 == null) {
                                                throw r47;
                                            }
                                            int i13 = Integer.parseInt(strGroup10);
                                            try {
                                                if (i12 != 0) {
                                                    if (i13 != 0) {
                                                        z = true;
                                                    } else {
                                                        i13 = 0;
                                                        z = false;
                                                    }
                                                    zzgtj.m37391qkFVOXoBRSAaY(z, "Invalid cell resolution %s %s", i12, i13);
                                                    i8 = i13;
                                                } else {
                                                    z = false;
                                                }
                                                zzgtj.m37391qkFVOXoBRSAaY(z, "Invalid cell resolution %s %s", i12, i13);
                                                i8 = i13;
                                            } catch (NumberFormatException unused) {
                                                zzeg.m34738ixm("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                i8 = 15;
                                            }
                                        } catch (NumberFormatException unused2) {
                                            zzaojVar4 = zzaojVar4;
                                        }
                                    } catch (NumberFormatException unused3) {
                                        str2 = str10;
                                    }
                                    zzaojVar4 = zzaojVar4;
                                    zzeg.m34738ixm("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    i8 = 15;
                                } else {
                                    zzeg.m34738ixm("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    str2 = str10;
                                    zzaojVar4 = zzaojVar4;
                                    i8 = 15;
                                }
                            }
                            String strM36188ixm6 = zzft.m36188ixm(xmlPullParserNewPullParser, "extent");
                            if (strM36188ixm6 == null) {
                                zzaokVar = r47;
                            } else {
                                Matcher matcher6 = f27741qkFVOXoBRSAaY.matcher(strM36188ixm6);
                                if (matcher6.matches()) {
                                    try {
                                        String strGroup11 = matcher6.group(1);
                                        if (strGroup11 == null) {
                                            throw r47;
                                        }
                                        int i14 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher6.group(2);
                                        if (strGroup12 == null) {
                                            throw r47;
                                        }
                                        zzaokVar = new zzaok(i14, Integer.parseInt(strGroup12));
                                    } catch (NumberFormatException unused4) {
                                        zzeg.m34738ixm("TtmlParser", "Ignoring malformed tts extent: ".concat(strM36188ixm6));
                                        zzaokVar = r47;
                                    }
                                } else {
                                    zzeg.m34738ixm("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strM36188ixm6));
                                }
                                zzaokVar = r47;
                            }
                        } else {
                            str2 = str10;
                            arrayDeque2 = arrayDeque2;
                            zzaojVar = zzaojVar3;
                            zzaopVar = zzaopVar;
                            i7 = i7;
                            zzaokVar = r18;
                        }
                        r18 = zzaokVar;
                        i8 = i8;
                        String str13 = "image";
                        String str14 = "metadata";
                        String str15 = "region";
                        String str16 = "head";
                        zzaojVar4 = zzaojVar4;
                        if (name.equals("tt") || name.equals("head") || name.equals("body") || name.equals("div") || name.equals("p") || name.equals("span") || name.equals("br") || name.equals("style") || name.equals("styling") || name.equals("layout") || name.equals("region") || name.equals("metadata") || name.equals("image") || name.equals("data") || name.equals("information")) {
                            if ("head".equals(name)) {
                                while (true) {
                                    xmlPullParserNewPullParser.next();
                                    if (zzft.m36187EcrQTnpuWeUzy(xmlPullParserNewPullParser, "style")) {
                                        String strM36188ixm7 = zzft.m36188ixm(xmlPullParserNewPullParser, "style");
                                        zzaoo zzaooVarM29818RSAaYb = m29818RSAaYb(xmlPullParserNewPullParser, new zzaoo());
                                        if (strM36188ixm7 != null) {
                                            String[] strArrM29819ixm = m29819ixm(strM36188ixm7);
                                            int i15 = 0;
                                            for (int length = strArrM29819ixm.length; i15 < length; length = length) {
                                                zzaooVarM29818RSAaYb.m29827lCixm((zzaoo) map3.get(strArrM29819ixm[i15]));
                                                i15++;
                                            }
                                        }
                                        String strM29833EcrQTnpuWeU = zzaooVarM29818RSAaYb.m29833EcrQTnpuWeU();
                                        if (strM29833EcrQTnpuWeU != null) {
                                            map3.put(strM29833EcrQTnpuWeU, zzaooVarM29818RSAaYb);
                                        }
                                        map = map5;
                                        str3 = str14;
                                        str4 = str15;
                                    } else {
                                        str11 = str11;
                                        str16 = str16;
                                        if (zzft.m36187EcrQTnpuWeUzy(xmlPullParserNewPullParser, str15)) {
                                            String str17 = dlDaqGe.udukX;
                                            str4 = str15;
                                            HashMap map6 = map5;
                                            String strM36188ixm8 = zzft.m36188ixm(xmlPullParserNewPullParser, "id");
                                            if (strM36188ixm8 == null) {
                                                zzaomVar = r47;
                                                str6 = str13;
                                                map2 = map4;
                                                str7 = str14;
                                            } else {
                                                String strM36188ixm9 = zzft.m36188ixm(xmlPullParserNewPullParser, "origin");
                                                if (strM36188ixm9 == null) {
                                                    str5 = strM36188ixm9;
                                                    String strM36188ixm10 = zzft.m36188ixm(xmlPullParserNewPullParser, "style");
                                                    if (strM36188ixm10 != null && (zzaooVar2 = (zzaoo) map3.get(strM36188ixm10)) != null) {
                                                        strM29826DjtfZs = zzaooVar2.m29826DjtfZs();
                                                    }
                                                    if (strM29826DjtfZs != null) {
                                                        str6 = str13;
                                                        matcher3 = f27740jtfZsNJMlC.matcher(strM29826DjtfZs);
                                                        str7 = str14;
                                                        matcher4 = f27741qkFVOXoBRSAaY.matcher(strM29826DjtfZs);
                                                        if (matcher3.matches()) {
                                                            map2 = map4;
                                                            try {
                                                                strGroup7 = matcher3.group(1);
                                                                if (strGroup7 != null) {
                                                                    throw r47;
                                                                }
                                                                f7 = Float.parseFloat(strGroup7) / 100.0f;
                                                                strGroup8 = matcher3.group(2);
                                                                if (strGroup8 != null) {
                                                                    throw r47;
                                                                }
                                                                f = Float.parseFloat(strGroup8) / 100.0f;
                                                                f2 = f7;
                                                            } catch (NumberFormatException unused5) {
                                                                zzeg.m34738ixm("TtmlParser", "Ignoring region with malformed origin: ".concat(strM29826DjtfZs));
                                                            }
                                                        } else {
                                                            map2 = map4;
                                                            if (matcher4.matches()) {
                                                                zzeg.m34738ixm("TtmlParser", str17.concat(strM29826DjtfZs));
                                                            } else if (r18 == 0) {
                                                                zzeg.m34738ixm("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strM29826DjtfZs));
                                                            } else {
                                                                try {
                                                                    strGroup5 = matcher4.group(1);
                                                                    if (strGroup5 != null) {
                                                                        throw r47;
                                                                    }
                                                                    i6 = Integer.parseInt(strGroup5);
                                                                    strGroup6 = matcher4.group(2);
                                                                    if (strGroup6 != null) {
                                                                        throw r47;
                                                                    }
                                                                    int i16 = Integer.parseInt(strGroup6);
                                                                    float f9 = i6 / r18.f27734zyhKqkFVOX;
                                                                    f = i16 / r18.f27733EcrQTnpuWeUzy;
                                                                    f2 = f9;
                                                                } catch (NumberFormatException unused6) {
                                                                    zzeg.m34738ixm("TtmlParser", "Ignoring region with malformed origin: ".concat(strM29826DjtfZs));
                                                                }
                                                            }
                                                            zzaomVar = r47;
                                                        }
                                                    } else {
                                                        str6 = str13;
                                                        map2 = map4;
                                                        str7 = str14;
                                                        f = 0.0f;
                                                        f2 = 0.0f;
                                                    }
                                                    strM36188ixm2 = zzft.m36188ixm(xmlPullParserNewPullParser, "extent");
                                                    if (strM36188ixm2 == null && (strM36188ixm5 = zzft.m36188ixm(xmlPullParserNewPullParser, "style")) != null && (zzaooVar = (zzaoo) map3.get(strM36188ixm5)) != null) {
                                                        strM36188ixm2 = zzaooVar.m29855zyhKq();
                                                    }
                                                    if (strM36188ixm2 != null) {
                                                        matcher = f27740jtfZsNJMlC.matcher(strM36188ixm2);
                                                        matcher2 = f27741qkFVOXoBRSAaY.matcher(strM36188ixm2);
                                                        if (matcher.matches()) {
                                                            try {
                                                                strGroup3 = matcher.group(1);
                                                                if (strGroup3 != null) {
                                                                    throw r47;
                                                                }
                                                                f6 = Float.parseFloat(strGroup3) / 100.0f;
                                                                strGroup4 = matcher.group(2);
                                                                if (strGroup4 != null) {
                                                                    throw r47;
                                                                }
                                                                f3 = f6;
                                                                f4 = Float.parseFloat(strGroup4) / 100.0f;
                                                            } catch (NumberFormatException unused7) {
                                                                zzeg.m34738ixm("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strM29826DjtfZs)));
                                                                zzaomVar = r47;
                                                            }
                                                        } else {
                                                            if (matcher2.matches()) {
                                                                zzeg.m34738ixm("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strM29826DjtfZs)));
                                                            } else if (r18 == 0) {
                                                                zzeg.m34738ixm("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strM29826DjtfZs)));
                                                            } else {
                                                                try {
                                                                    strGroup = matcher2.group(1);
                                                                    if (strGroup != null) {
                                                                        throw r47;
                                                                    }
                                                                    i5 = Integer.parseInt(strGroup);
                                                                    strGroup2 = matcher2.group(2);
                                                                    if (strGroup2 != null) {
                                                                        throw r47;
                                                                    }
                                                                    int i17 = Integer.parseInt(strGroup2);
                                                                    float f10 = i5 / r18.f27734zyhKqkFVOX;
                                                                    f4 = i17 / r18.f27733EcrQTnpuWeUzy;
                                                                    f3 = f10;
                                                                } catch (NumberFormatException unused8) {
                                                                    zzeg.m34738ixm("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strM29826DjtfZs)));
                                                                    zzaomVar = r47;
                                                                }
                                                            }
                                                            zzaomVar = r47;
                                                        }
                                                    } else {
                                                        f3 = 1.0f;
                                                        f4 = 1.0f;
                                                    }
                                                    strM36188ixm3 = zzft.m36188ixm(xmlPullParserNewPullParser, "displayAlign");
                                                    if (strM36188ixm3 != null) {
                                                        strM37360zyhKqkFVOX2 = zzgss.m37360zyhKqkFVOX(strM36188ixm3);
                                                        iHashCode2 = strM37360zyhKqkFVOX2.hashCode();
                                                        if (iHashCode2 != -1364013995) {
                                                            if (iHashCode2 != 92734940 && strM37360zyhKqkFVOX2.equals("after")) {
                                                                f5 = f + f4;
                                                                i3 = 2;
                                                            } else {
                                                                i3 = 0;
                                                                f5 = f;
                                                            }
                                                        } else if (strM37360zyhKqkFVOX2.equals("center")) {
                                                            f5 = f + (f4 / 2.0f);
                                                            i3 = 1;
                                                        } else {
                                                            i3 = 0;
                                                            f5 = f;
                                                        }
                                                    } else {
                                                        i3 = 0;
                                                        f5 = f;
                                                    }
                                                    float f11 = 1.0f / i8;
                                                    strM36188ixm4 = zzft.m36188ixm(xmlPullParserNewPullParser, "writingMode");
                                                    if (strM36188ixm4 != null) {
                                                        strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(strM36188ixm4);
                                                        iHashCode = strM37360zyhKqkFVOX.hashCode();
                                                        if (iHashCode != 3694) {
                                                            if (iHashCode != 3553396) {
                                                                if (iHashCode == 3553576 && strM37360zyhKqkFVOX.equals("tbrl")) {
                                                                    i4 = 1;
                                                                }
                                                            } else if (strM37360zyhKqkFVOX.equals("tblr")) {
                                                                i4 = 2;
                                                            }
                                                            i4 = Integer.MIN_VALUE;
                                                        } else if (strM37360zyhKqkFVOX.equals("tb")) {
                                                            i4 = 2;
                                                        } else {
                                                            i4 = Integer.MIN_VALUE;
                                                        }
                                                    } else {
                                                        i4 = Integer.MIN_VALUE;
                                                    }
                                                    zzaomVar = new zzaom(strM36188ixm8, f2, f5, 0, i3, f3, f4, 1, f11, i4);
                                                } else {
                                                    str5 = strM36188ixm9;
                                                }
                                                strM29826DjtfZs = str5;
                                                if (strM29826DjtfZs != null) {
                                                    str6 = str13;
                                                    matcher3 = f27740jtfZsNJMlC.matcher(strM29826DjtfZs);
                                                    str7 = str14;
                                                    matcher4 = f27741qkFVOXoBRSAaY.matcher(strM29826DjtfZs);
                                                    if (matcher3.matches()) {
                                                        map2 = map4;
                                                        strGroup7 = matcher3.group(1);
                                                        if (strGroup7 != null) {
                                                            throw r47;
                                                        }
                                                        f7 = Float.parseFloat(strGroup7) / 100.0f;
                                                        strGroup8 = matcher3.group(2);
                                                        if (strGroup8 != null) {
                                                            throw r47;
                                                        }
                                                        f = Float.parseFloat(strGroup8) / 100.0f;
                                                        f2 = f7;
                                                    } else {
                                                        map2 = map4;
                                                        if (matcher4.matches()) {
                                                            zzeg.m34738ixm("TtmlParser", str17.concat(strM29826DjtfZs));
                                                        } else if (r18 == 0) {
                                                            zzeg.m34738ixm("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strM29826DjtfZs));
                                                        } else {
                                                            strGroup5 = matcher4.group(1);
                                                            if (strGroup5 != null) {
                                                                throw r47;
                                                            }
                                                            i6 = Integer.parseInt(strGroup5);
                                                            strGroup6 = matcher4.group(2);
                                                            if (strGroup6 != null) {
                                                                throw r47;
                                                            }
                                                            int i18 = Integer.parseInt(strGroup6);
                                                            float f12 = i6 / r18.f27734zyhKqkFVOX;
                                                            f = i18 / r18.f27733EcrQTnpuWeUzy;
                                                            f2 = f12;
                                                        }
                                                        zzaomVar = r47;
                                                    }
                                                } else {
                                                    str6 = str13;
                                                    map2 = map4;
                                                    str7 = str14;
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                strM36188ixm2 = zzft.m36188ixm(xmlPullParserNewPullParser, "extent");
                                                if (strM36188ixm2 == null) {
                                                    strM36188ixm2 = zzaooVar.m29855zyhKq();
                                                }
                                                if (strM36188ixm2 != null) {
                                                    matcher = f27740jtfZsNJMlC.matcher(strM36188ixm2);
                                                    matcher2 = f27741qkFVOXoBRSAaY.matcher(strM36188ixm2);
                                                    if (matcher.matches()) {
                                                        strGroup3 = matcher.group(1);
                                                        if (strGroup3 != null) {
                                                            throw r47;
                                                        }
                                                        f6 = Float.parseFloat(strGroup3) / 100.0f;
                                                        strGroup4 = matcher.group(2);
                                                        if (strGroup4 != null) {
                                                            throw r47;
                                                        }
                                                        f3 = f6;
                                                        f4 = Float.parseFloat(strGroup4) / 100.0f;
                                                    } else {
                                                        if (matcher2.matches()) {
                                                            zzeg.m34738ixm("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strM29826DjtfZs)));
                                                        } else if (r18 == 0) {
                                                            zzeg.m34738ixm("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strM29826DjtfZs)));
                                                        } else {
                                                            strGroup = matcher2.group(1);
                                                            if (strGroup != null) {
                                                                throw r47;
                                                            }
                                                            i5 = Integer.parseInt(strGroup);
                                                            strGroup2 = matcher2.group(2);
                                                            if (strGroup2 != null) {
                                                                throw r47;
                                                            }
                                                            int i19 = Integer.parseInt(strGroup2);
                                                            float f13 = i5 / r18.f27734zyhKqkFVOX;
                                                            f4 = i19 / r18.f27733EcrQTnpuWeUzy;
                                                            f3 = f13;
                                                        }
                                                        zzaomVar = r47;
                                                    }
                                                } else {
                                                    f3 = 1.0f;
                                                    f4 = 1.0f;
                                                }
                                                strM36188ixm3 = zzft.m36188ixm(xmlPullParserNewPullParser, "displayAlign");
                                                if (strM36188ixm3 != null) {
                                                    strM37360zyhKqkFVOX2 = zzgss.m37360zyhKqkFVOX(strM36188ixm3);
                                                    iHashCode2 = strM37360zyhKqkFVOX2.hashCode();
                                                    if (iHashCode2 != -1364013995) {
                                                        if (iHashCode2 != 92734940) {
                                                            i3 = 0;
                                                            f5 = f;
                                                        } else {
                                                            f5 = f + f4;
                                                            i3 = 2;
                                                        }
                                                    } else if (strM37360zyhKqkFVOX2.equals("center")) {
                                                        f5 = f + (f4 / 2.0f);
                                                        i3 = 1;
                                                    } else {
                                                        i3 = 0;
                                                        f5 = f;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                    f5 = f;
                                                }
                                                float f14 = 1.0f / i8;
                                                strM36188ixm4 = zzft.m36188ixm(xmlPullParserNewPullParser, "writingMode");
                                                if (strM36188ixm4 != null) {
                                                    strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(strM36188ixm4);
                                                    iHashCode = strM37360zyhKqkFVOX.hashCode();
                                                    if (iHashCode != 3694) {
                                                        if (iHashCode != 3553396) {
                                                            if (iHashCode == 3553576) {
                                                                i4 = 1;
                                                            }
                                                        } else if (strM37360zyhKqkFVOX.equals("tblr")) {
                                                            i4 = 2;
                                                        }
                                                        i4 = Integer.MIN_VALUE;
                                                    } else if (strM37360zyhKqkFVOX.equals("tb")) {
                                                        i4 = 2;
                                                    } else {
                                                        i4 = Integer.MIN_VALUE;
                                                    }
                                                } else {
                                                    i4 = Integer.MIN_VALUE;
                                                }
                                                zzaomVar = new zzaom(strM36188ixm8, f2, f5, 0, i3, f3, f4, 1, f14, i4);
                                            }
                                            if (zzaomVar != 0) {
                                                map4 = map2;
                                                map4.put(zzaomVar.f27750zyhKqkFVOX, zzaomVar);
                                            } else {
                                                map4 = map2;
                                            }
                                            str8 = str16;
                                            map = map6;
                                            str13 = str6;
                                            str3 = str7;
                                        } else {
                                            String str18 = str13;
                                            HashMap map7 = map5;
                                            str3 = str14;
                                            str4 = str15;
                                            if (zzft.m36187EcrQTnpuWeUzy(xmlPullParserNewPullParser, str3)) {
                                                while (true) {
                                                    xmlPullParserNewPullParser.next();
                                                    str13 = str18;
                                                    if (!zzft.m36187EcrQTnpuWeUzy(xmlPullParserNewPullParser, str13) || (strM36188ixm = zzft.m36188ixm(xmlPullParserNewPullParser, "id")) == null) {
                                                        map = map7;
                                                    } else {
                                                        map = map7;
                                                        map.put(strM36188ixm, xmlPullParserNewPullParser.nextText());
                                                    }
                                                    if (!zzft.m36189zyhKqkFVOX(xmlPullParserNewPullParser, str3)) {
                                                        str18 = str13;
                                                        map7 = map;
                                                    }
                                                }
                                            } else {
                                                map = map7;
                                                str13 = str18;
                                            }
                                        }
                                        if (zzft.m36189zyhKqkFVOX(xmlPullParserNewPullParser, str8)) {
                                            zzaojVar2 = zzaojVar4;
                                            arrayDeque = arrayDeque2;
                                        } else {
                                            str14 = str3;
                                            map5 = map;
                                            str15 = str4;
                                            str16 = str8;
                                            str11 = str11;
                                        }
                                    }
                                    str8 = str16;
                                    if (zzft.m36189zyhKqkFVOX(xmlPullParserNewPullParser, str8)) {
                                        zzaojVar2 = zzaojVar4;
                                        arrayDeque = arrayDeque2;
                                    } else {
                                        str14 = str3;
                                        map5 = map;
                                        str15 = str4;
                                        str16 = str8;
                                        str11 = str11;
                                    }
                                }
                            } else {
                                str11 = str11;
                                map = map5;
                                Object obj3 = "region";
                                try {
                                    int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                    zzaoo zzaooVarM29818RSAaYb2 = m29818RSAaYb(xmlPullParserNewPullParser, r47);
                                    int i20 = 0;
                                    String str19 = str;
                                    long jM29821qkFVOXoBRSAaY = -9223372036854775807L;
                                    long jM29821qkFVOXoBRSAaY2 = -9223372036854775807L;
                                    long jM29821qkFVOXoBRSAaY3 = -9223372036854775807L;
                                    String[] strArr = null;
                                    String strSubstring = null;
                                    while (i20 < attributeCount) {
                                        String attributeName = xmlPullParserNewPullParser.getAttributeName(i20);
                                        String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i20);
                                        switch (attributeName.hashCode()) {
                                            case -934795532:
                                                zzaojVar2 = zzaojVar4;
                                                obj = obj3;
                                                if (attributeName.equals(obj) && map4.containsKey(attributeValue6)) {
                                                    str19 = attributeValue6;
                                                }
                                                try {
                                                    i20++;
                                                    obj3 = obj;
                                                    zzaojVar4 = zzaojVar2;
                                                } catch (zzanh e) {
                                                    e = e;
                                                    arrayDeque = arrayDeque2;
                                                    zzeg.m34737RSAaYb("TtmlParser", "Suppressing parser error", e);
                                                    zzaojVar4 = zzaojVar2;
                                                    i7 = 1;
                                                    xmlPullParserNewPullParser.next();
                                                    eventType = xmlPullParserNewPullParser.getEventType();
                                                    arrayDeque2 = arrayDeque;
                                                    map5 = map;
                                                    str9 = str;
                                                    zzaojVar3 = zzaojVar;
                                                    str10 = str2;
                                                    str11 = str11;
                                                    obj2 = null;
                                                    r18 = r18;
                                                }
                                                break;
                                            case 99841:
                                                zzaojVar2 = zzaojVar4;
                                                if (attributeName.equals("dur")) {
                                                    jM29821qkFVOXoBRSAaY3 = m29821qkFVOXoBRSAaY(attributeValue6, zzaojVar2);
                                                }
                                                obj = obj3;
                                                i20++;
                                                obj3 = obj;
                                                zzaojVar4 = zzaojVar2;
                                                break;
                                            case 100571:
                                                zzaojVar2 = zzaojVar4;
                                                if (attributeName.equals("end")) {
                                                    jM29821qkFVOXoBRSAaY = m29821qkFVOXoBRSAaY(attributeValue6, zzaojVar2);
                                                }
                                                obj = obj3;
                                                i20++;
                                                obj3 = obj;
                                                zzaojVar4 = zzaojVar2;
                                                break;
                                            case 93616297:
                                                if (attributeName.equals("begin")) {
                                                    zzaojVar2 = zzaojVar4;
                                                    jM29821qkFVOXoBRSAaY2 = m29821qkFVOXoBRSAaY(attributeValue6, zzaojVar2);
                                                } else {
                                                    zzaojVar2 = zzaojVar4;
                                                }
                                                obj = obj3;
                                                i20++;
                                                obj3 = obj;
                                                zzaojVar4 = zzaojVar2;
                                                break;
                                            case 109780401:
                                                if (attributeName.equals("style")) {
                                                    String[] strArrM29819ixm2 = m29819ixm(attributeValue6);
                                                    if (strArrM29819ixm2.length > 0) {
                                                        strArr = strArrM29819ixm2;
                                                    }
                                                }
                                                zzaojVar2 = zzaojVar4;
                                                obj = obj3;
                                                i20++;
                                                obj3 = obj;
                                                zzaojVar4 = zzaojVar2;
                                                break;
                                            case 1292595405:
                                                if (attributeName.equals("backgroundImage")) {
                                                    try {
                                                        if (attributeValue6.startsWith("#")) {
                                                            strSubstring = attributeValue6.substring(1);
                                                        }
                                                    } catch (zzanh e2) {
                                                        e = e2;
                                                        zzaojVar2 = zzaojVar4;
                                                        arrayDeque = arrayDeque2;
                                                        zzeg.m34737RSAaYb("TtmlParser", "Suppressing parser error", e);
                                                        zzaojVar4 = zzaojVar2;
                                                        i7 = 1;
                                                        xmlPullParserNewPullParser.next();
                                                        eventType = xmlPullParserNewPullParser.getEventType();
                                                        arrayDeque2 = arrayDeque;
                                                        map5 = map;
                                                        str9 = str;
                                                        zzaojVar3 = zzaojVar;
                                                        str10 = str2;
                                                        str11 = str11;
                                                        obj2 = null;
                                                        r18 = r18;
                                                    }
                                                }
                                                zzaojVar2 = zzaojVar4;
                                                obj = obj3;
                                                i20++;
                                                obj3 = obj;
                                                zzaojVar4 = zzaojVar2;
                                                break;
                                            default:
                                                zzaojVar2 = zzaojVar4;
                                                obj = obj3;
                                                i20++;
                                                obj3 = obj;
                                                zzaojVar4 = zzaojVar2;
                                                break;
                                        }
                                    }
                                    zzaojVar2 = zzaojVar4;
                                    if (zzaoiVar3 != null) {
                                        zzaoiVar = zzaoiVar3;
                                        long j2 = zzaoiVar.f27719RSAaYb;
                                        if (j2 == -9223372036854775807L) {
                                            zzaoiVar2 = zzaoiVar;
                                        } else {
                                            jM29821qkFVOXoBRSAaY2 = jM29821qkFVOXoBRSAaY2 != -9223372036854775807L ? jM29821qkFVOXoBRSAaY2 + j2 : -9223372036854775807L;
                                            if (jM29821qkFVOXoBRSAaY != -9223372036854775807L) {
                                                jM29821qkFVOXoBRSAaY += j2;
                                                zzaoiVar2 = zzaoiVar;
                                            } else {
                                                zzaoiVar2 = zzaoiVar;
                                                jM29821qkFVOXoBRSAaY = -9223372036854775807L;
                                            }
                                        }
                                    } else {
                                        zzaoiVar = zzaoiVar3;
                                        zzaoiVar2 = null;
                                    }
                                    if (jM29821qkFVOXoBRSAaY != -9223372036854775807L) {
                                        j = jM29821qkFVOXoBRSAaY;
                                    } else {
                                        if (jM29821qkFVOXoBRSAaY3 != -9223372036854775807L) {
                                            jM29821qkFVOXoBRSAaY = jM29821qkFVOXoBRSAaY2 + jM29821qkFVOXoBRSAaY3;
                                        } else {
                                            if (zzaoiVar2 != null) {
                                                jM29821qkFVOXoBRSAaY = zzaoiVar2.f27729oBRSAaY;
                                                if (jM29821qkFVOXoBRSAaY != -9223372036854775807L) {
                                                }
                                            }
                                            j = -9223372036854775807L;
                                        }
                                        j = jM29821qkFVOXoBRSAaY;
                                    }
                                    zzaoi zzaoiVarM29805EcrQTnpuWeUzy = zzaoi.m29805EcrQTnpuWeUzy(xmlPullParserNewPullParser.getName(), jM29821qkFVOXoBRSAaY2, j, zzaooVarM29818RSAaYb2, strArr, str19, strSubstring, zzaoiVar2);
                                    arrayDeque = arrayDeque2;
                                    try {
                                        arrayDeque.push(zzaoiVarM29805EcrQTnpuWeUzy);
                                        if (zzaoiVar != null) {
                                            zzaoiVar.m29808RSAaYb(zzaoiVarM29805EcrQTnpuWeUzy);
                                        }
                                    } catch (zzanh e3) {
                                        e = e3;
                                        zzeg.m34737RSAaYb("TtmlParser", "Suppressing parser error", e);
                                        zzaojVar4 = zzaojVar2;
                                        i7 = 1;
                                    }
                                } catch (zzanh e4) {
                                    e = e4;
                                }
                            }
                            zzaojVar4 = zzaojVar2;
                            r17 = r18;
                            i8 = i8;
                        } else {
                            String name2 = xmlPullParserNewPullParser.getName();
                            StringBuilder sb = new StringBuilder(String.valueOf(name2).length() + 26);
                            sb.append(str11);
                            sb.append(name2);
                            zzeg.m34736EcrQTnpuWeUzy("TtmlParser", sb.toString());
                            str11 = str11;
                            map = map5;
                            arrayDeque = arrayDeque2;
                        }
                        i7 = 1;
                    } else {
                        str2 = str10;
                        str11 = str11;
                        arrayDeque = arrayDeque2;
                        zzaojVar = zzaojVar3;
                        zzaopVar = zzaopVar;
                        i7 = i7;
                        map = map5;
                        if (eventType != 4) {
                            r17 = r18;
                            if (eventType == 3) {
                                if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                    zzaoi zzaoiVar4 = (zzaoi) arrayDeque.peek();
                                    if (zzaoiVar4 == null) {
                                        throw null;
                                    }
                                    zzaopVar = new zzaop(zzaoiVar4, map3, map4, map);
                                } else {
                                    zzaopVar = zzaopVar;
                                }
                                arrayDeque.pop();
                                r18 = r18;
                            }
                            i7 = i7;
                        } else {
                            if (zzaoiVar3 == null) {
                                throw null;
                            }
                            zzaoiVar3.m29808RSAaYb(zzaoi.m29807zyhKqkFVOX(xmlPullParserNewPullParser.getText()));
                            r17 = r18;
                        }
                    }
                    zzaopVar = zzaopVar;
                    r18 = r17;
                    i7 = i7;
                } else {
                    str = str9;
                    str2 = str10;
                    str11 = str11;
                    map = map5;
                    arrayDeque = arrayDeque2;
                    zzaojVar = zzaojVar3;
                    zzaopVar = zzaopVar;
                    i7 = i7;
                    if (eventType == 2) {
                        i7++;
                    } else {
                        r17 = r18;
                        if (eventType == 3) {
                            i7--;
                        }
                        zzaopVar = zzaopVar;
                        r18 = r17;
                        i7 = i7;
                    }
                    zzaopVar = zzaopVar;
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                arrayDeque2 = arrayDeque;
                map5 = map;
                str9 = str;
                zzaojVar3 = zzaojVar;
                str10 = str2;
                str11 = str11;
                obj2 = null;
                r18 = r18;
            }
            zzaop zzaopVar2 = zzaopVar;
            if (zzaopVar2 != null) {
                return zzaopVar2;
            }
            throw null;
        } catch (IOException e5) {
            throw new IllegalStateException("Unexpected error when reading input.", e5);
        } catch (XmlPullParserException e6) {
            throw new IllegalStateException(GbCuehJmsKna.FJbYU, e6);
        }
    }
}
