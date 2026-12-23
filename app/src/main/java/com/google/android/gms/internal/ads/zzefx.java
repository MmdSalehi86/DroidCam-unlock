package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zzefx extends zzegc {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final VersionInfoParcel f37261lCixm;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Context f37262zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final zzefw f37263ZsNJMlCixm;

    public zzefx(Context context, VersionInfoParcel versionInfoParcel, zzefw zzefwVar, zzcag zzcagVar) {
        this.f37262zyhKqkFVO = context;
        this.f37261lCixm = versionInfoParcel;
        this.f37263ZsNJMlCixm = zzefwVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        synchronized (this.f37271EcrQTnpuWeUz) {
            if (!this.f37270RSAaY) {
                this.f37270RSAaY = true;
                try {
                    this.f37273jtfZsNJMlC.m32041AaYbLdH().mo32045YbLdHgwG(this.f37261lCixm.f24340hKqkFVOX);
                    this.f37263ZsNJMlCixm.mo34733zyhKqkFVOX();
                } catch (RemoteException e) {
                    this.f37263ZsNJMlCixm.mo34732EcrQTnpuWeUzy(e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzegc, com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Cannot connect to remote service, fallback to local instance.");
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 33);
        sb.append("Connection suspended with cause: ");
        sb.append(i);
        this.f37263ZsNJMlCixm.mo34732EcrQTnpuWeUzy(new RemoteException(sb.toString()));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34734ixm() {
        synchronized (this.f37271EcrQTnpuWeUz) {
            try {
                if (this.f37269VOXoBRSAa) {
                    return;
                }
                this.f37269VOXoBRSAa = true;
                zzcaf zzcafVar = new zzcaf(this.f37262zyhKqkFVO, com.google.android.gms.ads.internal.zzt.m27401sNJMlCixm().m27161zyhKqkFVOX(), this, this);
                this.f37273jtfZsNJMlC = zzcafVar;
                zzcafVar.m28421xm();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzegc, com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        super.mo28433Cixm(connectionResult);
        this.f37263ZsNJMlCixm.mo34732EcrQTnpuWeUzy(new RemoteException("Connection failed: ".concat(String.valueOf(connectionResult.m27825oBRSAaYb()))));
    }
}
