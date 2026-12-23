package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class zzfq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public PowerManager.WakeLock f39734EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f39735zyhKqkFVOX;

    public zzfq(Context context) {
        this.f39735zyhKqkFVOX = context;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m35979zyhKqkFVOX(AtomicBoolean atomicBoolean) {
        PowerManager.WakeLock wakeLock;
        if (!atomicBoolean.get() || (wakeLock = this.f39734EcrQTnpuWeUzy) == null) {
            return;
        }
        wakeLock.release();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m35976EcrQTnpuWeUzy(boolean z, boolean z2) {
        if (z) {
            if (this.f39734EcrQTnpuWeUzy == null) {
                Context context = this.f39735zyhKqkFVOX;
                if (context.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    zzeg.m34738ixm("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager == null) {
                    zzeg.m34738ixm("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.f39734EcrQTnpuWeUzy = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = this.f39734EcrQTnpuWeUzy;
        if (wakeLock == null) {
            return;
        }
        if (zzfr.m36087puWeUzyhK(z, z2)) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }
}
