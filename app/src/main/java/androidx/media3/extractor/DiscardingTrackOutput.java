package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.Um;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class DiscardingTrackOutput implements TrackOutput {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f11795zyhKqkFVOX = new byte[Buffer.SEGMENTING_THRESHOLD];

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ int mo11067EcrQTnpuWeUzy(DataReader dataReader, int i, boolean z) {
        return Um.m19084zyhKqkFVOX(this, dataReader, i, z);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* synthetic */ void mo11070RSAaYb(ParsableByteArray parsableByteArray, int i) {
        Um.m19083EcrQTnpuWeUzy(this, parsableByteArray, i);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo11095ixm(DataReader dataReader, int i, boolean z, int i2) throws EOFException {
        int i3 = dataReader.read(this.f11795zyhKqkFVOX, 0, Math.min(this.f11795zyhKqkFVOX.length, i));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo11100zyhKqkFVOX(ParsableByteArray parsableByteArray, int i, int i2) {
        parsableByteArray.m8261ixm(i);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo9274jtfZsNJMlC(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo11108oBRSAaY(Format format) {
    }
}
