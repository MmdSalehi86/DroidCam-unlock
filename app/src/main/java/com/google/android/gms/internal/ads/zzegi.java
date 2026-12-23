package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
public final class zzegi extends zzegc {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f37281lCixm = 1;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public String f37282zyhKqkFVO;

    public zzegi(Context context) {
        this.f37273jtfZsNJMlC = new zzcaf(context, com.google.android.gms.ads.internal.zzt.m27401sNJMlCixm().m27161zyhKqkFVOX(), this, this);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        synchronized (this.f37271EcrQTnpuWeUz) {
            try {
                if (!this.f37270RSAaY) {
                    this.f37270RSAaY = true;
                    try {
                        int i = this.f37281lCixm;
                        if (i == 2) {
                            this.f37273jtfZsNJMlC.m32041AaYbLdH().mo32046wGPDjtfZsNJMl(this.f37272LdHgwGPDjtfZsNJM, ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29713oBRSAaYbLdHgw)).booleanValue() ? new zzegb(this.f37274hKqkFVOX, this.f37272LdHgwGPDjtfZsNJM) : new zzega(this));
                        } else if (i == 3) {
                            this.f37273jtfZsNJMlC.m32041AaYbLdH().mo32047VOXoBRSAa(this.f37282zyhKqkFVO, ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29713oBRSAaYbLdHgw)).booleanValue() ? new zzegb(this.f37274hKqkFVOX, this.f37272LdHgwGPDjtfZsNJM) : new zzega(this));
                        } else {
                            this.f37274hKqkFVOX.m32325ixm(new zzegr(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.f37274hKqkFVOX.m32325ixm(new zzegr(1));
                    } catch (Throwable th) {
                        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "RemoteUrlAndCacheKeyClientTask.onConnected");
                        this.f37274hKqkFVOX.m32325ixm(new zzegr(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34748RSAaYb(String str) {
        synchronized (this.f37271EcrQTnpuWeUz) {
            try {
                int i = this.f37281lCixm;
                if (i != 1 && i != 3) {
                    return zzhbw.m37805ixm(new zzegr(2));
                }
                if (this.f37269VOXoBRSAa) {
                    return this.f37274hKqkFVOX;
                }
                this.f37281lCixm = 3;
                this.f37269VOXoBRSAa = true;
                this.f37282zyhKqkFVO = str;
                this.f37273jtfZsNJMlC.m28421xm();
                zzcfw zzcfwVar = this.f37274hKqkFVOX;
                zzcfwVar.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzegg
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f37279hKqkFVOX.m34744zyhKqkFVOX();
                    }
                }, zzcfr.f31540puWeUzyhK);
                return zzcfwVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34749ixm(zzcbd zzcbdVar) {
        synchronized (this.f37271EcrQTnpuWeUz) {
            try {
                int i = this.f37281lCixm;
                if (i != 1 && i != 2) {
                    return zzhbw.m37805ixm(new zzegr(2));
                }
                if (this.f37269VOXoBRSAa) {
                    return this.f37274hKqkFVOX;
                }
                this.f37281lCixm = 2;
                this.f37269VOXoBRSAa = true;
                this.f37272LdHgwGPDjtfZsNJM = zzcbdVar;
                this.f37273jtfZsNJMlC.m28421xm();
                zzcfw zzcfwVar = this.f37274hKqkFVOX;
                zzcfwVar.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzegh
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f37280hKqkFVOX.m34744zyhKqkFVOX();
                    }
                }, zzcfr.f31540puWeUzyhK);
                return zzcfwVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzegc, com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Cannot connect to remote service, fallback to local instance.");
        this.f37274hKqkFVOX.m32325ixm(new zzegr(1));
    }
}
