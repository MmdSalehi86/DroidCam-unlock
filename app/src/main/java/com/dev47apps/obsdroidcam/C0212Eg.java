package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0212Eg extends AbstractC1771ixm implements InterfaceC2025vIEcrQTnpuWeUzy, XoBRSAaYbLdHgwGPD {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f16775VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public InterfaceC2263LdHgwGPDjt f16776RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final InterfaceC2263LdHgwGPDjt f16777EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public vIEcrQTn f16778LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC2025vIEcrQTnpuWeUzy f16779hKqkFVOX;

    public C0212Eg(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        super(C0483ca.f18530hKqkFVOX, C2230YbLdHgw.f22967hKqkFVOX);
        this.f16779hKqkFVOX = interfaceC2025vIEcrQTnpuWeUzy;
        this.f16777EcrQTnpuWeUz = interfaceC2263LdHgwGPDjt;
        this.f16775VOXoBRSAa = ((Number) interfaceC2263LdHgwGPDjt.fold(0, new InterfaceC1999vIEcrQ() { // from class: com.dev47apps.obsdroidcam.Dg
            @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0212Eg.m17325DjtfZs(((Integer) obj).intValue(), (InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy) obj2));
            }
        })).intValue();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final int m17325DjtfZs(int i, InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        return i + 1;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public Object emit(Object obj, vIEcrQTn viecrqtn) {
        try {
            Object objM17329zyhKq = m17329zyhKq(viecrqtn, obj);
            if (objM17329zyhKq == P.m18390jtfZsNJMlC()) {
                AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
            }
            return objM17329zyhKq == P.m18390jtfZsNJMlC() ? objM17329zyhKq : Ho.f16996zyhKqkFVOX;
        } catch (Throwable th) {
            this.f16776RSAaY = new C2191qkFVOXoB(th, viecrqtn.getContext());
            throw th;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm, com.dev47apps.obsdroidcam.XoBRSAaYbLdHgwGPD
    public XoBRSAaYbLdHgwGPD getCallerFrame() {
        vIEcrQTn viecrqtn = this.f16778LdHgwGPDjtfZsNJM;
        if (viecrqtn instanceof XoBRSAaYbLdHgwGPD) {
            return (XoBRSAaYbLdHgwGPD) viecrqtn;
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1771ixm, com.dev47apps.obsdroidcam.vIEcrQTn
    public InterfaceC2263LdHgwGPDjt getContext() {
        InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt = this.f16776RSAaY;
        return interfaceC2263LdHgwGPDjt == null ? C2230YbLdHgw.f22967hKqkFVOX : interfaceC2263LdHgwGPDjt;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public Object invokeSuspend(Object obj) {
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(obj);
        if (thM17583oBRSAaY != null) {
            this.f16776RSAaY = new C2191qkFVOXoB(thM17583oBRSAaY, getContext());
        }
        vIEcrQTn viecrqtn = this.f16778LdHgwGPDjtfZsNJM;
        if (viecrqtn != null) {
            viecrqtn.resumeWith(obj);
        }
        return P.m18390jtfZsNJMlC();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1771ixm, com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m17327RSAaYbLdHgwGP(C2191qkFVOXoB c2191qkFVOXoB, Object obj) {
        throw new IllegalStateException(Fk.m17468fZsNJMl("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + c2191qkFVOXoB.f22855EcrQTnpuWeUz + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m17328YbLdHgwGPDjtfZsN(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt2, Object obj) {
        if (interfaceC2263LdHgwGPDjt2 instanceof C2191qkFVOXoB) {
            m17327RSAaYbLdHgwGP((C2191qkFVOXoB) interfaceC2263LdHgwGPDjt2, obj);
        }
        AbstractC0236Hg.m17634EcrQTnpuWeUzy(this, interfaceC2263LdHgwGPDjt);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Object m17329zyhKq(vIEcrQTn viecrqtn, Object obj) {
        InterfaceC2263LdHgwGPDjt context = viecrqtn.getContext();
        AbstractC1272u0.m21556jtfZsNJMlC(context);
        InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt = this.f16776RSAaY;
        if (interfaceC2263LdHgwGPDjt != context) {
            m17328YbLdHgwGPDjtfZsN(context, interfaceC2263LdHgwGPDjt, obj);
            this.f16776RSAaY = context;
        }
        this.f16778LdHgwGPDjtfZsNJM = viecrqtn;
        InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA = AbstractC0220Fg.f16862zyhKqkFVOX;
        InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = this.f16779hKqkFVOX;
        N.m18267RSAaYb(interfaceC2025vIEcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        N.m18267RSAaYb(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = interfaceC2260KqkFVOXoBRSA.invoke(interfaceC2025vIEcrQTnpuWeUzy, obj, this);
        if (!N.m18265EcrQTnpuWeUzy(objInvoke, P.m18390jtfZsNJMlC())) {
            this.f16778LdHgwGPDjtfZsNJM = null;
        }
        return objInvoke;
    }
}
