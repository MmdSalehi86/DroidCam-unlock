package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbwh extends zzbvq {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final NativeAdMapper f31004hKqkFVOX;

    public zzbwh(NativeAdMapper nativeAdMapper) {
        this.f31004hKqkFVOX = nativeAdMapper;
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final IObjectWrapper mo31879DjtfZs() {
        View viewM27492xm = this.f31004hKqkFVOX.m27492xm();
        if (viewM27492xm == null) {
            return null;
        }
        return ObjectWrapper.m28858xa7fb02d5(viewM27492xm);
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final List mo31880RSAaYb() {
        List<NativeAd.Image> listM27489YbLdHgwGPDjtfZsN = this.f31004hKqkFVOX.m27489YbLdHgwGPDjtfZsN();
        ArrayList arrayList = new ArrayList();
        if (listM27489YbLdHgwGPDjtfZsN != null) {
            for (NativeAd.Image image : listM27489YbLdHgwGPDjtfZsN) {
                arrayList.add(new zzblp(image.mo27557zyhKqkFVOX(), image.mo27556ixm(), image.mo27554EcrQTnpuWeUzy(), image.mo27555RSAaYb(), image.mo27558oBRSAaY(), null));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final double mo31881fZsNJMl() {
        NativeAdMapper nativeAdMapper = this.f31004hKqkFVOX;
        if (nativeAdMapper.m27479EcrQTnpuWeU() != null) {
            return nativeAdMapper.m27479EcrQTnpuWeU().doubleValue();
        }
        return -1.0d;
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final zzblx mo31882EcrQTnpuWeU() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final String mo31883lCixm() {
        return this.f31004hKqkFVOX.m27495zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final void mo31884VOXoBRSAa() {
        this.f31004hKqkFVOX.m27482DjtfZsNJMl();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final float mo31885XoBRSAaYbLdHgw() {
        return this.f31004hKqkFVOX.m27491jtfZsNJMlC();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ */
    public final void mo31886zyhKqkFVO(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        HashMap map = (HashMap) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper2);
        HashMap map2 = (HashMap) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper3);
        this.f31004hKqkFVOX.m27485ixm((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), map, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final IObjectWrapper mo31887lCixm() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public final void mo31888eUzyhK() {
        this.f31004hKqkFVOX.m27488zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final boolean mo31889DjtfZsNJMl() {
        return this.f31004hKqkFVOX.m27484qkFVOXoB();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final Bundle mo31890RSAaYbLdHgwGP() {
        return this.f31004hKqkFVOX.m27487puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final String mo31891qkFVOXoB() {
        return this.f31004hKqkFVOX.m27483RSAaYbLdHgwGP();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final String mo31892ixm() {
        return this.f31004hKqkFVOX.m27480lCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final String mo31893puWeUzyhK() {
        return this.f31004hKqkFVOX.m27486ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final String mo31894YbLdHgwGPDjtfZsN() {
        return this.f31004hKqkFVOX.m27496oBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final float mo31895LdHgwGPDjtfZsNJM() {
        return this.f31004hKqkFVOX.m27493qkFVOXoBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final com.google.android.gms.ads.internal.client.zzea mo31896zyhKq() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final zzbme mo31897jtfZsNJMlC() {
        NativeAd.Image imageM27478fZsNJMl = this.f31004hKqkFVOX.m27478fZsNJMl();
        if (imageM27478fZsNJMl != null) {
            return new zzblp(imageM27478fZsNJMl.mo27557zyhKqkFVOX(), imageM27478fZsNJMl.mo27556ixm(), imageM27478fZsNJMl.mo27554EcrQTnpuWeUzy(), imageM27478fZsNJMl.mo27555RSAaYb(), imageM27478fZsNJMl.mo27558oBRSAaY(), null);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final IObjectWrapper mo31898OXoBRSAaYbL() {
        View viewM27475EcrQTnpuWeUzy = this.f31004hKqkFVOX.m27475EcrQTnpuWeUzy();
        if (viewM27475EcrQTnpuWeUzy == null) {
            return null;
        }
        return ObjectWrapper.m28858xa7fb02d5(viewM27475EcrQTnpuWeUzy);
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public final void mo31899Cixm(IObjectWrapper iObjectWrapper) {
        this.f31004hKqkFVOX.m27494OXoBRSAaYbL((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final boolean mo31900zyhKqkFVOX() {
        return this.f31004hKqkFVOX.m27490zyhKq();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final String mo31901oBRSAaY() {
        return this.f31004hKqkFVOX.m27477RSAaYb();
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㼞Ç㡟t㹈â㥤ÛァfᅛÁ㵉àᒝZᵩè㺫Ùᢸs㗏NᗩJ㺪ÀᄈðᩁMᎴéⱞúጸl㛟þṈù㖨òハÿ */
    public final void mo31902tfZsNJMl(IObjectWrapper iObjectWrapper) {
        this.f31004hKqkFVOX.m27481lCixm((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzbvr
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final float mo31903hKqkFVOX() {
        return this.f31004hKqkFVOX.m27476DjtfZs();
    }
}
