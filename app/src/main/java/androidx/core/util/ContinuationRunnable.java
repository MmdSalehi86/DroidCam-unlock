package androidx.core.util;

import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/core/util/ContinuationRunnable;", "Ljava/lang/Runnable;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/dev47apps/obsdroidcam/Ho;", "run", "()V", "", "toString", "()Ljava/lang/String;", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "continuation", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ContinuationRunnable extends AtomicBoolean implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters and from kotlin metadata */
    public final vIEcrQTn continuation;

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true)) {
            vIEcrQTn viecrqtn = this.continuation;
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            viecrqtn.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
