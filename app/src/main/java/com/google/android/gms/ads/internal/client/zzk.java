package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbvc;
import com.google.android.gms.internal.ads.zzbzy;
import com.google.android.gms.internal.ads.zzcaa;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk extends RemoteCreator {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzcaa f24146ixm;

    public zzk() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbu m26872ixm(Context context, zzr zzrVar, String str, zzbvc zzbvcVar, int i) {
        zzbiq.m31383zyhKqkFVOX(context);
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29800x8b6b0206)).booleanValue()) {
            try {
                IBinder iBinderM26648ZsNJMlCi = ((zzbv) m28860EcrQTnpuWeUzy(context)).m26648ZsNJMlCi(ObjectWrapper.m28858xa7fb02d5(context), zzrVar, str, zzbvcVar, ModuleDescriptor.MODULE_VERSION, i);
                if (iBinderM26648ZsNJMlCi == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinderM26648ZsNJMlCi.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                return iInterfaceQueryLocalInterface instanceof zzbu ? (zzbu) iInterfaceQueryLocalInterface : new zzbs(iBinderM26648ZsNJMlCi);
            } catch (RemoteException e) {
                e = e;
                com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Could not create remote AdManager.", e);
                return null;
            } catch (RemoteCreator.RemoteCreatorException e2) {
                e = e2;
                com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Could not create remote AdManager.", e);
                return null;
            }
        }
        try {
            IBinder iBinderM26648ZsNJMlCi2 = ((zzbv) com.google.android.gms.ads.internal.util.client.zzs.m27064zyhKqkFVOX(context, "com.google.android.gms.ads.ChimeraAdManagerCreatorImpl", new com.google.android.gms.ads.internal.util.client.zzq() { // from class: com.google.android.gms.ads.internal.client.zzj
                @Override // com.google.android.gms.ads.internal.util.client.zzq
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ Object mo26532RSAaYb(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                    return iInterfaceQueryLocalInterface2 instanceof zzbv ? (zzbv) iInterfaceQueryLocalInterface2 : new zzbv(iBinder);
                }
            })).m26648ZsNJMlCi(ObjectWrapper.m28858xa7fb02d5(context), zzrVar, str, zzbvcVar, ModuleDescriptor.MODULE_VERSION, i);
            if (iBinderM26648ZsNJMlCi2 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface2 = iBinderM26648ZsNJMlCi2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            return iInterfaceQueryLocalInterface2 instanceof zzbu ? (zzbu) iInterfaceQueryLocalInterface2 : new zzbs(iBinderM26648ZsNJMlCi2);
        } catch (RemoteException e3) {
            e = e3;
            Throwable th = e;
            zzcaa zzcaaVarM32028ixm = zzbzy.m32028ixm(context);
            this.f24146ixm = zzcaaVarM32028ixm;
            zzcaaVarM32028ixm.mo32036zyhKqkFVOX(th, "AdManagerCreator.newAdManagerByDynamiteLoader");
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", th);
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e4) {
            e = e4;
            Throwable th2 = e;
            zzcaa zzcaaVarM32028ixm2 = zzbzy.m32028ixm(context);
            this.f24146ixm = zzcaaVarM32028ixm2;
            zzcaaVarM32028ixm2.mo32036zyhKqkFVOX(th2, "AdManagerCreator.newAdManagerByDynamiteLoader");
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", th2);
            return null;
        } catch (NullPointerException e5) {
            e = e5;
            Throwable th3 = e;
            zzcaa zzcaaVarM32028ixm3 = zzbzy.m32028ixm(context);
            this.f24146ixm = zzcaaVarM32028ixm3;
            zzcaaVarM32028ixm3.mo32036zyhKqkFVOX(th3, "AdManagerCreator.newAdManagerByDynamiteLoader");
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", th3);
            return null;
        }
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ Object mo26836zyhKqkFVOX(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        return iInterfaceQueryLocalInterface instanceof zzbv ? (zzbv) iInterfaceQueryLocalInterface : new zzbv(iBinder);
    }
}
