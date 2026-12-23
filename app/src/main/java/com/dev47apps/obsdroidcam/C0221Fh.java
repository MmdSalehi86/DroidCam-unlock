package com.dev47apps.obsdroidcam;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Fh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0221Fh implements InterfaceC0213Eh, InterfaceC1831YbLdHgwGPDjtf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f16864EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Set f16865ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC0213Eh f16866zyhKqkFVOX;

    public C0221Fh(InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "original");
        this.f16866zyhKqkFVOX = interfaceC0213Eh;
        this.f16864EcrQTnpuWeUzy = interfaceC0213Eh.mo17156zyhKqkFVOX() + '?';
        this.f16865ixm = AbstractC1202sc.m21365zyhKqkFVOX(interfaceC0213Eh);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0221Fh) && N.m18265EcrQTnpuWeUzy(this.f16866zyhKqkFVOX, ((C0221Fh) obj).f16866zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    public List getAnnotations() {
        return this.f16866zyhKqkFVOX.getAnnotations();
    }

    public int hashCode() {
        return this.f16866zyhKqkFVOX.hashCode() * 31;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    public boolean isInline() {
        return this.f16866zyhKqkFVOX.isInline();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f16866zyhKqkFVOX);
        sb.append('?');
        return sb.toString();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1831YbLdHgwGPDjtf
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Set mo17463EcrQTnpuWeUzy() {
        return this.f16865ixm;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17151RSAaYb(String str) {
        N.m18278jtfZsNJMlC(str, "name");
        return this.f16866zyhKqkFVOX.mo17151RSAaYb(str);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo17152fZsNJMl(int i) {
        return this.f16866zyhKqkFVOX.mo17152fZsNJMl(i);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public InterfaceC0213Eh mo17153lCixm(int i) {
        return this.f16866zyhKqkFVOX.mo17153lCixm(i);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo17154ixm() {
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public List mo17155puWeUzyhK(int i) {
        return this.f16866zyhKqkFVOX.mo17155puWeUzyhK(i);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public String mo17156zyhKqkFVOX() {
        return this.f16864EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final InterfaceC0213Eh m17464YbLdHgwGPDjtfZsN() {
        return this.f16866zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public int mo17157jtfZsNJMlC() {
        return this.f16866zyhKqkFVOX.mo17157jtfZsNJMlC();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public String mo17158qkFVOXoBRSAaY(int i) {
        return this.f16866zyhKqkFVOX.mo17158qkFVOXoBRSAaY(i);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public AbstractC0261Kh mo17159oBRSAaY() {
        return this.f16866zyhKqkFVOX.mo17159oBRSAaY();
    }
}
