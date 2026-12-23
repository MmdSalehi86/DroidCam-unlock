package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0622ff extends AbstractC1801Cixm {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final Object[] f19004lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final C0622ff f19005ZsNJMlCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient Object[] f19006VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f19007RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final transient int f19008zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final transient Object[] f19009LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final transient int f19010jtfZsNJMlC;

    static {
        Object[] objArr = new Object[0];
        f19004lCixm = objArr;
        f19005ZsNJMlCixm = new C0622ff(objArr, 0, objArr, 0, 0);
    }

    public C0622ff(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f19006VOXoBRSAa = objArr;
        this.f19007RSAaY = i;
        this.f19009LdHgwGPDjtfZsNJM = objArr2;
        this.f19010jtfZsNJMlC = i2;
        this.f19008zyhKqkFVO = i3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f19009LdHgwGPDjtfZsNJM;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM25247ixm = AbstractC2193LdHgwGPDjtfZsNJM.m25247ixm(obj);
        while (true) {
            int i = iM25247ixm & this.f19010jtfZsNJMlC;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM25247ixm = i + 1;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1801Cixm, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f19007RSAaY;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f19008zyhKqkFVO;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public int mo20009DjtfZs() {
        return 0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo20010RSAaYb(Object[] objArr, int i) {
        System.arraycopy(this.f19006VOXoBRSAa, 0, objArr, i, this.f19008zyhKqkFVO);
        return i + this.f19008zyhKqkFVO;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1801Cixm
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean mo20300lCixm() {
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo20011qkFVOXoB() {
        return false;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1801Cixm
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public TnpuWeUzyhK mo20172ixm() {
        return TnpuWeUzyhK.m22164RSAaYbLdHgwGP(this.f19006VOXoBRSAa, this.f19008zyhKqkFVO);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public Object[] mo20012jtfZsNJMlC() {
        return this.f19006VOXoBRSAa;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: merged with bridge method [inline-methods] */
    public Oo iterator() {
        return mo20167ixm().iterator();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public int mo20013qkFVOXoBRSAaY() {
        return this.f19008zyhKqkFVO;
    }
}
