package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zziu implements Callable {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Bundle f48312EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48313ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzr f48314zyhKqkFVOX;

    public zziu(zzjc zzjcVar, zzr zzrVar, Bundle bundle) {
        this.f48314zyhKqkFVOX = zzrVar;
        this.f48312EcrQTnpuWeUzy = bundle;
        Objects.requireNonNull(zzjcVar);
        this.f48313ixm = zzjcVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        zzjc zzjcVar = this.f48313ixm;
        zzjcVar.m45170zyhKqkFV().m45522jtfZsNJMlC();
        return zzjcVar.m45170zyhKqkFV().m45524oBRSAaYb(this.f48314zyhKqkFVOX, this.f48312EcrQTnpuWeUzy);
    }
}
