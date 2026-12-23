package com.dev47apps.obsdroidcam;

import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1363w1 extends C1183s1 {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final List f20208DjtfZs;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int f20209qkFVOXoB;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final C0645g1 f20210YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f20211zyhKq;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1363w1(A0 a0, C0645g1 c0645g1) {
        super(a0, c0645g1, null, null, 12, null);
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(c0645g1, "value");
        this.f20210YbLdHgwGPDjtfZsN = c0645g1;
        List listM25145EcrQTnpuW = AbstractC2183aYbLdHgw.m25145EcrQTnpuW(mo20668fZsNJMlCixm().keySet());
        this.f20208DjtfZs = listM25145EcrQTnpuW;
        this.f20209qkFVOXoB = listM25145EcrQTnpuW.size() * 2;
        this.f20211zyhKq = -1;
    }

    @Override // com.dev47apps.obsdroidcam.C1183s1, com.dev47apps.obsdroidcam.AbstractC0563e9
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public String mo20122vIEcrQTnpuWeU(InterfaceC0213Eh interfaceC0213Eh, int i) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "desc");
        return (String) this.f20208DjtfZs.get(i / 2);
    }

    @Override // com.dev47apps.obsdroidcam.C1183s1, com.dev47apps.obsdroidcam.AbstractC2606hKqkFVOX
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: merged with bridge method [inline-methods] */
    public C0645g1 mo20668fZsNJMlCixm() {
        return this.f20210YbLdHgwGPDjtfZsN;
    }

    @Override // com.dev47apps.obsdroidcam.C1183s1, com.dev47apps.obsdroidcam.AbstractC2606hKqkFVOX
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public N0 mo20669SAaYbLdH(String str) {
        N.m18278jtfZsNJMlC(str, "tag");
        return this.f20211zyhKq % 2 == 0 ? P0.m18397ixm(str) : (N0) V4.m19184jtfZsNJMlC(mo20668fZsNJMlCixm(), str);
    }

    @Override // com.dev47apps.obsdroidcam.C1183s1, com.dev47apps.obsdroidcam.InterfaceC1660Cixm
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public int mo17986DjtfZsNJMl(InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "descriptor");
        int i = this.f20211zyhKq;
        if (i >= this.f20209qkFVOXoB - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f20211zyhKq = i2;
        return i2;
    }

    @Override // com.dev47apps.obsdroidcam.C1183s1, com.dev47apps.obsdroidcam.AbstractC2606hKqkFVOX, com.dev47apps.obsdroidcam.InterfaceC1660Cixm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo21336ixm(InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "descriptor");
    }
}
