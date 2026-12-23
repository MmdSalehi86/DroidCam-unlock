package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MaskingMediaPeriod;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.upstream.Allocator;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.dev47apps.obsdroidcam.AbstractC2215QTnpuWeUzyh;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class MediaSourceList {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public TransferListener f9086DjtfZs;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final HandlerWrapper f9089lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final AnalyticsCollector f9091puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final PlayerId f9092zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f9093YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final MediaSourceListInfoRefreshListener f9096oBRSAaY;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ShuffleOrder f9088fZsNJMl = new ShuffleOrder.DefaultShuffleOrder(0);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final IdentityHashMap f9090ixm = new IdentityHashMap();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f9087RSAaYb = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f9085EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final HashMap f9094jtfZsNJMlC = new HashMap();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Set f9095qkFVOXoBRSAaY = new HashSet();

    public final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final MediaSourceHolder f9098hKqkFVOX;

        public ForwardingEventListener(MediaSourceHolder mediaSourceHolder) {
            this.f9098hKqkFVOX = mediaSourceHolder;
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
        public void mo9395vIEcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11624hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9395vIEcrQTnpuWeU(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public void mo9396EcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11620hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9396EcrQTnpuWeU(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public void mo9397zyhKqkFVO(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11641hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9397zyhKqkFVO(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public void mo9398x6428a58a(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11691hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9398x6428a58a(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData, iOException, z);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public final Pair m9399YbLdHgwGPDjtfZsN(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodId2 = null;
            if (mediaPeriodId != null) {
                MediaSource.MediaPeriodId mediaPeriodIdM9360zyhKq = MediaSourceList.m9360zyhKq(this.f9098hKqkFVOX, mediaPeriodId);
                if (mediaPeriodIdM9360zyhKq == null) {
                    return null;
                }
                mediaPeriodId2 = mediaPeriodIdM9360zyhKq;
            }
            return Pair.create(Integer.valueOf(MediaSourceList.m9355DjtfZsNJMl(this.f9098hKqkFVOX, i)), mediaPeriodId2);
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
        public void mo9400Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11664hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9400Cixm(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public void mo9401sNJMlCixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11656hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9401sNJMlCixm(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public void mo9402EcrQTnpuWeUz(int i, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11636hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9402EcrQTnpuWeUz(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) Assertions.m8066oBRSAaY((MediaSource.MediaPeriodId) pair.second), mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public void mo9403YbLdHgwG(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11647hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9403YbLdHgwG(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public void mo9404YbLdHgw(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11649hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9404YbLdHgw(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public void mo9405LdHgwGPDjtfZsNJM(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11628hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9405LdHgwGPDjtfZsNJM(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public /* synthetic */ void mo9406ixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC2215QTnpuWeUzyh.m25312zyhKqkFVOX(this, i, mediaPeriodId);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public void mo9407Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, final int i2) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11652hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9407Cixm(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, i2);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public void mo9408jtfZsNJMlC(int i, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
            final Pair pairM9399YbLdHgwGPDjtfZsN = m9399YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (pairM9399YbLdHgwGPDjtfZsN != null) {
                MediaSourceList.this.f9089lCixm.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f11685hKqkFVOX;
                        Pair pair = pairM9399YbLdHgwGPDjtfZsN;
                        MediaSourceList.this.f9091puWeUzyhK.mo9408jtfZsNJMlC(((Integer) pair.first).intValue(), (MediaSource.MediaPeriodId) pair.second, mediaLoadData);
                    }
                });
            }
        }
    }

    public static final class MediaSourceAndListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final MediaSource.MediaSourceCaller f9099EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ForwardingEventListener f9100ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaSource f9101zyhKqkFVOX;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, ForwardingEventListener forwardingEventListener) {
            this.f9101zyhKqkFVOX = mediaSource;
            this.f9099EcrQTnpuWeUzy = mediaSourceCaller;
            this.f9100ixm = forwardingEventListener;
        }
    }

    public static final class MediaSourceHolder implements MediaSourceInfoHolder {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f9103RSAaYb;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MaskingMediaSource f9105zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f9106oBRSAaY;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final List f9104ixm = new ArrayList();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Object f9102EcrQTnpuWeUzy = new Object();

        public MediaSourceHolder(MediaSource mediaSource, boolean z) {
            this.f9105zyhKqkFVOX = new MaskingMediaSource(mediaSource, z);
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public Timeline mo9107EcrQTnpuWeUzy() {
            return this.f9105zyhKqkFVOX.m10922lCixm();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m9409ixm(int i) {
            this.f9103RSAaYb = i;
            this.f9106oBRSAaY = false;
            this.f9104ixm.clear();
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Object mo9109zyhKqkFVOX() {
            return this.f9102EcrQTnpuWeUzy;
        }
    }

    public interface MediaSourceListInfoRefreshListener {
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo9188ixm();
    }

    public MediaSourceList(MediaSourceListInfoRefreshListener mediaSourceListInfoRefreshListener, AnalyticsCollector analyticsCollector, HandlerWrapper handlerWrapper, PlayerId playerId) {
        this.f9092zyhKqkFVOX = playerId;
        this.f9096oBRSAaY = mediaSourceListInfoRefreshListener;
        this.f9091puWeUzyhK = analyticsCollector;
        this.f9089lCixm = handlerWrapper;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static Object m9354EcrQTnpuWeU(MediaSourceHolder mediaSourceHolder, Object obj) {
        return AbstractConcatenatedTimeline.m8821hKqkFVOX(mediaSourceHolder.f9102EcrQTnpuWeUzy, obj);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int m9355DjtfZsNJMl(MediaSourceHolder mediaSourceHolder, int i) {
        return i + mediaSourceHolder.f9103RSAaYb;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Object m9356RSAaYbLdHgwGP(Object obj) {
        return AbstractConcatenatedTimeline.m8819sNJMlCixm(obj);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static Object m9357qkFVOXoB(Object obj) {
        return AbstractConcatenatedTimeline.m8820xm(obj);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static MediaSource.MediaPeriodId m9360zyhKq(MediaSourceHolder mediaSourceHolder, MediaSource.MediaPeriodId mediaPeriodId) {
        for (int i = 0; i < mediaSourceHolder.f9104ixm.size(); i++) {
            if (((MediaSource.MediaPeriodId) mediaSourceHolder.f9104ixm.get(i)).f10406RSAaYb == mediaPeriodId.f10406RSAaYb) {
                return mediaPeriodId.m10937zyhKqkFVOX(m9354EcrQTnpuWeU(mediaSourceHolder, mediaPeriodId.f10408zyhKqkFVOX));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m9362DjtfZs(MediaSourceHolder mediaSourceHolder) {
        this.f9095qkFVOXoBRSAaY.add(mediaSourceHolder);
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) this.f9094jtfZsNJMlC.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.f9101zyhKqkFVOX.mo10751AaYbLdHgwGPDjtfZ(mediaSourceAndListener.f9099EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m9363fZsNJMl(MediaSourceHolder mediaSourceHolder) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) this.f9094jtfZsNJMlC.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.f9101zyhKqkFVOX.mo10748Cixm(mediaSourceAndListener.f9099EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Timeline m9364lCixm() {
        if (this.f9085EcrQTnpuWeUzy.isEmpty()) {
            return Timeline.f7788zyhKqkFVOX;
        }
        int iMo7774EcrQTnpuWeU = 0;
        for (int i = 0; i < this.f9085EcrQTnpuWeUzy.size(); i++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f9085EcrQTnpuWeUzy.get(i);
            mediaSourceHolder.f9103RSAaYb = iMo7774EcrQTnpuWeU;
            iMo7774EcrQTnpuWeU += mediaSourceHolder.f9105zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU();
        }
        return new PlaylistTimeline(this.f9085EcrQTnpuWeUzy, this.f9088fZsNJMl);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Timeline m9365VOXoBRSAa(int i, int i2, ShuffleOrder shuffleOrder) {
        Assertions.m8063zyhKqkFVOX(i >= 0 && i <= i2 && i2 <= m9379OXoBRSAaYbL());
        this.f9088fZsNJMl = shuffleOrder;
        m9366RSAaY(i, i2);
        return m9364lCixm();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m9366RSAaY(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f9085EcrQTnpuWeUzy.remove(i3);
            this.f9087RSAaYb.remove(mediaSourceHolder.f9102EcrQTnpuWeUzy);
            m9378qkFVOXoBRSAaY(i3, -mediaSourceHolder.f9105zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU());
            mediaSourceHolder.f9106oBRSAaY = true;
            if (this.f9093YbLdHgwGPDjtfZsN) {
                m9368lCixm(mediaSourceHolder);
            }
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Timeline m9367zyhKqkFVO(int i, int i2, List list) {
        Assertions.m8063zyhKqkFVOX(i >= 0 && i <= i2 && i2 <= m9379OXoBRSAaYbL());
        Assertions.m8063zyhKqkFVOX(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((MediaSourceHolder) this.f9085EcrQTnpuWeUzy.get(i3)).f9105zyhKqkFVOX.mo10758hKqkFVOX((MediaItem) list.get(i3 - i));
        }
        return m9364lCixm();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m9368lCixm(MediaSourceHolder mediaSourceHolder) {
        if (mediaSourceHolder.f9106oBRSAaY && mediaSourceHolder.f9104ixm.isEmpty()) {
            MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m8066oBRSAaY((MediaSourceAndListener) this.f9094jtfZsNJMlC.remove(mediaSourceHolder));
            mediaSourceAndListener.f9101zyhKqkFVOX.mo10746ZsNJMlCixm(mediaSourceAndListener.f9099EcrQTnpuWeUzy);
            mediaSourceAndListener.f9101zyhKqkFVOX.mo10743RSAaY(mediaSourceAndListener.f9100ixm);
            mediaSourceAndListener.f9101zyhKqkFVOX.mo10755Cixm(mediaSourceAndListener.f9100ixm);
            this.f9095qkFVOXoBRSAaY.remove(mediaSourceHolder);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m9369sNJMlCixm(TransferListener transferListener) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f9093YbLdHgwGPDjtfZsN);
        this.f9086DjtfZs = transferListener;
        for (int i = 0; i < this.f9085EcrQTnpuWeUzy.size(); i++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f9085EcrQTnpuWeUzy.get(i);
            m9375AaYbLdHgwGPDjtfZ(mediaSourceHolder);
            this.f9095qkFVOXoBRSAaY.add(mediaSourceHolder);
        }
        this.f9093YbLdHgwGPDjtfZsN = true;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m9370ixm() {
        return this.f9093YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m9371EcrQTnpuWeUz(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m8066oBRSAaY((MediaSourceHolder) this.f9090ixm.remove(mediaPeriod));
        mediaSourceHolder.f9105zyhKqkFVOX.mo10793tfZsNJMlCixm(mediaPeriod);
        mediaSourceHolder.f9104ixm.remove(((MaskingMediaPeriod) mediaPeriod).f10379hKqkFVOX);
        if (!this.f9090ixm.isEmpty()) {
            m9373YbLdHgwGPDjtfZsN();
        }
        m9368lCixm(mediaSourceHolder);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public MediaPeriod m9372puWeUzyhK(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        Object objM9356RSAaYbLdHgwGP = m9356RSAaYbLdHgwGP(mediaPeriodId.f10408zyhKqkFVOX);
        MediaSource.MediaPeriodId mediaPeriodIdM10937zyhKqkFVOX = mediaPeriodId.m10937zyhKqkFVOX(m9357qkFVOXoB(mediaPeriodId.f10408zyhKqkFVOX));
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m8066oBRSAaY((MediaSourceHolder) this.f9087RSAaYb.get(objM9356RSAaYbLdHgwGP));
        m9362DjtfZs(mediaSourceHolder);
        mediaSourceHolder.f9104ixm.add(mediaPeriodIdM10937zyhKqkFVOX);
        MaskingMediaPeriod maskingMediaPeriodMo10791XoBRSAaYbLdHgw = mediaSourceHolder.f9105zyhKqkFVOX.mo10791XoBRSAaYbLdHgw(mediaPeriodIdM10937zyhKqkFVOX, allocator, j);
        this.f9090ixm.put(maskingMediaPeriodMo10791XoBRSAaYbLdHgw, mediaSourceHolder);
        m9373YbLdHgwGPDjtfZsN();
        return maskingMediaPeriodMo10791XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m9373YbLdHgwGPDjtfZsN() {
        Iterator it = this.f9095qkFVOXoBRSAaY.iterator();
        while (it.hasNext()) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) it.next();
            if (mediaSourceHolder.f9104ixm.isEmpty()) {
                m9363fZsNJMl(mediaSourceHolder);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Timeline m9374LdHgwGPDjtfZsNJM(List list, ShuffleOrder shuffleOrder) {
        m9366RSAaY(0, this.f9085EcrQTnpuWeUzy.size());
        return m9376jtfZsNJMlC(this.f9085EcrQTnpuWeUzy.size(), list, shuffleOrder);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m9375AaYbLdHgwGPDjtfZ(MediaSourceHolder mediaSourceHolder) {
        MaskingMediaSource maskingMediaSource = mediaSourceHolder.f9105zyhKqkFVOX;
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: androidx.media3.exoplayer.Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽
            @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
            /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
            public final void mo9416LdHgwGPDjtfZ(MediaSource mediaSource, Timeline timeline) {
                this.f11657hKqkFVOX.f9096oBRSAaY.mo9188ixm();
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(mediaSourceHolder);
        this.f9094jtfZsNJMlC.put(mediaSourceHolder, new MediaSourceAndListener(maskingMediaSource, mediaSourceCaller, forwardingEventListener));
        maskingMediaSource.mo10752xm(Util.m8396LdHgwGPDjtfZsNJM(), forwardingEventListener);
        maskingMediaSource.mo10747YbLdHgwGPDjtfZsN(Util.m8396LdHgwGPDjtfZsNJM(), forwardingEventListener);
        maskingMediaSource.mo10738(mediaSourceCaller, this.f9086DjtfZs, this.f9092zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Timeline m9376jtfZsNJMlC(int i, List list, ShuffleOrder shuffleOrder) {
        if (!list.isEmpty()) {
            this.f9088fZsNJMl = shuffleOrder;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) list.get(i2 - i);
                if (i2 > 0) {
                    MediaSourceHolder mediaSourceHolder2 = (MediaSourceHolder) this.f9085EcrQTnpuWeUzy.get(i2 - 1);
                    mediaSourceHolder.m9409ixm(mediaSourceHolder2.f9103RSAaYb + mediaSourceHolder2.f9105zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU());
                } else {
                    mediaSourceHolder.m9409ixm(0);
                }
                m9378qkFVOXoBRSAaY(i2, mediaSourceHolder.f9105zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU());
                this.f9085EcrQTnpuWeUzy.add(i2, mediaSourceHolder);
                this.f9087RSAaYb.put(mediaSourceHolder.f9102EcrQTnpuWeUzy, mediaSourceHolder);
                if (this.f9093YbLdHgwGPDjtfZsN) {
                    m9375AaYbLdHgwGPDjtfZ(mediaSourceHolder);
                    if (this.f9090ixm.isEmpty()) {
                        this.f9095qkFVOXoBRSAaY.add(mediaSourceHolder);
                    } else {
                        m9363fZsNJMl(mediaSourceHolder);
                    }
                }
            }
        }
        return m9364lCixm();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Timeline m9377xm(int i, int i2, int i3, ShuffleOrder shuffleOrder) {
        Assertions.m8063zyhKqkFVOX(i >= 0 && i <= i2 && i2 <= m9379OXoBRSAaYbL() && i3 >= 0);
        this.f9088fZsNJMl = shuffleOrder;
        if (i == i2 || i == i3) {
            return m9364lCixm();
        }
        int iMin = Math.min(i, i3);
        int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int iMo7774EcrQTnpuWeU = ((MediaSourceHolder) this.f9085EcrQTnpuWeUzy.get(iMin)).f9103RSAaYb;
        Util.m8427x9b5a29ab(this.f9085EcrQTnpuWeUzy, i, i2, i3);
        while (iMin <= iMax) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f9085EcrQTnpuWeUzy.get(iMin);
            mediaSourceHolder.f9103RSAaYb = iMo7774EcrQTnpuWeU;
            iMo7774EcrQTnpuWeU += mediaSourceHolder.f9105zyhKqkFVOX.m10922lCixm().mo7774EcrQTnpuWeU();
            iMin++;
        }
        return m9364lCixm();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m9378qkFVOXoBRSAaY(int i, int i2) {
        while (i < this.f9085EcrQTnpuWeUzy.size()) {
            ((MediaSourceHolder) this.f9085EcrQTnpuWeUzy.get(i)).f9103RSAaYb += i2;
            i++;
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int m9379OXoBRSAaYbL() {
        return this.f9085EcrQTnpuWeUzy.size();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ShuffleOrder m9380zyhKqkFVOX() {
        return this.f9088fZsNJMl;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Timeline m9381jtfZsNJMlC(ShuffleOrder shuffleOrder) {
        int iM9379OXoBRSAaYbL = m9379OXoBRSAaYbL();
        if (shuffleOrder.getLength() != iM9379OXoBRSAaYbL) {
            shuffleOrder = shuffleOrder.mo11120qkFVOXoBRSAaY().mo11121oBRSAaY(0, iM9379OXoBRSAaYbL);
        }
        this.f9088fZsNJMl = shuffleOrder;
        return m9364lCixm();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m9382hKqkFVOX() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f9094jtfZsNJMlC.values()) {
            try {
                mediaSourceAndListener.f9101zyhKqkFVOX.mo10746ZsNJMlCixm(mediaSourceAndListener.f9099EcrQTnpuWeUzy);
            } catch (RuntimeException e) {
                Log.m8163RSAaYb("MediaSourceList", heJnkK.zoaolHBrAC, e);
            }
            mediaSourceAndListener.f9101zyhKqkFVOX.mo10743RSAaY(mediaSourceAndListener.f9100ixm);
            mediaSourceAndListener.f9101zyhKqkFVOX.mo10755Cixm(mediaSourceAndListener.f9100ixm);
        }
        this.f9094jtfZsNJMlC.clear();
        this.f9095qkFVOXoBRSAaY.clear();
        this.f9093YbLdHgwGPDjtfZsN = false;
    }
}
