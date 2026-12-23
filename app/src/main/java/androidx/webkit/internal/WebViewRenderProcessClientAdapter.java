package androidx.webkit.internal;

import android.webkit.WebView;
import androidx.webkit.WebViewRenderProcessClient;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class WebViewRenderProcessClientAdapter implements WebViewRendererClientBoundaryInterface {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final String[] f15563VOXoBRSAa = {"WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"};

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final WebViewRenderProcessClient f15564EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Executor f15565hKqkFVOX;

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return f15563VOXoBRSAa;
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererResponsive(final WebView webView, InvocationHandler invocationHandler) {
        final WebViewRenderProcessImpl webViewRenderProcessImplM15593ixm = WebViewRenderProcessImpl.m15593ixm(invocationHandler);
        final WebViewRenderProcessClient webViewRenderProcessClient = this.f15564EcrQTnpuWeUz;
        Executor executor = this.f15565hKqkFVOX;
        if (executor == null) {
            webViewRenderProcessClient.m15542zyhKqkFVOX(webView, webViewRenderProcessImplM15593ixm);
        } else {
            executor.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.hr
                @Override // java.lang.Runnable
                public final void run() {
                    webViewRenderProcessClient.m15542zyhKqkFVOX(webView, webViewRenderProcessImplM15593ixm);
                }
            });
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererUnresponsive(final WebView webView, InvocationHandler invocationHandler) {
        final WebViewRenderProcessImpl webViewRenderProcessImplM15593ixm = WebViewRenderProcessImpl.m15593ixm(invocationHandler);
        final WebViewRenderProcessClient webViewRenderProcessClient = this.f15564EcrQTnpuWeUz;
        Executor executor = this.f15565hKqkFVOX;
        if (executor == null) {
            webViewRenderProcessClient.m15541EcrQTnpuWeUzy(webView, webViewRenderProcessImplM15593ixm);
        } else {
            executor.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ir
                @Override // java.lang.Runnable
                public final void run() {
                    webViewRenderProcessClient.m15541EcrQTnpuWeUzy(webView, webViewRenderProcessImplM15593ixm);
                }
            });
        }
    }
}
