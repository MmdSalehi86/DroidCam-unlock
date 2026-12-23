package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzigt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static volatile int f43573zyhKqkFVOX = 100;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract void mo39819EcrQTnpuWeUzy(Object obj, int i, int i2);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract void mo39820RSAaYb(Object obj, int i, zzida zzidaVar);

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public abstract void mo39821fZsNJMl(Object obj);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public abstract void mo39822lCixm(Object obj, Object obj2);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract void mo39823ixm(Object obj, int i, long j);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public abstract Object mo39824puWeUzyhK(Object obj);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public abstract void mo39825zyhKqkFVOX(Object obj, int i, long j);

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m39826YbLdHgwGPDjtfZsN(Object obj, zzigc zzigcVar, int i) throws zziet {
        int iZzc = zzigcVar.zzc();
        int i2 = iZzc >>> 3;
        int i3 = iZzc & 7;
        if (i3 == 0) {
            mo39825zyhKqkFVOX(obj, i2, zzigcVar.mo39448jtfZsNJMlC());
            return true;
        }
        if (i3 == 1) {
            mo39823ixm(obj, i2, zzigcVar.mo39442puWeUzyhK());
            return true;
        }
        if (i3 == 2) {
            mo39820RSAaYb(obj, i2, zzigcVar.mo39413DjtfZs());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                if (i != 0) {
                    return false;
                }
                throw new zziet("Protocol message end-group tag did not match expected tag.");
            }
            if (i3 != 5) {
                throw new zzies("Protocol message tag had invalid wire type.");
            }
            mo39819EcrQTnpuWeUzy(obj, i2, zzigcVar.mo39416fZsNJMl());
            return true;
        }
        Object objMo39827jtfZsNJMlC = mo39827jtfZsNJMlC();
        int i4 = i2 << 3;
        int i5 = i + 1;
        if (i5 >= f43573zyhKqkFVOX) {
            throw new zziet("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zzigcVar.mo39412EcrQTnpuWeUzy() != Integer.MAX_VALUE && m39826YbLdHgwGPDjtfZsN(objMo39827jtfZsNJMlC, zzigcVar, i5)) {
        }
        if ((i4 | 4) != zzigcVar.zzc()) {
            throw new zziet("Protocol message end-group tag did not match expected tag.");
        }
        mo39829oBRSAaY(obj, i2, mo39828qkFVOXoBRSAaY(objMo39827jtfZsNJMlC));
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract Object mo39827jtfZsNJMlC();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public abstract Object mo39828qkFVOXoBRSAaY(Object obj);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract void mo39829oBRSAaY(Object obj, int i, Object obj2);
}
