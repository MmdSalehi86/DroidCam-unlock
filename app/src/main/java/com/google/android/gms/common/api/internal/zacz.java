package com.google.android.gms.common.api.internal;

import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zacz extends com.google.android.gms.internal.base.zau {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zada f25537EcrQTnpuWeUzy;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                RuntimeException runtimeException = (RuntimeException) message.obj;
                Log.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(runtimeException.getMessage())));
                throw runtimeException;
            }
            Log.e("TransformedResultImpl", "TransformationResultHandler received unknown message type: " + i);
            return;
        }
        PendingResult pendingResult = (PendingResult) message.obj;
        synchronized (this.f25537EcrQTnpuWeUzy.f25547oBRSAaY) {
            try {
                zada zadaVar = (zada) Preconditions.m28484qkFVOXoB(this.f25537EcrQTnpuWeUzy.f25539EcrQTnpuWeUzy);
                if (pendingResult == null) {
                    zadaVar.m28297YbLdHgwGPDjtfZsN(new Status(13, "Transform returned null"));
                } else if (pendingResult instanceof zacp) {
                    zadaVar.m28297YbLdHgwGPDjtfZsN(((zacp) pendingResult).m28275jtfZsNJMlC());
                } else {
                    zadaVar.m28294fZsNJMl(pendingResult);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
