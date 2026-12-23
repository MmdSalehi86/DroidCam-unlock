package com.google.android.gms.internal.ads;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
final class zzfmm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f39528EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f39530ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final LinkedList f39531zyhKqkFVOX = new LinkedList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfnl f39529RSAaYb = new zzfnl();

    public zzfmm(int i, int i2) {
        this.f39528EcrQTnpuWeUzy = i;
        this.f39530ixm = i2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfmw m35809EcrQTnpuWeUzy() {
        zzfnl zzfnlVar = this.f39529RSAaYb;
        zzfnlVar.m35852zyhKqkFVOX();
        m35811lCixm();
        LinkedList linkedList = this.f39531zyhKqkFVOX;
        if (linkedList.isEmpty()) {
            return null;
        }
        zzfmw zzfmwVar = (zzfmw) linkedList.remove();
        if (zzfmwVar != null) {
            zzfnlVar.m35848EcrQTnpuWeUzy();
        }
        return zzfmwVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m35810RSAaYb() {
        return this.f39529RSAaYb.m35849RSAaYb();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m35811lCixm() {
        while (true) {
            LinkedList linkedList = this.f39531zyhKqkFVOX;
            if (linkedList.isEmpty()) {
                return;
            }
            if (com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - ((zzfmw) linkedList.getFirst()).f39561RSAaYb < this.f39530ixm) {
                return;
            }
            this.f39529RSAaYb.m35850ixm();
            linkedList.remove();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m35812ixm() {
        m35811lCixm();
        return this.f39531zyhKqkFVOX.size();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzfnk m35813puWeUzyhK() {
        return this.f39529RSAaYb.m35854qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m35814zyhKqkFVOX(zzfmw zzfmwVar) {
        this.f39529RSAaYb.m35852zyhKqkFVOX();
        m35811lCixm();
        LinkedList linkedList = this.f39531zyhKqkFVOX;
        if (linkedList.size() == this.f39528EcrQTnpuWeUzy) {
            return false;
        }
        linkedList.add(zzfmwVar);
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m35815jtfZsNJMlC() {
        return this.f39529RSAaYb.m35853jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String m35816qkFVOXoBRSAaY() {
        return this.f39529RSAaYb.m35851puWeUzyhK();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long m35817oBRSAaY() {
        return this.f39529RSAaYb.m35855oBRSAaY();
    }
}
