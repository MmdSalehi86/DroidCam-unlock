package com.google.android.gms.internal.play_billing;

import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzcj<V> extends zzde implements zzcy<V> {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final zza f47005zyhKqkFVO;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final boolean f47007jtfZsNJMlC;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile zze f47008VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile zzci.zzd f47009EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile Object f47010hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final Object f47004RSAaY = new Object();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzcx f47006LdHgwGPDjtfZsNJM = new zzcx(zzci.class);

    abstract class zza {
        public /* synthetic */ zza(zzcn zzcnVar) {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract zze mo44031EcrQTnpuWeUzy(zzcj zzcjVar, zze zzeVar);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract void mo44032RSAaYb(zze zzeVar, Thread thread);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract void mo44033ixm(zze zzeVar, zze zzeVar2);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract zzci.zzd mo44034zyhKqkFVOX(zzcj zzcjVar, zzci.zzd zzdVar);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public abstract boolean mo44035jtfZsNJMlC(zzcj zzcjVar, Object obj, Object obj2);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public abstract boolean mo44036qkFVOXoBRSAaY(zzcj zzcjVar, zze zzeVar, zze zzeVar2);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public abstract boolean mo44037oBRSAaY(zzcj zzcjVar, zzci.zzd zzdVar, zzci.zzd zzdVar2);
    }

    final class zzb extends zza {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final AtomicReferenceFieldUpdater f47014zyhKqkFVOX = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò");

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final AtomicReferenceFieldUpdater f47011EcrQTnpuWeUzy = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý");

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final AtomicReferenceFieldUpdater f47013ixm = AtomicReferenceFieldUpdater.newUpdater(zzcj.class, zze.class, "ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã");

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final AtomicReferenceFieldUpdater f47012RSAaYb = AtomicReferenceFieldUpdater.newUpdater(zzcj.class, zzci.zzd.class, "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz");

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final AtomicReferenceFieldUpdater f47015oBRSAaY = AtomicReferenceFieldUpdater.newUpdater(zzcj.class, Object.class, "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ");

        private zzb() {
            throw null;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final zze mo44031EcrQTnpuWeUzy(zzcj zzcjVar, zze zzeVar) {
            return (zze) f47013ixm.getAndSet(zzcjVar, zzeVar);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public final void mo44032RSAaYb(zze zzeVar, Thread thread) {
            f47014zyhKqkFVOX.lazySet(zzeVar, thread);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public final void mo44033ixm(zze zzeVar, zze zzeVar2) {
            f47011EcrQTnpuWeUzy.lazySet(zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final zzci.zzd mo44034zyhKqkFVOX(zzcj zzcjVar, zzci.zzd zzdVar) {
            return (zzci.zzd) f47012RSAaYb.getAndSet(zzcjVar, zzdVar);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public final boolean mo44035jtfZsNJMlC(zzcj zzcjVar, Object obj, Object obj2) {
            return zzck.m44038zyhKqkFVOX(f47015oBRSAaY, zzcjVar, obj, obj2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public final boolean mo44036qkFVOXoBRSAaY(zzcj zzcjVar, zze zzeVar, zze zzeVar2) {
            return zzck.m44038zyhKqkFVOX(f47013ixm, zzcjVar, zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public final boolean mo44037oBRSAaY(zzcj zzcjVar, zzci.zzd zzdVar, zzci.zzd zzdVar2) {
            return zzck.m44038zyhKqkFVOX(f47012RSAaYb, zzcjVar, zzdVar, zzdVar2);
        }

        public /* synthetic */ zzb(zzcn zzcnVar) {
            super(null);
        }
    }

    final class zzc extends zza {
        private zzc() {
            throw null;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final zze mo44031EcrQTnpuWeUzy(zzcj zzcjVar, zze zzeVar) {
            zze zzeVar2;
            synchronized (zzcjVar) {
                try {
                    zzeVar2 = zzcjVar.f47008VOXoBRSAa;
                    if (zzeVar2 != zzeVar) {
                        zzcjVar.f47008VOXoBRSAa = zzeVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public final void mo44032RSAaYb(zze zzeVar, Thread thread) {
            zzeVar.f47024zyhKqkFVOX = thread;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public final void mo44033ixm(zze zzeVar, zze zzeVar2) {
            zzeVar.f47023EcrQTnpuWeUzy = zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final zzci.zzd mo44034zyhKqkFVOX(zzcj zzcjVar, zzci.zzd zzdVar) {
            zzci.zzd zzdVar2;
            synchronized (zzcjVar) {
                try {
                    zzdVar2 = zzcjVar.f47009EcrQTnpuWeUz;
                    if (zzdVar2 != zzdVar) {
                        zzcjVar.f47009EcrQTnpuWeUz = zzdVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public final boolean mo44035jtfZsNJMlC(zzcj zzcjVar, Object obj, Object obj2) {
            synchronized (zzcjVar) {
                try {
                    if (zzcjVar.f47010hKqkFVOX != obj) {
                        return false;
                    }
                    zzcjVar.f47010hKqkFVOX = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public final boolean mo44036qkFVOXoBRSAaY(zzcj zzcjVar, zze zzeVar, zze zzeVar2) {
            synchronized (zzcjVar) {
                try {
                    if (zzcjVar.f47008VOXoBRSAa != zzeVar) {
                        return false;
                    }
                    zzcjVar.f47008VOXoBRSAa = zzeVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public final boolean mo44037oBRSAaY(zzcj zzcjVar, zzci.zzd zzdVar, zzci.zzd zzdVar2) {
            synchronized (zzcjVar) {
                try {
                    if (zzcjVar.f47009EcrQTnpuWeUz != zzdVar) {
                        return false;
                    }
                    zzcjVar.f47009EcrQTnpuWeUz = zzdVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ zzc(zzcn zzcnVar) {
            super(null);
        }
    }

    final class zzd extends zza {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final long f47016EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final long f47017RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final long f47018ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final Unsafe f47019zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final long f47020jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final long f47021oBRSAaY;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e) {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.zzcm
                    @Override // java.security.PrivilegedExceptionAction
                    public final Object run() throws IllegalAccessException {
                        Unsafe unsafe2 = zzcj.zzd.f47019zyhKqkFVOX;
                        for (Field field : Unsafe.class.getDeclaredFields()) {
                            field.setAccessible(true);
                            Object obj = field.get(null);
                            if (Unsafe.class.isInstance(obj)) {
                                return (Unsafe) Unsafe.class.cast(obj);
                            }
                        }
                        throw new NoSuchFieldError("the Unsafe");
                    }
                });
            }
            try {
                f47018ixm = unsafe.objectFieldOffset(zzcj.class.getDeclaredField("ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã"));
                f47016EcrQTnpuWeUzy = unsafe.objectFieldOffset(zzcj.class.getDeclaredField("ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz"));
                f47017RSAaYb = unsafe.objectFieldOffset(zzcj.class.getDeclaredField("㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ"));
                f47021oBRSAaY = unsafe.objectFieldOffset(zze.class.getDeclaredField("㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò"));
                f47020jtfZsNJMlC = unsafe.objectFieldOffset(zze.class.getDeclaredField("ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý"));
                f47019zyhKqkFVOX = unsafe;
            } catch (NoSuchFieldException e2) {
                throw new RuntimeException(e2);
            }
        }

        private zzd() {
            throw null;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final zze mo44031EcrQTnpuWeUzy(zzcj zzcjVar, zze zzeVar) {
            zze zzeVar2;
            do {
                zzeVar2 = zzcjVar.f47008VOXoBRSAa;
                if (zzeVar == zzeVar2) {
                    break;
                }
            } while (!mo44036qkFVOXoBRSAaY(zzcjVar, zzeVar2, zzeVar));
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public final void mo44032RSAaYb(zze zzeVar, Thread thread) {
            f47019zyhKqkFVOX.putObject(zzeVar, f47021oBRSAaY, thread);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public final void mo44033ixm(zze zzeVar, zze zzeVar2) {
            f47019zyhKqkFVOX.putObject(zzeVar, f47020jtfZsNJMlC, zzeVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final zzci.zzd mo44034zyhKqkFVOX(zzcj zzcjVar, zzci.zzd zzdVar) {
            zzci.zzd zzdVar2;
            do {
                zzdVar2 = zzcjVar.f47009EcrQTnpuWeUz;
                if (zzdVar == zzdVar2) {
                    break;
                }
            } while (!mo44037oBRSAaY(zzcjVar, zzdVar2, zzdVar));
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public final boolean mo44035jtfZsNJMlC(zzcj zzcjVar, Object obj, Object obj2) {
            return zzcl.m44039zyhKqkFVOX(f47019zyhKqkFVOX, zzcjVar, f47017RSAaYb, obj, obj2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public final boolean mo44036qkFVOXoBRSAaY(zzcj zzcjVar, zze zzeVar, zze zzeVar2) {
            return zzcl.m44039zyhKqkFVOX(f47019zyhKqkFVOX, zzcjVar, f47018ixm, zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public final boolean mo44037oBRSAaY(zzcj zzcjVar, zzci.zzd zzdVar, zzci.zzd zzdVar2) {
            return zzcl.m44039zyhKqkFVOX(f47019zyhKqkFVOX, zzcjVar, f47016EcrQTnpuWeUzy, zzdVar, zzdVar2);
        }

        public /* synthetic */ zzd(zzcn zzcnVar) {
            super(null);
        }
    }

    final class zze {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final zze f47022ixm = new zze(false);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public volatile zze f47023EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public volatile Thread f47024zyhKqkFVOX;

        public zze(boolean z) {
        }

        public zze() {
            zzcj.m44024jtfZsNJMlC(this, Thread.currentThread());
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m44023lCixm(zzcj zzcjVar, Object obj, Object obj2) {
        return f47005zyhKqkFVO.mo44035jtfZsNJMlC(zzcjVar, obj, obj2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static /* synthetic */ void m44024jtfZsNJMlC(zze zzeVar, Thread thread) {
        f47005zyhKqkFVO.mo44032RSAaYb(zzeVar, thread);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m44025EcrQTnpuWeUzy(zze zzeVar) {
        zzeVar.f47024zyhKqkFVOX = null;
        while (true) {
            zze zzeVar2 = this.f47008VOXoBRSAa;
            if (zzeVar2 != zze.f47022ixm) {
                zze zzeVar3 = null;
                while (zzeVar2 != null) {
                    zze zzeVar4 = zzeVar2.f47023EcrQTnpuWeUzy;
                    if (zzeVar2.f47024zyhKqkFVOX != null) {
                        zzeVar3 = zzeVar2;
                    } else if (zzeVar3 != null) {
                        zzeVar3.f47023EcrQTnpuWeUzy = zzeVar4;
                        if (zzeVar3.f47024zyhKqkFVOX == null) {
                        }
                    } else if (!f47005zyhKqkFVO.mo44036qkFVOXoBRSAaY(this, zzeVar2, zzeVar4)) {
                    }
                    zzeVar2 = zzeVar4;
                }
                return;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object m44026RSAaYb() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f47010hKqkFVOX;
        if ((obj2 != null) && zzci.m44015zyhKqkFVOX(obj2)) {
            return zzci.m44012YbLdHgwGPDjtfZsN(obj2);
        }
        zze zzeVar = this.f47008VOXoBRSAa;
        if (zzeVar != zze.f47022ixm) {
            zze zzeVar2 = new zze();
            do {
                zza zzaVar = f47005zyhKqkFVO;
                zzaVar.mo44033ixm(zzeVar2, zzeVar);
                if (zzaVar.mo44036qkFVOXoBRSAaY(this, zzeVar, zzeVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m44025EcrQTnpuWeUzy(zzeVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f47010hKqkFVOX;
                    } while (!((obj != null) & zzci.m44015zyhKqkFVOX(obj)));
                    return zzci.m44012YbLdHgwGPDjtfZsN(obj);
                }
                zzeVar = this.f47008VOXoBRSAa;
            } while (zzeVar != zze.f47022ixm);
        }
        Object obj3 = this.f47010hKqkFVOX;
        Objects.requireNonNull(obj3);
        return zzci.m44012YbLdHgwGPDjtfZsN(obj3);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzci.zzd m44027ixm(zzci.zzd zzdVar) {
        return f47005zyhKqkFVO.mo44034zyhKqkFVOX(this, zzdVar);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m44028puWeUzyhK(zzci.zzd zzdVar, zzci.zzd zzdVar2) {
        return f47005zyhKqkFVO.mo44037oBRSAaY(this, zzdVar, zzdVar2);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m44029qkFVOXoBRSAaY() {
        for (zze zzeVarMo44031EcrQTnpuWeUzy = f47005zyhKqkFVO.mo44031EcrQTnpuWeUzy(this, zze.f47022ixm); zzeVarMo44031EcrQTnpuWeUzy != null; zzeVarMo44031EcrQTnpuWeUzy = zzeVarMo44031EcrQTnpuWeUzy.f47023EcrQTnpuWeUzy) {
            Thread thread = zzeVarMo44031EcrQTnpuWeUzy.f47024zyhKqkFVOX;
            if (thread != null) {
                zzeVarMo44031EcrQTnpuWeUzy.f47024zyhKqkFVOX = null;
                LockSupport.unpark(thread);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m44030oBRSAaY(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f47010hKqkFVOX;
        boolean z = true;
        if ((obj != null) && zzci.m44015zyhKqkFVOX(obj)) {
            return zzci.m44012YbLdHgwGPDjtfZsN(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            zze zzeVar = this.f47008VOXoBRSAa;
            if (zzeVar != zze.f47022ixm) {
                zze zzeVar2 = new zze();
                while (true) {
                    zza zzaVar = f47005zyhKqkFVO;
                    zzaVar.mo44033ixm(zzeVar2, zzeVar);
                    if (zzaVar.mo44036qkFVOXoBRSAaY(this, zzeVar, zzeVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m44025EcrQTnpuWeUzy(zzeVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f47010hKqkFVOX;
                            if ((obj2 != null) && zzci.m44015zyhKqkFVOX(obj2)) {
                                return zzci.m44012YbLdHgwGPDjtfZsN(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m44025EcrQTnpuWeUzy(zzeVar2);
                        break;
                    }
                    zzeVar = this.f47008VOXoBRSAa;
                    if (zzeVar == zze.f47022ixm) {
                    }
                }
            }
            Object obj3 = this.f47010hKqkFVOX;
            Objects.requireNonNull(obj3);
            return zzci.m44012YbLdHgwGPDjtfZsN(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f47010hKqkFVOX;
            if ((obj4 != null) && zzci.m44015zyhKqkFVOX(obj4)) {
                return zzci.m44012YbLdHgwGPDjtfZsN(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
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

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzcVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", Rmgpdv.CUQLJCSoxTLg));
        } catch (SecurityException unused) {
            z = false;
        }
        f47007jtfZsNJMlC = z;
        String property = System.getProperty("java.runtime.name", "");
        zzcn zzcnVar = null;
        if (property == null || property.contains("Android")) {
            try {
                zzcVar = new zzd(zzcnVar);
            } catch (Error | Exception e) {
                try {
                    zzcVar = new zzb(zzcnVar);
                    th = null;
                    th2 = e;
                } catch (Error | Exception e2) {
                    th = e2;
                    th2 = e;
                    zzcVar = new zzc(zzcnVar);
                }
            }
        } else {
            try {
                zzcVar = new zzb(zzcnVar);
            } catch (NoClassDefFoundError unused2) {
                zzcVar = new zzc(zzcnVar);
            }
        }
        th = null;
        th2 = null;
        f47005zyhKqkFVO = zzcVar;
        if (th != null) {
            zzcx zzcxVar = f47006LdHgwGPDjtfZsNJM;
            Logger loggerM44043zyhKqkFVOX = zzcxVar.m44043zyhKqkFVOX();
            Level level = Level.SEVERE;
            loggerM44043zyhKqkFVOX.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzcxVar.m44043zyhKqkFVOX().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }
}
