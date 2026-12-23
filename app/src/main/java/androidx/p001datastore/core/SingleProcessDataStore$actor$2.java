package androidx.p001datastore.core;

import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2326xm;
import com.dev47apps.obsdroidcam.N;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "msg", "", "ex", "Lcom/dev47apps/obsdroidcam/Ho;", "<anonymous>", "(Landroidx/datastore/core/SingleProcessDataStore$Message;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
public final class SingleProcessDataStore$actor$2 extends AbstractC1004o2 implements InterfaceC1999vIEcrQ {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final SingleProcessDataStore$actor$2 f5795hKqkFVOX = new SingleProcessDataStore$actor$2();

    public SingleProcessDataStore$actor$2() {
        super(2);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m5893zyhKqkFVOX((SingleProcessDataStore.Message) obj, (Throwable) obj2);
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m5893zyhKqkFVOX(SingleProcessDataStore.Message message, Throwable th) {
        N.m18278jtfZsNJMlC(message, "msg");
        if (message instanceof SingleProcessDataStore.Message.Update) {
            InterfaceC2326xm ack = ((SingleProcessDataStore.Message.Update) message).getAck();
            if (th == null) {
                th = new CancellationException(QoFXof.BWOk);
            }
            ack.mo25536Cixm(th);
        }
    }
}
