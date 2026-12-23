package com.dev47apps.obsdroidcam;

import android.os.SystemClock;
import androidx.media3.common.SimpleBasePlayer;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.xj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1434xj {
    static {
        SimpleBasePlayer.PositionSupplier positionSupplier = SimpleBasePlayer.PositionSupplier.f7688zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static SimpleBasePlayer.PositionSupplier m21886EcrQTnpuWeUzy(final long j, final float f) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        return new SimpleBasePlayer.PositionSupplier() { // from class: com.dev47apps.obsdroidcam.wj
            @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return AbstractC1434xj.m21887RSAaYb(j, jElapsedRealtime, f);
            }
        };
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ long m21887RSAaYb(long j, long j2, float f) {
        return j + ((long) ((SystemClock.elapsedRealtime() - j2) * f));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ long m21888ixm(long j) {
        return j;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static SimpleBasePlayer.PositionSupplier m21889zyhKqkFVOX(final long j) {
        return new SimpleBasePlayer.PositionSupplier() { // from class: com.dev47apps.obsdroidcam.vj
            @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return AbstractC1434xj.m21888ixm(j);
            }
        };
    }
}
