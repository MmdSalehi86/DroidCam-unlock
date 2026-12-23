package com.google.android.gms.internal.consent_sdk;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdu extends zzdv {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient int f45650VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f45651RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzdv f45652LdHgwGPDjtfZsNJM;

    public zzdu(zzdv zzdvVar, int i, int i2) {
        Objects.requireNonNull(zzdvVar);
        this.f45652LdHgwGPDjtfZsNJM = zzdvVar;
        this.f45650VOXoBRSAa = i;
        this.f45651RSAaY = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzdj.m41606zyhKqkFVOX(i, this.f45651RSAaY, "index");
        return this.f45652LdHgwGPDjtfZsNJM.get(i + this.f45650VOXoBRSAa);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45651RSAaY;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdv, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final Object[] mo41616DjtfZs() {
        return this.f45652LdHgwGPDjtfZsNJM.mo41616DjtfZs();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo41617RSAaYb() {
        return this.f45652LdHgwGPDjtfZsNJM.mo41619jtfZsNJMlC() + this.f45650VOXoBRSAa + this.f45651RSAaY;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdv
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzdv subList(int i, int i2) {
        zzdj.m41605ixm(i, i2, this.f45651RSAaY);
        int i3 = this.f45650VOXoBRSAa;
        return this.f45652LdHgwGPDjtfZsNJM.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzds
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo41619jtfZsNJMlC() {
        return this.f45652LdHgwGPDjtfZsNJM.mo41619jtfZsNJMlC() + this.f45650VOXoBRSAa;
    }
}
