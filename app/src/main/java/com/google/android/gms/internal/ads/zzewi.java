package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzewi implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f38449EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f38450zyhKqkFVOX;

    public zzewi(zzhcg zzhcgVar, Context context) {
        this.f38450zyhKqkFVOX = zzhcgVar;
        this.f38449EcrQTnpuWeUzy = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 13;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzewj m35264ixm() {
        int i;
        int streamMaxVolume;
        AudioManager audioManager = (AudioManager) this.f38449EcrQTnpuWeUzy.getSystemService("audio");
        float fM27075EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27075EcrQTnpuWeUzy();
        boolean zM27076RSAaYb = com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27076RSAaYb();
        if (audioManager == null) {
            return new zzewj(-1, false, false, -1, -1, -1, -1, -1, fM27075EcrQTnpuWeUzy, zM27076RSAaYb, true);
        }
        int mode = audioManager.getMode();
        boolean zIsMusicActive = audioManager.isMusicActive();
        boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int streamVolume = audioManager.getStreamVolume(3);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30264RSAaYbLdHg)).booleanValue()) {
            int iMo27338fZsNJMl = com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27338fZsNJMl(audioManager);
            streamMaxVolume = audioManager.getStreamMaxVolume(3);
            i = iMo27338fZsNJMl;
        } else {
            i = -1;
            streamMaxVolume = -1;
        }
        return new zzewj(mode, zIsMusicActive, zIsSpeakerphoneOn, streamVolume, i, streamMaxVolume, audioManager.getRingerMode(), audioManager.getStreamVolume(2), fM27075EcrQTnpuWeUzy, zM27076RSAaYb, false);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return this.f38450zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzewh
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f38448zyhKqkFVOX.m35264ixm();
            }
        });
    }
}
