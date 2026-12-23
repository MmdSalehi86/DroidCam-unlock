package com.google.android.gms.internal.ads;

import android.os.Process;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzasq extends Thread {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final boolean f28316zyhKqkFVO = zzatq.f28380EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzaso f28317VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public volatile boolean f28318RSAaY = false;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final BlockingQueue f28319EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzatr f28320LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzasv f28321jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final BlockingQueue f28322hKqkFVOX;

    public zzasq(BlockingQueue blockingQueue, BlockingQueue blockingQueue2, zzaso zzasoVar, zzasv zzasvVar) {
        this.f28322hKqkFVOX = blockingQueue;
        this.f28319EcrQTnpuWeUz = blockingQueue2;
        this.f28317VOXoBRSAa = zzasoVar;
        this.f28321jtfZsNJMlC = zzasvVar;
        this.f28320LdHgwGPDjtfZsNJM = new zzatr(this, blockingQueue2, zzasvVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (f28316zyhKqkFVO) {
            zzatq.m30165zyhKqkFVOX("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f28317VOXoBRSAa.zzc();
        while (true) {
            try {
                m30113ixm();
            } catch (InterruptedException unused) {
                if (this.f28318RSAaY) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzatq.m30164ixm("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ BlockingQueue m30112EcrQTnpuWeUzy() {
        return this.f28319EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30114zyhKqkFVOX() {
        this.f28318RSAaY = true;
        interrupt();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m30113ixm() {
        zzate zzateVar = (zzate) this.f28322hKqkFVOX.take();
        zzateVar.m30149oBRSAaY("cache-queue-take");
        zzateVar.m30134lCixm(1);
        try {
            zzateVar.m30147OXoBRSAaYbL();
            zzaso zzasoVar = this.f28317VOXoBRSAa;
            zzasn zzasnVarMo30109EcrQTnpuWeUzy = zzasoVar.mo30109EcrQTnpuWeUzy(zzateVar.m30140qkFVOXoB());
            if (zzasnVarMo30109EcrQTnpuWeUzy == null) {
                zzateVar.m30149oBRSAaY(RUOsaeAVubb.fArWBSClYQAC);
                if (!this.f28320LdHgwGPDjtfZsNJM.m30167ixm(zzateVar)) {
                    this.f28319EcrQTnpuWeUz.put(zzateVar);
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (zzasnVarMo30109EcrQTnpuWeUzy.m30108zyhKqkFVOX(jCurrentTimeMillis)) {
                    zzateVar.m30149oBRSAaY("cache-hit-expired");
                    zzateVar.m30133EcrQTnpuWeU(zzasnVarMo30109EcrQTnpuWeUzy);
                    if (!this.f28320LdHgwGPDjtfZsNJM.m30167ixm(zzateVar)) {
                        this.f28319EcrQTnpuWeUz.put(zzateVar);
                    }
                } else {
                    zzateVar.m30149oBRSAaY("cache-hit");
                    zzatk zzatkVarMo27142AaYbLdHgwGPDjtfZ = zzateVar.mo27142AaYbLdHgwGPDjtfZ(new zzata(zzasnVarMo30109EcrQTnpuWeUzy.f28310zyhKqkFVOX, zzasnVarMo30109EcrQTnpuWeUzy.f28312qkFVOXoBRSAaY));
                    zzateVar.m30149oBRSAaY("cache-hit-parsed");
                    if (!zzatkVarMo27142AaYbLdHgwGPDjtfZ.m30159ixm()) {
                        zzateVar.m30149oBRSAaY("cache-parsing-failed");
                        zzasoVar.mo30111zyhKqkFVOX(zzateVar.m30140qkFVOXoB(), true);
                        zzateVar.m30133EcrQTnpuWeU(null);
                        if (!this.f28320LdHgwGPDjtfZsNJM.m30167ixm(zzateVar)) {
                            this.f28319EcrQTnpuWeUz.put(zzateVar);
                        }
                    } else if (zzasnVarMo30109EcrQTnpuWeUzy.f28311jtfZsNJMlC < jCurrentTimeMillis) {
                        zzateVar.m30149oBRSAaY("cache-hit-refresh-needed");
                        zzateVar.m30133EcrQTnpuWeU(zzasnVarMo30109EcrQTnpuWeUzy);
                        zzatkVarMo27142AaYbLdHgwGPDjtfZ.f28371RSAaYb = true;
                        if (this.f28320LdHgwGPDjtfZsNJM.m30167ixm(zzateVar)) {
                            this.f28321jtfZsNJMlC.m30119zyhKqkFVOX(zzateVar, zzatkVarMo27142AaYbLdHgwGPDjtfZ, null);
                        } else {
                            this.f28321jtfZsNJMlC.m30119zyhKqkFVOX(zzateVar, zzatkVarMo27142AaYbLdHgwGPDjtfZ, new zzasp(this, zzateVar));
                        }
                    } else {
                        this.f28321jtfZsNJMlC.m30119zyhKqkFVOX(zzateVar, zzatkVarMo27142AaYbLdHgwGPDjtfZ, null);
                    }
                }
            }
        } finally {
            zzateVar.m30134lCixm(2);
        }
    }
}
