package androidx.webkit;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.internal.ApiFeature;
import androidx.webkit.internal.ApiHelperForO;
import androidx.webkit.internal.ApiHelperForP;
import androidx.webkit.internal.WebViewFeatureInternal;
import androidx.webkit.internal.WebViewGlueCommunicator;
import androidx.webkit.internal.WebViewProviderAdapter;
import androidx.webkit.internal.WebViewProviderFactory;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class WebViewCompat {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Uri f15457zyhKqkFVOX = Uri.parse("*");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Uri f15456EcrQTnpuWeUzy = Uri.parse("");

    public interface VisualStateCallback {
        void onComplete(long j);
    }

    public interface WebMessageListener {
        void onPostMessage(WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy);
    }

    private WebViewCompat() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m15526EcrQTnpuWeUzy(WebView webView, String str, Set set, WebMessageListener webMessageListener) {
        if (!WebViewFeatureInternal.f15524x6428a58a.mo15545ixm()) {
            throw WebViewFeatureInternal.m15577zyhKqkFVOX();
        }
        m15533puWeUzyhK(webView).m15584EcrQTnpuWeUzy(str, (String[]) set.toArray(new String[0]), webMessageListener);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m15527DjtfZs(WebView webView, String str) {
        if (!WebViewFeatureInternal.f15524x6428a58a.mo15545ixm()) {
            throw WebViewFeatureInternal.m15577zyhKqkFVOX();
        }
        m15533puWeUzyhK(webView).m15585RSAaYb(str);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static WebViewProviderBoundaryInterface m15528RSAaYb(WebView webView) {
        return m15537jtfZsNJMlC().createWebView(webView);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static WebViewClient m15529fZsNJMl(WebView webView) {
        ApiFeature.O o = WebViewFeatureInternal.f15511EcrQTnpuWeU;
        if (o.mo15544EcrQTnpuWeUzy()) {
            return ApiHelperForO.m15553EcrQTnpuWeUzy(webView);
        }
        if (!o.mo15545ixm()) {
            throw WebViewFeatureInternal.m15577zyhKqkFVOX();
        }
        m15532ixm(webView);
        return m15533puWeUzyhK(webView).m15586ixm();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static String m15530lCixm() {
        if (WebViewFeatureInternal.f15513LdHgwGPDjtfZ.mo15545ixm()) {
            return m15537jtfZsNJMlC().getStatics().getVariationsHeader();
        }
        throw WebViewFeatureInternal.m15577zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m15531qkFVOXoB(WebView webView, boolean z) {
        if (!WebViewFeatureInternal.f15539zyhK.mo15545ixm()) {
            throw WebViewFeatureInternal.m15577zyhKqkFVOX();
        }
        m15533puWeUzyhK(webView).m15589oBRSAaY(z);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m15532ixm(WebView webView) {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("checkThread", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(webView, null);
                return;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
        Looper looperM15557ixm = ApiHelperForP.m15557ixm(webView);
        if (looperM15557ixm == Looper.myLooper()) {
            return;
        }
        throw new RuntimeException("A WebView method was called on thread '" + Thread.currentThread().getName() + "'. All WebView methods must be called on the same thread. (Expected Looper " + looperM15557ixm + " called on " + Looper.myLooper() + ", FYI main Looper is " + Looper.getMainLooper() + ")");
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static WebViewProviderAdapter m15533puWeUzyhK(WebView webView) {
        return new WebViewProviderAdapter(m15528RSAaYb(webView));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static ScriptHandler m15534zyhKqkFVOX(WebView webView, String str, Set set) {
        if (WebViewFeatureInternal.f15543ixm.mo15545ixm()) {
            return m15533puWeUzyhK(webView).m15587zyhKqkFVOX(str, (String[]) set.toArray(new String[0]));
        }
        throw WebViewFeatureInternal.m15577zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m15535YbLdHgwGPDjtfZsN() {
        if (WebViewFeatureInternal.f15510zyhKq.mo15545ixm()) {
            return m15537jtfZsNJMlC().getStatics().isMultiProcessEnabled();
        }
        throw WebViewFeatureInternal.m15577zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m15536zyhKq(WebView webView, String str) {
        if (!WebViewFeatureInternal.f15528Cixm.mo15545ixm()) {
            throw WebViewFeatureInternal.m15577zyhKqkFVOX();
        }
        m15533puWeUzyhK(webView).m15588jtfZsNJMlC(str);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static WebViewProviderFactory m15537jtfZsNJMlC() {
        return WebViewGlueCommunicator.m15579RSAaYb();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static PackageInfo m15538qkFVOXoBRSAaY() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static PackageInfo m15539oBRSAaY() {
        if (Build.VERSION.SDK_INT >= 26) {
            return ApiHelperForO.m15554zyhKqkFVOX();
        }
        try {
            return m15538qkFVOXoBRSAaY();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
