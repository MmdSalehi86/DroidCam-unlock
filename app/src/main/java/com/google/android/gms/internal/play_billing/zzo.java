package com.google.android.gms.internal.play_billing;

import androidx.media3.database.KFkI.NSeizlmZ;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class zzo implements zzcy {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final Object f47438zyhKqkFVO;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final zzd f47440jtfZsNJMlC;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile zzm f47441VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile zzh f47442EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile Object f47443hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final boolean f47437RSAaY = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final Logger f47439LdHgwGPDjtfZsNJM = Logger.getLogger(zzo.class.getName());

    static {
        zzd zzlVar;
        try {
            zzlVar = new zzj(AtomicReferenceFieldUpdater.newUpdater(zzm.class, Thread.class, "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò"), AtomicReferenceFieldUpdater.newUpdater(zzm.class, zzm.class, "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý"), AtomicReferenceFieldUpdater.newUpdater(zzo.class, zzm.class, "ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã"), AtomicReferenceFieldUpdater.newUpdater(zzo.class, zzh.class, "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz"), AtomicReferenceFieldUpdater.newUpdater(zzo.class, Object.class, "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ"));
            th = null;
        } catch (Throwable th) {
            th = th;
            zzlVar = new zzl();
        }
        Throwable th2 = th;
        f47440jtfZsNJMlC = zzlVar;
        if (th2 != null) {
            f47439LdHgwGPDjtfZsNJM.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f47438zyhKqkFVO = new Object();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m44571EcrQTnpuWeUzy(zzo zzoVar) {
        zzm zzmVar;
        zzd zzdVar;
        zzh zzhVar;
        do {
            zzmVar = zzoVar.f47441VOXoBRSAa;
            zzdVar = f47440jtfZsNJMlC;
        } while (!zzdVar.mo44049oBRSAaY(zzoVar, zzmVar, zzm.f47434ixm));
        while (zzmVar != null) {
            Thread thread = zzmVar.f47436zyhKqkFVOX;
            if (thread != null) {
                zzmVar.f47436zyhKqkFVOX = null;
                LockSupport.unpark(thread);
            }
            zzmVar = zzmVar.f47435EcrQTnpuWeUzy;
        }
        do {
            zzhVar = zzoVar.f47442EcrQTnpuWeUz;
        } while (!zzdVar.mo44047ixm(zzoVar, zzhVar, zzh.f47218RSAaYb));
        zzh zzhVar2 = null;
        while (zzhVar != null) {
            zzh zzhVar3 = zzhVar.f47220ixm;
            zzhVar.f47220ixm = zzhVar2;
            zzhVar2 = zzhVar;
            zzhVar = zzhVar3;
        }
        while (zzhVar2 != null) {
            Runnable runnable = zzhVar2.f47221zyhKqkFVOX;
            zzh zzhVar4 = zzhVar2.f47220ixm;
            if (runnable instanceof zzk) {
                throw null;
            }
            m44573oBRSAaY(runnable, zzhVar2.f47219EcrQTnpuWeUzy);
            zzhVar2 = zzhVar4;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Object m44572qkFVOXoBRSAaY(Object obj) throws ExecutionException {
        if (obj instanceof zze) {
            Throwable th = ((zze) obj).f47054zyhKqkFVOX;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof zzg) {
            throw new ExecutionException(((zzg) obj).f47172zyhKqkFVOX);
        }
        if (obj == f47438zyhKqkFVO) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        zze zzeVar;
        Object obj = this.f47443hKqkFVOX;
        if ((obj instanceof zzk) | (obj == null)) {
            if (f47437RSAaY) {
                zzeVar = new zze(z, new CancellationException("Future.cancel() was called."));
            } else {
                zzeVar = z ? zze.f47052EcrQTnpuWeUzy : zze.f47053ixm;
            }
            while (!f47440jtfZsNJMlC.mo44046RSAaYb(this, obj, zzeVar)) {
                obj = this.f47443hKqkFVOX;
                if (!(obj instanceof zzk)) {
                }
            }
            m44571EcrQTnpuWeUzy(this);
            if (obj instanceof zzk) {
                throw null;
            }
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f47443hKqkFVOX;
        if ((obj2 != null) && (!(obj2 instanceof zzk))) {
            return m44572qkFVOXoBRSAaY(obj2);
        }
        zzm zzmVar = this.f47441VOXoBRSAa;
        zzm zzmVar2 = zzm.f47434ixm;
        if (zzmVar != zzmVar2) {
            zzm zzmVar3 = new zzm();
            do {
                zzd zzdVar = f47440jtfZsNJMlC;
                zzdVar.mo44048zyhKqkFVOX(zzmVar3, zzmVar);
                if (zzdVar.mo44049oBRSAaY(this, zzmVar, zzmVar3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m44577jtfZsNJMlC(zzmVar3);
                            throw new InterruptedException();
                        }
                        obj = this.f47443hKqkFVOX;
                    } while (!((obj != null) & (!(obj instanceof zzk))));
                    return m44572qkFVOXoBRSAaY(obj);
                }
                zzmVar = this.f47441VOXoBRSAa;
            } while (zzmVar != zzmVar2);
        }
        return m44572qkFVOXoBRSAaY(this.f47443hKqkFVOX);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f47443hKqkFVOX instanceof zze;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f47443hKqkFVOX;
        return (obj != null) & (!(obj instanceof zzk));
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f47443hKqkFVOX instanceof zze) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m44574RSAaYb(sb);
        } else {
            try {
                strConcat = mo44576zyhKqkFVOX();
            } catch (RuntimeException e) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strConcat);
                sb.append("]");
            } else if (isDone()) {
                m44574RSAaYb(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m44574RSAaYb(StringBuilder sb) {
        V v;
        boolean z = false;
        while (true) {
            try {
                try {
                    v = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(v == this ? "this future" : String.valueOf(v));
        sb.append("]");
    }

    @Override // com.google.android.gms.internal.play_billing.zzcy
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo44017EcrQTnpuWeU(Runnable runnable, Executor executor) {
        executor.getClass();
        zzh zzhVar = this.f47442EcrQTnpuWeUz;
        zzh zzhVar2 = zzh.f47218RSAaYb;
        if (zzhVar != zzhVar2) {
            zzh zzhVar3 = new zzh(runnable, executor);
            do {
                zzhVar3.f47220ixm = zzhVar;
                if (f47440jtfZsNJMlC.mo44047ixm(this, zzhVar, zzhVar3)) {
                    return;
                } else {
                    zzhVar = this.f47442EcrQTnpuWeUz;
                }
            } while (zzhVar != zzhVar2);
        }
        m44573oBRSAaY(runnable, executor);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean mo44575ixm(Object obj) {
        if (obj == null) {
            obj = f47438zyhKqkFVO;
        }
        if (!f47440jtfZsNJMlC.mo44046RSAaYb(this, null, obj)) {
            return false;
        }
        m44571EcrQTnpuWeUzy(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String mo44576zyhKqkFVOX() {
        if (this.f47443hKqkFVOX instanceof zzk) {
            return "setFuture=[null]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m44577jtfZsNJMlC(zzm zzmVar) {
        zzmVar.f47436zyhKqkFVOX = null;
        while (true) {
            zzm zzmVar2 = this.f47441VOXoBRSAa;
            if (zzmVar2 != zzm.f47434ixm) {
                zzm zzmVar3 = null;
                while (zzmVar2 != null) {
                    zzm zzmVar4 = zzmVar2.f47435EcrQTnpuWeUzy;
                    if (zzmVar2.f47436zyhKqkFVOX != null) {
                        zzmVar3 = zzmVar2;
                    } else if (zzmVar3 != null) {
                        zzmVar3.f47435EcrQTnpuWeUzy = zzmVar4;
                        if (zzmVar3.f47436zyhKqkFVOX == null) {
                        }
                    } else if (!f47440jtfZsNJMlC.mo44049oBRSAaY(this, zzmVar2, zzmVar4)) {
                    }
                    zzmVar2 = zzmVar4;
                }
                return;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m44573oBRSAaY(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f47439LdHgwGPDjtfZsNJM.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", NSeizlmZ.CktTzfFkpr, "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.f47443hKqkFVOX;
            if ((obj != null) & (!(obj instanceof zzk))) {
                return m44572qkFVOXoBRSAaY(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                zzm zzmVar = this.f47441VOXoBRSAa;
                zzm zzmVar2 = zzm.f47434ixm;
                if (zzmVar != zzmVar2) {
                    zzm zzmVar3 = new zzm();
                    z = true;
                    while (true) {
                        zzd zzdVar = f47440jtfZsNJMlC;
                        zzdVar.mo44048zyhKqkFVOX(zzmVar3, zzmVar);
                        if (zzdVar.mo44049oBRSAaY(this, zzmVar, zzmVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f47443hKqkFVOX;
                                    if ((obj2 != null) & (!(obj2 instanceof zzk))) {
                                        return m44572qkFVOXoBRSAaY(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    m44577jtfZsNJMlC(zzmVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m44577jtfZsNJMlC(zzmVar3);
                            break;
                        }
                        zzmVar = this.f47441VOXoBRSAa;
                        if (zzmVar == zzmVar2) {
                        }
                    }
                }
                return m44572qkFVOXoBRSAaY(this.f47443hKqkFVOX);
            }
            z = true;
            while (nanos > 0) {
                Object obj3 = this.f47443hKqkFVOX;
                if ((obj3 != null ? z : false) & (!(obj3 instanceof zzk))) {
                    return m44572qkFVOXoBRSAaY(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j2 = -nanos;
                long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(jConvert);
                if (jConvert != 0 && nanos2 <= 1000) {
                    z = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(strConcat + " for " + string);
        }
        throw new InterruptedException();
    }
}
