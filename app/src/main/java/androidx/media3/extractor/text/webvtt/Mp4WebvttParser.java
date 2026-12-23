package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.Yk;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class Mp4WebvttParser implements SubtitleParser {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f12972zyhKqkFVOX = new ParsableByteArray();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Cue m13039RSAaYb(ParsableByteArray parsableByteArray, int i) {
        CharSequence charSequenceM13103zyhKqkFVOX = null;
        Cue.Builder builderM13091RSAaYbLdHgwGP = null;
        while (i > 0) {
            Assertions.m8057EcrQTnpuWeUzy(i >= 8, "Incomplete vtt cue box header found.");
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            int i2 = iM8268zyhKqkFVOX - 8;
            String strM8348XoBRSAaYbLdHgw = Util.m8348XoBRSAaYbLdHgw(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC(), i2);
            parsableByteArray.m8261ixm(i2);
            i = (i - 8) - i2;
            if (iM8268zyhKqkFVOX2 == 1937011815) {
                builderM13091RSAaYbLdHgwGP = WebvttCueParser.m13091RSAaYbLdHgwGP(strM8348XoBRSAaYbLdHgw);
            } else if (iM8268zyhKqkFVOX2 == 1885436268) {
                charSequenceM13103zyhKqkFVOX = WebvttCueParser.m13103zyhKqkFVOX(null, strM8348XoBRSAaYbLdHgw.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceM13103zyhKqkFVOX == null) {
            charSequenceM13103zyhKqkFVOX = "";
        }
        return builderM13091RSAaYbLdHgwGP != null ? builderM13091RSAaYbLdHgwGP.m8035RSAaYbLdHgwGP(charSequenceM13103zyhKqkFVOX).m8039zyhKqkFVOX() : WebvttCueParser.m13083DjtfZs(charSequenceM13103zyhKqkFVOX);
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
        return 2;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo12794zyhKqkFVOX(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        this.f12972zyhKqkFVOX.m8248YbLdHgwGPDjtfZsN(bArr, i2 + i);
        this.f12972zyhKqkFVOX.m8246x6428a58a(i);
        ArrayList arrayList = new ArrayList();
        while (this.f12972zyhKqkFVOX.m8258zyhKqkFVOX() > 0) {
            Assertions.m8057EcrQTnpuWeUzy(this.f12972zyhKqkFVOX.m8258zyhKqkFVOX() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iM8268zyhKqkFVOX = this.f12972zyhKqkFVOX.m8268zyhKqkFVOX();
            if (this.f12972zyhKqkFVOX.m8268zyhKqkFVOX() == 1987343459) {
                arrayList.add(m13039RSAaYb(this.f12972zyhKqkFVOX, iM8268zyhKqkFVOX - 8));
            } else {
                this.f12972zyhKqkFVOX.m8261ixm(iM8268zyhKqkFVOX - 8);
            }
        }
        consumer.accept(new CuesWithTiming(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
