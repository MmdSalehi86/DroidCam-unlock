package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ሸª㾏ºᤛEᛚcヲrḄîᝅQᖗø㲾TㅪnᱡÌ㪙pⰏuညWᴾõⱒe㜌UあÈ㥓É㼜ÚⅢzⲽû㐉yὒÅᆀÃ㚵ÄὗïቱÝ㰀hⶓô㸿K㖗ÏㄮÂㅩq, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EcrQTnpuWeUzyhKq extends Hl {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f20662VOXoBRSAa;

    public EcrQTnpuWeUzyhKq(int i) {
        this.f20662VOXoBRSAa = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            vIEcrQTn viecrqtnMo22322ixm = mo22322ixm();
            N.m18267RSAaYb(viecrqtnMo22322ixm, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C1975gwGPDjtfZsNJM c1975gwGPDjtfZsNJM = (C1975gwGPDjtfZsNJM) viecrqtnMo22322ixm;
            vIEcrQTn viecrqtn = c1975gwGPDjtfZsNJM.f22111LdHgwGPDjtfZsNJM;
            Object obj = c1975gwGPDjtfZsNJM.f22110zyhKqkFVO;
            InterfaceC2263LdHgwGPDjt context = viecrqtn.getContext();
            Object objM20718lCixm = AbstractC0897lm.m20718lCixm(context, obj);
            InterfaceC0912m0 interfaceC0912m0 = null;
            Ao aoM25714qkFVOXoB = objM20718lCixm != AbstractC0897lm.f19489zyhKqkFVOX ? npuWeUzyhKqk.m25714qkFVOXoB(viecrqtn, context, objM20718lCixm) : null;
            try {
                InterfaceC2263LdHgwGPDjt context2 = viecrqtn.getContext();
                Object objMo22324YbLdHgwGPDjtfZsN = mo22324YbLdHgwGPDjtfZsN();
                Throwable thMo22326oBRSAaY = mo22326oBRSAaY(objMo22324YbLdHgwGPDjtfZsN);
                if (thMo22326oBRSAaY == null && AbstractC2105HgwGPDjtfZsNJMl.m24814EcrQTnpuWeUzy(this.f20662VOXoBRSAa)) {
                    interfaceC0912m0 = (InterfaceC0912m0) context2.get(InterfaceC0912m0.f19512zyhKq);
                }
                if (interfaceC0912m0 != null && !interfaceC0912m0.mo20345ixm()) {
                    CancellationException cancellationExceptionMo20346EcrQTnpuWeUz = interfaceC0912m0.mo20346EcrQTnpuWeUz();
                    mo22323zyhKqkFVOX(objMo22324YbLdHgwGPDjtfZsN, cancellationExceptionMo20346EcrQTnpuWeUz);
                    C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                    viecrqtn.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(cancellationExceptionMo20346EcrQTnpuWeUz)));
                } else if (thMo22326oBRSAaY != null) {
                    C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                    viecrqtn.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(thMo22326oBRSAaY)));
                } else {
                    C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
                    viecrqtn.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(mo22325jtfZsNJMlC(objMo22324YbLdHgwGPDjtfZsN)));
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
            } finally {
                if (aoM25714qkFVOXoB == null || aoM25714qkFVOXoB.m16963XoBRSAaYbLdH()) {
                    AbstractC0897lm.m20722jtfZsNJMlC(context, objM20718lCixm);
                }
            }
        } catch (vIEcrQTnpuWeUz e) {
            AbstractC1982Cixm.m24360zyhKqkFVOX(mo22322ixm().getContext(), e.getCause());
        } catch (Throwable th) {
            m22321fZsNJMl(th);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m22321fZsNJMl(Throwable th) {
        AbstractC1982Cixm.m24360zyhKqkFVOX(mo22322ixm().getContext(), new jtfZs("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract vIEcrQTn mo22322ixm();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public abstract Object mo22324YbLdHgwGPDjtfZsN();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Throwable mo22326oBRSAaY(Object obj) {
        hKqkFVOXoBRS hkqkfvoxobrs = obj instanceof hKqkFVOXoBRS ? (hKqkFVOXoBRS) obj : null;
        if (hkqkfvoxobrs != null) {
            return hkqkfvoxobrs.f20783zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Object mo22325jtfZsNJMlC(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo22323zyhKqkFVOX(Object obj, Throwable th) {
    }
}
