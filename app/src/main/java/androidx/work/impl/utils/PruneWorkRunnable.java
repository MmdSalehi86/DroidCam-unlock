package androidx.work.impl.utils;

import androidx.work.Operation;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: loaded from: classes.dex */
public class PruneWorkRunnable implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final OperationImpl f16082EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WorkManagerImpl f16083hKqkFVOX;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f16083hKqkFVOX.m15798RSAaYbLdHgwGP().mo15767zyhKqkFVO().mo15996ixm();
            this.f16082EcrQTnpuWeUz.m15728zyhKqkFVOX(Operation.f15656zyhKqkFVOX);
        } catch (Throwable th) {
            this.f16082EcrQTnpuWeUz.m15728zyhKqkFVOX(new Operation.State.FAILURE(th));
        }
    }
}
