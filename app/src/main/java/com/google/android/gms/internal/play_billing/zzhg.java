package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhg {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzhg f47228jtfZsNJMlC = new zzhg(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int[] f47229EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f47230RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Object[] f47231ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f47232zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f47233oBRSAaY;

    public zzhg(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f47230RSAaYb = -1;
        this.f47232zyhKqkFVOX = i;
        this.f47229EcrQTnpuWeUzy = iArr;
        this.f47231ixm = objArr;
        this.f47233oBRSAaY = z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzhg m44396ixm() {
        return f47228jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzhg m44397jtfZsNJMlC() {
        return new zzhg(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzhg m44398oBRSAaY(zzhg zzhgVar, zzhg zzhgVar2) {
        int i = zzhgVar.f47232zyhKqkFVOX + zzhgVar2.f47232zyhKqkFVOX;
        int[] iArrCopyOf = Arrays.copyOf(zzhgVar.f47229EcrQTnpuWeUzy, i);
        System.arraycopy(zzhgVar2.f47229EcrQTnpuWeUzy, 0, iArrCopyOf, zzhgVar.f47232zyhKqkFVOX, zzhgVar2.f47232zyhKqkFVOX);
        Object[] objArrCopyOf = Arrays.copyOf(zzhgVar.f47231ixm, i);
        System.arraycopy(zzhgVar2.f47231ixm, 0, objArrCopyOf, zzhgVar.f47232zyhKqkFVOX, zzhgVar2.f47232zyhKqkFVOX);
        return new zzhg(i, iArrCopyOf, objArrCopyOf, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzhg)) {
            return false;
        }
        zzhg zzhgVar = (zzhg) obj;
        int i = this.f47232zyhKqkFVOX;
        if (i == zzhgVar.f47232zyhKqkFVOX) {
            int[] iArr = this.f47229EcrQTnpuWeUzy;
            int[] iArr2 = zzhgVar.f47229EcrQTnpuWeUzy;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f47231ixm;
            Object[] objArr2 = zzhgVar.f47231ixm;
            int i3 = this.f47232zyhKqkFVOX;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f47232zyhKqkFVOX;
        int i2 = i + 527;
        int[] iArr = this.f47229EcrQTnpuWeUzy;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.f47231ixm;
        int i6 = this.f47232zyhKqkFVOX;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m44399EcrQTnpuWeUzy() {
        int i = this.f47230RSAaYb;
        if (i != -1) {
            return i;
        }
        int iM44135EcrQTnpuWeUz = 0;
        for (int i2 = 0; i2 < this.f47232zyhKqkFVOX; i2++) {
            int i3 = this.f47229EcrQTnpuWeUzy[i2] >>> 3;
            zzeg zzegVar = (zzeg) this.f47231ixm[i2];
            int iM44135EcrQTnpuWeUz2 = zzen.m44135EcrQTnpuWeUz(8);
            int iM44135EcrQTnpuWeUz3 = zzen.m44135EcrQTnpuWeUz(16) + zzen.m44135EcrQTnpuWeUz(i3);
            int iM44135EcrQTnpuWeUz4 = zzen.m44135EcrQTnpuWeUz(24);
            int iMo44102qkFVOXoBRSAaY = zzegVar.mo44102qkFVOXoBRSAaY();
            iM44135EcrQTnpuWeUz += iM44135EcrQTnpuWeUz2 + iM44135EcrQTnpuWeUz2 + iM44135EcrQTnpuWeUz3 + iM44135EcrQTnpuWeUz4 + zzen.m44135EcrQTnpuWeUz(iMo44102qkFVOXoBRSAaY) + iMo44102qkFVOXoBRSAaY;
        }
        this.f47230RSAaYb = iM44135EcrQTnpuWeUz;
        return iM44135EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m44400DjtfZs(zzhs zzhsVar) {
        if (this.f47232zyhKqkFVOX != 0) {
            for (int i = 0; i < this.f47232zyhKqkFVOX; i++) {
                int i2 = this.f47229EcrQTnpuWeUzy[i];
                Object obj = this.f47231ixm[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzhsVar.mo44158RSAaYbLdHgwGP(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzhsVar.mo44144lCixm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzhsVar.mo44160Cixm(i4, (zzeg) obj);
                } else if (i3 == 3) {
                    zzhsVar.mo44152XoBRSAaYbLdHgw(i4);
                    ((zzhg) obj).m44400DjtfZs(zzhsVar);
                    zzhsVar.mo44164YbLdHgw(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzfn("Protocol message tag had invalid wire type."));
                    }
                    zzhsVar.mo44165puWeUzyhK(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhg m44401RSAaYb(zzhg zzhgVar) {
        if (zzhgVar.equals(f47228jtfZsNJMlC)) {
            return this;
        }
        m44408qkFVOXoBRSAaY();
        int i = this.f47232zyhKqkFVOX + zzhgVar.f47232zyhKqkFVOX;
        m44404qkFVOXoB(i);
        System.arraycopy(zzhgVar.f47229EcrQTnpuWeUzy, 0, this.f47229EcrQTnpuWeUzy, this.f47232zyhKqkFVOX, zzhgVar.f47232zyhKqkFVOX);
        System.arraycopy(zzhgVar.f47231ixm, 0, this.f47231ixm, this.f47232zyhKqkFVOX, zzhgVar.f47232zyhKqkFVOX);
        this.f47232zyhKqkFVOX = i;
        return this;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m44402fZsNJMl(int i, Object obj) {
        m44408qkFVOXoBRSAaY();
        m44404qkFVOXoB(this.f47232zyhKqkFVOX + 1);
        int[] iArr = this.f47229EcrQTnpuWeUzy;
        int i2 = this.f47232zyhKqkFVOX;
        iArr[i2] = i;
        this.f47231ixm[i2] = obj;
        this.f47232zyhKqkFVOX = i2 + 1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m44403lCixm(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f47232zyhKqkFVOX; i2++) {
            zzgl.m44286EcrQTnpuWeUzy(sb, i, String.valueOf(this.f47229EcrQTnpuWeUzy[i2] >>> 3), this.f47231ixm[i2]);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m44404qkFVOXoB(int i) {
        int[] iArr = this.f47229EcrQTnpuWeUzy;
        if (i > iArr.length) {
            int i2 = this.f47232zyhKqkFVOX;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f47229EcrQTnpuWeUzy = Arrays.copyOf(iArr, i);
            this.f47231ixm = Arrays.copyOf(this.f47231ixm, i);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m44405puWeUzyhK() {
        if (this.f47233oBRSAaY) {
            this.f47233oBRSAaY = false;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m44406zyhKqkFVOX() {
        int iM44135EcrQTnpuWeUz;
        int iM44136zyhKqkFVOX;
        int iM44135EcrQTnpuWeUz2;
        int i = this.f47230RSAaYb;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f47232zyhKqkFVOX; i3++) {
            int i4 = this.f47229EcrQTnpuWeUzy[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f47231ixm[i3]).getClass();
                    iM44135EcrQTnpuWeUz2 = zzen.m44135EcrQTnpuWeUz(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzeg zzegVar = (zzeg) this.f47231ixm[i3];
                    int iM44135EcrQTnpuWeUz3 = zzen.m44135EcrQTnpuWeUz(i7);
                    int iMo44102qkFVOXoBRSAaY = zzegVar.mo44102qkFVOXoBRSAaY();
                    iM44135EcrQTnpuWeUz2 = iM44135EcrQTnpuWeUz3 + zzen.m44135EcrQTnpuWeUz(iMo44102qkFVOXoBRSAaY) + iMo44102qkFVOXoBRSAaY;
                } else if (i6 == 3) {
                    int iM44135EcrQTnpuWeUz4 = zzen.m44135EcrQTnpuWeUz(i5 << 3);
                    iM44135EcrQTnpuWeUz = iM44135EcrQTnpuWeUz4 + iM44135EcrQTnpuWeUz4;
                    iM44136zyhKqkFVOX = ((zzhg) this.f47231ixm[i3]).m44406zyhKqkFVOX();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzfn("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f47231ixm[i3]).getClass();
                    iM44135EcrQTnpuWeUz2 = zzen.m44135EcrQTnpuWeUz(i5 << 3) + 4;
                }
                i2 += iM44135EcrQTnpuWeUz2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.f47231ixm[i3]).longValue();
                iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(i8);
                iM44136zyhKqkFVOX = zzen.m44136zyhKqkFVOX(jLongValue);
            }
            iM44135EcrQTnpuWeUz2 = iM44135EcrQTnpuWeUz + iM44136zyhKqkFVOX;
            i2 += iM44135EcrQTnpuWeUz2;
        }
        this.f47230RSAaYb = i2;
        return i2;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m44407YbLdHgwGPDjtfZsN(zzhs zzhsVar) {
        for (int i = 0; i < this.f47232zyhKqkFVOX; i++) {
            zzhsVar.mo44174OXoBRSAaYbL(this.f47229EcrQTnpuWeUzy[i] >>> 3, this.f47231ixm[i]);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m44408qkFVOXoBRSAaY() {
        if (!this.f47233oBRSAaY) {
            throw new UnsupportedOperationException();
        }
    }

    private zzhg() {
        this(0, new int[8], new Object[8], true);
    }
}
