package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbr extends zzbs {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient int f46961VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f46962RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzbs f46963LdHgwGPDjtfZsNJM;

    public zzbr(zzbs zzbsVar, int i, int i2) {
        Objects.requireNonNull(zzbsVar);
        this.f46963LdHgwGPDjtfZsNJM = zzbsVar;
        this.f46961VOXoBRSAa = i;
        this.f46962RSAaY = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzbf.m43943zyhKqkFVOX(i, this.f46962RSAaY, "index");
        return this.f46963LdHgwGPDjtfZsNJM.get(i + this.f46961VOXoBRSAa);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46962RSAaY;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbs, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo43963RSAaYb() {
        return this.f46963LdHgwGPDjtfZsNJM.mo43967jtfZsNJMlC() + this.f46961VOXoBRSAa + this.f46962RSAaY;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbs
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzbs subList(int i, int i2) {
        zzbf.m43941RSAaYb(i, i2, this.f46962RSAaY);
        int i3 = this.f46961VOXoBRSAa;
        return this.f46963LdHgwGPDjtfZsNJM.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo43964qkFVOXoB() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final Object[] mo43966zyhKq() {
        return this.f46963LdHgwGPDjtfZsNJM.mo43966zyhKq();
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo43967jtfZsNJMlC() {
        return this.f46963LdHgwGPDjtfZsNJM.mo43967jtfZsNJMlC() + this.f46961VOXoBRSAa;
    }
}
