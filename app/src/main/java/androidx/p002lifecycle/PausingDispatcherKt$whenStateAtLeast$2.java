package androidx.p002lifecycle;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2153hKqkFVOXoB;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2153hKqkFVOXoB(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {Sdk.SDKError.Reason.AD_IS_LOADING_VALUE}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class PausingDispatcherKt$whenStateAtLeast$2 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ Lifecycle f6928VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ Lifecycle.State f6929RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public /* synthetic */ Object f6930EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1999vIEcrQ f6931LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f6932hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PausingDispatcherKt$whenStateAtLeast$2(Lifecycle lifecycle, Lifecycle.State state, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f6928VOXoBRSAa = lifecycle;
        this.f6929RSAaY = state;
        this.f6931LdHgwGPDjtfZsNJM = interfaceC1999vIEcrQ;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.f6928VOXoBRSAa, this.f6929RSAaY, this.f6931LdHgwGPDjtfZsNJM, viecrqtn);
        pausingDispatcherKt$whenStateAtLeast$2.f6930EcrQTnpuWeUz = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object invoke(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, vIEcrQTn viecrqtn) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(interfaceC2206gwGPDjtfZsNJM, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        LifecycleController lifecycleController;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i = this.f6932hKqkFVOX;
        if (i != 0) {
            if (i == 1) {
                lifecycleController = (LifecycleController) this.f6930EcrQTnpuWeUz;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                    lifecycleController.m7090EcrQTnpuWeUzy();
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    lifecycleController.m7090EcrQTnpuWeUzy();
                    throw th;
                }
            }
            throw new IllegalStateException(xBrkh.OLDDwlAepDRApLW);
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC0912m0 interfaceC0912m0 = (InterfaceC0912m0) ((InterfaceC2206gwGPDjtfZsNJM) this.f6930EcrQTnpuWeUz).getCoroutineContext().get(InterfaceC0912m0.f19512zyhKq);
        if (interfaceC0912m0 != null) {
            PausingDispatcher pausingDispatcher = new PausingDispatcher();
            LifecycleController lifecycleController2 = new LifecycleController(this.f6928VOXoBRSAa, this.f6929RSAaY, pausingDispatcher.dispatchQueue, interfaceC0912m0);
            try {
                InterfaceC1999vIEcrQ interfaceC1999vIEcrQ = this.f6931LdHgwGPDjtfZsNJM;
                this.f6930EcrQTnpuWeUz = lifecycleController2;
                this.f6932hKqkFVOX = 1;
                obj = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(pausingDispatcher, interfaceC1999vIEcrQ, this);
                if (obj == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
                lifecycleController = lifecycleController2;
                lifecycleController.m7090EcrQTnpuWeUzy();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                lifecycleController = lifecycleController2;
                lifecycleController.m7090EcrQTnpuWeUzy();
                throw th;
            }
        }
        throw new IllegalStateException("when[State] methods should have a parent job");
    }
}
