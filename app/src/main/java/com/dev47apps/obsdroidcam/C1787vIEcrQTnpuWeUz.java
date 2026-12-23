package com.dev47apps.obsdroidcam;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᮞß㡭v㳗Iᨳó㪆ÊႠÜⰪÆ㮦ª㟱ºⳌEㅅc㶱r㕂îဣQ㪌øᩐTሌnᬠÌ㘡pᑿu㜦WㆨõょeᴧUᲖÈ㛳ÉぁÚ㫰z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1787vIEcrQTnpuWeUz extends AbstractC0070 implements InterfaceC2401wGPDjtfZ {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Executor f21526VOXoBRSAa;

    public C1787vIEcrQTnpuWeUz(Executor executor) {
        this.f21526VOXoBRSAa = executor;
        if (m23462fZsNJMlCixm() instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) m23462fZsNJMlCixm()).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public void close() {
        Executor executorM23462fZsNJMlCixm = m23462fZsNJMlCixm();
        ExecutorService executorService = executorM23462fZsNJMlCixm instanceof ExecutorService ? (ExecutorService) executorM23462fZsNJMlCixm : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1787vIEcrQTnpuWeUz) && ((C1787vIEcrQTnpuWeUz) obj).m23462fZsNJMlCixm() == m23462fZsNJMlCixm();
    }

    public int hashCode() {
        return System.identityHashCode(m23462fZsNJMlCixm());
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    public String toString() {
        return m23462fZsNJMlCixm().toString();
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public Executor m23462fZsNJMlCixm() {
        return this.f21526VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public void mo7140x30d4d93a(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Runnable runnable) {
        try {
            Executor executorM23462fZsNJMlCixm = m23462fZsNJMlCixm();
            AbstractC2459Cixm.m25790zyhKqkFVOX();
            executorM23462fZsNJMlCixm.execute(runnable);
        } catch (RejectedExecutionException e) {
            AbstractC2459Cixm.m25790zyhKqkFVOX();
            m23463qkFVOXoB(interfaceC2263LdHgwGPDjt, e);
            C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy().mo7140x30d4d93a(interfaceC2263LdHgwGPDjt, runnable);
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2401wGPDjtfZ
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public InterfaceC0107 mo17991ZsNJMlCixm(long j, Runnable runnable, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        long j2;
        Runnable runnable2;
        InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt2;
        Executor executorM23462fZsNJMlCixm = m23462fZsNJMlCixm();
        ScheduledFuture scheduledFutureM23464sNJMlC = null;
        ScheduledExecutorService scheduledExecutorService = executorM23462fZsNJMlCixm instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorM23462fZsNJMlCixm : null;
        if (scheduledExecutorService != null) {
            j2 = j;
            runnable2 = runnable;
            interfaceC2263LdHgwGPDjt2 = interfaceC2263LdHgwGPDjt;
            scheduledFutureM23464sNJMlC = m23464sNJMlC(scheduledExecutorService, runnable2, interfaceC2263LdHgwGPDjt2, j2);
        } else {
            j2 = j;
            runnable2 = runnable;
            interfaceC2263LdHgwGPDjt2 = interfaceC2263LdHgwGPDjt;
        }
        return scheduledFutureM23464sNJMlC != null ? new OXoBRSAaYbLdHg(scheduledFutureM23464sNJMlC) : RunnableC0087.f22499lCixm.mo17991ZsNJMlCixm(j2, runnable2, interfaceC2263LdHgwGPDjt2);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m23463qkFVOXoB(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, RejectedExecutionException rejectedExecutionException) {
        AbstractC1272u0.m21553ixm(interfaceC2263LdHgwGPDjt, AbstractC1984EcrQTnpuWeUzy.m24365zyhKqkFVOX("The task was rejected", rejectedExecutionException));
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2401wGPDjtfZ
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public void mo17993YbLdHgw(long j, crQTnpuWeUz crqtnpuweuz) {
        long j2;
        Executor executorM23462fZsNJMlCixm = m23462fZsNJMlCixm();
        ScheduledFuture scheduledFutureM23464sNJMlC = null;
        ScheduledExecutorService scheduledExecutorService = executorM23462fZsNJMlCixm instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorM23462fZsNJMlCixm : null;
        if (scheduledExecutorService != null) {
            j2 = j;
            scheduledFutureM23464sNJMlC = m23464sNJMlC(scheduledExecutorService, new RunnableC0259Kf(this, crqtnpuweuz), crqtnpuweuz.getContext(), j2);
        } else {
            j2 = j;
        }
        if (scheduledFutureM23464sNJMlC != null) {
            AaYbLdHgwGPDjtfZs.m24870ixm(crqtnpuweuz, new C2056kFVOXoBRSAaYb(scheduledFutureM23464sNJMlC));
        } else {
            RunnableC0087.f22499lCixm.mo17993YbLdHgw(j2, crqtnpuweuz);
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final ScheduledFuture m23464sNJMlC(ScheduledExecutorService scheduledExecutorService, Runnable runnable, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            m23463qkFVOXoB(interfaceC2263LdHgwGPDjt, e);
            return null;
        }
    }
}
