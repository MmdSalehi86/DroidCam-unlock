package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
public class ContainerMediaChunk extends BaseMediaChunk {

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f10783EcrQTnpuWeU;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final ChunkExtractor f10784RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final long f10785zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f10786OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public volatile boolean f10787zyhKqkFVOX;

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void load() {
        BaseMediaChunkOutput baseMediaChunkOutputM11248qkFVOXoBRSAaY = m11248qkFVOXoBRSAaY();
        if (this.f10783EcrQTnpuWeU == 0) {
            baseMediaChunkOutputM11248qkFVOXoBRSAaY.m11249EcrQTnpuWeUzy(this.f10785zyhKq);
            ChunkExtractor chunkExtractor = this.f10784RSAaYbLdHgwGP;
            ChunkExtractor.TrackOutputProvider trackOutputProviderM11287lCixm = m11287lCixm(baseMediaChunkOutputM11248qkFVOXoBRSAaY);
            long j = this.f10722fZsNJMl;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.f10785zyhKq;
            long j3 = this.f10724YbLdHgwGPDjtfZsN;
            chunkExtractor.mo11252EcrQTnpuWeUzy(trackOutputProviderM11287lCixm, j2, j3 != -9223372036854775807L ? j3 - this.f10785zyhKq : -9223372036854775807L);
        }
        try {
            DataSpec dataSpecM8510oBRSAaY = this.f10746EcrQTnpuWeUzy.m8510oBRSAaY(this.f10783EcrQTnpuWeU);
            StatsDataSource statsDataSource = this.f10748lCixm;
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(statsDataSource, dataSpecM8510oBRSAaY.f8363qkFVOXoBRSAaY, statsDataSource.mo8482EcrQTnpuWeUzy(dataSpecM8510oBRSAaY));
            do {
                try {
                    if (this.f10787zyhKqkFVOX) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f10783EcrQTnpuWeU = defaultExtractorInput.getPosition() - this.f10746EcrQTnpuWeUzy.f8363qkFVOXoBRSAaY;
                    throw th;
                }
            } while (this.f10784RSAaYbLdHgwGP.mo11253zyhKqkFVOX(defaultExtractorInput));
            m11286fZsNJMl(baseMediaChunkOutputM11248qkFVOXoBRSAaY);
            this.f10783EcrQTnpuWeU = defaultExtractorInput.getPosition() - this.f10746EcrQTnpuWeUzy.f8363qkFVOXoBRSAaY;
            DataSourceUtil.m8503zyhKqkFVOX(this.f10748lCixm);
            this.f10786OXoBRSAaYbL = !this.f10787zyhKqkFVOX;
        } catch (Throwable th2) {
            DataSourceUtil.m8503zyhKqkFVOX(this.f10748lCixm);
            throw th2;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo11032EcrQTnpuWeUzy() {
        this.f10787zyhKqkFVOX = true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m11286fZsNJMl(BaseMediaChunkOutput baseMediaChunkOutput) {
        if (MimeTypes.m7645DjtfZs(this.f10747RSAaYb.f7264qkFVOXoB)) {
            Format format = this.f10747RSAaYb;
            int i = format.f7265Cixm;
            if ((i <= 1 && format.f7255XoBRSAaYbLdHgw <= 1) || i == -1 || format.f7255XoBRSAaYbLdHgw == -1) {
                return;
            }
            TrackOutput trackOutputMo11250RSAaYb = baseMediaChunkOutput.mo11250RSAaYb(0, 4);
            Format format2 = this.f10747RSAaYb;
            int i2 = format2.f7265Cixm * format2.f7255XoBRSAaYbLdHgw;
            long j = (this.f10750puWeUzyhK - this.f10753qkFVOXoBRSAaY) / ((long) i2);
            for (int i3 = 1; i3 < i2; i3++) {
                trackOutputMo11250RSAaYb.mo11070RSAaYb(new ParsableByteArray(), 0);
                trackOutputMo11250RSAaYb.mo9274jtfZsNJMlC(((long) i3) * j, 0, 0, 0, null);
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ChunkExtractor.TrackOutputProvider m11287lCixm(BaseMediaChunkOutput baseMediaChunkOutput) {
        return baseMediaChunkOutput;
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean mo11288oBRSAaY() {
        return this.f10786OXoBRSAaYbL;
    }
}
