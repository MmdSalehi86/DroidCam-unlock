package androidx.privacysandbox.ads.adservices.adid;

import androidx.core.os.OutcomeReceiverKt;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1987vIEcrQTnp;
import com.dev47apps.obsdroidcam.AbstractC2121EcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.dev47apps.obsdroidcam.ExecutorC1848XoBRSAaYbLdH;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.O;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0083@¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adid/AdIdManagerImplCommon;", "Landroidx/privacysandbox/ads/adservices/adid/AdIdManager;", "Landroid/adservices/adid/AdIdManager;", "mAdIdManager", "<init>", "(Landroid/adservices/adid/AdIdManager;)V", "Landroidx/privacysandbox/ads/adservices/adid/AdId;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroid/adservices/adid/AdId;", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "response", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroid/adservices/adid/AdId;)Landroidx/privacysandbox/ads/adservices/adid/AdId;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "Landroid/adservices/adid/AdIdManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AdIdManagerImplCommon extends AdIdManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final android.adservices.adid.AdIdManager mAdIdManager;

    public AdIdManagerImplCommon(android.adservices.adid.AdIdManager adIdManager) {
        N.m18278jtfZsNJMlC(adIdManager, "mAdIdManager");
        this.mAdIdManager = adIdManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Object m13379RSAaYb(AdIdManagerImplCommon adIdManagerImplCommon, vIEcrQTn viecrqtn) throws Throwable {
        AdIdManagerImplCommon$getAdId$1 adIdManagerImplCommon$getAdId$1;
        if (viecrqtn instanceof AdIdManagerImplCommon$getAdId$1) {
            adIdManagerImplCommon$getAdId$1 = (AdIdManagerImplCommon$getAdId$1) viecrqtn;
            int i = adIdManagerImplCommon$getAdId$1.f13520RSAaY;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                adIdManagerImplCommon$getAdId$1.f13520RSAaY = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                adIdManagerImplCommon$getAdId$1 = new AdIdManagerImplCommon$getAdId$1(adIdManagerImplCommon, viecrqtn);
            }
        } else {
            adIdManagerImplCommon$getAdId$1 = new AdIdManagerImplCommon$getAdId$1(adIdManagerImplCommon, viecrqtn);
        }
        Object objM13381oBRSAaY = adIdManagerImplCommon$getAdId$1.f13521EcrQTnpuWeUz;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = adIdManagerImplCommon$getAdId$1.f13520RSAaY;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM13381oBRSAaY);
            adIdManagerImplCommon$getAdId$1.f13522hKqkFVOX = adIdManagerImplCommon;
            adIdManagerImplCommon$getAdId$1.f13520RSAaY = 1;
            objM13381oBRSAaY = adIdManagerImplCommon.m13381oBRSAaY(adIdManagerImplCommon$getAdId$1);
            if (objM13381oBRSAaY == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adIdManagerImplCommon = (AdIdManagerImplCommon) adIdManagerImplCommon$getAdId$1.f13522hKqkFVOX;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM13381oBRSAaY);
        }
        return adIdManagerImplCommon.m13380ixm(AbstractC2121EcrQTnpuWeUzy.m24882zyhKqkFVOX(objM13381oBRSAaY));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AdId m13380ixm(android.adservices.adid.AdId response) {
        String adId = response.getAdId();
        N.m18281oBRSAaY(adId, "response.adId");
        return new AdId(adId, response.isLimitAdTrackingEnabled());
    }

    @Override // androidx.privacysandbox.ads.adservices.adid.AdIdManager
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Object mo13376zyhKqkFVOX(vIEcrQTn viecrqtn) {
        return m13379RSAaYb(this, viecrqtn);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m13381oBRSAaY(vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        this.mAdIdManager.getAdId(new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa;
    }
}
