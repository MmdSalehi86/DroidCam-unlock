package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgtp extends zzgtw {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zzgsx f41730jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgtp(zzgty zzgtyVar, CharSequence charSequence, zzgsx zzgsxVar) {
        super(zzgtyVar, charSequence);
        this.f41730jtfZsNJMlC = zzgsxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtw
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int mo37395RSAaYb(int i) {
        CharSequence charSequence = this.f41736VOXoBRSAa;
        int length = charSequence.length();
        zzgtj.m37389zyhKq(i, length, "index");
        while (i < length) {
            if (this.f41730jtfZsNJMlC.mo37363zyhKqkFVOX(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgtw
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int mo37396jtfZsNJMlC(int i) {
        return i + 1;
    }
}
