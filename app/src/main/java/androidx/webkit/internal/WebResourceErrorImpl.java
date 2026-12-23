package androidx.webkit.internal;

import android.webkit.WebResourceError;
import androidx.webkit.WebResourceErrorCompat;
import com.dev47apps.obsdroidcam.AaYbLdHg;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class WebResourceErrorImpl extends WebResourceErrorCompat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public WebResourceErrorBoundaryInterface f15495EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public WebResourceError f15496zyhKqkFVOX;

    public WebResourceErrorImpl(InvocationHandler invocationHandler) {
        this.f15495EcrQTnpuWeUzy = (WebResourceErrorBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    @Override // androidx.webkit.WebResourceErrorCompat
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public int mo15522EcrQTnpuWeUzy() {
        ApiFeature.M m = WebViewFeatureInternal.f15522sNJMlCixm;
        if (m.mo15544EcrQTnpuWeUzy()) {
            return ApiHelperForM.m15548ixm(m15573RSAaYb());
        }
        if (m.mo15545ixm()) {
            return m15574ixm().getErrorCode();
        }
        throw WebViewFeatureInternal.m15577zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final WebResourceError m15573RSAaYb() {
        if (this.f15496zyhKqkFVOX == null) {
            this.f15496zyhKqkFVOX = WebViewGlueCommunicator.m15580ixm().m15596RSAaYb(Proxy.getInvocationHandler(this.f15495EcrQTnpuWeUzy));
        }
        return this.f15496zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final WebResourceErrorBoundaryInterface m15574ixm() {
        if (this.f15495EcrQTnpuWeUzy == null) {
            this.f15495EcrQTnpuWeUzy = (WebResourceErrorBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(WebResourceErrorBoundaryInterface.class, WebViewGlueCommunicator.m15580ixm().m15599oBRSAaY(this.f15496zyhKqkFVOX));
        }
        return this.f15495EcrQTnpuWeUzy;
    }

    @Override // androidx.webkit.WebResourceErrorCompat
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public CharSequence mo15523zyhKqkFVOX() {
        ApiFeature.M m = WebViewFeatureInternal.f15547xm;
        if (m.mo15544EcrQTnpuWeUzy()) {
            return ApiHelperForM.m15547EcrQTnpuWeUzy(m15573RSAaYb());
        }
        if (m.mo15545ixm()) {
            return m15574ixm().getDescription();
        }
        throw WebViewFeatureInternal.m15577zyhKqkFVOX();
    }

    public WebResourceErrorImpl(WebResourceError webResourceError) {
        this.f15496zyhKqkFVOX = webResourceError;
    }
}
