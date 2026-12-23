package androidx.media3.extractor.jpeg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.XmlPullParserUtil;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
final class XmpMotionPhotoDescriptionParser {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String[] f12066zyhKqkFVOX = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String[] f12064EcrQTnpuWeUzy = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String[] f12065ixm = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    private XmpMotionPhotoDescriptionParser() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static MotionPhotoDescription m12323EcrQTnpuWeUzy(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!XmlPullParserUtil.m8435oBRSAaY(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.m7662zyhKqkFVOX("Couldn't find xmp metadata", null);
        }
        TnpuWeUzyhK tnpuWeUzyhKM22168AaYbLdHgwGPDjtfZ = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        long jM12328oBRSAaY = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (XmlPullParserUtil.m8435oBRSAaY(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m12324RSAaYb(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM12328oBRSAaY = m12328oBRSAaY(xmlPullParserNewPullParser);
                tnpuWeUzyhKM22168AaYbLdHgwGPDjtfZ = m12325ixm(xmlPullParserNewPullParser);
            } else if (XmlPullParserUtil.m8435oBRSAaY(xmlPullParserNewPullParser, "Container:Directory")) {
                tnpuWeUzyhKM22168AaYbLdHgwGPDjtfZ = m12327jtfZsNJMlC(xmlPullParserNewPullParser, "Container", "Item");
            } else if (XmlPullParserUtil.m8435oBRSAaY(xmlPullParserNewPullParser, "GContainer:Directory")) {
                tnpuWeUzyhKM22168AaYbLdHgwGPDjtfZ = m12327jtfZsNJMlC(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!XmlPullParserUtil.m8433ixm(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (tnpuWeUzyhKM22168AaYbLdHgwGPDjtfZ.isEmpty()) {
            return null;
        }
        return new MotionPhotoDescription(jM12328oBRSAaY, tnpuWeUzyhKM22168AaYbLdHgwGPDjtfZ);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m12324RSAaYb(XmlPullParser xmlPullParser) {
        for (String str : f12066zyhKqkFVOX) {
            String strM8434zyhKqkFVOX = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, str);
            if (strM8434zyhKqkFVOX != null) {
                return Integer.parseInt(strM8434zyhKqkFVOX) == 1;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static TnpuWeUzyhK m12325ixm(XmlPullParser xmlPullParser) {
        for (String str : f12065ixm) {
            String strM8434zyhKqkFVOX = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, str);
            if (strM8434zyhKqkFVOX != null) {
                return TnpuWeUzyhK.m22161VOXoBRSAa(new MotionPhotoDescription.ContainerItem("image/jpeg", "Primary", 0L, 0L), new MotionPhotoDescription.ContainerItem("video/mp4", "MotionPhoto", Long.parseLong(strM8434zyhKqkFVOX), 0L));
            }
        }
        return TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static MotionPhotoDescription m12326zyhKqkFVOX(String str) {
        try {
            return m12323EcrQTnpuWeUzy(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            Log.m8166puWeUzyhK("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static TnpuWeUzyhK m12327jtfZsNJMlC(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m8435oBRSAaY(xmlPullParser, str3)) {
                String strM8434zyhKqkFVOX = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, str2 + ":Mime");
                String strM8434zyhKqkFVOX2 = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, str2 + ":Semantic");
                String strM8434zyhKqkFVOX3 = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, str2 + ":Length");
                String strM8434zyhKqkFVOX4 = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, str2 + ":Padding");
                if (strM8434zyhKqkFVOX == null || strM8434zyhKqkFVOX2 == null) {
                    return TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
                }
                zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new MotionPhotoDescription.ContainerItem(strM8434zyhKqkFVOX, strM8434zyhKqkFVOX2, strM8434zyhKqkFVOX3 != null ? Long.parseLong(strM8434zyhKqkFVOX3) : 0L, strM8434zyhKqkFVOX4 != null ? Long.parseLong(strM8434zyhKqkFVOX4) : 0L));
            }
        } while (!XmlPullParserUtil.m8433ixm(xmlPullParser, str4));
        return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m12328oBRSAaY(XmlPullParser xmlPullParser) {
        for (String str : f12064EcrQTnpuWeUzy) {
            String strM8434zyhKqkFVOX = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, str);
            if (strM8434zyhKqkFVOX != null) {
                long j = Long.parseLong(strM8434zyhKqkFVOX);
                if (j == -1) {
                    return -9223372036854775807L;
                }
                return j;
            }
        }
        return -9223372036854775807L;
    }
}
