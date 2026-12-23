package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0260Kg implements Serializable, InterfaceC1049p2 {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final zyhKqkFVOX f17165RSAaY = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final AtomicReferenceFieldUpdater f17166LdHgwGPDjtfZsNJM = AtomicReferenceFieldUpdater.newUpdater(C0260Kg.class, Object.class, "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz");

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object f17167VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile Object f17168EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile gwGPDjtfZ f17169hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Kg$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    public C0260Kg(gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "initializer");
        this.f17169hKqkFVOX = gwgpdjtfz;
        Wn wn = Wn.f18118zyhKqkFVOX;
        this.f17168EcrQTnpuWeUz = wn;
        this.f17167VOXoBRSAa = wn;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1049p2
    public Object getValue() {
        Object obj = this.f17168EcrQTnpuWeUz;
        Wn wn = Wn.f18118zyhKqkFVOX;
        if (obj != wn) {
            return obj;
        }
        gwGPDjtfZ gwgpdjtfz = this.f17169hKqkFVOX;
        if (gwgpdjtfz != null) {
            Object objInvoke = gwgpdjtfz.invoke();
            if (AbstractC1691zyhKq.m22949zyhKqkFVOX(f17166LdHgwGPDjtfZsNJM, this, wn, objInvoke)) {
                this.f17169hKqkFVOX = null;
                return objInvoke;
            }
        }
        return this.f17168EcrQTnpuWeUz;
    }

    public String toString() {
        return m17943zyhKqkFVOX() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m17943zyhKqkFVOX() {
        return this.f17168EcrQTnpuWeUz != Wn.f18118zyhKqkFVOX;
    }
}
