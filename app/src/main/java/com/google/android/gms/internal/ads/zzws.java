package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzws extends zzwj {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public zzin f45027fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Handler f45028lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final HashMap f45029puWeUzyhK = new HashMap();

    @Override // com.google.android.gms.internal.ads.zzwj
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public void mo41175EcrQTnpuWeU() {
        HashMap map = this.f45029puWeUzyhK;
        for (zzwr zzwrVar : map.values()) {
            zzxm zzxmVar = zzwrVar.f45026zyhKqkFVOX;
            zzxmVar.mo41176lCixm(zzwrVar.f45024EcrQTnpuWeUzy);
            zzwq zzwqVar = zzwrVar.f45025ixm;
            zzxmVar.mo41191qkFVOXoBRSAaY(zzwqVar);
            zzxmVar.mo41193oBRSAaY(zzwqVar);
        }
        map.clear();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int mo41222VOXoBRSAa(Object obj, int i) {
        return 0;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzxk mo41223RSAaY(Object obj, zzxk zzxkVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzwj
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo41181RSAaYbLdHgwGP() {
        for (zzwr zzwrVar : this.f45029puWeUzyhK.values()) {
            zzwrVar.f45026zyhKqkFVOX.mo41186YbLdHgwGPDjtfZsN(zzwrVar.f45024EcrQTnpuWeUzy);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwj
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo41182qkFVOXoB() {
        for (zzwr zzwrVar : this.f45029puWeUzyhK.values()) {
            zzwrVar.f45026zyhKqkFVOX.mo41185puWeUzyhK(zzwrVar.f45024EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m41224EcrQTnpuWeUz(final Object obj, zzxm zzxmVar) {
        HashMap map = this.f45029puWeUzyhK;
        zzgtj.m37387zyhKqkFVOX(!map.containsKey(obj));
        zzxl zzxlVar = new zzxl() { // from class: com.google.android.gms.internal.ads.zzwp
            @Override // com.google.android.gms.internal.ads.zzxl
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo40420zyhKqkFVOX(zzxm zzxmVar2, zzbf zzbfVar) {
                this.f45019zyhKqkFVOX.mo41227hKqkFVOX(obj, zzxmVar2, zzbfVar);
            }
        };
        zzwq zzwqVar = new zzwq(this, obj);
        map.put(obj, new zzwr(zzxmVar, zzxlVar, zzwqVar));
        Handler handler = this.f45028lCixm;
        handler.getClass();
        zzxmVar.mo41172EcrQTnpuWeUzy(handler, zzwqVar);
        Handler handler2 = this.f45028lCixm;
        handler2.getClass();
        zzxmVar.mo41174RSAaYb(handler2, zzwqVar);
        zzxmVar.mo41173DjtfZs(zzxlVar, this.f45027fZsNJMl, m41188AaYbLdHgwGPDjtfZ());
        if (m41178sNJMlCixm()) {
            return;
        }
        zzxmVar.mo41186YbLdHgwGPDjtfZsN(zzxlVar);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long mo41225LdHgwGPDjtfZsNJM(Object obj, long j, zzxk zzxkVar) {
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzwj
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo41187zyhKq(zzin zzinVar) {
        this.f45027fZsNJMl = zzinVar;
        this.f45028lCixm = zzfl.m35705LdHgwGPDjtfZsNJM(null);
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void mo41226zyhKqkFVOX() {
        Iterator it = this.f45029puWeUzyhK.values().iterator();
        while (it.hasNext()) {
            ((zzwr) it.next()).f45026zyhKqkFVOX.mo41226zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public abstract void mo41227hKqkFVOX(Object obj, zzxm zzxmVar, zzbf zzbfVar);
}
