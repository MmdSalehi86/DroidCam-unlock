package androidx.media3.exoplayer.source.preload;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.WrappingMediaSource;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.Q7;

/* JADX INFO: loaded from: classes.dex */
public final class PreloadMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Allocator f10861xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final RendererCapabilities[] f10862OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f10863zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean f10864LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final PreloadControl f10865eUzyhK;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public Pair f10866x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final TrackSelector f10867OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public long f10868YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f10869sNJMlCixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final BandwidthMeter f10870YbLdHgw;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public Pair f10871ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final Handler f10872VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public Timeline f10873Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f10874Cixm;

    public static final class Factory implements MediaSource.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Looper f10875EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final TrackSelector f10876RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Allocator f10877ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaSource.Factory f10878zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final RendererCapabilities[] f10879jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final PreloadControl f10880qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final BandwidthMeter f10881oBRSAaY;

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Factory mo10862RSAaYb(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f10878zyhKqkFVOX.mo10862RSAaYb(drmSessionManagerProvider);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Factory mo10870qkFVOXoBRSAaY(CmcdConfiguration.Factory factory) {
            this.f10878zyhKqkFVOX.mo10870qkFVOXoBRSAaY(factory);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PreloadMediaSource mo10861EcrQTnpuWeUzy(MediaItem mediaItem) {
            return new PreloadMediaSource(this.f10878zyhKqkFVOX.mo10861EcrQTnpuWeUzy(mediaItem), this.f10880qkFVOXoBRSAaY, this.f10876RSAaYb, this.f10881oBRSAaY, this.f10879jtfZsNJMlC, this.f10877ixm, this.f10875EcrQTnpuWeUzy);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public /* synthetic */ MediaSource.Factory mo10867zyhKqkFVOX(SubtitleParser.Factory factory) {
            return Q7.m18623ixm(this, factory);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Factory mo10866ixm(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f10878zyhKqkFVOX.mo10866ixm(loadErrorHandlingPolicy);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public int[] mo10869jtfZsNJMlC() {
            return this.f10878zyhKqkFVOX.mo10869jtfZsNJMlC();
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public /* synthetic */ MediaSource.Factory mo10873oBRSAaY(boolean z) {
            return Q7.m18624zyhKqkFVOX(this, z);
        }
    }

    public static class MediaPeriodKey {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Long f10882EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaSource.MediaPeriodId f10883zyhKqkFVOX;

        public MediaPeriodKey(MediaSource.MediaPeriodId mediaPeriodId, long j) {
            this.f10883zyhKqkFVOX = mediaPeriodId;
            this.f10882EcrQTnpuWeUzy = Long.valueOf(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaPeriodKey)) {
                return false;
            }
            MediaPeriodKey mediaPeriodKey = (MediaPeriodKey) obj;
            return PreloadMediaSource.m11352sNJMl(this.f10883zyhKqkFVOX, mediaPeriodKey.f10883zyhKqkFVOX) && this.f10882EcrQTnpuWeUzy.equals(mediaPeriodKey.f10882EcrQTnpuWeUzy);
        }

        public int hashCode() {
            int iHashCode = (527 + this.f10883zyhKqkFVOX.f10408zyhKqkFVOX.hashCode()) * 31;
            MediaSource.MediaPeriodId mediaPeriodId = this.f10883zyhKqkFVOX;
            return ((((((iHashCode + mediaPeriodId.f10405EcrQTnpuWeUzy) * 31) + mediaPeriodId.f10407ixm) * 31) + mediaPeriodId.f10409oBRSAaY) * 31) + this.f10882EcrQTnpuWeUzy.intValue();
        }
    }

    public interface PreloadControl {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo11335EcrQTnpuWeUzy(PreloadMediaSource preloadMediaSource);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        boolean mo11336RSAaYb(PreloadMediaSource preloadMediaSource);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        boolean mo11338ixm(PreloadMediaSource preloadMediaSource);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo11339zyhKqkFVOX(PreloadMediaSource preloadMediaSource);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        boolean mo11340oBRSAaY(PreloadMediaSource preloadMediaSource, long j);
    }

    public class PreloadMediaPeriodCallback implements MediaPeriod.Callback {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public boolean f10885EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final long f10886hKqkFVOX;

        public PreloadMediaPeriodCallback(long j) {
            this.f10886hKqkFVOX = j;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static /* synthetic */ void m11373EcrQTnpuWeUzy(PreloadMediaPeriodCallback preloadMediaPeriodCallback, MediaPeriod mediaPeriod) {
            TrackSelectorResult trackSelectorResultMo11528fZsNJMl;
            if (PreloadMediaSource.this.m11364GPDjtfZsNJMl()) {
                return;
            }
            PreloadMediaPeriod preloadMediaPeriod = (PreloadMediaPeriod) mediaPeriod;
            try {
                trackSelectorResultMo11528fZsNJMl = PreloadMediaSource.this.f10867OXoBRSAa.mo11528fZsNJMl(PreloadMediaSource.this.f10862OXoBRS, preloadMediaPeriod.mo10782OXoBRSAaYbL(), ((MediaPeriodKey) ((Pair) Assertions.m8066oBRSAaY(PreloadMediaSource.this.f10866x6428a58a)).second).f10883zyhKqkFVOX, (Timeline) Assertions.m8066oBRSAaY(PreloadMediaSource.this.f10873Cixm));
            } catch (ExoPlaybackException e) {
                Log.m8163RSAaYb("PreloadMediaSource", "Failed to select tracks", e);
                trackSelectorResultMo11528fZsNJMl = null;
            }
            if (trackSelectorResultMo11528fZsNJMl != null) {
                preloadMediaPeriod.m11349DjtfZsNJMl(trackSelectorResultMo11528fZsNJMl.f11115ixm, preloadMediaPeriodCallback.f10886hKqkFVOX);
                if (PreloadMediaSource.this.f10865eUzyhK.mo11336RSAaYb(PreloadMediaSource.this)) {
                    preloadMediaPeriod.mo10778zyhKqkFVOX(new LoadingInfo.Builder().m9257jtfZsNJMlC(preloadMediaPeriodCallback.f10886hKqkFVOX).m9256RSAaYb());
                }
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ void m11374zyhKqkFVOX(PreloadMediaPeriodCallback preloadMediaPeriodCallback, MediaPeriod mediaPeriod) {
            if (PreloadMediaSource.this.m11364GPDjtfZsNJMl()) {
                return;
            }
            PreloadMediaPeriod preloadMediaPeriod = (PreloadMediaPeriod) mediaPeriod;
            if (preloadMediaPeriodCallback.f10885EcrQTnpuWeUz && mediaPeriod.mo10784oBRSAaY() == Long.MIN_VALUE) {
                PreloadMediaSource.this.f10865eUzyhK.mo11339zyhKqkFVOX(PreloadMediaSource.this);
            } else if (!preloadMediaPeriodCallback.f10885EcrQTnpuWeUz || PreloadMediaSource.this.f10865eUzyhK.mo11340oBRSAaY(PreloadMediaSource.this, preloadMediaPeriod.mo10784oBRSAaY())) {
                preloadMediaPeriod.mo10778zyhKqkFVOX(new LoadingInfo.Builder().m9257jtfZsNJMlC(preloadMediaPeriodCallback.f10886hKqkFVOX).m9256RSAaYb());
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo9139RSAaYb(final MediaPeriod mediaPeriod) {
            this.f10885EcrQTnpuWeUz = true;
            PreloadMediaSource.this.f10872VOXoBRSAaYb.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                @Override // java.lang.Runnable
                public final void run() {
                    PreloadMediaSource.PreloadMediaPeriodCallback.m11373EcrQTnpuWeUzy(this.f10888hKqkFVOX, mediaPeriod);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo9214qkFVOXoBRSAaY(final MediaPeriod mediaPeriod) {
            PreloadMediaSource.this.f10872VOXoBRSAaYb.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
                @Override // java.lang.Runnable
                public final void run() {
                    PreloadMediaSource.PreloadMediaPeriodCallback.m11374zyhKqkFVOX(this.f10891hKqkFVOX, mediaPeriod);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public static boolean m11352sNJMl(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        return mediaPeriodId.f10408zyhKqkFVOX.equals(mediaPeriodId2.f10408zyhKqkFVOX) && mediaPeriodId.f10405EcrQTnpuWeUzy == mediaPeriodId2.f10405EcrQTnpuWeUzy && mediaPeriodId.f10407ixm == mediaPeriodId2.f10407ixm && mediaPeriodId.f10409oBRSAaY == mediaPeriodId2.f10409oBRSAaY;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public static /* synthetic */ void m11355JMlC(PreloadMediaSource preloadMediaSource) {
        Pair pair = preloadMediaSource.f10866x6428a58a;
        if (pair != null) {
            preloadMediaSource.f10654Cixm.mo10793tfZsNJMlCixm(((PreloadMediaPeriod) pair.first).f10854hKqkFVOX);
            preloadMediaSource.f10866x6428a58a = null;
        }
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public static /* synthetic */ void m11356tfZsNJ(PreloadMediaSource preloadMediaSource, Timeline timeline) {
        if (preloadMediaSource.m11364GPDjtfZsNJMl() || preloadMediaSource.f10874Cixm) {
            return;
        }
        preloadMediaSource.f10874Cixm = true;
        if (preloadMediaSource.f10865eUzyhK.mo11338ixm(preloadMediaSource)) {
            Pair pairM7842fZsNJMl = timeline.m7842fZsNJMl(new Timeline.Window(), new Timeline.Period(), 0, preloadMediaSource.f10868YbLdHgwGPDjtfZsN);
            preloadMediaSource.mo10791XoBRSAaYbLdHgw(new MediaSource.MediaPeriodId(pairM7842fZsNJMl.first), preloadMediaSource.f10861xb13f1487, ((Long) pairM7842fZsNJMl.second).longValue()).m11347fZsNJMl(preloadMediaSource.new PreloadMediaPeriodCallback(((Long) pairM7842fZsNJMl.second).longValue()), ((Long) pairM7842fZsNJMl.second).longValue());
        }
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public static /* synthetic */ void m11362qkFVOXoBRSAaY(PreloadMediaSource preloadMediaSource, long j) {
        preloadMediaSource.f10869sNJMlCixm = true;
        preloadMediaSource.f10868YbLdHgwGPDjtfZsN = j;
        preloadMediaSource.f10874Cixm = false;
        if (preloadMediaSource.m11364GPDjtfZsNJMl()) {
            preloadMediaSource.m11365NJMlC();
        } else {
            preloadMediaSource.m10756oBRSAaYb(PlayerId.f9388RSAaYb);
            preloadMediaSource.mo10757jtfZsNJMl(preloadMediaSource.f10870YbLdHgw.mo10582oBRSAaY());
        }
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final boolean m11364GPDjtfZsNJMl() {
        return m10736hKqkFVOXoB();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        if (m11364GPDjtfZsNJMl()) {
            return;
        }
        this.f10864LdHgwGPDjtfZ = false;
        if (this.f10869sNJMlCixm) {
            return;
        }
        this.f10873Cixm = null;
        this.f10863zyhKq = false;
        super.mo10742AaYbLdH();
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final void m11365NJMlC() {
        this.f10865eUzyhK.mo11335EcrQTnpuWeUzy(this);
        this.f10864LdHgwGPDjtfZ = true;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø */
    public void mo10792hKqkFVO(final Timeline timeline) {
        this.f10873Cixm = timeline;
        m10739x30d4d93a(timeline);
        this.f10872VOXoBRSAaYb.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ad
            @Override // java.lang.Runnable
            public final void run() {
                PreloadMediaSource.m11356tfZsNJ(this.f18427hKqkFVOX, timeline);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public void mo10925zyhKq() {
        if (m11364GPDjtfZsNJMl() && !this.f10864LdHgwGPDjtfZ) {
            m11365NJMlC();
        }
        Timeline timeline = this.f10873Cixm;
        if (timeline != null) {
            mo10792hKqkFVO(timeline);
        } else {
            if (this.f10863zyhKq) {
                return;
            }
            this.f10863zyhKq = true;
            m11164x9b5a29ab();
        }
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public void m11366RSAaYbLdHgwGPDjt() {
        this.f10872VOXoBRSAaYb.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.bd
            @Override // java.lang.Runnable
            public final void run() {
                PreloadMediaSource.m11355JMlC(this.f18470hKqkFVOX);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PreloadMediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaPeriodKey mediaPeriodKey = new MediaPeriodKey(mediaPeriodId, j);
        Pair pair = this.f10866x6428a58a;
        if (pair != null && mediaPeriodKey.equals(pair.second)) {
            PreloadMediaPeriod preloadMediaPeriod = (PreloadMediaPeriod) ((Pair) Assertions.m8066oBRSAaY(this.f10866x6428a58a)).first;
            if (m11364GPDjtfZsNJMl()) {
                this.f10866x6428a58a = null;
                this.f10871ixm = new Pair(preloadMediaPeriod, mediaPeriodId);
            }
            return preloadMediaPeriod;
        }
        Pair pair2 = this.f10866x6428a58a;
        if (pair2 != null) {
            this.f10654Cixm.mo10793tfZsNJMlCixm(((PreloadMediaPeriod) ((Pair) Assertions.m8066oBRSAaY(pair2)).first).f10854hKqkFVOX);
            this.f10866x6428a58a = null;
        }
        PreloadMediaPeriod preloadMediaPeriod2 = new PreloadMediaPeriod(this.f10654Cixm.mo10791XoBRSAaYbLdHgw(mediaPeriodId, allocator, j));
        if (!m11364GPDjtfZsNJMl()) {
            this.f10866x6428a58a = new Pair(preloadMediaPeriod2, mediaPeriodKey);
        }
        return preloadMediaPeriod2;
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public void m11368sNJMlCixm(final long j) {
        this.f10872VOXoBRSAaYb.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.cd
            @Override // java.lang.Runnable
            public final void run() {
                PreloadMediaSource.m11362qkFVOXoBRSAaY(this.f18535hKqkFVOX, j);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s */
    public MediaSource.MediaPeriodId mo10910bLdHgwGPDjtfZs(MediaSource.MediaPeriodId mediaPeriodId) {
        Pair pair = this.f10871ixm;
        return (pair == null || !m11352sNJMl(mediaPeriodId, (MediaSource.MediaPeriodId) ((Pair) Assertions.m8066oBRSAaY(pair)).second)) ? mediaPeriodId : (MediaSource.MediaPeriodId) ((Pair) Assertions.m8066oBRSAaY(this.f10871ixm)).second;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        PreloadMediaPeriod preloadMediaPeriod = (PreloadMediaPeriod) mediaPeriod;
        Pair pair = this.f10866x6428a58a;
        if (pair == null || preloadMediaPeriod != ((Pair) Assertions.m8066oBRSAaY(pair)).first) {
            Pair pair2 = this.f10871ixm;
            if (pair2 != null && preloadMediaPeriod == ((Pair) Assertions.m8066oBRSAaY(pair2)).first) {
                this.f10871ixm = null;
            }
        } else {
            this.f10866x6428a58a = null;
        }
        this.f10654Cixm.mo10793tfZsNJMlCixm(preloadMediaPeriod.f10854hKqkFVOX);
    }

    public PreloadMediaSource(MediaSource mediaSource, PreloadControl preloadControl, TrackSelector trackSelector, BandwidthMeter bandwidthMeter, RendererCapabilities[] rendererCapabilitiesArr, Allocator allocator, Looper looper) {
        super(mediaSource);
        this.f10865eUzyhK = preloadControl;
        this.f10867OXoBRSAa = trackSelector;
        this.f10870YbLdHgw = bandwidthMeter;
        this.f10862OXoBRS = rendererCapabilitiesArr;
        this.f10861xb13f1487 = allocator;
        this.f10872VOXoBRSAaYb = Util.m8381EcrQTnpuWeUz(looper, null);
        this.f10868YbLdHgwGPDjtfZsN = -9223372036854775807L;
    }
}
