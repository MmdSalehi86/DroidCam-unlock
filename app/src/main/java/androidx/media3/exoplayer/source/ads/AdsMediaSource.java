package androidx.media3.exoplayer.source.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.source.CompositeMediaSource;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MaskingMediaPeriod;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AdsMediaSource extends CompositeMediaSource<MediaSource.MediaPeriodId> {

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static final MediaSource.MediaPeriodId f10655ixm = new MediaSource.MediaPeriodId(new Object());

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Object f10656xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final DataSpec f10657OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public ComponentListener f10658zyhKq;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final MediaItem.DrmConfiguration f10659XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final MediaSource.Factory f10660eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final AdsLoader f10662OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public Timeline f10663YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final MaskingMediaSource f10665Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final AdViewProvider f10666YbLdHgw;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public AdPlaybackState f10668Cixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final Handler f10667VOXoBRSAaYb = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final Timeline.Period f10664sNJMlCixm = new Timeline.Period();

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public AdMediaSourceHolder[][] f10661x6428a58a = new AdMediaSourceHolder[0][];

    public static final class AdLoadException extends IOException {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f10669hKqkFVOX;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public AdLoadException(int i, Exception exc) {
            super(exc);
            this.f10669hKqkFVOX = i;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static AdLoadException m11184zyhKqkFVOX(Exception exc) {
            return new AdLoadException(0, exc);
        }
    }

    public final class AdMediaSourceHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final List f10670EcrQTnpuWeUzy = new ArrayList();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public MediaSource f10671RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public MediaItem f10672ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaSource.MediaPeriodId f10673zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Timeline f10675oBRSAaY;

        public AdMediaSourceHolder(MediaSource.MediaPeriodId mediaPeriodId) {
            this.f10673zyhKqkFVOX = mediaPeriodId;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long m11185EcrQTnpuWeUzy() {
            Timeline timeline = this.f10675oBRSAaY;
            if (timeline == null) {
                return -9223372036854775807L;
            }
            return timeline.m7845jtfZsNJMlC(0, AdsMediaSource.this.f10664sNJMlCixm).m7850DjtfZs();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m11186RSAaYb() {
            return this.f10671RSAaYb != null;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m11187ixm(Timeline timeline) {
            Assertions.m8063zyhKqkFVOX(timeline.mo7775lCixm() == 1);
            if (this.f10675oBRSAaY == null) {
                Object objMo7777qkFVOXoB = timeline.mo7777qkFVOXoB(0);
                for (int i = 0; i < this.f10670EcrQTnpuWeUzy.size(); i++) {
                    MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) this.f10670EcrQTnpuWeUzy.get(i);
                    maskingMediaPeriod.m10917puWeUzyhK(new MediaSource.MediaPeriodId(objMo7777qkFVOXoB, maskingMediaPeriod.f10379hKqkFVOX.f10406RSAaYb));
                }
            }
            this.f10675oBRSAaY = timeline;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m11188puWeUzyhK(MaskingMediaPeriod maskingMediaPeriod) {
            this.f10670EcrQTnpuWeUzy.remove(maskingMediaPeriod);
            maskingMediaPeriod.m10919xm();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public MediaPeriod m11189zyhKqkFVOX(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
            this.f10670EcrQTnpuWeUzy.add(maskingMediaPeriod);
            MediaSource mediaSource = this.f10671RSAaYb;
            if (mediaSource != null) {
                maskingMediaPeriod.m10914sNJMlCixm(mediaSource);
                maskingMediaPeriod.m10918AaYbLdHgwGPDjtfZ(AdsMediaSource.this.new AdPrepareListener((MediaItem) Assertions.m8066oBRSAaY(this.f10672ixm)));
            }
            Timeline timeline = this.f10675oBRSAaY;
            if (timeline != null) {
                maskingMediaPeriod.m10917puWeUzyhK(new MediaSource.MediaPeriodId(timeline.mo7777qkFVOXoB(0), mediaPeriodId.f10406RSAaYb));
            }
            return maskingMediaPeriod;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean m11190jtfZsNJMlC() {
            return this.f10670EcrQTnpuWeUzy.isEmpty();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m11191qkFVOXoBRSAaY() {
            if (m11186RSAaYb()) {
                AdsMediaSource.this.m10796yhKqkFVOX(this.f10673zyhKqkFVOX);
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m11192oBRSAaY(MediaSource mediaSource, MediaItem mediaItem) {
            this.f10671RSAaYb = mediaSource;
            this.f10672ixm = mediaItem;
            for (int i = 0; i < this.f10670EcrQTnpuWeUzy.size(); i++) {
                MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) this.f10670EcrQTnpuWeUzy.get(i);
                maskingMediaPeriod.m10914sNJMlCixm(mediaSource);
                maskingMediaPeriod.m10918AaYbLdHgwGPDjtfZ(AdsMediaSource.this.new AdPrepareListener(mediaItem));
            }
            AdsMediaSource.this.m10802Cixm(this.f10673zyhKqkFVOX, mediaSource);
        }
    }

    public final class AdPrepareListener implements MaskingMediaPeriod.PrepareListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaItem f10677zyhKqkFVOX;

        public AdPrepareListener(MediaItem mediaItem) {
            this.f10677zyhKqkFVOX = mediaItem;
        }

        @Override // androidx.media3.exoplayer.source.MaskingMediaPeriod.PrepareListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo10920EcrQTnpuWeUzy(final MediaSource.MediaPeriodId mediaPeriodId) {
            AdsMediaSource.this.f10667VOXoBRSAaYb.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.AdPrepareListener adPrepareListener = this.f10715hKqkFVOX;
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
                    AdsMediaSource.this.f10662OXoBRSAa.m11166RSAaYb(AdsMediaSource.this, mediaPeriodId2.f10405EcrQTnpuWeUzy, mediaPeriodId2.f10407ixm);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.MaskingMediaPeriod.PrepareListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo10921zyhKqkFVOX(final MediaSource.MediaPeriodId mediaPeriodId, final IOException iOException) {
            AdsMediaSource.this.m10741Cixm(mediaPeriodId).m10950RSAaYbLdHgwGP(new LoadEventInfo(LoadEventInfo.m10909zyhKqkFVOX(), new DataSpec(((MediaItem.LocalConfiguration) Assertions.m8066oBRSAaY(this.f10677zyhKqkFVOX.f7356EcrQTnpuWeUzy)).f7459zyhKqkFVOX), SystemClock.elapsedRealtime()), 6, AdLoadException.m11184zyhKqkFVOX(iOException), true);
            AdsMediaSource.this.f10667VOXoBRSAaYb.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.AdPrepareListener adPrepareListener = this.f10718hKqkFVOX;
                    MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodId;
                    AdsMediaSource.this.f10662OXoBRSAa.m11167ixm(AdsMediaSource.this, mediaPeriodId2.f10405EcrQTnpuWeUzy, mediaPeriodId2.f10407ixm, iOException);
                }
            });
        }
    }

    public final class ComponentListener implements AdsLoader.EventListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public volatile boolean f10678EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Handler f10680zyhKqkFVOX = Util.m8342VOXoBRSAa();

        public ComponentListener() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m11195zyhKqkFVOX() {
            this.f10678EcrQTnpuWeUzy = true;
            this.f10680zyhKqkFVOX.removeCallbacksAndMessages(null);
        }
    }

    public AdsMediaSource(MediaSource mediaSource, DataSpec dataSpec, Object obj, MediaSource.Factory factory, AdsLoader adsLoader, AdViewProvider adViewProvider) {
        this.f10665Cixm = new MaskingMediaSource(mediaSource, true);
        this.f10659XoBRSAaYbLdHgw = ((MediaItem.LocalConfiguration) Assertions.m8066oBRSAaY(mediaSource.mo10823OXoBRSAa().f7356EcrQTnpuWeUzy)).f7457ixm;
        this.f10660eUzyhK = factory;
        this.f10662OXoBRSAa = adsLoader;
        this.f10666YbLdHgw = adViewProvider;
        this.f10657OXoBRS = dataSpec;
        this.f10656xb13f1487 = obj;
        adsLoader.m11169oBRSAaY(factory.mo10869jtfZsNJMlC());
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        super.mo10742AaYbLdH();
        final ComponentListener componentListener = (ComponentListener) Assertions.m8066oBRSAaY(this.f10658zyhKq);
        this.f10658zyhKq = null;
        componentListener.m11195zyhKqkFVOX();
        this.f10663YbLdHgwGPDjtfZsN = null;
        this.f10668Cixm = null;
        this.f10661x6428a58a = new AdMediaSourceHolder[0][];
        this.f10667VOXoBRSAaYb.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource adsMediaSource = this.f10713hKqkFVOX;
                adsMediaSource.f10662OXoBRSAa.m11165EcrQTnpuWeUzy(adsMediaSource, componentListener);
            }
        });
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m11179JMlC() {
        MediaItem mediaItemM7506zyhKqkFVOX;
        AdPlaybackState adPlaybackState = this.f10668Cixm;
        if (adPlaybackState == null) {
            return;
        }
        for (int i = 0; i < this.f10661x6428a58a.length; i++) {
            int i2 = 0;
            while (true) {
                AdMediaSourceHolder[] adMediaSourceHolderArr = this.f10661x6428a58a[i];
                if (i2 < adMediaSourceHolderArr.length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr[i2];
                    AdPlaybackState.AdGroup adGroupM7314zyhKqkFVOX = adPlaybackState.m7314zyhKqkFVOX(i);
                    if (adMediaSourceHolder != null && !adMediaSourceHolder.m11186RSAaYb()) {
                        MediaItem[] mediaItemArr = adGroupM7314zyhKqkFVOX.f7135oBRSAaY;
                        if (i2 < mediaItemArr.length && (mediaItemM7506zyhKqkFVOX = mediaItemArr[i2]) != null) {
                            if (this.f10659XoBRSAaYbLdHgw != null) {
                                mediaItemM7506zyhKqkFVOX = mediaItemM7506zyhKqkFVOX.m7499zyhKqkFVOX().m7504ixm(this.f10659XoBRSAaYbLdHgw).m7506zyhKqkFVOX();
                            }
                            adMediaSourceHolder.m11192oBRSAaY(this.f10660eUzyhK.mo10861EcrQTnpuWeUzy(mediaItemM7506zyhKqkFVOX), mediaItemM7506zyhKqkFVOX);
                        }
                    }
                    i2++;
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        if (((AdPlaybackState) Assertions.m8066oBRSAaY(this.f10668Cixm)).f7112EcrQTnpuWeUzy <= 0 || !mediaPeriodId.m10936ixm()) {
            MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
            maskingMediaPeriod.m10914sNJMlCixm(this.f10665Cixm);
            maskingMediaPeriod.m10917puWeUzyhK(mediaPeriodId);
            return maskingMediaPeriod;
        }
        int i = mediaPeriodId.f10405EcrQTnpuWeUzy;
        int i2 = mediaPeriodId.f10407ixm;
        AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f10661x6428a58a;
        AdMediaSourceHolder[] adMediaSourceHolderArr2 = adMediaSourceHolderArr[i];
        if (adMediaSourceHolderArr2.length <= i2) {
            adMediaSourceHolderArr[i] = (AdMediaSourceHolder[]) Arrays.copyOf(adMediaSourceHolderArr2, i2 + 1);
        }
        AdMediaSourceHolder adMediaSourceHolder = this.f10661x6428a58a[i][i2];
        if (adMediaSourceHolder == null) {
            adMediaSourceHolder = new AdMediaSourceHolder(mediaPeriodId);
            this.f10661x6428a58a[i][i2] = adMediaSourceHolder;
            m11179JMlC();
        }
        return adMediaSourceHolder.m11189zyhKqkFVOX(mediaPeriodId, allocator, j);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo10797yhKqkFVOXoB(MediaSource.MediaPeriodId mediaPeriodId, MediaSource mediaSource, Timeline timeline) {
        if (mediaPeriodId.m10936ixm()) {
            ((AdMediaSourceHolder) Assertions.m8066oBRSAaY(this.f10661x6428a58a[mediaPeriodId.f10405EcrQTnpuWeUzy][mediaPeriodId.f10407ixm])).m11187ixm(timeline);
        } else {
            Assertions.m8063zyhKqkFVOX(timeline.mo7775lCixm() == 1);
            this.f10663YbLdHgwGPDjtfZsN = timeline;
        }
        m11182qkFVOXoBRSAaY();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo10801sNJMlC(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        return mediaPeriodId.m10936ixm() ? mediaPeriodId : mediaPeriodId2;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public MediaItem mo10823OXoBRSAa() {
        return this.f10665Cixm.mo10823OXoBRSAa();
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final void m11182qkFVOXoBRSAaY() {
        Timeline timeline = this.f10663YbLdHgwGPDjtfZsN;
        AdPlaybackState adPlaybackState = this.f10668Cixm;
        if (adPlaybackState == null || timeline == null) {
            return;
        }
        if (adPlaybackState.f7112EcrQTnpuWeUzy == 0) {
            m10739x30d4d93a(timeline);
        } else {
            this.f10668Cixm = adPlaybackState.m7315jtfZsNJMlC(m11183x9b5a29ab());
            m10739x30d4d93a(new SinglePeriodAdTimeline(timeline, this.f10668Cixm));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) mediaPeriod;
        MediaSource.MediaPeriodId mediaPeriodId = maskingMediaPeriod.f10379hKqkFVOX;
        if (!mediaPeriodId.m10936ixm()) {
            maskingMediaPeriod.m10919xm();
            return;
        }
        AdMediaSourceHolder adMediaSourceHolder = (AdMediaSourceHolder) Assertions.m8066oBRSAaY(this.f10661x6428a58a[mediaPeriodId.f10405EcrQTnpuWeUzy][mediaPeriodId.f10407ixm]);
        adMediaSourceHolder.m11188puWeUzyhK(maskingMediaPeriod);
        if (adMediaSourceHolder.m11190jtfZsNJMlC()) {
            adMediaSourceHolder.m11191qkFVOXoBRSAaY();
            this.f10661x6428a58a[mediaPeriodId.f10405EcrQTnpuWeUzy][mediaPeriodId.f10407ixm] = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public void mo10757jtfZsNJMl(TransferListener transferListener) {
        super.mo10757jtfZsNJMl(transferListener);
        final ComponentListener componentListener = new ComponentListener();
        this.f10658zyhKq = componentListener;
        this.f10663YbLdHgwGPDjtfZsN = this.f10665Cixm.m10922lCixm();
        m10802Cixm(f10655ixm, this.f10665Cixm);
        this.f10667VOXoBRSAaYb.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource adsMediaSource = this.f10720hKqkFVOX;
                adsMediaSource.f10662OXoBRSAa.m11168zyhKqkFVOX(adsMediaSource, adsMediaSource.f10657OXoBRS, adsMediaSource.f10656xb13f1487, adsMediaSource.f10666YbLdHgw, componentListener);
            }
        });
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final long[][] m11183x9b5a29ab() {
        long[][] jArr = new long[this.f10661x6428a58a.length][];
        int i = 0;
        while (true) {
            AdMediaSourceHolder[][] adMediaSourceHolderArr = this.f10661x6428a58a;
            if (i >= adMediaSourceHolderArr.length) {
                return jArr;
            }
            jArr[i] = new long[adMediaSourceHolderArr[i].length];
            int i2 = 0;
            while (true) {
                AdMediaSourceHolder[] adMediaSourceHolderArr2 = this.f10661x6428a58a[i];
                if (i2 < adMediaSourceHolderArr2.length) {
                    AdMediaSourceHolder adMediaSourceHolder = adMediaSourceHolderArr2[i2];
                    jArr[i][i2] = adMediaSourceHolder == null ? -9223372036854775807L : adMediaSourceHolder.m11185EcrQTnpuWeUzy();
                    i2++;
                }
            }
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo10758hKqkFVOX(MediaItem mediaItem) {
        this.f10665Cixm.mo10758hKqkFVOX(mediaItem);
    }
}
