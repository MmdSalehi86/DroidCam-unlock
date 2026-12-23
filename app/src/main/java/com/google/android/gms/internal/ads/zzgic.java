package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgic implements zzgiw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzaxm f41063EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f41064RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgqf f41065ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f41066zyhKqkFVOX;

    public zzgic(zzaxm zzaxmVar, Map map, zzgdf zzgdfVar, zzgqh zzgqhVar) {
        this.f41066zyhKqkFVOX = map;
        this.f41063EcrQTnpuWeUzy = zzaxmVar;
        this.f41065ixm = zzgqhVar.m37255zyhKqkFVOX(112);
        this.f41064RSAaYb = zzgdfVar.m36854bLdHgwGPDjtfZs();
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        m37036zyhKqkFVOX();
        return null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Void m37036zyhKqkFVOX() {
        zzaym zzaymVar;
        try {
            try {
                this.f41065ixm.m37251zyhKqkFVOX();
                InterfaceFutureC0647g3 interfaceFutureC0647g3 = (InterfaceFutureC0647g3) this.f41066zyhKqkFVOX.get("gs");
                if (interfaceFutureC0647g3 != null && (zzaymVar = (zzaym) interfaceFutureC0647g3.get(this.f41064RSAaYb, TimeUnit.MILLISECONDS)) != null) {
                    zzaxm zzaxmVar = this.f41063EcrQTnpuWeUzy;
                    synchronized (zzaxmVar) {
                        zzaxmVar.m30375x30d4d93a(zzaymVar.m30527xb182ba07());
                        zzaxmVar.m30422Cixm(zzaymVar.m30557OXoBRSAaYbLdHg());
                    }
                }
            } catch (Throwable th) {
                this.f41065ixm.m37250ixm();
                throw th;
            }
        } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException e) {
            this.f41065ixm.m37249EcrQTnpuWeUzy(e);
        }
        this.f41065ixm.m37250ixm();
        return null;
    }
}
