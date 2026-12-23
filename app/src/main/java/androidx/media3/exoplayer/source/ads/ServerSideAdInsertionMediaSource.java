package androidx.media3.exoplayer.source.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.EmptySampleStream;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.AbstractC2215QTnpuWeUzyh;
import com.dev47apps.obsdroidcam.InterfaceC0602f3;
import com.dev47apps.obsdroidcam.X;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ServerSideAdInsertionMediaSource extends BaseMediaSource implements MediaSource.MediaSourceCaller, MediaSourceEventListener, DrmSessionEventListener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final MediaSource f10681lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f10682EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final AdPlaybackStateUpdater f10683XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public Handler f10684eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final InterfaceC0602f3 f10685ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public SharedMediaPeriod f10686OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher f10687Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public AbstractC1985TnpuWeUzyhK f10688YbLdHgw;

    public interface AdPlaybackStateUpdater {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        boolean m11203zyhKqkFVOX(Timeline timeline);
    }

    public static final class MediaPeriodImpl implements MediaPeriod {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public boolean f10689lCixm;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final MediaSourceEventListener.EventDispatcher f10690VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final DrmSessionEventListener.EventDispatcher f10691RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public boolean[] f10692zyhKqkFVO = new boolean[0];

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final MediaSource.MediaPeriodId f10693EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public MediaPeriod.Callback f10694LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public long f10695jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final SharedMediaPeriod f10696hKqkFVOX;

        public MediaPeriodImpl(SharedMediaPeriod sharedMediaPeriod, MediaSource.MediaPeriodId mediaPeriodId, MediaSourceEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener.EventDispatcher eventDispatcher2) {
            this.f10696hKqkFVOX = sharedMediaPeriod;
            this.f10693EcrQTnpuWeUz = mediaPeriodId;
            this.f10690VOXoBRSAa = eventDispatcher;
            this.f10691RSAaY = eventDispatcher2;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public long mo10767EcrQTnpuWeUzy() {
            return this.f10696hKqkFVOX.m11222RSAaYbLdHgwGP(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public long mo10768DjtfZs(long j, SeekParameters seekParameters) {
            return this.f10696hKqkFVOX.m11228YbLdHgwGPDjtfZsN(this, j, seekParameters);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m11204RSAaYb() {
            MediaPeriod.Callback callback = this.f10694LdHgwGPDjtfZsNJM;
            if (callback != null) {
                callback.mo9139RSAaYb(this);
            }
            this.f10689lCixm = true;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public long mo10770EcrQTnpuWeU() {
            return this.f10696hKqkFVOX.m11237jtfZsNJMlC(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public long mo10774qkFVOXoB(long j) {
            return this.f10696hKqkFVOX.m11213EcrQTnpuWeU(this, j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
        public void mo10775ixm(long j, boolean z) {
            this.f10696hKqkFVOX.m11212lCixm(this, j, z);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo10776ixm() {
            return this.f10696hKqkFVOX.m11234OXoBRSAaYbL(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
            return this.f10696hKqkFVOX.m11227puWeUzyhK(this, loadingInfo);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo10779YbLdHgwGPDjtfZsN() {
            this.f10696hKqkFVOX.m11220sNJMlCixm();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public long mo10780zyhKq(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            if (this.f10692zyhKqkFVO.length == 0) {
                this.f10692zyhKqkFVO = new boolean[sampleStreamArr.length];
            }
            return this.f10696hKqkFVOX.m11224Cixm(this, exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo10781jtfZsNJMlC(long j) {
            this.f10696hKqkFVOX.m11217zyhKqkFVO(this, j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
        public TrackGroupArray mo10782OXoBRSAaYbL() {
            return this.f10696hKqkFVOX.m11235zyhKqkFVOX();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public void mo10783zyhKqkFVOX(MediaPeriod.Callback callback, long j) {
            this.f10694LdHgwGPDjtfZsNJM = callback;
            this.f10696hKqkFVOX.m11215RSAaY(this, j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public long mo10784oBRSAaY() {
            return this.f10696hKqkFVOX.m11208DjtfZs(this);
        }
    }

    public static final class SampleStreamImpl implements SampleStream {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final int f10697EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final MediaPeriodImpl f10698hKqkFVOX;

        public SampleStreamImpl(MediaPeriodImpl mediaPeriodImpl, int i) {
            this.f10698hKqkFVOX = mediaPeriodImpl;
            this.f10697EcrQTnpuWeUz = i;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return this.f10698hKqkFVOX.f10696hKqkFVOX.m11221DjtfZsNJMl(this.f10697EcrQTnpuWeUz);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo10785RSAaYb() {
            this.f10698hKqkFVOX.f10696hKqkFVOX.m11233xm(this.f10697EcrQTnpuWeUz);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public int mo10786fZsNJMl(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            MediaPeriodImpl mediaPeriodImpl = this.f10698hKqkFVOX;
            return mediaPeriodImpl.f10696hKqkFVOX.m11229LdHgwGPDjtfZsNJM(mediaPeriodImpl, this.f10697EcrQTnpuWeUz, formatHolder, decoderInputBuffer, i);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo10787lCixm(long j) {
            MediaPeriodImpl mediaPeriodImpl = this.f10698hKqkFVOX;
            return mediaPeriodImpl.f10696hKqkFVOX.m11216XoBRSAaYbLdHgw(mediaPeriodImpl, this.f10697EcrQTnpuWeUz, j);
        }
    }

    public static final class ServerSideAdInsertionTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final AbstractC1985TnpuWeUzyhK f10699jtfZsNJMlC;

        public ServerSideAdInsertionTimeline(Timeline timeline, AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhK) {
            super(timeline);
            Assertions.m8065qkFVOXoBRSAaY(timeline.mo7774EcrQTnpuWeU() == 1);
            Timeline.Period period = new Timeline.Period();
            for (int i = 0; i < timeline.mo7775lCixm(); i++) {
                timeline.mo7781qkFVOXoBRSAaY(i, period, true);
                Assertions.m8065qkFVOXoBRSAaY(abstractC1985TnpuWeUzyhK.containsKey(Assertions.m8066oBRSAaY(period.f7794EcrQTnpuWeUzy)));
            }
            this.f10699jtfZsNJMlC = abstractC1985TnpuWeUzyhK;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
            super.mo7776RSAaYbLdHgwGP(i, window, j);
            Timeline.Period period = new Timeline.Period();
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10699jtfZsNJMlC.get(Assertions.m8066oBRSAaY(mo7781qkFVOXoBRSAaY(window.f7833zyhKq, period, true).f7794EcrQTnpuWeUzy)));
            long jM11240RSAaYb = ServerSideAdInsertionUtil.m11240RSAaYb(window.f7825EcrQTnpuWeU, -1, adPlaybackState);
            if (window.f7828qkFVOXoB == -9223372036854775807L) {
                long j2 = adPlaybackState.f7113RSAaYb;
                if (j2 != -9223372036854775807L) {
                    window.f7828qkFVOXoB = j2 - jM11240RSAaYb;
                }
            } else {
                Timeline.Period periodMo7781qkFVOXoBRSAaY = super.mo7781qkFVOXoBRSAaY(window.f7827RSAaYbLdHgwGP, period, true);
                long j3 = periodMo7781qkFVOXoBRSAaY.f7800oBRSAaY;
                AdPlaybackState adPlaybackState2 = (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10699jtfZsNJMlC.get(periodMo7781qkFVOXoBRSAaY.f7794EcrQTnpuWeUzy));
                Timeline.Period periodM7845jtfZsNJMlC = m7845jtfZsNJMlC(window.f7827RSAaYbLdHgwGP, period);
                window.f7828qkFVOXoB = periodM7845jtfZsNJMlC.f7800oBRSAaY + ServerSideAdInsertionUtil.m11240RSAaYb(window.f7828qkFVOXoB - j3, -1, adPlaybackState2);
            }
            window.f7825EcrQTnpuWeU = jM11240RSAaYb;
            return window;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
            super.mo7781qkFVOXoBRSAaY(i, period, true);
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10699jtfZsNJMlC.get(period.f7794EcrQTnpuWeUzy));
            long j = period.f7795RSAaYb;
            long jM11240RSAaYb = j == -9223372036854775807L ? adPlaybackState.f7113RSAaYb : ServerSideAdInsertionUtil.m11240RSAaYb(j, -1, adPlaybackState);
            Timeline.Period period2 = new Timeline.Period();
            long jM11240RSAaYb2 = 0;
            for (int i2 = 0; i2 < i + 1; i2++) {
                this.f10350oBRSAaY.mo7781qkFVOXoBRSAaY(i2, period2, true);
                AdPlaybackState adPlaybackState2 = (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10699jtfZsNJMlC.get(period2.f7794EcrQTnpuWeUzy));
                if (i2 == 0) {
                    jM11240RSAaYb2 = -ServerSideAdInsertionUtil.m11240RSAaYb(-period2.m7853EcrQTnpuWeU(), -1, adPlaybackState2);
                }
                if (i2 != i) {
                    jM11240RSAaYb2 += ServerSideAdInsertionUtil.m11240RSAaYb(period2.f7795RSAaYb, -1, adPlaybackState2);
                }
            }
            period.m7865xm(period.f7797zyhKqkFVOX, period.f7794EcrQTnpuWeUzy, period.f7796ixm, jM11240RSAaYb, jM11240RSAaYb2, adPlaybackState, period.f7798jtfZsNJMlC);
            return period;
        }
    }

    public static final class SharedMediaPeriod implements MediaPeriod.Callback {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public boolean f10700lCixm;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final Object f10703RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public boolean f10704zyhKqkFVO;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public AdPlaybackState f10708LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public MediaPeriodImpl f10709jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final MediaPeriod f10710hKqkFVOX;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final List f10707EcrQTnpuWeUz = new ArrayList();

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final Map f10702VOXoBRSAa = new HashMap();

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public ExoTrackSelection[] f10705ZsNJMlCixm = new ExoTrackSelection[0];

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public SampleStream[] f10701EcrQTnpuWeU = new SampleStream[0];

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public MediaLoadData[] f10706Cixm = new MediaLoadData[0];

        public SharedMediaPeriod(MediaPeriod mediaPeriod, Object obj, AdPlaybackState adPlaybackState) {
            this.f10710hKqkFVOX = mediaPeriod;
            this.f10703RSAaY = obj;
            this.f10708LdHgwGPDjtfZsNJM = adPlaybackState;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public long m11208DjtfZs(MediaPeriodImpl mediaPeriodImpl) {
            return m11230zyhKq(mediaPeriodImpl, this.f10710hKqkFVOX.mo10784oBRSAaY());
        }

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public void m11209lCixm(MediaSource mediaSource) {
            mediaSource.mo10793tfZsNJMlCixm(this.f10710hKqkFVOX);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
            this.f10700lCixm = true;
            for (int i = 0; i < this.f10707EcrQTnpuWeUz.size(); i++) {
                ((MediaPeriodImpl) this.f10707EcrQTnpuWeUz.get(i)).m11204RSAaYb();
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int m11210fZsNJMl(MediaLoadData mediaLoadData) {
            String str;
            if (mediaLoadData.f10394ixm == null) {
                return -1;
            }
            int i = 0;
            while (true) {
                ExoTrackSelection[] exoTrackSelectionArr = this.f10705ZsNJMlCixm;
                if (i >= exoTrackSelectionArr.length) {
                    return -1;
                }
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
                if (exoTrackSelection != null) {
                    TrackGroup trackGroupMo10972zyhKqkFVOX = exoTrackSelection.mo10972zyhKqkFVOX();
                    boolean z = mediaLoadData.f10392EcrQTnpuWeUzy == 0 && trackGroupMo10972zyhKqkFVOX.equals(m11235zyhKqkFVOX().m11154EcrQTnpuWeUzy(0));
                    for (int i2 = 0; i2 < trackGroupMo10972zyhKqkFVOX.f7842zyhKqkFVOX; i2++) {
                        Format formatM7881zyhKqkFVOX = trackGroupMo10972zyhKqkFVOX.m7881zyhKqkFVOX(i2);
                        if (formatM7881zyhKqkFVOX.equals(mediaLoadData.f10394ixm) || (z && (str = formatM7881zyhKqkFVOX.f7270zyhKqkFVOX) != null && str.equals(mediaLoadData.f10394ixm.f7270zyhKqkFVOX))) {
                            return i;
                        }
                    }
                }
                i++;
            }
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final long m11211EcrQTnpuWeU(MediaPeriodImpl mediaPeriodImpl, long j) {
            long j2 = mediaPeriodImpl.f10695jtfZsNJMlC;
            return j < j2 ? ServerSideAdInsertionUtil.m11245oBRSAaY(j2, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM) - (mediaPeriodImpl.f10695jtfZsNJMlC - j) : ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m11212lCixm(MediaPeriodImpl mediaPeriodImpl, long j, boolean z) {
            this.f10710hKqkFVOX.mo10775ixm(ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM), z);
        }

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public long m11213EcrQTnpuWeU(MediaPeriodImpl mediaPeriodImpl, long j) {
            return ServerSideAdInsertionUtil.m11239EcrQTnpuWeUzy(this.f10710hKqkFVOX.mo10774qkFVOXoB(ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM)), mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public void m11214VOXoBRSAa(LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            this.f10702VOXoBRSAa.put(Long.valueOf(loadEventInfo.f10360zyhKqkFVOX), Pair.create(loadEventInfo, mediaLoadData));
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public void m11215RSAaY(MediaPeriodImpl mediaPeriodImpl, long j) {
            mediaPeriodImpl.f10695jtfZsNJMlC = j;
            if (this.f10704zyhKqkFVO) {
                if (this.f10700lCixm) {
                    mediaPeriodImpl.m11204RSAaYb();
                }
            } else {
                this.f10704zyhKqkFVO = true;
                this.f10710hKqkFVOX.mo10783zyhKqkFVOX(this, ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM));
            }
        }

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public int m11216XoBRSAaYbLdHgw(MediaPeriodImpl mediaPeriodImpl, int i, long j) {
            return ((SampleStream) Util.m8338lCixm(this.f10701EcrQTnpuWeU[i])).mo10787lCixm(ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM));
        }

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public void m11217zyhKqkFVO(MediaPeriodImpl mediaPeriodImpl, long j) {
            this.f10710hKqkFVOX.mo10781jtfZsNJMlC(m11211EcrQTnpuWeU(mediaPeriodImpl, j));
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public final void m11218lCixm(MediaPeriodImpl mediaPeriodImpl, int i) {
            MediaLoadData mediaLoadData;
            boolean[] zArr = mediaPeriodImpl.f10692zyhKqkFVO;
            if (zArr[i] || (mediaLoadData = this.f10706Cixm[i]) == null) {
                return;
            }
            zArr[i] = true;
            mediaPeriodImpl.f10690VOXoBRSAa.m10947lCixm(ServerSideAdInsertionMediaSource.m11196fZsNJMlCixm(mediaPeriodImpl, mediaLoadData, this.f10708LdHgwGPDjtfZsNJM));
        }

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public void m11219ZsNJMlCixm(MediaPeriodImpl mediaPeriodImpl) {
            if (mediaPeriodImpl.equals(this.f10709jtfZsNJMlC)) {
                this.f10709jtfZsNJMlC = null;
                this.f10702VOXoBRSAa.clear();
            }
            this.f10707EcrQTnpuWeUz.remove(mediaPeriodImpl);
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public void m11220sNJMlCixm() {
            this.f10710hKqkFVOX.mo10779YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public boolean m11221DjtfZsNJMl(int i) {
            return ((SampleStream) Util.m8338lCixm(this.f10701EcrQTnpuWeU[i])).isReady();
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public long m11222RSAaYbLdHgwGP(MediaPeriodImpl mediaPeriodImpl) {
            return m11230zyhKq(mediaPeriodImpl, this.f10710hKqkFVOX.mo10767EcrQTnpuWeUzy());
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public MediaPeriodImpl m11223qkFVOXoB(MediaLoadData mediaLoadData) {
            if (mediaLoadData == null || mediaLoadData.f10396jtfZsNJMlC == -9223372036854775807L) {
                return null;
            }
            for (int i = 0; i < this.f10707EcrQTnpuWeUz.size(); i++) {
                MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) this.f10707EcrQTnpuWeUz.get(i);
                if (mediaPeriodImpl.f10689lCixm) {
                    long jM11239EcrQTnpuWeUzy = ServerSideAdInsertionUtil.m11239EcrQTnpuWeUzy(Util.m8364zyhKq(mediaLoadData.f10396jtfZsNJMlC), mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
                    long jM11197HgwGPDjtf = ServerSideAdInsertionMediaSource.m11197HgwGPDjtf(mediaPeriodImpl, this.f10708LdHgwGPDjtfZsNJM);
                    if (jM11239EcrQTnpuWeUzy >= 0 && jM11239EcrQTnpuWeUzy < jM11197HgwGPDjtf) {
                        return mediaPeriodImpl;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public long m11224Cixm(MediaPeriodImpl mediaPeriodImpl, ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            mediaPeriodImpl.f10695jtfZsNJMlC = j;
            if (!mediaPeriodImpl.equals(this.f10707EcrQTnpuWeUz.get(0))) {
                for (int i = 0; i < exoTrackSelectionArr.length; i++) {
                    ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
                    boolean z = true;
                    if (exoTrackSelection != null) {
                        if (zArr[i] && sampleStreamArr[i] != null) {
                            z = false;
                        }
                        zArr2[i] = z;
                        if (z) {
                            sampleStreamArr[i] = Util.m8380ixm(this.f10705ZsNJMlCixm[i], exoTrackSelection) ? new SampleStreamImpl(mediaPeriodImpl, i) : new EmptySampleStream();
                        }
                    } else {
                        sampleStreamArr[i] = null;
                        zArr2[i] = true;
                    }
                }
                return j;
            }
            this.f10705ZsNJMlCixm = (ExoTrackSelection[]) Arrays.copyOf(exoTrackSelectionArr, exoTrackSelectionArr.length);
            long jM11245oBRSAaY = ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
            SampleStream[] sampleStreamArr2 = this.f10701EcrQTnpuWeU;
            SampleStream[] sampleStreamArr3 = sampleStreamArr2.length == 0 ? new SampleStream[exoTrackSelectionArr.length] : (SampleStream[]) Arrays.copyOf(sampleStreamArr2, sampleStreamArr2.length);
            long jMo10780zyhKq = this.f10710hKqkFVOX.mo10780zyhKq(exoTrackSelectionArr, zArr, sampleStreamArr3, zArr2, jM11245oBRSAaY);
            this.f10701EcrQTnpuWeU = (SampleStream[]) Arrays.copyOf(sampleStreamArr3, sampleStreamArr3.length);
            this.f10706Cixm = (MediaLoadData[]) Arrays.copyOf(this.f10706Cixm, sampleStreamArr3.length);
            for (int i2 = 0; i2 < sampleStreamArr3.length; i2++) {
                if (sampleStreamArr3[i2] == null) {
                    sampleStreamArr[i2] = null;
                    this.f10706Cixm[i2] = null;
                } else if (sampleStreamArr[i2] == null || zArr2[i2]) {
                    sampleStreamArr[i2] = new SampleStreamImpl(mediaPeriodImpl, i2);
                    this.f10706Cixm[i2] = null;
                }
            }
            return ServerSideAdInsertionUtil.m11239EcrQTnpuWeUzy(jMo10780zyhKq, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public boolean m11225ixm() {
            return this.f10707EcrQTnpuWeUz.isEmpty();
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public void m11226EcrQTnpuWeUz(LoadEventInfo loadEventInfo) {
            this.f10702VOXoBRSAa.remove(Long.valueOf(loadEventInfo.f10360zyhKqkFVOX));
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean m11227puWeUzyhK(MediaPeriodImpl mediaPeriodImpl, LoadingInfo loadingInfo) {
            MediaPeriodImpl mediaPeriodImpl2 = this.f10709jtfZsNJMlC;
            if (mediaPeriodImpl2 != null && !mediaPeriodImpl.equals(mediaPeriodImpl2)) {
                for (Pair pair : this.f10702VOXoBRSAa.values()) {
                    mediaPeriodImpl2.f10690VOXoBRSAa.m10951qkFVOXoB((LoadEventInfo) pair.first, ServerSideAdInsertionMediaSource.m11196fZsNJMlCixm(mediaPeriodImpl2, (MediaLoadData) pair.second, this.f10708LdHgwGPDjtfZsNJM));
                    mediaPeriodImpl.f10690VOXoBRSAa.m10958OXoBRSAaYbL((LoadEventInfo) pair.first, ServerSideAdInsertionMediaSource.m11196fZsNJMlCixm(mediaPeriodImpl, (MediaLoadData) pair.second, this.f10708LdHgwGPDjtfZsNJM));
                }
            }
            this.f10709jtfZsNJMlC = mediaPeriodImpl;
            return this.f10710hKqkFVOX.mo10778zyhKqkFVOX(loadingInfo.m9252zyhKqkFVOX().m9257jtfZsNJMlC(m11211EcrQTnpuWeU(mediaPeriodImpl, loadingInfo.f9026zyhKqkFVOX)).m9256RSAaYb());
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public long m11228YbLdHgwGPDjtfZsN(MediaPeriodImpl mediaPeriodImpl, long j, SeekParameters seekParameters) {
            return ServerSideAdInsertionUtil.m11239EcrQTnpuWeUzy(this.f10710hKqkFVOX.mo10768DjtfZs(ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM), seekParameters), mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int m11229LdHgwGPDjtfZsNJM(MediaPeriodImpl mediaPeriodImpl, int i, FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i2) {
            long jM11208DjtfZs = m11208DjtfZs(mediaPeriodImpl);
            int iMo10786fZsNJMl = ((SampleStream) Util.m8338lCixm(this.f10701EcrQTnpuWeU[i])).mo10786fZsNJMl(formatHolder, decoderInputBuffer, i2 | 5);
            long jM11230zyhKq = m11230zyhKq(mediaPeriodImpl, decoderInputBuffer.f8654jtfZsNJMlC);
            if ((iMo10786fZsNJMl == -4 && jM11230zyhKq == Long.MIN_VALUE) || (iMo10786fZsNJMl == -3 && jM11208DjtfZs == Long.MIN_VALUE && !decoderInputBuffer.f8653LdHgwGPDjtfZsNJM)) {
                m11218lCixm(mediaPeriodImpl, i);
                decoderInputBuffer.mo8780YbLdHgwGPDjtfZsN();
                decoderInputBuffer.m8775fZsNJMl(4);
                return -4;
            }
            if (iMo10786fZsNJMl == -4) {
                m11218lCixm(mediaPeriodImpl, i);
                ((SampleStream) Util.m8338lCixm(this.f10701EcrQTnpuWeU[i])).mo10786fZsNJMl(formatHolder, decoderInputBuffer, i2);
                decoderInputBuffer.f8654jtfZsNJMlC = jM11230zyhKq;
            }
            return iMo10786fZsNJMl;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final long m11230zyhKq(MediaPeriodImpl mediaPeriodImpl, long j) {
            if (j == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            long jM11239EcrQTnpuWeUzy = ServerSideAdInsertionUtil.m11239EcrQTnpuWeUzy(j, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
            if (jM11239EcrQTnpuWeUzy >= ServerSideAdInsertionMediaSource.m11197HgwGPDjtf(mediaPeriodImpl, this.f10708LdHgwGPDjtfZsNJM)) {
                return Long.MIN_VALUE;
            }
            return jM11239EcrQTnpuWeUzy;
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
            MediaPeriodImpl mediaPeriodImpl = this.f10709jtfZsNJMlC;
            if (mediaPeriodImpl == null) {
                return;
            }
            ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(mediaPeriodImpl.f10694LdHgwGPDjtfZsNJM)).mo9214qkFVOXoBRSAaY(this.f10709jtfZsNJMlC);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean m11232jtfZsNJMlC(MediaSource.MediaPeriodId mediaPeriodId, long j) {
            MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) X.m19297RSAaYb(this.f10707EcrQTnpuWeUz);
            return ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodId, this.f10708LdHgwGPDjtfZsNJM) == ServerSideAdInsertionUtil.m11245oBRSAaY(ServerSideAdInsertionMediaSource.m11197HgwGPDjtf(mediaPeriodImpl, this.f10708LdHgwGPDjtfZsNJM), mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public void m11233xm(int i) {
            ((SampleStream) Util.m8338lCixm(this.f10701EcrQTnpuWeU[i])).mo10785RSAaYb();
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public boolean m11234OXoBRSAaYbL(MediaPeriodImpl mediaPeriodImpl) {
            return mediaPeriodImpl.equals(this.f10709jtfZsNJMlC) && this.f10710hKqkFVOX.mo10776ixm();
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public TrackGroupArray m11235zyhKqkFVOX() {
            return this.f10710hKqkFVOX.mo10782OXoBRSAaYbL();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m11236oBRSAaY(MediaPeriodImpl mediaPeriodImpl) {
            this.f10707EcrQTnpuWeUz.add(mediaPeriodImpl);
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public long m11237jtfZsNJMlC(MediaPeriodImpl mediaPeriodImpl) {
            if (!mediaPeriodImpl.equals(this.f10707EcrQTnpuWeUz.get(0))) {
                return -9223372036854775807L;
            }
            long jMo10770EcrQTnpuWeU = this.f10710hKqkFVOX.mo10770EcrQTnpuWeU();
            if (jMo10770EcrQTnpuWeU == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return ServerSideAdInsertionUtil.m11239EcrQTnpuWeUzy(jMo10770EcrQTnpuWeU, mediaPeriodImpl.f10693EcrQTnpuWeUz, this.f10708LdHgwGPDjtfZsNJM);
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public void m11238hKqkFVOX(MediaPeriodImpl mediaPeriodImpl, MediaLoadData mediaLoadData) {
            int iM11210fZsNJMl = m11210fZsNJMl(mediaLoadData);
            if (iM11210fZsNJMl != -1) {
                this.f10706Cixm[iM11210fZsNJMl] = mediaLoadData;
                mediaPeriodImpl.f10692zyhKqkFVO[iM11210fZsNJMl] = true;
            }
        }
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public static MediaLoadData m11196fZsNJMlCixm(MediaPeriodImpl mediaPeriodImpl, MediaLoadData mediaLoadData, AdPlaybackState adPlaybackState) {
        return new MediaLoadData(mediaLoadData.f10395zyhKqkFVOX, mediaLoadData.f10392EcrQTnpuWeUzy, mediaLoadData.f10394ixm, mediaLoadData.f10393RSAaYb, mediaLoadData.f10398oBRSAaY, m11200sNJMlC(mediaLoadData.f10396jtfZsNJMlC, mediaPeriodImpl, adPlaybackState), m11200sNJMlC(mediaLoadData.f10397qkFVOXoBRSAaY, mediaPeriodImpl, adPlaybackState));
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public static long m11197HgwGPDjtf(MediaPeriodImpl mediaPeriodImpl, AdPlaybackState adPlaybackState) {
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodImpl.f10693EcrQTnpuWeUz;
        if (mediaPeriodId.m10936ixm()) {
            AdPlaybackState.AdGroup adGroupM7314zyhKqkFVOX = adPlaybackState.m7314zyhKqkFVOX(mediaPeriodId.f10405EcrQTnpuWeUzy);
            if (adGroupM7314zyhKqkFVOX.f7127EcrQTnpuWeUzy == -1) {
                return 0L;
            }
            return adGroupM7314zyhKqkFVOX.f7134qkFVOXoBRSAaY[mediaPeriodId.f10407ixm];
        }
        int i = mediaPeriodId.f10409oBRSAaY;
        if (i == -1) {
            return Long.MAX_VALUE;
        }
        long j = adPlaybackState.m7314zyhKqkFVOX(i).f7132zyhKqkFVOX;
        if (j == Long.MIN_VALUE) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public static long m11200sNJMlC(long j, MediaPeriodImpl mediaPeriodImpl, AdPlaybackState adPlaybackState) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jM8364zyhKq = Util.m8364zyhKq(j);
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodImpl.f10693EcrQTnpuWeUz;
        return Util.m8357npuWeUzy(mediaPeriodId.m10936ixm() ? ServerSideAdInsertionUtil.m11241ixm(jM8364zyhKq, mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm, adPlaybackState) : ServerSideAdInsertionUtil.m11240RSAaYb(jM8364zyhKq, -1, adPlaybackState));
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public void mo9395vIEcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, null, false);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10687Cixm.m10207DjtfZs(exc);
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10691RSAaY.m10207DjtfZs(exc);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public void mo10735RSAaYbLdHg() {
        m11201yhKqkFVOXoB();
        this.f10681lCixm.mo10748Cixm(this);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m11201yhKqkFVOXoB() {
        SharedMediaPeriod sharedMediaPeriod = this.f10686OXoBRSAa;
        if (sharedMediaPeriod != null) {
            sharedMediaPeriod.m11209lCixm(this.f10681lCixm);
            this.f10686OXoBRSAa = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public void mo10789OXoBRS() {
        this.f10681lCixm.mo10789OXoBRS();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        m11201yhKqkFVOXoB();
        synchronized (this) {
            this.f10684eUzyhK = null;
        }
        this.f10681lCixm.mo10746ZsNJMlCixm(this);
        this.f10681lCixm.mo10743RSAaY(this);
        this.f10681lCixm.mo10755Cixm(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public void mo9396EcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10682EcrQTnpuWeU.m10958OXoBRSAaYbL(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10696hKqkFVOX.m11214VOXoBRSAa(loadEventInfo, mediaLoadData);
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10690VOXoBRSAa.m10958OXoBRSAaYbL(loadEventInfo, m11196fZsNJMlCixm(mediaPeriodImplM11202oBRSAaYbLdHgwGPD, mediaLoadData, (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10688YbLdHgw.get(mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10693EcrQTnpuWeUz.f10408zyhKqkFVOX))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public void mo9416LdHgwGPDjtfZ(MediaSource mediaSource, Timeline timeline) {
        AdPlaybackStateUpdater adPlaybackStateUpdater = this.f10683XoBRSAaYbLdHgw;
        if ((adPlaybackStateUpdater == null || !adPlaybackStateUpdater.m11203zyhKqkFVOX(timeline)) && !this.f10688YbLdHgw.isEmpty()) {
            m10739x30d4d93a(new ServerSideAdInsertionTimeline(timeline, this.f10688YbLdHgw));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        SharedMediaPeriod sharedMediaPeriod;
        Pair pair = new Pair(Long.valueOf(mediaPeriodId.f10406RSAaYb), mediaPeriodId.f10408zyhKqkFVOX);
        SharedMediaPeriod sharedMediaPeriod2 = this.f10686OXoBRSAa;
        boolean z = false;
        if (sharedMediaPeriod2 != null) {
            if (sharedMediaPeriod2.f10703RSAaY.equals(mediaPeriodId.f10408zyhKqkFVOX)) {
                sharedMediaPeriod = this.f10686OXoBRSAa;
                this.f10685ZsNJMlCixm.put(pair, sharedMediaPeriod);
                z = true;
            } else {
                this.f10686OXoBRSAa.m11209lCixm(this.f10681lCixm);
                sharedMediaPeriod = null;
            }
            this.f10686OXoBRSAa = null;
        } else {
            sharedMediaPeriod = null;
        }
        if (sharedMediaPeriod == null && ((sharedMediaPeriod = (SharedMediaPeriod) X.m19306oBRSAaY(this.f10685ZsNJMlCixm.get((Object) pair), null)) == null || !sharedMediaPeriod.m11232jtfZsNJMlC(mediaPeriodId, j))) {
            AdPlaybackState adPlaybackState = (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10688YbLdHgw.get(mediaPeriodId.f10408zyhKqkFVOX));
            SharedMediaPeriod sharedMediaPeriod3 = new SharedMediaPeriod(this.f10681lCixm.mo10791XoBRSAaYbLdHgw(new MediaSource.MediaPeriodId(mediaPeriodId.f10408zyhKqkFVOX, mediaPeriodId.f10406RSAaYb), allocator, ServerSideAdInsertionUtil.m11245oBRSAaY(j, mediaPeriodId, adPlaybackState)), mediaPeriodId.f10408zyhKqkFVOX, adPlaybackState);
            this.f10685ZsNJMlCixm.put(pair, sharedMediaPeriod3);
            sharedMediaPeriod = sharedMediaPeriod3;
        }
        MediaPeriodImpl mediaPeriodImpl = new MediaPeriodImpl(sharedMediaPeriod, mediaPeriodId, m10741Cixm(mediaPeriodId), m10745SAaYbLdH(mediaPeriodId));
        sharedMediaPeriod.m11236oBRSAaY(mediaPeriodImpl);
        if (z && sharedMediaPeriod.f10705ZsNJMlCixm.length > 0) {
            mediaPeriodImpl.mo10774qkFVOXoB(j);
        }
        return mediaPeriodImpl;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public void mo9397zyhKqkFVO(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, null, false);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10687Cixm.m10208fZsNJMl();
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10691RSAaY.m10208fZsNJMl();
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public void mo10744kFVOXoBRSAaY() {
        this.f10681lCixm.mo10751AaYbLdHgwGPDjtfZ(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo9398x6428a58a(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10682EcrQTnpuWeU.m10946EcrQTnpuWeU(loadEventInfo, mediaLoadData, iOException, z);
            return;
        }
        if (z) {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10696hKqkFVOX.m11226EcrQTnpuWeUz(loadEventInfo);
        }
        mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10690VOXoBRSAa.m10946EcrQTnpuWeU(loadEventInfo, m11196fZsNJMlCixm(mediaPeriodImplM11202oBRSAaYbLdHgwGPD, mediaLoadData, (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10688YbLdHgw.get(mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10693EcrQTnpuWeUz.f10408zyhKqkFVOX))), iOException, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public MediaItem mo10823OXoBRSAa() {
        return this.f10681lCixm.mo10823OXoBRSAa();
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public void mo9400Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10682EcrQTnpuWeU.m10954YbLdHgwGPDjtfZsN(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10696hKqkFVOX.m11226EcrQTnpuWeUz(loadEventInfo);
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10690VOXoBRSAa.m10954YbLdHgwGPDjtfZsN(loadEventInfo, m11196fZsNJMlCixm(mediaPeriodImplM11202oBRSAaYbLdHgwGPD, mediaLoadData, (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10688YbLdHgw.get(mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10693EcrQTnpuWeUz.f10408zyhKqkFVOX))));
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public void mo9401sNJMlCixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, null, false);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10687Cixm.m10211qkFVOXoB();
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10691RSAaY.m10211qkFVOXoB();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo9402EcrQTnpuWeUz(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10682EcrQTnpuWeU.m10948lCixm(mediaLoadData);
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10690VOXoBRSAa.m10948lCixm(m11196fZsNJMlCixm(mediaPeriodImplM11202oBRSAaYbLdHgwGPD, mediaLoadData, (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10688YbLdHgw.get(mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10693EcrQTnpuWeUz.f10408zyhKqkFVOX))));
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public void mo9403YbLdHgwG(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, null, false);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10687Cixm.m10209lCixm();
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10691RSAaY.m10209lCixm();
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public void mo9404YbLdHgw(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, null, false);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10687Cixm.m10212puWeUzyhK();
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10691RSAaY.m10212puWeUzyhK();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public void mo9405LdHgwGPDjtfZsNJM(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, mediaLoadData, true);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10682EcrQTnpuWeU.m10951qkFVOXoB(loadEventInfo, mediaLoadData);
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10696hKqkFVOX.m11226EcrQTnpuWeUz(loadEventInfo);
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10690VOXoBRSAa.m10951qkFVOXoB(loadEventInfo, m11196fZsNJMlCixm(mediaPeriodImplM11202oBRSAaYbLdHgwGPD, mediaLoadData, (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10688YbLdHgw.get(mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10693EcrQTnpuWeUz.f10408zyhKqkFVOX))));
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public /* synthetic */ void mo9406ixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        AbstractC2215QTnpuWeUzyh.m25312zyhKqkFVOX(this, i, mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public void mo9407Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, null, true);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10687Cixm.m10213YbLdHgwGPDjtfZsN(i2);
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10691RSAaY.m10213YbLdHgwGPDjtfZsN(i2);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public void mo9408jtfZsNJMlC(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        MediaPeriodImpl mediaPeriodImplM11202oBRSAaYbLdHgwGPD = m11202oBRSAaYbLdHgwGPD(mediaPeriodId, mediaLoadData, false);
        if (mediaPeriodImplM11202oBRSAaYbLdHgwGPD == null) {
            this.f10682EcrQTnpuWeU.m10947lCixm(mediaLoadData);
        } else {
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10696hKqkFVOX.m11238hKqkFVOX(mediaPeriodImplM11202oBRSAaYbLdHgwGPD, mediaLoadData);
            mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10690VOXoBRSAa.m10947lCixm(m11196fZsNJMlCixm(mediaPeriodImplM11202oBRSAaYbLdHgwGPD, mediaLoadData, (AdPlaybackState) Assertions.m8066oBRSAaY((AdPlaybackState) this.f10688YbLdHgw.get(mediaPeriodImplM11202oBRSAaYbLdHgwGPD.f10693EcrQTnpuWeUz.f10408zyhKqkFVOX))));
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        MediaPeriodImpl mediaPeriodImpl = (MediaPeriodImpl) mediaPeriod;
        mediaPeriodImpl.f10696hKqkFVOX.m11219ZsNJMlCixm(mediaPeriodImpl);
        if (mediaPeriodImpl.f10696hKqkFVOX.m11225ixm()) {
            this.f10685ZsNJMlCixm.remove(new Pair(Long.valueOf(mediaPeriodImpl.f10693EcrQTnpuWeUz.f10406RSAaYb), mediaPeriodImpl.f10693EcrQTnpuWeUz.f10408zyhKqkFVOX), mediaPeriodImpl.f10696hKqkFVOX);
            if (this.f10685ZsNJMlCixm.isEmpty()) {
                this.f10686OXoBRSAa = mediaPeriodImpl.f10696hKqkFVOX;
            } else {
                mediaPeriodImpl.f10696hKqkFVOX.m11209lCixm(this.f10681lCixm);
            }
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final MediaPeriodImpl m11202oBRSAaYbLdHgwGPD(MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData, boolean z) {
        if (mediaPeriodId == null) {
            return null;
        }
        List list = this.f10685ZsNJMlCixm.get((Object) new Pair(Long.valueOf(mediaPeriodId.f10406RSAaYb), mediaPeriodId.f10408zyhKqkFVOX));
        if (list.isEmpty()) {
            return null;
        }
        if (z) {
            SharedMediaPeriod sharedMediaPeriod = (SharedMediaPeriod) X.m19297RSAaYb(list);
            return sharedMediaPeriod.f10709jtfZsNJMlC != null ? sharedMediaPeriod.f10709jtfZsNJMlC : (MediaPeriodImpl) X.m19297RSAaYb(sharedMediaPeriod.f10707EcrQTnpuWeUz);
        }
        for (int i = 0; i < list.size(); i++) {
            MediaPeriodImpl mediaPeriodImplM11223qkFVOXoB = ((SharedMediaPeriod) list.get(i)).m11223qkFVOXoB(mediaLoadData);
            if (mediaPeriodImplM11223qkFVOXoB != null) {
                return mediaPeriodImplM11223qkFVOXoB;
            }
        }
        return (MediaPeriodImpl) ((SharedMediaPeriod) list.get(0)).f10707EcrQTnpuWeUz.get(0);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public void mo10757jtfZsNJMl(TransferListener transferListener) {
        Handler handlerM8342VOXoBRSAa = Util.m8342VOXoBRSAa();
        synchronized (this) {
            this.f10684eUzyhK = handlerM8342VOXoBRSAa;
        }
        this.f10681lCixm.mo10752xm(handlerM8342VOXoBRSAa, this);
        this.f10681lCixm.mo10747YbLdHgwGPDjtfZsN(handlerM8342VOXoBRSAa, this);
        this.f10681lCixm.mo10738(this, transferListener, m10753JMlC());
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo10758hKqkFVOX(MediaItem mediaItem) {
        this.f10681lCixm.mo10758hKqkFVOX(mediaItem);
    }
}
