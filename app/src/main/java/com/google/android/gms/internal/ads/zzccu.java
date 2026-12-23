package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccu {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzcci m32147zyhKqkFVOX(Context context, String str, zzbvc zzbvcVar) {
        try {
            IBinder iBinderM32141ZsNJMlCi = ((zzccm) com.google.android.gms.ads.internal.util.client.zzs.m27064zyhKqkFVOX(context, "com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl", new com.google.android.gms.ads.internal.util.client.zzq() { // from class: com.google.android.gms.internal.ads.zzcct
                @Override // com.google.android.gms.ads.internal.util.client.zzq
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ Object mo26532RSAaYb(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
                    return iInterfaceQueryLocalInterface instanceof zzccm ? (zzccm) iInterfaceQueryLocalInterface : new zzccm(iBinder);
                }
            })).m32141ZsNJMlCi(ObjectWrapper.m28858xa7fb02d5(context), str, zzbvcVar, ModuleDescriptor.MODULE_VERSION);
            if (iBinderM32141ZsNJMlCi == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM32141ZsNJMlCi.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            return iInterfaceQueryLocalInterface instanceof zzcci ? (zzcci) iInterfaceQueryLocalInterface : new zzccg(iBinderM32141ZsNJMlCi);
        } catch (RemoteException e) {
            e = e;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e2) {
            e = e2;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
            return null;
        }
    }
}
