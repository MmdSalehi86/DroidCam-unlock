package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgix implements zzgiw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f41128EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzaxm f41129RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzght f41130ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f41131zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzgqf f41132oBRSAaY;

    public zzgix(String str, String str2, zzaxm zzaxmVar, zzght zzghtVar, zzgqf zzgqfVar) {
        this.f41131zyhKqkFVOX = str;
        this.f41128EcrQTnpuWeUzy = str2;
        this.f41129RSAaYb = zzaxmVar;
        this.f41130ixm = zzghtVar;
        this.f41132oBRSAaY = zzgqfVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        try {
            this.f41132oBRSAaY.m37251zyhKqkFVOX();
            Method methodMo37025qkFVOXoBRSAaY = this.f41130ixm.mo37025qkFVOXoBRSAaY(this.f41131zyhKqkFVOX, this.f41128EcrQTnpuWeUzy);
            if (methodMo37025qkFVOXoBRSAaY != null) {
                mo37034zyhKqkFVOX(methodMo37025qkFVOXoBRSAaY, this.f41129RSAaYb);
            }
            this.f41132oBRSAaY.m37250ixm();
            return null;
        } catch (Throwable th) {
            try {
                this.f41132oBRSAaY.m37249EcrQTnpuWeUzy(th);
                throw th;
            } catch (Throwable th2) {
                this.f41132oBRSAaY.m37250ixm();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract void mo37034zyhKqkFVOX(Method method, zzaxm zzaxmVar);
}
