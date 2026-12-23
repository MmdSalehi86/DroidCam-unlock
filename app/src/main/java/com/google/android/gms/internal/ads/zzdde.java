package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdde extends zzdip implements zzdcv {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public ScheduledFuture f35455VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f35456RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ScheduledExecutorService f35457EcrQTnpuWeUz;

    public zzdde(zzdda zzddaVar, Set set, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        super(set);
        this.f35456RSAaY = false;
        this.f35457EcrQTnpuWeUz = scheduledExecutorService;
        super.m33687xad4fce11(zzddaVar, executor);
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final void m33608GPDjtfZsNJ() {
        this.f35455VOXoBRSAa = this.f35457EcrQTnpuWeUz.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzddc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35453hKqkFVOX.m33609RSAaYb();
            }
        }, ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29573xe3b00cb3)).intValue(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m33609RSAaYb() {
        synchronized (this) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Timeout waiting for show call succeed to be called.");
            mo33603ixm(new zzdnn("Timeout for show call succeed."));
            this.f35456RSAaY = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public final void mo33602XoBRSAaYbLdH(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzddd
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                ((zzdcv) obj).mo33602XoBRSAaYbLdH(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo33603ixm(final zzdnn zzdnnVar) {
        if (this.f35456RSAaY) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f35455VOXoBRSAa;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzddb
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                ((zzdcv) obj).mo33603ixm(zzdnnVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo33604ixm() {
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdcw
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                ((zzdcv) obj).mo33604ixm();
            }
        });
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m33610zyhKqkFVOX() {
        ScheduledFuture scheduledFuture = this.f35455VOXoBRSAa;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }
}
