package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcus implements zzbfk {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public ScheduledFuture f34922VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Clock f34925EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ScheduledExecutorService f34928hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f34923RSAaY = -1;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f34926LdHgwGPDjtfZsNJM = -1;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Runnable f34927jtfZsNJMlC = null;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f34924zyhKqkFVO = false;

    public zzcus(ScheduledExecutorService scheduledExecutorService, Clock clock) {
        this.f34928hKqkFVOX = scheduledExecutorService;
        this.f34925EcrQTnpuWeUz = clock;
        com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30984EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m33274EcrQTnpuWeUzy() {
        try {
            if (this.f34924zyhKqkFVO) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f34922VOXoBRSAa;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                this.f34926LdHgwGPDjtfZsNJM = -1L;
            } else {
                this.f34922VOXoBRSAa.cancel(true);
                this.f34926LdHgwGPDjtfZsNJM = this.f34923RSAaY - this.f34925EcrQTnpuWeUz.mo28735EcrQTnpuWeUzy();
            }
            this.f34924zyhKqkFVO = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfk
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public final void mo26916AaYbLdH(boolean z) {
        if (z) {
            m33275ixm();
        } else {
            m33274EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m33275ixm() {
        ScheduledFuture scheduledFuture;
        try {
            if (this.f34924zyhKqkFVO) {
                if (this.f34926LdHgwGPDjtfZsNJM > 0 && (scheduledFuture = this.f34922VOXoBRSAa) != null && scheduledFuture.isCancelled()) {
                    this.f34922VOXoBRSAa = this.f34928hKqkFVOX.schedule(this.f34927jtfZsNJMlC, this.f34926LdHgwGPDjtfZsNJM, TimeUnit.MILLISECONDS);
                }
                this.f34924zyhKqkFVO = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m33276zyhKqkFVOX(int i, Runnable runnable) {
        this.f34927jtfZsNJMlC = runnable;
        long j = i;
        this.f34923RSAaY = this.f34925EcrQTnpuWeUz.mo28735EcrQTnpuWeUzy() + j;
        this.f34922VOXoBRSAa = this.f34928hKqkFVOX.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
