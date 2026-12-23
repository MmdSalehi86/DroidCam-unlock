package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdbk implements zzdcr, zzdkd, zzdht, zzddh, zzbeq {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzfkf f35337VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final ScheduledExecutorService f35338RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ScheduledFuture f35339zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final String f35340ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzdfk f35341EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Executor f35342LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzddj f35344hKqkFVOX;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzhcp f35343jtfZsNJMlC = zzhcp.m37831LdHgwGPDjtfZsNJM();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final AtomicBoolean f35336lCixm = new AtomicBoolean();

    public zzdbk(zzddj zzddjVar, zzfkf zzfkfVar, ScheduledExecutorService scheduledExecutorService, Executor executor, String str, zzdfk zzdfkVar) {
        this.f35344hKqkFVOX = zzddjVar;
        this.f35337VOXoBRSAa = zzfkfVar;
        this.f35338RSAaY = scheduledExecutorService;
        this.f35342LdHgwGPDjtfZsNJM = executor;
        this.f35340ZsNJMlCixm = str;
        this.f35341EcrQTnpuWeUz = zzdfkVar;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private final boolean m33531qkFVOXoBRSAaY() {
        return this.f35340ZsNJMlCixm.equals("com.google.ads.mediation.admob.AdMobAdapter");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzddj m33532EcrQTnpuWeUzy() {
        return this.f35344hKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzdht
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final void mo33384lCixm() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo33212RSAaYb() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo33213qkFVOXoB(zzcbp zzcbpVar, String str, String str2) {
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo33214ixm() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo33215ixm() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m33533zyhKqkFVOX() {
        synchronized (this) {
            try {
                zzhcp zzhcpVar = this.f35343jtfZsNJMlC;
                if (zzhcpVar.isDone()) {
                    return;
                }
                zzhcpVar.mo36787fZsNJMl(Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final void mo33216LdHgwGPDjtfZsNJM() {
        zzfkf zzfkfVar = this.f35337VOXoBRSAa;
        if (zzfkfVar.f39360oBRSAaY == 3) {
            return;
        }
        int i = zzfkfVar.f39365tfZsNJMlCixm;
        if (i == 0 || i == 1) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29793ixm)).booleanValue() && m33531qkFVOXoBRSAaY()) {
                return;
            }
            this.f35344hKqkFVOX.m33614zyhKqkFVOX();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddh
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final synchronized void mo33234zyhKq(com.google.android.gms.ads.internal.client.zze zzeVar) {
        try {
            zzhcp zzhcpVar = this.f35343jtfZsNJMlC;
            if (zzhcpVar.isDone()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f35339zyhKqkFVO;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            zzhcpVar.mo36788YbLdHgwGPDjtfZsN(new Exception());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdkd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo33534jtfZsNJMlC() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final void mo33217xm() {
    }

    @Override // com.google.android.gms.internal.ads.zzdkd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo33535oBRSAaY() {
        zzfkf zzfkfVar = this.f35337VOXoBRSAa;
        int i = zzfkfVar.f39360oBRSAaY;
        if (i == 3) {
            return;
        }
        if (i == 4) {
            this.f35341EcrQTnpuWeUz.m33648zyhKqkFVOX();
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29633oBRSAaYb)).booleanValue() && zzfkfVar.f39365tfZsNJMlCixm == 2) {
            int i2 = zzfkfVar.f39359zyhKqkFVOX;
            if (i2 == 0) {
                this.f35344hKqkFVOX.m33614zyhKqkFVOX();
            } else {
                zzhbw.m37812OXoBRSAaYbL(this.f35343jtfZsNJMlC, new zzdbi(this), this.f35342LdHgwGPDjtfZsNJM);
                this.f35339zyhKqkFVO = this.f35338RSAaY.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdbj
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f35335hKqkFVOX.m33533zyhKqkFVOX();
                    }
                }, i2, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbeq
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final void mo30929fZsNJMl(zzbep zzbepVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29793ixm)).booleanValue() && m33531qkFVOXoBRSAaY() && zzbepVar.f29171fZsNJMl && this.f35336lCixm.compareAndSet(false, true) && this.f35337VOXoBRSAa.f39360oBRSAaY != 3) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Full screen 1px impression occurred");
            this.f35344hKqkFVOX.m33614zyhKqkFVOX();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdht
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final synchronized void mo33385hKqkFVOX() {
        if (this.f35337VOXoBRSAa.f39360oBRSAaY == 4) {
            this.f35344hKqkFVOX.m33614zyhKqkFVOX();
            return;
        }
        zzhcp zzhcpVar = this.f35343jtfZsNJMlC;
        if (zzhcpVar.isDone()) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f35339zyhKqkFVO;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        zzhcpVar.mo36787fZsNJMl(Boolean.TRUE);
    }
}
