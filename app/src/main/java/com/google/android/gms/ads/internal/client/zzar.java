package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbvc;
import com.google.android.gms.internal.ads.zzbzy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzar extends zzax {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Context f23995EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzaw f23996RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbvc f23997ixm;

    public zzar(zzaw zzawVar, Context context, zzbvc zzbvcVar) {
        this.f23995EcrQTnpuWeUzy = context;
        this.f23997ixm = zzbvcVar;
        Objects.requireNonNull(zzawVar);
        this.f23996RSAaYb = zzawVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo26529EcrQTnpuWeUzy() {
        zzch zzcfVar;
        Context context = this.f23995EcrQTnpuWeUzy;
        IObjectWrapper iObjectWrapperM28858xa7fb02d5 = ObjectWrapper.m28858xa7fb02d5(context);
        zzbiq.m31383zyhKqkFVOX(context);
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29800x8b6b0206)).booleanValue()) {
            return this.f23996RSAaYb.m26542ixm().m26873ixm(this.f23995EcrQTnpuWeUzy, this.f23997ixm);
        }
        try {
            zzci zzciVar = (zzci) com.google.android.gms.ads.internal.util.client.zzs.m27064zyhKqkFVOX(context, "com.google.android.gms.ads.ChimeraAdPreloaderCreatorImpl", new com.google.android.gms.ads.internal.util.client.zzq() { // from class: com.google.android.gms.ads.internal.client.zzaq
                @Override // com.google.android.gms.ads.internal.util.client.zzq
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ Object mo26532RSAaYb(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloaderCreator");
                    return iInterfaceQueryLocalInterface instanceof zzci ? (zzci) iInterfaceQueryLocalInterface : new zzci(iBinder);
                }
            });
            zzbvc zzbvcVar = this.f23997ixm;
            IBinder iBinderM26674ZsNJMlCi = zzciVar.m26674ZsNJMlCi(iObjectWrapperM28858xa7fb02d5, zzbvcVar, ModuleDescriptor.MODULE_VERSION);
            if (iBinderM26674ZsNJMlCi == null) {
                zzcfVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderM26674ZsNJMlCi.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                zzcfVar = iInterfaceQueryLocalInterface instanceof zzch ? (zzch) iInterfaceQueryLocalInterface : new zzcf(iBinderM26674ZsNJMlCi);
            }
            zzcfVar.mo26656gwGPDjtf(zzbvcVar);
            return zzcfVar;
        } catch (RemoteException e) {
            e = e;
            zzaw zzawVar = this.f23996RSAaYb;
            zzawVar.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23995EcrQTnpuWeUzy));
            zzawVar.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.getAdPreloader");
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e2) {
            e = e2;
            zzaw zzawVar2 = this.f23996RSAaYb;
            zzawVar2.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23995EcrQTnpuWeUzy));
            zzawVar2.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.getAdPreloader");
            return null;
        } catch (NullPointerException e3) {
            e = e3;
            zzaw zzawVar3 = this.f23996RSAaYb;
            zzawVar3.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23995EcrQTnpuWeUzy));
            zzawVar3.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.getAdPreloader");
            return null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo26530ixm(zzco zzcoVar) {
        return zzcoVar.mo26526(ObjectWrapper.m28858xa7fb02d5(this.f23995EcrQTnpuWeUzy), this.f23997ixm, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo26531zyhKqkFVOX() {
        zzaw.m26533DjtfZs(this.f23995EcrQTnpuWeUzy, "ads_preloader");
        return null;
    }
}
