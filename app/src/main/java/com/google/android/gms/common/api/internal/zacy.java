package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zacy implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zada f25535EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Result f25536hKqkFVOX;

    public zacy(zada zadaVar, Result result) {
        this.f25535EcrQTnpuWeUz = zadaVar;
        this.f25536hKqkFVOX = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GoogleApiClient googleApiClient;
        try {
            try {
                ThreadLocal threadLocal = BasePendingResult.f25261EcrQTnpuWeU;
                threadLocal.set(Boolean.TRUE);
                PendingResult pendingResultM27981EcrQTnpuWeUzy = ((ResultTransform) Preconditions.m28484qkFVOXoB(this.f25535EcrQTnpuWeUz.f25544zyhKqkFVOX)).m27981EcrQTnpuWeUzy(this.f25536hKqkFVOX);
                zada zadaVar = this.f25535EcrQTnpuWeUz;
                zadaVar.f25543puWeUzyhK.sendMessage(zadaVar.f25543puWeUzyhK.obtainMessage(0, pendingResultM27981EcrQTnpuWeUzy));
                threadLocal.set(Boolean.FALSE);
                zada zadaVar2 = this.f25535EcrQTnpuWeUz;
                zada.m28287RSAaYbLdHgwGP(this.f25536hKqkFVOX);
                googleApiClient = (GoogleApiClient) this.f25535EcrQTnpuWeUz.f25546qkFVOXoBRSAaY.get();
                if (googleApiClient == null) {
                    return;
                }
            } catch (RuntimeException e) {
                zada zadaVar3 = this.f25535EcrQTnpuWeUz;
                zadaVar3.f25543puWeUzyhK.sendMessage(zadaVar3.f25543puWeUzyhK.obtainMessage(1, e));
                BasePendingResult.f25261EcrQTnpuWeU.set(Boolean.FALSE);
                zada zadaVar4 = this.f25535EcrQTnpuWeUz;
                zada.m28287RSAaYbLdHgwGP(this.f25536hKqkFVOX);
                googleApiClient = (GoogleApiClient) this.f25535EcrQTnpuWeUz.f25546qkFVOXoBRSAaY.get();
                if (googleApiClient == null) {
                    return;
                }
            }
            googleApiClient.mo27957DjtfZs(this.f25535EcrQTnpuWeUz);
        } catch (Throwable th) {
            BasePendingResult.f25261EcrQTnpuWeU.set(Boolean.FALSE);
            zada zadaVar5 = this.f25535EcrQTnpuWeUz;
            zada.m28287RSAaYbLdHgwGP(this.f25536hKqkFVOX);
            GoogleApiClient googleApiClient2 = (GoogleApiClient) this.f25535EcrQTnpuWeUz.f25546qkFVOXoBRSAaY.get();
            if (googleApiClient2 != null) {
                googleApiClient2.mo27957DjtfZs(this.f25535EcrQTnpuWeUz);
            }
            throw th;
        }
    }
}
