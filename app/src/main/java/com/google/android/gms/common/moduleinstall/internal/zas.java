package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zas extends zaa {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f25929hKqkFVOX;

    public zas(zay zayVar, TaskCompletionSource taskCompletionSource) {
        this.f25929hKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    /* JADX INFO: renamed from: 㩮þᣖù㥖òⱺÿ㵎C㫑µჰñ㳲åᣓiቊx㓁m㫓Ë */
    public final void mo28672Cixm(Status status) {
        TaskUtil.m28104RSAaYb(status, null, this.f25929hKqkFVOX);
    }
}
