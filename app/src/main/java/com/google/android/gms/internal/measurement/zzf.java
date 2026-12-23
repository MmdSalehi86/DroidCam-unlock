package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzg f46377EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzj f46378RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzg f46379ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzaw f46380zyhKqkFVOX;

    public zzf() {
        zzaw zzawVar = new zzaw();
        this.f46380zyhKqkFVOX = zzawVar;
        zzg zzgVar = new zzg(null, zzawVar);
        this.f46379ixm = zzgVar;
        this.f46377EcrQTnpuWeUzy = zzgVar.m42490ixm();
        zzj zzjVar = new zzj();
        this.f46378RSAaYb = zzjVar;
        zzgVar.m42495oBRSAaY("require", new zzw(zzjVar));
        zzjVar.m43163zyhKqkFVOX("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.zze
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzy();
            }
        });
        zzgVar.m42495oBRSAaY("runtime.counter", new zzah(Double.valueOf(0.0d)));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzao m42362zyhKqkFVOX(zzg zzgVar, zzje... zzjeVarArr) {
        zzao zzaoVarM42797EcrQTnpuWeUzy = zzao.f46136zyhKqkFVOX;
        for (zzje zzjeVar : zzjeVarArr) {
            zzaoVarM42797EcrQTnpuWeUzy = zzi.m42797EcrQTnpuWeUzy(zzjeVar);
            zzh.m42590DjtfZs(this.f46379ixm);
            if ((zzaoVarM42797EcrQTnpuWeUzy instanceof zzap) || (zzaoVarM42797EcrQTnpuWeUzy instanceof zzan)) {
                zzaoVarM42797EcrQTnpuWeUzy = this.f46380zyhKqkFVOX.m42297EcrQTnpuWeUzy(zzgVar, zzaoVarM42797EcrQTnpuWeUzy);
            }
        }
        return zzaoVarM42797EcrQTnpuWeUzy;
    }
}
