package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzege extends zzegc {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Executor f37276lCixm;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Context f37277zyhKqkFVO;

    public zzege(Context context, Executor executor) {
        this.f37277zyhKqkFVO = context;
        this.f37276lCixm = executor;
        this.f37273jtfZsNJMlC = new zzcaf(context, com.google.android.gms.ads.internal.zzt.m27401sNJMlCixm().m27161zyhKqkFVOX(), this, this);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        synchronized (this.f37271EcrQTnpuWeUz) {
            try {
                if (!this.f37270RSAaY) {
                    this.f37270RSAaY = true;
                    try {
                        this.f37273jtfZsNJMlC.m32041AaYbLdH().mo32044x1c29ad96(this.f37272LdHgwGPDjtfZsNJM, ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29713oBRSAaYbLdHgw)).booleanValue() ? new zzegb(this.f37274hKqkFVOX, this.f37272LdHgwGPDjtfZsNJM) : new zzega(this));
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.f37274hKqkFVOX.m32325ixm(new zzegr(1));
                    } catch (Throwable th) {
                        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "RemoteSignalsClientTask.onConnected");
                        this.f37274hKqkFVOX.m32325ixm(new zzegr(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34745ixm(zzcbd zzcbdVar) {
        synchronized (this.f37271EcrQTnpuWeUz) {
            try {
                if (this.f37269VOXoBRSAa) {
                    return this.f37274hKqkFVOX;
                }
                this.f37269VOXoBRSAa = true;
                this.f37272LdHgwGPDjtfZsNJM = zzcbdVar;
                this.f37273jtfZsNJMlC.m28421xm();
                zzcfw zzcfwVar = this.f37274hKqkFVOX;
                zzcfwVar.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzegd
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f37275hKqkFVOX.m34744zyhKqkFVOX();
                    }
                }, zzcfr.f31540puWeUzyhK);
                zzegc.m34743EcrQTnpuWeUzy(this.f37277zyhKqkFVO, zzcfwVar, this.f37276lCixm);
                return zzcfwVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
