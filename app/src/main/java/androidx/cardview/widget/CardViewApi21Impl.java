package androidx.cardview.widget;

import android.content.res.ColorStateList;

/* JADX INFO: loaded from: classes.dex */
class CardViewApi21Impl implements CardViewImpl {
    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float mo1842EcrQTnpuWeUzy(CardViewDelegate cardViewDelegate) {
        return cardViewDelegate.mo1839oBRSAaY().getElevation();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void mo1843DjtfZs(CardViewDelegate cardViewDelegate, ColorStateList colorStateList) {
        m1852zyhKq(cardViewDelegate).m1864jtfZsNJMlC(colorStateList);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo1844RSAaYb(CardViewDelegate cardViewDelegate) {
        mo1848qkFVOXoB(cardViewDelegate, mo1853jtfZsNJMlC(cardViewDelegate));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public float mo1845fZsNJMl(CardViewDelegate cardViewDelegate) {
        return mo1849ixm(cardViewDelegate) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public float mo1846lCixm(CardViewDelegate cardViewDelegate) {
        return mo1849ixm(cardViewDelegate) * 2.0f;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m1847RSAaYbLdHgwGP(CardViewDelegate cardViewDelegate) {
        if (!cardViewDelegate.mo1836ixm()) {
            cardViewDelegate.mo1838jtfZsNJMlC(0, 0, 0, 0);
            return;
        }
        float fMo1853jtfZsNJMlC = mo1853jtfZsNJMlC(cardViewDelegate);
        float fMo1849ixm = mo1849ixm(cardViewDelegate);
        int iCeil = (int) Math.ceil(RoundRectDrawableWithShadow.m1868ixm(fMo1853jtfZsNJMlC, fMo1849ixm, cardViewDelegate.mo1834EcrQTnpuWeUzy()));
        int iCeil2 = (int) Math.ceil(RoundRectDrawableWithShadow.m1867RSAaYb(fMo1853jtfZsNJMlC, fMo1849ixm, cardViewDelegate.mo1834EcrQTnpuWeUzy()));
        cardViewDelegate.mo1838jtfZsNJMlC(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo1848qkFVOXoB(CardViewDelegate cardViewDelegate, float f) {
        m1852zyhKq(cardViewDelegate).m1865qkFVOXoBRSAaY(f, cardViewDelegate.mo1836ixm(), cardViewDelegate.mo1834EcrQTnpuWeUzy());
        m1847RSAaYbLdHgwGP(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float mo1849ixm(CardViewDelegate cardViewDelegate) {
        return m1852zyhKq(cardViewDelegate).m1859RSAaYb();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo1840puWeUzyhK() {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo1850zyhKqkFVOX(CardViewDelegate cardViewDelegate, float f) {
        m1852zyhKq(cardViewDelegate).m1862puWeUzyhK(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo1851YbLdHgwGPDjtfZsN(CardViewDelegate cardViewDelegate) {
        mo1848qkFVOXoB(cardViewDelegate, mo1853jtfZsNJMlC(cardViewDelegate));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final RoundRectDrawable m1852zyhKq(CardViewDelegate cardViewDelegate) {
        return (RoundRectDrawable) cardViewDelegate.mo1835RSAaYb();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float mo1853jtfZsNJMlC(CardViewDelegate cardViewDelegate) {
        return m1852zyhKq(cardViewDelegate).m1861ixm();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ColorStateList mo1854qkFVOXoBRSAaY(CardViewDelegate cardViewDelegate) {
        return m1852zyhKq(cardViewDelegate).m1858EcrQTnpuWeUzy();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo1855oBRSAaY(CardViewDelegate cardViewDelegate, float f) {
        cardViewDelegate.mo1839oBRSAaY().setElevation(f);
    }
}
