package com.google.android.gms.location;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zzak extends zzap {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ ListenerHolder f47571EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ FusedLocationProviderClient f47572ixm;

    public zzak(FusedLocationProviderClient fusedLocationProviderClient, ListenerHolder listenerHolder) {
        this.f47572ixm = fusedLocationProviderClient;
        this.f47571EcrQTnpuWeUzy = listenerHolder;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) {
        com.google.android.gms.internal.location.zzaz zzazVar = (com.google.android.gms.internal.location.zzaz) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (m44630zyhKqkFVOX()) {
            zzal zzalVar = new zzal(this.f47572ixm, taskCompletionSource);
            try {
                ListenerHolder.ListenerKey listenerKeyM28066EcrQTnpuWeUzy = this.f47571EcrQTnpuWeUzy.m28066EcrQTnpuWeUzy();
                if (listenerKeyM28066EcrQTnpuWeUzy != null) {
                    zzazVar.m42200yhKqkFVOX(listenerKeyM28066EcrQTnpuWeUzy, zzalVar);
                }
            } catch (RuntimeException e) {
                taskCompletionSource.trySetException(e);
            }
        }
    }
}
