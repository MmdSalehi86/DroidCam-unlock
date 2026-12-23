package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzck {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f31918RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgwm f31920zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f31917EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ByteBuffer[] f31919ixm = new ByteBuffer[0];

    public zzck(zzgwm zzgwmVar) {
        this.f31920zyhKqkFVOX = zzgwmVar;
        zzcl zzclVar = zzcl.f31996oBRSAaY;
        this.f31918RSAaYb = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzck)) {
            return false;
        }
        zzgwm zzgwmVar = this.f31920zyhKqkFVOX;
        int size = zzgwmVar.size();
        zzgwm zzgwmVar2 = ((zzck) obj).f31920zyhKqkFVOX;
        if (size != zzgwmVar2.size()) {
            return false;
        }
        for (int i = 0; i < zzgwmVar.size(); i++) {
            if (zzgwmVar.get(i) != zzgwmVar2.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f31920zyhKqkFVOX.hashCode();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32627EcrQTnpuWeUzy(zzcm zzcmVar) {
        List list = this.f31917EcrQTnpuWeUzy;
        list.clear();
        this.f31918RSAaYb = false;
        long jMo32944zyhKqkFVOX = zzcmVar.f32152zyhKqkFVOX;
        int i = 0;
        while (true) {
            zzgwm zzgwmVar = this.f31920zyhKqkFVOX;
            if (i >= zzgwmVar.size()) {
                break;
            }
            zzco zzcoVar = (zzco) zzgwmVar.get(i);
            zzcoVar.mo32940EcrQTnpuWeUzy(new zzcm(jMo32944zyhKqkFVOX));
            if (zzcoVar.zzc()) {
                jMo32944zyhKqkFVOX = zzcoVar.mo32944zyhKqkFVOX(jMo32944zyhKqkFVOX);
                zzgtj.m37382lCixm(jMo32944zyhKqkFVOX >= 0);
                list.add(zzcoVar);
            }
            i++;
        }
        this.f31919ixm = new ByteBuffer[list.size()];
        for (int i2 = 0; i2 <= m32629fZsNJMl(); i2++) {
            this.f31919ixm[i2] = ((zzco) list.get(i2)).mo32941RSAaYb();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32628RSAaYb(ByteBuffer byteBuffer) {
        if (!m32631ixm() || this.f31918RSAaYb) {
            return;
        }
        m32630lCixm(byteBuffer);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m32629fZsNJMl() {
        return this.f31919ixm.length - 1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m32630lCixm(ByteBuffer byteBuffer) {
        boolean z;
        do {
            z = false;
            for (int i = 0; i <= m32629fZsNJMl(); i++) {
                if (!this.f31919ixm[i].hasRemaining()) {
                    List list = this.f31917EcrQTnpuWeUzy;
                    zzco zzcoVar = (zzco) list.get(i);
                    if (!zzcoVar.mo32947oBRSAaY()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.f31919ixm[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : zzco.f32230zyhKqkFVOX;
                        long jRemaining = byteBuffer2.remaining();
                        zzcoVar.mo32945jtfZsNJMlC(byteBuffer2);
                        this.f31919ixm[i] = zzcoVar.mo32941RSAaYb();
                        boolean z2 = true;
                        if (jRemaining - ((long) byteBuffer2.remaining()) <= 0 && !this.f31919ixm[i].hasRemaining()) {
                            z2 = false;
                        }
                        z |= z2;
                    } else if (!this.f31919ixm[i].hasRemaining() && i < m32629fZsNJMl()) {
                        ((zzco) list.get(i + 1)).mo32942ixm();
                    }
                }
            }
        } while (z);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m32631ixm() {
        return !this.f31917EcrQTnpuWeUzy.isEmpty();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m32632puWeUzyhK() {
        int i = 0;
        while (true) {
            zzgwm zzgwmVar = this.f31920zyhKqkFVOX;
            if (i >= zzgwmVar.size()) {
                this.f31917EcrQTnpuWeUzy.clear();
                this.f31919ixm = new ByteBuffer[0];
                zzcl zzclVar = zzcl.f31996oBRSAaY;
                this.f31918RSAaYb = false;
                return;
            }
            zzco zzcoVar = (zzco) zzgwmVar.get(i);
            zzcoVar.mo32940EcrQTnpuWeUzy(zzcm.f32151EcrQTnpuWeUzy);
            zzcoVar.mo32943puWeUzyhK();
            i++;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcl m32633zyhKqkFVOX(zzcl zzclVar) throws zzcn {
        zzcl zzclVar2 = zzcl.f31996oBRSAaY;
        if (zzclVar.equals(zzclVar2)) {
            throw new zzcn("Unhandled input format:", zzclVar);
        }
        int i = 0;
        while (true) {
            zzgwm zzgwmVar = this.f31920zyhKqkFVOX;
            if (i >= zzgwmVar.size()) {
                return zzclVar;
            }
            zzco zzcoVar = (zzco) zzgwmVar.get(i);
            zzcl zzclVarMo32946qkFVOXoBRSAaY = zzcoVar.mo32946qkFVOXoBRSAaY(zzclVar);
            if (zzcoVar.zzc()) {
                zzgtj.m37382lCixm(!zzclVarMo32946qkFVOXoBRSAaY.equals(zzclVar2));
                zzclVar = zzclVarMo32946qkFVOXoBRSAaY;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32634jtfZsNJMlC() {
        if (!m32631ixm() || this.f31918RSAaYb) {
            return;
        }
        this.f31918RSAaYb = true;
        ((zzco) this.f31917EcrQTnpuWeUzy.get(0)).mo32942ixm();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m32635qkFVOXoBRSAaY() {
        return this.f31918RSAaYb && ((zzco) this.f31917EcrQTnpuWeUzy.get(m32629fZsNJMl())).mo32947oBRSAaY() && !this.f31919ixm[m32629fZsNJMl()].hasRemaining();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ByteBuffer m32636oBRSAaY() {
        if (!m32631ixm()) {
            return zzco.f32230zyhKqkFVOX;
        }
        ByteBuffer byteBuffer = this.f31919ixm[m32629fZsNJMl()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        m32630lCixm(zzco.f32230zyhKqkFVOX);
        return this.f31919ixm[m32629fZsNJMl()];
    }
}
