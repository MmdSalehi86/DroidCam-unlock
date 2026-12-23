package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class zzth {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Boolean f44653EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f44654zyhKqkFVOX;

    public zzth() {
        this(null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzqs m40928zyhKqkFVOX(zzv zzvVar, zzd zzdVar) {
        int i;
        boolean zBooleanValue;
        zzvVar.getClass();
        zzdVar.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || (i = zzvVar.f44854Cixm) == -1) {
            return zzqs.f44417RSAaYb;
        }
        Context context = this.f44654zyhKqkFVOX;
        Boolean bool = this.f44653EcrQTnpuWeUzy;
        boolean z = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = zzcj.m32565zyhKqkFVOX(context).getParameters("offloadVariableRateSupported");
                this.f44653EcrQTnpuWeUzy = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.f44653EcrQTnpuWeUzy = Boolean.FALSE;
            }
            zBooleanValue = this.f44653EcrQTnpuWeUzy.booleanValue();
        }
        String str = zzvVar.f44838EcrQTnpuWeU;
        str.getClass();
        int iM30070qkFVOXoBRSAaY = zzas.m30070qkFVOXoBRSAaY(str, zzvVar.f44861YbLdHgwGPDjtfZsN);
        if (iM30070qkFVOXoBRSAaY == 0 || i2 < zzfl.m35709jtfZsNJMlC(iM30070qkFVOXoBRSAaY)) {
            return zzqs.f44417RSAaYb;
        }
        int iM35714oBRSAaY = zzfl.m35714oBRSAaY(zzvVar.f44841EcrQTnpuWeU);
        if (iM35714oBRSAaY == 0) {
            return zzqs.f44417RSAaYb;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i).setChannelMask(iM35714oBRSAaY).setEncoding(iM30070qkFVOXoBRSAaY).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormatBuild, zzdVar.m33497zyhKqkFVOX());
                if ((directPlaybackSupport & 1) == 0) {
                    return zzqs.f44417RSAaYb;
                }
                z = (directPlaybackSupport & 3) == 3;
                zzqr zzqrVar = new zzqr();
                zzqrVar.m40664zyhKqkFVOX(true);
                zzqrVar.m40661EcrQTnpuWeUzy(z);
                zzqrVar.m40663ixm(zBooleanValue);
                return zzqrVar.m40662RSAaYb();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, zzdVar.m33497zyhKqkFVOX())) {
                    return zzqs.f44417RSAaYb;
                }
                zzqr zzqrVar2 = new zzqr();
                zzqrVar2.m40664zyhKqkFVOX(true);
                zzqrVar2.m40663ixm(zBooleanValue);
                return zzqrVar2.m40662RSAaYb();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, zzdVar.m33497zyhKqkFVOX());
            if (playbackOffloadSupport == 0) {
                return zzqs.f44417RSAaYb;
            }
            zzqr zzqrVar3 = new zzqr();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                z = true;
            }
            zzqrVar3.m40664zyhKqkFVOX(true);
            zzqrVar3.m40661EcrQTnpuWeUzy(z);
            zzqrVar3.m40663ixm(zBooleanValue);
            return zzqrVar3.m40662RSAaYb();
        } catch (IllegalArgumentException unused) {
            return zzqs.f44417RSAaYb;
        }
    }

    public zzth(Context context) {
        this.f44654zyhKqkFVOX = context == null ? null : context.getApplicationContext();
    }
}
