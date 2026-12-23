package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class zzes {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f38176EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f38177RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f38178ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] f38179zyhKqkFVOX;

    public zzes(byte[] bArr, int i) {
        this.f38179zyhKqkFVOX = bArr;
        this.f38177RSAaYb = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m35109EcrQTnpuWeUzy(byte[] bArr, int i) {
        this.f38179zyhKqkFVOX = bArr;
        this.f38176EcrQTnpuWeUzy = 0;
        this.f38178ixm = 0;
        this.f38177RSAaYb = i;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m35110DjtfZs(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = 0;
        while (true) {
            i3 = i2 >> 3;
            if (i4 >= i3) {
                break;
            }
            byte[] bArr2 = this.f38179zyhKqkFVOX;
            int i5 = this.f38176EcrQTnpuWeUzy;
            int i6 = i5 + 1;
            this.f38176EcrQTnpuWeUzy = i6;
            byte b = bArr2[i5];
            int i7 = this.f38178ixm;
            byte b2 = (byte) (b << i7);
            bArr[i4] = b2;
            bArr[i4] = (byte) (((bArr2[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - i7)) | b2);
            i4++;
        }
        int i8 = i2 & 7;
        if (i8 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (255 >> i8));
        bArr[i3] = b3;
        int i9 = this.f38178ixm;
        if (i9 + i8 > 8) {
            byte[] bArr3 = this.f38179zyhKqkFVOX;
            int i10 = this.f38176EcrQTnpuWeUzy;
            this.f38176EcrQTnpuWeUzy = i10 + 1;
            b3 = (byte) (b3 | ((bArr3[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i9));
            bArr[i3] = b3;
            i9 -= 8;
        }
        int i11 = i9 + i8;
        this.f38178ixm = i11;
        byte[] bArr4 = this.f38179zyhKqkFVOX;
        int i12 = this.f38176EcrQTnpuWeUzy;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i8))) | b3);
        if (i11 == 8) {
            this.f38178ixm = 0;
            this.f38176EcrQTnpuWeUzy = i12 + 1;
        }
        m35124zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m35111RSAaYb() {
        return (this.f38176EcrQTnpuWeUzy * 8) + this.f38178ixm;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m35112fZsNJMl(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f38178ixm += i;
        int i3 = 0;
        while (true) {
            i2 = this.f38178ixm;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f38178ixm = i4;
            byte[] bArr = this.f38179zyhKqkFVOX;
            int i5 = this.f38176EcrQTnpuWeUzy;
            this.f38176EcrQTnpuWeUzy = i5 + 1;
            i3 |= (bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i4;
        }
        byte[] bArr2 = this.f38179zyhKqkFVOX;
        int i6 = this.f38176EcrQTnpuWeUzy;
        int i7 = i3 | ((bArr2[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - i2));
        int i8 = 32 - i;
        if (i2 == 8) {
            this.f38178ixm = 0;
            this.f38176EcrQTnpuWeUzy = i6 + 1;
        }
        int i9 = ((-1) >>> i8) & i7;
        m35124zyhKqkFVOX();
        return i9;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m35113EcrQTnpuWeU(int i, int i2) {
        int iMin = Math.min(8 - this.f38178ixm, 14);
        int i3 = this.f38178ixm;
        int i4 = (8 - i3) - iMin;
        byte[] bArr = this.f38179zyhKqkFVOX;
        int i5 = this.f38176EcrQTnpuWeUzy;
        byte b = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        bArr[i5] = b;
        int i6 = 14 - iMin;
        int i7 = i & 16383;
        bArr[i5] = (byte) (b | ((i7 >>> i6) << i4));
        int i8 = i5 + 1;
        while (i6 > 8) {
            i6 -= 8;
            this.f38179zyhKqkFVOX[i8] = (byte) (i7 >>> i6);
            i8++;
        }
        int i9 = 8 - i6;
        byte[] bArr2 = this.f38179zyhKqkFVOX;
        byte b2 = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = b2;
        bArr2[i8] = (byte) (((i7 & ((1 << i6) - 1)) << i9) | b2);
        m35118puWeUzyhK(14);
        m35124zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m35114lCixm() {
        int i = this.f38179zyhKqkFVOX[this.f38176EcrQTnpuWeUzy] & (128 >> this.f38178ixm);
        m35123qkFVOXoBRSAaY();
        return i != 0;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m35115RSAaYbLdHgwGP(int i) {
        zzgtj.m37382lCixm(this.f38178ixm == 0);
        this.f38176EcrQTnpuWeUzy += i;
        m35124zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m35116qkFVOXoB() {
        if (this.f38178ixm == 0) {
            return;
        }
        this.f38178ixm = 0;
        this.f38176EcrQTnpuWeUzy++;
        m35124zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m35117ixm() {
        return ((this.f38177RSAaYb - this.f38176EcrQTnpuWeUzy) * 8) - this.f38178ixm;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m35118puWeUzyhK(int i) {
        int i2 = i / 8;
        int i3 = this.f38176EcrQTnpuWeUzy + i2;
        this.f38176EcrQTnpuWeUzy = i3;
        int i4 = this.f38178ixm + (i - (i2 * 8));
        this.f38178ixm = i4;
        if (i4 > 7) {
            this.f38176EcrQTnpuWeUzy = i3 + 1;
            this.f38178ixm = i4 - 8;
        }
        m35124zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m35119zyhKqkFVOX(zzet zzetVar) {
        m35109EcrQTnpuWeUzy(zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35183jtfZsNJMlC());
        m35122jtfZsNJMlC(zzetVar.m35140lCixm() * 8);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final long m35120YbLdHgwGPDjtfZsN(int i) {
        if (i <= 32) {
            int iM35112fZsNJMl = m35112fZsNJMl(i);
            String str = zzfl.f39469zyhKqkFVOX;
            return 4294967295L & ((long) iM35112fZsNJMl);
        }
        int iM35112fZsNJMl2 = m35112fZsNJMl(i - 32);
        int iM35112fZsNJMl3 = m35112fZsNJMl(32);
        String str2 = zzfl.f39469zyhKqkFVOX;
        return (4294967295L & ((long) iM35112fZsNJMl3)) | ((((long) iM35112fZsNJMl2) & 4294967295L) << 32);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m35121zyhKq(byte[] bArr, int i, int i2) {
        zzgtj.m37382lCixm(this.f38178ixm == 0);
        System.arraycopy(this.f38179zyhKqkFVOX, this.f38176EcrQTnpuWeUzy, bArr, 0, i2);
        this.f38176EcrQTnpuWeUzy += i2;
        m35124zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m35122jtfZsNJMlC(int i) {
        int i2 = i / 8;
        this.f38176EcrQTnpuWeUzy = i2;
        this.f38178ixm = i - (i2 * 8);
        m35124zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m35123qkFVOXoBRSAaY() {
        int i = this.f38178ixm + 1;
        this.f38178ixm = i;
        if (i == 8) {
            this.f38178ixm = 0;
            this.f38176EcrQTnpuWeUzy++;
        }
        m35124zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m35124zyhKqkFVOX() {
        int i;
        int i2 = this.f38176EcrQTnpuWeUzy;
        boolean z = false;
        if (i2 >= 0 && (i2 < (i = this.f38177RSAaYb) || (i2 == i && this.f38178ixm == 0))) {
            z = true;
        }
        zzgtj.m37382lCixm(z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m35125oBRSAaY() {
        zzgtj.m37382lCixm(this.f38178ixm == 0);
        return this.f38176EcrQTnpuWeUzy;
    }

    public zzes() {
        this.f38179zyhKqkFVOX = zzfl.f39464EcrQTnpuWeUzy;
    }
}
