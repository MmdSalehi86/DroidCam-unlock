package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f41851EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f41852RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f41853ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] f41854zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f41855oBRSAaY = 0;

    public zzgw(byte[] bArr, int i, int i2) {
        this.f41854zyhKqkFVOX = bArr;
        this.f41853ixm = i;
        this.f41852RSAaYb = i;
        this.f41851EcrQTnpuWeUzy = i2;
        m37524YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m37517EcrQTnpuWeUzy(int i) {
        int i2 = this.f41852RSAaYb;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f41852RSAaYb = i4;
        int i5 = this.f41855oBRSAaY + (i - (i3 * 8));
        this.f41855oBRSAaY = i5;
        if (i5 > 7) {
            this.f41852RSAaYb = i4 + 1;
            this.f41855oBRSAaY = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f41852RSAaYb) {
                m37524YbLdHgwGPDjtfZsN();
                return;
            } else if (m37519fZsNJMl(i2)) {
                this.f41852RSAaYb++;
                i2 += 2;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m37518RSAaYb(int i) {
        int i2 = this.f41852RSAaYb;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f41855oBRSAaY + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 > this.f41851EcrQTnpuWeUzy) {
                break;
            }
            if (m37519fZsNJMl(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f41851EcrQTnpuWeUzy;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m37519fZsNJMl(int i) {
        int i2 = i - 2;
        if (this.f41853ixm > i2 || i >= this.f41851EcrQTnpuWeUzy) {
            return false;
        }
        byte[] bArr = this.f41854zyhKqkFVOX;
        return bArr[i] == 3 && bArr[i2] == 0 && bArr[i + (-1)] == 0;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m37520lCixm() {
        int i = 0;
        while (!m37527oBRSAaY()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? m37525jtfZsNJMlC(i) : 0);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m37521ixm() {
        int i = this.f41855oBRSAaY;
        if (i > 0) {
            m37517EcrQTnpuWeUzy(8 - i);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m37522puWeUzyhK() {
        int iM37520lCixm = m37520lCixm();
        return (iM37520lCixm % 2 == 0 ? -1 : 1) * ((iM37520lCixm + 1) / 2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m37523zyhKqkFVOX() {
        int i = this.f41855oBRSAaY + 1;
        this.f41855oBRSAaY = i;
        if (i == 8) {
            this.f41855oBRSAaY = 0;
            int i2 = this.f41852RSAaYb;
            this.f41852RSAaYb = i2 + (true == m37519fZsNJMl(i2 + 1) ? 2 : 1);
        }
        m37524YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m37524YbLdHgwGPDjtfZsN() {
        int i;
        int i2 = this.f41852RSAaYb;
        boolean z = false;
        if (i2 >= 0 && (i2 < (i = this.f41851EcrQTnpuWeUzy) || (i2 == i && this.f41855oBRSAaY == 0))) {
            z = true;
        }
        zzgtj.m37382lCixm(z);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m37525jtfZsNJMlC(int i) {
        int i2;
        this.f41855oBRSAaY += i;
        int i3 = 0;
        while (true) {
            i2 = this.f41855oBRSAaY;
            int i4 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.f41855oBRSAaY = i5;
            byte[] bArr = this.f41854zyhKqkFVOX;
            int i6 = this.f41852RSAaYb;
            i3 |= (bArr[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i5;
            if (true != m37519fZsNJMl(i6 + 1)) {
                i4 = 1;
            }
            this.f41852RSAaYb = i6 + i4;
        }
        byte[] bArr2 = this.f41854zyhKqkFVOX;
        int i7 = this.f41852RSAaYb;
        int i8 = i3 | ((bArr2[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - i2));
        int i9 = 32 - i;
        if (i2 == 8) {
            this.f41855oBRSAaY = 0;
            this.f41852RSAaYb = i7 + (true != m37519fZsNJMl(i7 + 1) ? 1 : 2);
        }
        int i10 = ((-1) >>> i9) & i8;
        m37524YbLdHgwGPDjtfZsN();
        return i10;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m37526qkFVOXoBRSAaY() {
        return m37520lCixm();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m37527oBRSAaY() {
        int i = this.f41854zyhKqkFVOX[this.f41852RSAaYb] & (128 >> this.f41855oBRSAaY);
        m37523zyhKqkFVOX();
        return i != 0;
    }
}
