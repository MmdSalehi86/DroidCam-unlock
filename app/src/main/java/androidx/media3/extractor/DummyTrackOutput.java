package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class DummyTrackOutput implements TrackOutput {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DiscardingTrackOutput f11814zyhKqkFVOX = new DiscardingTrackOutput();

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public int mo11067EcrQTnpuWeUzy(DataReader dataReader, int i, boolean z) {
        return this.f11814zyhKqkFVOX.mo11067EcrQTnpuWeUzy(dataReader, i, z);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo11070RSAaYb(ParsableByteArray parsableByteArray, int i) {
        this.f11814zyhKqkFVOX.mo11070RSAaYb(parsableByteArray, i);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo11095ixm(DataReader dataReader, int i, boolean z, int i2) {
        return this.f11814zyhKqkFVOX.mo11095ixm(dataReader, i, z, i2);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo11100zyhKqkFVOX(ParsableByteArray parsableByteArray, int i, int i2) {
        this.f11814zyhKqkFVOX.mo11100zyhKqkFVOX(parsableByteArray, i, i2);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo9274jtfZsNJMlC(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
        this.f11814zyhKqkFVOX.mo9274jtfZsNJMlC(j, i, i2, i3, cryptoData);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo11108oBRSAaY(Format format) {
        this.f11814zyhKqkFVOX.mo11108oBRSAaY(format);
    }
}
