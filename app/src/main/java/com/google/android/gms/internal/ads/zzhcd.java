package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhcd extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final Runnable f42085hKqkFVOX = new zzhcc(null);

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final Runnable f42084EcrQTnpuWeUz = new zzhcc(null);

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo37785zyhKqkFVOX = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo37786RSAaYb = mo37786RSAaYb();
            if (!zMo37786RSAaYb) {
                try {
                    objMo37785zyhKqkFVOX = mo37785zyhKqkFVOX();
                } catch (Throwable th) {
                    try {
                        zzhco.m37830zyhKqkFVOX(th);
                        if (!compareAndSet(threadCurrentThread, f42085hKqkFVOX)) {
                            m37816EcrQTnpuWeUzy(threadCurrentThread);
                        }
                        mo37788jtfZsNJMlC(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, f42085hKqkFVOX)) {
                            m37816EcrQTnpuWeUzy(threadCurrentThread);
                        }
                        mo37789oBRSAaY(null);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, f42085hKqkFVOX)) {
                m37816EcrQTnpuWeUzy(threadCurrentThread);
            }
            if (zMo37786RSAaYb) {
                return;
            }
            mo37789oBRSAaY(objMo37785zyhKqkFVOX);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = (Runnable) get();
        if (runnable == f42085hKqkFVOX) {
            string = "running=[DONE]";
        } else if (runnable instanceof zzhcb) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 21);
            sb.append("running=[RUNNING ON ");
            sb.append(name);
            sb.append("]");
            string = sb.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String strMo37783ixm = mo37783ixm();
        StringBuilder sb2 = new StringBuilder(string.length() + 2 + String.valueOf(strMo37783ixm).length());
        sb2.append(string);
        sb2.append(", ");
        sb2.append(strMo37783ixm);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m37816EcrQTnpuWeUzy(Thread thread) {
        Runnable runnable = (Runnable) get();
        zzhcb zzhcbVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            if (!(runnable instanceof zzhcb)) {
                if (runnable != f42084EcrQTnpuWeUz) {
                    break;
                }
            } else {
                zzhcbVar = (zzhcb) runnable;
            }
            i++;
            if (i > 1000) {
                Runnable runnable2 = f42084EcrQTnpuWeUz;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z = Thread.interrupted() || z;
                    LockSupport.park(zzhcbVar);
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

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract boolean mo37786RSAaYb();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract String mo37783ixm();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract Object mo37785zyhKqkFVOX();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract void mo37788jtfZsNJMlC(Throwable th);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m37817qkFVOXoBRSAaY() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            zzhcb zzhcbVar = new zzhcb(this, null);
            zzhcbVar.m37815zyhKqkFVOX(Thread.currentThread());
            if (compareAndSet(runnable, zzhcbVar)) {
                try {
                    ((Thread) runnable).interrupt();
                    if (((Runnable) getAndSet(f42085hKqkFVOX)) == f42084EcrQTnpuWeUz) {
                    }
                } finally {
                    if (((Runnable) getAndSet(f42085hKqkFVOX)) == f42084EcrQTnpuWeUz) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public abstract void mo37789oBRSAaY(Object obj);
}
