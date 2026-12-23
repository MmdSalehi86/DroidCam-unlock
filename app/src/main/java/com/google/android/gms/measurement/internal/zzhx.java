package com.google.android.gms.measurement.internal;

import android.os.Process;
import com.google.android.gms.common.internal.Preconditions;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
final class zzhx extends Thread {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f48211VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzhy f48212RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final BlockingQueue f48213EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f48214hKqkFVOX;

    public zzhx(zzhy zzhyVar, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(zzhyVar);
        this.f48212RSAaY = zzhyVar;
        this.f48211VOXoBRSAa = false;
        Preconditions.m28484qkFVOXoB(str);
        Preconditions.m28484qkFVOXoB(blockingQueue);
        this.f48214hKqkFVOX = new Object();
        this.f48213EcrQTnpuWeUz = blockingQueue;
        setName(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.f48212RSAaY.m45111LdHgwGPDjtfZsNJM().acquire();
                z = true;
            } catch (InterruptedException e) {
                m45098ixm(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f48213EcrQTnpuWeUz;
                zzhw zzhwVar = (zzhw) blockingQueue.poll();
                if (zzhwVar != null) {
                    Process.setThreadPriority(true != zzhwVar.f48209EcrQTnpuWeUz ? 10 : threadPriority);
                    zzhwVar.run();
                } else {
                    Object obj = this.f48214hKqkFVOX;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f48212RSAaY.m45117jtfZsNJMlC();
                            try {
                                obj.wait(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
                            } catch (InterruptedException e2) {
                                m45098ixm(e2);
                            }
                        }
                    }
                    synchronized (this.f48212RSAaY.m45104RSAaY()) {
                        if (this.f48213EcrQTnpuWeUz.peek() == null) {
                            m45097EcrQTnpuWeUzy();
                            m45097EcrQTnpuWeUzy();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            m45097EcrQTnpuWeUzy();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45097EcrQTnpuWeUzy() {
        zzhy zzhyVar = this.f48212RSAaY;
        synchronized (zzhyVar.m45104RSAaY()) {
            try {
                if (!this.f48211VOXoBRSAa) {
                    zzhyVar.m45111LdHgwGPDjtfZsNJM().release();
                    zzhyVar.m45104RSAaY().notifyAll();
                    if (this == zzhyVar.m45112AaYbLdHgwGPDjtfZ()) {
                        zzhyVar.m45118hKqkFVOX(null);
                    } else if (this == zzhyVar.m45110EcrQTnpuWeUz()) {
                        zzhyVar.m45103VOXoBRSAa(null);
                    } else {
                        zzhyVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Current scheduler thread is neither worker nor network");
                    }
                    this.f48211VOXoBRSAa = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m45098ixm(InterruptedException interruptedException) {
        this.f48212RSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45099zyhKqkFVOX() {
        Object obj = this.f48214hKqkFVOX;
        synchronized (obj) {
            obj.notifyAll();
        }
    }
}
