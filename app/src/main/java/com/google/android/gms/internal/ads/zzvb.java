package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzvb implements zzvh {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f44877zyhKqkFVOX;

    @Deprecated
    public zzvb() {
        this.f44877zyhKqkFVOX = null;
    }

    public zzvb(Context context, zzgub zzgubVar, zzgub zzgubVar2) {
        this.f44877zyhKqkFVOX = context;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    @Override // com.google.android.gms.internal.ads.zzvh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzvj mo41025zyhKqkFVOX(zzvg zzvgVar) throws Throwable {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.f44877zyhKqkFVOX) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int iM30069jtfZsNJMlC = zzas.m30069jtfZsNJMlC(zzvgVar.f44884ixm.f44838EcrQTnpuWeU);
            zzeg.m34736EcrQTnpuWeUzy("DMCodecAdapterFactory", KLiisXuGtUW.LyNYSjCURbnewm.concat(zzfl.m35690DjtfZsNJMl(iM30069jtfZsNJMlC)));
            zzut zzutVar = new zzut(iM30069jtfZsNJMlC);
            zzutVar.m41023EcrQTnpuWeUzy(true);
            return zzutVar.m41024ixm(zzvgVar);
        }
        MediaCodec mediaCodec = null;
        try {
            zzvm zzvmVar = zzvgVar.f44885zyhKqkFVOX;
            String str = zzvmVar.f44896zyhKqkFVOX;
            Trace.beginSection("createCodec:".concat(str));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            Trace.endSection();
            try {
                Trace.beginSection("configureCodec");
                Surface surface = zzvgVar.f44883RSAaYb;
                int i2 = 0;
                if (surface == null && zzvmVar.f44895puWeUzyhK && i >= 35) {
                    i2 = 8;
                }
                mediaCodecCreateByCodecName.configure(zzvgVar.f44882EcrQTnpuWeUzy, surface, (MediaCrypto) null, i2);
                Trace.endSection();
                Trace.beginSection("startCodec");
                mediaCodecCreateByCodecName.start();
                Trace.endSection();
                return new zzwg(mediaCodecCreateByCodecName, zzvgVar.f44886jtfZsNJMlC, null);
            } catch (IOException e) {
                e = e;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            } catch (RuntimeException e2) {
                e = e2;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (RuntimeException e4) {
            e = e4;
        }
    }
}
