package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.AbstractC2215QTnpuWeUzyh;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class CompositeMediaSource<T> extends BaseMediaSource {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final HashMap f10240lCixm = new HashMap();

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public TransferListener f10241EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Handler f10242ZsNJMlCixm;

    public final class ForwardingEventListener implements MediaSourceEventListener, DrmSessionEventListener {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public DrmSessionEventListener.EventDispatcher f10243VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public MediaSourceEventListener.EventDispatcher f10245EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Object f10246hKqkFVOX;

        public ForwardingEventListener(Object obj) {
            this.f10245EcrQTnpuWeUz = CompositeMediaSource.this.m10741Cixm(null);
            this.f10243VOXoBRSAa = CompositeMediaSource.this.m10745SAaYbLdH(null);
            this.f10246hKqkFVOX = obj;
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
        public void mo9395vIEcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10243VOXoBRSAa.m10207DjtfZs(exc);
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
        public void mo9396EcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10245EcrQTnpuWeUz.m10958OXoBRSAaYbL(loadEventInfo, m10804AaYbLdHgwGPDjtfZ(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
        public void mo9397zyhKqkFVO(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10243VOXoBRSAa.m10208fZsNJMl();
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
        public void mo9398x6428a58a(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10245EcrQTnpuWeUz.m10946EcrQTnpuWeU(loadEventInfo, m10804AaYbLdHgwGPDjtfZ(mediaLoadData, mediaPeriodId), iOException, z);
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
        public void mo9400Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10245EcrQTnpuWeUz.m10954YbLdHgwGPDjtfZsN(loadEventInfo, m10804AaYbLdHgwGPDjtfZ(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
        public void mo9401sNJMlCixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10243VOXoBRSAa.m10211qkFVOXoB();
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
        public void mo9402EcrQTnpuWeUz(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10245EcrQTnpuWeUz.m10948lCixm(m10804AaYbLdHgwGPDjtfZ(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
        public void mo9403YbLdHgwG(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10243VOXoBRSAa.m10209lCixm();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
        public void mo9404YbLdHgw(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10243VOXoBRSAa.m10212puWeUzyhK();
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
        public void mo9405LdHgwGPDjtfZsNJM(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10245EcrQTnpuWeUz.m10951qkFVOXoB(loadEventInfo, m10804AaYbLdHgwGPDjtfZ(mediaLoadData, mediaPeriodId));
            }
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
        public /* synthetic */ void mo9406ixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC2215QTnpuWeUzyh.m25312zyhKqkFVOX(this, i, mediaPeriodId);
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public final MediaLoadData m10804AaYbLdHgwGPDjtfZ(MediaLoadData mediaLoadData, MediaSource.MediaPeriodId mediaPeriodId) {
            long jMo10799HgwGPDjtf = CompositeMediaSource.this.mo10799HgwGPDjtf(this.f10246hKqkFVOX, mediaLoadData.f10396jtfZsNJMlC, mediaPeriodId);
            long jMo10799HgwGPDjtf2 = CompositeMediaSource.this.mo10799HgwGPDjtf(this.f10246hKqkFVOX, mediaLoadData.f10397qkFVOXoBRSAaY, mediaPeriodId);
            return (jMo10799HgwGPDjtf == mediaLoadData.f10396jtfZsNJMlC && jMo10799HgwGPDjtf2 == mediaLoadData.f10397qkFVOXoBRSAaY) ? mediaLoadData : new MediaLoadData(mediaLoadData.f10395zyhKqkFVOX, mediaLoadData.f10392EcrQTnpuWeUzy, mediaLoadData.f10394ixm, mediaLoadData.f10393RSAaYb, mediaLoadData.f10398oBRSAaY, jMo10799HgwGPDjtf, jMo10799HgwGPDjtf2);
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public final boolean m10805xm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            MediaSource.MediaPeriodId mediaPeriodIdMo10801sNJMlC;
            if (mediaPeriodId != null) {
                mediaPeriodIdMo10801sNJMlC = CompositeMediaSource.this.mo10801sNJMlC(this.f10246hKqkFVOX, mediaPeriodId);
                if (mediaPeriodIdMo10801sNJMlC == null) {
                    return false;
                }
            } else {
                mediaPeriodIdMo10801sNJMlC = null;
            }
            int iMo10803oBRSAaYbLdHgwGPD = CompositeMediaSource.this.mo10803oBRSAaYbLdHgwGPD(this.f10246hKqkFVOX, i);
            MediaSourceEventListener.EventDispatcher eventDispatcher = this.f10245EcrQTnpuWeUz;
            if (eventDispatcher.f10412zyhKqkFVOX != iMo10803oBRSAaYbLdHgwGPD || !Util.m8380ixm(eventDispatcher.f10410EcrQTnpuWeUzy, mediaPeriodIdMo10801sNJMlC)) {
                this.f10245EcrQTnpuWeUz = CompositeMediaSource.this.m10749zyhK(iMo10803oBRSAaYbLdHgwGPD, mediaPeriodIdMo10801sNJMlC);
            }
            DrmSessionEventListener.EventDispatcher eventDispatcher2 = this.f10243VOXoBRSAa;
            if (eventDispatcher2.f9795zyhKqkFVOX == iMo10803oBRSAaYbLdHgwGPD && Util.m8380ixm(eventDispatcher2.f9793EcrQTnpuWeUzy, mediaPeriodIdMo10801sNJMlC)) {
                return true;
            }
            this.f10243VOXoBRSAa = CompositeMediaSource.this.m10750MlCixm(iMo10803oBRSAaYbLdHgwGPD, mediaPeriodIdMo10801sNJMlC);
            return true;
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
        public void mo9407Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10243VOXoBRSAa.m10213YbLdHgwGPDjtfZsN(i2);
            }
        }

        @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
        public void mo9408jtfZsNJMlC(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            if (m10805xm(i, mediaPeriodId)) {
                this.f10245EcrQTnpuWeUz.m10947lCixm(m10804AaYbLdHgwGPDjtfZ(mediaLoadData, mediaPeriodId));
            }
        }
    }

    public static final class MediaSourceAndListener<T> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final MediaSource.MediaSourceCaller f10247EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ForwardingEventListener f10248ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaSource f10249zyhKqkFVOX;

        public MediaSourceAndListener(MediaSource mediaSource, MediaSource.MediaSourceCaller mediaSourceCaller, ForwardingEventListener forwardingEventListener) {
            this.f10249zyhKqkFVOX = mediaSource;
            this.f10247EcrQTnpuWeUzy = mediaSourceCaller;
            this.f10248ixm = forwardingEventListener;
        }
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m10796yhKqkFVOX(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m8066oBRSAaY((MediaSourceAndListener) this.f10240lCixm.remove(obj));
        mediaSourceAndListener.f10249zyhKqkFVOX.mo10746ZsNJMlCixm(mediaSourceAndListener.f10247EcrQTnpuWeUzy);
        mediaSourceAndListener.f10249zyhKqkFVOX.mo10743RSAaY(mediaSourceAndListener.f10248ixm);
        mediaSourceAndListener.f10249zyhKqkFVOX.mo10755Cixm(mediaSourceAndListener.f10248ixm);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public void mo10735RSAaYbLdHg() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f10240lCixm.values()) {
            mediaSourceAndListener.f10249zyhKqkFVOX.mo10748Cixm(mediaSourceAndListener.f10247EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public abstract void mo10797yhKqkFVOXoB(Object obj, MediaSource mediaSource, Timeline timeline);

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m10798fZsNJMlCixm(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m8066oBRSAaY((MediaSourceAndListener) this.f10240lCixm.get(obj));
        mediaSourceAndListener.f10249zyhKqkFVOX.mo10751AaYbLdHgwGPDjtfZ(mediaSourceAndListener.f10247EcrQTnpuWeUzy);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public void mo10789OXoBRS() {
        Iterator it = this.f10240lCixm.values().iterator();
        while (it.hasNext()) {
            ((MediaSourceAndListener) it.next()).f10249zyhKqkFVOX.mo10789OXoBRS();
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f10240lCixm.values()) {
            mediaSourceAndListener.f10249zyhKqkFVOX.mo10746ZsNJMlCixm(mediaSourceAndListener.f10247EcrQTnpuWeUzy);
            mediaSourceAndListener.f10249zyhKqkFVOX.mo10743RSAaY(mediaSourceAndListener.f10248ixm);
            mediaSourceAndListener.f10249zyhKqkFVOX.mo10755Cixm(mediaSourceAndListener.f10248ixm);
        }
        this.f10240lCixm.clear();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public void mo10744kFVOXoBRSAaY() {
        for (MediaSourceAndListener mediaSourceAndListener : this.f10240lCixm.values()) {
            mediaSourceAndListener.f10249zyhKqkFVOX.mo10751AaYbLdHgwGPDjtfZ(mediaSourceAndListener.f10247EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public long mo10799HgwGPDjtf(Object obj, long j, MediaSource.MediaPeriodId mediaPeriodId) {
        return j;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m10800qkFVOXoB(Object obj) {
        MediaSourceAndListener mediaSourceAndListener = (MediaSourceAndListener) Assertions.m8066oBRSAaY((MediaSourceAndListener) this.f10240lCixm.get(obj));
        mediaSourceAndListener.f10249zyhKqkFVOX.mo10748Cixm(mediaSourceAndListener.f10247EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public MediaSource.MediaPeriodId mo10801sNJMlC(Object obj, MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m10802Cixm(final Object obj, MediaSource mediaSource) {
        Assertions.m8063zyhKqkFVOX(!this.f10240lCixm.containsKey(obj));
        MediaSource.MediaSourceCaller mediaSourceCaller = new MediaSource.MediaSourceCaller() { // from class: com.dev47apps.obsdroidcam.ᓜy㰺ÅṀÃ㶰Ä㶓ï㡇Ýᠴh㣮ô㧣K㔽Ï㣂Â㙤qⵧÍⵁk㱆FᑔVᝋçᴁOᨃÕᦫØ㼠XᄋÞ㤡ö
            @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
            /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
            public final void mo9416LdHgwGPDjtfZ(MediaSource mediaSource2, Timeline timeline) {
                this.f20866hKqkFVOX.mo10797yhKqkFVOXoB(obj, mediaSource2, timeline);
            }
        };
        ForwardingEventListener forwardingEventListener = new ForwardingEventListener(obj);
        this.f10240lCixm.put(obj, new MediaSourceAndListener(mediaSource, mediaSourceCaller, forwardingEventListener));
        mediaSource.mo10752xm((Handler) Assertions.m8066oBRSAaY(this.f10242ZsNJMlCixm), forwardingEventListener);
        mediaSource.mo10747YbLdHgwGPDjtfZsN((Handler) Assertions.m8066oBRSAaY(this.f10242ZsNJMlCixm), forwardingEventListener);
        mediaSource.mo10738(mediaSourceCaller, this.f10241EcrQTnpuWeU, m10753JMlC());
        if (m10737EcrQTnpuW()) {
            return;
        }
        mediaSource.mo10748Cixm(mediaSourceCaller);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public int mo10803oBRSAaYbLdHgwGPD(Object obj, int i) {
        return i;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public void mo10757jtfZsNJMl(TransferListener transferListener) {
        this.f10241EcrQTnpuWeU = transferListener;
        this.f10242ZsNJMlCixm = Util.m8342VOXoBRSAa();
    }
}
