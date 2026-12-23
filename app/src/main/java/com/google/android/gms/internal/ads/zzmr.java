package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzmr {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f44165fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzdz f44166lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zznm f44168puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzqf f44169zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public zzin f44170YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzmq f44173oBRSAaY;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public zzzf f44163DjtfZs = new zzzf(0);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final IdentityHashMap f44167ixm = new IdentityHashMap();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f44164RSAaYb = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f44162EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final HashMap f44171jtfZsNJMlC = new HashMap();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Set f44172qkFVOXoBRSAaY = new HashSet();

    public zzmr(zzmq zzmqVar, zznm zznmVar, zzdz zzdzVar, zzqf zzqfVar) {
        this.f44169zyhKqkFVOX = zzqfVar;
        this.f44173oBRSAaY = zzmqVar;
        this.f44168puWeUzyhK = zznmVar;
        this.f44166lCixm = zzdzVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m40421EcrQTnpuWeUzy() {
        return this.f44165fZsNJMl;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzbf m40422DjtfZs(List list, zzzf zzzfVar) {
        List list2 = this.f44162EcrQTnpuWeUzy;
        m40432ixm(0, list2.size());
        return m40431qkFVOXoB(list2.size(), list, zzzfVar);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m40423RSAaYb(zzin zzinVar) {
        zzgtj.m37382lCixm(!this.f44165fZsNJMl);
        this.f44170YbLdHgwGPDjtfZsN = zzinVar;
        int i = 0;
        while (true) {
            List list = this.f44162EcrQTnpuWeUzy;
            if (i >= list.size()) {
                this.f44165fZsNJMl = true;
                return;
            }
            zzmo zzmoVar = (zzmo) list.get(i);
            m40439xm(zzmoVar);
            this.f44172qkFVOXoBRSAaY.add(zzmoVar);
            i++;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ zznm m40424fZsNJMl() {
        return this.f44168puWeUzyhK;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzbf m40425EcrQTnpuWeU(zzzf zzzfVar) {
        int iM40433ixm = m40433ixm();
        if (zzzfVar.m41371zyhKqkFVOX() != iM40433ixm) {
            zzzfVar = zzzfVar.m41373qkFVOXoBRSAaY().m41372jtfZsNJMlC(0, iM40433ixm);
        }
        this.f44163DjtfZs = zzzfVar;
        return m40434puWeUzyhK();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ void m40426lCixm(zzxm zzxmVar, zzbf zzbfVar) {
        this.f44173oBRSAaY.mo40282EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m40427lCixm(int i, int i2) {
        while (true) {
            List list = this.f44162EcrQTnpuWeUzy;
            if (i >= list.size()) {
                return;
            }
            ((zzmo) list.get(i)).f44157RSAaYb += i2;
            i++;
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m40428sNJMlCixm(zzmo zzmoVar) {
        if (zzmoVar.f44160oBRSAaY && zzmoVar.f44158ixm.isEmpty()) {
            zzmn zzmnVar = (zzmn) this.f44171jtfZsNJMlC.remove(zzmoVar);
            zzmnVar.getClass();
            zzxm zzxmVar = zzmnVar.f44155zyhKqkFVOX;
            zzxmVar.mo41176lCixm(zzmnVar.f44153EcrQTnpuWeUzy);
            zzmm zzmmVar = zzmnVar.f44154ixm;
            zzxmVar.mo41191qkFVOXoBRSAaY(zzmmVar);
            zzxmVar.mo41193oBRSAaY(zzmmVar);
            this.f44172qkFVOXoBRSAaY.remove(zzmoVar);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m40429DjtfZsNJMl(zzmo zzmoVar) {
        zzmn zzmnVar = (zzmn) this.f44171jtfZsNJMlC.get(zzmoVar);
        if (zzmnVar != null) {
            zzmnVar.f44155zyhKqkFVOX.mo41186YbLdHgwGPDjtfZsN(zzmnVar.f44153EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzbf m40430RSAaYbLdHgwGP(int i, int i2, int i3, zzzf zzzfVar) {
        zzgtj.m37387zyhKqkFVOX(m40433ixm() >= 0);
        this.f44163DjtfZs = null;
        return m40434puWeUzyhK();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzbf m40431qkFVOXoB(int i, List list, zzzf zzzfVar) {
        if (!list.isEmpty()) {
            this.f44163DjtfZs = zzzfVar;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                zzmo zzmoVar = (zzmo) list.get(i2 - i);
                if (i2 > 0) {
                    zzmo zzmoVar2 = (zzmo) this.f44162EcrQTnpuWeUzy.get(i2 - 1);
                    zzmoVar.m40419ixm(zzmoVar2.f44157RSAaYb + zzmoVar2.f44159zyhKqkFVOX.m41246XoBRSAaYbLdHgw().mo30791zyhKqkFVOX());
                } else {
                    zzmoVar.m40419ixm(0);
                }
                m40427lCixm(i2, zzmoVar.f44159zyhKqkFVOX.m41246XoBRSAaYbLdHgw().mo30791zyhKqkFVOX());
                this.f44162EcrQTnpuWeUzy.add(i2, zzmoVar);
                this.f44164RSAaYb.put(zzmoVar.f44156EcrQTnpuWeUzy, zzmoVar);
                if (this.f44165fZsNJMl) {
                    m40439xm(zzmoVar);
                    if (this.f44167ixm.isEmpty()) {
                        this.f44172qkFVOXoBRSAaY.add(zzmoVar);
                    } else {
                        m40429DjtfZsNJMl(zzmoVar);
                    }
                }
            }
        }
        return m40434puWeUzyhK();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m40432ixm(int i, int i2) {
        while (true) {
            i2--;
            if (i2 < i) {
                return;
            }
            zzmo zzmoVar = (zzmo) this.f44162EcrQTnpuWeUzy.remove(i2);
            this.f44164RSAaYb.remove(zzmoVar.f44156EcrQTnpuWeUzy);
            m40427lCixm(i2, -zzmoVar.f44159zyhKqkFVOX.m41246XoBRSAaYbLdHgw().mo30791zyhKqkFVOX());
            zzmoVar.f44160oBRSAaY = true;
            if (this.f44165fZsNJMl) {
                m40428sNJMlCixm(zzmoVar);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m40433ixm() {
        return this.f44162EcrQTnpuWeUzy.size();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzbf m40434puWeUzyhK() {
        List list = this.f44162EcrQTnpuWeUzy;
        if (list.isEmpty()) {
            return zzbf.f29203zyhKqkFVOX;
        }
        int iMo30791zyhKqkFVOX = 0;
        for (int i = 0; i < list.size(); i++) {
            zzmo zzmoVar = (zzmo) list.get(i);
            zzmoVar.f44157RSAaYb = iMo30791zyhKqkFVOX;
            iMo30791zyhKqkFVOX += zzmoVar.f44159zyhKqkFVOX.m41246XoBRSAaYbLdHgw().mo30791zyhKqkFVOX();
        }
        return new zzmy(list, this.f44163DjtfZs);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbf m40435zyhKqkFVOX(int i, int i2, List list) {
        zzgtj.m37387zyhKqkFVOX(i >= 0 && i <= i2 && i2 <= m40433ixm());
        zzgtj.m37387zyhKqkFVOX(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((zzmo) this.f44162EcrQTnpuWeUzy.get(i3)).f44159zyhKqkFVOX.mo41189jtfZsNJMlC((zzak) list.get(i3 - i));
        }
        return m40434puWeUzyhK();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ zzdz m40436YbLdHgwGPDjtfZsN() {
        return this.f44166lCixm;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzbf m40437zyhKq(int i, int i2, zzzf zzzfVar) {
        boolean z = false;
        if (i >= 0 && i <= i2 && i2 <= m40433ixm()) {
            z = true;
        }
        zzgtj.m37387zyhKqkFVOX(z);
        this.f44163DjtfZs = zzzfVar;
        m40432ixm(i, i2);
        return m40434puWeUzyhK();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m40438jtfZsNJMlC(zzxi zzxiVar) {
        IdentityHashMap identityHashMap = this.f44167ixm;
        zzmo zzmoVar = (zzmo) identityHashMap.remove(zzxiVar);
        zzmoVar.getClass();
        zzmoVar.f44159zyhKqkFVOX.mo41250ixm(zzxiVar);
        zzmoVar.f44158ixm.remove(((zzxc) zzxiVar).f45053hKqkFVOX);
        if (!identityHashMap.isEmpty()) {
            m40441OXoBRSAaYbL();
        }
        m40428sNJMlCixm(zzmoVar);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m40439xm(zzmo zzmoVar) {
        zzxf zzxfVar = zzmoVar.f44159zyhKqkFVOX;
        zzxl zzxlVar = new zzxl() { // from class: com.google.android.gms.internal.ads.zzmp
            @Override // com.google.android.gms.internal.ads.zzxl
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ void mo40420zyhKqkFVOX(zzxm zzxmVar, zzbf zzbfVar) {
                this.f44161zyhKqkFVOX.m40426lCixm(zzxmVar, zzbfVar);
            }
        };
        zzmm zzmmVar = new zzmm(this, zzmoVar);
        this.f44171jtfZsNJMlC.put(zzmoVar, new zzmn(zzxfVar, zzxlVar, zzmmVar));
        zzxfVar.mo41172EcrQTnpuWeUzy(new Handler(zzfl.m35685zyhKqkFVO(), null), zzmmVar);
        zzxfVar.mo41174RSAaYb(new Handler(zzfl.m35685zyhKqkFVO(), null), zzmmVar);
        zzxfVar.mo41173DjtfZs(zzxlVar, this.f44170YbLdHgwGPDjtfZsN, this.f44169zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m40440qkFVOXoBRSAaY() {
        for (zzmn zzmnVar : this.f44171jtfZsNJMlC.values()) {
            try {
                zzmnVar.f44155zyhKqkFVOX.mo41176lCixm(zzmnVar.f44153EcrQTnpuWeUzy);
            } catch (RuntimeException e) {
                zzeg.m34740jtfZsNJMlC("MediaSourceList", "Failed to release child source.", e);
            }
            zzxm zzxmVar = zzmnVar.f44155zyhKqkFVOX;
            zzmm zzmmVar = zzmnVar.f44154ixm;
            zzxmVar.mo41191qkFVOXoBRSAaY(zzmmVar);
            zzxmVar.mo41193oBRSAaY(zzmmVar);
        }
        this.f44171jtfZsNJMlC.clear();
        this.f44172qkFVOXoBRSAaY.clear();
        this.f44165fZsNJMl = false;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m40441OXoBRSAaYbL() {
        Iterator it = this.f44172qkFVOXoBRSAaY.iterator();
        while (it.hasNext()) {
            zzmo zzmoVar = (zzmo) it.next();
            if (zzmoVar.f44158ixm.isEmpty()) {
                m40429DjtfZsNJMl(zzmoVar);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzzf m40442zyhKqkFVOX() {
        return this.f44163DjtfZs;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzxi m40443oBRSAaY(zzxk zzxkVar, zzabl zzablVar, long j) {
        int i = zzmy.f44209YbLdHgwGPDjtfZsN;
        Pair pair = (Pair) zzxkVar.f45073zyhKqkFVOX;
        Object obj = pair.first;
        zzxk zzxkVarM41253zyhKqkFVOX = zzxkVar.m41253zyhKqkFVOX(pair.second);
        zzmo zzmoVar = (zzmo) this.f44164RSAaYb.get(obj);
        zzmoVar.getClass();
        this.f44172qkFVOXoBRSAaY.add(zzmoVar);
        zzmn zzmnVar = (zzmn) this.f44171jtfZsNJMlC.get(zzmoVar);
        if (zzmnVar != null) {
            zzmnVar.f44155zyhKqkFVOX.mo41185puWeUzyhK(zzmnVar.f44153EcrQTnpuWeUzy);
        }
        zzmoVar.f44158ixm.add(zzxkVarM41253zyhKqkFVOX);
        zzxc zzxcVarM41248ZsNJMlCixm = zzmoVar.f44159zyhKqkFVOX.mo41244fZsNJMl(zzxkVarM41253zyhKqkFVOX, zzablVar, j);
        this.f44167ixm.put(zzxcVarM41248ZsNJMlCixm, zzmoVar);
        m40441OXoBRSAaYbL();
        return zzxcVarM41248ZsNJMlCixm;
    }
}
