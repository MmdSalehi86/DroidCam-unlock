package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzhap<V> extends zzhaq<V> {

    final class zza {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final zza f42011RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final zza f42012ixm;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Throwable f42013EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f42014zyhKqkFVOX;

        static {
            if (zzhaq.f42026jtfZsNJMlC) {
                f42011RSAaYb = null;
                f42012ixm = null;
            } else {
                f42011RSAaYb = new zza(false, null);
                f42012ixm = new zza(true, null);
            }
        }

        public zza(boolean z, Throwable th) {
            this.f42014zyhKqkFVOX = z;
            this.f42013EcrQTnpuWeUzy = th;
        }
    }

    final class zzb<V> implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final InterfaceFutureC0647g3 f42015EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final zzhap f42016hKqkFVOX;

        public zzb(zzhap zzhapVar, InterfaceFutureC0647g3 interfaceFutureC0647g3) {
            this.f42016hKqkFVOX = zzhapVar;
            this.f42015EcrQTnpuWeUz = interfaceFutureC0647g3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f42016hKqkFVOX.f42029hKqkFVOX != this) {
                return;
            }
            if (zzhaq.m37747oBRSAaY(this.f42016hKqkFVOX, this, zzhap.m37734RSAaYbLdHgwGP(this.f42015EcrQTnpuWeUz))) {
                zzhap.m37735EcrQTnpuWeUz(this.f42016hKqkFVOX, false);
            }
        }
    }

    final class zzc {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final zzc f42017EcrQTnpuWeUzy = new zzc(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.android.gms.internal.ads.zzhap.zzc.1
            {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Throwable f42018zyhKqkFVOX;

        public zzc(Throwable th) {
            th.getClass();
            this.f42018zyhKqkFVOX = th;
        }
    }

    final class zzd {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final zzd f42019RSAaYb = new zzd();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Executor f42020EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public zzd f42021ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Runnable f42022zyhKqkFVOX;

        public zzd() {
            this.f42022zyhKqkFVOX = null;
            this.f42020EcrQTnpuWeUzy = null;
        }

        public zzd(Runnable runnable, Executor executor) {
            this.f42022zyhKqkFVOX = runnable;
            this.f42020EcrQTnpuWeUzy = executor;
        }
    }

    interface zze<V> extends InterfaceFutureC0647g3 {
    }

    abstract class zzf<V> extends zzhap<V> implements zze<V> {
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static void m37732RSAaY(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger loggerM37818zyhKqkFVOX = zzhaq.f42025LdHgwGPDjtfZsNJM.m37818zyhKqkFVOX();
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb.append("RuntimeException while executing runnable ");
            sb.append(strValueOf);
            sb.append(" with executor ");
            sb.append(strValueOf2);
            loggerM37818zyhKqkFVOX.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", sb.toString(), (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static boolean m37733DjtfZsNJMl(Object obj) {
        return !(obj instanceof zzb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Object m37734RSAaYbLdHgwGP(InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        Throwable thMo37744zyhKqkFVOX;
        if (interfaceFutureC0647g3 instanceof zze) {
            Object zzaVar = ((zzhap) interfaceFutureC0647g3).f42029hKqkFVOX;
            if (zzaVar instanceof zza) {
                zza zzaVar2 = (zza) zzaVar;
                if (zzaVar2.f42014zyhKqkFVOX) {
                    Throwable th = zzaVar2.f42013EcrQTnpuWeUzy;
                    zzaVar = th != null ? new zza(false, th) : zza.f42011RSAaYb;
                }
            }
            Objects.requireNonNull(zzaVar);
            return zzaVar;
        }
        if ((interfaceFutureC0647g3 instanceof zzhcy) && (thMo37744zyhKqkFVOX = ((zzhcy) interfaceFutureC0647g3).mo37744zyhKqkFVOX()) != null) {
            return new zzc(thMo37744zyhKqkFVOX);
        }
        boolean zIsCancelled = interfaceFutureC0647g3.isCancelled();
        if ((!zzhaq.f42026jtfZsNJMlC) && zIsCancelled) {
            zza zzaVar3 = zza.f42011RSAaYb;
            Objects.requireNonNull(zzaVar3);
            return zzaVar3;
        }
        try {
            Object objM37738zyhKqkFVOX = m37738zyhKqkFVOX(interfaceFutureC0647g3);
            if (!zIsCancelled) {
                return objM37738zyhKqkFVOX == null ? zzhaq.f42023RSAaY : objM37738zyhKqkFVOX;
            }
            String strValueOf = String.valueOf(interfaceFutureC0647g3);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 84);
            sb.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb.append(strValueOf);
            return new zza(false, new IllegalArgumentException(sb.toString()));
        } catch (Error | Exception e) {
            return new zzc(e);
        } catch (CancellationException e2) {
            return !zIsCancelled ? new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC0647g3)), e2)) : new zza(false, e2);
        } catch (ExecutionException e3) {
            return zIsCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC0647g3)), e3)) : new zzc(e3.getCause());
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static void m37735EcrQTnpuWeUz(zzhap zzhapVar, boolean z) {
        zzd zzdVar = null;
        while (true) {
            zzhapVar.m37752jtfZsNJMlC();
            if (z) {
                zzhapVar.mo37743ixm();
            }
            zzhapVar.mo36786DjtfZs();
            zzd zzdVar2 = zzdVar;
            zzd zzdVarM37749RSAaYb = zzhapVar.m37749RSAaYb(zzd.f42019RSAaYb);
            zzd zzdVar3 = zzdVar2;
            while (zzdVarM37749RSAaYb != null) {
                zzd zzdVar4 = zzdVarM37749RSAaYb.f42021ixm;
                zzdVarM37749RSAaYb.f42021ixm = zzdVar3;
                zzdVar3 = zzdVarM37749RSAaYb;
                zzdVarM37749RSAaYb = zzdVar4;
            }
            while (zzdVar3 != null) {
                Runnable runnable = zzdVar3.f42022zyhKqkFVOX;
                zzdVar = zzdVar3.f42021ixm;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof zzb) {
                    zzb zzbVar = (zzb) runnable2;
                    zzhapVar = zzbVar.f42016hKqkFVOX;
                    if (zzhapVar.f42029hKqkFVOX == zzbVar && zzhaq.m37747oBRSAaY(zzhapVar, zzbVar, m37734RSAaYbLdHgwGP(zzbVar.f42015EcrQTnpuWeUz))) {
                        z = false;
                    }
                } else {
                    Executor executor = zzdVar3.f42020EcrQTnpuWeUzy;
                    Objects.requireNonNull(executor);
                    m37732RSAaY(runnable2, executor);
                }
                zzdVar3 = zzdVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static Object m37737OXoBRSAaYbL(Object obj) throws ExecutionException {
        if (obj instanceof zza) {
            Throwable th = ((zza) obj).f42013EcrQTnpuWeUzy;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof zzc) {
            throw new ExecutionException(((zzc) obj).f42018zyhKqkFVOX);
        }
        if (obj == zzhaq.f42023RSAaY) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static Object m37738zyhKqkFVOX(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        zza zzaVar;
        Object obj = this.f42029hKqkFVOX;
        if (!(obj instanceof zzb) && !(obj == null)) {
            return false;
        }
        if (zzhaq.f42026jtfZsNJMlC) {
            zzaVar = new zza(z, new CancellationException("Future.cancel() was called."));
        } else {
            zzaVar = z ? zza.f42012ixm : zza.f42011RSAaYb;
            Objects.requireNonNull(zzaVar);
        }
        zzhap<V> zzhapVar = this;
        boolean z2 = false;
        while (true) {
            if (zzhaq.m37747oBRSAaY(zzhapVar, obj, zzaVar)) {
                m37735EcrQTnpuWeUz(zzhapVar, z);
                if (obj instanceof zzb) {
                    InterfaceFutureC0647g3 interfaceFutureC0647g3 = ((zzb) obj).f42015EcrQTnpuWeUz;
                    if (interfaceFutureC0647g3 instanceof zze) {
                        zzhapVar = (zzhap) interfaceFutureC0647g3;
                        obj = zzhapVar.f42029hKqkFVOX;
                        if (!(obj == null) && !(obj instanceof zzb)) {
                            return true;
                        }
                        z2 = true;
                    } else {
                        interfaceFutureC0647g3.cancel(z);
                    }
                }
                return true;
            }
            obj = zzhapVar.f42029hKqkFVOX;
            if (m37733DjtfZsNJMl(obj)) {
                return z2;
            }
        }
    }

    public final Throwable exceptionNow() {
        Object obj = this.f42029hKqkFVOX;
        if (obj instanceof zzc) {
            return ((zzc) obj).f42018zyhKqkFVOX;
        }
        if ((obj == null) || (obj instanceof zzb)) {
            throw new IllegalStateException("Task has not completed");
        }
        if (obj instanceof zza) {
            throw new IllegalStateException("Task was cancelled");
        }
        throw new IllegalStateException("Task completed with a result");
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return m37751puWeUzyhK();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f42029hKqkFVOX instanceof zza;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f42029hKqkFVOX;
        return (obj != null) & m37733DjtfZsNJMl(obj);
    }

    public final Object resultNow() {
        Object obj = this.f42029hKqkFVOX;
        if ((obj instanceof zzb) || (obj == null)) {
            throw new IllegalStateException("Task has not completed");
        }
        if (obj instanceof zzc) {
            throw new IllegalStateException("Task completed with exception");
        }
        if (obj instanceof zza) {
            throw new IllegalStateException("Task was cancelled");
        }
        if (obj == zzhaq.f42023RSAaY) {
            return null;
        }
        return obj;
    }

    public String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m37740VOXoBRSAa(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f42029hKqkFVOX;
            if (obj instanceof zzb) {
                sb.append(", setFuture=[");
                InterfaceFutureC0647g3 interfaceFutureC0647g3 = ((zzb) obj).f42015EcrQTnpuWeUz;
                try {
                    if (interfaceFutureC0647g3 == this) {
                        sb.append("this future");
                    } else {
                        sb.append(interfaceFutureC0647g3);
                    }
                } catch (Throwable th) {
                    zzhco.m37829EcrQTnpuWeUzy(th);
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = zzgua.m37408EcrQTnpuWeUzy(mo36789zyhKq());
                } catch (Throwable th2) {
                    zzhco.m37829EcrQTnpuWeUzy(th2);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb.append(", info=[");
                    sb.append(strConcat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                m37740VOXoBRSAa(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo36786DjtfZs() {
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo36787fZsNJMl(Object obj) {
        if (obj == null) {
            obj = zzhaq.f42023RSAaY;
        }
        if (!zzhaq.m37747oBRSAaY(this, null, obj)) {
            return false;
        }
        m37735EcrQTnpuWeUz(this, false);
        return true;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m37740VOXoBRSAa(StringBuilder sb) {
        try {
            Object objM37738zyhKqkFVOX = m37738zyhKqkFVOX(this);
            sb.append("SUCCESS, result=[");
            if (objM37738zyhKqkFVOX == null) {
                sb.append("null");
            } else if (objM37738zyhKqkFVOX == this) {
                sb.append("this future");
            } else {
                sb.append(objM37738zyhKqkFVOX.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objM37738zyhKqkFVOX)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m37741lCixm() {
        Object obj = this.f42029hKqkFVOX;
        return (obj instanceof zza) && ((zza) obj).f42014zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m37742sNJMlCixm(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m37741lCixm());
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceFutureC0647g3
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
        zzd zzdVar;
        zzgtj.m37388YbLdHgwGPDjtfZsN(runnable, "Runnable was null.");
        zzgtj.m37388YbLdHgwGPDjtfZsN(executor, "Executor was null.");
        if (!isDone() && (zzdVar = this.f42028EcrQTnpuWeUz) != zzd.f42019RSAaYb) {
            zzd zzdVar2 = new zzd(runnable, executor);
            do {
                zzdVar2.f42021ixm = zzdVar;
                if (m37750ixm(zzdVar, zzdVar2)) {
                    return;
                } else {
                    zzdVar = this.f42028EcrQTnpuWeUz;
                }
            } while (zzdVar != zzd.f42019RSAaYb);
        }
        m37732RSAaY(runnable, executor);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void mo37743ixm() {
    }

    @Override // com.google.android.gms.internal.ads.zzhcy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Throwable mo37744zyhKqkFVOX() {
        if (!(this instanceof zze)) {
            return null;
        }
        Object obj = this.f42029hKqkFVOX;
        if (obj instanceof zzc) {
            return ((zzc) obj).f42018zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo36788YbLdHgwGPDjtfZsN(Throwable th) {
        th.getClass();
        if (!zzhaq.m37747oBRSAaY(this, null, new zzc(th))) {
            return false;
        }
        m37735EcrQTnpuWeUz(this, false);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public String mo36789zyhKq() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb = new StringBuilder(String.valueOf(delay).length() + 21);
        sb.append("remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m37745xm(InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        zzc zzcVar;
        interfaceFutureC0647g3.getClass();
        Object obj = this.f42029hKqkFVOX;
        if (obj == null) {
            if (interfaceFutureC0647g3.isDone()) {
                if (!zzhaq.m37747oBRSAaY(this, null, m37734RSAaYbLdHgwGP(interfaceFutureC0647g3))) {
                    return false;
                }
                m37735EcrQTnpuWeUz(this, false);
                return true;
            }
            zzb zzbVar = new zzb(this, interfaceFutureC0647g3);
            if (zzhaq.m37747oBRSAaY(this, null, zzbVar)) {
                try {
                    interfaceFutureC0647g3.mo2251qkFVOXoB(zzbVar, zzhbl.INSTANCE);
                } catch (Throwable th) {
                    try {
                        zzcVar = new zzc(th);
                    } catch (Error | Exception unused) {
                        zzcVar = zzc.f42017EcrQTnpuWeUzy;
                    }
                    zzhaq.m37747oBRSAaY(this, zzbVar, zzcVar);
                }
                return true;
            }
            obj = this.f42029hKqkFVOX;
        }
        if (obj instanceof zza) {
            interfaceFutureC0647g3.cancel(((zza) obj).f42014zyhKqkFVOX);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return m37753qkFVOXoBRSAaY(j, timeUnit);
    }
}
