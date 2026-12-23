package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㘔VὺçⳔOጞÕၡØ㱴XὢÞᱦö㮆Ò㨰äᴖo㥁BỺíⰂüⱊÎ㴾Ô㹆ý㕾R㖵S㾍A㗬Ñⱗaᖌêㄩã㲊æ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2145VOXoBRSAa {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final void m25056EcrQTnpuWeUzy(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, CancellationException cancellationException) {
        InterfaceC0912m0 interfaceC0912m0 = (InterfaceC0912m0) interfaceC2206gwGPDjtfZsNJM.getCoroutineContext().get(InterfaceC0912m0.f19512zyhKq);
        if (interfaceC0912m0 != null) {
            interfaceC0912m0.mo20348oBRSAaY(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC2206gwGPDjtfZsNJM).toString());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Object m25057RSAaYb(InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, vIEcrQTn viecrqtn) {
        C0624fh c0624fh = new C0624fh(viecrqtn.getContext(), viecrqtn);
        Object objM17143EcrQTnpuWeUzy = Bo.m17143EcrQTnpuWeUzy(c0624fh, c0624fh, interfaceC1999vIEcrQ);
        if (objM17143EcrQTnpuWeUzy == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM17143EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ void m25058ixm(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        m25056EcrQTnpuWeUzy(interfaceC2206gwGPDjtfZsNJM, cancellationException);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final InterfaceC2206gwGPDjtfZsNJM m25059zyhKqkFVOX(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        if (interfaceC2263LdHgwGPDjt.get(InterfaceC0912m0.f19512zyhKq) == null) {
            interfaceC2263LdHgwGPDjt = interfaceC2263LdHgwGPDjt.plus(AbstractC1317v0.m21625EcrQTnpuWeUzy(null, 1, null));
        }
        return new C2175fZsNJMlCixm(interfaceC2263LdHgwGPDjt);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean m25060jtfZsNJMlC(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        InterfaceC0912m0 interfaceC0912m0 = (InterfaceC0912m0) interfaceC2206gwGPDjtfZsNJM.getCoroutineContext().get(InterfaceC0912m0.f19512zyhKq);
        if (interfaceC0912m0 != null) {
            return interfaceC0912m0.mo20345ixm();
        }
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final void m25061oBRSAaY(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        AbstractC1272u0.m21556jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM.getCoroutineContext());
    }
}
