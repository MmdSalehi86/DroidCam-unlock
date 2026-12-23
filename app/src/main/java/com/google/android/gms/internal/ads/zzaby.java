package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzaby extends Handler implements Runnable {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public volatile boolean f26328lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzabv f26329VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public IOException f26330RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f26331zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ zzacd f26332ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f26333EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f26334LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Thread f26335jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzabz f26336hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaby(zzacd zzacdVar, Looper looper, zzabz zzabzVar, zzabv zzabvVar, int i, long j) {
        super(looper);
        Objects.requireNonNull(zzacdVar);
        this.f26332ZsNJMlCixm = zzacdVar;
        this.f26336hKqkFVOX = zzabzVar;
        this.f26329VOXoBRSAa = zzabvVar;
        this.f26333EcrQTnpuWeUz = j;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f26328lCixm) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            m29007RSAaYb();
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        zzacd zzacdVar = this.f26332ZsNJMlCixm;
        zzacdVar.m29020YbLdHgwGPDjtfZsN(null);
        long j = this.f26333EcrQTnpuWeUz;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime - j;
        zzabv zzabvVar = this.f26329VOXoBRSAa;
        zzabvVar.getClass();
        if (this.f26331zyhKqkFVO) {
            zzabvVar.mo29000DjtfZsNJMl(this.f26336hKqkFVOX, jElapsedRealtime, j2, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                zzabvVar.mo28998DjtfZs(this.f26336hKqkFVOX, jElapsedRealtime, j2);
                return;
            } catch (RuntimeException e) {
                zzeg.m34740jtfZsNJMlC("LoadTask", "Unexpected exception handling load completed", e);
                this.f26332ZsNJMlCixm.m29014DjtfZs(new zzacc(e));
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f26330RSAaY = iOException;
        int i3 = this.f26334LdHgwGPDjtfZsNJM + 1;
        this.f26334LdHgwGPDjtfZsNJM = i3;
        zzabx zzabxVarMo29001RSAaYbLdHgwGP = zzabvVar.mo29001RSAaYbLdHgwGP(this.f26336hKqkFVOX, jElapsedRealtime, j2, iOException, i3);
        if (zzabxVarMo29001RSAaYbLdHgwGP.m29003EcrQTnpuWeUzy() == 3) {
            zzacdVar.m29014DjtfZs(this.f26330RSAaY);
        } else if (zzabxVarMo29001RSAaYbLdHgwGP.m29003EcrQTnpuWeUzy() != 2) {
            if (zzabxVarMo29001RSAaYbLdHgwGP.m29003EcrQTnpuWeUzy() == 1) {
                this.f26334LdHgwGPDjtfZsNJM = 1;
            }
            m29006EcrQTnpuWeUzy(zzabxVarMo29001RSAaYbLdHgwGP.m29004ixm() != -9223372036854775807L ? zzabxVarMo29001RSAaYbLdHgwGP.m29004ixm() : Math.min((this.f26334LdHgwGPDjtfZsNJM - 1) * 1000, Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.f26331zyhKqkFVO;
                this.f26335jtfZsNJMlC = Thread.currentThread();
            }
            if (!z) {
                zzabz zzabzVar = this.f26336hKqkFVOX;
                String simpleName = zzabzVar.getClass().getSimpleName();
                StringBuilder sb = new StringBuilder(simpleName.length() + 5);
                sb.append("load:");
                sb.append(simpleName);
                Trace.beginSection(sb.toString());
                try {
                    zzabzVar.zzc();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f26335jtfZsNJMlC = null;
                Thread.interrupted();
            }
            if (this.f26328lCixm) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.f26328lCixm) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.f26328lCixm) {
                return;
            }
            zzeg.m34740jtfZsNJMlC("LoadTask", "Unexpected exception loading stream", e2);
            obtainMessage(3, new zzacc(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.f26328lCixm) {
                return;
            }
            zzeg.m34740jtfZsNJMlC("LoadTask", "OutOfMemory error loading stream", e3);
            obtainMessage(3, new zzacc(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.f26328lCixm) {
                zzeg.m34740jtfZsNJMlC("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m29006EcrQTnpuWeUzy(long j) {
        zzacd zzacdVar = this.f26332ZsNJMlCixm;
        zzgtj.m37382lCixm(zzacdVar.m29016fZsNJMl() == null);
        zzacdVar.m29020YbLdHgwGPDjtfZsN(this);
        if (j > 0) {
            sendEmptyMessageDelayed(1, j);
        } else {
            m29007RSAaYb();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m29007RSAaYb() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.f26333EcrQTnpuWeUz;
        zzabv zzabvVar = this.f26329VOXoBRSAa;
        zzabvVar.getClass();
        zzabvVar.mo28999RSAaYb(this.f26336hKqkFVOX, jElapsedRealtime, j, this.f26334LdHgwGPDjtfZsNJM);
        this.f26330RSAaY = null;
        zzacd zzacdVar = this.f26332ZsNJMlCixm;
        zzaby zzabyVarM29016fZsNJMl = zzacdVar.m29016fZsNJMl();
        zzabyVarM29016fZsNJMl.getClass();
        zzacdVar.m29017lCixm().execute(zzabyVarM29016fZsNJMl);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m29008ixm(boolean z) {
        this.f26328lCixm = z;
        this.f26330RSAaY = null;
        if (hasMessages(1)) {
            this.f26331zyhKqkFVO = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f26331zyhKqkFVO = true;
                    this.f26336hKqkFVOX.mo29010EcrQTnpuWeUzy();
                    Thread thread = this.f26335jtfZsNJMlC;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.f26332ZsNJMlCixm.m29020YbLdHgwGPDjtfZsN(null);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            zzabv zzabvVar = this.f26329VOXoBRSAa;
            zzabvVar.getClass();
            zzabvVar.mo29000DjtfZsNJMl(this.f26336hKqkFVOX, jElapsedRealtime, jElapsedRealtime - this.f26333EcrQTnpuWeUz, true);
            this.f26329VOXoBRSAa = null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29009zyhKqkFVOX(int i) throws IOException {
        IOException iOException = this.f26330RSAaY;
        if (iOException != null && this.f26334LdHgwGPDjtfZsNJM > i) {
            throw iOException;
        }
    }
}
