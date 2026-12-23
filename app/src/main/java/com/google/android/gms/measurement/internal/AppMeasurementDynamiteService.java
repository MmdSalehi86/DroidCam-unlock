package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppMeasurementDynamiteService extends com.google.android.gms.internal.measurement.zzcq {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzib f47637hKqkFVOX = null;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f47636EcrQTnpuWeUz = new ArrayMap();

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45148YbLdHgw().m44827lCixm(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45225xb13f1487(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void clearMeasurementEnabled(long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45275jtfZsNJMl(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45148YbLdHgw().m44825fZsNJMl(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void generateEventId(com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        long jM45655oBRSAaYb = this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45655oBRSAaYb();
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45606(zzcuVar, jM45655oBRSAaYb);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getAppInstanceId(com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzi(this, zzcuVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getCachedAppInstanceId(com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        m44642AaYbLdH(zzcuVar, this.f47637hKqkFVOX.m45136RSAaY().m45270jtfZsNJMlC());
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getConditionalUserProperties(String str, String str2, com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzm(this, zzcuVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getCurrentScreenClass(com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        m44642AaYbLdH(zzcuVar, this.f47637hKqkFVOX.m45136RSAaY().m45230zyhKq());
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getCurrentScreenName(com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        m44642AaYbLdH(zzcuVar, this.f47637hKqkFVOX.m45136RSAaY().m45250sNJMlCixm());
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getGmpAppId(com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        String strM45287zyhKqkFVOX;
        m44641EcrQTnpuWeUzy();
        zzli zzliVarM45136RSAaY = this.f47637hKqkFVOX.m45136RSAaY();
        try {
            strM45287zyhKqkFVOX = zzls.m45287zyhKqkFVOX(zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45158oBRSAaY(), "google_app_id", zzliVarM45136RSAaY.f48345zyhKqkFVOX.m45134EcrQTnpuWeU());
        } catch (IllegalStateException e) {
            zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("getGoogleAppId failed with exception", e);
            strM45287zyhKqkFVOX = null;
        }
        m44642AaYbLdH(zzcuVar, strM45287zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getMaxUserProperties(String str, com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45245OXoBRSAa(str);
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45629Cixm(zzcuVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getSessionId(com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzli zzliVarM45136RSAaY = this.f47637hKqkFVOX.m45136RSAaY();
        zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzkl(zzliVarM45136RSAaY, zzcuVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getTestFlag(com.google.android.gms.internal.measurement.zzcu zzcuVar, int i) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        if (i == 0) {
            this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45601vIEcrQTnpuWeU(zzcuVar, this.f47637hKqkFVOX.m45136RSAaY().m45237kFVOXoBRSAaY());
            return;
        }
        if (i == 1) {
            this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45606(zzcuVar, this.f47637hKqkFVOX.m45136RSAaY().m45266JMlC().longValue());
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45629Cixm(zzcuVar, this.f47637hKqkFVOX.m45136RSAaY().m45222EcrQTnpuW().intValue());
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45622SAaYbLdH(zzcuVar, this.f47637hKqkFVOX.m45136RSAaY().m45217RSAaYbLdHg().booleanValue());
                return;
            }
        }
        zzpo zzpoVarM45152LdHgwGPDjtfZsNJM = this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM();
        double dDoubleValue = this.f47637hKqkFVOX.m45136RSAaY().m45219hKqkFVOXoB().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            zzpoVarM45152LdHgwGPDjtfZsNJM.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Error returning double value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void getUserProperties(String str, String str2, boolean z, com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzk(this, zzcuVar, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void initForTests(Map map) throws RemoteException {
        m44641EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void initialize(IObjectWrapper iObjectWrapper, com.google.android.gms.internal.measurement.zzdd zzddVar, long j) throws RemoteException {
        zzib zzibVar = this.f47637hKqkFVOX;
        if (zzibVar == null) {
            this.f47637hKqkFVOX = zzib.m45120xb13f1487((Context) Preconditions.m28484qkFVOXoB((Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper)), zzddVar, Long.valueOf(j));
        } else {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void isDataCollectionEnabled(com.google.android.gms.internal.measurement.zzcu zzcuVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzn(this, zzcuVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45267zyhKqkFVOX(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void logEventAndBundle(String str, String str2, Bundle bundle, com.google.android.gms.internal.measurement.zzcu zzcuVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f47637hKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzj(this, zzcuVar, new zzbg(str2, new zzbe(bundle), "app", j), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void logHealthData(int i, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.mo45150zyhKqkFVOX().m44931hKqkFVOX(i, true, false, str, iObjectWrapper == null ? null : ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), iObjectWrapper2 == null ? null : ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper2), iObjectWrapper3 != null ? ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a((Activity) Preconditions.m28484qkFVOXoB((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper))), bundle, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf zzdfVar, Bundle bundle, long j) {
        m44641EcrQTnpuWeUzy();
        zzkx zzkxVar = this.f47637hKqkFVOX.m45136RSAaY().f48495ixm;
        if (zzkxVar != null) {
            this.f47637hKqkFVOX.m45136RSAaY().m45227Cixm();
            zzkxVar.mo45215oBRSAaY(zzdfVar, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a((Activity) Preconditions.m28484qkFVOXoB((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf zzdfVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzkx zzkxVar = this.f47637hKqkFVOX.m45136RSAaY().f48495ixm;
        if (zzkxVar != null) {
            this.f47637hKqkFVOX.m45136RSAaY().m45227Cixm();
            zzkxVar.mo45211EcrQTnpuWeUzy(zzdfVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityPaused(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a((Activity) Preconditions.m28484qkFVOXoB((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf zzdfVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzkx zzkxVar = this.f47637hKqkFVOX.m45136RSAaY().f48495ixm;
        if (zzkxVar != null) {
            this.f47637hKqkFVOX.m45136RSAaY().m45227Cixm();
            zzkxVar.mo45214zyhKqkFVOX(zzdfVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityResumed(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a((Activity) Preconditions.m28484qkFVOXoB((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf zzdfVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzkx zzkxVar = this.f47637hKqkFVOX.m45136RSAaY().f48495ixm;
        if (zzkxVar != null) {
            this.f47637hKqkFVOX.m45136RSAaY().m45227Cixm();
            zzkxVar.mo45212RSAaYb(zzdfVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, com.google.android.gms.internal.measurement.zzcu zzcuVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a((Activity) Preconditions.m28484qkFVOXoB((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper))), zzcuVar, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityStarted(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a((Activity) Preconditions.m28484qkFVOXoB((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf zzdfVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        if (this.f47637hKqkFVOX.m45136RSAaY().f48495ixm != null) {
            this.f47637hKqkFVOX.m45136RSAaY().m45227Cixm();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityStopped(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a((Activity) Preconditions.m28484qkFVOXoB((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf zzdfVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        if (this.f47637hKqkFVOX.m45136RSAaY().f48495ixm != null) {
            this.f47637hKqkFVOX.m45136RSAaY().m45227Cixm();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void performAction(Bundle bundle, com.google.android.gms.internal.measurement.zzcu zzcuVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzcuVar.mo42354TnpuWeUzyhK(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.zzda zzdaVar) throws RemoteException {
        zzjp zzqVar;
        m44641EcrQTnpuWeUzy();
        Map map = this.f47636EcrQTnpuWeUz;
        synchronized (map) {
            try {
                zzqVar = (zzjp) map.get(Integer.valueOf(zzdaVar.mo42357RSAaYb()));
                if (zzqVar == null) {
                    zzqVar = new zzq(this, zzdaVar);
                    map.put(Integer.valueOf(zzdaVar.mo42357RSAaYb()), zzqVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f47637hKqkFVOX.m45136RSAaY().m45235XoBRSAaYbLdHgw(zzqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void resetAnalyticsData(long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45241ZsNJMlCixm(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void retrieveAndUploadBatches(final com.google.android.gms.internal.measurement.zzcx zzcxVar) {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45252xm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzo
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    zzcxVar.mo42356ixm();
                } catch (RemoteException e) {
                    ((zzib) Preconditions.m28484qkFVOXoB(this.f48713hKqkFVOX.f47637hKqkFVOX)).mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Failed to call IDynamiteUploadBatchesCallback", e);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        if (bundle == null) {
            this.f47637hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Conditional user property must not be null");
        } else {
            this.f47637hKqkFVOX.m45136RSAaY().m45228OXoBRS(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setConsent(Bundle bundle, long j) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45224x30d4d93a(bundle, -20, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf.m42359x30d4d93a((Activity) Preconditions.m28484qkFVOXoB((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper))), str, str2, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf zzdfVar, String str, String str2, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45145Cixm().m45298ixm(zzdfVar, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzli zzliVarM45136RSAaY = this.f47637hKqkFVOX.m45136RSAaY();
        zzliVarM45136RSAaY.m44865fZsNJMl();
        zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzjx(zzliVarM45136RSAaY, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setDefaultEventParameters(Bundle bundle) {
        m44641EcrQTnpuWeUzy();
        final zzli zzliVarM45136RSAaY = this.f47637hKqkFVOX.m45136RSAaY();
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzle
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzliVarM45136RSAaY.m45269Cixm(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setEventInterceptor(com.google.android.gms.internal.measurement.zzda zzdaVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzp zzpVar = new zzp(this, zzdaVar);
        if (this.f47637hKqkFVOX.mo45126EcrQTnpuWeUzy().m45102EcrQTnpuWeU()) {
            this.f47637hKqkFVOX.m45136RSAaY().m45251Cixm(zzpVar);
        } else {
            this.f47637hKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzl(this, zzpVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.zzdc zzdcVar) throws RemoteException {
        m44641EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45275jtfZsNJMl(Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setMinimumSessionDuration(long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzli zzliVarM45136RSAaY = this.f47637hKqkFVOX.m45136RSAaY();
        zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzjz(zzliVarM45136RSAaY, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setSgtmDebugInfo(Intent intent) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzli zzliVarM45136RSAaY = this.f47637hKqkFVOX.m45136RSAaY();
        Uri data = intent.getData();
        if (data == null) {
            zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44920lCixm().m44911zyhKqkFVOX("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            zzib zzibVar = zzliVarM45136RSAaY.f48345zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44920lCixm().m44911zyhKqkFVOX("[sgtm] Preview Mode was not enabled.");
            zzibVar.m45141sNJMlCixm().m44685sNJMlCixm(null);
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            zzib zzibVar2 = zzliVarM45136RSAaY.f48345zyhKqkFVOX;
            zzibVar2.mo45150zyhKqkFVOX().m44920lCixm().m44908EcrQTnpuWeUzy("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            zzibVar2.m45141sNJMlCixm().m44685sNJMlCixm(queryParameter2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45136RSAaY().m45254EcrQTnpuWeUz(str, str2, ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.zzda zzdaVar) throws RemoteException {
        zzjp zzqVar;
        m44641EcrQTnpuWeUzy();
        Map map = this.f47636EcrQTnpuWeUz;
        synchronized (map) {
            zzqVar = (zzjp) map.remove(Integer.valueOf(zzdaVar.mo42357RSAaYb()));
        }
        if (zzqVar == null) {
            zzqVar = new zzq(this, zzdaVar);
        }
        this.f47637hKqkFVOX.m45136RSAaY().m45239eUzyhK(zzqVar);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m44641EcrQTnpuWeUzy() {
        if (this.f47637hKqkFVOX == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m44642AaYbLdH(com.google.android.gms.internal.measurement.zzcu zzcuVar, String str) {
        m44641EcrQTnpuWeUzy();
        this.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45601vIEcrQTnpuWeU(zzcuVar, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.zzdf zzdfVar, com.google.android.gms.internal.measurement.zzcu zzcuVar, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        zzkx zzkxVar = this.f47637hKqkFVOX.m45136RSAaY().f48495ixm;
        Bundle bundle = new Bundle();
        if (zzkxVar != null) {
            this.f47637hKqkFVOX.m45136RSAaY().m45227Cixm();
            zzkxVar.mo45213ixm(zzdfVar, bundle);
        }
        try {
            zzcuVar.mo42354TnpuWeUzyhK(bundle);
        } catch (RemoteException e) {
            this.f47637hKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy(NIUmUeJA.kbm, e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public void setUserId(final String str, long j) throws RemoteException {
        m44641EcrQTnpuWeUzy();
        final zzli zzliVarM45136RSAaY = this.f47637hKqkFVOX.m45136RSAaY();
        if (str != null && TextUtils.isEmpty(str)) {
            zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX(pMSxj.IrxQCtnyVsKM);
        } else {
            zzliVarM45136RSAaY.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzlf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzib zzibVar = zzliVarM45136RSAaY.f48345zyhKqkFVOX;
                    if (zzibVar.m45142OXoBRSAa().m44881AaYbLdHgwGPDjtfZ(str)) {
                        zzibVar.m45142OXoBRSAa().m44875EcrQTnpuWeU();
                    }
                }
            });
            zzliVarM45136RSAaY.m45254EcrQTnpuWeUz(null, "_id", str, true, j);
        }
    }
}
