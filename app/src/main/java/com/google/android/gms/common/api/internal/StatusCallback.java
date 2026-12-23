package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public class StatusCallback extends IStatusCallback.Stub {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final BaseImplementation.ResultHolder f25333hKqkFVOX;

    public StatusCallback(BaseImplementation.ResultHolder resultHolder) {
        this.f25333hKqkFVOX = resultHolder;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    /* JADX INFO: renamed from: ᠵT㯅n㿌Ì㴊p㠌uᓉWᗚõᕛeᴠU㟎È㬚É㔿ÚᇒzᏑûឰyᨧÅᨀÃ㑹ÄᤙïᓽÝᘪhხô */
    public void mo28057TnpuWeUzyh(Status status) {
        this.f25333hKqkFVOX.mo28005zyhKqkFVOX(status);
    }
}
