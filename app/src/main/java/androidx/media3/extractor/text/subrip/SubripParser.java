package androidx.media3.extractor.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.Yk;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class SubripParser implements SubtitleParser {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f12891RSAaYb = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Pattern f12892oBRSAaY = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final StringBuilder f12895zyhKqkFVOX = new StringBuilder();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f12893EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f12894ixm = new ParsableByteArray();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static float m12953jtfZsNJMlC(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static long m12954qkFVOXoBRSAaY(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(i + 2))) * 60000) + (Long.parseLong((String) Assertions.m8066oBRSAaY(matcher.group(i + 3))) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    private Charset m12955oBRSAaY(ParsableByteArray parsableByteArray) {
        Charset charsetM8270VOXoBRSAaYb = parsableByteArray.m8270VOXoBRSAaYb();
        return charsetM8270VOXoBRSAaYb != null ? charsetM8270VOXoBRSAaYb : AbstractC2498yhKqkFVOX.f23469ixm;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public /* synthetic */ void reset() {
        Yk.m19416EcrQTnpuWeUzy(this);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Subtitle mo12792EcrQTnpuWeUzy(byte[] bArr, int i, int i2) {
        return Yk.m19417zyhKqkFVOX(this, bArr, i, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Cue m12956RSAaYb(Spanned spanned, String str) {
        Cue.Builder builderM8035RSAaYbLdHgwGP = new Cue.Builder().m8035RSAaYbLdHgwGP(spanned);
        if (str == null) {
            return builderM8035RSAaYbLdHgwGP.m8039zyhKqkFVOX();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(0);
                }
                break;
            case -685620679:
                str.equals("{\\an2}");
                builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(2);
                }
                break;
            case -685620617:
                if (!str.equals("{\\an4}")) {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(0);
                }
                break;
            case -685620586:
                str.equals("{\\an5}");
                builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                break;
            case -685620555:
                if (!str.equals("{\\an6}")) {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(2);
                }
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(0);
                }
                break;
            case -685620493:
                str.equals("{\\an8}");
                builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8029DjtfZs(2);
                }
                break;
            default:
                builderM8035RSAaYbLdHgwGP.m8029DjtfZs(1);
                break;
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(2);
                }
                break;
            case -685620679:
                if (!str.equals("{\\an2}")) {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(2);
                }
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(2);
                }
                break;
            case -685620617:
                str.equals("{\\an4}");
                builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                break;
            case -685620586:
                str.equals("{\\an5}");
                builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                break;
            case -685620555:
                str.equals("{\\an6}");
                builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(0);
                }
                break;
            case -685620493:
                if (!str.equals("{\\an8}")) {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(0);
                }
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                } else {
                    builderM8035RSAaYbLdHgwGP.m8033lCixm(0);
                }
                break;
            default:
                builderM8035RSAaYbLdHgwGP.m8033lCixm(1);
                break;
        }
        return builderM8035RSAaYbLdHgwGP.m8040YbLdHgwGPDjtfZsN(m12953jtfZsNJMlC(builderM8035RSAaYbLdHgwGP.m8030RSAaYb())).m8038puWeUzyhK(m12953jtfZsNJMlC(builderM8035RSAaYbLdHgwGP.m8037ixm()), 0).m8039zyhKqkFVOX();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo12793ixm() {
        return 1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String m12957puWeUzyhK(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f12892oBRSAaY.matcher(strTrim);
        int i = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i += length;
        }
        return sb.toString();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo12794zyhKqkFVOX(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        int i3;
        long j;
        String str;
        this.f12894ixm.m8248YbLdHgwGPDjtfZsN(bArr, i + i2);
        this.f12894ixm.m8246x6428a58a(i);
        Charset charsetM12955oBRSAaY = m12955oBRSAaY(this.f12894ixm);
        long j2 = -9223372036854775807L;
        ArrayList arrayList = (outputOptions.f12669zyhKqkFVOX == -9223372036854775807L || !outputOptions.f12668EcrQTnpuWeUzy) ? null : new ArrayList();
        while (true) {
            String strM8253ixm = this.f12894ixm.m8253ixm(charsetM12955oBRSAaY);
            i3 = 0;
            if (strM8253ixm == null) {
                break;
            }
            if (strM8253ixm.length() != 0) {
                try {
                    Integer.parseInt(strM8253ixm);
                    String strM8253ixm2 = this.f12894ixm.m8253ixm(charsetM12955oBRSAaY);
                    if (strM8253ixm2 == null) {
                        Log.m8166puWeUzyhK("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f12891RSAaYb.matcher(strM8253ixm2);
                    if (matcher.matches()) {
                        long jM12954qkFVOXoBRSAaY = m12954qkFVOXoBRSAaY(matcher, 1);
                        long jM12954qkFVOXoBRSAaY2 = m12954qkFVOXoBRSAaY(matcher, 6);
                        this.f12895zyhKqkFVOX.setLength(0);
                        this.f12893EcrQTnpuWeUzy.clear();
                        String strM8253ixm3 = this.f12894ixm.m8253ixm(charsetM12955oBRSAaY);
                        while (!TextUtils.isEmpty(strM8253ixm3)) {
                            if (this.f12895zyhKqkFVOX.length() > 0) {
                                this.f12895zyhKqkFVOX.append("<br>");
                            }
                            this.f12895zyhKqkFVOX.append(m12957puWeUzyhK(strM8253ixm3, this.f12893EcrQTnpuWeUzy));
                            strM8253ixm3 = this.f12894ixm.m8253ixm(charsetM12955oBRSAaY);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f12895zyhKqkFVOX.toString());
                        while (true) {
                            if (i3 >= this.f12893EcrQTnpuWeUzy.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.f12893EcrQTnpuWeUzy.get(i3);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        j = j2;
                        long j3 = outputOptions.f12669zyhKqkFVOX;
                        if (j3 == j || jM12954qkFVOXoBRSAaY >= j3) {
                            consumer.accept(new CuesWithTiming(TnpuWeUzyhK.m22172hKqkFVOX(m12956RSAaYb(spannedFromHtml, str)), jM12954qkFVOXoBRSAaY, jM12954qkFVOXoBRSAaY2 - jM12954qkFVOXoBRSAaY));
                        } else if (arrayList != null) {
                            arrayList.add(new CuesWithTiming(TnpuWeUzyhK.m22172hKqkFVOX(m12956RSAaYb(spannedFromHtml, str)), jM12954qkFVOXoBRSAaY, jM12954qkFVOXoBRSAaY2 - jM12954qkFVOXoBRSAaY));
                        }
                    } else {
                        j = j2;
                        Log.m8166puWeUzyhK("SubripParser", "Skipping invalid timing: " + strM8253ixm2);
                    }
                    j2 = j;
                } catch (NumberFormatException unused) {
                    j = j2;
                    Log.m8166puWeUzyhK("SubripParser", "Skipping invalid index: " + strM8253ixm);
                }
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                consumer.accept((CuesWithTiming) obj);
            }
        }
    }
}
