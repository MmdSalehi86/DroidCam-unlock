package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1881gwGPDjtfZsNJM implements InterfaceC2009RSAaYbLdHgwGP {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static volatile InterfaceC2009RSAaYbLdHgwGP f21782ixm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f21783EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AppMeasurementSdk f21784zyhKqkFVOX;

    public C1881gwGPDjtfZsNJM(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.m28484qkFVOXoB(appMeasurementSdk);
        this.f21784zyhKqkFVOX = appMeasurementSdk;
        this.f21783EcrQTnpuWeUzy = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m23953EcrQTnpuWeUzy(AbstractC2483xm abstractC2483xm) {
        throw null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InterfaceC2009RSAaYbLdHgwGP m23954zyhKqkFVOX(sNJMlCixm snjmlcixm, Context context, Uk uk) {
        Preconditions.m28484qkFVOXoB(snjmlcixm);
        Preconditions.m28484qkFVOXoB(context);
        Preconditions.m28484qkFVOXoB(uk);
        Preconditions.m28484qkFVOXoB(context.getApplicationContext());
        if (f21782ixm == null) {
            synchronized (C1881gwGPDjtfZsNJM.class) {
                try {
                    if (f21782ixm == null) {
                        Bundle bundle = new Bundle(1);
                        if (snjmlcixm.m22356ixm()) {
                            uk.mo19081zyhKqkFVOX(AbstractC2394eUzyhKqkFVO.class, new Executor() { // from class: com.dev47apps.obsdroidcam.fF
                                @Override // java.util.concurrent.Executor
                                public final /* synthetic */ void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new InterfaceC2029RSAaYbLdHgwGP() { // from class: com.dev47apps.obsdroidcam.iE
                                @Override // com.dev47apps.obsdroidcam.InterfaceC2029RSAaYbLdHgwGP
                                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                                public final /* synthetic */ void mo20463zyhKqkFVOX(AbstractC2483xm abstractC2483xm) {
                                    C1881gwGPDjtfZsNJM.m23953EcrQTnpuWeUzy(abstractC2483xm);
                                }
                            });
                            bundle.putBoolean(WjRk.UGrlk, snjmlcixm.m22353DjtfZsNJMl());
                        }
                        f21782ixm = new C1881gwGPDjtfZsNJM(zzfb.m42363RSAaYbLdHgwGP(context, bundle).m42368EcrQTnpuWeU());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f21782ixm;
    }
}
