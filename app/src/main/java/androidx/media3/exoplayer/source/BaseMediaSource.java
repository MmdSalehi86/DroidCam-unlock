package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import com.dev47apps.obsdroidcam.P7;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseMediaSource implements MediaSource {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public PlayerId f10206zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Looper f10208LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Timeline f10209jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ArrayList f10210hKqkFVOX = new ArrayList(1);

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final HashSet f10207EcrQTnpuWeUz = new HashSet(1);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher f10204VOXoBRSAa = new MediaSourceEventListener.EventDispatcher();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher f10205RSAaY = new DrmSessionEventListener.EventDispatcher();

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public void mo10735RSAaYbLdHg() {
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean m10736hKqkFVOXoB() {
        return !this.f10210hKqkFVOX.isEmpty();
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final boolean m10737EcrQTnpuW() {
        return !this.f10207EcrQTnpuWeUz.isEmpty();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void mo10738(MediaSource.MediaSourceCaller mediaSourceCaller, TransferListener transferListener, PlayerId playerId) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f10208LdHgwGPDjtfZsNJM;
        Assertions.m8063zyhKqkFVOX(looper == null || looper == looperMyLooper);
        this.f10206zyhKqkFVO = playerId;
        Timeline timeline = this.f10209jtfZsNJMlC;
        this.f10210hKqkFVOX.add(mediaSourceCaller);
        if (this.f10208LdHgwGPDjtfZsNJM == null) {
            this.f10208LdHgwGPDjtfZsNJM = looperMyLooper;
            this.f10207EcrQTnpuWeUz.add(mediaSourceCaller);
            mo10757jtfZsNJMl(transferListener);
        } else if (timeline != null) {
            mo10751AaYbLdHgwGPDjtfZ(mediaSourceCaller);
            mediaSourceCaller.mo9416LdHgwGPDjtfZ(this, timeline);
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m10739x30d4d93a(Timeline timeline) {
        this.f10209jtfZsNJMlC = timeline;
        ArrayList arrayList = this.f10210hKqkFVOX;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((MediaSource.MediaSourceCaller) obj).mo9416LdHgwGPDjtfZ(this, timeline);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public /* synthetic */ boolean mo10740xb13f1487() {
        return P7.m18424EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher m10741Cixm(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f10204VOXoBRSAa.m10956xm(0, mediaPeriodId);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public abstract void mo10742AaYbLdH();

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void mo10743RSAaY(MediaSourceEventListener mediaSourceEventListener) {
        this.f10204VOXoBRSAa.m10949DjtfZsNJMl(mediaSourceEventListener);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public void mo10744kFVOXoBRSAaY() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher m10745SAaYbLdH(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f10205RSAaY.m10210RSAaYbLdHgwGP(0, mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void mo10746ZsNJMlCixm(MediaSource.MediaSourceCaller mediaSourceCaller) {
        this.f10210hKqkFVOX.remove(mediaSourceCaller);
        if (!this.f10210hKqkFVOX.isEmpty()) {
            mo10748Cixm(mediaSourceCaller);
            return;
        }
        this.f10208LdHgwGPDjtfZsNJM = null;
        this.f10209jtfZsNJMlC = null;
        this.f10206zyhKqkFVO = null;
        this.f10207EcrQTnpuWeUz.clear();
        mo10742AaYbLdH();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void mo10747YbLdHgwGPDjtfZsN(Handler handler, DrmSessionEventListener drmSessionEventListener) {
        Assertions.m8066oBRSAaY(handler);
        Assertions.m8066oBRSAaY(drmSessionEventListener);
        this.f10205RSAaY.m10215qkFVOXoBRSAaY(handler, drmSessionEventListener);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void mo10748Cixm(MediaSource.MediaSourceCaller mediaSourceCaller) {
        boolean zIsEmpty = this.f10207EcrQTnpuWeUz.isEmpty();
        this.f10207EcrQTnpuWeUz.remove(mediaSourceCaller);
        if (zIsEmpty || !this.f10207EcrQTnpuWeUz.isEmpty()) {
            return;
        }
        mo10735RSAaYbLdHg();
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final MediaSourceEventListener.EventDispatcher m10749zyhK(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f10204VOXoBRSAa.m10956xm(i, mediaPeriodId);
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final DrmSessionEventListener.EventDispatcher m10750MlCixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f10205RSAaY.m10210RSAaYbLdHgwGP(i, mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo10751AaYbLdHgwGPDjtfZ(MediaSource.MediaSourceCaller mediaSourceCaller) {
        Assertions.m8066oBRSAaY(this.f10208LdHgwGPDjtfZsNJM);
        boolean zIsEmpty = this.f10207EcrQTnpuWeUz.isEmpty();
        this.f10207EcrQTnpuWeUz.add(mediaSourceCaller);
        if (zIsEmpty) {
            mo10744kFVOXoBRSAaY();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo10752xm(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        Assertions.m8066oBRSAaY(handler);
        Assertions.m8066oBRSAaY(mediaSourceEventListener);
        this.f10204VOXoBRSAa.m10957qkFVOXoBRSAaY(handler, mediaSourceEventListener);
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final PlayerId m10753JMlC() {
        return (PlayerId) Assertions.m8060lCixm(this.f10206zyhKqkFVO);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public /* synthetic */ Timeline mo10754VOXoBRSAaYb() {
        return P7.m18426zyhKqkFVOX(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void mo10755Cixm(DrmSessionEventListener drmSessionEventListener) {
        this.f10205RSAaY.m10214zyhKq(drmSessionEventListener);
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m10756oBRSAaYb(PlayerId playerId) {
        this.f10206zyhKqkFVO = playerId;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public abstract void mo10757jtfZsNJMl(TransferListener transferListener);

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public /* synthetic */ void mo10758hKqkFVOX(MediaItem mediaItem) {
        P7.m18425ixm(this, mediaItem);
    }
}
