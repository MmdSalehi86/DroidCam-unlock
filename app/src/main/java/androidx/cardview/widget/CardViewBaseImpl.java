package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
class CardViewBaseImpl implements CardViewImpl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RectF f2035zyhKqkFVOX = new RectF();

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public float mo1842EcrQTnpuWeUzy(CardViewDelegate cardViewDelegate) {
        return m1857zyhKq(cardViewDelegate).m1870DjtfZs();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo1843DjtfZs(CardViewDelegate cardViewDelegate, ColorStateList colorStateList) {
        m1857zyhKq(cardViewDelegate).m1875RSAaYbLdHgwGP(colorStateList);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo1844RSAaYb(CardViewDelegate cardViewDelegate) {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public float mo1845fZsNJMl(CardViewDelegate cardViewDelegate) {
        return m1857zyhKq(cardViewDelegate).m1880YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public float mo1846lCixm(CardViewDelegate cardViewDelegate) {
        return m1857zyhKq(cardViewDelegate).m1871fZsNJMl();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m1856RSAaYbLdHgwGP(CardViewDelegate cardViewDelegate) {
        Rect rect = new Rect();
        m1857zyhKq(cardViewDelegate).m1878puWeUzyhK(rect);
        cardViewDelegate.mo1837zyhKqkFVOX((int) Math.ceil(mo1845fZsNJMl(cardViewDelegate)), (int) Math.ceil(mo1846lCixm(cardViewDelegate)));
        cardViewDelegate.mo1838jtfZsNJMlC(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo1848qkFVOXoB(CardViewDelegate cardViewDelegate, float f) {
        m1857zyhKq(cardViewDelegate).m1885zyhKqkFVOX(f);
        m1856RSAaYbLdHgwGP(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public float mo1849ixm(CardViewDelegate cardViewDelegate) {
        return m1857zyhKq(cardViewDelegate).m1883qkFVOXoBRSAaY();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo1840puWeUzyhK() {
        RoundRectDrawableWithShadow.f2048OXoBRSAaYbL = new RoundRectDrawableWithShadow.RoundRectHelper() { // from class: androidx.cardview.widget.CardViewBaseImpl.1
            @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.RoundRectHelper
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public void mo1841zyhKqkFVOX(Canvas canvas, RectF rectF, float f, Paint paint) {
                float f2 = 2.0f * f;
                float fWidth = (rectF.width() - f2) - 1.0f;
                float fHeight = (rectF.height() - f2) - 1.0f;
                if (f >= 1.0f) {
                    float f3 = f + 0.5f;
                    float f4 = -f3;
                    CardViewBaseImpl.this.f2035zyhKqkFVOX.set(f4, f4, f3, f3);
                    int iSave = canvas.save();
                    canvas.translate(rectF.left + f3, rectF.top + f3);
                    canvas.drawArc(CardViewBaseImpl.this.f2035zyhKqkFVOX, 180.0f, 90.0f, true, paint);
                    canvas.translate(fWidth, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f2035zyhKqkFVOX, 180.0f, 90.0f, true, paint);
                    canvas.translate(fHeight, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f2035zyhKqkFVOX, 180.0f, 90.0f, true, paint);
                    canvas.translate(fWidth, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f2035zyhKqkFVOX, 180.0f, 90.0f, true, paint);
                    canvas.restoreToCount(iSave);
                    float f5 = (rectF.left + f3) - 1.0f;
                    float f6 = rectF.top;
                    canvas.drawRect(f5, f6, (rectF.right - f3) + 1.0f, f6 + f3, paint);
                    float f7 = (rectF.left + f3) - 1.0f;
                    float f8 = rectF.bottom;
                    canvas.drawRect(f7, f8 - f3, (rectF.right - f3) + 1.0f, f8, paint);
                }
                canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
            }
        };
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo1850zyhKqkFVOX(CardViewDelegate cardViewDelegate, float f) {
        m1857zyhKq(cardViewDelegate).m1872EcrQTnpuWeU(f);
        m1856RSAaYbLdHgwGP(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo1851YbLdHgwGPDjtfZsN(CardViewDelegate cardViewDelegate) {
        m1857zyhKq(cardViewDelegate).m1876qkFVOXoB(cardViewDelegate.mo1834EcrQTnpuWeUzy());
        m1856RSAaYbLdHgwGP(cardViewDelegate);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final RoundRectDrawableWithShadow m1857zyhKq(CardViewDelegate cardViewDelegate) {
        return (RoundRectDrawableWithShadow) cardViewDelegate.mo1835RSAaYb();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public float mo1853jtfZsNJMlC(CardViewDelegate cardViewDelegate) {
        return m1857zyhKq(cardViewDelegate).m1873lCixm();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public ColorStateList mo1854qkFVOXoBRSAaY(CardViewDelegate cardViewDelegate) {
        return m1857zyhKq(cardViewDelegate).m1882jtfZsNJMlC();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo1855oBRSAaY(CardViewDelegate cardViewDelegate, float f) {
        m1857zyhKq(cardViewDelegate).m1884OXoBRSAaYbL(f);
    }
}
