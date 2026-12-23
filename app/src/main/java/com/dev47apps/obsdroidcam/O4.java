package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.flv.ME.GTuSOo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class O4 implements InterfaceC0213Eh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC0213Eh f17429EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f17430RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC0213Eh f17431ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f17432zyhKqkFVOX;

    public /* synthetic */ O4(String str, InterfaceC0213Eh interfaceC0213Eh, InterfaceC0213Eh interfaceC0213Eh2, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(str, interfaceC0213Eh, interfaceC0213Eh2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O4)) {
            return false;
        }
        O4 o4 = (O4) obj;
        return N.m18265EcrQTnpuWeUzy(mo17156zyhKqkFVOX(), o4.mo17156zyhKqkFVOX()) && N.m18265EcrQTnpuWeUzy(this.f17429EcrQTnpuWeUzy, o4.f17429EcrQTnpuWeUzy) && N.m18265EcrQTnpuWeUzy(this.f17431ixm, o4.f17431ixm);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    public List getAnnotations() {
        return InterfaceC0213Eh.zyhKqkFVOX.m17332zyhKqkFVOX(this);
    }

    public int hashCode() {
        return (((mo17156zyhKqkFVOX().hashCode() * 31) + this.f17429EcrQTnpuWeUzy.hashCode()) * 31) + this.f17431ixm.hashCode();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    public boolean isInline() {
        return InterfaceC0213Eh.zyhKqkFVOX.m17330EcrQTnpuWeUzy(this);
    }

    public String toString() {
        return mo17156zyhKqkFVOX() + '(' + this.f17429EcrQTnpuWeUzy + ", " + this.f17431ixm + ')';
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo17151RSAaYb(String str) {
        N.m18278jtfZsNJMlC(str, "name");
        Integer numM18046zyhKqkFVOX = Lk.m18046zyhKqkFVOX(str);
        if (numM18046zyhKqkFVOX != null) {
            return numM18046zyhKqkFVOX.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid map index");
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public InterfaceC0213Eh mo17153lCixm(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 == 0) {
                return this.f17429EcrQTnpuWeUzy;
            }
            if (i2 == 1) {
                return this.f17431ixm;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + mo17156zyhKqkFVOX() + " expects only non-negative indices").toString());
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo17154ixm() {
        return InterfaceC0213Eh.zyhKqkFVOX.m17331ixm(this);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public List mo17155puWeUzyhK(int i) {
        if (i >= 0) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + mo17156zyhKqkFVOX() + " expects only non-negative indices").toString());
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public String mo17156zyhKqkFVOX() {
        return this.f17432zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public int mo17157jtfZsNJMlC() {
        return this.f17430RSAaYb;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public String mo17158qkFVOXoBRSAaY(int i) {
        return String.valueOf(i);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public AbstractC0261Kh mo17159oBRSAaY() {
        return Tk.ixm.f17821zyhKqkFVOX;
    }

    public O4(String str, InterfaceC0213Eh interfaceC0213Eh, InterfaceC0213Eh interfaceC0213Eh2) {
        this.f17432zyhKqkFVOX = str;
        this.f17429EcrQTnpuWeUzy = interfaceC0213Eh;
        this.f17431ixm = interfaceC0213Eh2;
        this.f17430RSAaYb = 2;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0213Eh
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo17152fZsNJMl(int i) {
        if (i >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + mo17156zyhKqkFVOX() + GTuSOo.dpNSeNzmUSf).toString());
    }
}
