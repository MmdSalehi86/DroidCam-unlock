package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ColorParser;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class WebvttCssParser {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Pattern f12974ixm = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f12973RSAaYb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f12976zyhKqkFVOX = new ParsableByteArray();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final StringBuilder f12975EcrQTnpuWeUzy = new StringBuilder();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m13040EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        if (iM8264jtfZsNJMlC + 2 > iM8266qkFVOXoBRSAaY) {
            return false;
        }
        int i = iM8264jtfZsNJMlC + 1;
        if (bArrM8269oBRSAaY[iM8264jtfZsNJMlC] != 47) {
            return false;
        }
        int i2 = iM8264jtfZsNJMlC + 2;
        if (bArrM8269oBRSAaY[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iM8266qkFVOXoBRSAaY) {
                parsableByteArray.m8261ixm(iM8266qkFVOXoBRSAaY - parsableByteArray.m8264jtfZsNJMlC());
                return true;
            }
            if (((char) bArrM8269oBRSAaY[i2]) == '*' && ((char) bArrM8269oBRSAaY[i3]) == '/') {
                i2 += 2;
                iM8266qkFVOXoBRSAaY = i2;
            } else {
                i2 = i3;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static String m13041DjtfZs(ParsableByteArray parsableByteArray) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        boolean z = false;
        while (iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY && !z) {
            int i = iM8264jtfZsNJMlC + 1;
            z = ((char) parsableByteArray.m8269oBRSAaY()[iM8264jtfZsNJMlC]) == ')';
            iM8264jtfZsNJMlC = i;
        }
        return parsableByteArray.m8240zyhKqkFVO((iM8264jtfZsNJMlC - 1) - parsableByteArray.m8264jtfZsNJMlC()).trim();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m13042fZsNJMl(ParsableByteArray parsableByteArray, WebvttCssStyle webvttCssStyle, StringBuilder sb) {
        m13048zyhKq(parsableByteArray);
        String strM13049jtfZsNJMlC = m13049jtfZsNJMlC(parsableByteArray, sb);
        if (!"".equals(strM13049jtfZsNJMlC) && ":".equals(m13050qkFVOXoBRSAaY(parsableByteArray, sb))) {
            m13048zyhKq(parsableByteArray);
            String strM13046puWeUzyhK = m13046puWeUzyhK(parsableByteArray, sb);
            if (strM13046puWeUzyhK == null || "".equals(strM13046puWeUzyhK)) {
                return;
            }
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            String strM13050qkFVOXoBRSAaY = m13050qkFVOXoBRSAaY(parsableByteArray, sb);
            if (!";".equals(strM13050qkFVOXoBRSAaY)) {
                if (!"}".equals(strM13050qkFVOXoBRSAaY)) {
                    return;
                } else {
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                }
            }
            if ("color".equals(strM13049jtfZsNJMlC)) {
                webvttCssStyle.m13079zyhKqkFVOX(ColorParser.m8086EcrQTnpuWeUzy(strM13046puWeUzyhK));
                return;
            }
            if ("background-color".equals(strM13049jtfZsNJMlC)) {
                webvttCssStyle.m13073zyhKq(ColorParser.m8086EcrQTnpuWeUzy(strM13046puWeUzyhK));
                return;
            }
            boolean z = true;
            if ("ruby-position".equals(strM13049jtfZsNJMlC)) {
                if ("over".equals(strM13046puWeUzyhK)) {
                    webvttCssStyle.m13076xm(1);
                    return;
                } else {
                    if ("under".equals(strM13046puWeUzyhK)) {
                        webvttCssStyle.m13076xm(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM13049jtfZsNJMlC)) {
                if (!"all".equals(strM13046puWeUzyhK) && !strM13046puWeUzyhK.startsWith("digits")) {
                    z = false;
                }
                webvttCssStyle.m13059EcrQTnpuWeU(z);
                return;
            }
            if ("text-decoration".equals(strM13049jtfZsNJMlC)) {
                if ("underline".equals(strM13046puWeUzyhK)) {
                    webvttCssStyle.m13061VOXoBRSAa(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM13049jtfZsNJMlC)) {
                webvttCssStyle.m13078OXoBRSAaYbL(strM13046puWeUzyhK);
                return;
            }
            if ("font-weight".equals(strM13049jtfZsNJMlC)) {
                if ("bold".equals(strM13046puWeUzyhK)) {
                    webvttCssStyle.m13065RSAaYbLdHgwGP(true);
                }
            } else if ("font-style".equals(strM13049jtfZsNJMlC)) {
                if ("italic".equals(strM13046puWeUzyhK)) {
                    webvttCssStyle.m13062lCixm(true);
                }
            } else if ("font-size".equals(strM13049jtfZsNJMlC)) {
                m13051oBRSAaY(strM13046puWeUzyhK, webvttCssStyle);
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static String m13043lCixm(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m13048zyhKq(parsableByteArray);
        if (parsableByteArray.m8258zyhKqkFVOX() < 5 || !"::cue".equals(parsableByteArray.m8240zyhKqkFVO(5))) {
            return null;
        }
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        String strM13050qkFVOXoBRSAaY = m13050qkFVOXoBRSAaY(parsableByteArray, sb);
        if (strM13050qkFVOXoBRSAaY == null) {
            return null;
        }
        if ("{".equals(strM13050qkFVOXoBRSAaY)) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            return "";
        }
        String strM13041DjtfZs = "(".equals(strM13050qkFVOXoBRSAaY) ? m13041DjtfZs(parsableByteArray) : null;
        if (")".equals(m13050qkFVOXoBRSAaY(parsableByteArray, sb))) {
            return strM13041DjtfZs;
        }
        return null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m13044qkFVOXoB(ParsableByteArray parsableByteArray) {
        while (!TextUtils.isEmpty(parsableByteArray.m8245DjtfZsNJMl())) {
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m13045ixm(ParsableByteArray parsableByteArray) {
        char cM13047YbLdHgwGPDjtfZsN = m13047YbLdHgwGPDjtfZsN(parsableByteArray, parsableByteArray.m8264jtfZsNJMlC());
        if (cM13047YbLdHgwGPDjtfZsN != '\t' && cM13047YbLdHgwGPDjtfZsN != '\n' && cM13047YbLdHgwGPDjtfZsN != '\f' && cM13047YbLdHgwGPDjtfZsN != '\r' && cM13047YbLdHgwGPDjtfZsN != ' ') {
            return false;
        }
        parsableByteArray.m8261ixm(1);
        return true;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m13046puWeUzyhK(ParsableByteArray parsableByteArray, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            String strM13050qkFVOXoBRSAaY = m13050qkFVOXoBRSAaY(parsableByteArray, sb);
            if (strM13050qkFVOXoBRSAaY == null) {
                return null;
            }
            if ("}".equals(strM13050qkFVOXoBRSAaY) || ";".equals(strM13050qkFVOXoBRSAaY)) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                z = true;
            } else {
                sb2.append(strM13050qkFVOXoBRSAaY);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static char m13047YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray, int i) {
        return (char) parsableByteArray.m8269oBRSAaY()[i];
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m13048zyhKq(ParsableByteArray parsableByteArray) {
        while (true) {
            for (boolean z = true; parsableByteArray.m8258zyhKqkFVOX() > 0 && z; z = false) {
                if (!m13045ixm(parsableByteArray) && !m13040EcrQTnpuWeUzy(parsableByteArray)) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static String m13049jtfZsNJMlC(ParsableByteArray parsableByteArray, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        while (iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY && !z) {
            char c = (char) parsableByteArray.m8269oBRSAaY()[iM8264jtfZsNJMlC];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                iM8264jtfZsNJMlC++;
                sb.append(c);
            }
        }
        parsableByteArray.m8261ixm(iM8264jtfZsNJMlC - parsableByteArray.m8264jtfZsNJMlC());
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m13050qkFVOXoBRSAaY(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m13048zyhKq(parsableByteArray);
        if (parsableByteArray.m8258zyhKqkFVOX() == 0) {
            return null;
        }
        String strM13049jtfZsNJMlC = m13049jtfZsNJMlC(parsableByteArray, sb);
        if (!"".equals(strM13049jtfZsNJMlC)) {
            return strM13049jtfZsNJMlC;
        }
        return "" + ((char) parsableByteArray.m8236EcrQTnpuWeU());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m13051oBRSAaY(String str, WebvttCssStyle webvttCssStyle) {
        Matcher matcher = f12973RSAaYb.matcher(AbstractC2286hKqkFVOXoB.m25456oBRSAaY(str));
        if (!matcher.matches()) {
            Log.m8166puWeUzyhK("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) Assertions.m8066oBRSAaY(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                webvttCssStyle.m13067ixm(3);
                break;
            case "em":
                webvttCssStyle.m13067ixm(2);
                break;
            case "px":
                webvttCssStyle.m13067ixm(1);
                break;
            default:
                throw new IllegalStateException();
        }
        webvttCssStyle.m13064DjtfZsNJMl(Float.parseFloat((String) Assertions.m8066oBRSAaY(matcher.group(1))));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public List m13052RSAaYb(ParsableByteArray parsableByteArray) {
        this.f12975EcrQTnpuWeUzy.setLength(0);
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        m13044qkFVOXoB(parsableByteArray);
        this.f12976zyhKqkFVOX.m8248YbLdHgwGPDjtfZsN(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC());
        this.f12976zyhKqkFVOX.m8246x6428a58a(iM8264jtfZsNJMlC);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM13043lCixm = m13043lCixm(this.f12976zyhKqkFVOX, this.f12975EcrQTnpuWeUzy);
            if (strM13043lCixm == null || !"{".equals(m13050qkFVOXoBRSAaY(this.f12976zyhKqkFVOX, this.f12975EcrQTnpuWeUzy))) {
                break;
            }
            WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
            m13053zyhKqkFVOX(webvttCssStyle, strM13043lCixm);
            String str = null;
            boolean z = false;
            while (!z) {
                int iM8264jtfZsNJMlC2 = this.f12976zyhKqkFVOX.m8264jtfZsNJMlC();
                String strM13050qkFVOXoBRSAaY = m13050qkFVOXoBRSAaY(this.f12976zyhKqkFVOX, this.f12975EcrQTnpuWeUzy);
                boolean z2 = strM13050qkFVOXoBRSAaY == null || "}".equals(strM13050qkFVOXoBRSAaY);
                if (!z2) {
                    this.f12976zyhKqkFVOX.m8246x6428a58a(iM8264jtfZsNJMlC2);
                    m13042fZsNJMl(this.f12976zyhKqkFVOX, webvttCssStyle, this.f12975EcrQTnpuWeUzy);
                }
                str = strM13050qkFVOXoBRSAaY;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(webvttCssStyle);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m13053zyhKqkFVOX(WebvttCssStyle webvttCssStyle, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f12974ixm.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                webvttCssStyle.m13069EcrQTnpuWeUz((String) Assertions.m8066oBRSAaY(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM8412DjtfZsNJ = Util.m8412DjtfZsNJ(str, "\\.");
        String str2 = strArrM8412DjtfZsNJ[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            webvttCssStyle.m13081hKqkFVOX(str2.substring(0, iIndexOf2));
            webvttCssStyle.m13074AaYbLdHgwGPDjtfZ(str2.substring(iIndexOf2 + 1));
        } else {
            webvttCssStyle.m13081hKqkFVOX(str2);
        }
        if (strArrM8412DjtfZsNJ.length > 1) {
            webvttCssStyle.m13063sNJMlCixm((String[]) Util.m8422fZsNJMl(strArrM8412DjtfZsNJ, 1, strArrM8412DjtfZsNJ.length));
        }
    }
}
