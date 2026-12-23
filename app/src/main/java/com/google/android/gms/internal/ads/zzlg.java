package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
final class zzlg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final IntConsumer f43925EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzlh f43926ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WeakReference f43927zyhKqkFVOX;

    public /* synthetic */ zzlg(zzlh zzlhVar, Context context, byte[] bArr) {
        Objects.requireNonNull(zzlhVar);
        this.f43926ixm = zzlhVar;
        this.f43927zyhKqkFVOX = new WeakReference(context);
        IntConsumer intConsumer = new IntConsumer() { // from class: com.google.android.gms.internal.ads.zzle
            @Override // java.util.function.IntConsumer
            public final /* synthetic */ void accept(int i) {
                zzlh zzlhVar2 = this.f43923zyhKqkFVOX.f43926ixm;
                if (zzlhVar2.m40226SAaYbLdH()) {
                    return;
                }
                zzlhVar2.m40246Cixm(1, 19, Integer.valueOf(i));
            }
        };
        this.f43925EcrQTnpuWeUzy = intConsumer;
        final zzdz zzdzVarMo33867ixm = zzlhVar.m40223LdHgwGPDjtfZ().mo33867ixm(zzlhVar.m40247Cixm(), null);
        Objects.requireNonNull(zzdzVarMo33867ixm);
        context.registerDeviceIdChangeListener(new Executor() { // from class: com.google.android.gms.internal.ads.zzlf
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                zzdzVarMo33867ixm.mo34401fZsNJMl(runnable);
            }
        }, intConsumer);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m40210zyhKqkFVOX() {
        Context context = (Context) this.f43927zyhKqkFVOX.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.f43925EcrQTnpuWeUzy);
    }
}
