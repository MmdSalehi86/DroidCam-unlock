package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
final class zzazn implements Runnable {
    private zzazn() {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzazo.f28685EcrQTnpuWeUzy = MessageDigest.getInstance("MD5");
            countDownLatch = zzazo.f28689oBRSAaY;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzazo.f28689oBRSAaY;
        } catch (Throwable th) {
            zzazo.f28689oBRSAaY.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }

    public /* synthetic */ zzazn(byte[] bArr) {
    }
}
