package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zziw extends zzbf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f43749EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzzf f43750ixm;

    public zziw(boolean z, zzzf zzzfVar) {
        this.f43750ixm = zzzfVar;
        this.f43749EcrQTnpuWeUzy = zzzfVar.m41371zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzbe mo30788EcrQTnpuWeUzy(int i, zzbe zzbeVar, long j) {
        int iMo40098zyhKqkFVOX = mo40098zyhKqkFVOX(i);
        int iMo40091lCixm = mo40091lCixm(iMo40098zyhKqkFVOX);
        int iMo40094ixm = mo40094ixm(iMo40098zyhKqkFVOX);
        mo40093DjtfZsNJMl(iMo40098zyhKqkFVOX).mo30788EcrQTnpuWeUzy(i - iMo40091lCixm, zzbeVar, j);
        Object objMo40096xm = mo40096xm(iMo40098zyhKqkFVOX);
        if (!zzbe.f29145RSAaYbLdHgwGP.equals(zzbeVar.f29154zyhKqkFVOX)) {
            objMo40096xm = Pair.create(objMo40096xm, zzbeVar.f29154zyhKqkFVOX);
        }
        zzbeVar.f29154zyhKqkFVOX = objMo40096xm;
        zzbeVar.f29151qkFVOXoB += iMo40094ixm;
        zzbeVar.f29156zyhKq += iMo40094ixm;
        return zzbeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final zzbd mo30789RSAaYb(int i, zzbd zzbdVar, boolean z) {
        int iMo40090EcrQTnpuWeU = mo40090EcrQTnpuWeU(i);
        int iMo40091lCixm = mo40091lCixm(iMo40090EcrQTnpuWeU);
        mo40093DjtfZsNJMl(iMo40090EcrQTnpuWeU).mo30789RSAaYb(i - mo40094ixm(iMo40090EcrQTnpuWeU), zzbdVar, z);
        zzbdVar.f29110ixm += iMo40091lCixm;
        if (z) {
            Object objMo40096xm = mo40096xm(iMo40090EcrQTnpuWeU);
            Object obj = zzbdVar.f29108EcrQTnpuWeUzy;
            obj.getClass();
            zzbdVar.f29108EcrQTnpuWeUzy = Pair.create(objMo40096xm, obj);
        }
        return zzbdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final int mo30946fZsNJMl(boolean z) {
        int i = this.f43749EcrQTnpuWeUzy;
        if (i != 0) {
            int iM41369RSAaYb = z ? this.f43750ixm.m41369RSAaYb() : i - 1;
            while (mo40093DjtfZsNJMl(iM41369RSAaYb).m30953qkFVOXoBRSAaY()) {
                iM41369RSAaYb = m40095AaYbLdHgwGPDjtfZ(iM41369RSAaYb, z);
                if (iM41369RSAaYb == -1) {
                }
            }
            return mo40091lCixm(iM41369RSAaYb) + mo40093DjtfZsNJMl(iM41369RSAaYb).mo30946fZsNJMl(z);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public abstract int mo40090EcrQTnpuWeU(int i);

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo30947lCixm(int i, int i2, boolean z) {
        int iMo40098zyhKqkFVOX = mo40098zyhKqkFVOX(i);
        int iMo40091lCixm = mo40091lCixm(iMo40098zyhKqkFVOX);
        int iMo30947lCixm = mo40093DjtfZsNJMl(iMo40098zyhKqkFVOX).mo30947lCixm(i - iMo40091lCixm, 0, false);
        if (iMo30947lCixm != -1) {
            return iMo40091lCixm + iMo30947lCixm;
        }
        int iM40095AaYbLdHgwGPDjtfZ = m40095AaYbLdHgwGPDjtfZ(iMo40098zyhKqkFVOX, false);
        while (iM40095AaYbLdHgwGPDjtfZ != -1 && mo40093DjtfZsNJMl(iM40095AaYbLdHgwGPDjtfZ).m30953qkFVOXoBRSAaY()) {
            iM40095AaYbLdHgwGPDjtfZ = m40095AaYbLdHgwGPDjtfZ(iM40095AaYbLdHgwGPDjtfZ, false);
        }
        if (iM40095AaYbLdHgwGPDjtfZ != -1) {
            return mo40091lCixm(iM40095AaYbLdHgwGPDjtfZ) + mo40093DjtfZsNJMl(iM40095AaYbLdHgwGPDjtfZ).mo30946fZsNJMl(false);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public abstract int mo40091lCixm(int i);

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final int m40092sNJMlCixm(int i, boolean z) {
        if (z) {
            return this.f43750ixm.m41368EcrQTnpuWeUzy(i);
        }
        if (i >= this.f43749EcrQTnpuWeUzy - 1) {
            return -1;
        }
        return i + 1;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public abstract zzbf mo40093DjtfZsNJMl(int i);

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final zzbd mo30948RSAaYbLdHgwGP(Object obj, zzbd zzbdVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iMo40097OXoBRSAaYbL = mo40097OXoBRSAaYbL(obj2);
        int iMo40091lCixm = mo40091lCixm(iMo40097OXoBRSAaYbL);
        mo40093DjtfZsNJMl(iMo40097OXoBRSAaYbL).mo30948RSAaYbLdHgwGP(obj3, zzbdVar);
        zzbdVar.f29110ixm += iMo40091lCixm;
        zzbdVar.f29108EcrQTnpuWeUzy = obj;
        return zzbdVar;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public abstract int mo40094ixm(int i);

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final int mo30950puWeUzyhK(int i, int i2, boolean z) {
        int iMo40098zyhKqkFVOX = mo40098zyhKqkFVOX(i);
        int iMo40091lCixm = mo40091lCixm(iMo40098zyhKqkFVOX);
        int iMo30950puWeUzyhK = mo40093DjtfZsNJMl(iMo40098zyhKqkFVOX).mo30950puWeUzyhK(i - iMo40091lCixm, i2 == 2 ? 0 : i2, z);
        if (iMo30950puWeUzyhK != -1) {
            return iMo40091lCixm + iMo30950puWeUzyhK;
        }
        int iM40092sNJMlCixm = m40092sNJMlCixm(iMo40098zyhKqkFVOX, z);
        while (iM40092sNJMlCixm != -1 && mo40093DjtfZsNJMl(iM40092sNJMlCixm).m30953qkFVOXoBRSAaY()) {
            iM40092sNJMlCixm = m40092sNJMlCixm(iM40092sNJMlCixm, z);
        }
        if (iM40092sNJMlCixm != -1) {
            return mo40091lCixm(iM40092sNJMlCixm) + mo40093DjtfZsNJMl(iM40092sNJMlCixm).mo30951YbLdHgwGPDjtfZsN(z);
        }
        if (i2 == 2) {
            return mo30951YbLdHgwGPDjtfZsN(z);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final int mo30951YbLdHgwGPDjtfZsN(boolean z) {
        if (this.f43749EcrQTnpuWeUzy != 0) {
            int iM41374oBRSAaY = z ? this.f43750ixm.m41374oBRSAaY() : 0;
            while (mo40093DjtfZsNJMl(iM41374oBRSAaY).m30953qkFVOXoBRSAaY()) {
                iM41374oBRSAaY = m40092sNJMlCixm(iM41374oBRSAaY, z);
                if (iM41374oBRSAaY == -1) {
                }
            }
            return mo40091lCixm(iM41374oBRSAaY) + mo40093DjtfZsNJMl(iM41374oBRSAaY).mo30951YbLdHgwGPDjtfZsN(z);
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int m40095AaYbLdHgwGPDjtfZ(int i, boolean z) {
        if (z) {
            return this.f43750ixm.m41370ixm(i);
        }
        if (i <= 0) {
            return -1;
        }
        return i - 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final Object mo30792jtfZsNJMlC(int i) {
        int iMo40090EcrQTnpuWeU = mo40090EcrQTnpuWeU(i);
        return Pair.create(mo40096xm(iMo40090EcrQTnpuWeU), mo40093DjtfZsNJMl(iMo40090EcrQTnpuWeU).mo30792jtfZsNJMlC(i - mo40094ixm(iMo40090EcrQTnpuWeU)));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public abstract Object mo40096xm(int i);

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public abstract int mo40097OXoBRSAaYbL(Object obj);

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public abstract int mo40098zyhKqkFVOX(int i);

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final int mo30793oBRSAaY(Object obj) {
        int iMo30793oBRSAaY;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            int iMo40097OXoBRSAaYbL = mo40097OXoBRSAaYbL(obj2);
            if (iMo40097OXoBRSAaYbL != -1 && (iMo30793oBRSAaY = mo40093DjtfZsNJMl(iMo40097OXoBRSAaYbL).mo30793oBRSAaY(obj3)) != -1) {
                return mo40094ixm(iMo40097OXoBRSAaYbL) + iMo30793oBRSAaY;
            }
        }
        return -1;
    }
}
