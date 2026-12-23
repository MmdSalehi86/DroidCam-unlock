package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbvc;
import com.google.android.gms.internal.ads.zzbzy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzap extends zzax {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Context f23990EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzbvc f23991RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ String f23992ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzaw f23993oBRSAaY;

    public zzap(zzaw zzawVar, Context context, String str, zzbvc zzbvcVar) {
        this.f23990EcrQTnpuWeUzy = context;
        this.f23992ixm = str;
        this.f23991RSAaYb = zzbvcVar;
        Objects.requireNonNull(zzawVar);
        this.f23993oBRSAaY = zzawVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo26529EcrQTnpuWeUzy() {
        Context context = this.f23990EcrQTnpuWeUzy;
        zzbiq.m31383zyhKqkFVOX(context);
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29800x8b6b0206)).booleanValue()) {
            return this.f23993oBRSAaY.m26547zyhKq().m26871ixm(this.f23990EcrQTnpuWeUzy, this.f23992ixm, this.f23991RSAaYb);
        }
        try {
            IBinder iBinderM26604ZsNJMlCi = ((zzbr) com.google.android.gms.ads.internal.util.client.zzs.m27064zyhKqkFVOX(context, "com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl", new com.google.android.gms.ads.internal.util.client.zzq() { // from class: com.google.android.gms.ads.internal.client.zzao
                @Override // com.google.android.gms.ads.internal.util.client.zzq
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ Object mo26532RSAaYb(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                    return iInterfaceQueryLocalInterface instanceof zzbr ? (zzbr) iInterfaceQueryLocalInterface : new zzbr(iBinder);
                }
            })).m26604ZsNJMlCi(ObjectWrapper.m28858xa7fb02d5(context), this.f23992ixm, this.f23991RSAaYb, ModuleDescriptor.MODULE_VERSION);
            if (iBinderM26604ZsNJMlCi == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM26604ZsNJMlCi.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            return iInterfaceQueryLocalInterface instanceof zzbq ? (zzbq) iInterfaceQueryLocalInterface : new zzbo(iBinderM26604ZsNJMlCi);
        } catch (RemoteException e) {
            e = e;
            zzaw zzawVar = this.f23993oBRSAaY;
            zzawVar.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23990EcrQTnpuWeUzy));
            zzawVar.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e2) {
            e = e2;
            zzaw zzawVar2 = this.f23993oBRSAaY;
            zzawVar2.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23990EcrQTnpuWeUzy));
            zzawVar2.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        } catch (NullPointerException e3) {
            e = e3;
            zzaw zzawVar3 = this.f23993oBRSAaY;
            zzawVar3.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f23990EcrQTnpuWeUzy));
            zzawVar3.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo26530ixm(zzco zzcoVar) {
        return zzcoVar.mo26520zyh(ObjectWrapper.m28858xa7fb02d5(this.f23990EcrQTnpuWeUzy), this.f23992ixm, this.f23991RSAaYb, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo26531zyhKqkFVOX() {
        zzaw.m26533DjtfZs(this.f23990EcrQTnpuWeUzy, "native_ad");
        return new zzff();
    }
}
