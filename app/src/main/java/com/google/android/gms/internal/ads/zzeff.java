package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeff {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhcg f37197EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzege f37198RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhcg f37199ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ScheduledExecutorService f37200zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzimo f37201oBRSAaY;

    public zzeff(ScheduledExecutorService scheduledExecutorService, zzhcg zzhcgVar, zzhcg zzhcgVar2, zzege zzegeVar, zzimo zzimoVar) {
        this.f37200zyhKqkFVOX = scheduledExecutorService;
        this.f37197EcrQTnpuWeUzy = zzhcgVar;
        this.f37199ixm = zzhcgVar2;
        this.f37198RSAaYb = zzegeVar;
        this.f37201oBRSAaY = zzimoVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34709EcrQTnpuWeUzy(final zzcbd zzcbdVar, int i, Throwable th) {
        Bundle bundle;
        if (zzcbdVar != null && (bundle = zzcbdVar.f31250eUzyhK) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzhbw.m37798fZsNJMl(((zzeii) this.f37201oBRSAaY.m40042EcrQTnpuWeUzy()).m34794XoBRSAaYbLdHgw(zzcbdVar, i), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzefd
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return zzhbw.m37807zyhKqkFVOX(new zzegs((InputStream) obj, zzcbdVar));
            }
        }, this.f37197EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzegs m34710ixm(zzcbd zzcbdVar) {
        return (zzegs) this.f37198RSAaYb.m34745ixm(zzcbdVar).get(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29767gwGPDjtfZ)).intValue(), TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34711zyhKqkFVOX(final zzcbd zzcbdVar) {
        InterfaceFutureC0647g3 interfaceFutureC0647g3Mo37761MlCixm;
        String str = zzcbdVar.f31247RSAaY;
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        if (com.google.android.gms.ads.internal.util.zzs.m27307jtfZsNJMlC(str)) {
            interfaceFutureC0647g3Mo37761MlCixm = zzhbw.m37805ixm(new zzegr(1));
        } else {
            interfaceFutureC0647g3Mo37761MlCixm = (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29925YbLdHgwGPDjt)).booleanValue() || ((Boolean) zzblb.f30635zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) ? this.f37199ixm.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzefc
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f37192zyhKqkFVOX.m34710ixm(zzcbdVar);
                }
            }) : this.f37198RSAaYb.m34745ixm(zzcbdVar);
        }
        final int callingUid = Binder.getCallingUid();
        return (zzhbo) zzhbw.m37806puWeUzyhK((zzhbo) zzhbw.m37800lCixm(zzhbo.m37791LdHgwGPDjtfZsNJM(interfaceFutureC0647g3Mo37761MlCixm), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29767gwGPDjtfZ)).intValue(), TimeUnit.SECONDS, this.f37200zyhKqkFVOX), Throwable.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzefe
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f37196zyhKqkFVOX.m34709EcrQTnpuWeUzy(zzcbdVar, callingUid, (Throwable) obj);
            }
        }, this.f37197EcrQTnpuWeUzy);
    }
}
