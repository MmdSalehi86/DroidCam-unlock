package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0219Ff;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1432xh;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1342vh;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2153hKqkFVOXoB;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2153hKqkFVOXoB(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {409, 411}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/dev47apps/obsdroidcam/xh;", "Landroid/view/View;", "Lcom/dev47apps/obsdroidcam/Ho;", "<anonymous>", "(Lcom/dev47apps/obsdroidcam/xh;)V"}, k = 3, mv = {1, 8, 0})
final class ViewKt$allViews$1 extends AbstractC0219Ff implements InterfaceC1999vIEcrQ {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ View f5416VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public /* synthetic */ Object f5417EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f5418hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f5416VOXoBRSAa = view;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.f5416VOXoBRSAa, viecrqtn);
        viewKt$allViews$1.f5417EcrQTnpuWeUz = obj;
        return viewKt$allViews$1;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(AbstractC1432xh abstractC1432xh, vIEcrQTn viecrqtn) {
        return ((ViewKt$allViews$1) create(abstractC1432xh, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r1.m21885ixm(r5, r4) == r0) goto L17;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        AbstractC1432xh abstractC1432xh;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i = this.f5418hKqkFVOX;
        if (i != 0) {
            if (i == 1) {
                abstractC1432xh = (AbstractC1432xh) this.f5417EcrQTnpuWeUz;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        abstractC1432xh = (AbstractC1432xh) this.f5417EcrQTnpuWeUz;
        View view = this.f5416VOXoBRSAa;
        this.f5417EcrQTnpuWeUz = abstractC1432xh;
        this.f5418hKqkFVOX = 1;
        if (abstractC1432xh.mo21724EcrQTnpuWeUzy(view, this) != objM18390jtfZsNJMlC) {
        }
        return objM18390jtfZsNJMlC;
        View view2 = this.f5416VOXoBRSAa;
        if (view2 instanceof ViewGroup) {
            InterfaceC1342vh interfaceC1342vhM5139EcrQTnpuWeUzy = ViewGroupKt.m5139EcrQTnpuWeUzy((ViewGroup) view2);
            this.f5417EcrQTnpuWeUz = null;
            this.f5418hKqkFVOX = 2;
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
