package androidx.webkit.internal;

import android.webkit.SafeBrowsingResponse;
import androidx.webkit.SafeBrowsingResponseCompat;
import com.dev47apps.obsdroidcam.AaYbLdHg;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class SafeBrowsingResponseImpl extends SafeBrowsingResponseCompat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public SafeBrowsingResponseBoundaryInterface f15471EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public SafeBrowsingResponse f15472zyhKqkFVOX;

    public SafeBrowsingResponseImpl(InvocationHandler invocationHandler) {
        this.f15471EcrQTnpuWeUzy = (SafeBrowsingResponseBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SafeBrowsingResponseBoundaryInterface m15563EcrQTnpuWeUzy() {
        if (this.f15471EcrQTnpuWeUzy == null) {
            this.f15471EcrQTnpuWeUzy = (SafeBrowsingResponseBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(SafeBrowsingResponseBoundaryInterface.class, WebViewGlueCommunicator.m15580ixm().m15595EcrQTnpuWeUzy(this.f15472zyhKqkFVOX));
        }
        return this.f15471EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SafeBrowsingResponse m15564ixm() {
        if (this.f15472zyhKqkFVOX == null) {
            this.f15472zyhKqkFVOX = WebViewGlueCommunicator.m15580ixm().m15598zyhKqkFVOX(Proxy.getInvocationHandler(this.f15471EcrQTnpuWeUzy));
        }
        return this.f15472zyhKqkFVOX;
    }

    @Override // androidx.webkit.SafeBrowsingResponseCompat
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15512zyhKqkFVOX(boolean z) {
        ApiFeature.O_MR1 o_mr1 = WebViewFeatureInternal.f15534EcrQTnpuWeUz;
        if (o_mr1.mo15544EcrQTnpuWeUzy()) {
            ApiHelperForOMR1.m15555zyhKqkFVOX(m15564ixm(), z);
        } else {
            if (!o_mr1.mo15545ixm()) {
                throw WebViewFeatureInternal.m15577zyhKqkFVOX();
            }
            m15563EcrQTnpuWeUzy().showInterstitial(z);
        }
    }

    public SafeBrowsingResponseImpl(SafeBrowsingResponse safeBrowsingResponse) {
        this.f15472zyhKqkFVOX = safeBrowsingResponse;
    }
}
