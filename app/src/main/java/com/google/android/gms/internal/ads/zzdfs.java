package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdfs extends zzdip {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public long f35522lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ScheduledFuture f35523EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Clock f35524VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzdzl f35525RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public long f35526zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f35527ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public ScheduledFuture f35528Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ScheduledExecutorService f35529EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f35530LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f35531jtfZsNJMlC;

    public zzdfs(ScheduledExecutorService scheduledExecutorService, Clock clock, zzdzl zzdzlVar) {
        super(Collections.EMPTY_SET);
        this.f35530LdHgwGPDjtfZsNJM = -1L;
        this.f35531jtfZsNJMlC = -1L;
        this.f35526zyhKqkFVO = -1L;
        this.f35522lCixm = -1L;
        this.f35527ZsNJMlCixm = false;
        this.f35529EcrQTnpuWeUz = scheduledExecutorService;
        this.f35524VOXoBRSAa = clock;
        this.f35525RSAaY = zzdzlVar;
    }

    public final synchronized void zzc() {
        this.f35527ZsNJMlCixm = false;
        m33655Cixm(0L);
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final synchronized void m33652GPDjtfZsNJ() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        try {
            if (this.f35527ZsNJMlCixm) {
                if (this.f35526zyhKqkFVO > 0 && (scheduledFuture2 = this.f35523EcrQTnpuWeU) != null && scheduledFuture2.isCancelled()) {
                    m33655Cixm(this.f35526zyhKqkFVO);
                }
                if (this.f35522lCixm > 0 && (scheduledFuture = this.f35528Cixm) != null && scheduledFuture.isCancelled()) {
                    m33653sNJMlCixm(this.f35522lCixm);
                }
                this.f35527ZsNJMlCixm = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public final synchronized void m33653sNJMlCixm(long j) {
        try {
            ScheduledFuture scheduledFuture = this.f35528Cixm;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.f35528Cixm.cancel(false);
            }
            this.f35531jtfZsNJMlC = this.f35524VOXoBRSAa.mo28735EcrQTnpuWeUzy() + j;
            this.f35528Cixm = this.f35529EcrQTnpuWeUz.schedule(new zzdfr(this, null), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m33654zyhKqkFVOX() {
        try {
            if (this.f35527ZsNJMlCixm) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f35523EcrQTnpuWeU;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                this.f35526zyhKqkFVO = -1L;
            } else {
                this.f35523EcrQTnpuWeU.cancel(false);
                this.f35526zyhKqkFVO = this.f35530LdHgwGPDjtfZsNJM - this.f35524VOXoBRSAa.mo28735EcrQTnpuWeUzy();
            }
            ScheduledFuture scheduledFuture2 = this.f35528Cixm;
            if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
                this.f35522lCixm = -1L;
            } else {
                this.f35528Cixm.cancel(false);
                this.f35522lCixm = this.f35531jtfZsNJMlC - this.f35524VOXoBRSAa.mo28735EcrQTnpuWeUzy();
            }
            this.f35527ZsNJMlCixm = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public final synchronized void m33655Cixm(long j) {
        try {
            ScheduledFuture scheduledFuture = this.f35523EcrQTnpuWeU;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.f35523EcrQTnpuWeU.cancel(false);
            }
            this.f35530LdHgwGPDjtfZsNJM = this.f35524VOXoBRSAa.mo28735EcrQTnpuWeUzy() + j;
            this.f35523EcrQTnpuWeU = this.f35529EcrQTnpuWeUz.schedule(new zzdfq(this, null), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public final synchronized void m33656fZsNJMlCixm(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 28);
        sb.append("In scheduleShowRefreshedAd: ");
        sb.append(i);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
        if (i > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i);
            if (this.f35527ZsNJMlCixm) {
                long j = this.f35522lCixm;
                if (j <= 0 || millis >= j) {
                    millis = j;
                }
                this.f35522lCixm = millis;
                return;
            }
            long jMo28735EcrQTnpuWeUzy = this.f35524VOXoBRSAa.mo28735EcrQTnpuWeUzy();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29816XoBRSAaYb)).booleanValue()) {
                if (jMo28735EcrQTnpuWeUzy == this.f35531jtfZsNJMlC) {
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("In scheduleShowRefreshedAd: currentTimeMs = scheduledShowTimeMs");
                }
                long j2 = this.f35531jtfZsNJMlC;
                if (jMo28735EcrQTnpuWeUzy >= j2 || j2 - jMo28735EcrQTnpuWeUzy > millis) {
                    m33653sNJMlCixm(millis);
                }
            } else {
                long j3 = this.f35531jtfZsNJMlC;
                if (jMo28735EcrQTnpuWeUzy > j3 || j3 - jMo28735EcrQTnpuWeUzy > millis) {
                    m33653sNJMlCixm(millis);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public final synchronized void m33657hKqkFVOX(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
        sb.append("In scheduleRefresh: ");
        sb.append(i);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
        if (i > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i);
            if (this.f35527ZsNJMlCixm) {
                long j = this.f35526zyhKqkFVO;
                if (j <= 0 || millis >= j) {
                    millis = j;
                }
                this.f35526zyhKqkFVO = millis;
                return;
            }
            long jMo28735EcrQTnpuWeUzy = this.f35524VOXoBRSAa.mo28735EcrQTnpuWeUzy();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29816XoBRSAaYb)).booleanValue()) {
                long j2 = this.f35530LdHgwGPDjtfZsNJM;
                if (jMo28735EcrQTnpuWeUzy >= j2 || j2 - jMo28735EcrQTnpuWeUzy > millis) {
                    m33655Cixm(millis);
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30202m)).booleanValue()) {
                        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f35525RSAaY.m34439zyhKqkFVOX();
                        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "rtnc");
                        zzdzkVarM34439zyhKqkFVOX.m34433jtfZsNJMlC();
                    }
                }
            } else {
                long j3 = this.f35530LdHgwGPDjtfZsNJM;
                if (jMo28735EcrQTnpuWeUzy > j3 || j3 - jMo28735EcrQTnpuWeUzy > millis) {
                    m33655Cixm(millis);
                }
            }
        }
    }
}
