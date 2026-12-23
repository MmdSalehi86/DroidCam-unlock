package com.dev47apps.obsdroidcam;

import com.android.billingclient.api.ixm;
import com.android.billingclient.api.puWeUzyhK;
import com.android.billingclient.api.zyhKqkFVOX;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzp;
import java.util.Objects;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.lF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0882lF implements InterfaceC1920RSAaYbLdHgwGPDjt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zyhKqkFVOX f19449EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzp f19450zyhKqkFVOX;

    public C0882lF(zyhKqkFVOX zyhkqkfvox, zzp zzpVar) {
        this.f19450zyhKqkFVOX = zzpVar;
        Objects.requireNonNull(zyhkqkfvox);
        this.f19449EcrQTnpuWeUzy = zyhkqkfvox;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt
    public final void onBillingServiceDisconnected() {
        zzc.m43989DjtfZs("BillingClient", "Reconnection attempt failed.");
        try {
            this.f19450zyhKqkFVOX.m44578EcrQTnpuWeUzy(puWeUzyhK.f16254fZsNJMl);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Exception setting completer.", th);
        }
        zyhKqkFVOX zyhkqkfvox = this.f19449EcrQTnpuWeUzy;
        if (zyhkqkfvox.f16295ZsNJMlCixm != null) {
            zyhkqkfvox.m16291YbLdHgwGPDjtfZsN(new Runnable() { // from class: com.dev47apps.obsdroidcam.jF
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f19279hKqkFVOX.f19449EcrQTnpuWeUzy.f16295ZsNJMlCixm.onBillingServiceDisconnected();
                    } catch (Throwable th2) {
                        zzc.m44000zyhKq("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            });
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt
    public final void onBillingSetupFinished(final ixm ixmVar) {
        zzc.m43989DjtfZs("BillingClient", "Reconnection finished with result: " + ixmVar.m16222ixm());
        try {
            this.f19450zyhKqkFVOX.m44578EcrQTnpuWeUzy(ixmVar);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Exception setting completer.", th);
        }
        zyhKqkFVOX zyhkqkfvox = this.f19449EcrQTnpuWeUzy;
        if (zyhkqkfvox.f16295ZsNJMlCixm != null) {
            zyhkqkfvox.m16291YbLdHgwGPDjtfZsN(new Runnable() { // from class: com.dev47apps.obsdroidcam.kF
                @Override // java.lang.Runnable
                public final void run() {
                    C0882lF c0882lF = this.f19342hKqkFVOX;
                    try {
                        c0882lF.f19449EcrQTnpuWeUzy.f16295ZsNJMlCixm.onBillingSetupFinished(ixmVar);
                    } catch (Throwable th2) {
                        zzc.m44000zyhKq("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            });
        }
    }
}
