package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhbc extends zzhap.zzf {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final zzhaz f42060EcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final zzhce f42061Cixm = new zzhce(zzhbc.class);

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public volatile Set f42062lCixm = null;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public volatile int f42063ZsNJMlCixm;

    static {
        Throwable th;
        zzhaz zzhbbVar;
        byte[] bArr = null;
        try {
            zzhbbVar = new zzhba(bArr);
            th = null;
        } catch (Throwable th2) {
            th = th2;
            zzhbbVar = new zzhbb(bArr);
        }
        f42060EcrQTnpuWeU = zzhbbVar;
        if (th != null) {
            f42061Cixm.m37818zyhKqkFVOX().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
    }

    public zzhbc(int i) {
        this.f42063ZsNJMlCixm = i;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public abstract void mo37772zyhKqkFVO(Set set);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Set m37780LdHgwGPDjtfZsNJM() {
        Set set = this.f42062lCixm;
        if (set != null) {
            return set;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        mo37772zyhKqkFVO(setNewSetFromMap);
        f42060EcrQTnpuWeU.mo37779zyhKqkFVOX(this, null, setNewSetFromMap);
        Set set2 = this.f42062lCixm;
        Objects.requireNonNull(set2);
        return set2;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int m37781jtfZsNJMlC() {
        return f42060EcrQTnpuWeU.mo37778EcrQTnpuWeUzy(this);
    }
}
