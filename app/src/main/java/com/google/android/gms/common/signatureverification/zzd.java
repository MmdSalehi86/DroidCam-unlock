package com.google.android.gms.common.signatureverification;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static SignatureVerificationConfiguration f26000zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static synchronized SignatureVerificationConfiguration m28707ixm() {
        try {
            if (f26000zyhKqkFVOX == null) {
                m28708zyhKqkFVOX(new zzb());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26000zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static synchronized void m28708zyhKqkFVOX(SignatureVerificationConfiguration signatureVerificationConfiguration) {
        if (f26000zyhKqkFVOX != null) {
            throw new IllegalStateException("Redundantly setting SignatureVerificationConfiguration");
        }
        f26000zyhKqkFVOX = signatureVerificationConfiguration;
    }
}
