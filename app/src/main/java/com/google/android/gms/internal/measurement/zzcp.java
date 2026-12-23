package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcp extends zzbl implements zzcr {
    public zzcp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(23, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeString(str2);
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        m42314DjtfZsNJ(9, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(24, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void generateEventId(zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(22, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getAppInstanceId(zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(20, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getCachedAppInstanceId(zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(19, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getConditionalUserProperties(String str, String str2, zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeString(str2);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(10, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getCurrentScreenClass(zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(17, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getCurrentScreenName(zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(16, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getGmpAppId(zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(21, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getMaxUserProperties(String str, zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(6, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getSessionId(zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(46, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getTestFlag(zzcu zzcuVar, int i) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        parcelM42313AaYbLdH.writeInt(i);
        m42314DjtfZsNJ(38, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void getUserProperties(String str, String str2, boolean z, zzcu zzcuVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeString(str2);
        ClassLoader classLoader = zzbn.f46227zyhKqkFVOX;
        parcelM42313AaYbLdH.writeInt(z ? 1 : 0);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        m42314DjtfZsNJ(5, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void initialize(IObjectWrapper iObjectWrapper, zzdd zzddVar, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, iObjectWrapper);
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzddVar);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(1, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeString(str2);
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        parcelM42313AaYbLdH.writeInt(z ? 1 : 0);
        parcelM42313AaYbLdH.writeInt(z2 ? 1 : 0);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(2, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void logHealthData(int i, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeInt(5);
        parcelM42313AaYbLdH.writeString(str);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, iObjectWrapper);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, iObjectWrapper2);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, iObjectWrapper3);
        m42314DjtfZsNJ(33, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityCreatedByScionActivityInfo(zzdf zzdfVar, Bundle bundle, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzdfVar);
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(53, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityDestroyedByScionActivityInfo(zzdf zzdfVar, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzdfVar);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(54, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityPausedByScionActivityInfo(zzdf zzdfVar, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzdfVar);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(55, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityResumedByScionActivityInfo(zzdf zzdfVar, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzdfVar);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(56, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivitySaveInstanceStateByScionActivityInfo(zzdf zzdfVar, zzcu zzcuVar, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzdfVar);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(57, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityStartedByScionActivityInfo(zzdf zzdfVar, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzdfVar);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(51, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void onActivityStoppedByScionActivityInfo(zzdf zzdfVar, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzdfVar);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(52, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void performAction(Bundle bundle, zzcu zzcuVar, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcuVar);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(32, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void registerOnMeasurementEventListener(zzda zzdaVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzdaVar);
        m42314DjtfZsNJ(35, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void resetAnalyticsData(long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(12, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void retrieveAndUploadBatches(zzcx zzcxVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzcxVar);
        m42314DjtfZsNJ(58, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(8, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setConsentThirdParty(Bundle bundle, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(45, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setCurrentScreenByScionActivityInfo(zzdf zzdfVar, String str, String str2, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, zzdfVar);
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeString(str2);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(50, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        ClassLoader classLoader = zzbn.f46227zyhKqkFVOX;
        parcelM42313AaYbLdH.writeInt(z ? 1 : 0);
        m42314DjtfZsNJ(39, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setDefaultEventParameters(Bundle bundle) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, bundle);
        m42314DjtfZsNJ(42, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setEventInterceptor(zzda zzdaVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzdaVar);
        m42314DjtfZsNJ(34, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setMeasurementEnabled(boolean z, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        ClassLoader classLoader = zzbn.f46227zyhKqkFVOX;
        parcelM42313AaYbLdH.writeInt(z ? 1 : 0);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(11, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setSessionTimeoutDuration(long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(14, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setSgtmDebugInfo(Intent intent) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42319ixm(parcelM42313AaYbLdH, intent);
        m42314DjtfZsNJ(48, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setUserId(String str, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(7, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z, long j) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        parcelM42313AaYbLdH.writeString(str);
        parcelM42313AaYbLdH.writeString(str2);
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, iObjectWrapper);
        parcelM42313AaYbLdH.writeInt(z ? 1 : 0);
        parcelM42313AaYbLdH.writeLong(j);
        m42314DjtfZsNJ(4, parcelM42313AaYbLdH);
    }

    @Override // com.google.android.gms.internal.measurement.zzcr
    public final void unregisterOnMeasurementEventListener(zzda zzdaVar) {
        Parcel parcelM42313AaYbLdH = m42313AaYbLdH();
        zzbn.m42318RSAaYb(parcelM42313AaYbLdH, zzdaVar);
        m42314DjtfZsNJ(36, parcelM42313AaYbLdH);
    }
}
