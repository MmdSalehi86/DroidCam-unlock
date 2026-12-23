package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzhcu extends zzhcd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Callable f42100VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzhcv f42101RSAaY;

    public zzhcu(zzhcv zzhcvVar, Callable callable) {
        Objects.requireNonNull(zzhcvVar);
        this.f42101RSAaY = zzhcvVar;
        callable.getClass();
        this.f42100VOXoBRSAa = callable;
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final boolean mo37786RSAaYb() {
        return this.f42101RSAaY.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final String mo37783ixm() {
        return this.f42100VOXoBRSAa.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Object mo37785zyhKqkFVOX() {
        return this.f42100VOXoBRSAa.call();
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo37788jtfZsNJMlC(Throwable th) {
        this.f42101RSAaY.mo36788YbLdHgwGPDjtfZsN(th);
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo37789oBRSAaY(Object obj) {
        this.f42101RSAaY.mo36787fZsNJMl(obj);
    }
}
