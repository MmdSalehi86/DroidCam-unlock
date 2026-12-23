package com.dev47apps.obsdroidcam;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.billingclient.api.ixm;
import com.android.billingclient.api.puWeUzyhK;
import com.android.billingclient.api.zyhKqkFVOX;
import com.google.android.gms.internal.play_billing.zzal;
import com.google.android.gms.internal.play_billing.zzam;
import com.google.android.gms.internal.play_billing.zzbh;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzht;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzia;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzih;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjm;
import com.google.android.gms.internal.play_billing.zzjq;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzjt;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.oF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC1017oF implements ServiceConnection {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzbh f19720VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f19721RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzbh f19722EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zyhKqkFVOX f19723LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC1920RSAaYbLdHgwGPDjt f19724hKqkFVOX;

    public /* synthetic */ ServiceConnectionC1017oF(zyhKqkFVOX zyhkqkfvox, InterfaceC1920RSAaYbLdHgwGPDjt interfaceC1920RSAaYbLdHgwGPDjt, int i, AbstractC1242tF abstractC1242tF) {
        Objects.requireNonNull(zyhkqkfvox);
        this.f19723LdHgwGPDjtfZsNJM = zyhkqkfvox;
        this.f19722EcrQTnpuWeUz = zzbh.m43947ixm(zyhkqkfvox.f16292XoBRSAaYbLdHgw);
        this.f19720VOXoBRSAa = zzbh.m43947ixm(zyhkqkfvox.f16292XoBRSAaYbLdHgw);
        this.f19724hKqkFVOX = interfaceC1920RSAaYbLdHgwGPDjt;
        this.f19721RSAaY = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m21015EcrQTnpuWeUzy(ServiceConnectionC1017oF serviceConnectionC1017oF) {
        zyhKqkFVOX zyhkqkfvox = serviceConnectionC1017oF.f19723LdHgwGPDjtfZsNJM;
        zyhkqkfvox.m16287zyhKqkFVO(0);
        zzic zzicVar = zzic.EXECUTE_ASYNC_TIMEOUT;
        ixm ixmVar = puWeUzyhK.f16270YbLdHgwGPDjtfZsN;
        zyhkqkfvox.m16304jtfZsNJMlC(zzicVar, ixmVar, serviceConnectionC1017oF.f19721RSAaY);
        serviceConnectionC1017oF.m21020qkFVOXoBRSAaY(ixmVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ Object m21016zyhKqkFVOX(ServiceConnectionC1017oF serviceConnectionC1017oF) {
        Bundle bundle;
        zzam zzamVar;
        zzic zzicVar;
        zyhKqkFVOX zyhkqkfvox = serviceConnectionC1017oF.f19723LdHgwGPDjtfZsNJM;
        synchronized (zyhkqkfvox.f16305zyhKqkFVOX) {
            try {
                if (zyhkqkfvox.f16282EcrQTnpuWeUzy != 3) {
                    boolean z = zyhkqkfvox.f16282EcrQTnpuWeUzy == 1;
                    if (TextUtils.isEmpty(null)) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("accountName", null);
                        zzc.m43996ixm(bundle, zyhkqkfvox.f16302ixm, zyhkqkfvox.f16285RSAaYb, zyhkqkfvox.f16300Cixm.longValue());
                    }
                    zzic zzicVar2 = zzic.REASON_UNSPECIFIED;
                    synchronized (zyhkqkfvox.f16305zyhKqkFVOX) {
                        zzamVar = zyhkqkfvox.f16288lCixm;
                    }
                    if (zzamVar == null) {
                        zyhKqkFVOX zyhkqkfvox2 = serviceConnectionC1017oF.f19723LdHgwGPDjtfZsNJM;
                        zyhkqkfvox2.m16287zyhKqkFVO(0);
                        int i = serviceConnectionC1017oF.f19721RSAaY;
                        zzic zzicVar3 = zzic.SERVICE_RESET_TO_NULL;
                        ixm ixmVar = puWeUzyhK.f16254fZsNJMl;
                        zyhkqkfvox2.m16304jtfZsNJMlC(zzicVar3, ixmVar, i);
                        serviceConnectionC1017oF.m21020qkFVOXoBRSAaY(ixmVar);
                    } else {
                        zyhKqkFVOX zyhkqkfvox3 = serviceConnectionC1017oF.f19723LdHgwGPDjtfZsNJM;
                        String packageName = zyhkqkfvox3.f16312qkFVOXoBRSAaY.getPackageName();
                        int iMo43922uWeUzyhKqkFV = 3;
                        int i2 = 27;
                        while (true) {
                            if (i2 < 3) {
                                i2 = 0;
                                break;
                            }
                            try {
                                zzc.m43989DjtfZs("BillingClient", "trying subs apiVersion: " + i2);
                                iMo43922uWeUzyhKqkFV = bundle == null ? zzamVar.mo43922uWeUzyhKqkFV(i2, packageName, "subs") : zzamVar.mo43921AaYbLdHgwGP(i2, packageName, "subs", bundle);
                                if (iMo43922uWeUzyhKqkFV == 0) {
                                    zzc.m43989DjtfZs("BillingClient", "highestLevelSupportedForSubs: " + i2);
                                    break;
                                }
                                i2--;
                            } catch (Exception e) {
                                zzc.m44000zyhKq("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                if (e instanceof DeadObjectException) {
                                    zzicVar = zzic.f47360ZsNJMlCixm;
                                } else if (e instanceof RemoteException) {
                                    zzicVar = zzic.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
                                } else {
                                    zzicVar = e instanceof SecurityException ? zzic.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : zzic.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
                                }
                                String strM18431zyhKqkFVOX = zzicVar.equals(zzic.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? PF.m18431zyhKqkFVOX(e) : null;
                                serviceConnectionC1017oF.f19723LdHgwGPDjtfZsNJM.m16287zyhKqkFVO(0);
                                serviceConnectionC1017oF.m21019jtfZsNJMlC(zyhKqkFVOX.m16235LdHgwGPDj(e), zzicVar, strM18431zyhKqkFVOX, z);
                                serviceConnectionC1017oF.m21020qkFVOXoBRSAaY(zyhKqkFVOX.m16235LdHgwGPDj(e));
                            }
                        }
                        zyhkqkfvox3.f16283DjtfZs = i2 >= 5;
                        zyhkqkfvox3.f16306YbLdHgwGPDjtfZsN = i2 >= 3;
                        if (i2 < 3) {
                            zzicVar2 = zzic.SUBSCRIPTIONS_NOT_SUPPORTED;
                            zzc.m43989DjtfZs("BillingClient", "In-app billing API does not support subscription on this device.");
                        }
                        for (int i3 = 27; i3 >= 3; i3--) {
                            zzc.m43989DjtfZs("BillingClient", "trying inapp apiVersion: " + i3);
                            iMo43922uWeUzyhKqkFV = bundle == null ? zzamVar.mo43922uWeUzyhKqkFV(i3, packageName, "inapp") : zzamVar.mo43921AaYbLdHgwGP(i3, packageName, "inapp", bundle);
                            if (iMo43922uWeUzyhKqkFV == 0) {
                                zyhkqkfvox3.f16299qkFVOXoB = i3;
                                zzc.m43989DjtfZs("BillingClient", "mHighestLevelSupportedForInApp: " + zyhkqkfvox3.f16299qkFVOXoB);
                                break;
                            }
                        }
                        zyhKqkFVOX.m16233xb13f1487(zyhkqkfvox3, zyhkqkfvox3.f16299qkFVOXoB);
                        if (zyhkqkfvox3.f16299qkFVOXoB < 3) {
                            zzicVar2 = zzic.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                            zzc.m43995qkFVOXoB("BillingClient", "In-app billing API version 3 is not supported on this device.");
                        }
                        zyhKqkFVOX.m16254sNJMlCixm(zyhkqkfvox3, iMo43922uWeUzyhKqkFV);
                        if (iMo43922uWeUzyhKqkFV != 0) {
                            ixm ixmVar2 = puWeUzyhK.f16251EcrQTnpuWeUzy;
                            serviceConnectionC1017oF.m21019jtfZsNJMlC(ixmVar2, zzicVar2, null, z);
                            serviceConnectionC1017oF.m21020qkFVOXoBRSAaY(ixmVar2);
                        } else {
                            try {
                                Long lM21021oBRSAaY = serviceConnectionC1017oF.m21021oBRSAaY(z);
                                if (z) {
                                    zzhx zzhxVarM44476EcrQTnpuWeU = zzhz.m44476EcrQTnpuWeU();
                                    zzhxVarM44476EcrQTnpuWeU.m44471lCixm(6);
                                    zzjr zzjrVarM44565lCixm = zzjt.m44565lCixm();
                                    int i4 = serviceConnectionC1017oF.f19721RSAaY;
                                    zzjrVarM44565lCixm.m44564zyhKqkFVOX(i4 > 0);
                                    zzjrVarM44565lCixm.m44563OXoBRSAaYbL(i4);
                                    if (lM21021oBRSAaY != null) {
                                        zzjrVarM44565lCixm.m44562ixm(lM21021oBRSAaY.longValue());
                                    }
                                    zyhKqkFVOX zyhkqkfvox4 = serviceConnectionC1017oF.f19723LdHgwGPDjtfZsNJM;
                                    zzhxVarM44476EcrQTnpuWeU.m44472ixm(zzjrVarM44565lCixm);
                                    zyhkqkfvox4.m16299LdHgwGPDjtfZsNJM((zzhz) zzhxVarM44476EcrQTnpuWeU.m44219DjtfZs());
                                } else {
                                    zzjk zzjkVarM44557zyhKqkFVO = zzjm.m44557zyhKqkFVO();
                                    zzia zziaVarM44494ZsNJMlCixm = zzie.m44494ZsNJMlCixm();
                                    zziaVarM44494ZsNJMlCixm.m44485xm(0);
                                    zzjkVarM44557zyhKqkFVO.m44554zyhKqkFVOX(zziaVarM44494ZsNJMlCixm);
                                    if (lM21021oBRSAaY != null) {
                                        zzjkVarM44557zyhKqkFVO.m44553OXoBRSAaYbL(lM21021oBRSAaY.longValue());
                                    }
                                    serviceConnectionC1017oF.f19723LdHgwGPDjtfZsNJM.f16304puWeUzyhK.mo18627EcrQTnpuWeUzy((zzjm) zzjkVarM44557zyhKqkFVO.m44219DjtfZs());
                                }
                            } catch (Throwable th) {
                                zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
                            }
                            serviceConnectionC1017oF.m21020qkFVOXoBRSAaY(puWeUzyhK.f16256lCixm);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return null;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        zzc.m43995qkFVOXoB("BillingClient", "Billing service died.");
        try {
            zyhKqkFVOX zyhkqkfvox = this.f19723LdHgwGPDjtfZsNJM;
            if (zyhKqkFVOX.m16249x6428a58a(zyhkqkfvox)) {
                QF qf = zyhkqkfvox.f16304puWeUzyhK;
                zzht zzhtVarM44468Cixm = zzhv.m44468Cixm();
                zzhtVarM44468Cixm.m44459xm(6);
                zzia zziaVarM44494ZsNJMlCixm = zzie.m44494ZsNJMlCixm();
                zziaVarM44494ZsNJMlCixm.m44483lCixm(zzic.BINDING_DIED);
                zzhtVarM44468Cixm.m44460OXoBRSAaYbL(zziaVarM44494ZsNJMlCixm);
                zzjr zzjrVarM44565lCixm = zzjt.m44565lCixm();
                int i = this.f19721RSAaY;
                zzjrVarM44565lCixm.m44564zyhKqkFVOX(i > 0);
                zzjrVarM44565lCixm.m44563OXoBRSAaYbL(i);
                zzhtVarM44468Cixm.m44457lCixm(zzjrVarM44565lCixm);
                qf.mo18634YbLdHgwGPDjtfZsN((zzhv) zzhtVarM44468Cixm.m44219DjtfZs());
            } else {
                zyhkqkfvox.f16304puWeUzyhK.mo18630lCixm(zzih.m44496lCixm());
            }
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
        zyhKqkFVOX zyhkqkfvox2 = this.f19723LdHgwGPDjtfZsNJM;
        synchronized (zyhkqkfvox2.f16305zyhKqkFVOX) {
            if (zyhkqkfvox2.f16282EcrQTnpuWeUzy != 3 && zyhkqkfvox2.f16282EcrQTnpuWeUzy != 0) {
                zyhkqkfvox2.m16287zyhKqkFVO(0);
                zyhkqkfvox2.m16282EcrQTnpuWeU();
                try {
                    this.f19724hKqkFVOX.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    zzc.m44000zyhKq("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzc.m43989DjtfZs("BillingClient", "Billing service connected.");
        zyhKqkFVOX zyhkqkfvox = this.f19723LdHgwGPDjtfZsNJM;
        synchronized (zyhkqkfvox.f16305zyhKqkFVOX) {
            try {
                if (zyhkqkfvox.f16282EcrQTnpuWeUzy == 3) {
                    return;
                }
                zyhkqkfvox.f16288lCixm = zzal.m43924AaYbLdH(iBinder);
                if (zyhKqkFVOX.m16231DjtfZs(new Callable() { // from class: com.dev47apps.obsdroidcam.mF
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ServiceConnectionC1017oF.m21016zyhKqkFVOX(this.f19534zyhKqkFVOX);
                        return null;
                    }
                }, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.dev47apps.obsdroidcam.nF
                    @Override // java.lang.Runnable
                    public final void run() {
                        ServiceConnectionC1017oF.m21015EcrQTnpuWeUzy(this.f19613hKqkFVOX);
                    }
                }, zyhkqkfvox.m16296YbLdHgwG(), zyhkqkfvox.m16298YbLdHgwGPDjtfZsN()) == null) {
                    int i = this.f19721RSAaY;
                    ixm ixmVarM16292Cixm = zyhkqkfvox.m16292Cixm();
                    zyhkqkfvox.m16304jtfZsNJMlC(zzic.MISSING_RESULT_FROM_EXECUTE_ASYNC, ixmVarM16292Cixm, i);
                    m21020qkFVOXoBRSAaY(ixmVarM16292Cixm);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzc.m43995qkFVOXoB("BillingClient", "Billing service disconnected.");
        try {
            zyhKqkFVOX zyhkqkfvox = this.f19723LdHgwGPDjtfZsNJM;
            if (zyhKqkFVOX.m16249x6428a58a(zyhkqkfvox)) {
                QF qf = zyhkqkfvox.f16304puWeUzyhK;
                zzht zzhtVarM44468Cixm = zzhv.m44468Cixm();
                zzhtVarM44468Cixm.m44459xm(6);
                zzia zziaVarM44494ZsNJMlCixm = zzie.m44494ZsNJMlCixm();
                zziaVarM44494ZsNJMlCixm.m44483lCixm(zzic.SERVICE_DISCONNECTED);
                zzhtVarM44468Cixm.m44460OXoBRSAaYbL(zziaVarM44494ZsNJMlCixm);
                zzjr zzjrVarM44565lCixm = zzjt.m44565lCixm();
                int i = this.f19721RSAaY;
                zzjrVarM44565lCixm.m44564zyhKqkFVOX(i > 0);
                zzjrVarM44565lCixm.m44563OXoBRSAaYbL(i);
                zzhtVarM44468Cixm.m44457lCixm(zzjrVarM44565lCixm);
                qf.mo18634YbLdHgwGPDjtfZsN((zzhv) zzhtVarM44468Cixm.m44219DjtfZs());
            } else {
                zyhkqkfvox.f16304puWeUzyhK.mo18637oBRSAaY(zzjq.m44559lCixm());
            }
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
        zyhKqkFVOX zyhkqkfvox2 = this.f19723LdHgwGPDjtfZsNJM;
        synchronized (zyhkqkfvox2.f16305zyhKqkFVOX) {
            try {
                zzbh zzbhVar = this.f19720VOXoBRSAa;
                zzbhVar.m43948RSAaYb();
                zzbhVar.m43953oBRSAaY();
                if (zyhkqkfvox2.f16282EcrQTnpuWeUzy == 3) {
                    return;
                }
                zyhkqkfvox2.m16287zyhKqkFVO(0);
                try {
                    this.f19724hKqkFVOX.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    zzc.m44000zyhKq("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m21017RSAaYb() {
        return this.f19721RSAaY > 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m21018ixm() {
        synchronized (this.f19723LdHgwGPDjtfZsNJM.f16305zyhKqkFVOX) {
            zzbh zzbhVar = this.f19722EcrQTnpuWeUz;
            zzbhVar.m43948RSAaYb();
            zzbhVar.m43953oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m21019jtfZsNJMlC(ixm ixmVar, zzic zzicVar, String str, boolean z) {
        try {
            zzia zziaVarM44494ZsNJMlCixm = zzie.m44494ZsNJMlCixm();
            zziaVarM44494ZsNJMlCixm.m44485xm(ixmVar.m16222ixm());
            zziaVarM44494ZsNJMlCixm.m44486OXoBRSAaYbL(ixmVar.m16223zyhKqkFVOX());
            zziaVarM44494ZsNJMlCixm.m44483lCixm(zzicVar);
            if (str != null) {
                zziaVarM44494ZsNJMlCixm.m44487zyhKqkFVOX(str);
            }
            Long lM21021oBRSAaY = m21021oBRSAaY(z);
            if (!z) {
                zzjk zzjkVarM44557zyhKqkFVO = zzjm.m44557zyhKqkFVO();
                zzjkVarM44557zyhKqkFVO.m44554zyhKqkFVOX(zziaVarM44494ZsNJMlCixm);
                if (lM21021oBRSAaY != null) {
                    zzjkVarM44557zyhKqkFVO.m44553OXoBRSAaYbL(lM21021oBRSAaY.longValue());
                }
                this.f19723LdHgwGPDjtfZsNJM.f16304puWeUzyhK.mo18627EcrQTnpuWeUzy((zzjm) zzjkVarM44557zyhKqkFVO.m44219DjtfZs());
                return;
            }
            zzjr zzjrVarM44565lCixm = zzjt.m44565lCixm();
            int i = this.f19721RSAaY;
            zzjrVarM44565lCixm.m44564zyhKqkFVOX(i > 0);
            zzjrVarM44565lCixm.m44563OXoBRSAaYbL(i);
            if (lM21021oBRSAaY != null) {
                zzjrVarM44565lCixm.m44562ixm(lM21021oBRSAaY.longValue());
            }
            zyhKqkFVOX zyhkqkfvox = this.f19723LdHgwGPDjtfZsNJM;
            zzht zzhtVarM44468Cixm = zzhv.m44468Cixm();
            zzhtVarM44468Cixm.m44460OXoBRSAaYbL(zziaVarM44494ZsNJMlCixm);
            zzhtVarM44468Cixm.m44459xm(6);
            zzhtVarM44468Cixm.m44457lCixm(zzjrVarM44565lCixm);
            zyhkqkfvox.m16283VOXoBRSAa((zzhv) zzhtVarM44468Cixm.m44219DjtfZs());
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m21020qkFVOXoBRSAaY(ixm ixmVar) {
        zyhKqkFVOX zyhkqkfvox = this.f19723LdHgwGPDjtfZsNJM;
        synchronized (zyhkqkfvox.f16305zyhKqkFVOX) {
            try {
                if (zyhkqkfvox.f16282EcrQTnpuWeUzy == 3) {
                    return;
                }
                try {
                    this.f19724hKqkFVOX.onBillingSetupFinished(ixmVar);
                } catch (Throwable th) {
                    zzc.m44000zyhKq("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Long m21021oBRSAaY(boolean z) {
        try {
            if (z) {
                synchronized (this.f19723LdHgwGPDjtfZsNJM.f16305zyhKqkFVOX) {
                    try {
                        zzbh zzbhVar = this.f19722EcrQTnpuWeUz;
                        if (!zzbhVar.m43952qkFVOXoBRSAaY()) {
                            return null;
                        }
                        zzbhVar.m43951jtfZsNJMlC();
                        return Long.valueOf(zzbhVar.m43950zyhKqkFVOX(TimeUnit.MILLISECONDS));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            synchronized (this.f19723LdHgwGPDjtfZsNJM.f16305zyhKqkFVOX) {
                try {
                    zzbh zzbhVar2 = this.f19720VOXoBRSAa;
                    if (!zzbhVar2.m43952qkFVOXoBRSAaY()) {
                        return null;
                    }
                    zzbhVar2.m43951jtfZsNJMlC();
                    return Long.valueOf(zzbhVar2.m43950zyhKqkFVOX(TimeUnit.MILLISECONDS));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            zzc.m44000zyhKq("BillingClient", "Exception getting connection establishment duration.", th3);
        }
        zzc.m44000zyhKq("BillingClient", "Exception getting connection establishment duration.", th3);
        return null;
    }
}
