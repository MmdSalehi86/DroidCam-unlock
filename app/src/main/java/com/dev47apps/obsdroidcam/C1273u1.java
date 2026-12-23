package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1273u1 extends AbstractC2606hKqkFVOX {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f20095puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final B0 f20096jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f20097qkFVOXoBRSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1273u1(A0 a0, B0 b0) {
        super(a0, b0, null);
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(b0, "value");
        this.f20096jtfZsNJMlC = b0;
        this.f20097qkFVOXoBRSAaY = mo20668fZsNJMlCixm().size();
        this.f20095puWeUzyhK = -1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0563e9
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public String mo20122vIEcrQTnpuWeU(InterfaceC0213Eh interfaceC0213Eh, int i) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "desc");
        return String.valueOf(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2606hKqkFVOX
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public N0 mo20669SAaYbLdH(String str) {
        N.m18278jtfZsNJMlC(str, "tag");
        return mo20668fZsNJMlCixm().get(Integer.parseInt(str));
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1660Cixm
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public int mo17986DjtfZsNJMl(InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "descriptor");
        int i = this.f20095puWeUzyhK;
        if (i >= this.f20097qkFVOXoBRSAaY - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f20095puWeUzyhK = i2;
        return i2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2606hKqkFVOX
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public B0 mo20668fZsNJMlCixm() {
        return this.f20096jtfZsNJMlC;
    }
}
