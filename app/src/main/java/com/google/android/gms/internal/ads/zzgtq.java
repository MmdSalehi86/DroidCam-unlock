package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
final class zzgtq extends zzgtw {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zzgsy f41731jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgtq(zzgty zzgtyVar, CharSequence charSequence, zzgsy zzgsyVar) {
        super(zzgtyVar, charSequence);
        this.f41731jtfZsNJMlC = zzgsyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtw
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo37395RSAaYb(int i) {
        Matcher matcher = ((zzgtb) this.f41731jtfZsNJMlC).f41716zyhKqkFVOX;
        if (matcher.find(i)) {
            return matcher.start();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgtw
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo37396jtfZsNJMlC(int i) {
        return ((zzgtb) this.f41731jtfZsNJMlC).f41716zyhKqkFVOX.end();
    }
}
