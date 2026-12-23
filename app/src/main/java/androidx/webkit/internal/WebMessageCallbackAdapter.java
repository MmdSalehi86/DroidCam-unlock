package androidx.webkit.internal;

import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import com.dev47apps.obsdroidcam.AaYbLdHg;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class WebMessageCallbackAdapter implements WebMessageCallbackBoundaryInterface {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WebMessagePortCompat.WebMessageCallbackCompat f15488hKqkFVOX;

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_CALLBACK_ON_MESSAGE"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface
    public void onMessage(InvocationHandler invocationHandler, InvocationHandler invocationHandler2) {
        WebMessageCompat webMessageCompatM15567EcrQTnpuWeUzy = WebMessageAdapter.m15567EcrQTnpuWeUzy((WebMessageBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(WebMessageBoundaryInterface.class, invocationHandler2));
        if (webMessageCompatM15567EcrQTnpuWeUzy != null) {
            this.f15488hKqkFVOX.m15521zyhKqkFVOX(new WebMessagePortImpl(invocationHandler), webMessageCompatM15567EcrQTnpuWeUzy);
        }
    }
}
