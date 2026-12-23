package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zat extends zaa {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f25930hKqkFVOX;

    public zat(zay zayVar, TaskCompletionSource taskCompletionSource) {
        this.f25930hKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    /* JADX INFO: renamed from: ჂR㵸SᖽA㟷ÑᔟaⲠêᑲãᅙæ㹠YみÐ㾎bᄃÓ㡪L㕄d㚖HけìⅤgᙵw㗯á㫻G㡰PてD */
    public final void mo28670RSAaYbLdHgwGPD(Status status, ModuleInstallResponse moduleInstallResponse) {
        TaskUtil.m28104RSAaYb(status, moduleInstallResponse, this.f25930hKqkFVOX);
    }
}
