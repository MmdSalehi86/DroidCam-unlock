package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcl implements Callable {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzaxm f29091EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbbs f29092zyhKqkFVOX;

    public zzbcl(zzbbs zzbbsVar, zzaxm zzaxmVar) {
        this.f29092zyhKqkFVOX = zzbbsVar;
        this.f29091EcrQTnpuWeUzy = zzaxmVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws ExecutionException, InterruptedException {
        zzbbs zzbbsVar = this.f29092zyhKqkFVOX;
        if (zzbbsVar.m30747qkFVOXoB() != null) {
            zzbbsVar.m30747qkFVOXoB().get();
        }
        zzaym zzaymVarM30739DjtfZs = zzbbsVar.m30739DjtfZs();
        if (zzaymVarM30739DjtfZs == null) {
            return null;
        }
        try {
            zzaxm zzaxmVar = this.f29091EcrQTnpuWeUzy;
            synchronized (zzaxmVar) {
                try {
                    zzaxmVar.m39277RSAaYbLdHgwGP(zzaymVarM30739DjtfZs.m39282fZsNJMl(), zzido.m39543zyhKqkFVOX());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (zziet | NullPointerException unused) {
            return null;
        }
    }
}
