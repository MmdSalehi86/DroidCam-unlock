package androidx.webkit.internal;

import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import com.dev47apps.obsdroidcam.AaYbLdHg;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class WebMessageAdapter implements WebMessageBoundaryInterface {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final String[] f15486EcrQTnpuWeUz = {"WEB_MESSAGE_ARRAY_BUFFER"};

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WebMessageCompat f15487hKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static WebMessageCompat m15567EcrQTnpuWeUzy(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        WebMessagePortCompat[] webMessagePortCompatArrM15568zyhKqkFVOX = m15568zyhKqkFVOX(webMessageBoundaryInterface.getPorts());
        if (!WebViewFeatureInternal.f15541LdHgwGPDjtfZsNJM.mo15545ixm()) {
            return new WebMessageCompat(webMessageBoundaryInterface.getData(), webMessagePortCompatArrM15568zyhKqkFVOX);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new WebMessageCompat(webMessagePayloadBoundaryInterface.getAsString(), webMessagePortCompatArrM15568zyhKqkFVOX);
        }
        if (type != 1) {
            return null;
        }
        return new WebMessageCompat(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), webMessagePortCompatArrM15568zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static WebMessagePortCompat[] m15568zyhKqkFVOX(InvocationHandler[] invocationHandlerArr) {
        WebMessagePortCompat[] webMessagePortCompatArr = new WebMessagePortCompat[invocationHandlerArr.length];
        for (int i = 0; i < invocationHandlerArr.length; i++) {
            webMessagePortCompatArr[i] = new WebMessagePortImpl(invocationHandlerArr[i]);
        }
        return webMessagePortCompatArr;
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public String getData() {
        return this.f15487hKqkFVOX.m15516ixm();
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler getMessagePayload() {
        WebMessagePayloadAdapter webMessagePayloadAdapter;
        int iM15519oBRSAaY = this.f15487hKqkFVOX.m15519oBRSAaY();
        if (iM15519oBRSAaY == 0) {
            webMessagePayloadAdapter = new WebMessagePayloadAdapter(this.f15487hKqkFVOX.m15516ixm());
        } else {
            if (iM15519oBRSAaY != 1) {
                throw new IllegalStateException("Unknown web message payload type: " + this.f15487hKqkFVOX.m15519oBRSAaY());
            }
            byte[] bArrM15514EcrQTnpuWeUzy = this.f15487hKqkFVOX.m15514EcrQTnpuWeUzy();
            Objects.requireNonNull(bArrM15514EcrQTnpuWeUzy);
            webMessagePayloadAdapter = new WebMessagePayloadAdapter(bArrM15514EcrQTnpuWeUzy);
        }
        return AaYbLdHg.m25124ixm(webMessagePayloadAdapter);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler[] getPorts() {
        WebMessagePortCompat[] webMessagePortCompatArrM15515RSAaYb = this.f15487hKqkFVOX.m15515RSAaYb();
        if (webMessagePortCompatArrM15515RSAaYb == null) {
            return null;
        }
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[webMessagePortCompatArrM15515RSAaYb.length];
        for (int i = 0; i < webMessagePortCompatArrM15515RSAaYb.length; i++) {
            invocationHandlerArr[i] = webMessagePortCompatArrM15515RSAaYb[i].mo15520zyhKqkFVOX();
        }
        return invocationHandlerArr;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return f15486EcrQTnpuWeUz;
    }
}
