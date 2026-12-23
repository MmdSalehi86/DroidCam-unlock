package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzhct extends zzhcd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzhbd f42098VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzhcv f42099RSAaY;

    public zzhct(zzhcv zzhcvVar, zzhbd zzhbdVar) {
        Objects.requireNonNull(zzhcvVar);
        this.f42099RSAaY = zzhcvVar;
        this.f42098VOXoBRSAa = zzhbdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final boolean mo37786RSAaYb() {
        return this.f42099RSAaY.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final String mo37783ixm() {
        return this.f42098VOXoBRSAa.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo37785zyhKqkFVOX() {
        zzhbd zzhbdVar = this.f42098VOXoBRSAa;
        InterfaceFutureC0647g3 interfaceFutureC0647g3Mo27620zyhKqkFVOX = zzhbdVar.mo27620zyhKqkFVOX();
        zzgtj.m37378DjtfZs(interfaceFutureC0647g3Mo27620zyhKqkFVOX, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzhbdVar);
        return interfaceFutureC0647g3Mo27620zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo37788jtfZsNJMlC(Throwable th) {
        this.f42099RSAaY.mo36788YbLdHgwGPDjtfZsN(th);
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final /* synthetic */ void mo37789oBRSAaY(Object obj) {
        this.f42099RSAaY.m37745xm((InterfaceFutureC0647g3) obj);
    }
}
