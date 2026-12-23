package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfuo extends zzfuk {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzfvy f40025RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzfwz f40026ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfum f40027zyhKqkFVOX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String f40029qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfvm f40024EcrQTnpuWeUzy = new zzfvm();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f40030oBRSAaY = false;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f40028jtfZsNJMlC = false;

    public zzfuo(zzful zzfulVar, zzfum zzfumVar, String str) {
        this.f40027zyhKqkFVOX = zzfumVar;
        this.f40029qkFVOXoBRSAaY = str;
        m36325YbLdHgwGPDjtfZsN(null);
        if (zzfumVar.m36316lCixm() == zzfun.HTML || zzfumVar.m36316lCixm() == zzfun.JAVASCRIPT) {
            this.f40025RSAaYb = new zzfvz(str, zzfumVar.m36319jtfZsNJMlC());
        } else {
            this.f40025RSAaYb = new zzfwc(str, zzfumVar.m36321oBRSAaY(), null);
        }
        this.f40025RSAaYb.mo36416zyhKqkFVOX();
        zzfvi.m36355zyhKqkFVOX().m36356EcrQTnpuWeUzy(this);
        this.f40025RSAaYb.m36409fZsNJMl(zzfulVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfuk
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo36307EcrQTnpuWeUzy(View view) {
        if (this.f40028jtfZsNJMlC || m36323lCixm() == view) {
            return;
        }
        m36325YbLdHgwGPDjtfZsN(view);
        this.f40025RSAaYb.m36410EcrQTnpuWeU();
        Collection<zzfuo> collectionM36361oBRSAaY = zzfvi.m36355zyhKqkFVOX().m36361oBRSAaY();
        if (collectionM36361oBRSAaY == null || collectionM36361oBRSAaY.isEmpty()) {
            return;
        }
        for (zzfuo zzfuoVar : collectionM36361oBRSAaY) {
            if (zzfuoVar != this && zzfuoVar.m36323lCixm() == view) {
                zzfuoVar.f40026ixm.clear();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfuk
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo36308RSAaYb(View view, zzfur zzfurVar, String str) {
        if (this.f40028jtfZsNJMlC) {
            return;
        }
        this.f40024EcrQTnpuWeUzy.m36372EcrQTnpuWeUzy(view, zzfurVar, "Ad overlay");
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m36322fZsNJMl() {
        return this.f40030oBRSAaY && !this.f40028jtfZsNJMlC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final View m36323lCixm() {
        return (View) this.f40026ixm.get();
    }

    @Override // com.google.android.gms.internal.ads.zzfuk
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo36309ixm() {
        if (this.f40028jtfZsNJMlC) {
            return;
        }
        this.f40026ixm.clear();
        if (!this.f40028jtfZsNJMlC) {
            this.f40024EcrQTnpuWeUzy.m36373ixm();
        }
        this.f40028jtfZsNJMlC = true;
        this.f40025RSAaYb.m36413qkFVOXoB();
        zzfvi.m36355zyhKqkFVOX().m36357RSAaYb(this);
        this.f40025RSAaYb.mo36406EcrQTnpuWeUzy();
        this.f40025RSAaYb = null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String m36324puWeUzyhK() {
        return this.f40029qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzfuk
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo36310zyhKqkFVOX() {
        if (this.f40030oBRSAaY || this.f40025RSAaYb == null) {
            return;
        }
        this.f40030oBRSAaY = true;
        zzfvi.m36355zyhKqkFVOX().m36358ixm(this);
        this.f40025RSAaYb.m36412RSAaYbLdHgwGP(zzfvq.m36389zyhKqkFVOX().m36393jtfZsNJMlC());
        this.f40025RSAaYb.m36418zyhKq(zzfvg.m36348zyhKqkFVOX().m36349EcrQTnpuWeUzy());
        this.f40025RSAaYb.mo36417YbLdHgwGPDjtfZsN(this, this.f40027zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m36325YbLdHgwGPDjtfZsN(View view) {
        this.f40026ixm = new zzfwz(view);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final List m36326jtfZsNJMlC() {
        return this.f40024EcrQTnpuWeUzy.m36374zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzfvy m36327qkFVOXoBRSAaY() {
        return this.f40025RSAaYb;
    }
}
