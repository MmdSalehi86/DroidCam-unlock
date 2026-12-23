package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzpt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f44318EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzxk f44319RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f44320ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f44321zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f44322jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ zzpu f44323qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f44324oBRSAaY;

    public zzpt(zzpu zzpuVar, String str, int i, zzxk zzxkVar) {
        Objects.requireNonNull(zzpuVar);
        this.f44323qkFVOXoBRSAaY = zzpuVar;
        this.f44321zyhKqkFVOX = str;
        this.f44318EcrQTnpuWeUzy = i;
        this.f44320ixm = zzxkVar == null ? -1L : zzxkVar.f45071RSAaYb;
        if (zzxkVar == null || !zzxkVar.m41252EcrQTnpuWeUzy()) {
            return;
        }
        this.f44319RSAaYb = zzxkVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m40583EcrQTnpuWeUzy(int i, zzxk zzxkVar) {
        if (zzxkVar != null) {
            long j = zzxkVar.f45071RSAaYb;
            if (j != -1) {
                zzxk zzxkVar2 = this.f44319RSAaYb;
                if (zzxkVar2 == null) {
                    return !zzxkVar.m41252EcrQTnpuWeUzy() && j == this.f44320ixm;
                }
                return j == zzxkVar2.f45071RSAaYb && zzxkVar.f45070EcrQTnpuWeUzy == zzxkVar2.f45070EcrQTnpuWeUzy && zzxkVar.f45072ixm == zzxkVar2.f45072ixm;
            }
        }
        return i == this.f44318EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ void m40584DjtfZs(boolean z) {
        this.f44322jtfZsNJMlC = true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m40585RSAaYb(zznn zznnVar) {
        zzxk zzxkVar = zznnVar.f44248RSAaYb;
        if (zzxkVar == null) {
            return this.f44318EcrQTnpuWeUzy != zznnVar.f44251ixm;
        }
        long j = this.f44320ixm;
        if (j == -1) {
            return false;
        }
        long j2 = zzxkVar.f45071RSAaYb;
        if (j2 > j) {
            return true;
        }
        if (this.f44319RSAaYb == null) {
            return false;
        }
        zzbf zzbfVar = zznnVar.f44247EcrQTnpuWeUzy;
        int iMo30793oBRSAaY = zzbfVar.mo30793oBRSAaY(zzxkVar.f45073zyhKqkFVOX);
        int iMo30793oBRSAaY2 = zzbfVar.mo30793oBRSAaY(this.f44319RSAaYb.f45073zyhKqkFVOX);
        zzxk zzxkVar2 = this.f44319RSAaYb;
        if (j2 < zzxkVar2.f45071RSAaYb || iMo30793oBRSAaY < iMo30793oBRSAaY2) {
            return false;
        }
        if (iMo30793oBRSAaY > iMo30793oBRSAaY2) {
            return true;
        }
        if (!zzxkVar.m41252EcrQTnpuWeUzy()) {
            int i = zzxkVar.f45074oBRSAaY;
            return i == -1 || i > zzxkVar2.f45070EcrQTnpuWeUzy;
        }
        int i2 = zzxkVar.f45070EcrQTnpuWeUzy;
        int i3 = zzxkVar.f45072ixm;
        int i4 = zzxkVar2.f45070EcrQTnpuWeUzy;
        if (i2 <= i4) {
            return i2 == i4 && i3 > zzxkVar2.f45072ixm;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ void m40586fZsNJMl(boolean z) {
        this.f44324oBRSAaY = true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ boolean m40587lCixm() {
        return this.f44324oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m40588ixm(int i, zzxk zzxkVar) {
        if (this.f44320ixm == -1 && i == this.f44318EcrQTnpuWeUzy && zzxkVar != null) {
            zzpu zzpuVar = this.f44323qkFVOXoBRSAaY;
            long j = zzxkVar.f45071RSAaYb;
            if (j >= zzpuVar.m40601lCixm()) {
                this.f44320ixm = j;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ zzxk m40589puWeUzyhK() {
        return this.f44319RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m40590zyhKqkFVOX(zzbf zzbfVar, zzbf zzbfVar2) {
        int i = this.f44318EcrQTnpuWeUzy;
        if (i < zzbfVar.mo30791zyhKqkFVOX()) {
            zzpu zzpuVar = this.f44323qkFVOXoBRSAaY;
            zzbfVar.mo30788EcrQTnpuWeUzy(i, zzpuVar.m40600fZsNJMl(), 0L);
            int i2 = zzpuVar.m40600fZsNJMl().f29151qkFVOXoB;
            while (true) {
                if (i2 > zzpuVar.m40600fZsNJMl().f29156zyhKq) {
                    i = -1;
                    break;
                }
                int iMo30793oBRSAaY = zzbfVar2.mo30793oBRSAaY(zzbfVar.mo30792jtfZsNJMlC(i2));
                if (iMo30793oBRSAaY != -1) {
                    i = zzbfVar2.mo30789RSAaYb(iMo30793oBRSAaY, zzpuVar.m40606YbLdHgwGPDjtfZsN(), false).f29110ixm;
                    break;
                }
                i2++;
            }
        } else if (i >= zzbfVar2.mo30791zyhKqkFVOX()) {
            i = -1;
            break;
        }
        this.f44318EcrQTnpuWeUzy = i;
        if (i == -1) {
            return false;
        }
        zzxk zzxkVar = this.f44319RSAaYb;
        return zzxkVar == null || zzbfVar2.mo30793oBRSAaY(zzxkVar.f45073zyhKqkFVOX) != -1;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ boolean m40591YbLdHgwGPDjtfZsN() {
        return this.f44322jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ int m40592jtfZsNJMlC() {
        return this.f44318EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ long m40593qkFVOXoBRSAaY() {
        return this.f44320ixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ String m40594oBRSAaY() {
        return this.f44321zyhKqkFVOX;
    }
}
