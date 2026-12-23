package com.google.android.gms.internal.ads;

import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzift implements zzigh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzigt f43530EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzidp f43531RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f43532ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzifp f43533zyhKqkFVOX;

    public zzift(zzigt zzigtVar, zzidp zzidpVar, zzifp zzifpVar) {
        this.f43530EcrQTnpuWeUzy = zzigtVar;
        this.f43532ixm = zzifpVar instanceof zziea;
        this.f43531RSAaYb = zzidpVar;
        this.f43533zyhKqkFVOX = zzifpVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzift m39738EcrQTnpuWeUzy(zzigt zzigtVar, zzidp zzidpVar, zzifp zzifpVar) {
        return new zzift(zzigtVar, zzidpVar, zzifpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo39706DjtfZs(Object obj, zzihi zzihiVar) {
        Iterator itM39563ixm = ((zziea) obj).zza.m39563ixm();
        while (itM39563ixm.hasNext()) {
            Map.Entry entry = (Map.Entry) itM39563ixm.next();
            zzids zzidsVar = (zzids) entry.getKey();
            if (zzidsVar.zzc() != zzihh.MESSAGE || zzidsVar.mo39551qkFVOXoBRSAaY() || zzidsVar.mo39549ixm()) {
                throw new IllegalStateException(xcsxTCsNzokgj.MmNuLbTGhIxtTJk);
            }
            if (entry instanceof zziew) {
                zzihiVar.mo39499lCixm(zzidsVar.mo39550zyhKqkFVOX(), ((zziew) entry).m39655zyhKqkFVOX().m39658ixm());
            } else {
                zzihiVar.mo39499lCixm(zzidsVar.mo39550zyhKqkFVOX(), entry.getValue());
            }
        }
        ((zziee) obj).zzt.m39840jtfZsNJMlC(zzihiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final boolean mo39707fZsNJMl(Object obj, Object obj2) {
        if (!((zziee) obj).zzt.equals(((zziee) obj2).zzt)) {
            return false;
        }
        if (this.f43532ixm) {
            return ((zziea) obj).zza.equals(((zziea) obj2).zza);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo39710lCixm(Object obj) {
        int iHashCode = ((zziee) obj).zzt.hashCode();
        return this.f43532ixm ? (iHashCode * 53) + ((zziea) obj).zza.f43388zyhKqkFVOX.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo39721qkFVOXoB(Object obj, byte[] bArr, int i, int i2, zzico zzicoVar) {
        zziee zzieeVar = (zziee) obj;
        if (zzieeVar.zzt == zzigu.m39832zyhKqkFVOX()) {
            zzieeVar.zzt = zzigu.m39830EcrQTnpuWeUzy();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final boolean mo39728puWeUzyhK(Object obj) {
        return ((zziea) obj).zza.m39565oBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Object mo39729zyhKqkFVOX() {
        zzifp zzifpVar = this.f43533zyhKqkFVOX;
        return zzifpVar instanceof zziee ? ((zziee) zzifpVar).m39631YbLdHgw() : zzifpVar.mo39289puWeUzyhK().mo39589oBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo39730YbLdHgwGPDjtfZsN(Object obj, zzigc zzigcVar, zzido zzidoVar) {
        this.f43530EcrQTnpuWeUzy.mo39824puWeUzyhK(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo39732jtfZsNJMlC(Object obj) {
        int iM39838puWeUzyhK = ((zziee) obj).zzt.m39838puWeUzyhK();
        return this.f43532ixm ? iM39838puWeUzyhK + ((zziea) obj).zza.m39564qkFVOXoBRSAaY() : iM39838puWeUzyhK;
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo39734qkFVOXoBRSAaY(Object obj, Object obj2) {
        zzigi.m39767lCixm(this.f43530EcrQTnpuWeUzy, obj, obj2);
        if (this.f43532ixm) {
            zzigi.m39784puWeUzyhK(this.f43531RSAaYb, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigh
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo39735oBRSAaY(Object obj) {
        this.f43530EcrQTnpuWeUzy.mo39821fZsNJMl(obj);
        this.f43531RSAaYb.mo39546zyhKqkFVOX(obj);
    }
}
