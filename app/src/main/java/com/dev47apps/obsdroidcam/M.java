package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class M extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final Runnable f17248EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final Runnable f17249hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.M$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final M f17250hKqkFVOX;

        public String toString() {
            return this.f17250hKqkFVOX.toString();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m18103EcrQTnpuWeUzy(Thread thread) {
            super.setExclusiveOwnerThread(thread);
        }

        public EcrQTnpuWeUzy(M m) {
            this.f17250hKqkFVOX = m;
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    static {
        f17249hKqkFVOX = new ixm();
        f17248EcrQTnpuWeUz = new ixm();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo18101oBRSAaY = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo18096RSAaYb = mo18096RSAaYb();
            if (!zMo18096RSAaYb) {
                try {
                    objMo18101oBRSAaY = mo18101oBRSAaY();
                } catch (Throwable th) {
                    try {
                        AbstractC0887lc.m20697zyhKqkFVOX(th);
                        if (!compareAndSet(threadCurrentThread, f17249hKqkFVOX)) {
                            m18100qkFVOXoBRSAaY(threadCurrentThread);
                        }
                        if (zMo18096RSAaYb) {
                            return;
                        }
                        mo18098zyhKqkFVOX(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, f17249hKqkFVOX)) {
                            m18100qkFVOXoBRSAaY(threadCurrentThread);
                        }
                        if (!zMo18096RSAaYb) {
                            mo18095EcrQTnpuWeUzy(AbstractC0206Ea.m17320zyhKqkFVOX(null));
                        }
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, f17249hKqkFVOX)) {
                m18100qkFVOXoBRSAaY(threadCurrentThread);
            }
            if (zMo18096RSAaYb) {
                return;
            }
            mo18095EcrQTnpuWeUzy(AbstractC0206Ea.m17320zyhKqkFVOX(objMo18101oBRSAaY));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f17249hKqkFVOX) {
            str = "running=[DONE]";
        } else if (runnable instanceof EcrQTnpuWeUzy) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + mo18099jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract void mo18095EcrQTnpuWeUzy(Object obj);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract boolean mo18096RSAaYb();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m18097ixm() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy();
            ecrQTnpuWeUzy.m18103EcrQTnpuWeUzy(Thread.currentThread());
            if (compareAndSet(runnable, ecrQTnpuWeUzy)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(f17249hKqkFVOX)) == f17248EcrQTnpuWeUz) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public abstract void mo18098zyhKqkFVOX(Throwable th);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract String mo18099jtfZsNJMlC();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m18100qkFVOXoBRSAaY(Thread thread) {
        Runnable runnable = (Runnable) get();
        EcrQTnpuWeUzy ecrQTnpuWeUzy = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof EcrQTnpuWeUzy;
            if (!z2 && runnable != f17248EcrQTnpuWeUz) {
                break;
            }
            if (z2) {
                ecrQTnpuWeUzy = (EcrQTnpuWeUzy) runnable;
            }
            i++;
            if (i > 1000) {
                Runnable runnable2 = f17248EcrQTnpuWeUz;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z = Thread.interrupted() || z;
                    LockSupport.park(ecrQTnpuWeUzy);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract Object mo18101oBRSAaY();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.M$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm implements Runnable {
        public ixm() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }
}
