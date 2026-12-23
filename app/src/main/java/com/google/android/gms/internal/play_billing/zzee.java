package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzee extends zzed {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final byte[] f47058VOXoBRSAa;

    public zzee(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f47058VOXoBRSAa = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final zzeg mo44096DjtfZs(int i, int i2) {
        byte[] bArr = this.f47058VOXoBRSAa;
        int iM44106RSAaYbLdHgwGP = zzeg.m44106RSAaYbLdHgwGP(0, i2, bArr.length);
        return iM44106RSAaYbLdHgwGP == 0 ? zzeg.f47059EcrQTnpuWeUz : new zzea(bArr, 0, iM44106RSAaYbLdHgwGP);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final byte mo44097RSAaYb(int i) {
        return this.f47058VOXoBRSAa[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo44098qkFVOXoB(zzdx zzdxVar) throws zzel {
        byte[] bArr = this.f47058VOXoBRSAa;
        ((zzek) zzdxVar).m44115VOXoBRSAa(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final byte mo44099ixm(int i) {
        return this.f47058VOXoBRSAa[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final boolean mo44100zyhKq(zzeg zzegVar) {
        if (zzegVar instanceof zzee) {
            return Arrays.equals(this.f47058VOXoBRSAa, ((zzee) zzegVar).f47058VOXoBRSAa);
        }
        if (!(zzegVar instanceof zzea)) {
            return zzegVar.mo44100zyhKq(this);
        }
        byte[] bArr = this.f47058VOXoBRSAa;
        int iMo44102qkFVOXoBRSAaY = zzegVar.mo44102qkFVOXoBRSAaY();
        int length = bArr.length;
        if (length > iMo44102qkFVOXoBRSAaY) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length <= zzegVar.mo44102qkFVOXoBRSAaY()) {
            zzea zzeaVar = (zzea) zzegVar;
            return zzeg.m44107zyhKqkFVOX(bArr, 0, zzeaVar.f47055VOXoBRSAa, zzeaVar.f47056RSAaY, length);
        }
        throw new IllegalArgumentException("Ran off end of other: 0, " + length + ", " + zzegVar.mo44102qkFVOXoBRSAaY());
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo44101jtfZsNJMlC(int i, int i2, int i3) {
        return zzfm.m44258EcrQTnpuWeUzy(i, this.f47058VOXoBRSAa, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final int mo44102qkFVOXoBRSAaY() {
        return this.f47058VOXoBRSAa.length;
    }
}
