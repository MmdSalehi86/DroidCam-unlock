package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzigu {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzigu f43574jtfZsNJMlC = new zzigu(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int[] f43575EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f43576RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Object[] f43577ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f43578zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f43579oBRSAaY;

    public zzigu(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f43576RSAaYb = -1;
        this.f43578zyhKqkFVOX = i;
        this.f43575EcrQTnpuWeUzy = iArr;
        this.f43577ixm = objArr;
        this.f43579oBRSAaY = z;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzigu m39830EcrQTnpuWeUzy() {
        return new zzigu();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzigu m39831ixm(zzigu zziguVar, zzigu zziguVar2) {
        int i = zziguVar.f43578zyhKqkFVOX + zziguVar2.f43578zyhKqkFVOX;
        int[] iArrCopyOf = Arrays.copyOf(zziguVar.f43575EcrQTnpuWeUzy, i);
        System.arraycopy(zziguVar2.f43575EcrQTnpuWeUzy, 0, iArrCopyOf, zziguVar.f43578zyhKqkFVOX, zziguVar2.f43578zyhKqkFVOX);
        Object[] objArrCopyOf = Arrays.copyOf(zziguVar.f43577ixm, i);
        System.arraycopy(zziguVar2.f43577ixm, 0, objArrCopyOf, zziguVar.f43578zyhKqkFVOX, zziguVar2.f43578zyhKqkFVOX);
        return new zzigu(i, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzigu m39832zyhKqkFVOX() {
        return f43574jtfZsNJMlC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzigu)) {
            return false;
        }
        zzigu zziguVar = (zzigu) obj;
        int i = this.f43578zyhKqkFVOX;
        if (i == zziguVar.f43578zyhKqkFVOX) {
            int[] iArr = this.f43575EcrQTnpuWeUzy;
            int[] iArr2 = zziguVar.f43575EcrQTnpuWeUzy;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f43577ixm;
            Object[] objArr2 = zziguVar.f43577ixm;
            int i3 = this.f43578zyhKqkFVOX;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f43578zyhKqkFVOX;
        int i2 = i + 527;
        int[] iArr = this.f43575EcrQTnpuWeUzy;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.f43577ixm;
        int i6 = this.f43578zyhKqkFVOX;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzigu m39833DjtfZs(zzigu zziguVar) {
        if (zziguVar.equals(f43574jtfZsNJMlC)) {
            return this;
        }
        m39842oBRSAaY();
        int i = this.f43578zyhKqkFVOX + zziguVar.f43578zyhKqkFVOX;
        m39837qkFVOXoB(i);
        System.arraycopy(zziguVar.f43575EcrQTnpuWeUzy, 0, this.f43575EcrQTnpuWeUzy, this.f43578zyhKqkFVOX, zziguVar.f43578zyhKqkFVOX);
        System.arraycopy(zziguVar.f43577ixm, 0, this.f43577ixm, this.f43578zyhKqkFVOX, zziguVar.f43578zyhKqkFVOX);
        this.f43578zyhKqkFVOX = i;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m39834RSAaYb() {
        if (this.f43579oBRSAaY) {
            this.f43579oBRSAaY = false;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m39835fZsNJMl(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f43578zyhKqkFVOX; i2++) {
            zzifr.m39689EcrQTnpuWeUzy(sb, i, String.valueOf(this.f43575EcrQTnpuWeUzy[i2] >>> 3), this.f43577ixm[i2]);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m39836lCixm() {
        int iM39492ixm;
        int iM39491RSAaYb;
        int iM39492ixm2;
        int i = this.f43576RSAaYb;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f43578zyhKqkFVOX; i3++) {
            int i4 = this.f43575EcrQTnpuWeUzy[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f43577ixm[i3]).getClass();
                    iM39492ixm2 = zzidj.m39492ixm(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzida zzidaVar = (zzida) this.f43577ixm[i3];
                    int iM39492ixm3 = zzidj.m39492ixm(i7);
                    int iMo39329qkFVOXoB = zzidaVar.mo39329qkFVOXoB();
                    iM39492ixm2 = iM39492ixm3 + zzidj.m39492ixm(iMo39329qkFVOXoB) + iMo39329qkFVOXoB;
                } else if (i6 == 3) {
                    int iM39492ixm4 = zzidj.m39492ixm(i5 << 3);
                    iM39492ixm = iM39492ixm4 + iM39492ixm4;
                    iM39491RSAaYb = ((zzigu) this.f43577ixm[i3]).m39836lCixm();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzies("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f43577ixm[i3]).getClass();
                    iM39492ixm2 = zzidj.m39492ixm(i5 << 3) + 4;
                }
                i2 += iM39492ixm2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.f43577ixm[i3]).longValue();
                iM39492ixm = zzidj.m39492ixm(i8);
                iM39491RSAaYb = zzidj.m39491RSAaYb(jLongValue);
            }
            iM39492ixm2 = iM39492ixm + iM39491RSAaYb;
            i2 += iM39492ixm2;
        }
        this.f43576RSAaYb = i2;
        return i2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m39837qkFVOXoB(int i) {
        int[] iArr = this.f43575EcrQTnpuWeUzy;
        if (i > iArr.length) {
            int i2 = this.f43578zyhKqkFVOX;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f43575EcrQTnpuWeUzy = Arrays.copyOf(iArr, i);
            this.f43577ixm = Arrays.copyOf(this.f43577ixm, i);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m39838puWeUzyhK() {
        int i = this.f43576RSAaYb;
        if (i != -1) {
            return i;
        }
        int iM39492ixm = 0;
        for (int i2 = 0; i2 < this.f43578zyhKqkFVOX; i2++) {
            int i3 = this.f43575EcrQTnpuWeUzy[i2] >>> 3;
            zzida zzidaVar = (zzida) this.f43577ixm[i2];
            int iM39492ixm2 = zzidj.m39492ixm(8);
            int iM39492ixm3 = zzidj.m39492ixm(16) + zzidj.m39492ixm(i3);
            int iM39492ixm4 = zzidj.m39492ixm(24);
            int iMo39329qkFVOXoB = zzidaVar.mo39329qkFVOXoB();
            iM39492ixm += iM39492ixm2 + iM39492ixm2 + iM39492ixm3 + iM39492ixm4 + zzidj.m39492ixm(iMo39329qkFVOXoB) + iMo39329qkFVOXoB;
        }
        this.f43576RSAaYb = iM39492ixm;
        return iM39492ixm;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m39839YbLdHgwGPDjtfZsN(int i, Object obj) {
        m39842oBRSAaY();
        m39837qkFVOXoB(this.f43578zyhKqkFVOX + 1);
        int[] iArr = this.f43575EcrQTnpuWeUzy;
        int i2 = this.f43578zyhKqkFVOX;
        iArr[i2] = i;
        this.f43577ixm[i2] = obj;
        this.f43578zyhKqkFVOX = i2 + 1;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m39840jtfZsNJMlC(zzihi zzihiVar) {
        for (int i = 0; i < this.f43578zyhKqkFVOX; i++) {
            zzihiVar.mo39499lCixm(this.f43575EcrQTnpuWeUzy[i] >>> 3, this.f43577ixm[i]);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m39841qkFVOXoBRSAaY(zzihi zzihiVar) {
        if (this.f43578zyhKqkFVOX != 0) {
            for (int i = 0; i < this.f43578zyhKqkFVOX; i++) {
                int i2 = this.f43575EcrQTnpuWeUzy[i];
                Object obj = this.f43577ixm[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzihiVar.mo39518ixm(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzihiVar.mo39529qkFVOXoBRSAaY(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzihiVar.mo39514OXoBRSAa(i4, (zzida) obj);
                } else if (i3 == 3) {
                    zzihiVar.mo39498DjtfZs(i4);
                    ((zzigu) obj).m39841qkFVOXoBRSAaY(zzihiVar);
                    zzihiVar.mo39526AaYbLdHgwGPDjtfZ(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzies("Protocol message tag had invalid wire type."));
                    }
                    zzihiVar.mo39522puWeUzyhK(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m39842oBRSAaY() {
        if (!this.f43579oBRSAaY) {
            throw new UnsupportedOperationException();
        }
    }

    private zzigu() {
        this(0, new int[8], new Object[8], true);
    }
}
