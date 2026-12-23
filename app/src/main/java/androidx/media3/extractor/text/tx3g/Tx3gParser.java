package androidx.media3.extractor.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.Yk;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Tx3gParser implements SubtitleParser {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f12965EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f12966RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f12967ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f12968zyhKqkFVOX = new ParsableByteArray();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final float f12969jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f12970qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f12971oBRSAaY;

    public Tx3gParser(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f12967ixm = 0;
            this.f12966RSAaYb = -1;
            this.f12971oBRSAaY = "sans-serif";
            this.f12965EcrQTnpuWeUzy = false;
            this.f12969jtfZsNJMlC = 0.85f;
            this.f12970qkFVOXoBRSAaY = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f12967ixm = bArr[24];
        this.f12966RSAaYb = ((bArr[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.f12971oBRSAaY = "Serif".equals(Util.m8348XoBRSAaYbLdHgw(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.f12970qkFVOXoBRSAaY = i;
        boolean z = (bArr[0] & 32) != 0;
        this.f12965EcrQTnpuWeUzy = z;
        if (z) {
            this.f12969jtfZsNJMlC = Util.m8371RSAaYbLdHgwGP(((bArr[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.f12969jtfZsNJMlC = 0.85f;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m13034puWeUzyhK(ParsableByteArray parsableByteArray) {
        Assertions.m8063zyhKqkFVOX(parsableByteArray.m8258zyhKqkFVOX() >= 2);
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        if (iM8233OXoBRS == 0) {
            return "";
        }
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        Charset charsetM8270VOXoBRSAaYb = parsableByteArray.m8270VOXoBRSAaYb();
        int iM8264jtfZsNJMlC2 = iM8233OXoBRS - (parsableByteArray.m8264jtfZsNJMlC() - iM8264jtfZsNJMlC);
        if (charsetM8270VOXoBRSAaYb == null) {
            charsetM8270VOXoBRSAaYb = AbstractC2498yhKqkFVOX.f23469ixm;
        }
        return parsableByteArray.m8228lCixm(iM8264jtfZsNJMlC2, charsetM8270VOXoBRSAaYb);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m13035jtfZsNJMlC(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m13036qkFVOXoBRSAaY(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m13037oBRSAaY(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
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

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m13038RSAaYb(ParsableByteArray parsableByteArray, SpannableStringBuilder spannableStringBuilder) {
        Assertions.m8063zyhKqkFVOX(parsableByteArray.m8258zyhKqkFVOX() >= 12);
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        int iM8233OXoBRS2 = parsableByteArray.m8233OXoBRS();
        parsableByteArray.m8261ixm(2);
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        parsableByteArray.m8261ixm(1);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (iM8233OXoBRS2 > spannableStringBuilder.length()) {
            Log.m8166puWeUzyhK("Tx3gParser", "Truncating styl end (" + iM8233OXoBRS2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iM8233OXoBRS2 = spannableStringBuilder.length();
        }
        int i = iM8233OXoBRS2;
        if (iM8233OXoBRS < i) {
            m13035jtfZsNJMlC(spannableStringBuilder, iM8236EcrQTnpuWeU, this.f12967ixm, iM8233OXoBRS, i, 0);
            m13037oBRSAaY(spannableStringBuilder, iM8268zyhKqkFVOX, this.f12966RSAaYb, iM8233OXoBRS, i, 0);
            return;
        }
        Log.m8166puWeUzyhK("Tx3gParser", "Ignoring styl with start (" + iM8233OXoBRS + ") >= end (" + i + ").");
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo12793ixm() {
        return 2;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo12794zyhKqkFVOX(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        this.f12968zyhKqkFVOX.m8248YbLdHgwGPDjtfZsN(bArr, i2 + i);
        this.f12968zyhKqkFVOX.m8246x6428a58a(i);
        String strM13034puWeUzyhK = m13034puWeUzyhK(this.f12968zyhKqkFVOX);
        if (strM13034puWeUzyhK.isEmpty()) {
            consumer.accept(new CuesWithTiming(TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM13034puWeUzyhK);
        m13035jtfZsNJMlC(spannableStringBuilder, this.f12967ixm, 0, 0, spannableStringBuilder.length(), 16711680);
        m13037oBRSAaY(spannableStringBuilder, this.f12966RSAaYb, -1, 0, spannableStringBuilder.length(), 16711680);
        m13036qkFVOXoBRSAaY(spannableStringBuilder, this.f12971oBRSAaY, 0, spannableStringBuilder.length());
        float fM8371RSAaYbLdHgwGP = this.f12969jtfZsNJMlC;
        while (this.f12968zyhKqkFVOX.m8258zyhKqkFVOX() >= 8) {
            int iM8264jtfZsNJMlC = this.f12968zyhKqkFVOX.m8264jtfZsNJMlC();
            int iM8268zyhKqkFVOX = this.f12968zyhKqkFVOX.m8268zyhKqkFVOX();
            int iM8268zyhKqkFVOX2 = this.f12968zyhKqkFVOX.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX2 == 1937013100) {
                Assertions.m8063zyhKqkFVOX(this.f12968zyhKqkFVOX.m8258zyhKqkFVOX() >= 2);
                int iM8233OXoBRS = this.f12968zyhKqkFVOX.m8233OXoBRS();
                for (int i3 = 0; i3 < iM8233OXoBRS; i3++) {
                    m13038RSAaYb(this.f12968zyhKqkFVOX, spannableStringBuilder);
                }
            } else if (iM8268zyhKqkFVOX2 == 1952608120 && this.f12965EcrQTnpuWeUzy) {
                Assertions.m8063zyhKqkFVOX(this.f12968zyhKqkFVOX.m8258zyhKqkFVOX() >= 2);
                fM8371RSAaYbLdHgwGP = Util.m8371RSAaYbLdHgwGP(this.f12968zyhKqkFVOX.m8233OXoBRS() / this.f12970qkFVOXoBRSAaY, 0.0f, 0.95f);
            }
            this.f12968zyhKqkFVOX.m8246x6428a58a(iM8264jtfZsNJMlC + iM8268zyhKqkFVOX);
        }
        consumer.accept(new CuesWithTiming(TnpuWeUzyhK.m22172hKqkFVOX(new Cue.Builder().m8035RSAaYbLdHgwGP(spannableStringBuilder).m8038puWeUzyhK(fM8371RSAaYbLdHgwGP, 0).m8033lCixm(0).m8039zyhKqkFVOX()), -9223372036854775807L, -9223372036854775807L));
    }
}
