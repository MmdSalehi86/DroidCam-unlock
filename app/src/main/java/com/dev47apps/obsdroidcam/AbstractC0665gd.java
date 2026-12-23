package com.dev47apps.obsdroidcam;

import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0665gd extends AbstractC2451XoBRSA {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC0213Eh f19055EcrQTnpuWeUzy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0665gd(S1 s1) {
        super(s1, null);
        N.m18278jtfZsNJMlC(s1, "primitiveSerializer");
        this.f19055EcrQTnpuWeUzy = new C0620fd(s1.getDescriptor());
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        return m25029jtfZsNJMlC(puweuzyh, null);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2451XoBRSA, com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return this.f19055EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2451XoBRSA, com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        int iMo17201oBRSAaY = mo17201oBRSAaY(obj);
        InterfaceC0213Eh interfaceC0213Eh = this.f19055EcrQTnpuWeUzy;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo17483lCixm = interfaceC2499zyhKqkFVOX.mo17483lCixm(interfaceC0213Eh, iMo17201oBRSAaY);
        mo17193lCixm(interfaceC1859YbLdHgwGPDjMo17483lCixm, obj, iMo17201oBRSAaY);
        interfaceC1859YbLdHgwGPDjMo17483lCixm.mo17501ixm(interfaceC0213Eh);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final Iterator mo19310RSAaYb(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final int mo19308EcrQTnpuWeUzy(AbstractC0575ed abstractC0575ed) {
        N.m18278jtfZsNJMlC(abstractC0575ed, "<this>");
        return abstractC0575ed.mo17129RSAaYb();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public abstract void mo17193lCixm(InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, Object obj, int i);

    @Override // com.dev47apps.obsdroidcam.AbstractC2451XoBRSA
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo19452zyhKq(AbstractC0575ed abstractC0575ed, int i, Object obj) {
        N.m18278jtfZsNJMlC(abstractC0575ed, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final AbstractC0575ed mo19316zyhKqkFVOX() {
        return (AbstractC0575ed) mo17197YbLdHgwGPDjtfZsN(mo17200OXoBRSAaYbL());
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object mo19309DjtfZs(AbstractC0575ed abstractC0575ed) {
        N.m18278jtfZsNJMlC(abstractC0575ed, "<this>");
        return abstractC0575ed.mo17130zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public abstract Object mo17200OXoBRSAaYbL();

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo19315ixm(AbstractC0575ed abstractC0575ed, int i) {
        N.m18278jtfZsNJMlC(abstractC0575ed, "<this>");
        abstractC0575ed.mo17128EcrQTnpuWeUzy(i);
    }
}
