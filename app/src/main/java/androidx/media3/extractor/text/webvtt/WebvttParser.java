package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.LegacySubtitleUtil;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.Yk;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class WebvttParser implements SubtitleParser {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f13022zyhKqkFVOX = new ParsableByteArray();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final WebvttCssParser f13021EcrQTnpuWeUzy = new WebvttCssParser();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m13119RSAaYb(ParsableByteArray parsableByteArray) {
        int i = -1;
        int iM8264jtfZsNJMlC = 0;
        while (i == -1) {
            iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            String strM8245DjtfZsNJMl = parsableByteArray.m8245DjtfZsNJMl();
            if (strM8245DjtfZsNJMl == null) {
                i = 0;
            } else if ("STYLE".equals(strM8245DjtfZsNJMl)) {
                i = 2;
            } else {
                i = strM8245DjtfZsNJMl.startsWith("NOTE") ? 1 : 3;
            }
        }
        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        return i;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m13120oBRSAaY(ParsableByteArray parsableByteArray) {
        while (!TextUtils.isEmpty(parsableByteArray.m8245DjtfZsNJMl())) {
        }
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

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo12793ixm() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo12794zyhKqkFVOX(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        WebvttCueInfo webvttCueInfoM13092qkFVOXoB;
        this.f13022zyhKqkFVOX.m8248YbLdHgwGPDjtfZsN(bArr, i2 + i);
        this.f13022zyhKqkFVOX.m8246x6428a58a(i);
        ArrayList arrayList = new ArrayList();
        try {
            WebvttParserUtil.m13122RSAaYb(this.f13022zyhKqkFVOX);
            while (!TextUtils.isEmpty(this.f13022zyhKqkFVOX.m8245DjtfZsNJMl())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM13119RSAaYb = m13119RSAaYb(this.f13022zyhKqkFVOX);
                if (iM13119RSAaYb == 0) {
                    LegacySubtitleUtil.m12774ixm(new WebvttSubtitle(arrayList2), outputOptions, consumer);
                    return;
                }
                if (iM13119RSAaYb == 1) {
                    m13120oBRSAaY(this.f13022zyhKqkFVOX);
                } else if (iM13119RSAaYb == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f13022zyhKqkFVOX.m8245DjtfZsNJMl();
                    arrayList.addAll(this.f13021EcrQTnpuWeUzy.m13052RSAaYb(this.f13022zyhKqkFVOX));
                } else if (iM13119RSAaYb == 3 && (webvttCueInfoM13092qkFVOXoB = WebvttCueParser.m13092qkFVOXoB(this.f13022zyhKqkFVOX, arrayList)) != null) {
                    arrayList2.add(webvttCueInfoM13092qkFVOXoB);
                }
            }
        } catch (ParserException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
