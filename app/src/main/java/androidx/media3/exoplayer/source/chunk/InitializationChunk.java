package androidx.media3.exoplayer.source.chunk;

import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.extractor.DefaultExtractorInput;

/* JADX INFO: loaded from: classes.dex */
public final class InitializationChunk extends Chunk {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f10790DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ChunkExtractor f10791fZsNJMl;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public volatile boolean f10792qkFVOXoB;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ChunkExtractor.TrackOutputProvider f10793YbLdHgwGPDjtfZsN;

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public void load() {
        if (this.f10790DjtfZs == 0) {
            this.f10791fZsNJMl.mo11252EcrQTnpuWeUzy(this.f10793YbLdHgwGPDjtfZsN, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            DataSpec dataSpecM8510oBRSAaY = this.f10746EcrQTnpuWeUzy.m8510oBRSAaY(this.f10790DjtfZs);
            StatsDataSource statsDataSource = this.f10748lCixm;
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(statsDataSource, dataSpecM8510oBRSAaY.f8363qkFVOXoBRSAaY, statsDataSource.mo8482EcrQTnpuWeUzy(dataSpecM8510oBRSAaY));
            while (!this.f10792qkFVOXoB && this.f10791fZsNJMl.mo11253zyhKqkFVOX(defaultExtractorInput)) {
                try {
                } catch (Throwable th) {
                    this.f10790DjtfZs = defaultExtractorInput.getPosition() - this.f10746EcrQTnpuWeUzy.f8363qkFVOXoBRSAaY;
                    throw th;
                }
            }
            this.f10790DjtfZs = defaultExtractorInput.getPosition() - this.f10746EcrQTnpuWeUzy.f8363qkFVOXoBRSAaY;
            DataSourceUtil.m8503zyhKqkFVOX(this.f10748lCixm);
        } catch (Throwable th2) {
            DataSourceUtil.m8503zyhKqkFVOX(this.f10748lCixm);
            throw th2;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo11032EcrQTnpuWeUzy() {
        this.f10792qkFVOXoB = true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m11291oBRSAaY(ChunkExtractor.TrackOutputProvider trackOutputProvider) {
        this.f10793YbLdHgwGPDjtfZsN = trackOutputProvider;
    }
}
