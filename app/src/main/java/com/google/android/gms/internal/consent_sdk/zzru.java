package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzru implements zzsa {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzsp f45892EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzqb f45893RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f45894ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzrq f45895zyhKqkFVOX;

    public zzru(zzsp zzspVar, zzqb zzqbVar, zzrq zzrqVar) {
        this.f45892EcrQTnpuWeUzy = zzspVar;
        this.f45894ixm = zzrqVar instanceof zzqk;
        this.f45893RSAaYb = zzqbVar;
        this.f45895zyhKqkFVOX = zzrqVar;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzru m42023ixm(zzsp zzspVar, zzqb zzqbVar, zzrq zzrqVar) {
        return new zzru(zzspVar, zzqbVar, zzrqVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final Object zzc() {
        zzrq zzrqVar = this.f45895zyhKqkFVOX;
        return zzrqVar instanceof zzqm ? ((zzqm) zzrqVar).m41953zyhKqkFVOX() : zzrqVar.mo41946DjtfZsNJMl().mo41928fZsNJMl();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo42004EcrQTnpuWeUzy(Object obj) {
        int iHashCode = ((zzqm) obj).zzc.hashCode();
        return this.f45894ixm ? (iHashCode * 53) + ((zzqk) obj).zzb.f45782zyhKqkFVOX.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo42005RSAaYb(Object obj) {
        int iM42087EcrQTnpuWeUzy = ((zzqm) obj).zzc.m42087EcrQTnpuWeUzy();
        return this.f45894ixm ? iM42087EcrQTnpuWeUzy + ((zzqk) obj).zzb.m41914RSAaYb() : iM42087EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final boolean mo42007lCixm(Object obj) {
        return ((zzqk) obj).zzb.m41915fZsNJMl();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo42013puWeUzyhK(Object obj, zztb zztbVar) {
        Iterator itM41917jtfZsNJMlC = ((zzqk) obj).zzb.m41917jtfZsNJMlC();
        while (itM41917jtfZsNJMlC.hasNext()) {
            Map.Entry entry = (Map.Entry) itM41917jtfZsNJMlC.next();
            zzqe zzqeVar = (zzqe) entry.getKey();
            if (zzqeVar.zzc() != zzta.MESSAGE || zzqeVar.mo41902ixm() || zzqeVar.mo41904qkFVOXoBRSAaY()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzqw) {
                zztbVar.mo41887OXoBRSAaYbL(zzqeVar.mo41903zyhKqkFVOX(), ((zzqw) entry).m41963zyhKqkFVOX().m41964EcrQTnpuWeUzy());
            } else {
                zztbVar.mo41887OXoBRSAaYbL(zzqeVar.mo41903zyhKqkFVOX(), entry.getValue());
            }
        }
        ((zzqm) obj).zzc.m42089puWeUzyhK(zztbVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo42014zyhKqkFVOX(Object obj, Object obj2) {
        zzsc.m42042lCixm(this.f45892EcrQTnpuWeUzy, obj, obj2);
        if (this.f45894ixm) {
            zzsc.m42047ixm(this.f45893RSAaYb, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo42017jtfZsNJMlC(Object obj, Object obj2) {
        if (!((zzqm) obj).zzc.equals(((zzqm) obj2).zzc)) {
            return false;
        }
        if (this.f45894ixm) {
            return ((zzqk) obj).zzb.equals(((zzqk) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo42019qkFVOXoBRSAaY(Object obj) {
        this.f45892EcrQTnpuWeUzy.mo42084zyhKqkFVOX(obj);
        this.f45893RSAaYb.mo41899zyhKqkFVOX(obj);
    }
}
