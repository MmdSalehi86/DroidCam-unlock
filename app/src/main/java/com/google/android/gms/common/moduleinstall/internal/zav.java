package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zav extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f25935hKqkFVOX;

    public zav(zay zayVar, TaskCompletionSource taskCompletionSource) {
        this.f25935hKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    /* JADX INFO: renamed from: ᠵT㯅n㿌Ì㴊p㠌uᓉWᗚõᕛeᴠU㟎È㬚É㔿ÚᇒzᏑûឰyᨧÅᨀÃ㑹ÄᤙïᓽÝᘪhხô */
    public final void mo28057TnpuWeUzyh(Status status) {
        TaskUtil.m28104RSAaYb(status, Boolean.TRUE, this.f25935hKqkFVOX);
    }
}
