package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzgn implements zzgt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhf f47193EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzet f47194RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f47195ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgj f47196zyhKqkFVOX;

    public zzgn(zzhf zzhfVar, zzet zzetVar, zzgj zzgjVar) {
        this.f47193EcrQTnpuWeUzy = zzhfVar;
        this.f47195ixm = zzgjVar instanceof zzfd;
        this.f47194RSAaYb = zzetVar;
        this.f47196zyhKqkFVOX = zzgjVar;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static zzgn m44331fZsNJMl(zzhf zzhfVar, zzet zzetVar, zzgj zzgjVar) {
        return new zzgn(zzhfVar, zzetVar, zzgjVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo44303EcrQTnpuWeUzy(Object obj) {
        int iHashCode = ((zzfg) obj).zzc.hashCode();
        return this.f47195ixm ? (iHashCode * 53) + ((zzfd) obj).zzb.f47084zyhKqkFVOX.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo44306RSAaYb(Object obj) {
        int iM44399EcrQTnpuWeUzy = ((zzfg) obj).zzc.m44399EcrQTnpuWeUzy();
        return this.f47195ixm ? iM44399EcrQTnpuWeUzy + ((zzfd) obj).zzb.m44201RSAaYb() : iM44399EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final boolean mo44309lCixm(Object obj, Object obj2) {
        if (!((zzfg) obj).zzc.equals(((zzfg) obj2).zzc)) {
            return false;
        }
        if (this.f47195ixm) {
            return ((zzfd) obj).zzb.equals(((zzfd) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Object mo44318ixm() {
        zzgj zzgjVar = this.f47196zyhKqkFVOX;
        return zzgjVar instanceof zzfg ? ((zzfg) zzgjVar).m44246xm() : zzgjVar.mo44241DjtfZsNJMl().mo44224YbLdHgwGPDjtfZsN();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo44320puWeUzyhK(Object obj, zzhs zzhsVar) {
        Iterator itM44204jtfZsNJMlC = ((zzfd) obj).zzb.m44204jtfZsNJMlC();
        while (itM44204jtfZsNJMlC.hasNext()) {
            Map.Entry entry = (Map.Entry) itM44204jtfZsNJMlC.next();
            zzew zzewVar = (zzew) entry.getKey();
            if (zzewVar.zzc() != zzhr.MESSAGE || zzewVar.mo44190ixm() || zzewVar.mo44192qkFVOXoBRSAaY()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzfq) {
                zzhsVar.mo44174OXoBRSAaYbL(zzewVar.mo44191zyhKqkFVOX(), ((zzfq) entry).m44261zyhKqkFVOX().m44262EcrQTnpuWeUzy());
            } else {
                zzhsVar.mo44174OXoBRSAaYbL(zzewVar.mo44191zyhKqkFVOX(), entry.getValue());
            }
        }
        ((zzfg) obj).zzc.m44407YbLdHgwGPDjtfZsN(zzhsVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo44321zyhKqkFVOX(Object obj) {
        this.f47193EcrQTnpuWeUzy.mo44394EcrQTnpuWeUzy(obj);
        this.f47194RSAaYb.mo44187zyhKqkFVOX(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo44324jtfZsNJMlC(Object obj, Object obj2) {
        zzgv.m44353sNJMlCixm(this.f47193EcrQTnpuWeUzy, obj, obj2);
        if (this.f47195ixm) {
            zzgv.m44367xm(this.f47194RSAaYb, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo44326qkFVOXoBRSAaY(Object obj, byte[] bArr, int i, int i2, zzdu zzduVar) {
        zzfg zzfgVar = (zzfg) obj;
        if (zzfgVar.zzc == zzhg.m44396ixm()) {
            zzfgVar.zzc = zzhg.m44397jtfZsNJMlC();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo44329oBRSAaY(Object obj) {
        return ((zzfd) obj).zzb.m44202lCixm();
    }
}
