package com.google.android.gms.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zzi extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f47608hKqkFVOX;

    public zzi(ActivityRecognitionClient activityRecognitionClient, TaskCompletionSource taskCompletionSource) {
        this.f47608hKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    /* JADX INFO: renamed from: ᠵT㯅n㿌Ì㴊p㠌uᓉWᗚõᕛeᴠU㟎È㬚É㔿ÚᇒzᏑûឰyᨧÅᨀÃ㑹ÄᤙïᓽÝᘪhხô */
    public final void mo28057TnpuWeUzyh(Status status) {
        TaskUtil.m28106zyhKqkFVOX(status, this.f47608hKqkFVOX);
    }
}
