package com.dev47apps.obsdroidcam;

import java.util.Objects;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0533df extends TnpuWeUzyhK {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final TnpuWeUzyhK f18830LdHgwGPDjtfZsNJM = new C0533df(new Object[0], 0);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient Object[] f18831VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f18832RSAaY;

    public C0533df(Object[] objArr, int i) {
        this.f18831VOXoBRSAa = objArr;
        this.f18832RSAaY = i;
    }

    @Override // java.util.List
    public Object get(int i) {
        AbstractC0342Vc.m19217puWeUzyhK(i, this.f18832RSAaY);
        Object obj = this.f18831VOXoBRSAa[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18832RSAaY;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int mo20009DjtfZs() {
        return 0;
    }

    @Override // com.dev47apps.obsdroidcam.TnpuWeUzyhK, com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int mo20010RSAaYb(Object[] objArr, int i) {
        System.arraycopy(this.f18831VOXoBRSAa, 0, objArr, i, this.f18832RSAaY);
        return i + this.f18832RSAaY;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean mo20011qkFVOXoB() {
        return false;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Object[] mo20012jtfZsNJMlC() {
        return this.f18831VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int mo20013qkFVOXoBRSAaY() {
        return this.f18832RSAaY;
    }
}
