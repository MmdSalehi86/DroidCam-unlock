package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0868l1 extends AbstractC2606hKqkFVOX {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AbstractC0823k1 f19386jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0868l1(A0 a0, AbstractC0823k1 abstractC0823k1) {
        super(a0, abstractC0823k1, null);
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(abstractC0823k1, "value");
        this.f19386jtfZsNJMlC = abstractC0823k1;
        m17345LdHgwGPDjtfZ("primitive");
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2606hKqkFVOX
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public N0 mo20669SAaYbLdH(String str) {
        N.m18278jtfZsNJMlC(str, "tag");
        if (str == "primitive") {
            return mo20668fZsNJMlCixm();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1660Cixm
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public int mo17986DjtfZsNJMl(InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "descriptor");
        return 0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2606hKqkFVOX
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC0823k1 mo20668fZsNJMlCixm() {
        return this.f19386jtfZsNJMlC;
    }
}
