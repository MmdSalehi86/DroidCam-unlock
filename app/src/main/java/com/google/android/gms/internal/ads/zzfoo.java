package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfoo implements zzbfk {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Map f39622VOXoBRSAa = new HashMap();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f39623RSAaY = false;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Executor f39624EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ScheduledExecutorService f39625hKqkFVOX;

    public zzfoo(ScheduledExecutorService scheduledExecutorService, Executor executor) {
        this.f39625hKqkFVOX = scheduledExecutorService;
        this.f39624EcrQTnpuWeUz = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m35875EcrQTnpuWeUzy() {
        Map map = this.f39622VOXoBRSAa;
        ArrayList arrayList = new ArrayList(map.keySet());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) arrayList.get(i);
            zzfon zzfonVar = (zzfon) map.get(scheduledFuture);
            if (zzfonVar != null && scheduledFuture != null && !scheduledFuture.isDone()) {
                scheduledFuture.cancel(false);
                map.remove(scheduledFuture);
                m35878zyhKqkFVOX(zzfonVar.f39621zyhKqkFVOX, Math.max(0L, zzfonVar.f39618EcrQTnpuWeUzy - com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX()), TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Map m35876RSAaYb() {
        return this.f39622VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzbfk
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public final void mo26916AaYbLdH(boolean z) {
        if (z) {
            this.f39624EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfom
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f39617hKqkFVOX.m35875EcrQTnpuWeUzy();
                }
            });
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ Executor m35877ixm() {
        return this.f39624EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m35878zyhKqkFVOX(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            if (!this.f39623RSAaY) {
                com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30984EcrQTnpuWeUzy(this);
                this.f39623RSAaY = true;
            }
            final zzfon zzfonVar = new zzfon(this, runnable, com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() + timeUnit.toMillis(j));
            ScheduledFuture<?> scheduledFutureSchedule = this.f39625hKqkFVOX.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfol
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfon zzfonVar2;
                    zzfon zzfonVar3 = zzfonVar;
                    zzfoo zzfooVar = zzfonVar3.f39619RSAaYb;
                    synchronized (zzfooVar) {
                        try {
                            ScheduledFuture scheduledFuture = zzfonVar3.f39620ixm;
                            zzfonVar2 = scheduledFuture != null ? (zzfon) zzfooVar.m35876RSAaYb().remove(scheduledFuture) : null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (zzfonVar2 != null) {
                        zzfonVar3.f39619RSAaYb.m35877ixm().execute(zzfonVar3.f39621zyhKqkFVOX);
                    }
                }
            }, j, timeUnit);
            zzfonVar.f39620ixm = scheduledFutureSchedule;
            this.f39622VOXoBRSAa.put(scheduledFutureSchedule, zzfonVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
