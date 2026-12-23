package com.google.android.gms.ads.internal.client;

import android.app.Activity;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;
import com.google.android.gms.internal.ads.zzbzy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzac extends zzax {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Activity f23959EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzaw f23960ixm;

    public zzac(zzaw zzawVar, Activity activity) {
        this.f23959EcrQTnpuWeUzy = activity;
        Objects.requireNonNull(zzawVar);
        this.f23960ixm = zzawVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo26529EcrQTnpuWeUzy() {
        Activity activity = this.f23959EcrQTnpuWeUzy;
        zzbiq.m31383zyhKqkFVOX(activity);
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29800x8b6b0206)).booleanValue()) {
            zzaw zzawVar = this.f23960ixm;
            return zzawVar.m26551zyhKqkFVOX().m32012ixm(this.f23959EcrQTnpuWeUzy);
        }
        try {
            return zzbza.m32013hKqkFVOXoBRS(((zzbze) com.google.android.gms.ads.internal.util.client.zzs.m27064zyhKqkFVOX(activity, "com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl", new com.google.android.gms.ads.internal.util.client.zzq() { // from class: com.google.android.gms.ads.internal.client.zzab
                @Override // com.google.android.gms.ads.internal.util.client.zzq
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
                public final /* synthetic */ Object mo26532RSAaYb(Object obj) {
                    return zzbzd.m32015hKqkFVOXoBRS((IBinder) obj);
                }
            })).mo32014YbLdHgwGPDjtfZsN(ObjectWrapper.m28858xa7fb02d5(activity)));
        } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException e) {
            zzaw zzawVar2 = this.f23960ixm;
            zzawVar2.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23959EcrQTnpuWeUzy.getApplicationContext()));
            zzawVar2.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.createAdOverlay");
            return null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo26530ixm(zzco zzcoVar) {
        return zzcoVar.mo26527x9b5a29ab(ObjectWrapper.m28858xa7fb02d5(this.f23959EcrQTnpuWeUzy));
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo26531zyhKqkFVOX() {
        zzaw.m26533DjtfZs(this.f23959EcrQTnpuWeUzy, "ad_overlay");
        return null;
    }
}
