package androidx.p001datastore.core;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Lcom/dev47apps/obsdroidcam/Ho;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
public final class SingleProcessDataStore$actor$1 extends AbstractC1004o2 implements InterfaceC1907DjtfZs {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ SingleProcessDataStore f5794hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleProcessDataStore$actor$1(SingleProcessDataStore singleProcessDataStore) {
        super(1);
        this.f5794hKqkFVOX = singleProcessDataStore;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m5892zyhKqkFVOX((Throwable) obj);
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m5892zyhKqkFVOX(Throwable th) {
        if (th != null) {
            this.f5794hKqkFVOX.downstreamFlow.setValue(new Final(th));
        }
        SingleProcessDataStore.Companion companion = SingleProcessDataStore.INSTANCE;
        Object objM5885EcrQTnpuWeUzy = companion.m5885EcrQTnpuWeUzy();
        SingleProcessDataStore singleProcessDataStore = this.f5794hKqkFVOX;
        synchronized (objM5885EcrQTnpuWeUzy) {
            companion.m5886zyhKqkFVOX().remove(singleProcessDataStore.m5883zyhKqkFVOX().getAbsolutePath());
            Ho ho = Ho.f16996zyhKqkFVOX;
        }
    }
}
