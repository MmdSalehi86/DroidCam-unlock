package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzoy implements Callable {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzpf f48760EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzr f48761zyhKqkFVOX;

    public zzoy(zzpf zzpfVar, zzr zzrVar) {
        this.f48761zyhKqkFVOX = zzrVar;
        Objects.requireNonNull(zzpfVar);
        this.f48760EcrQTnpuWeUzy = zzpfVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        zzr zzrVar = this.f48761zyhKqkFVOX;
        String str = (String) Preconditions.m28484qkFVOXoB(zzrVar.f48888hKqkFVOX);
        zzpf zzpfVar = this.f48760EcrQTnpuWeUzy;
        zzjk zzjkVarM45516qkFVOXoBRSAaY = zzpfVar.m45516qkFVOXoBRSAaY(str);
        zzjj zzjjVar = zzjj.ANALYTICS_STORAGE;
        if (zzjkVarM45516qkFVOXoBRSAaY.m45198RSAaYbLdHgwGP(zzjjVar) && zzjk.m45191jtfZsNJMlC(zzrVar.f48876sNJMlCixm, 100).m45198RSAaYbLdHgwGP(zzjjVar)) {
            return zzpfVar.m45455x30d4d93a(zzrVar).m45024oBRSAaYb();
        }
        zzpfVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
