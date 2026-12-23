package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
public final class SingleSampleMediaChunk extends BaseMediaChunk {

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f10804EcrQTnpuWeU;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Format f10805RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int f10806zyhKq;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f10807zyhKqkFVOX;

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public void load() {
        BaseMediaChunkOutput baseMediaChunkOutputM11248qkFVOXoBRSAaY = m11248qkFVOXoBRSAaY();
        baseMediaChunkOutputM11248qkFVOXoBRSAaY.m11249EcrQTnpuWeUzy(0L);
        TrackOutput trackOutputMo11250RSAaYb = baseMediaChunkOutputM11248qkFVOXoBRSAaY.mo11250RSAaYb(0, this.f10806zyhKq);
        trackOutputMo11250RSAaYb.mo11108oBRSAaY(this.f10805RSAaYbLdHgwGP);
        try {
            long jMo8482EcrQTnpuWeUzy = this.f10748lCixm.mo8482EcrQTnpuWeUzy(this.f10746EcrQTnpuWeUzy.m8510oBRSAaY(this.f10804EcrQTnpuWeU));
            if (jMo8482EcrQTnpuWeUzy != -1) {
                jMo8482EcrQTnpuWeUzy += this.f10804EcrQTnpuWeU;
            }
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.f10748lCixm, this.f10804EcrQTnpuWeU, jMo8482EcrQTnpuWeUzy);
            for (int iMo11067EcrQTnpuWeUzy = 0; iMo11067EcrQTnpuWeUzy != -1; iMo11067EcrQTnpuWeUzy = trackOutputMo11250RSAaYb.mo11067EcrQTnpuWeUzy(defaultExtractorInput, Integer.MAX_VALUE, true)) {
                this.f10804EcrQTnpuWeU += (long) iMo11067EcrQTnpuWeUzy;
            }
            trackOutputMo11250RSAaYb.mo9274jtfZsNJMlC(this.f10753qkFVOXoBRSAaY, 1, (int) this.f10804EcrQTnpuWeU, 0, null);
            DataSourceUtil.m8503zyhKqkFVOX(this.f10748lCixm);
            this.f10807zyhKqkFVOX = true;
        } catch (Throwable th) {
            DataSourceUtil.m8503zyhKqkFVOX(this.f10748lCixm);
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo11032EcrQTnpuWeUzy() {
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11288oBRSAaY() {
        return this.f10807zyhKqkFVOX;
    }
}
