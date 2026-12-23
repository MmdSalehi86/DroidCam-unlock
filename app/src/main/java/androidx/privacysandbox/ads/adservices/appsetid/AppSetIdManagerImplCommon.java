package androidx.privacysandbox.ads.adservices.appsetid;

import androidx.core.os.OutcomeReceiverKt;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1987vIEcrQTnp;
import com.dev47apps.obsdroidcam.AbstractC2323ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.dev47apps.obsdroidcam.ExecutorC1848XoBRSAaYbLdH;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.O;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/privacysandbox/ads/adservices/appsetid/AppSetIdManagerImplCommon;", "Landroidx/privacysandbox/ads/adservices/appsetid/AppSetIdManager;", "Landroid/adservices/appsetid/AppSetIdManager;", "mAppSetIdManager", "<init>", "(Landroid/adservices/appsetid/AppSetIdManager;)V", "Landroidx/privacysandbox/ads/adservices/appsetid/AppSetId;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroid/adservices/appsetid/AppSetId;", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "response", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Landroid/adservices/appsetid/AppSetId;)Landroidx/privacysandbox/ads/adservices/appsetid/AppSetId;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "Landroid/adservices/appsetid/AppSetIdManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AppSetIdManagerImplCommon extends AppSetIdManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final android.adservices.appsetid.AppSetIdManager mAppSetIdManager;

    public AppSetIdManagerImplCommon(android.adservices.appsetid.AppSetIdManager appSetIdManager) {
        N.m18278jtfZsNJMlC(appSetIdManager, "mAppSetIdManager");
        this.mAppSetIdManager = appSetIdManager;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AppSetId m13434ixm(android.adservices.appsetid.AppSetId response) {
        if (response.getScope() == 1) {
            String id = response.getId();
            N.m18281oBRSAaY(id, "response.id");
            return new AppSetId(id, 1);
        }
        String id2 = response.getId();
        N.m18281oBRSAaY(id2, "response.id");
        return new AppSetId(id2, 2);
    }

    @Override // androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManager
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Object mo13430zyhKqkFVOX(vIEcrQTn viecrqtn) {
        return m13433RSAaYb(this, viecrqtn);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m13435oBRSAaY(vIEcrQTn viecrqtn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(O.m18337ixm(viecrqtn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        this.mAppSetIdManager.getAppSetId(new ExecutorC1848XoBRSAaYbLdH(), OutcomeReceiverKt.m4571zyhKqkFVOX(c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM25889VOXoBRSAa;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Object m13433RSAaYb(AppSetIdManagerImplCommon appSetIdManagerImplCommon, vIEcrQTn viecrqtn) throws Throwable {
        AppSetIdManagerImplCommon$getAppSetId$1 appSetIdManagerImplCommon$getAppSetId$1;
        if (viecrqtn instanceof AppSetIdManagerImplCommon$getAppSetId$1) {
            appSetIdManagerImplCommon$getAppSetId$1 = (AppSetIdManagerImplCommon$getAppSetId$1) viecrqtn;
            int i = appSetIdManagerImplCommon$getAppSetId$1.f13594RSAaY;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                appSetIdManagerImplCommon$getAppSetId$1.f13594RSAaY = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                appSetIdManagerImplCommon$getAppSetId$1 = new AppSetIdManagerImplCommon$getAppSetId$1(appSetIdManagerImplCommon, viecrqtn);
            }
        } else {
            appSetIdManagerImplCommon$getAppSetId$1 = new AppSetIdManagerImplCommon$getAppSetId$1(appSetIdManagerImplCommon, viecrqtn);
        }
        Object objM13435oBRSAaY = appSetIdManagerImplCommon$getAppSetId$1.f13595EcrQTnpuWeUz;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = appSetIdManagerImplCommon$getAppSetId$1.f13594RSAaY;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM13435oBRSAaY);
            appSetIdManagerImplCommon$getAppSetId$1.f13596hKqkFVOX = appSetIdManagerImplCommon;
            appSetIdManagerImplCommon$getAppSetId$1.f13594RSAaY = 1;
            objM13435oBRSAaY = appSetIdManagerImplCommon.m13435oBRSAaY(appSetIdManagerImplCommon$getAppSetId$1);
            if (objM13435oBRSAaY == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException(NucPvexsjct.IVbErJvSRtClxD);
            }
            appSetIdManagerImplCommon = (AppSetIdManagerImplCommon) appSetIdManagerImplCommon$getAppSetId$1.f13596hKqkFVOX;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM13435oBRSAaY);
        }
        return appSetIdManagerImplCommon.m13434ixm(AbstractC2323ixm.m25530zyhKqkFVOX(objM13435oBRSAaY));
    }
}
