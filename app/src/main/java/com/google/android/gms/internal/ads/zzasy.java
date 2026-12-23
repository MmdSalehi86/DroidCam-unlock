package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzasy extends Thread {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzaso f28332VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public volatile boolean f28333RSAaY = false;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzasx f28334EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzasv f28335LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final BlockingQueue f28336hKqkFVOX;

    public zzasy(BlockingQueue blockingQueue, zzasx zzasxVar, zzaso zzasoVar, zzasv zzasvVar) {
        this.f28336hKqkFVOX = blockingQueue;
        this.f28334EcrQTnpuWeUz = zzasxVar;
        this.f28332VOXoBRSAa = zzasoVar;
        this.f28335LdHgwGPDjtfZsNJM = zzasvVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                m30122EcrQTnpuWeUzy();
            } catch (InterruptedException unused) {
                if (this.f28333RSAaY) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzatq.m30164ixm("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m30122EcrQTnpuWeUzy() {
        zzate zzateVar = (zzate) this.f28336hKqkFVOX.take();
        SystemClock.elapsedRealtime();
        zzateVar.m30134lCixm(3);
        try {
            try {
                zzateVar.m30149oBRSAaY("network-queue-take");
                zzateVar.m30147OXoBRSAaYbL();
                TrafficStats.setThreadStatsTag(zzateVar.m30131RSAaYb());
                zzata zzataVarMo27122zyhKqkFVOX = this.f28334EcrQTnpuWeUz.mo27122zyhKqkFVOX(zzateVar);
                zzateVar.m30149oBRSAaY("network-http-complete");
                if (zzataVarMo27122zyhKqkFVOX.f28343oBRSAaY && zzateVar.m30139sNJMlCixm()) {
                    zzateVar.m30142puWeUzyhK("not-modified");
                    zzateVar.m30145LdHgwGPDjtfZsNJM();
                } else {
                    zzatk zzatkVarMo27142AaYbLdHgwGPDjtfZ = zzateVar.mo27142AaYbLdHgwGPDjtfZ(zzataVarMo27122zyhKqkFVOX);
                    zzateVar.m30149oBRSAaY("network-parse-complete");
                    zzasn zzasnVar = zzatkVarMo27142AaYbLdHgwGPDjtfZ.f28370EcrQTnpuWeUzy;
                    if (zzasnVar != null) {
                        this.f28332VOXoBRSAa.mo30110ixm(zzateVar.m30140qkFVOXoB(), zzasnVar);
                        zzateVar.m30149oBRSAaY("network-cache-written");
                    }
                    zzateVar.m30146xm();
                    this.f28335LdHgwGPDjtfZsNJM.m30119zyhKqkFVOX(zzateVar, zzatkVarMo27142AaYbLdHgwGPDjtfZ, null);
                    zzateVar.m30136RSAaY(zzatkVarMo27142AaYbLdHgwGPDjtfZ);
                }
            } catch (zzatn e) {
                SystemClock.elapsedRealtime();
                this.f28335LdHgwGPDjtfZsNJM.m30118EcrQTnpuWeUzy(zzateVar, e);
                zzateVar.m30145LdHgwGPDjtfZsNJM();
            } catch (Exception e2) {
                zzatq.m30163RSAaYb(e2, "Unhandled exception %s", e2.toString());
                zzatn zzatnVar = new zzatn(e2);
                SystemClock.elapsedRealtime();
                this.f28335LdHgwGPDjtfZsNJM.m30118EcrQTnpuWeUzy(zzateVar, zzatnVar);
                zzateVar.m30145LdHgwGPDjtfZsNJM();
            }
        } finally {
            zzateVar.m30134lCixm(4);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30123zyhKqkFVOX() {
        this.f28333RSAaY = true;
        interrupt();
    }
}
