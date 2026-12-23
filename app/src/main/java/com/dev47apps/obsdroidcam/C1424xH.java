package com.dev47apps.obsdroidcam;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.ixm;
import com.android.billingclient.api.puWeUzyhK;
import com.google.android.gms.internal.play_billing.zzbs;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzes;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.xH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1424xH extends BroadcastReceiver {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f20292EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ GH f20293ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f20294zyhKqkFVOX;

    public C1424xH(GH gh, boolean z) {
        Objects.requireNonNull(gh);
        this.f20293ixm = gh;
        this.f20292EcrQTnpuWeUzy = z;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzij zzijVar;
        int i;
        int i2;
        ixm ixmVarM43997puWeUzyhK;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    zzijVar = zzij.ALTERNATIVE_BILLING_ACTION;
                } else {
                    zzijVar = zzij.BROADCAST_ACTION_UNSPECIFIED;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                zzijVar = zzij.LOCAL_PURCHASES_UPDATED_ACTION;
            } else {
                zzijVar = zzij.BROADCAST_ACTION_UNSPECIFIED;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            zzijVar = zzij.PURCHASES_UPDATED_ACTION;
        } else {
            zzijVar = zzij.BROADCAST_ACTION_UNSPECIFIED;
        }
        zzij zzijVar2 = zzijVar;
        zzij zzijVar3 = zzij.LOCAL_PURCHASES_UPDATED_ACTION;
        if (zzijVar2.equals(zzijVar3) || zzijVar2.equals(zzij.ALTERNATIVE_BILLING_ACTION)) {
            i = 2;
            i2 = 2;
        } else {
            i2 = zzijVar2.equals(zzij.PURCHASES_UPDATED_ACTION) ? 32 : 1;
            i = 2;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            zzc.m43995qkFVOXoB("BillingBroadcastManager", "Bundle is null.");
            GH gh = this.f20293ixm;
            QF qf = gh.f16908ixm;
            zzic zzicVar = zzic.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            ixm ixmVar = puWeUzyhK.f16268puWeUzyhK;
            qf.mo18634YbLdHgwGPDjtfZsN(PF.m18429EcrQTnpuWeUzy(zzicVar, i2, ixmVar, null, zzijVar2));
            if (gh.f16906EcrQTnpuWeUzy != null) {
                gh.f16906EcrQTnpuWeUzy.mo19753zyhKqkFVOX(ixmVar, null);
            }
        } else {
            if (i2 == i) {
                int i3 = zzc.f46978zyhKqkFVOX;
                ixm.zyhKqkFVOX zyhkqkfvoxM16217RSAaYb = ixm.m16217RSAaYb();
                zyhkqkfvoxM16217RSAaYb.m16225RSAaYb(zzc.m43988EcrQTnpuWeUzy(intent.getExtras(), "BillingBroadcastManager"));
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    zzc.m43995qkFVOXoB("BillingBroadcastManager", "Unexpected null bundle received!");
                } else {
                    Object obj = extras2.get("SUB_RESPONSE_CODE");
                    if (obj == null) {
                        zzc.m43989DjtfZs("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                    } else {
                        if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                        } else {
                            zzc.m43995qkFVOXoB("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                        }
                        zyhkqkfvoxM16217RSAaYb.m16226ixm(iIntValue);
                        zyhkqkfvoxM16217RSAaYb.m16224EcrQTnpuWeUzy(zzc.m43993lCixm(intent.getExtras(), "BillingBroadcastManager"));
                        ixmVarM43997puWeUzyhK = zyhkqkfvoxM16217RSAaYb.m16227zyhKqkFVOX();
                    }
                }
                iIntValue = 0;
                zyhkqkfvoxM16217RSAaYb.m16226ixm(iIntValue);
                zyhkqkfvoxM16217RSAaYb.m16224EcrQTnpuWeUzy(zzc.m43993lCixm(intent.getExtras(), "BillingBroadcastManager"));
                ixmVarM43997puWeUzyhK = zyhkqkfvoxM16217RSAaYb.m16227zyhKqkFVOX();
            } else {
                ixmVarM43997puWeUzyhK = zzc.m43997puWeUzyhK(intent, "BillingBroadcastManager");
            }
            long j = extras.getLong("billingClientTransactionId", 0L);
            boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
            if (zzijVar2.equals(zzij.PURCHASES_UPDATED_ACTION) || zzijVar2.equals(zzijVar3)) {
                ixm ixmVar2 = ixmVarM43997puWeUzyhK;
                List listM43999YbLdHgwGPDjtfZsN = zzc.m43999YbLdHgwGPDjtfZsN(extras);
                if (ixmVar2.m16222ixm() == 0) {
                    this.f20293ixm.f16908ixm.mo18635jtfZsNJMlC(PF.m18430ixm(i2, zzijVar2), j, z);
                } else {
                    m21879RSAaYb(extras, ixmVar2, i2, zzijVar2, j, z);
                }
                this.f20293ixm.f16906EcrQTnpuWeUzy.mo19753zyhKqkFVOX(ixmVar2, listM43999YbLdHgwGPDjtfZsN);
                return;
            }
            if (zzijVar2.equals(zzij.ALTERNATIVE_BILLING_ACTION)) {
                if (ixmVarM43997puWeUzyhK.m16222ixm() != 0) {
                    ixm ixmVar3 = ixmVarM43997puWeUzyhK;
                    m21879RSAaYb(extras, ixmVar3, i2, zzijVar2, j, z);
                    this.f20293ixm.f16906EcrQTnpuWeUzy.mo19753zyhKqkFVOX(ixmVar3, zzbs.m43973OXoBRSAaYbL());
                    return;
                }
                GH gh2 = this.f20293ixm;
                GH.m17558zyhKqkFVOX(gh2);
                GH.m17559oBRSAaY(gh2);
                zzc.m43995qkFVOXoB("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                GH gh3 = this.f20293ixm;
                QF qf2 = gh3.f16908ixm;
                zzic zzicVar2 = zzic.MISSING_USER_CHOICE_BILLING_LISTENER;
                ixm ixmVar4 = puWeUzyhK.f16268puWeUzyhK;
                qf2.mo18633zyhKqkFVOX(PF.m18429EcrQTnpuWeUzy(zzicVar2, i2, ixmVar4, null, zzijVar2), j, z);
                gh3.f16906EcrQTnpuWeUzy.mo19753zyhKqkFVOX(ixmVar4, zzbs.m43973OXoBRSAaYbL());
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m21878EcrQTnpuWeUzy(Context context, IntentFilter intentFilter, String str) {
        C1424xH c1424xH;
        try {
            try {
                if (this.f20294zyhKqkFVOX) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    c1424xH = this;
                    context.registerReceiver(c1424xH, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.f20292EcrQTnpuWeUzy ? 4 : 2);
                } else {
                    c1424xH = this;
                    context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                c1424xH.f20294zyhKqkFVOX = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m21879RSAaYb(Bundle bundle, ixm ixmVar, int i, zzij zzijVar, long j, boolean z) {
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                this.f20293ixm.f16908ixm.mo18633zyhKqkFVOX(zzhv.m44466eUzyhK(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), zzes.m44185zyhKqkFVOX()), j, z);
            } else {
                this.f20293ixm.f16908ixm.mo18633zyhKqkFVOX(PF.m18429EcrQTnpuWeUzy(zzic.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i, ixmVar, null, zzijVar), j, z);
            }
        } catch (Throwable unused) {
            zzc.m43995qkFVOXoB("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m21880ixm(Context context) {
        if (!this.f20294zyhKqkFVOX) {
            zzc.m43995qkFVOXoB("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f20294zyhKqkFVOX = false;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m21881zyhKqkFVOX(Context context, IntentFilter intentFilter) {
        try {
            if (this.f20294zyhKqkFVOX) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f20292EcrQTnpuWeUzy ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f20294zyhKqkFVOX = true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
