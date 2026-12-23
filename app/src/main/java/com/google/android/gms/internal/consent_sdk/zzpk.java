package com.google.android.gms.internal.consent_sdk;

import androidx.appcompat.graphics.drawable.bSRh.WjRk;

/* JADX INFO: loaded from: classes2.dex */
class zzpk extends zzpj {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final byte[] f45754VOXoBRSAa;

    public zzpk(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f45754VOXoBRSAa = bArr;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzpm mo41811DjtfZs(int i, int i2) {
        zzpm.m41815RSAaYbLdHgwGP(0, 47, mo41810jtfZsNJMlC());
        return new zzph(this.f45754VOXoBRSAa, 0, 47);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public byte mo41807RSAaYb(int i) {
        return this.f45754VOXoBRSAa[i];
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public int mo41808EcrQTnpuWeU() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo41812qkFVOXoB(zzpe zzpeVar) {
        zzpeVar.mo41805zyhKqkFVOX(this.f45754VOXoBRSAa, 0, mo41810jtfZsNJMlC());
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public byte mo41809ixm(int i) {
        return this.f45754VOXoBRSAa[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public int mo41810jtfZsNJMlC() {
        return this.f45754VOXoBRSAa.length;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int mo41814qkFVOXoBRSAaY(int i, int i2, int i3) {
        return zzqs.m41960EcrQTnpuWeUzy(i, this.f45754VOXoBRSAa, 0, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean mo41813zyhKq(zzpm zzpmVar) {
        if (!(zzpmVar instanceof zzpk)) {
            return zzpmVar.mo41813zyhKq(this);
        }
        int iMo41810jtfZsNJMlC = mo41810jtfZsNJMlC();
        if (iMo41810jtfZsNJMlC > zzpmVar.mo41810jtfZsNJMlC()) {
            throw new IllegalArgumentException(WjRk.FTHJu + iMo41810jtfZsNJMlC + mo41810jtfZsNJMlC());
        }
        if (iMo41810jtfZsNJMlC > zzpmVar.mo41810jtfZsNJMlC()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iMo41810jtfZsNJMlC + ", " + zzpmVar.mo41810jtfZsNJMlC());
        }
        zzpk zzpkVar = (zzpk) zzpmVar;
        byte[] bArr = this.f45754VOXoBRSAa;
        byte[] bArr2 = zzpkVar.f45754VOXoBRSAa;
        zzpkVar.mo41808EcrQTnpuWeU();
        int i = 0;
        int i2 = 0;
        while (i < iMo41810jtfZsNJMlC) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }
}
