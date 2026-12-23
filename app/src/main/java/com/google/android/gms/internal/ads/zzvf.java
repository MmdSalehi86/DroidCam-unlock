package com.google.android.gms.internal.ads;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzvf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public LoudnessCodecController f44880EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final HashSet f44881zyhKqkFVOX;

    public zzvf() {
        throw null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41084EcrQTnpuWeUzy(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f44880EcrQTnpuWeUzy;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            zzgtj.m37382lCixm(this.f44881zyhKqkFVOX.add(mediaCodec));
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m41085RSAaYb() {
        this.f44881zyhKqkFVOX.clear();
        LoudnessCodecController loudnessCodecController = this.f44880EcrQTnpuWeUzy;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m41086ixm(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f44881zyhKqkFVOX.remove(mediaCodec) || (loudnessCodecController = this.f44880EcrQTnpuWeUzy) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m41087zyhKqkFVOX(int i) {
        LoudnessCodecController loudnessCodecController = this.f44880EcrQTnpuWeUzy;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f44880EcrQTnpuWeUzy = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i, zzhcn.m37826zyhKqkFVOX(), new zzvc(this));
        this.f44880EcrQTnpuWeUzy = loudnessCodecControllerCreate;
        Iterator it = this.f44881zyhKqkFVOX.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    public zzvf(zzve zzveVar) {
        this.f44881zyhKqkFVOX = new HashSet();
    }
}
