package androidx.media3.exoplayer.offline;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.VideoSize;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.RendererCapabilitiesList;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.BaseTrackSelection;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import com.dev47apps.obsdroidcam.AbstractC0499cq;
import com.dev47apps.obsdroidcam.aYbLdHgwGPDjtf;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadHelper {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final DefaultTrackSelector.Parameters f10058zyhKqkFVOX = DefaultTrackSelector.Parameters.f10998LdHgwGPDj.m11474jtfZsNJMlC().m11499zyhK(true).m11497SAaYbLdH(false).mo7921LdHgwGPDjtfZsNJM();

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.DownloadHelper$1, reason: invalid class name */
    class AnonymousClass1 implements VideoRendererEventListener {
        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            AbstractC0499cq.m19954fZsNJMl(this, videoSize);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public /* synthetic */ void mo8942DjtfZs(Object obj, long j) {
            AbstractC0499cq.m19952EcrQTnpuWeUzy(this, obj, j);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public /* synthetic */ void mo8943lCixm(int i, long j) {
            AbstractC0499cq.m19958zyhKqkFVOX(this, i, j);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public /* synthetic */ void mo8944lCixm(long j, int i) {
            AbstractC0499cq.m19957puWeUzyhK(this, j, i);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public /* synthetic */ void mo8945qkFVOXoB(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            AbstractC0499cq.m19955lCixm(this, format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public /* synthetic */ void mo8946YbLdHgwGPDjtfZsN(DecoderCounters decoderCounters) {
            AbstractC0499cq.m19960qkFVOXoBRSAaY(this, decoderCounters);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public /* synthetic */ void mo8947zyhKq(DecoderCounters decoderCounters) {
            AbstractC0499cq.m19959jtfZsNJMlC(this, decoderCounters);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public /* synthetic */ void mo8948jtfZsNJMlC(String str, long j, long j2) {
            AbstractC0499cq.m19953RSAaYb(this, str, j, j2);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
        public /* synthetic */ void mo8949OXoBRSAaYbL(Exception exc) {
            AbstractC0499cq.m19956ixm(this, exc);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public /* synthetic */ void mo8950oBRSAaY(String str) {
            AbstractC0499cq.m19961oBRSAaY(this, str);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.DownloadHelper$2, reason: invalid class name */
    class AnonymousClass2 implements AudioRendererEventListener {
        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            aYbLdHgwGPDjtf.m22237DjtfZs(this, z);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public /* synthetic */ void mo8951EcrQTnpuWeUzy(AudioSink.AudioTrackConfig audioTrackConfig) {
            aYbLdHgwGPDjtf.m22239fZsNJMl(this, audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public /* synthetic */ void mo8952RSAaYb(Exception exc) {
            aYbLdHgwGPDjtf.m22242puWeUzyhK(this, exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public /* synthetic */ void mo8953fZsNJMl(DecoderCounters decoderCounters) {
            aYbLdHgwGPDjtf.m22247oBRSAaY(this, decoderCounters);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public /* synthetic */ void mo8954EcrQTnpuWeU(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            aYbLdHgwGPDjtf.m22245jtfZsNJMlC(this, format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public /* synthetic */ void mo8955DjtfZsNJMl(int i, long j, long j2) {
            aYbLdHgwGPDjtf.m22244YbLdHgwGPDjtfZsN(this, i, j, j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public /* synthetic */ void mo8956RSAaYbLdHgwGP(long j) {
            aYbLdHgwGPDjtf.m22246qkFVOXoBRSAaY(this, j);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
        public /* synthetic */ void mo8957ixm(DecoderCounters decoderCounters) {
            aYbLdHgwGPDjtf.m22238RSAaYb(this, decoderCounters);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public /* synthetic */ void mo8958puWeUzyhK(String str, long j, long j2) {
            aYbLdHgwGPDjtf.m22236EcrQTnpuWeUzy(this, str, j, j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public /* synthetic */ void mo8959zyhKqkFVOX(AudioSink.AudioTrackConfig audioTrackConfig) {
            aYbLdHgwGPDjtf.m22240lCixm(this, audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public /* synthetic */ void mo8960qkFVOXoBRSAaY(String str) {
            aYbLdHgwGPDjtf.m22241ixm(this, str);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public /* synthetic */ void mo8961zyhKqkFVOX(Exception exc) {
            aYbLdHgwGPDjtf.m22243zyhKqkFVOX(this, exc);
        }
    }

    public interface Callback {
    }

    public static final class DownloadTrackSelection extends BaseTrackSelection {

        public static final class Factory implements ExoTrackSelection.Factory {
            private Factory() {
            }

            @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public ExoTrackSelection[] mo10579zyhKqkFVOX(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
                ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
                for (int i = 0; i < definitionArr.length; i++) {
                    ExoTrackSelection.Definition definition = definitionArr[i];
                    exoTrackSelectionArr[i] = definition == null ? null : new DownloadTrackSelection(definition.f11095zyhKqkFVOX, definition.f11093EcrQTnpuWeUzy);
                }
                return exoTrackSelectionArr;
            }
        }

        public DownloadTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int mo10578EcrQTnpuWeUzy() {
            return 0;
        }
    }

    public static final class FakeBandwidthMeter implements BandwidthMeter {
        private FakeBandwidthMeter() {
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo10580EcrQTnpuWeUzy(Handler handler, BandwidthMeter.EventListener eventListener) {
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo10581zyhKqkFVOX(BandwidthMeter.EventListener eventListener) {
        }

        @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public TransferListener mo10582oBRSAaY() {
            return null;
        }
    }

    public static class LiveContentUnsupportedException extends IOException {
    }

    public static final class MediaPreparer implements MediaSource.MediaSourceCaller, MediaPeriod.Callback, Handler.Callback {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public MediaPeriod[] f10059lCixm;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final ArrayList f10060VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final Handler f10061RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public Timeline f10062zyhKqkFVO;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Allocator f10063EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final HandlerThread f10064LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final Handler f10065jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final MediaSource f10066hKqkFVOX;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                this.f10066hKqkFVOX.mo10738(this, null, PlayerId.f9388RSAaYb);
                this.f10065jtfZsNJMlC.sendEmptyMessage(2);
                return true;
            }
            int i2 = 0;
            if (i == 2) {
                try {
                    if (this.f10059lCixm == null) {
                        this.f10066hKqkFVOX.mo10789OXoBRS();
                    } else {
                        while (i2 < this.f10060VOXoBRSAa.size()) {
                            ((MediaPeriod) this.f10060VOXoBRSAa.get(i2)).mo10779YbLdHgwGPDjtfZsN();
                            i2++;
                        }
                    }
                    this.f10065jtfZsNJMlC.sendEmptyMessageDelayed(2, 100L);
                } catch (IOException e) {
                    this.f10061RSAaY.obtainMessage(2, e).sendToTarget();
                }
                return true;
            }
            if (i == 3) {
                MediaPeriod mediaPeriod = (MediaPeriod) message.obj;
                if (this.f10060VOXoBRSAa.contains(mediaPeriod)) {
                    mediaPeriod.mo10778zyhKqkFVOX(new LoadingInfo.Builder().m9257jtfZsNJMlC(0L).m9256RSAaYb());
                }
                return true;
            }
            if (i != 4) {
                return false;
            }
            MediaPeriod[] mediaPeriodArr = this.f10059lCixm;
            if (mediaPeriodArr != null) {
                int length = mediaPeriodArr.length;
                while (i2 < length) {
                    this.f10066hKqkFVOX.mo10793tfZsNJMlCixm(mediaPeriodArr[i2]);
                    i2++;
                }
            }
            this.f10066hKqkFVOX.mo10746ZsNJMlCixm(this);
            this.f10065jtfZsNJMlC.removeCallbacksAndMessages(null);
            this.f10064LdHgwGPDjtfZsNJM.quit();
            return true;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
            this.f10060VOXoBRSAa.remove(mediaPeriod);
            if (this.f10060VOXoBRSAa.isEmpty()) {
                this.f10065jtfZsNJMlC.removeMessages(2);
                this.f10061RSAaY.sendEmptyMessage(1);
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
        public void mo9416LdHgwGPDjtfZ(MediaSource mediaSource, Timeline timeline) {
            MediaPeriod[] mediaPeriodArr;
            if (this.f10062zyhKqkFVO != null) {
                return;
            }
            if (timeline.m7844zyhKq(0, new Timeline.Window()).m7874jtfZsNJMlC()) {
                this.f10061RSAaY.obtainMessage(2, new LiveContentUnsupportedException()).sendToTarget();
                return;
            }
            this.f10062zyhKqkFVO = timeline;
            this.f10059lCixm = new MediaPeriod[timeline.mo7775lCixm()];
            int i = 0;
            while (true) {
                mediaPeriodArr = this.f10059lCixm;
                if (i >= mediaPeriodArr.length) {
                    break;
                }
                MediaPeriod mediaPeriodMo10791XoBRSAaYbLdHgw = this.f10066hKqkFVOX.mo10791XoBRSAaYbLdHgw(new MediaSource.MediaPeriodId(timeline.mo7777qkFVOXoB(i)), this.f10063EcrQTnpuWeUz, 0L);
                this.f10059lCixm[i] = mediaPeriodMo10791XoBRSAaYbLdHgw;
                this.f10060VOXoBRSAa.add(mediaPeriodMo10791XoBRSAaYbLdHgw);
                i++;
            }
            for (MediaPeriod mediaPeriod : mediaPeriodArr) {
                mediaPeriod.mo10783zyhKqkFVOX(this, 0L);
            }
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
            if (this.f10060VOXoBRSAa.contains(mediaPeriod)) {
                this.f10065jtfZsNJMlC.obtainMessage(3, mediaPeriod).sendToTarget();
            }
        }
    }

    public static final class UnreleaseableRendererCapabilitiesList implements RendererCapabilitiesList {
    }
}
