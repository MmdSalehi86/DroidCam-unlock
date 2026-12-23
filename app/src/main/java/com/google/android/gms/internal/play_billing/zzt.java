package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzt implements zzcy {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzo f47449EcrQTnpuWeUz = new zzs(this);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WeakReference f47450hKqkFVOX;

    public zzt(zzp zzpVar) {
        this.f47450hKqkFVOX = new WeakReference(zzpVar);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        zzp zzpVar = (zzp) this.f47450hKqkFVOX.get();
        boolean zCancel = this.f47449EcrQTnpuWeUz.cancel(z);
        if (!zCancel || zzpVar == null) {
            return zCancel;
        }
        zzpVar.m44579zyhKqkFVOX();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f47449EcrQTnpuWeUz.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f47449EcrQTnpuWeUz.f47443hKqkFVOX instanceof zze;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f47449EcrQTnpuWeUz.isDone();
    }

    public final String toString() {
        return this.f47449EcrQTnpuWeUz.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m44580EcrQTnpuWeUzy(Throwable th) {
        zzg zzgVar = new zzg(th);
        zzd zzdVar = zzo.f47440jtfZsNJMlC;
        zzo zzoVar = this.f47449EcrQTnpuWeUz;
        if (!zzdVar.mo44046RSAaYb(zzoVar, null, zzgVar)) {
            return false;
        }
        zzo.m44571EcrQTnpuWeUzy(zzoVar);
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcy
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo44017EcrQTnpuWeU(Runnable runnable, Executor executor) {
        this.f47449EcrQTnpuWeUz.mo44017EcrQTnpuWeU(runnable, executor);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m44581zyhKqkFVOX(Object obj) {
        return this.f47449EcrQTnpuWeUz.mo44575ixm(obj);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f47449EcrQTnpuWeUz.get(j, timeUnit);
    }
}
