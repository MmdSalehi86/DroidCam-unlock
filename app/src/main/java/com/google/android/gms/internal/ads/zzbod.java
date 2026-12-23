package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.formats.OnAdManagerAdViewLoadedListener;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbod extends zzbnl {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final OnAdManagerAdViewLoadedListener f30705hKqkFVOX;

    @Override // com.google.android.gms.internal.ads.zzbnm
    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥 */
    public final void mo31588ZsNJMlCixm(com.google.android.gms.ads.internal.client.zzbu zzbuVar, IObjectWrapper iObjectWrapper) {
        if (zzbuVar == null || iObjectWrapper == null) {
            return;
        }
        AdManagerAdView adManagerAdView = new AdManagerAdView((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
        try {
            if (zzbuVar.mo26616zyhKqkFVO() instanceof com.google.android.gms.ads.internal.client.zzg) {
                com.google.android.gms.ads.internal.client.zzg zzgVar = (com.google.android.gms.ads.internal.client.zzg) zzbuVar.mo26616zyhKqkFVO();
                adManagerAdView.setAdListener(zzgVar != null ? zzgVar.m26870hKqkFVOXoBRS() : null);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
        try {
            if (zzbuVar.mo26614VOXoBRSAa() instanceof zzbff) {
                zzbff zzbffVar = (zzbff) zzbuVar.mo26614VOXoBRSAa();
                adManagerAdView.setAppEventListener(zzbffVar != null ? zzbffVar.m30955gwGPDjtfZsNJMl() : null);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e2);
        }
        com.google.android.gms.ads.internal.util.client.zzf.f24349EcrQTnpuWeUzy.post(new zzboc(this, adManagerAdView, zzbuVar));
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final /* synthetic */ OnAdManagerAdViewLoadedListener m31635gwGPDjtfZsNJMl() {
        return this.f30705hKqkFVOX;
    }
}
