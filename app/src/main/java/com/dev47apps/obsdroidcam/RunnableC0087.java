package com.dev47apps.obsdroidcam;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㒵ë㠺イ㻉㛏ⴐᚢᅊⰽᦽᤗ㓎㮞, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC0087 extends aYbLdHgwGPDjtfZsNJ implements Runnable {
    public static volatile Thread _thread;
    public static volatile int debugStatus;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final RunnableC0087 f22499lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final long f22500ZsNJMlCixm;

    static {
        Long l;
        RunnableC0087 runnableC0087 = new RunnableC0087();
        f22499lCixm = runnableC0087;
        AbstractC1954hKqkFVOX.m24213Cixm(runnableC0087, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f22500ZsNJMlCixm = timeUnit.toNanos(l.longValue());
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM23190kFVOXoB;
        C0942mm.f19545zyhKqkFVOX.m20804RSAaYb(this);
        AbstractC2459Cixm.m25790zyhKqkFVOX();
        try {
            if (!m24721sNJMlCi()) {
                if (zM23190kFVOXoB) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo23189LdHgwGPDj = mo23189LdHgwGPDj();
                if (jMo23189LdHgwGPDj == Long.MAX_VALUE) {
                    AbstractC2459Cixm.m25790zyhKqkFVOX();
                    long jNanoTime = System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = f22500ZsNJMlCixm + jNanoTime;
                    }
                    long j2 = j - jNanoTime;
                    if (j2 <= 0) {
                        if (zM23190kFVOXoB) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jMo23189LdHgwGPDj = AbstractC0218Fe.m17460oBRSAaY(jMo23189LdHgwGPDj, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jMo23189LdHgwGPDj > 0) {
                    if (m24722DjtfZsNJ()) {
                        if (zM23190kFVOXoB) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        AbstractC2459Cixm.m25790zyhKqkFVOX();
                        LockSupport.parkNanos(this, jMo23189LdHgwGPDj);
                    }
                }
            }
        } finally {
            _thread = null;
            m24716sNJMl();
            AbstractC2459Cixm.m25790zyhKqkFVOX();
            if (!m23190kFVOXoB()) {
                mo24718puWeUzyh();
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.aYbLdHgwGPDjtfZsNJ, com.dev47apps.obsdroidcam.AbstractC1954hKqkFVOX
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    public String toString() {
        return "DefaultExecutor";
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final synchronized void m24716sNJMl() {
        if (m24722DjtfZsNJ()) {
            debugStatus = 3;
            m23198npuWeUzy();
            N.m18267RSAaYb(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2560RSAaYbLdHgwGPDjt
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public void mo24717fZsNJMlCix(long j, aYbLdHgwGPDjtfZsNJ.ixm ixmVar) {
        m24723OXoBRSAaYbLdHg();
    }

    @Override // com.dev47apps.obsdroidcam.aYbLdHgwGPDjtfZsNJ
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public void mo23191JMlC(Runnable runnable) {
        if (m24720sNJMlCixm()) {
            m24723OXoBRSAaYbLdHg();
        }
        super.mo23191JMlC(runnable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2560RSAaYbLdHgwGPDjt
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public Thread mo24718puWeUzyh() {
        Thread thread = _thread;
        return thread == null ? m24719NJMlC() : thread;
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final synchronized Thread m24719NJMlC() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f22499lCixm.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    @Override // com.dev47apps.obsdroidcam.aYbLdHgwGPDjtfZsNJ, com.dev47apps.obsdroidcam.InterfaceC2401wGPDjtfZ
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public InterfaceC0107 mo17991ZsNJMlCixm(long j, Runnable runnable, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        return m23196RSAaYbLdHgwGPDjt(j, runnable);
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final boolean m24720sNJMlCixm() {
        return debugStatus == 4;
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final synchronized boolean m24721sNJMlCi() {
        if (m24722DjtfZsNJ()) {
            return false;
        }
        debugStatus = 1;
        N.m18267RSAaYb(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final boolean m24722DjtfZsNJ() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final void m24723OXoBRSAaYbLdHg() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }
}
