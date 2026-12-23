package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zznp implements zznw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzoh f46674EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzlr f46675RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f46676ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zznl f46677zyhKqkFVOX;

    public zznp(zzoh zzohVar, zzlr zzlrVar, zznl zznlVar) {
        this.f46674EcrQTnpuWeUzy = zzohVar;
        this.f46676ixm = zznlVar instanceof zzmb;
        this.f46675RSAaYb = zzlrVar;
        this.f46677zyhKqkFVOX = zznlVar;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static zznp m43513puWeUzyhK(zzoh zzohVar, zzlr zzlrVar, zznl zznlVar) {
        return new zznp(zzohVar, zzlrVar, zznlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo43485EcrQTnpuWeUzy(Object obj) {
        this.f46674EcrQTnpuWeUzy.mo43575EcrQTnpuWeUzy(obj);
        this.f46675RSAaYb.mo43356zyhKqkFVOX(obj);
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo43487RSAaYb(Object obj, byte[] bArr, int i, int i2, zzkv zzkvVar) {
        zzme zzmeVar = (zzme) obj;
        if (zzmeVar.zzc == zzoi.m43579zyhKqkFVOX()) {
            zzmeVar.zzc = zzoi.m43577EcrQTnpuWeUzy();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final boolean mo43488fZsNJMl(Object obj, Object obj2) {
        if (!((zzme) obj).zzc.equals(((zzme) obj2).zzc)) {
            return false;
        }
        if (this.f46676ixm) {
            return ((zzmb) obj).zzb.equals(((zzmb) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo43491lCixm(Object obj) {
        int iHashCode = ((zzme) obj).zzc.hashCode();
        return this.f46676ixm ? (iHashCode * 53) + ((zzmb) obj).zzb.f46559zyhKqkFVOX.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo43504ixm(Object obj, zzou zzouVar) {
        Iterator itM43373ixm = ((zzmb) obj).zzb.m43373ixm();
        while (itM43373ixm.hasNext()) {
            Map.Entry entry = (Map.Entry) itM43373ixm.next();
            zzlu zzluVar = (zzlu) entry.getKey();
            if (zzluVar.zzc() != zzot.MESSAGE || zzluVar.mo43361qkFVOXoBRSAaY() || zzluVar.mo43359ixm()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzms) {
                zzouVar.mo43311lCixm(zzluVar.mo43360zyhKqkFVOX(), ((zzms) entry).m43436zyhKqkFVOX().m43439ixm());
            } else {
                zzouVar.mo43311lCixm(zzluVar.mo43360zyhKqkFVOX(), entry.getValue());
            }
        }
        ((zzme) obj).zzc.m43587jtfZsNJMlC(zzouVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Object mo43505zyhKqkFVOX() {
        zznl zznlVar = this.f46677zyhKqkFVOX;
        return zznlVar instanceof zzme ? ((zzme) zznlVar).m43414qkFVOXoB() : zznlVar.mo43229EcrQTnpuWeUzy().mo43392RSAaY();
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo43506jtfZsNJMlC(Object obj) {
        int iM43585puWeUzyhK = ((zzme) obj).zzc.m43585puWeUzyhK();
        return this.f46676ixm ? iM43585puWeUzyhK + ((zzmb) obj).zzb.m43374qkFVOXoBRSAaY() : iM43585puWeUzyhK;
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo43508qkFVOXoBRSAaY(Object obj, Object obj2) {
        zzny.m43526RSAaYb(this.f46674EcrQTnpuWeUzy, obj, obj2);
        if (this.f46676ixm) {
            zzny.m43539ixm(this.f46675RSAaYb, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznw
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo43511oBRSAaY(Object obj) {
        return ((zzmb) obj).zzb.m43375oBRSAaY();
    }
}
