package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.dev47apps.obsdroidcam.N;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Lcom/dev47apps/obsdroidcam/㳙j㔮Ç㔧t㶡âᚅÛᲩf㞺ÁᇩàⶩZ㨌è㾚Ù㝎s㵋NᾛJⰊÀ㕎ð㣌MᏬéᆃúṵlⴶþ㶯ù㷊òᗨÿ㝧C㻋µᮟñ㻫åᬧiḪxḽmᴇËㇱëᾢ;", "", "tag", "Lcom/dev47apps/obsdroidcam/g3;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Lcom/dev47apps/obsdroidcam/㳙j㔮Ç㔧t㶡âᚅÛᲩf㞺ÁᇩàⶩZ㨌è㾚Ù㝎s㵋NᾛJⰊÀ㕎ð㣌MᏬéᆃúṵlⴶþ㶯ù㷊òᗨÿ㝧C㻋µᮟñ㻫åᬧiḪxḽmᴇËㇱëᾢ;Ljava/lang/Object;)Lcom/dev47apps/obsdroidcam/g3;", "ads-adservices-java_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CoroutineAdapterKt {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final InterfaceFutureC0647g3 m13515EcrQTnpuWeUzy(final InterfaceC2437x288c8471 interfaceC2437x288c8471, final Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2437x288c8471, "<this>");
        InterfaceFutureC0647g3 interfaceFutureC0647g3M2264zyhKqkFVOX = CallbackToFutureAdapter.m2264zyhKqkFVOX(new CallbackToFutureAdapter.Resolver() { // from class: com.dev47apps.obsdroidcam.㕄Ç㚖tけâⅤÛᙵf㗯Á㫻à㡰ZてèᖱÙⳮsㄹNᔗJ㻎ÀᲐð
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Object mo2271zyhKqkFVOX(CallbackToFutureAdapter.Completer completer) {
                return CoroutineAdapterKt.m13516RSAaYb(interfaceC2437x288c8471, obj, completer);
            }
        });
        N.m18281oBRSAaY(interfaceFutureC0647g3M2264zyhKqkFVOX, "getFuture { completer ->…      }\n        tag\n    }");
        return interfaceFutureC0647g3M2264zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Object m13516RSAaYb(InterfaceC2437x288c8471 interfaceC2437x288c8471, Object obj, CallbackToFutureAdapter.Completer completer) {
        N.m18278jtfZsNJMlC(interfaceC2437x288c8471, "$this_asListenableFuture");
        N.m18278jtfZsNJMlC(completer, "completer");
        interfaceC2437x288c8471.mo20341vIEcrQTnpuWeU(new CoroutineAdapterKt$asListenableFuture$1$1(completer, interfaceC2437x288c8471));
        return obj;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ InterfaceFutureC0647g3 m13517ixm(InterfaceC2437x288c8471 interfaceC2437x288c8471, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return m13515EcrQTnpuWeUzy(interfaceC2437x288c8471, obj);
    }
}
