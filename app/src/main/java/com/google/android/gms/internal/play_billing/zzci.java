package com.google.android.gms.internal.play_billing;

import androidx.media3.extractor.flv.ME.GTuSOo;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzci<V> extends zzcj<V> {

    final class zza {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final zza f46992RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final zza f46993ixm;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Throwable f46994EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f46995zyhKqkFVOX;

        static {
            if (zzcj.f47007jtfZsNJMlC) {
                f46992RSAaYb = null;
                f46993ixm = null;
            } else {
                f46992RSAaYb = new zza(false, null);
                f46993ixm = new zza(true, null);
            }
        }

        public zza(boolean z, Throwable th) {
            this.f46995zyhKqkFVOX = z;
            this.f46994EcrQTnpuWeUzy = th;
        }
    }

    final class zzb<V> implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final zzcy f46996EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final zzci f46997hKqkFVOX;

        public zzb(zzci zzciVar, zzcy zzcyVar) {
            this.f46997hKqkFVOX = zzciVar;
            this.f46996EcrQTnpuWeUz = zzcyVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f46997hKqkFVOX.f47010hKqkFVOX != this) {
                return;
            }
            if (zzcj.m44023lCixm(this.f46997hKqkFVOX, this, zzci.m44011ixm(this.f46996EcrQTnpuWeUz))) {
                zzci.m44010sNJMlCixm(this.f46997hKqkFVOX, false);
            }
        }
    }

    final class zzc {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final zzc f46998EcrQTnpuWeUzy = new zzc(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.android.gms.internal.play_billing.zzci.zzc.1
            {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Throwable f46999zyhKqkFVOX;

        public zzc(Throwable th) {
            th.getClass();
            this.f46999zyhKqkFVOX = th;
        }
    }

    final class zzd {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final zzd f47000RSAaYb = new zzd();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Executor f47001EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public zzd f47002ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Runnable f47003zyhKqkFVOX;

        public zzd() {
            this.f47003zyhKqkFVOX = null;
            this.f47001EcrQTnpuWeUzy = null;
        }

        public zzd(Runnable runnable, Executor executor) {
            this.f47003zyhKqkFVOX = runnable;
            this.f47001EcrQTnpuWeUzy = executor;
        }
    }

    interface zze<V> extends zzcy<V> {
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static Object m44009lCixm(Future future) {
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

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m44010sNJMlCixm(zzci zzciVar, boolean z) {
        zzd zzdVar = null;
        while (true) {
            zzciVar.m44029qkFVOXoBRSAaY();
            zzciVar.mo44019RSAaYbLdHgwGP();
            zzd zzdVar2 = zzdVar;
            zzd zzdVarM44027ixm = zzciVar.m44027ixm(zzd.f47000RSAaYb);
            zzd zzdVar3 = zzdVar2;
            while (zzdVarM44027ixm != null) {
                zzd zzdVar4 = zzdVarM44027ixm.f47002ixm;
                zzdVarM44027ixm.f47002ixm = zzdVar3;
                zzdVar3 = zzdVarM44027ixm;
                zzdVarM44027ixm = zzdVar4;
            }
            while (zzdVar3 != null) {
                Runnable runnable = zzdVar3.f47003zyhKqkFVOX;
                zzd zzdVar5 = zzdVar3.f47002ixm;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof zzb) {
                    zzb zzbVar = (zzb) runnable2;
                    zzciVar = zzbVar.f46997hKqkFVOX;
                    if (zzciVar.f47010hKqkFVOX == zzbVar && zzcj.m44023lCixm(zzciVar, zzbVar, m44011ixm(zzbVar.f46996EcrQTnpuWeUz))) {
                        zzdVar = zzdVar5;
                    }
                } else {
                    Executor executor = zzdVar3.f47001EcrQTnpuWeUzy;
                    Objects.requireNonNull(executor);
                    m44014AaYbLdHgwGPDjtfZ(runnable2, executor);
                }
                zzdVar3 = zzdVar5;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static Object m44011ixm(zzcy zzcyVar) {
        Throwable thMo44020zyhKqkFVOX;
        if (zzcyVar instanceof zze) {
            Object zzaVar = ((zzci) zzcyVar).f47010hKqkFVOX;
            if (zzaVar instanceof zza) {
                zza zzaVar2 = (zza) zzaVar;
                if (zzaVar2.f46995zyhKqkFVOX) {
                    Throwable th = zzaVar2.f46994EcrQTnpuWeUzy;
                    zzaVar = th != null ? new zza(false, th) : zza.f46992RSAaYb;
                }
            }
            Objects.requireNonNull(zzaVar);
            return zzaVar;
        }
        if ((zzcyVar instanceof zzde) && (thMo44020zyhKqkFVOX = ((zzde) zzcyVar).mo44020zyhKqkFVOX()) != null) {
            return new zzc(thMo44020zyhKqkFVOX);
        }
        boolean zIsCancelled = zzcyVar.isCancelled();
        if ((!zzcj.f47007jtfZsNJMlC) && zIsCancelled) {
            zza zzaVar3 = zza.f46992RSAaYb;
            Objects.requireNonNull(zzaVar3);
            return zzaVar3;
        }
        try {
            Object objM44009lCixm = m44009lCixm(zzcyVar);
            if (!zIsCancelled) {
                return objM44009lCixm == null ? zzcj.f47004RSAaY : objM44009lCixm;
            }
            return new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(zzcyVar)));
        } catch (Error | Exception e) {
            return new zzc(e);
        } catch (CancellationException e2) {
            return !zIsCancelled ? new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(zzcyVar)), e2)) : new zza(false, e2);
        } catch (ExecutionException e3) {
            return zIsCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zzcyVar)), e3)) : new zzc(e3.getCause());
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Object m44012YbLdHgwGPDjtfZsN(Object obj) throws ExecutionException {
        if (obj instanceof zza) {
            Throwable th = ((zza) obj).f46994EcrQTnpuWeUzy;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof zzc) {
            throw new ExecutionException(((zzc) obj).f46999zyhKqkFVOX);
        }
        if (obj == zzcj.f47004RSAaY) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static void m44014AaYbLdHgwGPDjtfZ(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            zzcj.f47006LdHgwGPDjtfZsNJM.m44043zyhKqkFVOX().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static boolean m44015zyhKqkFVOX(Object obj) {
        return !(obj instanceof zzb);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        zza zzaVar;
        Object obj = this.f47010hKqkFVOX;
        if (!(obj instanceof zzb) && !(obj == null)) {
            return false;
        }
        if (zzcj.f47007jtfZsNJMlC) {
            zzaVar = new zza(z, new CancellationException("Future.cancel() was called."));
        } else {
            zzaVar = z ? zza.f46993ixm : zza.f46992RSAaYb;
            Objects.requireNonNull(zzaVar);
        }
        zzci<V> zzciVar = this;
        boolean z2 = false;
        while (true) {
            if (zzcj.m44023lCixm(zzciVar, obj, zzaVar)) {
                m44010sNJMlCixm(zzciVar, z);
                if (obj instanceof zzb) {
                    zzcy zzcyVar = ((zzb) obj).f46996EcrQTnpuWeUz;
                    if (zzcyVar instanceof zze) {
                        zzciVar = (zzci) zzcyVar;
                        obj = zzciVar.f47010hKqkFVOX;
                        if (!(obj == null) && !(obj instanceof zzb)) {
                            return true;
                        }
                        z2 = true;
                    } else {
                        zzcyVar.cancel(z);
                    }
                }
                return true;
            }
            obj = zzciVar.f47010hKqkFVOX;
            if (m44015zyhKqkFVOX(obj)) {
                return z2;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return m44026RSAaYb();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f47010hKqkFVOX instanceof zza;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f47010hKqkFVOX;
        return (obj != null) & m44015zyhKqkFVOX(obj);
    }

    public final String toString() {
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
        if (this.f47010hKqkFVOX instanceof zza) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m44021xm(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f47010hKqkFVOX;
            if (obj instanceof zzb) {
                sb.append(", setFuture=[");
                zzcy zzcyVar = ((zzb) obj).f46996EcrQTnpuWeUz;
                try {
                    if (zzcyVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(zzcyVar);
                    }
                } catch (Throwable th) {
                    zzcz.m44044zyhKqkFVOX(th);
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = zzbi.m43957zyhKqkFVOX(mo44016DjtfZs());
                } catch (Throwable th2) {
                    zzcz.m44044zyhKqkFVOX(th2);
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
                m44021xm(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String mo44016DjtfZs() {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcy
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo44017EcrQTnpuWeU(Runnable runnable, Executor executor) {
        zzd zzdVar;
        zzbf.m43942ixm(executor, "Executor was null.");
        if (!isDone() && (zzdVar = this.f47009EcrQTnpuWeUz) != zzd.f47000RSAaYb) {
            zzd zzdVar2 = new zzd(runnable, executor);
            do {
                zzdVar2.f47002ixm = zzdVar;
                if (m44028puWeUzyhK(zzdVar, zzdVar2)) {
                    return;
                } else {
                    zzdVar = this.f47009EcrQTnpuWeUz;
                }
            } while (zzdVar != zzd.f47000RSAaYb);
        }
        m44014AaYbLdHgwGPDjtfZ(runnable, executor);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m44018DjtfZsNJMl(zzcy zzcyVar) {
        zzc zzcVar;
        Object obj = this.f47010hKqkFVOX;
        if (obj == null) {
            if (zzcyVar.isDone()) {
                if (!zzcj.m44023lCixm(this, null, m44011ixm(zzcyVar))) {
                    return false;
                }
                m44010sNJMlCixm(this, false);
                return true;
            }
            zzb zzbVar = new zzb(this, zzcyVar);
            if (zzcj.m44023lCixm(this, null, zzbVar)) {
                try {
                    zzcyVar.mo44017EcrQTnpuWeU(zzbVar, zzco.INSTANCE);
                } catch (Throwable th) {
                    try {
                        zzcVar = new zzc(th);
                    } catch (Error | Exception unused) {
                        zzcVar = zzc.f46998EcrQTnpuWeUzy;
                    }
                    zzcj.m44023lCixm(this, zzbVar, zzcVar);
                }
                return true;
            }
            obj = this.f47010hKqkFVOX;
        }
        if (obj instanceof zza) {
            zzcyVar.cancel(((zza) obj).f46995zyhKqkFVOX);
        }
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo44019RSAaYbLdHgwGP() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzde
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Throwable mo44020zyhKqkFVOX() {
        if (!(this instanceof zze)) {
            return null;
        }
        Object obj = this.f47010hKqkFVOX;
        if (obj instanceof zzc) {
            return ((zzc) obj).f46999zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m44022OXoBRSAaYbL(Throwable th) {
        if (!zzcj.m44023lCixm(this, null, new zzc(th))) {
            return false;
        }
        m44010sNJMlCixm(this, false);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return m44030oBRSAaY(j, timeUnit);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m44021xm(StringBuilder sb) {
        try {
            Object objM44009lCixm = m44009lCixm(this);
            sb.append("SUCCESS, result=[");
            if (objM44009lCixm == null) {
                sb.append("null");
            } else if (objM44009lCixm == this) {
                sb.append("this future");
            } else {
                sb.append(objM44009lCixm.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objM44009lCixm)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append(GTuSOo.jApnCWbutIEP);
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }
}
