package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcyi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ScheduledExecutorService f35165EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public volatile boolean f35166RSAaYb = true;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 f35167ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Executor f35168zyhKqkFVOX;

    public zzcyi(Executor executor, ScheduledExecutorService scheduledExecutorService, InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        this.f35168zyhKqkFVOX = executor;
        this.f35165EcrQTnpuWeUzy = scheduledExecutorService;
        this.f35167ixm = interfaceFutureC0647g3;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m33423EcrQTnpuWeUzy() {
        return this.f35166RSAaYb;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m33424RSAaYb() {
        this.f35166RSAaYb = false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m33425ixm(zzhbt zzhbtVar, InterfaceFutureC0647g3 interfaceFutureC0647g3, zzcxt zzcxtVar) {
        if (zzcxtVar != null) {
            zzhbtVar.mo27618EcrQTnpuWeUzy(zzcxtVar);
        }
        return zzhbw.m37800lCixm(interfaceFutureC0647g3, ((Long) zzble.f30638zyhKqkFVOX.m31482oBRSAaY()).longValue(), TimeUnit.MILLISECONDS, this.f35165EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m33426zyhKqkFVOX(zzhbt zzhbtVar) {
        zzhbw.m37812OXoBRSAaYbL(this.f35167ixm, new zzcyc(this, zzhbtVar), this.f35168zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m33427jtfZsNJMlC() {
        zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcyg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35163hKqkFVOX.m33424RSAaYb();
            }
        });
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m33428oBRSAaY(List list, final zzhbt zzhbtVar) {
        if (list == null || list.isEmpty()) {
            this.f35168zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcyh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzhbtVar.mo27619zyhKqkFVOX(new zzeed(3));
                }
            });
            return;
        }
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final InterfaceFutureC0647g3 interfaceFutureC0647g3 = (InterfaceFutureC0647g3) it.next();
            zzhbe zzhbeVar = new zzhbe() { // from class: com.google.android.gms.internal.ads.zzcye
                @Override // com.google.android.gms.internal.ads.zzhbe
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                    zzhbtVar.mo27619zyhKqkFVOX((Throwable) obj);
                    return zzhbw.m37807zyhKqkFVOX(null);
                }
            };
            Executor executor = this.f35168zyhKqkFVOX;
            interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37798fZsNJMl(zzhbw.m37806puWeUzyhK(interfaceFutureC0647g3M37807zyhKqkFVOX, Throwable.class, zzhbeVar, executor), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzcyf
                @Override // com.google.android.gms.internal.ads.zzhbe
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                    return this.f35162zyhKqkFVOX.m33425ixm(zzhbtVar, interfaceFutureC0647g3, (zzcxt) obj);
                }
            }, executor);
        }
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3M37807zyhKqkFVOX, new zzcyd(this, zzhbtVar), this.f35168zyhKqkFVOX);
    }
}
