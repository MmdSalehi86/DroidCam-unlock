package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzqj extends AudioDeviceCallback {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzqn f44396zyhKqkFVOX;

    public /* synthetic */ zzqj(zzqn zzqnVar, byte[] bArr) {
        Objects.requireNonNull(zzqnVar);
        this.f44396zyhKqkFVOX = zzqnVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.f44396zyhKqkFVOX.m40649lCixm();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        String str = zzfl.f39469zyhKqkFVOX;
        for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
            zzqn zzqnVar = this.f44396zyhKqkFVOX;
            if (Objects.equals(audioDeviceInfo, zzqnVar.m40648fZsNJMl())) {
                zzqnVar.m40655YbLdHgwGPDjtfZsN(null);
                break;
            }
        }
        this.f44396zyhKqkFVOX.m40649lCixm();
    }
}
