package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.mp3.Mp3Extractor;
import com.dev47apps.obsdroidcam.AbstractC0870l3;
import com.dev47apps.obsdroidcam.C1497z0;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Extractor f10211EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ExtractorInput f10212ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ExtractorsFactory f10213zyhKqkFVOX;

    public BundledExtractorsAdapter(ExtractorsFactory extractorsFactory) {
        this.f10213zyhKqkFVOX = extractorsFactory;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long mo10760EcrQTnpuWeUzy() {
        ExtractorInput extractorInput = this.f10212ixm;
        if (extractorInput != null) {
            return extractorInput.getPosition();
        }
        return -1L;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo10761RSAaYb() {
        Extractor extractor = this.f10211EcrQTnpuWeUzy;
        if (extractor == null) {
            return;
        }
        Extractor extractorMo10891EcrQTnpuWeUzy = extractor.mo10891EcrQTnpuWeUzy();
        if (extractorMo10891EcrQTnpuWeUzy instanceof Mp3Extractor) {
            ((Mp3Extractor) extractorMo10891EcrQTnpuWeUzy).m12533qkFVOXoB();
        }
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo10762ixm() {
        Extractor extractor = this.f10211EcrQTnpuWeUzy;
        if (extractor != null) {
            extractor.mo10894ixm();
            this.f10211EcrQTnpuWeUzy = null;
        }
        this.f10212ixm = null;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo10763zyhKqkFVOX(long j, long j2) {
        ((Extractor) Assertions.m8066oBRSAaY(this.f10211EcrQTnpuWeUzy)).mo10896zyhKqkFVOX(j, j2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo10764jtfZsNJMlC(DataReader dataReader, Uri uri, Map map, long j, long j2, ExtractorOutput extractorOutput) throws UnrecognizedInputFormatException {
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataReader, j, j2);
        this.f10212ixm = defaultExtractorInput;
        if (this.f10211EcrQTnpuWeUzy != null) {
            return;
        }
        Extractor[] extractorArrMo12104RSAaYb = this.f10213zyhKqkFVOX.mo12104RSAaYb(uri, map);
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22170zyhKqkFVOX = TnpuWeUzyhK.m22170zyhKqkFVOX(extractorArrMo12104RSAaYb.length);
        if (extractorArrMo12104RSAaYb.length == 1) {
            this.f10211EcrQTnpuWeUzy = extractorArrMo12104RSAaYb[0];
        } else {
            for (Extractor extractor : extractorArrMo12104RSAaYb) {
                try {
                    if (extractor.mo10897qkFVOXoBRSAaY(defaultExtractorInput)) {
                        this.f10211EcrQTnpuWeUzy = extractor;
                        Assertions.m8065qkFVOXoBRSAaY(true);
                        defaultExtractorInput.mo12082fZsNJMl();
                        break;
                    } else {
                        zyhkqkfvoxM22170zyhKqkFVOX.m22179fZsNJMl(extractor.mo10893lCixm());
                        boolean z = this.f10211EcrQTnpuWeUzy != null || defaultExtractorInput.getPosition() == j;
                        Assertions.m8065qkFVOXoBRSAaY(z);
                        defaultExtractorInput.mo12082fZsNJMl();
                    }
                } catch (EOFException unused) {
                    if (this.f10211EcrQTnpuWeUzy != null || defaultExtractorInput.getPosition() == j) {
                    }
                } catch (Throwable th) {
                    Assertions.m8065qkFVOXoBRSAaY(this.f10211EcrQTnpuWeUzy != null || defaultExtractorInput.getPosition() == j);
                    defaultExtractorInput.mo12082fZsNJMl();
                    throw th;
                }
                Assertions.m8065qkFVOXoBRSAaY(z);
                defaultExtractorInput.mo12082fZsNJMl();
            }
            if (this.f10211EcrQTnpuWeUzy == null) {
                throw new UnrecognizedInputFormatException("None of the available extractors (" + C1497z0.m21981qkFVOXoBRSAaY(", ").m21983RSAaYb(AbstractC0870l3.m20673lCixm(TnpuWeUzyhK.m22165ixm(extractorArrMo12104RSAaYb), new InterfaceC1631oBRSAaYbLdHgw() { // from class: com.dev47apps.obsdroidcam.ᐈYᐌÐ㯪b㻞ÓᵒL㪶dၻHῐì㜤g㻌w㚽á㖟GᡖPᾙD㫙jㆦÇ㹘t〨â
                    @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
                    public final Object apply(Object obj) {
                        return ((Extractor) obj).mo10891EcrQTnpuWeUzy().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) Assertions.m8066oBRSAaY(uri), zyhkqkfvoxM22170zyhKqkFVOX.m22183YbLdHgwGPDjtfZsN());
            }
        }
        this.f10211EcrQTnpuWeUzy.mo10895puWeUzyhK(extractorOutput);
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int mo10765oBRSAaY(PositionHolder positionHolder) {
        return ((Extractor) Assertions.m8066oBRSAaY(this.f10211EcrQTnpuWeUzy)).mo10892fZsNJMl((ExtractorInput) Assertions.m8066oBRSAaY(this.f10212ixm), positionHolder);
    }
}
