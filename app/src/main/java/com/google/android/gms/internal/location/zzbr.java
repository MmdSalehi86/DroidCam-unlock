package com.google.android.gms.internal.location;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzbr extends zzbs {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient int f46065VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f46066RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzbs f46067LdHgwGPDjtfZsNJM;

    public zzbr(zzbs zzbsVar, int i, int i2) {
        this.f46067LdHgwGPDjtfZsNJM = zzbsVar;
        this.f46065VOXoBRSAa = i;
        this.f46066RSAaY = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzbm.m42233zyhKqkFVOX(i, this.f46066RSAaY, "index");
        return this.f46067LdHgwGPDjtfZsNJM.get(i + this.f46065VOXoBRSAa);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46066RSAaY;
    }

    @Override // com.google.android.gms.internal.location.zzbs, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // com.google.android.gms.internal.location.zzbp
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final Object[] mo42237RSAaYb() {
        return this.f46067LdHgwGPDjtfZsNJM.mo42237RSAaYb();
    }

    @Override // com.google.android.gms.internal.location.zzbs
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzbs subList(int i, int i2) {
        zzbm.m42232ixm(i, i2, this.f46066RSAaY);
        zzbs zzbsVar = this.f46067LdHgwGPDjtfZsNJM;
        int i3 = this.f46065VOXoBRSAa;
        return zzbsVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.location.zzbp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo42238qkFVOXoB() {
        return true;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo42241jtfZsNJMlC() {
        return this.f46067LdHgwGPDjtfZsNJM.mo42241jtfZsNJMlC() + this.f46065VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final int mo42242qkFVOXoBRSAaY() {
        return this.f46067LdHgwGPDjtfZsNJM.mo42241jtfZsNJMlC() + this.f46065VOXoBRSAa + this.f46066RSAaY;
    }
}
