package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfw {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Object f47884qkFVOXoBRSAaY = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbn f47885EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f47887ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f47888zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object f47886RSAaYb = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public volatile Object f47890oBRSAaY = null;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public volatile Object f47889jtfZsNJMlC = null;

    public /* synthetic */ zzfw(String str, Object obj, Object obj2, zzbn zzbnVar, byte[] bArr) {
        this.f47888zyhKqkFVOX = str;
        this.f47887ixm = obj;
        this.f47885EcrQTnpuWeUzy = zzbnVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object m44837EcrQTnpuWeUzy(Object obj) {
        synchronized (this.f47886RSAaYb) {
        }
        if (obj != null) {
            return obj;
        }
        if (zzfr.f47879zyhKqkFVOX == null) {
            return this.f47887ixm;
        }
        synchronized (f47884qkFVOXoBRSAaY) {
            try {
                if (zzae.m44659zyhKqkFVOX()) {
                    return this.f47889jtfZsNJMlC == null ? this.f47887ixm : this.f47889jtfZsNJMlC;
                }
                try {
                    for (zzfw zzfwVar : zzfx.f47966zyhKqkFVOX) {
                        if (zzae.m44659zyhKqkFVOX()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objMo44823zyhKqkFVOX = null;
                        try {
                            zzbn zzbnVar = zzfwVar.f47885EcrQTnpuWeUzy;
                            if (zzbnVar != null) {
                                objMo44823zyhKqkFVOX = zzbnVar.mo44823zyhKqkFVOX();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f47884qkFVOXoBRSAaY) {
                            zzfwVar.f47889jtfZsNJMlC = objMo44823zyhKqkFVOX;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                zzbn zzbnVar2 = this.f47885EcrQTnpuWeUzy;
                if (zzbnVar2 != null) {
                    try {
                        return zzbnVar2.mo44823zyhKqkFVOX();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f47887ixm;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m44838zyhKqkFVOX() {
        return this.f47888zyhKqkFVOX;
    }
}
