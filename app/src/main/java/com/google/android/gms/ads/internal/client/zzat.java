package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbzy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzat extends zzax {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Context f23999EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzaw f24000ixm;

    public zzat(zzaw zzawVar, Context context) {
        this.f23999EcrQTnpuWeUzy = context;
        Objects.requireNonNull(zzawVar);
        this.f24000ixm = zzawVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo26529EcrQTnpuWeUzy() {
        Context context = this.f23999EcrQTnpuWeUzy;
        zzbiq.m31383zyhKqkFVOX(context);
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29800x8b6b0206)).booleanValue()) {
            return this.f24000ixm.m26540RSAaYbLdHgwGP().m26835ixm(this.f23999EcrQTnpuWeUzy);
        }
        try {
            IBinder iBinderM26696ZsNJMlCi = ((zzcz) com.google.android.gms.ads.internal.util.client.zzs.m27064zyhKqkFVOX(context, "com.google.android.gms.ads.ChimeraMobileAdsSettingManagerCreatorImpl", new com.google.android.gms.ads.internal.util.client.zzq() { // from class: com.google.android.gms.ads.internal.client.zzas
                @Override // com.google.android.gms.ads.internal.util.client.zzq
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ Object mo26532RSAaYb(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
                    return iInterfaceQueryLocalInterface instanceof zzcz ? (zzcz) iInterfaceQueryLocalInterface : new zzcz(iBinder);
                }
            })).m26696ZsNJMlCi(ObjectWrapper.m28858xa7fb02d5(context), ModuleDescriptor.MODULE_VERSION);
            if (iBinderM26696ZsNJMlCi == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM26696ZsNJMlCi.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            return iInterfaceQueryLocalInterface instanceof zzcy ? (zzcy) iInterfaceQueryLocalInterface : new zzcw(iBinderM26696ZsNJMlCi);
        } catch (RemoteException e) {
            e = e;
            zzaw zzawVar = this.f24000ixm;
            zzawVar.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23999EcrQTnpuWeUzy));
            zzawVar.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e2) {
            e = e2;
            zzaw zzawVar2 = this.f24000ixm;
            zzawVar2.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23999EcrQTnpuWeUzy));
            zzawVar2.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        } catch (NullPointerException e3) {
            e = e3;
            zzaw zzawVar3 = this.f24000ixm;
            zzawVar3.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23999EcrQTnpuWeUzy));
            zzawVar3.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo26530ixm(zzco zzcoVar) {
        return zzcoVar.mo26515AaYbLdH(ObjectWrapper.m28858xa7fb02d5(this.f23999EcrQTnpuWeUzy), ModuleDescriptor.MODULE_VERSION);
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo26531zyhKqkFVOX() {
        zzaw.m26533DjtfZs(this.f23999EcrQTnpuWeUzy, "mobile_ads_settings");
        return new zzfj();
    }
}
