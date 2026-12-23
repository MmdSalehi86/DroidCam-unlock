package androidx.webkit.internal;

import android.webkit.SafeBrowsingResponse;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import com.dev47apps.obsdroidcam.AbstractC0857kr;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class WebkitToCompatConverter {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WebkitToCompatConverterBoundaryInterface f15570zyhKqkFVOX;

    public WebkitToCompatConverter(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f15570zyhKqkFVOX = webkitToCompatConverterBoundaryInterface;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public InvocationHandler m15595EcrQTnpuWeUzy(SafeBrowsingResponse safeBrowsingResponse) {
        return this.f15570zyhKqkFVOX.convertSafeBrowsingResponse(safeBrowsingResponse);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public WebResourceError m15596RSAaYb(InvocationHandler invocationHandler) {
        return (WebResourceError) this.f15570zyhKqkFVOX.convertWebResourceError(invocationHandler);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public InvocationHandler m15597ixm(WebMessagePort webMessagePort) {
        return this.f15570zyhKqkFVOX.convertWebMessagePort(webMessagePort);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public SafeBrowsingResponse m15598zyhKqkFVOX(InvocationHandler invocationHandler) {
        return AbstractC0857kr.m20663zyhKqkFVOX(this.f15570zyhKqkFVOX.convertSafeBrowsingResponse(invocationHandler));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public InvocationHandler m15599oBRSAaY(WebResourceError webResourceError) {
        return this.f15570zyhKqkFVOX.convertWebResourceError(webResourceError);
    }
}
