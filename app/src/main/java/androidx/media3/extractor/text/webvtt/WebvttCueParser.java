package androidx.media3.extractor.text.webvtt;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.HorizontalTextInVerticalContextSpan;
import androidx.media3.common.text.RubySpan;
import androidx.media3.common.text.SpanUtil;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class WebvttCueParser {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Map f12998RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Map f12999ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Pattern f13000zyhKqkFVOX = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Pattern f12997EcrQTnpuWeUzy = Pattern.compile("(\\S+?):(\\S+)");

    public static class Element {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Comparator f13001ixm = new Comparator() { // from class: androidx.media3.extractor.text.webvtt.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((WebvttCueParser.Element) obj).f13003zyhKqkFVOX.f13004EcrQTnpuWeUzy, ((WebvttCueParser.Element) obj2).f13003zyhKqkFVOX.f13004EcrQTnpuWeUzy);
            }
        };

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f13002EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final StartTag f13003zyhKqkFVOX;

        public Element(StartTag startTag, int i) {
            this.f13003zyhKqkFVOX = startTag;
            this.f13002EcrQTnpuWeUzy = i;
        }
    }

    public static final class StartTag {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f13004EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Set f13005RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String f13006ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f13007zyhKqkFVOX;

        public StartTag(String str, int i, String str2, Set set) {
            this.f13004EcrQTnpuWeUzy = i;
            this.f13007zyhKqkFVOX = str;
            this.f13006ixm = str2;
            this.f13005RSAaYb = set;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static StartTag m13109EcrQTnpuWeUzy() {
            return new StartTag("", 0, "", Collections.EMPTY_SET);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static StartTag m13110zyhKqkFVOX(String str, int i) {
            String str2;
            String strTrim = str.trim();
            Assertions.m8063zyhKqkFVOX(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM8412DjtfZsNJ = Util.m8412DjtfZsNJ(strTrim, "\\.");
            String str3 = strArrM8412DjtfZsNJ[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < strArrM8412DjtfZsNJ.length; i2++) {
                hashSet.add(strArrM8412DjtfZsNJ[i2]);
            }
            return new StartTag(str3, i, str2, hashSet);
        }
    }

    public static final class StyleMatch implements Comparable<StyleMatch> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final WebvttCssStyle f13008EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f13009hKqkFVOX;

        public StyleMatch(int i, WebvttCssStyle webvttCssStyle) {
            this.f13009hKqkFVOX = i;
            this.f13008EcrQTnpuWeUz = webvttCssStyle;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(StyleMatch styleMatch) {
            return Integer.compare(this.f13009hKqkFVOX, styleMatch.f13009hKqkFVOX);
        }
    }

    public static final class WebvttCueInfoBuilder {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public CharSequence f13014ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f13016zyhKqkFVOX = 0;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f13010EcrQTnpuWeUzy = 0;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13011RSAaYb = 2;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f13020oBRSAaY = -3.4028235E38f;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f13018jtfZsNJMlC = 1;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f13019qkFVOXoBRSAaY = 0;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public float f13015puWeUzyhK = -3.4028235E38f;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f13013lCixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float f13012fZsNJMl = 1.0f;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f13017YbLdHgwGPDjtfZsN = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static float m13112EcrQTnpuWeUzy(float f, int i) {
            if (f != -3.4028235E38f && i == 0 && (f < 0.0f || f > 1.0f)) {
                return 1.0f;
            }
            if (f != -3.4028235E38f) {
                return f;
            }
            return i == 0 ? 1.0f : -3.4028235E38f;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static float m13113RSAaYb(int i, float f) {
            if (i == 0) {
                return 1.0f - f;
            }
            if (i == 1) {
                return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
            }
            if (i == 2) {
                return f;
            }
            throw new IllegalStateException(String.valueOf(i));
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Layout.Alignment m13114ixm(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            Log.m8166puWeUzyhK("WebvttCueParser", "Unknown textAlignment: " + i);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static int m13115jtfZsNJMlC(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 3) {
                return 2;
            }
            if (i != 4) {
                return i != 5 ? 1 : 2;
            }
            return 0;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static float m13116oBRSAaY(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public WebvttCueInfo m13117zyhKqkFVOX() {
            return new WebvttCueInfo(m13118qkFVOXoBRSAaY().m8039zyhKqkFVOX(), this.f13016zyhKqkFVOX, this.f13010EcrQTnpuWeUzy);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Cue.Builder m13118qkFVOXoBRSAaY() {
            float fM13116oBRSAaY = this.f13015puWeUzyhK;
            if (fM13116oBRSAaY == -3.4028235E38f) {
                fM13116oBRSAaY = m13116oBRSAaY(this.f13011RSAaYb);
            }
            int iM13115jtfZsNJMlC = this.f13013lCixm;
            if (iM13115jtfZsNJMlC == Integer.MIN_VALUE) {
                iM13115jtfZsNJMlC = m13115jtfZsNJMlC(this.f13011RSAaYb);
            }
            Cue.Builder builderM8044OXoBRSAaYbL = new Cue.Builder().m8032EcrQTnpuWeU(m13114ixm(this.f13011RSAaYb)).m8038puWeUzyhK(m13112EcrQTnpuWeUzy(this.f13020oBRSAaY, this.f13018jtfZsNJMlC), this.f13018jtfZsNJMlC).m8033lCixm(this.f13019qkFVOXoBRSAaY).m8040YbLdHgwGPDjtfZsN(fM13116oBRSAaY).m8029DjtfZs(iM13115jtfZsNJMlC).m8041zyhKq(Math.min(this.f13012fZsNJMl, m13113RSAaYb(iM13115jtfZsNJMlC, fM13116oBRSAaY))).m8044OXoBRSAaYbL(this.f13017YbLdHgwGPDjtfZsN);
            CharSequence charSequence = this.f13014ixm;
            if (charSequence != null) {
                builderM8044OXoBRSAaYbL.m8035RSAaYbLdHgwGP(charSequence);
            }
            return builderM8044OXoBRSAaYbL;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m13082EcrQTnpuWeUzy(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                Log.m8166puWeUzyhK("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Cue m13083DjtfZs(CharSequence charSequence) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        webvttCueInfoBuilder.f13014ixm = charSequence;
        return webvttCueInfoBuilder.m13118qkFVOXoBRSAaY().m8039zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m13084RSAaYb(String str, StartTag startTag, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i = startTag.f13004EcrQTnpuWeUzy;
        int length = spannableStringBuilder.length();
        String str2 = startTag.f13007zyhKqkFVOX;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case "c":
                m13096zyhKqkFVOX(spannableStringBuilder, startTag.f13005RSAaYb, i, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case "ruby":
                m13094ixm(spannableStringBuilder, str, startTag, list, list2);
                break;
            default:
                return;
        }
        List listM13095puWeUzyhK = m13095puWeUzyhK(list2, str, startTag);
        for (int i2 = 0; i2 < listM13095puWeUzyhK.size(); i2++) {
            m13104oBRSAaY(spannableStringBuilder, ((StyleMatch) listM13095puWeUzyhK.get(i2)).f13008EcrQTnpuWeUz, i, length);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static String m13085fZsNJMl(String str) {
        String strTrim = str.trim();
        Assertions.m8063zyhKqkFVOX(!strTrim.isEmpty());
        return Util.m8407sNJMlCi(strTrim, "[ \\.]")[0];
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m13086EcrQTnpuWeU(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        Matcher matcher = f12997EcrQTnpuWeUzy.matcher(str);
        while (matcher.find()) {
            String str2 = (String) Assertions.m8066oBRSAaY(matcher.group(1));
            String str3 = (String) Assertions.m8066oBRSAaY(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m13090DjtfZsNJMl(str3, webvttCueInfoBuilder);
                } else if ("align".equals(str2)) {
                    webvttCueInfoBuilder.f13011RSAaYb = m13100xm(str3);
                } else if ("position".equals(str2)) {
                    m13088lCixm(str3, webvttCueInfoBuilder);
                } else if ("size".equals(str2)) {
                    webvttCueInfoBuilder.f13012fZsNJMl = WebvttParserUtil.m13121EcrQTnpuWeUzy(str3);
                } else if ("vertical".equals(str2)) {
                    webvttCueInfoBuilder.f13017YbLdHgwGPDjtfZsN = m13089sNJMlCixm(str3);
                } else {
                    Log.m8166puWeUzyhK("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                Log.m8166puWeUzyhK("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m13087lCixm(List list, String str, StartTag startTag) {
        List listM13095puWeUzyhK = m13095puWeUzyhK(list, str, startTag);
        for (int i = 0; i < listM13095puWeUzyhK.size(); i++) {
            WebvttCssStyle webvttCssStyle = ((StyleMatch) listM13095puWeUzyhK.get(i)).f13008EcrQTnpuWeUz;
            if (webvttCssStyle.m13077qkFVOXoBRSAaY() != -1) {
                return webvttCssStyle.m13077qkFVOXoBRSAaY();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m13088lCixm(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            webvttCueInfoBuilder.f13013lCixm = m13093ixm(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        webvttCueInfoBuilder.f13015puWeUzyhK = WebvttParserUtil.m13121EcrQTnpuWeUzy(str);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static int m13089sNJMlCixm(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        Log.m8166puWeUzyhK("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m13090DjtfZsNJMl(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            webvttCueInfoBuilder.f13019qkFVOXoBRSAaY = m13102OXoBRSAaYbL(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            webvttCueInfoBuilder.f13020oBRSAaY = WebvttParserUtil.m13121EcrQTnpuWeUzy(str);
            webvttCueInfoBuilder.f13018jtfZsNJMlC = 0;
        } else {
            webvttCueInfoBuilder.f13020oBRSAaY = Integer.parseInt(str);
            webvttCueInfoBuilder.f13018jtfZsNJMlC = 1;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Cue.Builder m13091RSAaYbLdHgwGP(String str) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        m13086EcrQTnpuWeU(str, webvttCueInfoBuilder);
        return webvttCueInfoBuilder.m13118qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static WebvttCueInfo m13092qkFVOXoB(ParsableByteArray parsableByteArray, List list) {
        String strM8245DjtfZsNJMl = parsableByteArray.m8245DjtfZsNJMl();
        if (strM8245DjtfZsNJMl == null) {
            return null;
        }
        Pattern pattern = f13000zyhKqkFVOX;
        Matcher matcher = pattern.matcher(strM8245DjtfZsNJMl);
        if (matcher.matches()) {
            return m13098zyhKq(null, matcher, parsableByteArray, list);
        }
        String strM8245DjtfZsNJMl2 = parsableByteArray.m8245DjtfZsNJMl();
        if (strM8245DjtfZsNJMl2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM8245DjtfZsNJMl2);
        if (matcher2.matches()) {
            return m13098zyhKq(strM8245DjtfZsNJMl.trim(), matcher2, parsableByteArray, list);
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static int m13093ixm(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                Log.m8166puWeUzyhK("WebvttCueParser", "Invalid anchor value: " + str);
                return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m13094ixm(SpannableStringBuilder spannableStringBuilder, String str, StartTag startTag, List list, List list2) {
        int iM13087lCixm = m13087lCixm(list2, str, startTag);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, Element.f13001ixm);
        int i = startTag.f13004EcrQTnpuWeUzy;
        int length = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if ("rt".equals(((Element) arrayList.get(i2)).f13003zyhKqkFVOX.f13007zyhKqkFVOX)) {
                Element element = (Element) arrayList.get(i2);
                int iM13101qkFVOXoBRSAaY = m13101qkFVOXoBRSAaY(m13087lCixm(list2, str, element.f13003zyhKqkFVOX), iM13087lCixm, 1);
                int i3 = element.f13003zyhKqkFVOX.f13004EcrQTnpuWeUzy - length;
                int i4 = element.f13002EcrQTnpuWeUzy - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i3, i4);
                spannableStringBuilder.delete(i3, i4);
                spannableStringBuilder.setSpan(new RubySpan(charSequenceSubSequence.toString(), iM13101qkFVOXoBRSAaY), i, i3, 33);
                length += charSequenceSubSequence.length();
                i = i3;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static List m13095puWeUzyhK(List list, String str, StartTag startTag) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            WebvttCssStyle webvttCssStyle = (WebvttCssStyle) list.get(i);
            int iM13070puWeUzyhK = webvttCssStyle.m13070puWeUzyhK(str, startTag.f13007zyhKqkFVOX, startTag.f13005RSAaYb, startTag.f13006ixm);
            if (iM13070puWeUzyhK > 0) {
                arrayList.add(new StyleMatch(iM13070puWeUzyhK, webvttCssStyle));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m13096zyhKqkFVOX(SpannableStringBuilder spannableStringBuilder, Set set, int i, int i2) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f12999ixm;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i, i2, 33);
            } else {
                Map map2 = f12998RSAaYb;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i, i2, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static WebvttCueInfo m13098zyhKq(String str, Matcher matcher, ParsableByteArray parsableByteArray, List list) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        try {
            webvttCueInfoBuilder.f13016zyhKqkFVOX = WebvttParserUtil.m13123ixm((String) Assertions.m8066oBRSAaY(matcher.group(1)));
            webvttCueInfoBuilder.f13010EcrQTnpuWeUzy = WebvttParserUtil.m13123ixm((String) Assertions.m8066oBRSAaY(matcher.group(2)));
            m13086EcrQTnpuWeU((String) Assertions.m8066oBRSAaY(matcher.group(3)), webvttCueInfoBuilder);
            StringBuilder sb = new StringBuilder();
            String strM8245DjtfZsNJMl = parsableByteArray.m8245DjtfZsNJMl();
            while (!TextUtils.isEmpty(strM8245DjtfZsNJMl)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM8245DjtfZsNJMl.trim());
                strM8245DjtfZsNJMl = parsableByteArray.m8245DjtfZsNJMl();
            }
            webvttCueInfoBuilder.f13014ixm = m13103zyhKqkFVOX(str, sb.toString(), list);
            return webvttCueInfoBuilder.m13117zyhKqkFVOX();
        } catch (NumberFormatException unused) {
            Log.m8166puWeUzyhK("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m13099jtfZsNJMlC(String str, int i) {
        int iIndexOf = str.indexOf(62, i);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static int m13100xm(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                Log.m8166puWeUzyhK("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m13101qkFVOXoBRSAaY(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        if (i2 != -1) {
            return i2;
        }
        if (i3 != -1) {
            return i3;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m13102OXoBRSAaYbL(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                Log.m8166puWeUzyhK("WebvttCueParser", "Invalid anchor value: " + str);
                return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static SpannedString m13103zyhKqkFVOX(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    m13082EcrQTnpuWeUzy(str2.substring(i, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i++;
            } else {
                int iM13099jtfZsNJMlC = i + 1;
                if (iM13099jtfZsNJMlC < str2.length()) {
                    boolean z = str2.charAt(iM13099jtfZsNJMlC) == '/';
                    iM13099jtfZsNJMlC = m13099jtfZsNJMlC(str2, iM13099jtfZsNJMlC);
                    int i2 = iM13099jtfZsNJMlC - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = i + (z ? 2 : 1);
                    if (!z2) {
                        i2 = iM13099jtfZsNJMlC - 1;
                    }
                    String strSubstring = str2.substring(i3, i2);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM13085fZsNJMl = m13085fZsNJMl(strSubstring);
                        if (m13097YbLdHgwGPDjtfZsN(strM13085fZsNJMl)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    StartTag startTag = (StartTag) arrayDeque.pop();
                                    m13084RSAaYb(str, startTag, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new Element(startTag, spannableStringBuilder.length()));
                                    }
                                    if (startTag.f13007zyhKqkFVOX.equals(strM13085fZsNJMl)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(StartTag.m13110zyhKqkFVOX(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = iM13099jtfZsNJMlC;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m13084RSAaYb(str, (StartTag) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m13084RSAaYb(str, StartTag.m13109EcrQTnpuWeUzy(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m13104oBRSAaY(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i, int i2) {
        if (webvttCssStyle == null) {
            return;
        }
        if (webvttCssStyle.m13060lCixm() != -1) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannableStringBuilder, new StyleSpan(webvttCssStyle.m13060lCixm()), i, i2, 33);
        }
        if (webvttCssStyle.m13056DjtfZs()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (webvttCssStyle.m13066qkFVOXoB()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (webvttCssStyle.m13072YbLdHgwGPDjtfZsN()) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannableStringBuilder, new ForegroundColorSpan(webvttCssStyle.m13068ixm()), i, i2, 33);
        }
        if (webvttCssStyle.m13058fZsNJMl()) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannableStringBuilder, new BackgroundColorSpan(webvttCssStyle.m13071zyhKqkFVOX()), i, i2, 33);
        }
        if (webvttCssStyle.m13057RSAaYb() != null) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannableStringBuilder, new TypefaceSpan(webvttCssStyle.m13057RSAaYb()), i, i2, 33);
        }
        int iM13075jtfZsNJMlC = webvttCssStyle.m13075jtfZsNJMlC();
        if (iM13075jtfZsNJMlC == 1) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannableStringBuilder, new AbsoluteSizeSpan((int) webvttCssStyle.m13080oBRSAaY(), true), i, i2, 33);
        } else if (iM13075jtfZsNJMlC == 2) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.m13080oBRSAaY()), i, i2, 33);
        } else if (iM13075jtfZsNJMlC == 3) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.m13080oBRSAaY() / 100.0f), i, i2, 33);
        }
        if (webvttCssStyle.m13055EcrQTnpuWeUzy()) {
            spannableStringBuilder.setSpan(new HorizontalTextInVerticalContextSpan(), i, i2, 33);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f12999ixm = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put(JmghxPSwNM.teOV, Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f12998RSAaYb = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m13097YbLdHgwGPDjtfZsN(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 98:
                if (str.equals("b")) {
                    b = 0;
                }
                break;
            case 99:
                if (str.equals("c")) {
                    b = 1;
                }
                break;
            case 105:
                if (str.equals("i")) {
                    b = 2;
                }
                break;
            case 117:
                if (str.equals("u")) {
                    b = 3;
                }
                break;
            case 118:
                if (str.equals("v")) {
                    b = 4;
                }
                break;
            case 3650:
                if (str.equals("rt")) {
                    b = 5;
                }
                break;
            case 3314158:
                if (str.equals("lang")) {
                    b = 6;
                }
                break;
            case 3511770:
                if (str.equals(wOsbJFEvz.lJqaNVt)) {
                    b = 7;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }
}
