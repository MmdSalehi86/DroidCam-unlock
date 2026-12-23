package com.google.android.gms.common.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class RootTelemetryConfigManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static RootTelemetryConfigManager f25770EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final RootTelemetryConfiguration f25771ixm = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public RootTelemetryConfiguration f25772zyhKqkFVOX;

    private RootTelemetryConfigManager() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static synchronized RootTelemetryConfigManager m28495EcrQTnpuWeUzy() {
        try {
            if (f25770EcrQTnpuWeUzy == null) {
                f25770EcrQTnpuWeUzy = new RootTelemetryConfigManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f25770EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m28496ixm(RootTelemetryConfiguration rootTelemetryConfiguration) {
        try {
            if (rootTelemetryConfiguration == null) {
                this.f25772zyhKqkFVOX = f25771ixm;
                return;
            }
            RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f25772zyhKqkFVOX;
            if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.m28501qkFVOXoB() < rootTelemetryConfiguration.m28501qkFVOXoB()) {
                this.f25772zyhKqkFVOX = rootTelemetryConfiguration;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public RootTelemetryConfiguration m28497zyhKqkFVOX() {
        return this.f25772zyhKqkFVOX;
    }
}
