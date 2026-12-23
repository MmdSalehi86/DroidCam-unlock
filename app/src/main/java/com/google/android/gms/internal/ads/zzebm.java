package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzebm implements zzhbt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzebw f36903zyhKqkFVOX;

    public zzebm(zzebw zzebwVar) {
        Objects.requireNonNull(zzebwVar);
        this.f36903zyhKqkFVOX = zzebwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        final String str = (String) obj;
        synchronized (this) {
            zzebw zzebwVar = this.f36903zyhKqkFVOX;
            zzebwVar.m34552zyhKq(true);
            zzebwVar.m34546qkFVOXoB("com.google.android.gms.ads.MobileAds", true, "", (int) (com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - zzebwVar.m34545RSAaYbLdHgwGP()));
            zzebwVar.m34557zyhKqkFVOX().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzebl
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f36902hKqkFVOX.f36903zyhKqkFVOX.m34538DjtfZs(str);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        synchronized (this) {
            zzebw zzebwVar = this.f36903zyhKqkFVOX;
            zzebwVar.m34552zyhKq(true);
            zzebwVar.m34546qkFVOXoB("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - zzebwVar.m34545RSAaYbLdHgwGP()));
            zzebwVar.m34541EcrQTnpuWeU().m32325ixm(new Exception());
        }
    }
}
