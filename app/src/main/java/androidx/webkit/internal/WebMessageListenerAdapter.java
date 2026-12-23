package androidx.webkit.internal;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import com.dev47apps.obsdroidcam.AaYbLdHg;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class WebMessageListenerAdapter implements WebMessageListenerBoundaryInterface {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WebViewCompat.WebMessageListener f15489hKqkFVOX;

    public WebMessageListenerAdapter(WebViewCompat.WebMessageListener webMessageListener) {
        this.f15489hKqkFVOX = webMessageListener;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        WebMessageCompat webMessageCompatM15567EcrQTnpuWeUzy = WebMessageAdapter.m15567EcrQTnpuWeUzy((WebMessageBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(WebMessageBoundaryInterface.class, invocationHandler));
        if (webMessageCompatM15567EcrQTnpuWeUzy != null) {
            this.f15489hKqkFVOX.onPostMessage(webView, webMessageCompatM15567EcrQTnpuWeUzy, uri, z, JavaScriptReplyProxyImpl.m15560EcrQTnpuWeUzy(invocationHandler2));
        }
    }
}
