package androidx.media3.exoplayer.source;

import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.source.ProgressiveMediaExtractor;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.Q7;

/* JADX INFO: loaded from: classes.dex */
public final class ProgressiveMediaSource extends BaseMediaSource implements ProgressiveMediaPeriod.Listener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final DataSource.Factory f10506lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public TransferListener f10507xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f10508OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final DrmSessionManager f10509EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final int f10510XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f10511eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final ProgressiveMediaExtractor.Factory f10512ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public long f10513OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final LoadErrorHandlingPolicy f10514Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f10515YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public MediaItem f10516VOXoBRSAaYb;

    public static final class Factory implements MediaSourceFactory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ProgressiveMediaExtractor.Factory f10518EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public LoadErrorHandlingPolicy f10519RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public DrmSessionManagerProvider f10520ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final DataSource.Factory f10521zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f10522oBRSAaY;

        public Factory(DataSource.Factory factory, final ExtractorsFactory extractorsFactory) {
            this(factory, new ProgressiveMediaExtractor.Factory() { // from class: com.dev47apps.obsdroidcam.Bd
                @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final ProgressiveMediaExtractor mo10934zyhKqkFVOX(PlayerId playerId) {
                    return ProgressiveMediaSource.Factory.m11039puWeUzyhK(extractorsFactory, playerId);
                }
            });
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static /* synthetic */ ProgressiveMediaExtractor m11039puWeUzyhK(ExtractorsFactory extractorsFactory, PlayerId playerId) {
            return new BundledExtractorsAdapter(extractorsFactory);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Factory mo10862RSAaYb(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f10520ixm = (DrmSessionManagerProvider) Assertions.m8064jtfZsNJMlC(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ProgressiveMediaSource mo10861EcrQTnpuWeUzy(MediaItem mediaItem) {
            Assertions.m8066oBRSAaY(mediaItem.f7356EcrQTnpuWeUzy);
            return new ProgressiveMediaSource(mediaItem, this.f10521zyhKqkFVOX, this.f10518EcrQTnpuWeUzy, this.f10520ixm.mo10200zyhKqkFVOX(mediaItem), this.f10519RSAaYb, this.f10522oBRSAaY);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public /* synthetic */ MediaSource.Factory mo10867zyhKqkFVOX(SubtitleParser.Factory factory) {
            return Q7.m18623ixm(this, factory);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Factory mo10866ixm(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f10519RSAaYb = (LoadErrorHandlingPolicy) Assertions.m8064jtfZsNJMlC(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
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

        public Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2) {
            this(factory, factory2, new DefaultDrmSessionManagerProvider(), new DefaultLoadErrorHandlingPolicy(), 1048576);
        }

        public Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManagerProvider drmSessionManagerProvider, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i) {
            this.f10521zyhKqkFVOX = factory;
            this.f10518EcrQTnpuWeUzy = factory2;
            this.f10520ixm = drmSessionManagerProvider;
            this.f10519RSAaYb = loadErrorHandlingPolicy;
            this.f10522oBRSAaY = i;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public void mo10789OXoBRS() {
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        this.f10509EcrQTnpuWeU.mo10178ixm();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        DataSource dataSourceMo8498zyhKqkFVOX = this.f10506lCixm.mo8498zyhKqkFVOX();
        TransferListener transferListener = this.f10507xb13f1487;
        if (transferListener != null) {
            dataSourceMo8498zyhKqkFVOX.mo8483RSAaYb(transferListener);
        }
        MediaItem.LocalConfiguration localConfigurationM11037xm = m11037xm();
        return new ProgressiveMediaPeriod(localConfigurationM11037xm.f7459zyhKqkFVOX, dataSourceMo8498zyhKqkFVOX, this.f10512ZsNJMlCixm.mo10934zyhKqkFVOX(m10753JMlC()), this.f10509EcrQTnpuWeU, m10745SAaYbLdH(mediaPeriodId), this.f10514Cixm, m10741Cixm(mediaPeriodId), this, allocator, localConfigurationM11037xm.f7460jtfZsNJMlC, this.f10510XoBRSAaYbLdHgw, Util.m8364zyhKq(localConfigurationM11037xm.f7455fZsNJMl));
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaPeriod.Listener
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public void mo11035eUzyhK(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.f10513OXoBRSAa;
        }
        if (!this.f10511eUzyhK && this.f10513OXoBRSAa == j && this.f10515YbLdHgw == z && this.f10508OXoBRS == z2) {
            return;
        }
        this.f10513OXoBRSAa = j;
        this.f10515YbLdHgw = z;
        this.f10508OXoBRS = z2;
        this.f10511eUzyhK = false;
        m11038qkFVOXoB();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public synchronized MediaItem mo10823OXoBRSAa() {
        return this.f10516VOXoBRSAaYb;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final MediaItem.LocalConfiguration m11037xm() {
        return (MediaItem.LocalConfiguration) Assertions.m8066oBRSAaY(mo10823OXoBRSAa().f7356EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m11038qkFVOXoB() {
        Timeline singlePeriodTimeline = new SinglePeriodTimeline(this.f10513OXoBRSAa, this.f10515YbLdHgw, false, this.f10508OXoBRS, null, mo10823OXoBRSAa());
        if (this.f10511eUzyhK) {
            singlePeriodTimeline = new ForwardingTimeline(singlePeriodTimeline) { // from class: androidx.media3.exoplayer.source.ProgressiveMediaSource.1
                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
                public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
                    super.mo7776RSAaYbLdHgwGP(i, window, j);
                    window.f7832YbLdHgwGPDjtfZsN = true;
                    return window;
                }

                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
                public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
                    super.mo7781qkFVOXoBRSAaY(i, period, z);
                    period.f7798jtfZsNJMlC = true;
                    return period;
                }
            };
        }
        m10739x30d4d93a(singlePeriodTimeline);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        ((ProgressiveMediaPeriod) mediaPeriod).m11019MlCixm();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public void mo10757jtfZsNJMl(TransferListener transferListener) {
        this.f10507xb13f1487 = transferListener;
        this.f10509EcrQTnpuWeU.mo10179zyhKqkFVOX((Looper) Assertions.m8066oBRSAaY(Looper.myLooper()), m10753JMlC());
        this.f10509EcrQTnpuWeU.mo10183oBRSAaY();
        m11038qkFVOXoB();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public synchronized void mo10758hKqkFVOX(MediaItem mediaItem) {
        this.f10516VOXoBRSAaYb = mediaItem;
    }

    public ProgressiveMediaSource(MediaItem mediaItem, DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i) {
        this.f10516VOXoBRSAaYb = mediaItem;
        this.f10506lCixm = factory;
        this.f10512ZsNJMlCixm = factory2;
        this.f10509EcrQTnpuWeU = drmSessionManager;
        this.f10514Cixm = loadErrorHandlingPolicy;
        this.f10510XoBRSAaYbLdHgw = i;
        this.f10511eUzyhK = true;
        this.f10513OXoBRSAa = -9223372036854775807L;
    }
}
