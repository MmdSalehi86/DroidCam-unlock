package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Lcom/dev47apps/obsdroidcam/Ho;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
public final class CoroutineAdapterKt$asListenableFuture$1$1 extends AbstractC1004o2 implements InterfaceC1907DjtfZs {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC2437x288c8471 f13685EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ CallbackToFutureAdapter.Completer f13686hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineAdapterKt$asListenableFuture$1$1(CallbackToFutureAdapter.Completer completer, InterfaceC2437x288c8471 interfaceC2437x288c8471) {
        super(1);
        this.f13686hKqkFVOX = completer;
        this.f13685EcrQTnpuWeUz = interfaceC2437x288c8471;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m13519zyhKqkFVOX((Throwable) obj);
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m13519zyhKqkFVOX(Throwable th) {
        if (th == null) {
            this.f13686hKqkFVOX.m2267ixm(this.f13685EcrQTnpuWeUz.mo22119fZsNJMl());
        } else if (th instanceof CancellationException) {
            this.f13686hKqkFVOX.m2266RSAaYb();
        } else {
            this.f13686hKqkFVOX.m2269jtfZsNJMlC(th);
        }
    }
}
