package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.Q7;

/* JADX INFO: loaded from: classes.dex */
public final class ExternallyLoadedMediaSource extends BaseMediaSource {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final ExternalLoader f10340lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public MediaItem f10341EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final long f10342ZsNJMlCixm;

    public static final class Factory implements MediaSource.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final ExternalLoader f10343EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f10344zyhKqkFVOX;

        public Factory(long j, ExternalLoader externalLoader) {
            this.f10344zyhKqkFVOX = j;
            this.f10343EcrQTnpuWeUzy = externalLoader;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public MediaSource.Factory mo10862RSAaYb(DrmSessionManagerProvider drmSessionManagerProvider) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public MediaSource.Factory mo10866ixm(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ExternallyLoadedMediaSource mo10861EcrQTnpuWeUzy(MediaItem mediaItem) {
            return new ExternallyLoadedMediaSource(mediaItem, this.f10344zyhKqkFVOX, this.f10343EcrQTnpuWeUzy);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public /* synthetic */ MediaSource.Factory mo10867zyhKqkFVOX(SubtitleParser.Factory factory) {
            return Q7.m18623ixm(this, factory);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public int[] mo10869jtfZsNJMlC() {
            return new int[]{4};
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public /* synthetic */ MediaSource.Factory mo10870qkFVOXoBRSAaY(CmcdConfiguration.Factory factory) {
            return Q7.m18622EcrQTnpuWeUzy(this, factory);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public /* synthetic */ MediaSource.Factory mo10873oBRSAaY(boolean z) {
            return Q7.m18624zyhKqkFVOX(this, z);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public void mo10789OXoBRS() {
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaItem mediaItemMo10823OXoBRSAa = mo10823OXoBRSAa();
        Assertions.m8066oBRSAaY(mediaItemMo10823OXoBRSAa.f7356EcrQTnpuWeUzy);
        Assertions.m8064jtfZsNJMlC(mediaItemMo10823OXoBRSAa.f7356EcrQTnpuWeUzy.f7453EcrQTnpuWeUzy, "Externally loaded mediaItems require a MIME type.");
        MediaItem.LocalConfiguration localConfiguration = mediaItemMo10823OXoBRSAa.f7356EcrQTnpuWeUzy;
        return new ExternallyLoadedMediaPeriod(localConfiguration.f7459zyhKqkFVOX, localConfiguration.f7453EcrQTnpuWeUzy, this.f10340lCixm);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public synchronized MediaItem mo10823OXoBRSAa() {
        return this.f10341EcrQTnpuWeU;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        ((ExternallyLoadedMediaPeriod) mediaPeriod).m10903fZsNJMl();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public void mo10757jtfZsNJMl(TransferListener transferListener) {
        m10739x30d4d93a(new SinglePeriodTimeline(this.f10342ZsNJMlCixm, true, false, false, null, mo10823OXoBRSAa()));
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public synchronized void mo10758hKqkFVOX(MediaItem mediaItem) {
        this.f10341EcrQTnpuWeU = mediaItem;
    }

    public ExternallyLoadedMediaSource(MediaItem mediaItem, long j, ExternalLoader externalLoader) {
        this.f10341EcrQTnpuWeU = mediaItem;
        this.f10342ZsNJMlCixm = j;
        this.f10340lCixm = externalLoader;
    }
}
