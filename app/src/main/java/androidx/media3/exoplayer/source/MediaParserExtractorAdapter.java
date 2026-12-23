package androidx.media3.exoplayer.source;

import android.media.MediaParser;
import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaParserExtractorAdapter;
import androidx.media3.exoplayer.source.ProgressiveMediaExtractor;
import androidx.media3.exoplayer.source.mediaparser.InputReaderAdapterV30;
import androidx.media3.exoplayer.source.mediaparser.MediaParserUtil;
import androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.H7;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MediaParserExtractorAdapter implements ProgressiveMediaExtractor {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final ProgressiveMediaExtractor.Factory f10399oBRSAaY = new ProgressiveMediaExtractor.Factory() { // from class: com.dev47apps.obsdroidcam.N7
        @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final ProgressiveMediaExtractor mo10934zyhKqkFVOX(PlayerId playerId) {
            return MediaParserExtractorAdapter.m10932qkFVOXoBRSAaY(playerId);
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InputReaderAdapterV30 f10400EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f10401RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final MediaParser f10402ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final OutputConsumerAdapterV30 f10403zyhKqkFVOX;

    public static final class Factory implements ProgressiveMediaExtractor.Factory {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final Map f10404zyhKqkFVOX = new HashMap();

        @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MediaParserExtractorAdapter mo10934zyhKqkFVOX(PlayerId playerId) {
            return new MediaParserExtractorAdapter(playerId, f10404zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static /* synthetic */ ProgressiveMediaExtractor m10932qkFVOXoBRSAaY(PlayerId playerId) {
        return new MediaParserExtractorAdapter(playerId, AbstractC1985TnpuWeUzyhK.m24367fZsNJMl());
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo10760EcrQTnpuWeUzy() {
        return this.f10400EcrQTnpuWeUzy.getPosition();
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo10761RSAaYb() {
        if ("android.media.mediaparser.Mp3Parser".equals(this.f10401RSAaYb)) {
            this.f10403zyhKqkFVOX.m11315zyhKqkFVOX();
        }
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10762ixm() {
        this.f10402ixm.release();
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10763zyhKqkFVOX(long j, long j2) {
        this.f10400EcrQTnpuWeUzy.m11297EcrQTnpuWeUzy(j);
        Pair pairM11314puWeUzyhK = this.f10403zyhKqkFVOX.m11314puWeUzyhK(j2);
        this.f10402ixm.seek(H7.m17622zyhKqkFVOX(H7.m17622zyhKqkFVOX(pairM11314puWeUzyhK.second).position == j ? pairM11314puWeUzyhK.second : pairM11314puWeUzyhK.first));
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo10764jtfZsNJMlC(DataReader dataReader, Uri uri, Map map, long j, long j2, ExtractorOutput extractorOutput) throws IOException {
        this.f10403zyhKqkFVOX.m11309DjtfZs(extractorOutput);
        this.f10400EcrQTnpuWeUzy.m11298ixm(dataReader, j2);
        this.f10400EcrQTnpuWeUzy.m11297EcrQTnpuWeUzy(j);
        String parserName = this.f10402ixm.getParserName();
        if ("android.media.mediaparser.UNKNOWN".equals(parserName)) {
            this.f10402ixm.advance(this.f10400EcrQTnpuWeUzy);
            String parserName2 = this.f10402ixm.getParserName();
            this.f10401RSAaYb = parserName2;
            this.f10403zyhKqkFVOX.m11317zyhKq(parserName2);
            return;
        }
        if (parserName.equals(this.f10401RSAaYb)) {
            return;
        }
        String parserName3 = this.f10402ixm.getParserName();
        this.f10401RSAaYb = parserName3;
        this.f10403zyhKqkFVOX.m11317zyhKq(parserName3);
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public int mo10765oBRSAaY(PositionHolder positionHolder) throws IOException {
        boolean zAdvance = this.f10402ixm.advance(this.f10400EcrQTnpuWeUzy);
        long jM11299zyhKqkFVOX = this.f10400EcrQTnpuWeUzy.m11299zyhKqkFVOX();
        positionHolder.f11871zyhKqkFVOX = jM11299zyhKqkFVOX;
        if (zAdvance) {
            return jM11299zyhKqkFVOX != -1 ? 1 : 0;
        }
        return -1;
    }

    public MediaParserExtractorAdapter(PlayerId playerId, Map map) {
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30();
        this.f10403zyhKqkFVOX = outputConsumerAdapterV30;
        this.f10400EcrQTnpuWeUzy = new InputReaderAdapterV30();
        MediaParser mediaParserCreate = MediaParser.create(outputConsumerAdapterV30, new String[0]);
        this.f10402ixm = mediaParserCreate;
        Boolean bool = Boolean.TRUE;
        mediaParserCreate.setParameter("android.media.mediaparser.eagerlyExposeTrackType", bool);
        mediaParserCreate.setParameter("android.media.mediaparser.inBandCryptoInfo", bool);
        mediaParserCreate.setParameter("android.media.mediaparser.includeSupplementalData", bool);
        for (Map.Entry entry : map.entrySet()) {
            this.f10402ixm.setParameter((String) entry.getKey(), entry.getValue());
        }
        this.f10401RSAaYb = "android.media.mediaparser.UNKNOWN";
        if (Util.f8239zyhKqkFVOX >= 31) {
            MediaParserUtil.m11300zyhKqkFVOX(this.f10402ixm, playerId);
        }
    }
}
