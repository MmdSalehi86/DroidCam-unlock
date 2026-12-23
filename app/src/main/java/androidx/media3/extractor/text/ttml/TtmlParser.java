package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ColorParser;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.XmlPullParserUtil;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import androidx.media3.extractor.text.LegacySubtitleUtil;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.Yk;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public final class TtmlParser implements SubtitleParser {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final XmlPullParserFactory f12925zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Pattern f12917EcrQTnpuWeUzy = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Pattern f12920ixm = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f12918RSAaYb = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Pattern f12924oBRSAaY = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Pattern f12922jtfZsNJMlC = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Pattern f12923qkFVOXoBRSAaY = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Pattern f12921puWeUzyhK = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final FrameAndTickRate f12919lCixm = new FrameAndTickRate(30.0f, 1, 1);

    public static final class FrameAndTickRate {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12926EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12927ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final float f12928zyhKqkFVOX;

        public FrameAndTickRate(float f, int i, int i2) {
            this.f12928zyhKqkFVOX = f;
            this.f12926EcrQTnpuWeUzy = i;
            this.f12927ixm = i2;
        }
    }

    public static final class TtsExtent {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12929EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12930zyhKqkFVOX;

        public TtsExtent(int i, int i2) {
            this.f12930zyhKqkFVOX = i;
            this.f12929EcrQTnpuWeUzy = i2;
        }
    }

    public TtmlParser() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f12925zyhKqkFVOX = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static TtmlNode m12976DjtfZs(XmlPullParser xmlPullParser, TtmlNode ttmlNode, Map map, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser2.getAttributeCount();
        String strSubstring = null;
        TtmlStyle ttmlStyleM12981RSAaYbLdHgwGP = m12981RSAaYbLdHgwGP(xmlPullParser2, null);
        long jM12989zyhKqkFVOX = -9223372036854775807L;
        long jM12989zyhKqkFVOX2 = -9223372036854775807L;
        long jM12989zyhKqkFVOX3 = -9223372036854775807L;
        String[] strArr = null;
        String str = "";
        int i = 0;
        while (i < attributeCount) {
            String attributeName = xmlPullParser2.getAttributeName(i);
            int i2 = attributeCount;
            String attributeValue = xmlPullParser2.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i++;
                    xmlPullParser2 = xmlPullParser;
                    attributeCount = i2;
                    break;
                case "dur":
                    jM12989zyhKqkFVOX3 = m12989zyhKqkFVOX(attributeValue, frameAndTickRate);
                    break;
                case "end":
                    jM12989zyhKqkFVOX2 = m12989zyhKqkFVOX(attributeValue, frameAndTickRate);
                    break;
                case "begin":
                    jM12989zyhKqkFVOX = m12989zyhKqkFVOX(attributeValue, frameAndTickRate);
                    break;
                case "style":
                    String[] strArrM12979EcrQTnpuWeU = m12979EcrQTnpuWeU(attributeValue);
                    if (strArrM12979EcrQTnpuWeU.length > 0) {
                        strArr = strArrM12979EcrQTnpuWeU;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i++;
            xmlPullParser2 = xmlPullParser;
            attributeCount = i2;
        }
        if (ttmlNode != null) {
            long j = ttmlNode.f12906RSAaYb;
            if (j != -9223372036854775807L) {
                if (jM12989zyhKqkFVOX != -9223372036854775807L) {
                    jM12989zyhKqkFVOX += j;
                }
                if (jM12989zyhKqkFVOX2 != -9223372036854775807L) {
                    jM12989zyhKqkFVOX2 += j;
                }
            }
        }
        long j2 = jM12989zyhKqkFVOX;
        if (jM12989zyhKqkFVOX2 == -9223372036854775807L) {
            if (jM12989zyhKqkFVOX3 != -9223372036854775807L) {
                jM12989zyhKqkFVOX2 = j2 + jM12989zyhKqkFVOX3;
            } else if (ttmlNode != null) {
                long j3 = ttmlNode.f12916oBRSAaY;
                if (j3 != -9223372036854775807L) {
                    jM12989zyhKqkFVOX2 = j3;
                }
            }
        }
        return TtmlNode.m12961ixm(xmlPullParser.getName(), j2, jM12989zyhKqkFVOX2, ttmlStyleM12981RSAaYbLdHgwGP, strArr, str, strSubstring, ttmlNode);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static TtmlStyle m12977RSAaYb(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Map m12978fZsNJMl(XmlPullParser xmlPullParser, Map map, int i, TtsExtent ttsExtent, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m8435oBRSAaY(xmlPullParser, "style")) {
                String strM8434zyhKqkFVOX = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, "style");
                TtmlStyle ttmlStyleM12981RSAaYbLdHgwGP = m12981RSAaYbLdHgwGP(xmlPullParser, new TtmlStyle());
                if (strM8434zyhKqkFVOX != null) {
                    for (String str : m12979EcrQTnpuWeU(strM8434zyhKqkFVOX)) {
                        ttmlStyleM12981RSAaYbLdHgwGP.m13021zyhKqkFVOX((TtmlStyle) map.get(str));
                    }
                }
                String strM13028qkFVOXoBRSAaY = ttmlStyleM12981RSAaYbLdHgwGP.m13028qkFVOXoBRSAaY();
                if (strM13028qkFVOXoBRSAaY != null) {
                    map.put(strM13028qkFVOXoBRSAaY, ttmlStyleM12981RSAaYbLdHgwGP);
                }
            } else if (XmlPullParserUtil.m8435oBRSAaY(xmlPullParser, "region")) {
                TtmlRegion ttmlRegionM12982qkFVOXoB = m12982qkFVOXoB(xmlPullParser, i, ttsExtent);
                if (ttmlRegionM12982qkFVOXoB != null) {
                    map2.put(ttmlRegionM12982qkFVOXoB.f12937zyhKqkFVOX, ttmlRegionM12982qkFVOXoB);
                }
            } else if (XmlPullParserUtil.m8435oBRSAaY(xmlPullParser, "metadata")) {
                m12984YbLdHgwGPDjtfZsN(xmlPullParser, map3);
            }
        } while (!XmlPullParserUtil.m8433ixm(xmlPullParser, "head"));
        return map;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static String[] m12979EcrQTnpuWeU(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : Util.m8412DjtfZsNJ(strTrim, "\\s+");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static FrameAndTickRate m12980lCixm(XmlPullParser xmlPullParser) {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrM8412DjtfZsNJ = Util.m8412DjtfZsNJ(attributeValue2, " ");
            Assertions.m8057EcrQTnpuWeUzy(strArrM8412DjtfZsNJ.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f = Integer.parseInt(strArrM8412DjtfZsNJ[0]) / Integer.parseInt(strArrM8412DjtfZsNJ[1]);
        } else {
            f = 1.0f;
        }
        FrameAndTickRate frameAndTickRate = f12919lCixm;
        int i2 = frameAndTickRate.f12926EcrQTnpuWeUzy;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = frameAndTickRate.f12927ixm;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new FrameAndTickRate(i * f, i2, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:45:0x0166  */
    /* JADX WARN: Code duplicated, block: B:66:0x01af  */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static TtmlRegion m12982qkFVOXoB(XmlPullParser xmlPullParser, int i, TtsExtent ttsExtent) {
        float f;
        float f2;
        float f3;
        float f4;
        int i2;
        float f5;
        int i3;
        String strM8434zyhKqkFVOX = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, "id");
        if (strM8434zyhKqkFVOX == null) {
            return null;
        }
        String strM8434zyhKqkFVOX2 = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, "origin");
        if (strM8434zyhKqkFVOX2 == null) {
            Log.m8166puWeUzyhK("TtmlParser", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f12922jtfZsNJMlC;
        Matcher matcher = pattern.matcher(strM8434zyhKqkFVOX2);
        Pattern pattern2 = f12923qkFVOXoBRSAaY;
        Matcher matcher2 = pattern2.matcher(strM8434zyhKqkFVOX2);
        int i4 = 2;
        if (matcher.matches()) {
            try {
                f = Float.parseFloat((String) Assertions.m8066oBRSAaY(matcher.group(1))) / 100.0f;
                f2 = Float.parseFloat((String) Assertions.m8066oBRSAaY(matcher.group(2))) / 100.0f;
            } catch (NumberFormatException unused) {
                Log.m8166puWeUzyhK("TtmlParser", "Ignoring region with malformed origin: " + strM8434zyhKqkFVOX2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                Log.m8166puWeUzyhK("TtmlParser", "Ignoring region with unsupported origin: " + strM8434zyhKqkFVOX2);
                return null;
            }
            if (ttsExtent == null) {
                Log.m8166puWeUzyhK("TtmlParser", "Ignoring region with missing tts:extent: " + strM8434zyhKqkFVOX2);
                return null;
            }
            try {
                int i5 = Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher2.group(1)));
                int i6 = Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher2.group(2)));
                float f6 = i5 / ttsExtent.f12930zyhKqkFVOX;
                float f7 = i6 / ttsExtent.f12929EcrQTnpuWeUzy;
                f = f6;
                f2 = f7;
            } catch (NumberFormatException unused2) {
                Log.m8166puWeUzyhK("TtmlParser", "Ignoring region with malformed origin: " + strM8434zyhKqkFVOX2);
                return null;
            }
        }
        String strM8434zyhKqkFVOX3 = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, "extent");
        if (strM8434zyhKqkFVOX3 == null) {
            Log.m8166puWeUzyhK("TtmlParser", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strM8434zyhKqkFVOX3);
        Matcher matcher4 = pattern2.matcher(strM8434zyhKqkFVOX3);
        if (matcher3.matches()) {
            try {
                f3 = Float.parseFloat((String) Assertions.m8066oBRSAaY(matcher3.group(1))) / 100.0f;
                f4 = Float.parseFloat((String) Assertions.m8066oBRSAaY(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                Log.m8166puWeUzyhK("TtmlParser", "Ignoring region with malformed extent: " + strM8434zyhKqkFVOX2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                Log.m8166puWeUzyhK("TtmlParser", "Ignoring region with unsupported extent: " + strM8434zyhKqkFVOX2);
                return null;
            }
            if (ttsExtent == null) {
                Log.m8166puWeUzyhK("TtmlParser", "Ignoring region with missing tts:extent: " + strM8434zyhKqkFVOX2);
                return null;
            }
            try {
                int i7 = Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher4.group(1)));
                int i8 = Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher4.group(2)));
                float f8 = i7 / ttsExtent.f12930zyhKqkFVOX;
                f4 = i8 / ttsExtent.f12929EcrQTnpuWeUzy;
                f3 = f8;
            } catch (NumberFormatException unused4) {
                Log.m8166puWeUzyhK("TtmlParser", "Ignoring region with malformed extent: " + strM8434zyhKqkFVOX2);
                return null;
            }
        }
        float f9 = f4;
        String strM8434zyhKqkFVOX4 = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, "displayAlign");
        if (strM8434zyhKqkFVOX4 != null) {
            String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(strM8434zyhKqkFVOX4);
            strM25456oBRSAaY.getClass();
            if (strM25456oBRSAaY.equals("center")) {
                f5 = f2 + (f9 / 2.0f);
                i2 = 1;
            } else if (strM25456oBRSAaY.equals("after")) {
                f5 = f2 + f9;
                i2 = 2;
            } else {
                i2 = 0;
                f5 = f2;
            }
        } else {
            i2 = 0;
            f5 = f2;
        }
        float f10 = 1.0f / i;
        String strM8434zyhKqkFVOX5 = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, "writingMode");
        if (strM8434zyhKqkFVOX5 != null) {
            String strM25456oBRSAaY2 = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(strM8434zyhKqkFVOX5);
            strM25456oBRSAaY2.getClass();
            switch (strM25456oBRSAaY2) {
                case "tb":
                case "tblr":
                    i3 = i4;
                    break;
                case "tbrl":
                    i3 = 1;
                    break;
                default:
                    i4 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                    i3 = i4;
                    break;
            }
        } else {
            i4 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            i3 = i4;
        }
        return new TtmlRegion(strM8434zyhKqkFVOX, f, f5, 0, i2, f3, f9, 1, f10, i3);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m12983puWeUzyhK(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] strArrM8412DjtfZsNJ = Util.m8412DjtfZsNJ(str, "\\s+");
        if (strArrM8412DjtfZsNJ.length == 1) {
            matcher = f12918RSAaYb.matcher(str);
        } else {
            if (strArrM8412DjtfZsNJ.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrM8412DjtfZsNJ.length + ".");
            }
            matcher = f12918RSAaYb.matcher(strArrM8412DjtfZsNJ[1]);
            Log.m8166puWeUzyhK("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) Assertions.m8066oBRSAaY(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                ttmlStyle.m13019EcrQTnpuWeUz(3);
                break;
            case "em":
                ttmlStyle.m13019EcrQTnpuWeUz(2);
                break;
            case "px":
                ttmlStyle.m13019EcrQTnpuWeUz(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
        }
        ttmlStyle.m13033hKqkFVOX(Float.parseFloat((String) Assertions.m8066oBRSAaY(matcher.group(1))));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m12984YbLdHgwGPDjtfZsN(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strM8434zyhKqkFVOX;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m8435oBRSAaY(xmlPullParser, "image") && (strM8434zyhKqkFVOX = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, "id")) != null) {
                map.put(strM8434zyhKqkFVOX, xmlPullParser.nextText());
            }
        } while (!XmlPullParserUtil.m8433ixm(xmlPullParser, "metadata"));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static float m12985zyhKq(String str) {
        Matcher matcher = f12924oBRSAaY.matcher(str);
        if (!matcher.matches()) {
            Log.m8166puWeUzyhK("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) Assertions.m8066oBRSAaY(matcher.group(1)))));
        } catch (NumberFormatException e) {
            Log.m8164lCixm("TtmlParser", "Failed to parse shear: " + str, e);
            return Float.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Layout.Alignment m12986jtfZsNJMlC(String str) {
        String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(str);
        strM25456oBRSAaY.getClass();
        switch (strM25456oBRSAaY) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m12987qkFVOXoBRSAaY(XmlPullParser xmlPullParser, int i) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i;
        }
        Matcher matcher = f12921puWeUzyhK.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.m8166puWeUzyhK("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i;
        }
        boolean z = true;
        try {
            int i2 = Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher.group(1)));
            int i3 = Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher.group(2)));
            if (i2 == 0 || i3 == 0) {
                z = false;
            }
            Assertions.m8057EcrQTnpuWeUzy(z, "Invalid cell resolution " + i2 + " " + i3);
            return i3;
        } catch (NumberFormatException unused) {
            Log.m8166puWeUzyhK("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i;
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static TtsExtent m12988OXoBRSAaYbL(XmlPullParser xmlPullParser) {
        String strM8434zyhKqkFVOX = XmlPullParserUtil.m8434zyhKqkFVOX(xmlPullParser, "extent");
        if (strM8434zyhKqkFVOX == null) {
            return null;
        }
        Matcher matcher = f12923qkFVOXoBRSAaY.matcher(strM8434zyhKqkFVOX);
        if (!matcher.matches()) {
            Log.m8166puWeUzyhK("TtmlParser", "Ignoring non-pixel tts extent: " + strM8434zyhKqkFVOX);
            return null;
        }
        try {
            return new TtsExtent(Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher.group(1))), Integer.parseInt((String) Assertions.m8066oBRSAaY(matcher.group(2))));
        } catch (NumberFormatException unused) {
            Log.m8166puWeUzyhK("TtmlParser", "Ignoring malformed tts extent: " + strM8434zyhKqkFVOX);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static long m12989zyhKqkFVOX(String str, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        double d;
        double d2;
        Matcher matcher = f12917EcrQTnpuWeUzy.matcher(str);
        if (matcher.matches()) {
            double d3 = (Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(1))) * 3600) + (Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(2))) * 60) + Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d4 = d3 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d5 = d4 + (strGroup2 != null ? Long.parseLong(strGroup2) / frameAndTickRate.f12928zyhKqkFVOX : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d5 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) frameAndTickRate.f12926EcrQTnpuWeUzy)) / ((double) frameAndTickRate.f12928zyhKqkFVOX) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f12920ixm.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
        double d6 = Double.parseDouble((String) Assertions.m8066oBRSAaY(matcher2.group(1)));
        String str2 = (String) Assertions.m8066oBRSAaY(matcher2.group(2));
        str2.getClass();
        switch (str2) {
            case "f":
                d = frameAndTickRate.f12928zyhKqkFVOX;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            case "h":
                d2 = 3600.0d;
                break;
            case "m":
                d2 = 60.0d;
                break;
            case "t":
                d = frameAndTickRate.f12927ixm;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            case "ms":
                d = 1000.0d;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            default:
                return (long) (d6 * 1000000.0d);
        }
        d6 *= d2;
        return (long) (d6 * 1000000.0d);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m12990oBRSAaY(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public /* synthetic */ void reset() {
        Yk.m19416EcrQTnpuWeUzy(this);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Subtitle mo12792EcrQTnpuWeUzy(byte[] bArr, int i, int i2) {
        char c;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f12925zyhKqkFVOX.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new TtmlRegion(""));
            TtmlSubtitle ttmlSubtitle = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = 0;
            int iM12987qkFVOXoBRSAaY = 15;
            FrameAndTickRate frameAndTickRateM12980lCixm = f12919lCixm;
            TtsExtent ttsExtentM12988OXoBRSAaYbL = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i3 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            frameAndTickRateM12980lCixm = m12980lCixm(xmlPullParserNewPullParser);
                            c = 15;
                            iM12987qkFVOXoBRSAaY = m12987qkFVOXoBRSAaY(xmlPullParserNewPullParser, 15);
                            ttsExtentM12988OXoBRSAaYbL = m12988OXoBRSAaYbL(xmlPullParserNewPullParser);
                        } else {
                            c = 15;
                        }
                        FrameAndTickRate frameAndTickRate = frameAndTickRateM12980lCixm;
                        TtsExtent ttsExtent = ttsExtentM12988OXoBRSAaYbL;
                        int i4 = iM12987qkFVOXoBRSAaY;
                        if (m12990oBRSAaY(name)) {
                            if ("head".equals(name)) {
                                m12978fZsNJMl(xmlPullParserNewPullParser, map, i4, ttsExtent, map2, map3);
                            } else {
                                try {
                                    TtmlNode ttmlNodeM12976DjtfZs = m12976DjtfZs(xmlPullParserNewPullParser, ttmlNode, map2, frameAndTickRate);
                                    arrayDeque.push(ttmlNodeM12976DjtfZs);
                                    if (ttmlNode != null) {
                                        ttmlNode.m12972zyhKqkFVOX(ttmlNodeM12976DjtfZs);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    Log.m8164lCixm("TtmlParser", "Suppressing parser error", e);
                                    i3++;
                                }
                            }
                            iM12987qkFVOXoBRSAaY = i4;
                            ttsExtentM12988OXoBRSAaYbL = ttsExtent;
                            frameAndTickRateM12980lCixm = frameAndTickRate;
                        } else {
                            Log.m8168jtfZsNJMlC("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i3++;
                        iM12987qkFVOXoBRSAaY = i4;
                        ttsExtentM12988OXoBRSAaYbL = ttsExtent;
                        frameAndTickRateM12980lCixm = frameAndTickRate;
                    } else {
                        c = 15;
                        if (eventType == 4) {
                            ((TtmlNode) Assertions.m8066oBRSAaY(ttmlNode)).m12972zyhKqkFVOX(TtmlNode.m12960RSAaYb(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                ttmlSubtitle = new TtmlSubtitle((TtmlNode) Assertions.m8066oBRSAaY((TtmlNode) arrayDeque.peek()), map, map2, map3);
                            }
                            arrayDeque.pop();
                        }
                    }
                } else if (eventType == 2) {
                    i3++;
                } else if (eventType == 3) {
                    i3--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (Subtitle) Assertions.m8066oBRSAaY(ttmlSubtitle);
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new IllegalStateException("Unable to decode source", e3);
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo12793ixm() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo12794zyhKqkFVOX(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        LegacySubtitleUtil.m12774ixm(mo12792EcrQTnpuWeUzy(bArr, i, i2), outputOptions, consumer);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static TtmlStyle m12981RSAaYbLdHgwGP(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
        byte b;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    b = !attributeName.equals("fontStyle") ? (byte) -1 : (byte) 0;
                    break;
                case -1224696685:
                    b = !attributeName.equals("fontFamily") ? (byte) -1 : (byte) 1;
                    break;
                case -1065511464:
                    b = !attributeName.equals(QoFXof.pnAfHXnl) ? (byte) -1 : (byte) 2;
                    break;
                case -879295043:
                    b = !attributeName.equals("textDecoration") ? (byte) -1 : (byte) 3;
                    break;
                case -734428249:
                    b = !attributeName.equals("fontWeight") ? (byte) -1 : (byte) 4;
                    break;
                case 3355:
                    b = !attributeName.equals("id") ? (byte) -1 : (byte) 5;
                    break;
                case 3511770:
                    b = !attributeName.equals("ruby") ? (byte) -1 : (byte) 6;
                    break;
                case 94842723:
                    b = !attributeName.equals("color") ? (byte) -1 : (byte) 7;
                    break;
                case 109403361:
                    b = !attributeName.equals("shear") ? (byte) -1 : (byte) 8;
                    break;
                case 110138194:
                    b = !attributeName.equals("textCombine") ? (byte) -1 : (byte) 9;
                    break;
                case 365601008:
                    b = !attributeName.equals("fontSize") ? (byte) -1 : (byte) 10;
                    break;
                case 921125321:
                    b = !attributeName.equals("textEmphasis") ? (byte) -1 : (byte) 11;
                    break;
                case 1115953443:
                    b = !attributeName.equals("rubyPosition") ? (byte) -1 : (byte) 12;
                    break;
                case 1287124693:
                    b = !attributeName.equals("backgroundColor") ? (byte) -1 : (byte) 13;
                    break;
                case 1754920356:
                    b = !attributeName.equals("multiRowAlign") ? (byte) -1 : (byte) 14;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    ttmlStyle = m12977RSAaYb(ttmlStyle).m13006RSAaY("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    ttmlStyle = m12977RSAaYb(ttmlStyle).m13025AaYbLdHgwGPDjtfZ(attributeValue);
                    break;
                case 2:
                    ttmlStyle = m12977RSAaYb(ttmlStyle).m13004EcrQTnpuWeU(m12986jtfZsNJMlC(attributeValue));
                    break;
                case 3:
                    String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(attributeValue);
                    strM25456oBRSAaY.getClass();
                    switch (strM25456oBRSAaY) {
                        case "nounderline":
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m13010eUzyhK(false);
                            break;
                        case "underline":
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m13010eUzyhK(true);
                            break;
                        case "nolinethrough":
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m13023LdHgwGPDjtfZsNJM(false);
                            break;
                        case "linethrough":
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m13023LdHgwGPDjtfZsNJM(true);
                            break;
                    }
                    break;
                case 4:
                    ttmlStyle = m12977RSAaYb(ttmlStyle).m13027xm("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 5:
                    if ("style".equals(xmlPullParser.getName())) {
                        ttmlStyle = m12977RSAaYb(ttmlStyle).m13005VOXoBRSAa(attributeValue);
                    }
                    break;
                case 6:
                    String strM25456oBRSAaY2 = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(attributeValue);
                    strM25456oBRSAaY2.getClass();
                    switch (strM25456oBRSAaY2) {
                        case "baseContainer":
                        case "base":
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m12999lCixm(2);
                            break;
                        case "container":
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m12999lCixm(1);
                            break;
                        case "delimiter":
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m12999lCixm(4);
                            break;
                        case "textContainer":
                        case "text":
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m12999lCixm(3);
                            break;
                    }
                    break;
                case 7:
                    ttmlStyle = m12977RSAaYb(ttmlStyle);
                    try {
                        ttmlStyle.m13012sNJMlCixm(ColorParser.m8087ixm(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        Log.m8166puWeUzyhK("TtmlParser", "Failed parsing color value: " + attributeValue);
                    }
                    break;
                case 8:
                    ttmlStyle = m12977RSAaYb(ttmlStyle).m13011ZsNJMlCixm(m12985zyhKq(attributeValue));
                    break;
                case 9:
                    String strM25456oBRSAaY3 = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(attributeValue);
                    strM25456oBRSAaY3.getClass();
                    if (!strM25456oBRSAaY3.equals("all")) {
                        if (strM25456oBRSAaY3.equals("none")) {
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m13016Cixm(false);
                        }
                    } else {
                        ttmlStyle = m12977RSAaYb(ttmlStyle).m13016Cixm(true);
                    }
                    break;
                case 10:
                    try {
                        ttmlStyle = m12977RSAaYb(ttmlStyle);
                        m12983puWeUzyhK(attributeValue, ttmlStyle);
                    } catch (SubtitleDecoderException unused2) {
                        Log.m8166puWeUzyhK("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                    }
                    break;
                case 11:
                    ttmlStyle = m12977RSAaYb(ttmlStyle).m13007XoBRSAaYbLdHgw(TextEmphasis.m12959zyhKqkFVOX(attributeValue));
                    break;
                case 12:
                    String strM25456oBRSAaY4 = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(attributeValue);
                    strM25456oBRSAaY4.getClass();
                    if (!strM25456oBRSAaY4.equals("before")) {
                        if (strM25456oBRSAaY4.equals("after")) {
                            ttmlStyle = m12977RSAaYb(ttmlStyle).m13008zyhKqkFVO(2);
                        }
                    } else {
                        ttmlStyle = m12977RSAaYb(ttmlStyle).m13008zyhKqkFVO(1);
                    }
                    break;
                case 13:
                    ttmlStyle = m12977RSAaYb(ttmlStyle);
                    try {
                        ttmlStyle.m13009lCixm(ColorParser.m8087ixm(attributeValue));
                    } catch (IllegalArgumentException unused3) {
                        Log.m8166puWeUzyhK("TtmlParser", "Failed parsing background value: " + attributeValue);
                    }
                    break;
                case 14:
                    ttmlStyle = m12977RSAaYb(ttmlStyle).m13032jtfZsNJMlC(m12986jtfZsNJMlC(attributeValue));
                    break;
            }
        }
        return ttmlStyle;
    }
}
