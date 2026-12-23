package androidx.p001datastore.core;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2153hKqkFVOXoB;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2153hKqkFVOXoB(c = "androidx.datastore.core.SingleProcessDataStore$actor$3", f = "SingleProcessDataStore.kt", l = {239, 242}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "msg", "Lcom/dev47apps/obsdroidcam/Ho;", "<anonymous>", "(Landroidx/datastore/core/SingleProcessDataStore$Message;)V"}, k = 3, mv = {1, 5, 1})
public final class SingleProcessDataStore$actor$3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ SingleProcessDataStore f5796VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public /* synthetic */ Object f5797EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f5798hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleProcessDataStore$actor$3(SingleProcessDataStore singleProcessDataStore, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f5796VOXoBRSAa = singleProcessDataStore;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        SingleProcessDataStore$actor$3 singleProcessDataStore$actor$3 = new SingleProcessDataStore$actor$3(this.f5796VOXoBRSAa, viecrqtn);
        singleProcessDataStore$actor$3.f5797EcrQTnpuWeUz = obj;
        return singleProcessDataStore$actor$3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        if (r4.f5796VOXoBRSAa.m5882OXoBRSAaYbL((androidx.datastore.core.SingleProcessDataStore.Message.Read) r5, r4) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r4.f5796VOXoBRSAa.m5877DjtfZsNJMl((androidx.datastore.core.SingleProcessDataStore.Message.Update) r5, r4) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        return r0;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i = this.f5798hKqkFVOX;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            SingleProcessDataStore.Message message = (SingleProcessDataStore.Message) this.f5797EcrQTnpuWeUz;
            if (message instanceof SingleProcessDataStore.Message.Read) {
                this.f5798hKqkFVOX = 1;
            } else if (message instanceof SingleProcessDataStore.Message.Update) {
                this.f5798hKqkFVOX = 2;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object invoke(SingleProcessDataStore.Message message, vIEcrQTn viecrqtn) {
        return ((SingleProcessDataStore$actor$3) create(message, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }
}
