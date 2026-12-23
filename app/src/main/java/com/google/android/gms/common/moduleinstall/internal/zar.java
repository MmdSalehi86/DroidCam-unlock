package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zar extends zaa {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f25928hKqkFVOX;

    public zar(zay zayVar, TaskCompletionSource taskCompletionSource) {
        this.f25928hKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    /* JADX INFO: renamed from: ᒎv㒥IἜóⴢÊⅅÜれÆᑙª㲥ºᓢE㧜cⴓr㲓îᮘQ */
    public final void mo28671vIEcrQ(Status status, ModuleAvailabilityResponse moduleAvailabilityResponse) {
        TaskUtil.m28104RSAaYb(status, moduleAvailabilityResponse, this.f25928hKqkFVOX);
    }
}
