package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeel {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhcg f37156EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzimo f37157RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzefv f37158ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f37159zyhKqkFVOX;

    public zzeel(zzhcg zzhcgVar, zzhcg zzhcgVar2, zzefv zzefvVar, zzimo zzimoVar) {
        this.f37159zyhKqkFVOX = zzhcgVar;
        this.f37156EcrQTnpuWeUzy = zzhcgVar2;
        this.f37158ixm = zzefvVar;
        this.f37157RSAaYb = zzimoVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzegs m34683EcrQTnpuWeUzy(zzcbd zzcbdVar) {
        return (zzegs) this.f37158ixm.m34731ixm(zzcbdVar).get(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29767gwGPDjtfZ)).intValue(), TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34684ixm(final zzcbd zzcbdVar, int i, zzegr zzegrVar) {
        Bundle bundle;
        if (zzcbdVar != null && (bundle = zzcbdVar.f31250eUzyhK) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzhbw.m37798fZsNJMl(((zzeii) this.f37157RSAaYb.m40042EcrQTnpuWeUzy()).m34792hKqkFVOXoBRS(zzcbdVar, i), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzeej
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return zzhbw.m37807zyhKqkFVOX(new zzegs((InputStream) obj, zzcbdVar));
            }
        }, this.f37156EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34685zyhKqkFVOX(final zzcbd zzcbdVar) {
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37806puWeUzyhK;
        String str = zzcbdVar.f31247RSAaY;
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        if (com.google.android.gms.ads.internal.util.zzs.m27307jtfZsNJMlC(str)) {
            interfaceFutureC0647g3M37806puWeUzyhK = zzhbw.m37805ixm(new zzegr(1));
        } else {
            interfaceFutureC0647g3M37806puWeUzyhK = zzhbw.m37806puWeUzyhK(this.f37159zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzeek
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f37155zyhKqkFVOX.m34683EcrQTnpuWeUzy(zzcbdVar);
                }
            }), ExecutionException.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzeeh
                @Override // com.google.android.gms.internal.ads.zzhbe
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                    Throwable cause = (ExecutionException) obj;
                    if (cause.getCause() != null) {
                        cause = cause.getCause();
                    }
                    return zzhbw.m37805ixm(cause);
                }
            }, this.f37156EcrQTnpuWeUzy);
        }
        final int callingUid = Binder.getCallingUid();
        return zzhbw.m37806puWeUzyhK(interfaceFutureC0647g3M37806puWeUzyhK, zzegr.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzeei
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f37152zyhKqkFVOX.m34684ixm(zzcbdVar, callingUid, (zzegr) obj);
            }
        }, this.f37156EcrQTnpuWeUzy);
    }
}
