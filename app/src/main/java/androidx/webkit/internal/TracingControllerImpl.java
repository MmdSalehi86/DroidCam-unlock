package androidx.webkit.internal;

import androidx.webkit.TracingController;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class TracingControllerImpl extends TracingController {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TracingControllerBoundaryInterface f15483EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public android.webkit.TracingController f15484zyhKqkFVOX;

    public TracingControllerImpl() {
        ApiFeature.P p = WebViewFeatureInternal.f15525OXoBRSAa;
        if (p.mo15544EcrQTnpuWeUzy()) {
            this.f15484zyhKqkFVOX = ApiHelperForP.m15558zyhKqkFVOX();
            this.f15483EcrQTnpuWeUzy = null;
        } else {
            if (!p.mo15545ixm()) {
                throw WebViewFeatureInternal.m15577zyhKqkFVOX();
            }
            this.f15484zyhKqkFVOX = null;
            this.f15483EcrQTnpuWeUzy = WebViewGlueCommunicator.m15579RSAaYb().getTracingController();
        }
    }
}
