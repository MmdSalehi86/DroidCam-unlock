package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;

/* JADX INFO: loaded from: classes2.dex */
public final class zzut implements zzvh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgub f44791EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f44792ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgub f44793zyhKqkFVOX;

    public zzut(final int i) {
        zzgub zzgubVar = new zzgub() { // from class: com.google.android.gms.internal.ads.zzus
            @Override // com.google.android.gms.internal.ads.zzgub
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                return new HandlerThread(zzuu.m41026DjtfZsNJMl(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            }
        };
        zzgub zzgubVar2 = new zzgub() { // from class: com.google.android.gms.internal.ads.zzur
            @Override // com.google.android.gms.internal.ads.zzgub
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                return new HandlerThread(zzuu.m41026DjtfZsNJMl(i, "ExoPlayer:MediaCodecQueueingThread:"));
            }
        };
        this.f44793zyhKqkFVOX = zzgubVar;
        this.f44791EcrQTnpuWeUzy = zzgubVar2;
        this.f44792ixm = true;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41023EcrQTnpuWeUzy(boolean z) {
        this.f44792ixm = true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzuu m41024ixm(zzvg zzvgVar) throws Exception {
        Exception exc;
        MediaCodec mediaCodecCreateByCodecName;
        zzvk zzwhVar;
        int i;
        zzvm zzvmVar = zzvgVar.f44885zyhKqkFVOX;
        String str = zzvmVar.f44896zyhKqkFVOX;
        zzuu zzuuVar = null;
        try {
            StringBuilder sb = new StringBuilder(str.length() + 12);
            sb.append("createCodec:");
            sb.append(str);
            Trace.beginSection(sb.toString());
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (this.f44792ixm && Build.VERSION.SDK_INT >= 36) {
                    zzwhVar = new zzwh(mediaCodecCreateByCodecName);
                    i = 4;
                } else {
                    zzwhVar = new zzux(mediaCodecCreateByCodecName, (HandlerThread) this.f44791EcrQTnpuWeUzy.mo29184zyhKqkFVOX());
                    i = 0;
                }
                zzuu zzuuVar2 = new zzuu(mediaCodecCreateByCodecName, (HandlerThread) this.f44793zyhKqkFVOX.mo29184zyhKqkFVOX(), zzwhVar, zzvgVar.f44886jtfZsNJMlC, null);
                try {
                    Trace.endSection();
                    Surface surface = zzvgVar.f44883RSAaYb;
                    if (surface == null && zzvmVar.f44895puWeUzyhK && Build.VERSION.SDK_INT >= 35) {
                        i |= 8;
                    }
                    zzuuVar2.m41043zyhKq(zzvgVar.f44882EcrQTnpuWeUzy, surface, null, i);
                    return zzuuVar2;
                } catch (Exception e) {
                    exc = e;
                    zzuuVar = zzuuVar2;
                    if (zzuuVar != null) {
                        zzuuVar.mo41035lCixm();
                        throw exc;
                    }
                    if (mediaCodecCreateByCodecName == null) {
                        throw exc;
                    }
                    mediaCodecCreateByCodecName.release();
                    throw exc;
                }
            } catch (Exception e2) {
                exc = e2;
            }
        } catch (Exception e3) {
            exc = e3;
            mediaCodecCreateByCodecName = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ zzvj mo41025zyhKqkFVOX(zzvg zzvgVar) {
        throw null;
    }
}
