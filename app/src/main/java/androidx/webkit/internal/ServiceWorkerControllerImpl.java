package androidx.webkit.internal;

import android.webkit.ServiceWorkerController;
import androidx.webkit.ServiceWorkerControllerCompat;
import androidx.webkit.ServiceWorkerWebSettingsCompat;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class ServiceWorkerControllerImpl extends ServiceWorkerControllerCompat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ServiceWorkerControllerBoundaryInterface f15475EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ServiceWorkerWebSettingsCompat f15476ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ServiceWorkerController f15477zyhKqkFVOX;

    public ServiceWorkerControllerImpl() {
        ApiFeature.N n = WebViewFeatureInternal.f15540YbLdHgwGPDjtfZsN;
        if (n.mo15544EcrQTnpuWeUzy()) {
            this.f15477zyhKqkFVOX = ApiHelperForN.m15552zyhKqkFVOX();
            this.f15475EcrQTnpuWeUzy = null;
            this.f15476ixm = ApiHelperForN.m15551ixm(m15566zyhKqkFVOX());
        } else {
            if (!n.mo15545ixm()) {
                throw WebViewFeatureInternal.m15577zyhKqkFVOX();
            }
            this.f15477zyhKqkFVOX = null;
            ServiceWorkerControllerBoundaryInterface serviceWorkerController = WebViewGlueCommunicator.m15579RSAaYb().getServiceWorkerController();
            this.f15475EcrQTnpuWeUzy = serviceWorkerController;
            this.f15476ixm = new ServiceWorkerWebSettingsImpl(serviceWorkerController.getServiceWorkerWebSettings());
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ServiceWorkerController m15566zyhKqkFVOX() {
        if (this.f15477zyhKqkFVOX == null) {
            this.f15477zyhKqkFVOX = ApiHelperForN.m15552zyhKqkFVOX();
        }
        return this.f15477zyhKqkFVOX;
    }
}
