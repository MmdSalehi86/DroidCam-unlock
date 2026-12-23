package androidx.privacysandbox.ads.adservices.adselection;

import androidx.core.os.OutcomeReceiverKt;
import androidx.privacysandbox.ads.adservices.internal.AdServicesInfo;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1678xa7fb02d5;
import com.dev47apps.obsdroidcam.AbstractC1987vIEcrQTnp;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;
import com.dev47apps.obsdroidcam.AbstractC2435bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2587ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.dev47apps.obsdroidcam.ExecutorC1848XoBRSAaYbLdH;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.O;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001:\u0002,-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0097@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0097@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0097@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0097@¢\u0006\u0004\b#\u0010$J\u0018\u0010'\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020%H\u0083@¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon;", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManager;", "Landroid/adservices/adselection/AdSelectionManager;", "mAdSelectionManager", "<init>", "(Landroid/adservices/adselection/AdSelectionManager;)V", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionConfig;", "adSelectionConfig", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionOutcome;", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "(Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionConfig;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionFromOutcomesConfig;", "adSelectionFromOutcomesConfig", "㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ", "(Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionFromOutcomesConfig;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/ReportImpressionRequest;", "reportImpressionRequest", "Lcom/dev47apps/obsdroidcam/Ho;", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "(Landroidx/privacysandbox/ads/adservices/adselection/ReportImpressionRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/ReportEventRequest;", "reportEventRequest", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroidx/privacysandbox/ads/adservices/adselection/ReportEventRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/UpdateAdCounterHistogramRequest;", "updateAdCounterHistogramRequest", "㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY", "(Landroidx/privacysandbox/ads/adservices/adselection/UpdateAdCounterHistogramRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/GetAdSelectionDataRequest;", "getAdSelectionDataRequest", "Landroidx/privacysandbox/ads/adservices/adselection/GetAdSelectionDataOutcome;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroidx/privacysandbox/ads/adservices/adselection/GetAdSelectionDataRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/PersistAdSelectionResultRequest;", "persistAdSelectionResultRequest", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Landroidx/privacysandbox/ads/adservices/adselection/PersistAdSelectionResultRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroid/adservices/adselection/AdSelectionConfig;", "Landroid/adservices/adselection/AdSelectionOutcome;", "ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP", "(Landroid/adservices/adselection/AdSelectionConfig;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroid/adservices/adselection/AdSelectionManager;", "ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎", "()Landroid/adservices/adselection/AdSelectionManager;", "Ext10Impl", "Ext8Impl", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AdSelectionManagerImplCommon extends AdSelectionManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final android.adservices.adselection.AdSelectionManager mAdSelectionManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon$Ext10Impl;", "", "<init>", "()V", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "Companion", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Ext10Impl {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0087@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon$Ext10Impl$Companion;", "", "<init>", "()V", "Landroid/adservices/adselection/AdSelectionManager;", "adSelectionManager", "Landroidx/privacysandbox/ads/adservices/adselection/GetAdSelectionDataRequest;", "getAdSelectionDataRequest", "Landroidx/privacysandbox/ads/adservices/adselection/GetAdSelectionDataOutcome;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroid/adservices/adselection/AdSelectionManager;Landroidx/privacysandbox/ads/adservices/adselection/GetAdSelectionDataRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/PersistAdSelectionResultRequest;", "persistAdSelectionResultRequest", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionOutcome;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Landroid/adservices/adselection/AdSelectionManager;Landroidx/privacysandbox/ads/adservices/adselection/PersistAdSelectionResultRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionFromOutcomesConfig;", "adSelectionFromOutcomesConfig", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroid/adservices/adselection/AdSelectionManager;Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionFromOutcomesConfig;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(AbstractC2384x95afd76d abstractC2384x95afd76d) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public final Object m13405EcrQTnpuWeUzy(android.adservices.adselection.AdSelectionManager adSelectionManager, PersistAdSelectionResultRequest persistAdSelectionResultRequest, vIEcrQTn viecrqtn) throws Throwable {
                AdSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1 adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1;
                if (viecrqtn instanceof AdSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1) {
                    adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1 = (AdSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1) viecrqtn;
                    int i = adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1.f13548LdHgwGPDjtfZsNJM;
                    if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                        adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1.f13548LdHgwGPDjtfZsNJM = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                    } else {
                        adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1 = new AdSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1(this, viecrqtn);
                    }
                } else {
                    adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1 = new AdSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1(this, viecrqtn);
                }
                Object objM25889VOXoBRSAa = adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1.f13545VOXoBRSAa;
                Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
                int i2 = adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1.f13548LdHgwGPDjtfZsNJM;
                if (i2 == 0) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25889VOXoBRSAa);
                    adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1.f13549hKqkFVOX = adSelectionManager;
                    adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1.f13547EcrQTnpuWeUz = persistAdSelectionResultRequest;
                    adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1.f13548LdHgwGPDjtfZsNJM = 1;
                    C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1), 1);
                    c2502rQTnpuWeU.m25895ZsNJMlCixm();
                    adSelectionManager.persistAdSelectionResult(persistAdSelectionResultRequest.m13415zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
                    objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
                    if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                        AbstractC1987vIEcrQTnp.m24393ixm(adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1);
                    }
                    if (objM25889VOXoBRSAa == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2587ixm.m26075zyhKqkFVOX(adSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1.f13549hKqkFVOX);
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25889VOXoBRSAa);
                }
                return new AdSelectionOutcome(AbstractC2435bLdHgwGPDjt.m25752zyhKqkFVOX(objM25889VOXoBRSAa));
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public final Object m13406ixm(android.adservices.adselection.AdSelectionManager adSelectionManager, AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, vIEcrQTn viecrqtn) throws Throwable {
                AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1 adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1;
                if (viecrqtn instanceof AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1) {
                    adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1 = (AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1) viecrqtn;
                    int i = adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1.f13553LdHgwGPDjtfZsNJM;
                    if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                        adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1.f13553LdHgwGPDjtfZsNJM = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                    } else {
                        adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1 = new AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1(this, viecrqtn);
                    }
                } else {
                    adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1 = new AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1(this, viecrqtn);
                }
                Object objM25889VOXoBRSAa = adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1.f13550VOXoBRSAa;
                Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
                int i2 = adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1.f13553LdHgwGPDjtfZsNJM;
                if (i2 == 0) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25889VOXoBRSAa);
                    adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1.f13554hKqkFVOX = adSelectionManager;
                    adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1.f13552EcrQTnpuWeUz = adSelectionFromOutcomesConfig;
                    adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1.f13553LdHgwGPDjtfZsNJM = 1;
                    C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1), 1);
                    c2502rQTnpuWeU.m25895ZsNJMlCixm();
                    adSelectionManager.selectAds(adSelectionFromOutcomesConfig.m13387zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
                    objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
                    if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                        AbstractC1987vIEcrQTnp.m24393ixm(adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1);
                    }
                    if (objM25889VOXoBRSAa == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2587ixm.m26075zyhKqkFVOX(adSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1.f13554hKqkFVOX);
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25889VOXoBRSAa);
                }
                return new AdSelectionOutcome(AbstractC2435bLdHgwGPDjt.m25752zyhKqkFVOX(objM25889VOXoBRSAa));
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final Object m13407zyhKqkFVOX(android.adservices.adselection.AdSelectionManager adSelectionManager, GetAdSelectionDataRequest getAdSelectionDataRequest, vIEcrQTn viecrqtn) throws Throwable {
                AdSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1 adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1;
                if (viecrqtn instanceof AdSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1) {
                    adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1 = (AdSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1) viecrqtn;
                    int i = adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1.f13543LdHgwGPDjtfZsNJM;
                    if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                        adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1.f13543LdHgwGPDjtfZsNJM = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                    } else {
                        adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1 = new AdSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1(this, viecrqtn);
                    }
                } else {
                    adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1 = new AdSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1(this, viecrqtn);
                }
                Object objM25889VOXoBRSAa = adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1.f13540VOXoBRSAa;
                Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
                int i2 = adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1.f13543LdHgwGPDjtfZsNJM;
                if (i2 == 0) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25889VOXoBRSAa);
                    adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1.f13544hKqkFVOX = adSelectionManager;
                    adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1.f13542EcrQTnpuWeUz = getAdSelectionDataRequest;
                    adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1.f13543LdHgwGPDjtfZsNJM = 1;
                    C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1), 1);
                    c2502rQTnpuWeU.m25895ZsNJMlCixm();
                    adSelectionManager.getAdSelectionData(getAdSelectionDataRequest.m13412zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
                    objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
                    if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                        AbstractC1987vIEcrQTnp.m24393ixm(adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1);
                    }
                    if (objM25889VOXoBRSAa == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2587ixm.m26075zyhKqkFVOX(adSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1.f13544hKqkFVOX);
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25889VOXoBRSAa);
                }
                return new GetAdSelectionDataOutcome(AbstractC1678xa7fb02d5.m22813zyhKqkFVOX(objM25889VOXoBRSAa));
            }

            private Companion() {
            }
        }

        private Ext10Impl() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon$Ext8Impl;", "", "<init>", "()V", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "Companion", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Ext8Impl {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087@¢\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0087@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon$Ext8Impl$Companion;", "", "<init>", "()V", "Landroid/adservices/adselection/AdSelectionManager;", "adSelectionManager", "Landroidx/privacysandbox/ads/adservices/adselection/UpdateAdCounterHistogramRequest;", "updateAdCounterHistogramRequest", "Lcom/dev47apps/obsdroidcam/Ho;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Landroid/adservices/adselection/AdSelectionManager;Landroidx/privacysandbox/ads/adservices/adselection/UpdateAdCounterHistogramRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/ReportEventRequest;", "reportEventRequest", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroid/adservices/adselection/AdSelectionManager;Landroidx/privacysandbox/ads/adservices/adselection/ReportEventRequest;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(AbstractC2384x95afd76d abstractC2384x95afd76d) {
                this();
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public final Object m13408EcrQTnpuWeUzy(android.adservices.adselection.AdSelectionManager adSelectionManager, UpdateAdCounterHistogramRequest updateAdCounterHistogramRequest, vIEcrQTn viecrqtn) {
                C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
                c2502rQTnpuWeU.m25895ZsNJMlCixm();
                adSelectionManager.updateAdCounterHistogram(updateAdCounterHistogramRequest.m13429zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
                Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
                if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                    AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
                }
                return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final Object m13409zyhKqkFVOX(android.adservices.adselection.AdSelectionManager adSelectionManager, ReportEventRequest reportEventRequest, vIEcrQTn viecrqtn) {
                C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
                c2502rQTnpuWeU.m25895ZsNJMlCixm();
                adSelectionManager.reportEvent(reportEventRequest.m13419zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
                Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
                if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
                    AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
                }
                return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
            }

            private Companion() {
            }
        }

        private Ext8Impl() {
        }
    }

    public AdSelectionManagerImplCommon(android.adservices.adselection.AdSelectionManager adSelectionManager) {
        N.m18278jtfZsNJMlC(adSelectionManager, "mAdSelectionManager");
        this.mAdSelectionManager = adSelectionManager;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static /* synthetic */ Object m13396DjtfZs(AdSelectionManagerImplCommon adSelectionManagerImplCommon, ReportImpressionRequest reportImpressionRequest, vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        adSelectionManagerImplCommon.getMAdSelectionManager().reportImpression(reportImpressionRequest.m13426zyhKqkFVOX(), new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa == P.m18390jtfZsNJMlC() ? objM25889VOXoBRSAa : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static /* synthetic */ Object m13397fZsNJMl(AdSelectionManagerImplCommon adSelectionManagerImplCommon, PersistAdSelectionResultRequest persistAdSelectionResultRequest, vIEcrQTn viecrqtn) {
        AdServicesInfo adServicesInfo = AdServicesInfo.f13639zyhKqkFVOX;
        if (adServicesInfo.m13483zyhKqkFVOX() >= 10 || adServicesInfo.m13482EcrQTnpuWeUzy() >= 10) {
            return Ext10Impl.INSTANCE.m13405EcrQTnpuWeUzy(adSelectionManagerImplCommon.mAdSelectionManager, persistAdSelectionResultRequest, viecrqtn);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static /* synthetic */ Object m13398EcrQTnpuWeU(AdSelectionManagerImplCommon adSelectionManagerImplCommon, UpdateAdCounterHistogramRequest updateAdCounterHistogramRequest, vIEcrQTn viecrqtn) {
        AdServicesInfo adServicesInfo = AdServicesInfo.f13639zyhKqkFVOX;
        if (adServicesInfo.m13483zyhKqkFVOX() < 8 && adServicesInfo.m13482EcrQTnpuWeUzy() < 9) {
            throw new UnsupportedOperationException("API is unsupported. Min version is API 33 ext 8 or API 31/32 ext 9");
        }
        Object objM13408EcrQTnpuWeUzy = Ext8Impl.INSTANCE.m13408EcrQTnpuWeUzy(adSelectionManagerImplCommon.mAdSelectionManager, updateAdCounterHistogramRequest, viecrqtn);
        return objM13408EcrQTnpuWeUzy == P.m18390jtfZsNJMlC() ? objM13408EcrQTnpuWeUzy : Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static /* synthetic */ Object m13399qkFVOXoB(AdSelectionManagerImplCommon adSelectionManagerImplCommon, AdSelectionConfig adSelectionConfig, vIEcrQTn viecrqtn) throws Throwable {
        AdSelectionManagerImplCommon$selectAds$1 adSelectionManagerImplCommon$selectAds$1;
        if (viecrqtn instanceof AdSelectionManagerImplCommon$selectAds$1) {
            adSelectionManagerImplCommon$selectAds$1 = (AdSelectionManagerImplCommon$selectAds$1) viecrqtn;
            int i = adSelectionManagerImplCommon$selectAds$1.f13556VOXoBRSAa;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                adSelectionManagerImplCommon$selectAds$1.f13556VOXoBRSAa = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                adSelectionManagerImplCommon$selectAds$1 = new AdSelectionManagerImplCommon$selectAds$1(adSelectionManagerImplCommon, viecrqtn);
            }
        } else {
            adSelectionManagerImplCommon$selectAds$1 = new AdSelectionManagerImplCommon$selectAds$1(adSelectionManagerImplCommon, viecrqtn);
        }
        Object objM13404RSAaYbLdHgwGP = adSelectionManagerImplCommon$selectAds$1.f13558hKqkFVOX;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = adSelectionManagerImplCommon$selectAds$1.f13556VOXoBRSAa;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM13404RSAaYbLdHgwGP);
            android.adservices.adselection.AdSelectionConfig adSelectionConfigM13384RSAaYb = adSelectionConfig.m13384RSAaYb();
            adSelectionManagerImplCommon$selectAds$1.f13556VOXoBRSAa = 1;
            objM13404RSAaYbLdHgwGP = adSelectionManagerImplCommon.m13404RSAaYbLdHgwGP(adSelectionConfigM13384RSAaYb, adSelectionManagerImplCommon$selectAds$1);
            if (objM13404RSAaYbLdHgwGP == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM13404RSAaYbLdHgwGP);
        }
        return new AdSelectionOutcome(AbstractC2435bLdHgwGPDjt.m25752zyhKqkFVOX(objM13404RSAaYbLdHgwGP));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static /* synthetic */ Object m13400puWeUzyhK(AdSelectionManagerImplCommon adSelectionManagerImplCommon, GetAdSelectionDataRequest getAdSelectionDataRequest, vIEcrQTn viecrqtn) {
        AdServicesInfo adServicesInfo = AdServicesInfo.f13639zyhKqkFVOX;
        if (adServicesInfo.m13483zyhKqkFVOX() >= 10 || adServicesInfo.m13482EcrQTnpuWeUzy() >= 10) {
            return Ext10Impl.INSTANCE.m13407zyhKqkFVOX(adSelectionManagerImplCommon.mAdSelectionManager, getAdSelectionDataRequest, viecrqtn);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static /* synthetic */ Object m13401YbLdHgwGPDjtfZsN(AdSelectionManagerImplCommon adSelectionManagerImplCommon, ReportEventRequest reportEventRequest, vIEcrQTn viecrqtn) {
        AdServicesInfo adServicesInfo = AdServicesInfo.f13639zyhKqkFVOX;
        if (adServicesInfo.m13483zyhKqkFVOX() < 8 && adServicesInfo.m13482EcrQTnpuWeUzy() < 9) {
            throw new UnsupportedOperationException("API is unsupported. Min version is API 33 ext 8 or API 31/32 ext 9");
        }
        Object objM13409zyhKqkFVOX = Ext8Impl.INSTANCE.m13409zyhKqkFVOX(adSelectionManagerImplCommon.mAdSelectionManager, reportEventRequest, viecrqtn);
        return objM13409zyhKqkFVOX == P.m18390jtfZsNJMlC() ? objM13409zyhKqkFVOX : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static /* synthetic */ Object m13402zyhKq(AdSelectionManagerImplCommon adSelectionManagerImplCommon, AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, vIEcrQTn viecrqtn) {
        AdServicesInfo adServicesInfo = AdServicesInfo.f13639zyhKqkFVOX;
        if (adServicesInfo.m13483zyhKqkFVOX() >= 10 || adServicesInfo.m13482EcrQTnpuWeUzy() >= 10) {
            return Ext10Impl.INSTANCE.m13406ixm(adSelectionManagerImplCommon.mAdSelectionManager, adSelectionFromOutcomesConfig, viecrqtn);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Object mo13388EcrQTnpuWeUzy(PersistAdSelectionResultRequest persistAdSelectionResultRequest, vIEcrQTn viecrqtn) {
        return m13397fZsNJMl(this, persistAdSelectionResultRequest, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public Object mo13389RSAaYb(ReportImpressionRequest reportImpressionRequest, vIEcrQTn viecrqtn) {
        return m13396DjtfZs(this, reportImpressionRequest, viecrqtn);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and from getter */
    public final android.adservices.adselection.AdSelectionManager getMAdSelectionManager() {
        return this.mAdSelectionManager;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Object m13404RSAaYbLdHgwGP(android.adservices.adselection.AdSelectionConfig adSelectionConfig, vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        getMAdSelectionManager().selectAds(adSelectionConfig, new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa;
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Object mo13390ixm(ReportEventRequest reportEventRequest, vIEcrQTn viecrqtn) {
        return m13401YbLdHgwGPDjtfZsN(this, reportEventRequest, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Object mo13391zyhKqkFVOX(GetAdSelectionDataRequest getAdSelectionDataRequest, vIEcrQTn viecrqtn) {
        return m13400puWeUzyhK(this, getAdSelectionDataRequest, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public Object mo13392jtfZsNJMlC(AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfig, vIEcrQTn viecrqtn) {
        return m13402zyhKq(this, adSelectionFromOutcomesConfig, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public Object mo13393qkFVOXoBRSAaY(UpdateAdCounterHistogramRequest updateAdCounterHistogramRequest, vIEcrQTn viecrqtn) {
        return m13398EcrQTnpuWeU(this, updateAdCounterHistogramRequest, viecrqtn);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public Object mo13394oBRSAaY(AdSelectionConfig adSelectionConfig, vIEcrQTn viecrqtn) {
        return m13399qkFVOXoB(this, adSelectionConfig, viecrqtn);
    }
}
