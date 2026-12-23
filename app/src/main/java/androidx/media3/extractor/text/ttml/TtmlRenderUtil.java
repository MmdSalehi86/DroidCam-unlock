package androidx.media3.extractor.text.ttml;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.HorizontalTextInVerticalContextSpan;
import androidx.media3.common.text.RubySpan;
import androidx.media3.common.text.SpanUtil;
import androidx.media3.common.text.TextEmphasisSpan;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class TtmlRenderUtil {
    private TtmlRenderUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m12991EcrQTnpuWeUzy(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static TtmlNode m12992RSAaYb(TtmlNode ttmlNode, Map map) {
        while (ttmlNode != null) {
            TtmlStyle ttmlStyleM12995jtfZsNJMlC = m12995jtfZsNJMlC(ttmlNode.f12914jtfZsNJMlC, ttmlNode.m12965DjtfZs(), map);
            if (ttmlStyleM12995jtfZsNJMlC != null && ttmlStyleM12995jtfZsNJMlC.m13001fZsNJMl() == 1) {
                return ttmlNode;
            }
            ttmlNode = ttmlNode.f12907fZsNJMl;
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m12993ixm(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m12994zyhKqkFVOX(Spannable spannable, int i, int i2, TtmlStyle ttmlStyle, TtmlNode ttmlNode, Map map, int i3) {
        TtmlNode ttmlNodeM12996oBRSAaY;
        TtmlStyle ttmlStyleM12995jtfZsNJMlC;
        int i4;
        if (ttmlStyle.m12998DjtfZs() != -1) {
            spannable.setSpan(new StyleSpan(ttmlStyle.m12998DjtfZs()), i, i2, 33);
        }
        if (ttmlStyle.m13013DjtfZsNJMl()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (ttmlStyle.m13017ixm()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (ttmlStyle.m13030zyhKqkFVOX()) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannable, new ForegroundColorSpan(ttmlStyle.m13018ixm()), i, i2, 33);
        }
        if (ttmlStyle.m13002EcrQTnpuWeU()) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannable, new BackgroundColorSpan(ttmlStyle.m12997EcrQTnpuWeUzy()), i, i2, 33);
        }
        if (ttmlStyle.m13000RSAaYb() != null) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannable, new TypefaceSpan(ttmlStyle.m13000RSAaYb()), i, i2, 33);
        }
        if (ttmlStyle.m13014RSAaYbLdHgwGP() != null) {
            TextEmphasis textEmphasis = (TextEmphasis) Assertions.m8066oBRSAaY(ttmlStyle.m13014RSAaYbLdHgwGP());
            int i5 = textEmphasis.f12903zyhKqkFVOX;
            if (i5 == -1) {
                i5 = (i3 == 2 || i3 == 1) ? 3 : 1;
                i4 = 1;
            } else {
                i4 = textEmphasis.f12901EcrQTnpuWeUzy;
            }
            int i6 = textEmphasis.f12902ixm;
            if (i6 == -2) {
                i6 = 1;
            }
            SpanUtil.m8052EcrQTnpuWeUzy(spannable, new TextEmphasisSpan(i5, i4, i6), i, i2, 33);
        }
        int iM13001fZsNJMl = ttmlStyle.m13001fZsNJMl();
        if (iM13001fZsNJMl == 2) {
            TtmlNode ttmlNodeM12992RSAaYb = m12992RSAaYb(ttmlNode, map);
            if (ttmlNodeM12992RSAaYb != null && (ttmlNodeM12996oBRSAaY = m12996oBRSAaY(ttmlNodeM12992RSAaYb, map)) != null) {
                if (ttmlNodeM12996oBRSAaY.m12975qkFVOXoBRSAaY() != 1 || ttmlNodeM12996oBRSAaY.m12974jtfZsNJMlC(0).f12904EcrQTnpuWeUzy == null) {
                    Log.m8168jtfZsNJMlC("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) Util.m8338lCixm(ttmlNodeM12996oBRSAaY.m12974jtfZsNJMlC(0).f12904EcrQTnpuWeUzy);
                    TtmlStyle ttmlStyleM12995jtfZsNJMlC2 = m12995jtfZsNJMlC(ttmlNodeM12996oBRSAaY.f12914jtfZsNJMlC, ttmlNodeM12996oBRSAaY.m12965DjtfZs(), map);
                    int iM13003lCixm = ttmlStyleM12995jtfZsNJMlC2 != null ? ttmlStyleM12995jtfZsNJMlC2.m13003lCixm() : -1;
                    if (iM13003lCixm == -1 && (ttmlStyleM12995jtfZsNJMlC = m12995jtfZsNJMlC(ttmlNodeM12992RSAaYb.f12914jtfZsNJMlC, ttmlNodeM12992RSAaYb.m12965DjtfZs(), map)) != null) {
                        iM13003lCixm = ttmlStyleM12995jtfZsNJMlC.m13003lCixm();
                    }
                    spannable.setSpan(new RubySpan(str, iM13003lCixm), i, i2, 33);
                }
            }
        } else if (iM13001fZsNJMl == 3 || iM13001fZsNJMl == 4) {
            spannable.setSpan(new DeleteTextSpan(), i, i2, 33);
        }
        if (ttmlStyle.m13024zyhKq()) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannable, new HorizontalTextInVerticalContextSpan(), i, i2, 33);
        }
        int iM13026jtfZsNJMlC = ttmlStyle.m13026jtfZsNJMlC();
        if (iM13026jtfZsNJMlC == 1) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannable, new AbsoluteSizeSpan((int) ttmlStyle.m13031oBRSAaY(), true), i, i2, 33);
        } else if (iM13026jtfZsNJMlC == 2) {
            SpanUtil.m8052EcrQTnpuWeUzy(spannable, new RelativeSizeSpan(ttmlStyle.m13031oBRSAaY()), i, i2, 33);
        } else {
            if (iM13026jtfZsNJMlC != 3) {
                return;
            }
            SpanUtil.m8054zyhKqkFVOX(spannable, ttmlStyle.m13031oBRSAaY() / 100.0f, i, i2, 33);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static TtmlStyle m12995jtfZsNJMlC(TtmlStyle ttmlStyle, String[] strArr, Map map) {
        int i = 0;
        if (ttmlStyle == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (TtmlStyle) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                TtmlStyle ttmlStyle2 = new TtmlStyle();
                int length = strArr.length;
                while (i < length) {
                    ttmlStyle2.m13021zyhKqkFVOX((TtmlStyle) map.get(strArr[i]));
                    i++;
                }
                return ttmlStyle2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return ttmlStyle.m13021zyhKqkFVOX((TtmlStyle) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    ttmlStyle.m13021zyhKqkFVOX((TtmlStyle) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return ttmlStyle;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static TtmlNode m12996oBRSAaY(TtmlNode ttmlNode, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(ttmlNode);
        while (!arrayDeque.isEmpty()) {
            TtmlNode ttmlNode2 = (TtmlNode) arrayDeque.pop();
            TtmlStyle ttmlStyleM12995jtfZsNJMlC = m12995jtfZsNJMlC(ttmlNode2.f12914jtfZsNJMlC, ttmlNode2.m12965DjtfZs(), map);
            if (ttmlStyleM12995jtfZsNJMlC != null && ttmlStyleM12995jtfZsNJMlC.m13001fZsNJMl() == 3) {
                return ttmlNode2;
            }
            for (int iM12975qkFVOXoBRSAaY = ttmlNode2.m12975qkFVOXoBRSAaY() - 1; iM12975qkFVOXoBRSAaY >= 0; iM12975qkFVOXoBRSAaY--) {
                arrayDeque.push(ttmlNode2.m12974jtfZsNJMlC(iM12975qkFVOXoBRSAaY));
            }
        }
        return null;
    }
}
