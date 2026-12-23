package androidx.media3.extractor.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import com.dev47apps.obsdroidcam.Q;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class SsaStyle {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f12864EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Integer f12865RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int f12866fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f12867lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Integer f12868ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f12869puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f12870zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f12871jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f12872qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float f12873oBRSAaY;

    public static final class Format {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12874EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f12875RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int f12876fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int f12877lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12878ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int f12879puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12880zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int f12881YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f12882jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f12883qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f12884oBRSAaY;

        public Format(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f12880zyhKqkFVOX = i;
            this.f12874EcrQTnpuWeUzy = i2;
            this.f12878ixm = i3;
            this.f12875RSAaYb = i4;
            this.f12884oBRSAaY = i5;
            this.f12882jtfZsNJMlC = i6;
            this.f12883qkFVOXoBRSAaY = i7;
            this.f12879puWeUzyhK = i8;
            this.f12877lCixm = i9;
            this.f12876fZsNJMl = i10;
            this.f12881YbLdHgwGPDjtfZsN = i11;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Format m12948zyhKqkFVOX(String str) {
            byte b;
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(strArrSplit[i11].trim());
                strM25456oBRSAaY.getClass();
                switch (strM25456oBRSAaY.hashCode()) {
                    case -1178781136:
                        b = strM25456oBRSAaY.equals("italic") ? (byte) 0 : (byte) -1;
                        break;
                    case -1026963764:
                        b = strM25456oBRSAaY.equals("underline") ? (byte) 1 : (byte) -1;
                        break;
                    case -192095652:
                        b = strM25456oBRSAaY.equals(QoFXof.KyQrLHNRvMSep) ? (byte) 2 : (byte) -1;
                        break;
                    case -70925746:
                        b = strM25456oBRSAaY.equals("primarycolour") ? (byte) 3 : (byte) -1;
                        break;
                    case 3029637:
                        b = strM25456oBRSAaY.equals("bold") ? (byte) 4 : (byte) -1;
                        break;
                    case 3373707:
                        b = strM25456oBRSAaY.equals("name") ? (byte) 5 : (byte) -1;
                        break;
                    case 366554320:
                        b = strM25456oBRSAaY.equals("fontsize") ? (byte) 6 : (byte) -1;
                        break;
                    case 767321349:
                        b = strM25456oBRSAaY.equals("borderstyle") ? (byte) 7 : (byte) -1;
                        break;
                    case 1767875043:
                        b = strM25456oBRSAaY.equals("alignment") ? (byte) 8 : (byte) -1;
                        break;
                    case 1988365454:
                        b = strM25456oBRSAaY.equals("outlinecolour") ? (byte) 9 : (byte) -1;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        i7 = i11;
                        break;
                    case 1:
                        i8 = i11;
                        break;
                    case 2:
                        i9 = i11;
                        break;
                    case 3:
                        i3 = i11;
                        break;
                    case 4:
                        i6 = i11;
                        break;
                    case 5:
                        i = i11;
                        break;
                    case 6:
                        i5 = i11;
                        break;
                    case 7:
                        i10 = i11;
                        break;
                    case 8:
                        i2 = i11;
                        break;
                    case 9:
                        i4 = i11;
                        break;
                }
            }
            if (i != -1) {
                return new Format(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, strArrSplit.length);
            }
            return null;
        }
    }

    public static final class Overrides {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final PointF f12889EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12890zyhKqkFVOX;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Pattern f12886ixm = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final Pattern f12885RSAaYb = Pattern.compile(Util.m8341EcrQTnpuWeU("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final Pattern f12888oBRSAaY = Pattern.compile(Util.m8341EcrQTnpuWeU("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final Pattern f12887jtfZsNJMlC = Pattern.compile("\\\\an(\\d+)");

        public Overrides(int i, PointF pointF) {
            this.f12890zyhKqkFVOX = i;
            this.f12889EcrQTnpuWeUzy = pointF;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Overrides m12949EcrQTnpuWeUzy(String str) {
            Matcher matcher = f12886ixm.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String str2 = (String) Assertions.m8066oBRSAaY(matcher.group(1));
                try {
                    PointF pointFM12951ixm = m12951ixm(str2);
                    if (pointFM12951ixm != null) {
                        pointF = pointFM12951ixm;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iM12952zyhKqkFVOX = m12952zyhKqkFVOX(str2);
                    if (iM12952zyhKqkFVOX != -1) {
                        i = iM12952zyhKqkFVOX;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new Overrides(i, pointF);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static String m12950RSAaYb(String str) {
            return f12886ixm.matcher(str).replaceAll("");
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static PointF m12951ixm(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f12885RSAaYb.matcher(str);
            Matcher matcher2 = f12888oBRSAaY.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    Log.m8168jtfZsNJMlC("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) Assertions.m8066oBRSAaY(strGroup)).trim()), Float.parseFloat(((String) Assertions.m8066oBRSAaY(strGroup2)).trim()));
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m12952zyhKqkFVOX(String str) {
            Matcher matcher = f12887jtfZsNJMlC.matcher(str);
            if (matcher.find()) {
                return SsaStyle.m12947oBRSAaY((String) Assertions.m8066oBRSAaY(matcher.group(1)));
            }
            return -1;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaAlignment {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaBorderStyle {
    }

    public SsaStyle(String str, int i, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.f12870zyhKqkFVOX = str;
        this.f12864EcrQTnpuWeUzy = i;
        this.f12868ixm = num;
        this.f12865RSAaYb = num2;
        this.f12873oBRSAaY = f;
        this.f12871jtfZsNJMlC = z;
        this.f12872qkFVOXoBRSAaY = z2;
        this.f12869puWeUzyhK = z3;
        this.f12867lCixm = z4;
        this.f12866fZsNJMl = i2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static SsaStyle m12939EcrQTnpuWeUzy(String str, Format format) {
        Assertions.m8063zyhKqkFVOX(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i = format.f12881YbLdHgwGPDjtfZsN;
        if (length != i) {
            Log.m8166puWeUzyhK("SsaStyle", Util.m8341EcrQTnpuWeU("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[format.f12880zyhKqkFVOX].trim();
            int i2 = format.f12874EcrQTnpuWeUzy;
            int iM12947oBRSAaY = i2 != -1 ? m12947oBRSAaY(strArrSplit[i2].trim()) : -1;
            int i3 = format.f12878ixm;
            Integer numM12943puWeUzyhK = i3 != -1 ? m12943puWeUzyhK(strArrSplit[i3].trim()) : null;
            int i4 = format.f12875RSAaYb;
            Integer numM12943puWeUzyhK2 = i4 != -1 ? m12943puWeUzyhK(strArrSplit[i4].trim()) : null;
            int i5 = format.f12884oBRSAaY;
            float fM12941lCixm = i5 != -1 ? m12941lCixm(strArrSplit[i5].trim()) : -3.4028235E38f;
            int i6 = format.f12882jtfZsNJMlC;
            boolean z = i6 != -1 && m12945jtfZsNJMlC(strArrSplit[i6].trim());
            int i7 = format.f12883qkFVOXoBRSAaY;
            boolean z2 = i7 != -1 && m12945jtfZsNJMlC(strArrSplit[i7].trim());
            int i8 = format.f12879puWeUzyhK;
            boolean z3 = i8 != -1 && m12945jtfZsNJMlC(strArrSplit[i8].trim());
            int i9 = format.f12877lCixm;
            boolean z4 = i9 != -1 && m12945jtfZsNJMlC(strArrSplit[i9].trim());
            int i10 = format.f12876fZsNJMl;
            return new SsaStyle(strTrim, iM12947oBRSAaY, numM12943puWeUzyhK, numM12943puWeUzyhK2, fM12941lCixm, z, z2, z3, z4, i10 != -1 ? m12946qkFVOXoBRSAaY(strArrSplit[i10].trim()) : -1);
        } catch (RuntimeException e) {
            Log.m8164lCixm("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m12940RSAaYb(int i) {
        return i == 1 || i == 3;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static float m12941lCixm(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            Log.m8164lCixm("SsaStyle", "Failed to parse font size: '" + str + "'", e);
            return -3.4028235E38f;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m12942ixm(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Integer m12943puWeUzyhK(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            Assertions.m8063zyhKqkFVOX(j <= 4294967295L);
            return Integer.valueOf(Color.argb(Q.m18592RSAaYb(((j >> 24) & 255) ^ 255), Q.m18592RSAaYb(j & 255), Q.m18592RSAaYb((j >> 8) & 255), Q.m18592RSAaYb((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            Log.m8164lCixm("SsaStyle", "Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m12945jtfZsNJMlC(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            Log.m8164lCixm("SsaStyle", "Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m12946qkFVOXoBRSAaY(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (m12940RSAaYb(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        Log.m8166puWeUzyhK("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m12947oBRSAaY(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (m12942ixm(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        Log.m8166puWeUzyhK("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }
}
