package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zao implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zap f25573EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zam f25574hKqkFVOX;

    public zao(zap zapVar, zam zamVar) {
        this.f25573EcrQTnpuWeUz = zapVar;
        this.f25574hKqkFVOX = zamVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f25573EcrQTnpuWeUz.f25578hKqkFVOX) {
            ConnectionResult connectionResultM28308EcrQTnpuWeUzy = this.f25574hKqkFVOX.m28308EcrQTnpuWeUzy();
            if (connectionResultM28308EcrQTnpuWeUzy.m27823qkFVOXoB()) {
                zap zapVar = this.f25573EcrQTnpuWeUz;
                zapVar.mLifecycleFragment.startActivityForResult(GoogleApiActivity.m27954zyhKqkFVOX(zapVar.getActivity(), (PendingIntent) Preconditions.m28484qkFVOXoB(connectionResultM28308EcrQTnpuWeUzy.m27822xm()), this.f25574hKqkFVOX.m28309zyhKqkFVOX(), false), 1);
                return;
            }
            zap zapVar2 = this.f25573EcrQTnpuWeUz;
            if (zapVar2.f25576RSAaY.mo27831RSAaYb(zapVar2.getActivity(), connectionResultM28308EcrQTnpuWeUzy.m27821AaYbLdH(), null) != null) {
                zap zapVar3 = this.f25573EcrQTnpuWeUz;
                zapVar3.f25576RSAaY.m27842EcrQTnpuWeUz(zapVar3.getActivity(), zapVar3.mLifecycleFragment, connectionResultM28308EcrQTnpuWeUzy.m27821AaYbLdH(), 2, this.f25573EcrQTnpuWeUz);
                return;
            }
            if (connectionResultM28308EcrQTnpuWeUzy.m27821AaYbLdH() != 18) {
                this.f25573EcrQTnpuWeUz.m28315zyhKqkFVOX(connectionResultM28308EcrQTnpuWeUzy, this.f25574hKqkFVOX.m28309zyhKqkFVOX());
                return;
            }
            zap zapVar4 = this.f25573EcrQTnpuWeUz;
            Dialog dialogM27836lCixm = zapVar4.f25576RSAaY.m27836lCixm(zapVar4.getActivity(), zapVar4);
            zap zapVar5 = this.f25573EcrQTnpuWeUz;
            zapVar5.f25576RSAaY.m27844xm(zapVar5.getActivity().getApplicationContext(), new zan(this, dialogM27836lCixm));
        }
    }
}
