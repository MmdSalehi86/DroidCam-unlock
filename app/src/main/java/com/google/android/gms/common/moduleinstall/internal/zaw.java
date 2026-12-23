package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zaw extends zaa {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f25936hKqkFVOX;

    public zaw(zay zayVar, TaskCompletionSource taskCompletionSource) {
        this.f25936hKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    /* JADX INFO: renamed from: 㲡í㹱üᝫÎ㨒ÔᴏýᝈR㣎SⰛA㬭Ñᕈaၮêᡋã㗈æሼY㺭ÐუbḉÓၺLጡdፇHᤃìបgဟw㷩áᰇGᨿP㫬DᲛjᐃÇᬒt㺼âᐸÛ㶪f */
    public final void mo28673xfc7664fc(Status status, ModuleInstallIntentResponse moduleInstallIntentResponse) {
        TaskUtil.m28104RSAaYb(status, moduleInstallIntentResponse, this.f25936hKqkFVOX);
    }
}
