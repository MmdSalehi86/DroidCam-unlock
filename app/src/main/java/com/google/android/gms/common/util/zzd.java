package com.google.android.gms.common.util;

import android.os.StrictMode;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static StrictMode.VmPolicy m28785zyhKqkFVOX() {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (PlatformVersion.m28772puWeUzyhK()) {
            StrictMode.setVmPolicy(zzc.m28784zyhKqkFVOX(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }
}
