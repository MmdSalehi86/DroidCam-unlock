package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfby implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f38799EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f38800RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final VersionInfoParcel f38801ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f38802zyhKqkFVOX;

    public zzfby(zzhcg zzhcgVar, Context context, VersionInfoParcel versionInfoParcel, String str) {
        this.f38802zyhKqkFVOX = zzhcgVar;
        this.f38799EcrQTnpuWeUzy = context;
        this.f38801ixm = versionInfoParcel;
        this.f38800RSAaYb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 35;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfbz m35384ixm() {
        Context context = this.f38799EcrQTnpuWeUzy;
        boolean zM28795qkFVOXoBRSAaY = Wrappers.m28797zyhKqkFVOX(context).m28795qkFVOXoBRSAaY();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        boolean zM27298puWeUzyhK = com.google.android.gms.ads.internal.util.zzs.m27298puWeUzyhK(context);
        String str = this.f38801ixm.f24340hKqkFVOX;
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        boolean zM27275lCixm = com.google.android.gms.ads.internal.util.zzs.m27275lCixm();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return new zzfbz(zM28795qkFVOXoBRSAaY, zM27298puWeUzyhK, str, zM27275lCixm, applicationInfo == null ? 0 : applicationInfo.targetSdkVersion, DynamiteModule.m28865ixm(context, ModuleDescriptor.MODULE_ID), DynamiteModule.m28867zyhKqkFVOX(context, ModuleDescriptor.MODULE_ID), this.f38800RSAaYb);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return this.f38802zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzfbx
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f38798zyhKqkFVOX.m35384ixm();
            }
        });
    }
}
