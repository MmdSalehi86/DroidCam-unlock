package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import android.view.InputEvent;
import androidx.core.os.OutcomeReceiverKt;
import androidx.privacysandbox.ads.adservices.common.ExperimentalFeatures;
import com.dev47apps.obsdroidcam.AbstractC1987vIEcrQTnp;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.dev47apps.obsdroidcam.ExecutorC1848XoBRSAaYbLdH;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.O;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0097@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0018H\u0097@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u001bH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0097@¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/MeasurementManagerImplCommon;", "Landroidx/privacysandbox/ads/adservices/measurement/MeasurementManager;", "Landroid/adservices/measurement/MeasurementManager;", "mMeasurementManager", "<init>", "(Landroid/adservices/measurement/MeasurementManager;)V", "Landroidx/privacysandbox/ads/adservices/measurement/DeletionRequest;", "deletionRequest", "Lcom/dev47apps/obsdroidcam/Ho;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroidx/privacysandbox/ads/adservices/measurement/DeletionRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroid/net/Uri;Landroid/view/InputEvent;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "trigger", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "(Landroid/net/Uri;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/measurement/WebSourceRegistrationRequest;", "request", "㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ", "(Landroidx/privacysandbox/ads/adservices/measurement/WebSourceRegistrationRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/measurement/SourceRegistrationRequest;", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "(Landroidx/privacysandbox/ads/adservices/measurement/SourceRegistrationRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/measurement/WebTriggerRegistrationRequest;", "㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY", "(Landroidx/privacysandbox/ads/adservices/measurement/WebTriggerRegistrationRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroid/adservices/measurement/MeasurementManager;", "ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎", "()Landroid/adservices/measurement/MeasurementManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class MeasurementManagerImplCommon extends MeasurementManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final android.adservices.measurement.MeasurementManager mMeasurementManager;

    public MeasurementManagerImplCommon(android.adservices.measurement.MeasurementManager measurementManager) {
        N.m18278jtfZsNJMlC(measurementManager, "mMeasurementManager");
        this.mMeasurementManager = measurementManager;
    }

    @ExperimentalFeatures.RegisterSourceOptIn
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static /* synthetic */ Object m13555DjtfZs(MeasurementManagerImplCommon measurementManagerImplCommon, SourceRegistrationRequest sourceRegistrationRequest, vIEcrQTn viecrqtn) {
        Object objM25057RSAaYb = AbstractC2145VOXoBRSAa.m25057RSAaYb(new MeasurementManagerImplCommon$registerSource$4(sourceRegistrationRequest, measurementManagerImplCommon, null), viecrqtn);
        return objM25057RSAaYb == P.m18390jtfZsNJMlC() ? objM25057RSAaYb : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static /* synthetic */ Object m13556fZsNJMl(MeasurementManagerImplCommon measurementManagerImplCommon, vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        measurementManagerImplCommon.getMMeasurementManager().getMeasurementApiStatus(new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static /* synthetic */ Object m13557RSAaYbLdHgwGP(MeasurementManagerImplCommon measurementManagerImplCommon, WebTriggerRegistrationRequest webTriggerRegistrationRequest, vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        measurementManagerImplCommon.getMMeasurementManager().registerWebTrigger(webTriggerRegistrationRequest.m13574zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static /* synthetic */ Object m13558qkFVOXoB(MeasurementManagerImplCommon measurementManagerImplCommon, Uri uri, vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        measurementManagerImplCommon.getMMeasurementManager().registerTrigger(uri, new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static /* synthetic */ Object m13559puWeUzyhK(MeasurementManagerImplCommon measurementManagerImplCommon, DeletionRequest deletionRequest, vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        measurementManagerImplCommon.getMMeasurementManager().deleteRegistrations(deletionRequest.m13545zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static /* synthetic */ Object m13560YbLdHgwGPDjtfZsN(MeasurementManagerImplCommon measurementManagerImplCommon, Uri uri, InputEvent inputEvent, vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        measurementManagerImplCommon.getMMeasurementManager().registerSource(uri, inputEvent, new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static /* synthetic */ Object m13561zyhKq(MeasurementManagerImplCommon measurementManagerImplCommon, WebSourceRegistrationRequest webSourceRegistrationRequest, vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        measurementManagerImplCommon.getMMeasurementManager().registerWebSource(webSourceRegistrationRequest.m13570zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Object mo13546EcrQTnpuWeUzy(vIEcrQTn viecrqtn) {
        return m13556fZsNJMl(this, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    @ExperimentalFeatures.RegisterSourceOptIn
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public Object mo13547RSAaYb(SourceRegistrationRequest sourceRegistrationRequest, vIEcrQTn viecrqtn) {
        return m13555DjtfZs(this, sourceRegistrationRequest, viecrqtn);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and from getter */
    public final android.adservices.measurement.MeasurementManager getMMeasurementManager() {
        return this.mMeasurementManager;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Object mo13548ixm(Uri uri, InputEvent inputEvent, vIEcrQTn viecrqtn) {
        return m13560YbLdHgwGPDjtfZsN(this, uri, inputEvent, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Object mo13549zyhKqkFVOX(DeletionRequest deletionRequest, vIEcrQTn viecrqtn) {
        return m13559puWeUzyhK(this, deletionRequest, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public Object mo13550jtfZsNJMlC(WebSourceRegistrationRequest webSourceRegistrationRequest, vIEcrQTn viecrqtn) {
        return m13561zyhKq(this, webSourceRegistrationRequest, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public Object mo13551qkFVOXoBRSAaY(WebTriggerRegistrationRequest webTriggerRegistrationRequest, vIEcrQTn viecrqtn) {
        return m13557RSAaYbLdHgwGP(this, webTriggerRegistrationRequest, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.MeasurementManager
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public Object mo13552oBRSAaY(Uri uri, vIEcrQTn viecrqtn) {
        return m13558qkFVOXoB(this, uri, viecrqtn);
    }
}
