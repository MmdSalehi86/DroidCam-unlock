package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgwl extends zzgwm {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient int f41862VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f41863RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzgwm f41864LdHgwGPDjtfZsNJM;

    public zzgwl(zzgwm zzgwmVar, int i, int i2) {
        Objects.requireNonNull(zzgwmVar);
        this.f41864LdHgwGPDjtfZsNJM = zzgwmVar;
        this.f41862VOXoBRSAa = i;
        this.f41863RSAaY = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzgtj.m37384qkFVOXoB(i, this.f41863RSAaY, "index");
        return this.f41864LdHgwGPDjtfZsNJM.get(i + this.f41862VOXoBRSAa);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41863RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzgwi
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final Object[] mo37541RSAaYb() {
        return this.f41864LdHgwGPDjtfZsNJM.mo37541RSAaYb();
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzgwm subList(int i, int i2) {
        zzgtj.m37383RSAaYbLdHgwGP(i, i2, this.f41863RSAaY);
        int i3 = this.f41862VOXoBRSAa;
        return this.f41864LdHgwGPDjtfZsNJM.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgwi
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo37542qkFVOXoB() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgwi
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo37545jtfZsNJMlC() {
        return this.f41864LdHgwGPDjtfZsNJM.mo37545jtfZsNJMlC() + this.f41862VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzgwi
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final int mo37546qkFVOXoBRSAaY() {
        return this.f41864LdHgwGPDjtfZsNJM.mo37545jtfZsNJMlC() + this.f41862VOXoBRSAa + this.f41863RSAaY;
    }
}
