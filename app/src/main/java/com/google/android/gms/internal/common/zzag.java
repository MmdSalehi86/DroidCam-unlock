package com.google.android.gms.internal.common;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzag extends zzah {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient int f45387VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f45388RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzah f45389LdHgwGPDjtfZsNJM;

    public zzag(zzah zzahVar, int i, int i2) {
        Objects.requireNonNull(zzahVar);
        this.f45389LdHgwGPDjtfZsNJM = zzahVar;
        this.f45387VOXoBRSAa = i;
        this.f45388RSAaY = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzr.m41479EcrQTnpuWeUzy(i, this.f45388RSAaY, "index");
        return this.f45389LdHgwGPDjtfZsNJM.get(i + this.f45387VOXoBRSAa);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45388RSAaY;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // com.google.android.gms.internal.common.zzac
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final Object[] mo41440RSAaYb() {
        return this.f45389LdHgwGPDjtfZsNJM.mo41440RSAaYb();
    }

    @Override // com.google.android.gms.internal.common.zzah
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final zzah subList(int i, int i2) {
        zzr.m41480RSAaYb(i, i2, this.f45388RSAaY);
        int i3 = this.f45387VOXoBRSAa;
        return this.f45389LdHgwGPDjtfZsNJM.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.common.zzac
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo41441qkFVOXoB() {
        return true;
    }

    @Override // com.google.android.gms.internal.common.zzac
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo41444jtfZsNJMlC() {
        return this.f45389LdHgwGPDjtfZsNJM.mo41444jtfZsNJMlC() + this.f45387VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.common.zzac
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final int mo41445qkFVOXoBRSAaY() {
        return this.f45389LdHgwGPDjtfZsNJM.mo41444jtfZsNJMlC() + this.f45387VOXoBRSAa + this.f45388RSAaY;
    }
}
