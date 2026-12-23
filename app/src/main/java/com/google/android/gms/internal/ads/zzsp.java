package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioRouting$OnRoutingChangedListener;
import android.media.AudioTrack;
import android.os.Handler;
import com.dev47apps.obsdroidcam.AbstractC2012oBRSAa;

/* JADX INFO: loaded from: classes2.dex */
final class zzsp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Handler f44534EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zztc f44535RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AudioRouting$OnRoutingChangedListener f44536ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AudioTrack f44537zyhKqkFVOX;

    public /* synthetic */ zzsp(AudioTrack audioTrack, zztc zztcVar, byte[] bArr) {
        this.f44537zyhKqkFVOX = audioTrack;
        this.f44535RSAaYb = zztcVar;
        Handler handlerM35705LdHgwGPDjtfZsNJM = zzfl.m35705LdHgwGPDjtfZsNJM(null);
        this.f44534EcrQTnpuWeUzy = handlerM35705LdHgwGPDjtfZsNJM;
        AudioRouting$OnRoutingChangedListener audioRouting$OnRoutingChangedListener = new AudioRouting$OnRoutingChangedListener() { // from class: com.google.android.gms.internal.ads.zzso
            public final /* synthetic */ void onRoutingChanged(AudioRouting audioRouting) {
                this.f44533zyhKqkFVOX.m40808zyhKqkFVOX(audioRouting);
            }
        };
        this.f44536ixm = audioRouting$OnRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(audioRouting$OnRoutingChangedListener, handlerM35705LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m40805EcrQTnpuWeUzy(AudioRouting audioRouting) {
        final AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.f44534EcrQTnpuWeUzy.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzsn
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44532hKqkFVOX.m40807ixm(routedDevice);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m40806RSAaYb() {
        AudioRouting$OnRoutingChangedListener audioRouting$OnRoutingChangedListener = this.f44536ixm;
        audioRouting$OnRoutingChangedListener.getClass();
        this.f44537zyhKqkFVOX.removeOnRoutingChangedListener(AbstractC2012oBRSAa.m24451zyhKqkFVOX(audioRouting$OnRoutingChangedListener));
        this.f44536ixm = null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m40807ixm(AudioDeviceInfo audioDeviceInfo) {
        if (this.f44536ixm == null) {
            return;
        }
        zztd zztdVar = this.f44535RSAaYb.f44612zyhKqkFVOX;
        if (zztdVar.m40909fZsNJMl() != null) {
            zztdVar.m40909fZsNJMl().m40652ixm(audioDeviceInfo);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m40808zyhKqkFVOX(final AudioRouting audioRouting) {
        if (this.f44536ixm == null) {
            return;
        }
        zzdh.m33666zyhKqkFVOX().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzsm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f44530hKqkFVOX.m40805EcrQTnpuWeUzy(audioRouting);
            }
        });
    }
}
