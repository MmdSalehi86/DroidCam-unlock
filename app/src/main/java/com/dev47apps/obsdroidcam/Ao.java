package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes3.dex */
public final class Ao extends C0624fh {
    public volatile boolean threadLocalIsSet;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final ThreadLocal f16507LdHgwGPDjtfZsNJM;

    /* JADX WARN: Illegal instructions before constructor call */
    public Ao(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, vIEcrQTn viecrqtn) {
        Co co = Co.f16644hKqkFVOX;
        super(interfaceC2263LdHgwGPDjt.get(co) == null ? interfaceC2263LdHgwGPDjt.plus(co) : interfaceC2263LdHgwGPDjt, viecrqtn);
        this.f16507LdHgwGPDjtfZsNJM = new ThreadLocal();
        if (viecrqtn.getContext().get(InterfaceC2155QTnpuWeUzy.f22767oBRSAaY) instanceof AbstractC2035oBRSAaYbLdH) {
            return;
        }
        Object objM20718lCixm = AbstractC0897lm.m20718lCixm(interfaceC2263LdHgwGPDjt, null);
        AbstractC0897lm.m20722jtfZsNJMlC(interfaceC2263LdHgwGPDjt, objM20718lCixm);
        m16964RSAaYbLdHgwGPDjt(interfaceC2263LdHgwGPDjt, objM20718lCixm);
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final boolean m16963XoBRSAaYbLdH() {
        boolean z = this.threadLocalIsSet && this.f16507LdHgwGPDjtfZsNJM.get() == null;
        this.f16507LdHgwGPDjtfZsNJM.remove();
        return !z;
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void m16964RSAaYbLdHgwGPDjt(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Object obj) {
        this.threadLocalIsSet = true;
        this.f16507LdHgwGPDjtfZsNJM.set(AbstractC1393wn.m21734zyhKqkFVOX(interfaceC2263LdHgwGPDjt, obj));
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final void m16965qkFVOXoBRSAaY() {
        if (this.threadLocalIsSet) {
            C0239Ib c0239Ib = (C0239Ib) this.f16507LdHgwGPDjtfZsNJM.get();
            if (c0239Ib != null) {
                AbstractC0897lm.m20722jtfZsNJMlC((InterfaceC2263LdHgwGPDjt) c0239Ib.m17687zyhKqkFVOX(), c0239Ib.m17684EcrQTnpuWeUzy());
            }
            this.f16507LdHgwGPDjtfZsNJM.remove();
        }
    }

    @Override // com.dev47apps.obsdroidcam.C0624fh
    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public void mo16966npuWeUzy() {
        m16965qkFVOXoBRSAaY();
    }

    @Override // com.dev47apps.obsdroidcam.C0624fh, com.dev47apps.obsdroidcam.DjtfZs
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public void mo16967fZsNJMl(Object obj) {
        m16965qkFVOXoBRSAaY();
        Object objM25863zyhKqkFVOX = AbstractC2469KqkFVOX.m25863zyhKqkFVOX(obj, this.f19011RSAaY);
        vIEcrQTn viecrqtn = this.f19011RSAaY;
        InterfaceC2263LdHgwGPDjt context = viecrqtn.getContext();
        Object objM20718lCixm = AbstractC0897lm.m20718lCixm(context, null);
        Ao aoM25714qkFVOXoB = objM20718lCixm != AbstractC0897lm.f19489zyhKqkFVOX ? npuWeUzyhKqk.m25714qkFVOXoB(viecrqtn, context, objM20718lCixm) : null;
        try {
            this.f19011RSAaY.resumeWith(objM25863zyhKqkFVOX);
            Ho ho = Ho.f16996zyhKqkFVOX;
        } finally {
            if (aoM25714qkFVOXoB == null || aoM25714qkFVOXoB.m16963XoBRSAaYbLdH()) {
                AbstractC0897lm.m20722jtfZsNJMlC(context, objM20718lCixm);
            }
        }
    }
}
