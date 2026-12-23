package androidx.media3.common;

import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class MimeTypes {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final ArrayList f7603zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Pattern f7602EcrQTnpuWeUzy = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static final class CustomMimeType {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f7604EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f7605ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f7606zyhKqkFVOX;
    }

    public static final class Mp4aObjectType {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f7607EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f7608zyhKqkFVOX;

        public Mp4aObjectType(int i, int i2) {
            this.f7608zyhKqkFVOX = i;
            this.f7607EcrQTnpuWeUzy = i2;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m7659zyhKqkFVOX() {
            int i = this.f7607EcrQTnpuWeUzy;
            if (i == 2) {
                return 10;
            }
            if (i == 5) {
                return 11;
            }
            if (i == 29) {
                return 12;
            }
            if (i == 42) {
                return 16;
            }
            if (i != 22) {
                return i != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    private MimeTypes() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m7644EcrQTnpuWeUzy(String str) {
        int size = f7603zyhKqkFVOX.size();
        for (int i = 0; i < size; i++) {
            CustomMimeType customMimeType = (CustomMimeType) f7603zyhKqkFVOX.get(i);
            if (str.startsWith(customMimeType.f7604EcrQTnpuWeUzy)) {
                return customMimeType.f7606zyhKqkFVOX;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static boolean m7645DjtfZs(String str) {
        return "image".equals(m7657qkFVOXoBRSAaY(str)) || "application/x-image-uri".equals(str);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m7646RSAaYb(String str) {
        Mp4aObjectType mp4aObjectTypeM7656jtfZsNJMlC;
        String strM7658oBRSAaY = null;
        if (str == null) {
            return null;
        }
        String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(str.trim());
        if (strM25456oBRSAaY.startsWith("avc1") || strM25456oBRSAaY.startsWith("avc3")) {
            return "video/avc";
        }
        if (strM25456oBRSAaY.startsWith("hev1") || strM25456oBRSAaY.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strM25456oBRSAaY.startsWith("dvav") || strM25456oBRSAaY.startsWith("dva1") || strM25456oBRSAaY.startsWith("dvhe") || strM25456oBRSAaY.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strM25456oBRSAaY.startsWith("av01")) {
            return "video/av01";
        }
        if (strM25456oBRSAaY.startsWith("vp9") || strM25456oBRSAaY.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strM25456oBRSAaY.startsWith("vp8") || strM25456oBRSAaY.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strM25456oBRSAaY.startsWith("mp4a")) {
            if (strM25456oBRSAaY.startsWith("mp4a.") && (mp4aObjectTypeM7656jtfZsNJMlC = m7656jtfZsNJMlC(strM25456oBRSAaY)) != null) {
                strM7658oBRSAaY = m7658oBRSAaY(mp4aObjectTypeM7656jtfZsNJMlC.f7608zyhKqkFVOX);
            }
            return strM7658oBRSAaY == null ? "audio/mp4a-latm" : strM7658oBRSAaY;
        }
        if (strM25456oBRSAaY.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strM25456oBRSAaY.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strM25456oBRSAaY.startsWith("ac-3") || strM25456oBRSAaY.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strM25456oBRSAaY.startsWith("ec-3") || strM25456oBRSAaY.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strM25456oBRSAaY.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (strM25456oBRSAaY.startsWith("ac-4") || strM25456oBRSAaY.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strM25456oBRSAaY.startsWith("dtsc")) {
            return "audio/vnd.dts";
        }
        if (strM25456oBRSAaY.startsWith("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
        }
        if (strM25456oBRSAaY.startsWith("dtsh") || strM25456oBRSAaY.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strM25456oBRSAaY.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strM25456oBRSAaY.startsWith("opus")) {
            return "audio/opus";
        }
        if (strM25456oBRSAaY.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (strM25456oBRSAaY.startsWith("flac")) {
            return "audio/flac";
        }
        if (strM25456oBRSAaY.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        if (strM25456oBRSAaY.startsWith(SnuEYR.jxtszKrjkbWnA)) {
            return "text/vtt";
        }
        if (strM25456oBRSAaY.contains("cea708")) {
            return "application/cea-708";
        }
        return (strM25456oBRSAaY.contains("eia608") || strM25456oBRSAaY.contains("cea608")) ? "application/cea-608" : m7644EcrQTnpuWeUzy(strM25456oBRSAaY);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m7647fZsNJMl(String str) {
        return m7652puWeUzyhK(m7646RSAaYb(str));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m7648lCixm(String str) {
        int size = f7603zyhKqkFVOX.size();
        for (int i = 0; i < size; i++) {
            CustomMimeType customMimeType = (CustomMimeType) f7603zyhKqkFVOX.get(i);
            if (str.equals(customMimeType.f7606zyhKqkFVOX)) {
                return customMimeType.f7605ixm;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static String m7649RSAaYbLdHgwGP(String str) {
        if (str == null) {
            return null;
        }
        String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(str);
        strM25456oBRSAaY.getClass();
        switch (strM25456oBRSAaY) {
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return strM25456oBRSAaY;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m7650qkFVOXoB(String str) {
        return "text".equals(m7657qkFVOXoBRSAaY(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m7652puWeUzyhK(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m7654YbLdHgwGPDjtfZsN(str)) {
            return 1;
        }
        if (m7655zyhKq(str)) {
            return 2;
        }
        if (m7650qkFVOXoB(str)) {
            return 3;
        }
        if (m7645DjtfZs(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return m7648lCixm(str);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m7653zyhKqkFVOX(String str, String str2) {
        Mp4aObjectType mp4aObjectTypeM7656jtfZsNJMlC;
        int iM7659zyhKqkFVOX;
        if (str == null) {
            return false;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    b = 0;
                }
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    b = 1;
                }
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    b = 2;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    b = 3;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    b = 4;
                }
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    b = 5;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    b = 6;
                }
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    b = 7;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    b = 8;
                }
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    b = 9;
                }
                break;
            case 1903589369:
                if (str.equals(KLiisXuGtUW.tXwKAdzXhCGzX)) {
                    b = 10;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return true;
            case 3:
                return (str2 == null || (mp4aObjectTypeM7656jtfZsNJMlC = m7656jtfZsNJMlC(str2)) == null || (iM7659zyhKqkFVOX = mp4aObjectTypeM7656jtfZsNJMlC.m7659zyhKqkFVOX()) == 0 || iM7659zyhKqkFVOX == 16) ? false : true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m7654YbLdHgwGPDjtfZsN(String str) {
        return "audio".equals(m7657qkFVOXoBRSAaY(str));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static boolean m7655zyhKq(String str) {
        return "video".equals(m7657qkFVOXoBRSAaY(str));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Mp4aObjectType m7656jtfZsNJMlC(String str) {
        Matcher matcher = f7602EcrQTnpuWeUzy.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) Assertions.m8066oBRSAaY(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new Mp4aObjectType(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m7657qkFVOXoBRSAaY(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m7658oBRSAaY(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 221) {
            return "audio/vorbis";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i == 166) {
            return "audio/eac3";
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m7651ixm(String str, String str2) {
        Mp4aObjectType mp4aObjectTypeM7656jtfZsNJMlC;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    b = 0;
                }
                break;
            case -1365340241:
                if (str.equals("audio/vnd.dts.hd;profile=lbr")) {
                    b = 1;
                }
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    b = 2;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    b = 3;
                }
                break;
            case 187078296:
                if (str.equals(wpHIHuNE.LQNGHMyfUVlHomq)) {
                    b = 4;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    b = 5;
                }
                break;
            case 550520934:
                if (str.equals("audio/vnd.dts.uhd;profile=p2")) {
                    b = 6;
                }
                break;
            case 1504578661:
                if (str.equals(xBrkh.NkzY)) {
                    b = 7;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    b = 8;
                }
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    b = 9;
                }
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    b = 10;
                }
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    b = 11;
                }
                break;
        }
        switch (b) {
            case 0:
                return 18;
            case 1:
                return 8;
            case 2:
                return 7;
            case 3:
                if (str2 == null || (mp4aObjectTypeM7656jtfZsNJMlC = m7656jtfZsNJMlC(str2)) == null) {
                    return 0;
                }
                return mp4aObjectTypeM7656jtfZsNJMlC.m7659zyhKqkFVOX();
            case 4:
                return 5;
            case 5:
                return 17;
            case 6:
                return 30;
            case 7:
                return 6;
            case 8:
                return 9;
            case 9:
                return 20;
            case 10:
                return 8;
            case 11:
                return 14;
            default:
                return 0;
        }
    }
}
