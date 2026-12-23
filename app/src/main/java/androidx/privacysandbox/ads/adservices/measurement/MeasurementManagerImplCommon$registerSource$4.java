package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2153hKqkFVOXoB;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2153hKqkFVOXoB(c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4", f = "MeasurementManagerImplCommon.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;", "Lcom/dev47apps/obsdroidcam/Ho;", "<anonymous>", "(Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;)V"}, k = 3, mv = {1, 8, 0})
public final class MeasurementManagerImplCommon$registerSource$4 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ SourceRegistrationRequest f13730VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ MeasurementManagerImplCommon f13731RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public /* synthetic */ Object f13732EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f13733hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeasurementManagerImplCommon$registerSource$4(SourceRegistrationRequest sourceRegistrationRequest, MeasurementManagerImplCommon measurementManagerImplCommon, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f13730VOXoBRSAa = sourceRegistrationRequest;
        this.f13731RSAaY = measurementManagerImplCommon;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        MeasurementManagerImplCommon$registerSource$4 measurementManagerImplCommon$registerSource$4 = new MeasurementManagerImplCommon$registerSource$4(this.f13730VOXoBRSAa, this.f13731RSAaY, viecrqtn);
        measurementManagerImplCommon$registerSource$4.f13732EcrQTnpuWeUz = obj;
        return measurementManagerImplCommon$registerSource$4;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        P.m18390jtfZsNJMlC();
        if (this.f13733hKqkFVOX != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.f13732EcrQTnpuWeUz;
        List registrationUris = this.f13730VOXoBRSAa.getRegistrationUris();
        MeasurementManagerImplCommon measurementManagerImplCommon = this.f13731RSAaY;
        SourceRegistrationRequest sourceRegistrationRequest = this.f13730VOXoBRSAa;
        Iterator it = registrationUris.iterator();
        while (it.hasNext()) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new MeasurementManagerImplCommon$registerSource$4$1$1(measurementManagerImplCommon, (Uri) it.next(), sourceRegistrationRequest, null), 3, null);
        }
        return Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object invoke(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, vIEcrQTn viecrqtn) {
        return ((MeasurementManagerImplCommon$registerSource$4) create(interfaceC2206gwGPDjtfZsNJM, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }
}
