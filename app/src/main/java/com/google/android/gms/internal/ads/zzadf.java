package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
final class zzadf extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Error f26457VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public RuntimeException f26458RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Handler f26459EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public zzadg f26460LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzdv f26461hKqkFVOX;

    public zzadf() {
        super("ExoPlayer:PlaceholderSurface");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i == 1) {
                try {
                    try {
                        int i2 = message.arg1;
                        zzdv zzdvVar = this.f26461hKqkFVOX;
                        if (zzdvVar == null) {
                            throw null;
                        }
                        zzdvVar.m34278zyhKqkFVOX(i2);
                        this.f26460LdHgwGPDjtfZsNJM = new zzadg(this, this.f26461hKqkFVOX.m34277ixm(), i2 != 0, null);
                        synchronized (this) {
                            notify();
                        }
                    } catch (zzdw e) {
                        zzeg.m34740jtfZsNJMlC("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                        this.f26458RSAaY = new IllegalStateException(e);
                        synchronized (this) {
                            notify();
                        }
                    }
                } catch (Error e2) {
                    zzeg.m34740jtfZsNJMlC("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                    this.f26457VOXoBRSAa = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e3) {
                    zzeg.m34740jtfZsNJMlC("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.f26458RSAaY = e3;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i == 2) {
                try {
                    zzdv zzdvVar2 = this.f26461hKqkFVOX;
                    if (zzdvVar2 == null) {
                        throw null;
                    }
                    zzdvVar2.m34276EcrQTnpuWeUzy();
                    return true;
                } catch (Throwable th) {
                    try {
                        zzeg.m34740jtfZsNJMlC("PlaceholderSurface", "Failed to release placeholder surface", th);
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m29168EcrQTnpuWeUzy() {
        Handler handler = this.f26459EcrQTnpuWeUz;
        handler.getClass();
        handler.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzadg m29169zyhKqkFVOX(int i) {
        boolean z;
        start();
        this.f26459EcrQTnpuWeUz = new Handler(getLooper(), this);
        this.f26461hKqkFVOX = new zzdv(this.f26459EcrQTnpuWeUz, null);
        synchronized (this) {
            z = false;
            this.f26459EcrQTnpuWeUz.obtainMessage(1, i, 0).sendToTarget();
            while (this.f26460LdHgwGPDjtfZsNJM == null && this.f26458RSAaY == null && this.f26457VOXoBRSAa == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.f26458RSAaY;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = this.f26457VOXoBRSAa;
        if (error != null) {
            throw error;
        }
        zzadg zzadgVar = this.f26460LdHgwGPDjtfZsNJM;
        zzadgVar.getClass();
        return zzadgVar;
    }
}
