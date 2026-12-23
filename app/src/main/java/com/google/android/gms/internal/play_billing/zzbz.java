package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbz extends zzbs {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzbs f46975LdHgwGPDjtfZsNJM = new zzbz(new Object[0], 0);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient Object[] f46976VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f46977RSAaY;

    public zzbz(Object[] objArr, int i) {
        this.f46976VOXoBRSAa = objArr;
        this.f46977RSAaY = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzbf.m43943zyhKqkFVOX(i, this.f46977RSAaY, "index");
        Object obj = this.f46976VOXoBRSAa[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46977RSAaY;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo43963RSAaYb() {
        return this.f46977RSAaY;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo43964qkFVOXoB() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbs, com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final int mo43965ixm(Object[] objArr, int i) {
        Object[] objArr2 = this.f46976VOXoBRSAa;
        int i2 = this.f46977RSAaY;
        System.arraycopy(objArr2, 0, objArr, 0, i2);
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final Object[] mo43966zyhKq() {
        return this.f46976VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo43967jtfZsNJMlC() {
        return 0;
    }
}
