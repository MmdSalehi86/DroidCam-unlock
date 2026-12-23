package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes2.dex */
final class zzs extends zzv {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final /* synthetic */ zzp f45405lCixm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzw zzwVar, CharSequence charSequence, zzp zzpVar) {
        super(zzwVar, charSequence);
        this.f45405lCixm = zzpVar;
    }

    @Override // com.google.android.gms.internal.common.zzv
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int mo41484RSAaYb(int i) {
        CharSequence charSequence = this.f45409VOXoBRSAa;
        int length = charSequence.length();
        zzr.m41481ixm(i, length, "index");
        while (i < length) {
            if (this.f45405lCixm.mo41477zyhKqkFVOX(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzv
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int mo41485jtfZsNJMlC(int i) {
        return i + 1;
    }
}
