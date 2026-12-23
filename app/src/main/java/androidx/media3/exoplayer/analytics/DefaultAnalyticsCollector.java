package androidx.media3.exoplayer.analytics;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC0254Ka;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.AbstractC2215QTnpuWeUzyh;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.X;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DefaultAnalyticsCollector implements AnalyticsCollector {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public HandlerWrapper f9214lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Timeline.Window f9215VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final MediaPeriodQueueTracker f9216RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Player f9217zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f9218ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Timeline.Period f9219EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final SparseArray f9220LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public ListenerSet f9221jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Clock f9222hKqkFVOX;

    public static final class MediaPeriodQueueTracker {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public MediaSource.MediaPeriodId f9224RSAaYb;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Timeline.Period f9226zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public MediaSource.MediaPeriodId f9227jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public MediaSource.MediaPeriodId f9228oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public TnpuWeUzyhK f9223EcrQTnpuWeUzy = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public AbstractC1985TnpuWeUzyhK f9225ixm = AbstractC1985TnpuWeUzyhK.m24367fZsNJMl();

        public MediaPeriodQueueTracker(Timeline.Period period) {
            this.f9226zyhKqkFVOX = period;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static boolean m9668lCixm(MediaSource.MediaPeriodId mediaPeriodId, Object obj, boolean z, int i, int i2, int i3) {
            if (!mediaPeriodId.f10408zyhKqkFVOX.equals(obj)) {
                return false;
            }
            if (z && mediaPeriodId.f10405EcrQTnpuWeUzy == i && mediaPeriodId.f10407ixm == i2) {
                return true;
            }
            return !z && mediaPeriodId.f10405EcrQTnpuWeUzy == -1 && mediaPeriodId.f10409oBRSAaY == i3;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static MediaSource.MediaPeriodId m9669ixm(Player player, TnpuWeUzyhK tnpuWeUzyhK, MediaSource.MediaPeriodId mediaPeriodId, Timeline.Period period) {
            Timeline timelineMo7487OXoBRSAa = player.mo7487OXoBRSAa();
            int iMo7493zyhKq = player.mo7493zyhKq();
            Object objMo7777qkFVOXoB = timelineMo7487OXoBRSAa.m7847zyhKqkFVOX() ? null : timelineMo7487OXoBRSAa.mo7777qkFVOXoB(iMo7493zyhKq);
            int iM7869oBRSAaY = (player.mo7481lCixm() || timelineMo7487OXoBRSAa.m7847zyhKqkFVOX()) ? -1 : timelineMo7487OXoBRSAa.m7845jtfZsNJMlC(iMo7493zyhKq, period).m7869oBRSAaY(Util.m8364zyhKq(player.getCurrentPosition()) - period.m7853EcrQTnpuWeU());
            for (int i = 0; i < tnpuWeUzyhK.size(); i++) {
                MediaSource.MediaPeriodId mediaPeriodId2 = (MediaSource.MediaPeriodId) tnpuWeUzyhK.get(i);
                if (m9668lCixm(mediaPeriodId2, objMo7777qkFVOXoB, player.mo7481lCixm(), player.mo7478lCixm(), player.mo7495zyhKqkFVOX(), iM7869oBRSAaY)) {
                    return mediaPeriodId2;
                }
            }
            if (tnpuWeUzyhK.isEmpty() && mediaPeriodId != null && m9668lCixm(mediaPeriodId, objMo7777qkFVOXoB, player.mo7481lCixm(), player.mo7478lCixm(), player.mo7495zyhKqkFVOX(), iM7869oBRSAaY)) {
                return mediaPeriodId;
            }
            return null;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m9671EcrQTnpuWeUzy(AbstractC1985TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvox, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            if (mediaPeriodId == null) {
                return;
            }
            if (timeline.mo7772EcrQTnpuWeUzy(mediaPeriodId.f10408zyhKqkFVOX) != -1) {
                zyhkqkfvox.m24383jtfZsNJMlC(mediaPeriodId, timeline);
                return;
            }
            Timeline timeline2 = (Timeline) this.f9225ixm.get(mediaPeriodId);
            if (timeline2 != null) {
                zyhkqkfvox.m24383jtfZsNJMlC(mediaPeriodId, timeline2);
            }
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m9672DjtfZs(Player player) {
            this.f9224RSAaYb = m9669ixm(player, this.f9223EcrQTnpuWeUzy, this.f9228oBRSAaY, this.f9226zyhKqkFVOX);
            m9675qkFVOXoB(player.mo7487OXoBRSAa());
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public MediaSource.MediaPeriodId m9673RSAaYb() {
            return this.f9224RSAaYb;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m9674fZsNJMl(Player player) {
            this.f9224RSAaYb = m9669ixm(player, this.f9223EcrQTnpuWeUzy, this.f9228oBRSAaY, this.f9226zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final void m9675qkFVOXoB(Timeline timeline) {
            AbstractC1985TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM24370zyhKqkFVOX = AbstractC1985TnpuWeUzyhK.m24370zyhKqkFVOX();
            if (this.f9223EcrQTnpuWeUzy.isEmpty()) {
                m9671EcrQTnpuWeUzy(zyhkqkfvoxM24370zyhKqkFVOX, this.f9228oBRSAaY, timeline);
                if (!AbstractC0254Ka.m17897zyhKqkFVOX(this.f9227jtfZsNJMlC, this.f9228oBRSAaY)) {
                    m9671EcrQTnpuWeUzy(zyhkqkfvoxM24370zyhKqkFVOX, this.f9227jtfZsNJMlC, timeline);
                }
                if (!AbstractC0254Ka.m17897zyhKqkFVOX(this.f9224RSAaYb, this.f9228oBRSAaY) && !AbstractC0254Ka.m17897zyhKqkFVOX(this.f9224RSAaYb, this.f9227jtfZsNJMlC)) {
                    m9671EcrQTnpuWeUzy(zyhkqkfvoxM24370zyhKqkFVOX, this.f9224RSAaYb, timeline);
                }
            } else {
                for (int i = 0; i < this.f9223EcrQTnpuWeUzy.size(); i++) {
                    m9671EcrQTnpuWeUzy(zyhkqkfvoxM24370zyhKqkFVOX, (MediaSource.MediaPeriodId) this.f9223EcrQTnpuWeUzy.get(i), timeline);
                }
                if (!this.f9223EcrQTnpuWeUzy.contains(this.f9224RSAaYb)) {
                    m9671EcrQTnpuWeUzy(zyhkqkfvoxM24370zyhKqkFVOX, this.f9224RSAaYb, timeline);
                }
            }
            this.f9225ixm = zyhkqkfvoxM24370zyhKqkFVOX.m24380ixm();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public MediaSource.MediaPeriodId m9676puWeUzyhK() {
            return this.f9227jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m9677YbLdHgwGPDjtfZsN(List list, MediaSource.MediaPeriodId mediaPeriodId, Player player) {
            this.f9223EcrQTnpuWeUzy = TnpuWeUzyhK.m22163DjtfZsNJMl(list);
            if (!list.isEmpty()) {
                this.f9228oBRSAaY = (MediaSource.MediaPeriodId) list.get(0);
                this.f9227jtfZsNJMlC = (MediaSource.MediaPeriodId) Assertions.m8066oBRSAaY(mediaPeriodId);
            }
            if (this.f9224RSAaYb == null) {
                this.f9224RSAaYb = m9669ixm(player, this.f9223EcrQTnpuWeUzy, this.f9228oBRSAaY, this.f9226zyhKqkFVOX);
            }
            m9675qkFVOXoB(player.mo7487OXoBRSAa());
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Timeline m9678jtfZsNJMlC(MediaSource.MediaPeriodId mediaPeriodId) {
            return (Timeline) this.f9225ixm.get(mediaPeriodId);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public MediaSource.MediaPeriodId m9679qkFVOXoBRSAaY() {
            return this.f9228oBRSAaY;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public MediaSource.MediaPeriodId m9680oBRSAaY() {
            if (this.f9223EcrQTnpuWeUzy.isEmpty()) {
                return null;
            }
            return (MediaSource.MediaPeriodId) X.m19297RSAaYb(this.f9223EcrQTnpuWeUzy);
        }
    }

    public DefaultAnalyticsCollector(Clock clock) {
        this.f9222hKqkFVOX = (Clock) Assertions.m8066oBRSAaY(clock);
        this.f9221jtfZsNJMlC = new ListenerSet(Util.m8366x6428a58a(), clock, new ListenerSet.IterationFinishedEvent() { // from class: com.dev47apps.obsdroidcam.ᅝÿ㡴Cᄙµ㘝ñⳝå㼷i㿂x㱖mヺËᙧë㫞㽤ⁱ㠮ⴝᩔ㔃㝟㭉ឨᩈフ㽧べ
            @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo8158zyhKqkFVOX(Object obj, FlagSet flagSet) {
                DefaultAnalyticsCollector.m9641sNJMlCixm((AnalyticsListener) obj, flagSet);
            }
        });
        Timeline.Period period = new Timeline.Period();
        this.f9219EcrQTnpuWeUz = period;
        this.f9215VOXoBRSAa = new Timeline.Window();
        this.f9216RSAaY = new MediaPeriodQueueTracker(period);
        this.f9220LdHgwGPDjtfZsNJM = new SparseArray();
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public static /* synthetic */ void m9598lCixm(AnalyticsListener.EventTime eventTime, String str, long j, long j2, AnalyticsListener analyticsListener) {
        analyticsListener.mo9556zyhKqkFVOX(eventTime, str, j);
        analyticsListener.mo9574VOXoBRSAaYb(eventTime, str, j2, j);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static /* synthetic */ void m9610XoBRSAaYbLdHgw(AnalyticsListener.EventTime eventTime, String str, long j, long j2, AnalyticsListener analyticsListener) {
        analyticsListener.mo9538ZsNJMlCixm(eventTime, str, j);
        analyticsListener.mo9547sNJMlCixm(eventTime, str, j2, j);
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public static /* synthetic */ void m9611NJMlC(AnalyticsListener.EventTime eventTime, int i, AnalyticsListener analyticsListener) {
        analyticsListener.mo9564AaYbLdHgwGPDjtfZ(eventTime);
        analyticsListener.mo9518EcrQTnpuW(eventTime, i);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static /* synthetic */ void m9614eUzyhK(AnalyticsListener.EventTime eventTime, int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, AnalyticsListener analyticsListener) {
        analyticsListener.mo9539sNJMlCixm(eventTime, i);
        analyticsListener.mo9569JMlC(eventTime, positionInfo, positionInfo2, i);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static /* synthetic */ void m9626Cixm(AnalyticsListener.EventTime eventTime, VideoSize videoSize, AnalyticsListener analyticsListener) {
        analyticsListener.mo9541x6428a58a(eventTime, videoSize);
        analyticsListener.mo9540DjtfZsNJMl(eventTime, videoSize.f7968zyhKqkFVOX, videoSize.f7965EcrQTnpuWeUzy, videoSize.f7967ixm, videoSize.f7966RSAaYb);
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public static /* synthetic */ void m9641sNJMlCixm(AnalyticsListener analyticsListener, FlagSet flagSet) {
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public static /* synthetic */ void m9652oBRSAaYbLdHgwGPD(AnalyticsListener.EventTime eventTime, boolean z, AnalyticsListener analyticsListener) {
        analyticsListener.mo9549ixm(eventTime, z);
        analyticsListener.mo9550ixm(eventTime, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public void m9656ixm() {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 1028, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㻭T㾤nነÌᬫpᓄuᨊW㔲õᡕe㠱U㐆ÈᮎÉᄹÚᵛz㺓ûኛyᢈÅᡨÃᧀÄ㹅ï㱲Ý㨵hἙôᗠKᾯÏ㿈Â㛆q㵀Íᜣk㛪FᔅVᴲçすOᅰÕᕭØᅌX
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9557zyhK(eventTimeM9661xb182ba07);
            }
        });
        this.f9221jtfZsNJMlC.m8151lCixm();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onAudioAttributesChanged(final AudioAttributes audioAttributes) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 20, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㴂Z㟔è㩬ÙⲔs㝆NᕒJ㗻Àᒏð㷨M㺶éᬗú㣉lᛦþ㿾ù㼤òᶵÿ㯞Cᘎµᗛñἢåヤi㛌x㩴m㠫Ëṫë㟓㛡ᚡ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9575Cixm(eventTimeM9663ZsNJMlCixm, audioAttributes);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onAvailableCommandsChanged(final Player.Commands commands) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 13, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᖝã㓓æ㸱YይÐẤbḾÓㆮL㦴dṗHᩀìᔩgⵢwㄇáなG㺕PኆD㢱j㑫Ç㼳t㼕â㷺Û
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9581jtfZsNJMl(eventTimeM9661xb182ba07, commands);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onCues(final List list) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 27, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㭼Å㶍ÃဿÄ㑺ï㭞Ýᦀh㑜ôᴀK㚼Ï㥡ÂዟqᝦÍጪkᚓFឡV
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9543RSAaYbLdHgwGP(eventTimeM9661xb182ba07, list);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onDeviceInfoChanged(final DeviceInfo deviceInfo) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 29, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ヶÞ㨫ö㧈Ò㞅ä㦸o㮳Bထí㵏üⶲÎᾃÔᛄý㲃R㒼SᭈA㚿Ñ㺦a㡱êㆬã㬳æ㑐YὋÐ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9537SAaYbLdH(eventTimeM9661xb182ba07, deviceInfo);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onDeviceVolumeChanged(final int i, final boolean z) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 30, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ဆwⵟáⲄGᕆP㐙D㰜j㝱Çⳳtዙâ㔰Û㱰fピÁᇼàザZ㜆èᲂÙ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9522fZsNJMl(eventTimeM9661xb182ba07, i, z);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onEvents(Player player, Player.Events events) {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsLoadingChanged(final boolean z) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 3, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㒽À㔕ðᓂMḳéᩃúᛔl㔞þ㦚ù㶧ò㽗ÿ㴈Cᢨµ㐽ñⅽå㙞iጵxのmマËᶈë㽡ሣᠿ㚔㚭ᒩ㨻
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m9652oBRSAaYbLdHgwGPD(eventTimeM9661xb182ba07, z, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onIsPlayingChanged(final boolean z) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 7, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㦨a㻷ê㡝ãዖæ㔖YᚠÐၾb㺟Ó㔴L㵣d㘧Hㄴì㸖gⷕwჱá㨽G㣞P㙐D㵡j㚥Çᶧtᨪâ㭽Ûᐂf㒩ÁᇶàⴷZ㬊è㲯Ù㖼sᙼNᡙJ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9514DjtfZs(eventTimeM9661xb182ba07, z);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onLoadingChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMaxSeekToPreviousPositionChanged(final long j) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 18, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᔊïᘓÝᒎh㒥ôἜKⴢÏⅅÂれqᑙÍ㲥kᓢF㧜Vⴓç㲓OᮘÕⱤØᅢXᭆÞⴵöᝨÒጹä㡬o
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9554YbLdHgw(eventTimeM9661xb182ba07, j);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMediaItemTransition(final MediaItem mediaItem, final int i) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 1, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㹉Eᘖcⵈr㰖î㚒QⶴøᇙTᮌnἁÌⰅp㫯u㘳WⴕõᚘeᓘU㙆È㨪É㖫Ú㳳zᣚûᓧy㖥Å㸕ÃᐺÄ㶜ï㒂Ýᔢh㱝ô㯟KᚋÏㆆÂ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9510vIEcrQTnpuWeU(eventTimeM9661xb182ba07, mediaItem, i);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMediaMetadataChanged(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 14, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㒒â㜃Ûᦥf㙝Áᓷà㵵Z㝤èቶÙ㟋s㯢NᬳJ㷑À〹ð㴽M㨢éᦖú㩜lᲶþ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9542YbLdHgwGPDjtfZsN(eventTimeM9661xb182ba07, mediaMetadata);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMetadata(final Metadata metadata) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 28, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᑻCᝣµⰩñᦑåⰋiᓴxᨠm㚡Ë㵐ë㡘ᑣ㪕
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9545qkFVOXoB(eventTimeM9661xb182ba07, metadata);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 5, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㤣â㹥Û㑦fᇟÁ㞵à㡒ZἌè㝘ÙⲿsᑦNᴗJ㡮Àㅿð
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9551EcrQTnpuWeUz(eventTimeM9661xb182ba07, z, i);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackParametersChanged(final PlaybackParameters playbackParameters) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 12, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㷳úᄻlⴥþኤù㓗ò㰓ÿᔔCᘟµᙄñ㼪å㢚i㙘xᢕmᡏË
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9573oBRSAaY(eventTimeM9661xb182ba07, playbackParameters);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(final int i) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 4, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㱃j㽰ÇდtᗹâኗÛᏀf㛮Á㚪àᮅZ㸳è㗂Ù㱳sᢘNናJ㬅À㡍ðᣄMᡰé㦬úᘶl㮷þẞùᛷò㯼ÿᵿCㆄµⶰñ㳚åፒi㭙x
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9579oBRSAaYbLdHgwGPD(eventTimeM9661xb182ba07, i);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackSuppressionReasonChanged(final int i) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 6, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ឲûẔyᙁÅἇÃ㠛Äⅺï㒸ÝḔhḁô㴙KⅠÏ㒤Â
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9558YbLdHgwGPDjtfZsN(eventTimeM9661xb182ba07, i);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(final PlaybackException playbackException) {
        final AnalyticsListener.EventTime eventTimeM9667VOXoBRSAa = m9667VOXoBRSAa(playbackException);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9667VOXoBRSAa, 10, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㠖OᔳÕፕØᇏXᇇÞ㚄ö㱏Ò㱮ä㒾o㣱Bⶍí㩘üមÎᴎÔ㸈ý㾁RᾎSᾜAㅘÑᴫaᗎê㻳ãᯗæ㭧YᮇÐᳮb
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9568OXoBRSAaYbL(eventTimeM9667VOXoBRSAa, playbackException);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerErrorChanged(final PlaybackException playbackException) {
        final AnalyticsListener.EventTime eventTimeM9667VOXoBRSAa = m9667VOXoBRSAa(playbackException);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9667VOXoBRSAa, 10, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㷤pᙑu㿄W㸘õᏪeᏒUᗝÈỵÉ㒟ÚᘤzⴔûᛘyႁÅ㱅ÃჀÄ㮘ïᇧÝ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9517lCixm(eventTimeM9667VOXoBRSAa, playbackException);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, -1, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㹁íᨺü㢝ÎᘾÔ㐸ýᶅRᘿS㪓AႴÑᾚaᚍêዼãᗾæᔈYぎÐნb㗔Ó㾅L㗜dㄱHჿìႣg㾞wᄸáⲥG㓰PⶳDმj㗍Ç
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9532RSAaY(eventTimeM9661xb182ba07, z, i);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaylistMetadataChanged(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 15, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᔏFⳭVᅹçᕇOሱÕᕠØፍX㗳Þ㕡öᇿÒựäῷoᱟBၝí㭫üဝÎ㠝Ô㭹ý㝊RሑSᨹA㳕Ñ㐾a
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9525Cixm(eventTimeM9661xb182ba07, mediaMetadata);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPositionDiscontinuity(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onRenderedFirstFrame() {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRepeatModeChanged(final int i) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 8, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ឥoᖈB㷄íዔüᥝÎ㐅Ô㾹ýⴻR㰈SრAᐅÑ㬘aᥧêẕã㶣æኒY㪮ÐᖳbㅭÓᬩLᴉdㅽHⳎì㼶g㑱w
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9526OXoBRS(eventTimeM9661xb182ba07, i);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onSeekBackIncrementChanged(final long j) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 16, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᓣN㮌J㡗À㕜ðᕔM㑨é㼘ú㕥lᨂþ㚾ù㞌ò㽖ÿ㚬C㻭µ㾤ñነåᬫiᓄxᨊm㔲Ëᡕë㠱㐆ᮎᄹᵛ㺓ኛᢈᡨ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9566xm(eventTimeM9661xb182ba07, j);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onSeekForwardIncrementChanged(final long j) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 17, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z㯵ûᄩy㗮Å㟭ÃᓛÄ㧻ïὓÝ㫋hᣦôẾK㵢Ï㥪Â
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9562ixm(eventTimeM9661xb182ba07, j);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 9, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㢸á㬮GᒱPㄈDሾj㫖Ç㵲t㕍âᱎÛ㟾fᑱÁ㳢àᵨZ㰡è㦪Ùᠳs㫐N㑴JᶟÀℱð㬔Mᱹé㴰úኃl㸬þォù㙕ò㒇ÿቼCᒭµㅶñ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9546HgwGPDjtf(eventTimeM9661xb182ba07, z);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 23, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ⰤêᦵãᆝæᘌY㭡ÐᕚbᣋÓᎹL㘾d㯧H㭮ì㬹g㭆wㅬá㣸G㸻PㅫD㹿jᓙÇᱝt㘁âⷎÛ㠎f㟆Á㲴à㰹Z㠤è㑸Ùᯁs㾯N㪭JῼÀၑðㄋM
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9572zyhKqkFVOX(eventTimeM9663ZsNJMlCixm, z);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSurfaceSizeChanged(final int i, final int i2) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 24, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᴍZရèឲÙẔsᙁNἇJ㠛Àⅺð㒸MḔéḁú㴙lⅠþ㒤ù㱞òᩊÿ㑕C㛇µ㑛ñᅦå㸹iツx〵mᛪËᎍëᏲዛⴑᑊỂ㖝㸸ὁလ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9512RSAaYbLdHg(eventTimeM9663ZsNJMlCixm, i, i2);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTimelineChanged(Timeline timeline, final int i) {
        this.f9216RSAaY.m9672DjtfZs((Player) Assertions.m8066oBRSAaY(this.f9217zyhKqkFVO));
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 0, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᓿW㻴õ㪘eᡯUᑞÈṜÉᠦÚ㕅zᆅûㇼy㦯ÅᦃÃὉÄ㢂ï㗊Ýቃh㸎ôᘐKᇃÏキÂⅰq㢃ÍⰜk㣇F㔷V㴶ç㘚OᢝÕ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9577Cixm(eventTimeM9661xb182ba07, i);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTrackSelectionParametersChanged(final TrackSelectionParameters trackSelectionParameters) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 19, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ឪÄ㳞ïᾬÝ㶳h㢅ôᵴK㽱Ï㥀ÂⳘq㥕Íᴣk㹕FᾮVḷçℍO㭰Õ㨔Ø㝅X
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9528zyhKq(eventTimeM9661xb182ba07, trackSelectionParameters);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTracksChanged(final Tracks tracks) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 2, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㲯ú㖼lᙼþᡙùᑸòᘒÿㄤCⳚµ㘙ñ㽌å㲪i㵶xⱻmᦷËᗁëᴴቨႶ㕑㵭
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9536eUzyhK(eventTimeM9661xb182ba07, tracks);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVideoSizeChanged(final VideoSize videoSize) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 25, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ウb㴳Ó㲶LᨩdᎥHᰜì㐁gᖝw㓓á㸱GይPẤDḾjㆮÇ㦴tṗâᩀÛᔩfⵢÁㄇàなZ㺕èኆÙ㢱s㑫N㼳J㼕À㷺ð㦞Mဘé㯙ú㟠lᦒþ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m9626Cixm(eventTimeM9663ZsNJMlCixm, videoSize, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVolumeChanged(final float f) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 22, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㾢Î㙙ÔⰿýჺRᙚSᓼA㩗Ñᰁaᢢê㾖ãẑæ㜅YယÐ㶂bッÓᄱL㱒d
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9559sNJMlC(eventTimeM9663ZsNJMlCixm, f);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo9484EcrQTnpuWeUzy(final AudioSink.AudioTrackConfig audioTrackConfig) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1032, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᕪl㤦þᑝùᯘòቍÿⰝCᆭµスñᒘåῧiℏxㄠmⳂËⰷëሢドᗱᔫ㧘㢩ጦ㥩ᵔ㲧ⲺⱧₐⷛ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9567qkFVOXoBRSAaY(eventTimeM9663ZsNJMlCixm, audioTrackConfig);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public final void mo9395vIEcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, Segment.SHARE_MINIMUM, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᘟiᙄx㼪m㢚Ë㙘ëᢕᡏ㬙㡻Ꮔ㮯㕭
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9578tfZsNJMlCixm(eventTimeM9666bLdHgwGPDjt, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo9485DjtfZs(final Object obj, final long j) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 26, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᐠðㆸMἠéἥúᤜlሮþ㐓ùᝎòⴸÿ㴠CⷒµᲽñᮐå㶆iឆxẬmⷅË㞓ëⳉᩂ㚆ㄏᜰ㵖ᠩᆖሇ㨨
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj2) {
                ((AnalyticsListener) obj2).mo9509EcrQTnpuWeUzy(eventTimeM9663ZsNJMlCixm, obj, j);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final void mo9486lCixm() {
        if (this.f9218ZsNJMlCixm) {
            return;
        }
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        this.f9218ZsNJMlCixm = true;
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, -1, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᘞð〇Mひéᣉúᗮlᬣþᑽùᅡò㿣ÿḚCⅵµᐰñ㭑å㩆i㾧x㥴mⷂË㽚ëႹᒀṅᾣ㑔㿒㖊
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9529EcrQTnpuWeU(eventTimeM9661xb182ba07);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo9487RSAaYb(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1014, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᤋD㦾jⴅÇ㢯t㳬âₗÛᎳf㓼Á㷤àᙑZ㿄è㸘ÙᏪsᏒNᗝJỵÀ㒟ðᘤMⴔéᛘúႁl㱅þჀù㮘òᇧÿ㸽CᨮµᚥñẨåᬨi㘶xᙖm㵛Ë㽷ë
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9516fZsNJMlCixm(eventTimeM9663ZsNJMlCixm, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo9488fZsNJMl(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1007, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㵋AᾛÑⰊa㕎ê㣌ãᏬæᆃYṵÐⴶb㶯Ó㷊Lᗨd
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9520(eventTimeM9663ZsNJMlCixm, decoderCounters);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo9489EcrQTnpuWeU(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1009, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㭂æⅯY㪏ÐⲲb㤴Ó㲍L㨛d㯵Hᄩì㗮g㟭wᓛá㧻GὓP㫋Dᣦj
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9571bLdHgwGPDjtfZs(eventTimeM9663ZsNJMlCixm, format, decoderReuseEvaluation);
            }
        });
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final AnalyticsListener.EventTime m9658xb6ca75cb() {
        return m9662hKqkFVOXoB(this.f9216RSAaY.m9680oBRSAaY());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo9490lCixm(final int i, final long j) {
        final AnalyticsListener.EventTime eventTimeM9660npuWeUzy = m9660npuWeUzy();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9660npuWeUzy, 1018, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᴘH㪀ìᮻgᆥwᾫá㓹G㑢P㒀D㷾jⱓÇᜮt㳏â㜯Û㡣f㥎ÁႺà㨊Zᆂè㣲ÙᮮsⶺN㓊J㢑À
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9535lCixm(eventTimeM9660npuWeUzy, i, j);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo9491zyhKq(final Player player, Looper looper) {
        Assertions.m8065qkFVOXoBRSAaY(this.f9217zyhKqkFVO == null || this.f9216RSAaY.f9223EcrQTnpuWeUzy.isEmpty());
        this.f9217zyhKqkFVO = (Player) Assertions.m8066oBRSAaY(player);
        this.f9214lCixm = this.f9222hKqkFVOX.mo8076RSAaYb(looper, null);
        this.f9221jtfZsNJMlC = this.f9221jtfZsNJMlC.m8157oBRSAaY(looper, new ListenerSet.IterationFinishedEvent() { // from class: com.dev47apps.obsdroidcam.㩄k㱯F㠁VᠶçᘠOᒕÕጋØ㵾XቦÞᗅöㆼÒᗫäⵯoᾰBゾíᖋüㄥÎ㸛Ô㕮ýᮝR㫲SᲈA㨂Ñᏽa㒌êዳã
            @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo8158zyhKqkFVOX(Object obj, FlagSet flagSet) {
                AnalyticsListener analyticsListener = (AnalyticsListener) obj;
                analyticsListener.mo9561MlCixm(player, new AnalyticsListener.Events(flagSet, this.f23088zyhKqkFVOX.f9220LdHgwGPDjtfZsNJM));
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public final void mo9396EcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1000, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Ⴖþ㕑ù㵭òじÿごCἀµポñᓩåṟiㄑx㙽m㱊Ëⷞë㡼㱭ⴃ㟰ⳃ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9582hKqkFVOX(eventTimeM9666bLdHgwGPDjt, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public void mo9492VOXoBRSAa(AnalyticsListener analyticsListener) {
        Assertions.m8066oBRSAaY(analyticsListener);
        this.f9221jtfZsNJMlC.m8152ixm(analyticsListener);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final void mo9397zyhKqkFVO(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1025, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᢥKᑇÏṷÂ㙗qᵝÍ㢷kᰗF㱧V㫈ç㬰OⱨÕ㼓Ø㒦XဗÞ㘕ö㝡ÒỴä㦅oᴸBⵤíḖü㐖Î㠶Ô
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9548Cixm(eventTimeM9666bLdHgwGPDjt);
            }
        });
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final AnalyticsListener.EventTime m9659vIEcrQTnpuWeUz(Timeline timeline, int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaSource.MediaPeriodId mediaPeriodId2 = timeline.m7847zyhKqkFVOX() ? null : mediaPeriodId;
        long jMo8075EcrQTnpuWeUzy = this.f9222hKqkFVOX.mo8075EcrQTnpuWeUzy();
        boolean z = timeline.equals(this.f9217zyhKqkFVO.mo7487OXoBRSAa()) && i == this.f9217zyhKqkFVO.mo7485ZsNJMlCixm();
        long jM7870EcrQTnpuWeUzy = 0;
        if (mediaPeriodId2 == null || !mediaPeriodId2.m10936ixm()) {
            if (z) {
                jM7870EcrQTnpuWeUzy = this.f9217zyhKqkFVO.mo7486sNJMlCixm();
            } else if (!timeline.m7847zyhKqkFVOX()) {
                jM7870EcrQTnpuWeUzy = timeline.m7844zyhKq(i, this.f9215VOXoBRSAa).m7870EcrQTnpuWeUzy();
            }
        } else if (z && this.f9217zyhKqkFVO.mo7478lCixm() == mediaPeriodId2.f10405EcrQTnpuWeUzy && this.f9217zyhKqkFVO.mo7495zyhKqkFVOX() == mediaPeriodId2.f10407ixm) {
            jM7870EcrQTnpuWeUzy = this.f9217zyhKqkFVO.getCurrentPosition();
        }
        return new AnalyticsListener.EventTime(jMo8075EcrQTnpuWeUzy, timeline, i, mediaPeriodId2, jM7870EcrQTnpuWeUzy, this.f9217zyhKqkFVO.mo7487OXoBRSAa(), this.f9217zyhKqkFVO.mo7485ZsNJMlCixm(), this.f9216RSAaY.m9673RSAaYb(), this.f9217zyhKqkFVO.getCurrentPosition(), this.f9217zyhKqkFVO.mo7480fZsNJMl());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final void mo9493lCixm(final long j, final int i) {
        final AnalyticsListener.EventTime eventTimeM9660npuWeUzy = m9660npuWeUzy();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9660npuWeUzy, 1021, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.あo㥓B㼜íⅢüⲽÎ㐉ÔὒýᆀR㚵SὗAቱÑ㰀aⶓê㸿ã㖗æㄮYㅩÐᓯbᒃÓ㻧LᛁdᡲHቴìᢿg㭸wⲹáᜄGᏖPᎬDᔋj㳁Ç
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9531LdHgwGPDjtfZ(eventTimeM9660npuWeUzy, j, i);
            }
        });
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final AnalyticsListener.EventTime m9660npuWeUzy() {
        return m9662hKqkFVOXoB(this.f9216RSAaY.m9679qkFVOXoBRSAaY());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo9494sNJMlCixm(List list, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f9216RSAaY.m9677YbLdHgwGPDjtfZsN(list, mediaPeriodId, (Player) Assertions.m8066oBRSAaY(this.f9217zyhKqkFVO));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final void mo9495DjtfZsNJMl(final int i, final long j, final long j2) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1011, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᤜâሮÛ㐓fᝎÁⴸà㴠ZⷒèᲽÙᮐs㶆NឆJẬÀⷅð㞓Mⳉéᩂú㚆lㄏþᜰù㵖òᠩÿᆖCሇµ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9511yhKqkFVOX(eventTimeM9663ZsNJMlCixm, i, j, j2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public final void mo9398x6428a58a(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1003, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ጬÇⱥtᦘâ㻲Û㨓f㼹ÁῺà㯔Z㽕è㳻Ù㧬s㫽NᥠJᄒÀᛨðᏅMⅼé㴱úឬlℇþ㣅ù
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9513yhKqkFVOXoB(eventTimeM9666bLdHgwGPDjt, loadEventInfo, mediaLoadData, iOException, z);
            }
        });
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final AnalyticsListener.EventTime m9661xb182ba07() {
        return m9662hKqkFVOXoB(this.f9216RSAaY.m9673RSAaYb());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo9496RSAaYbLdHgwGP(final long j) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1010, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㙠y㶐ÅᵻÃᦢÄⴂïᘏÝ〣h㥾ôᨤK㙰ÏṌÂ㒖qㆇÍ㲁kㄼFὐV㖞çᎻOⶈÕ㔩ØዚXၸÞ㵕ö㟫Ò㒣ä㲇oᲒBᴐí㶽üᇝÎ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9570Cixm(eventTimeM9663ZsNJMlCixm, j);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public final void mo9400Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1002, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㭩Å㫀Ã㻾ÄᎸïឝÝ㗸hဠôᳩK㴬Ï㶗ÂⷍqᑺÍἴkᠾFጻV㲔çⶾOᕜÕ㨕ØᇦX㪤ÞえöḊÒፐä㢧o㠘B㾀íᯇüᶕÎቐÔᙥýᄼRᐯS㜲A
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9527AaYbLdH(eventTimeM9666bLdHgwGPDjt, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo9497qkFVOXoB(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1017, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㿥ñ㚘åベiႱx㸷m㴿Ëᬮë㼏ᓖᚾỦ㻀ᴢ㱠㔶㓣ᵈ㛞ㄶに㿹ᔺぶᜏኰἽᎎሰᬋᵧ㓂ᥛᕾጬⱥ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9553qkFVOXoB(eventTimeM9663ZsNJMlCixm, format, decoderReuseEvaluation);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public final void mo9401sNJMlCixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1027, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㰺bṀÓ㶰L㶓d㡇Hᠴì㣮g㧣w㔽á㣂G㙤PⵧDⵁj㱆Çᑔt
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9560LdHgwGPDjtfZsNJM(eventTimeM9666bLdHgwGPDjt);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo9498ixm(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM9660npuWeUzy = m9660npuWeUzy();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9660npuWeUzy, 1013, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.フÇ㽧tべâᎪÛⲬf㖤ÁὝàᾍZⴣè㶑Ù㺐sᾠNᆩJ㤰ÀᚌðᇣMᗒéᬞúⶋl㡥þႷù㙣òⳊÿ㞷C㭚µ㤫ñ㯉å㴻i
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9552YbLdHgwG(eventTimeM9660npuWeUzy, decoderCounters);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo9499ixm() {
        ((HandlerWrapper) Assertions.m8060lCixm(this.f9214lCixm)).mo8134RSAaYb(new Runnable() { // from class: com.dev47apps.obsdroidcam.ⰫÀ㶭ð㥸Mᛳéᮜú㱶l㯄þ㤜ù㿀òᵚÿ㝥C㟙µᨯñ㛫åᵭiᑰx㹷m㝠Ë㨅ëᮠⴒ㱐㤱ᴔ
            @Override // java.lang.Runnable
            public final void run() {
                this.f22033hKqkFVOX.m9656ixm();
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final void mo9402EcrQTnpuWeUz(int i, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, WebSocketProtocol.CLOSE_NO_STATUS_CODE, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ḇà㷙ZホèṤÙᆫs㝼N㤞JᨎÀᖧð㢆Mᝮéὃú㳾lℳþ㦷ù㶇òቲÿፚC㖸µ㝇ñ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9563zyhKq(eventTimeM9666bLdHgwGPDjt, mediaLoadData);
            }
        });
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final AnalyticsListener.EventTime m9662hKqkFVOXoB(MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m8066oBRSAaY(this.f9217zyhKqkFVO);
        Timeline timelineM9678jtfZsNJMlC = mediaPeriodId == null ? null : this.f9216RSAaY.m9678jtfZsNJMlC(mediaPeriodId);
        if (mediaPeriodId != null && timelineM9678jtfZsNJMlC != null) {
            return m9659vIEcrQTnpuWeUz(timelineM9678jtfZsNJMlC, timelineM9678jtfZsNJMlC.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f9219EcrQTnpuWeUz).f7796ixm, mediaPeriodId);
        }
        int iMo7485ZsNJMlCixm = this.f9217zyhKqkFVO.mo7485ZsNJMlCixm();
        Timeline timelineMo7487OXoBRSAa = this.f9217zyhKqkFVO.mo7487OXoBRSAa();
        if (iMo7485ZsNJMlCixm >= timelineMo7487OXoBRSAa.mo7774EcrQTnpuWeU()) {
            timelineMo7487OXoBRSAa = Timeline.f7788zyhKqkFVOX;
        }
        return m9659vIEcrQTnpuWeUz(timelineMo7487OXoBRSAa, iMo7485ZsNJMlCixm, null);
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public final AnalyticsListener.EventTime m9663ZsNJMlCixm() {
        return m9662hKqkFVOXoB(this.f9216RSAaY.m9676puWeUzyhK());
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final void mo9403YbLdHgwG(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1026, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㤫Å㯉Ã㴻ÄⅥï㫏Ýᘘhữô㩳KᗈÏ㗨ÂᔠqⴊÍផk㖎FᠫVᅂçᅪO㩦ÕᑼØ㝗XᤌÞ㲠öᭉÒ㡛äℜo㪹Bᣧíᓎü㐹Î㡧Ôỉý
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9524EcrQTnpuWeU(eventTimeM9666bLdHgwGPDjt);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final void mo9404YbLdHgw(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1023, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㟱ÉⳌÚㅅz㶱û㕂yဣÅ㪌ÃᩐÄሌïᬠÝ㘡hᑿô㜦KㆨÏょÂᴧqᲖÍ㛳kぁF㫰V㰻çᏘOᬏÕ㺎Ø㺋XᢶÞᶙö
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9515hKqkFVOXoB(eventTimeM9666bLdHgwGPDjt);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo9500puWeUzyhK(final String str, final long j, final long j2) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1008, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ㅼb㦫Ó㗶LᢀdቔHሙì㱺gⲙw㨄áᆪG㥈P㮩DᙤjᨶÇᎀtᚻâẴÛ㬗fᣏÁ㸌àᆇZᏺèⁿÙḼs㠚N㼖JᔽÀ㜽ðᦠMፖéᲤú㯓l
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m9598lCixm(eventTimeM9663ZsNJMlCixm, str, j2, j, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo9501zyhKqkFVOX(final AudioSink.AudioTrackConfig audioTrackConfig) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1031, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.じñごåἀiポxᓩmṟËㄑë㙽㱊ⷞ㡼㱭ⴃ㟰ⳃᾼ㼦ᡞ㙍ᶯᬛ㦥㜘Ễ㔪ᡜ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9519RSAaYb(eventTimeM9663ZsNJMlCixm, audioTrackConfig);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo9502YbLdHgwGPDjtfZsN(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1015, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᅾÁᣨàᨽZ㲀è㱤Ù㨯s㲙N㦐J㬎Àᛙð㰤M㥋éソúᒆlỡþ㑖ù㷖òᑨÿ㲱C㿗µ㹌ñᝧåᇳi㜪xᦧm㧁Ë㤣ë㹥㑦ᇟ㞵
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9580oBRSAaYb(eventTimeM9663ZsNJMlCixm, decoderCounters);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final void mo9405LdHgwGPDjtfZsNJM(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᓨï㛿Ýᗆh㫼ô㾟KトÏ㡎ÂṖq㫆Í㲕kပFᐟV㳇ç㚶O㓀ÕⰄØ㭵XᄏÞ㑡ö㪅Ò㯶äᾪo㽲B
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9533XoBRSAaYbLdHgw(eventTimeM9666bLdHgwGPDjt, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public /* synthetic */ void mo9406ixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        AbstractC2215QTnpuWeUzyh.m25312zyhKqkFVOX(this, i, mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo9503zyhKq(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeM9660npuWeUzy = m9660npuWeUzy();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9660npuWeUzy, 1020, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㻇ÔᐥýᙈRᐨS㰑A㘐Ñኬaᚉêὕã㞨æ㐯Y㢣Ðㅲb
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9530VOXoBRSAa(eventTimeM9660npuWeUzy, decoderCounters);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo9504jtfZsNJMlC(final String str, final long j, final long j2) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1016, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㱥ÜᢻÆ㔉ª㙖º㛕E㔼c㺮r㟊îᩓQᔁø㻨Tᆙn㑪Ìᾈp㵥u㒊W㘉õ㹍e
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m9610XoBRSAaYbLdHgw(eventTimeM9663ZsNJMlCixm, str, j2, j, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter.EventListener
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo9664xm(final int i, final long j, final long j2) {
        final AnalyticsListener.EventTime eventTimeM9658xb6ca75cb = m9658xb6ca75cb();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9658xb6ca75cb, 1006, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㦞áဘG㯙P㟠Dᦒj㽎Çᩅt㛗âケÛოf㒓Á㳘àᓮZᄰèㄕÙᶁs㣼N㧀JⰘÀ㧐ðⱜM㷟é㕢úṳlᜭþₚù
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9576jtfZsNJMlC(eventTimeM9658xb6ca75cb, i, j, j2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo9505qkFVOXoBRSAaY(final String str) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1012, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ゲÒㆶäᳬo㖷B㵴íᐞü㝐ÎჷÔⷁýᙶR㡺SᖩAὄÑ㠵aᐜê㔸ãᎧæ㿇Y㦒ÐᛛbᓒÓᣜLᑴd㮜H㨁ìᢓgእwᲣáᤑGញP㞋DⰸjⵖÇ㻤t
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9565jtfZsNJMlC(eventTimeM9663ZsNJMlCixm, str);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo9506OXoBRSAaYbL(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1030, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ₒfᯅÁዠàጟZ㺖è㧅ÙᡅsạN㬲J㼩ÀⱄðⲊM
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9521x30d4d93a(eventTimeM9663ZsNJMlCixm, exc);
            }
        });
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public final void m9665oBRSAaYbLdHgwGPDj(AnalyticsListener.EventTime eventTime, int i, ListenerSet.Event event) {
        this.f9220LdHgwGPDjtfZsNJM.put(i, eventTime);
        this.f9221jtfZsNJMlC.m8154YbLdHgwGPDjtfZsN(i, event);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo9507zyhKqkFVOX(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1029, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.㬩xኚmማË㪍ëᖃ㔨㟝㺱㪉㸠㚩ⱍロⲑℴᒰ㱾ⅶ㣢ὑ㼅ᄪ㵓ⵚ㐶ᐛぉፆἡⷋ㻇ᐥ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9534zyhKqkFVO(eventTimeM9663ZsNJMlCixm, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo9508oBRSAaY(final String str) {
        final AnalyticsListener.EventTime eventTimeM9663ZsNJMlCixm = m9663ZsNJMlCixm();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9663ZsNJMlCixm, 1019, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᱍïᮈÝ々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘä
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9555puWeUzyhK(eventTimeM9663ZsNJMlCixm, str);
            }
        });
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final AnalyticsListener.EventTime m9666bLdHgwGPDjt(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m8066oBRSAaY(this.f9217zyhKqkFVO);
        if (mediaPeriodId != null) {
            return this.f9216RSAaY.m9678jtfZsNJMlC(mediaPeriodId) != null ? m9662hKqkFVOXoB(mediaPeriodId) : m9659vIEcrQTnpuWeUz(Timeline.f7788zyhKqkFVOX, i, mediaPeriodId);
        }
        Timeline timelineMo7487OXoBRSAa = this.f9217zyhKqkFVO.mo7487OXoBRSAa();
        if (i >= timelineMo7487OXoBRSAa.mo7774EcrQTnpuWeU()) {
            timelineMo7487OXoBRSAa = Timeline.f7788zyhKqkFVOX;
        }
        return m9659vIEcrQTnpuWeUz(timelineMo7487OXoBRSAa, i, null);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo9407Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, final int i2) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1022, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ᶸîခQ㽊ø㽺T㲑n㼡Ìᨕp㮬uᔛW㲢õኇeḘU㔬È㲺ÉᎤÚᐈzᐌû㯪y㻞ÅᵒÃ㪶ÄၻïῐÝ㜤h㻌ô㚽K㖟ÏᡖÂᾙq
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m9611NJMlC(eventTimeM9666bLdHgwGPDjt, i2, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final void mo9408jtfZsNJMlC(int i, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeM9666bLdHgwGPDjt = m9666bLdHgwGPDjt(i, mediaPeriodId);
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9666bLdHgwGPDjt, 1004, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ㆎÂⱌq㮭Í㮙k㶥F㰔V㰲ç㘞OᔸÕ㕃ØᲙX㴌Þ
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9544Cixm(eventTimeM9666bLdHgwGPDjt, mediaLoadData);
            }
        });
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final AnalyticsListener.EventTime m9667VOXoBRSAa(PlaybackException playbackException) {
        MediaSource.MediaPeriodId mediaPeriodId;
        return (!(playbackException instanceof ExoPlaybackException) || (mediaPeriodId = ((ExoPlaybackException) playbackException).f8811YbLdHgw) == null) ? m9661xb182ba07() : m9662hKqkFVOXoB(mediaPeriodId);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(final Player.PositionInfo positionInfo, final Player.PositionInfo positionInfo2, final int i) {
        if (i == 1) {
            this.f9218ZsNJMlCixm = false;
        }
        this.f9216RSAaY.m9674fZsNJMl((Player) Assertions.m8066oBRSAaY(this.f9217zyhKqkFVO));
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 11, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ⶩã㨌æ㾚Y㝎Ð㵋bᾛÓⰊL㕎d㣌HᏬìᆃgṵwⴶá㶯G㷊PᗨD㝧j㻋Çᮟt㻫âᬧÛḪfḽÁᴇàㇱZᾢè
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                DefaultAnalyticsCollector.m9614eUzyhK(eventTimeM9661xb182ba07, i, positionInfo, positionInfo2, (AnalyticsListener) obj);
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public void onCues(final CueGroup cueGroup) {
        final AnalyticsListener.EventTime eventTimeM9661xb182ba07 = m9661xb182ba07();
        m9665oBRSAaYbLdHgwGPDj(eventTimeM9661xb182ba07, 27, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ὼÀ㹐ð㺻M㐨éẢúဏl㯖þἨùᏫò㿧ÿㇲC㾄µ㫴ñᜟåⷔi㤹xၵm㩝Ë㓘ëጾ㤌Ⲏᕊᇥᆛ㙅
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((AnalyticsListener) obj).mo9523xb13f1487(eventTimeM9661xb182ba07, cueGroup);
            }
        });
    }
}
