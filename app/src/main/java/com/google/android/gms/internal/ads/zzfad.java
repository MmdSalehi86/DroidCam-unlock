package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.os.Bundle;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfad implements zzfck {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f38680zyhKqkFVOX;

    public zzfad(zzhcg zzhcgVar) {
        this.f38680zyhKqkFVOX = zzhcgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 24;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return this.f38680zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzfac
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Bundle bundle = new Bundle();
                Runtime runtime = Runtime.getRuntime();
                bundle.putLong("runtime_free", runtime.freeMemory());
                bundle.putLong("runtime_max", runtime.maxMemory());
                bundle.putLong("runtime_total", runtime.totalMemory());
                bundle.putInt("web_view_count", com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32273RSAaYbLdHgwGP());
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29957yhKqkF)).booleanValue()) {
                    ActivityManager.MemoryInfo memoryInfoM32277EcrQTnpuWeUz = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32277EcrQTnpuWeUz();
                    if (memoryInfoM32277EcrQTnpuWeUz != null) {
                        if (PlatformVersion.m28770lCixm()) {
                            bundle.putLong("a_ad_mem", memoryInfoM32277EcrQTnpuWeUz.advertisedMem);
                        }
                        bundle.putLong("a_total", memoryInfoM32277EcrQTnpuWeUz.totalMem);
                        bundle.putLong("a_avai", memoryInfoM32277EcrQTnpuWeUz.availMem);
                        bundle.putLong("a_threshold", memoryInfoM32277EcrQTnpuWeUz.threshold);
                        bundle.putBoolean("a_is_low_mem", memoryInfoM32277EcrQTnpuWeUz.lowMemory);
                    }
                    bundle.putLong("runtime_avai_processors", runtime.availableProcessors());
                }
                return new zzfae(bundle);
            }
        });
    }
}
