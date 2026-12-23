package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzoi {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzoi f46705jtfZsNJMlC = new zzoi(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int[] f46706EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f46707RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Object[] f46708ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f46709zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f46710oBRSAaY;

    public zzoi(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f46707RSAaYb = -1;
        this.f46709zyhKqkFVOX = i;
        this.f46706EcrQTnpuWeUzy = iArr;
        this.f46708ixm = objArr;
        this.f46710oBRSAaY = z;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzoi m43577EcrQTnpuWeUzy() {
        return new zzoi(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzoi m43578ixm(zzoi zzoiVar, zzoi zzoiVar2) {
        int i = zzoiVar.f46709zyhKqkFVOX + zzoiVar2.f46709zyhKqkFVOX;
        int[] iArrCopyOf = Arrays.copyOf(zzoiVar.f46706EcrQTnpuWeUzy, i);
        System.arraycopy(zzoiVar2.f46706EcrQTnpuWeUzy, 0, iArrCopyOf, zzoiVar.f46709zyhKqkFVOX, zzoiVar2.f46709zyhKqkFVOX);
        Object[] objArrCopyOf = Arrays.copyOf(zzoiVar.f46708ixm, i);
        System.arraycopy(zzoiVar2.f46708ixm, 0, objArrCopyOf, zzoiVar.f46709zyhKqkFVOX, zzoiVar2.f46709zyhKqkFVOX);
        return new zzoi(i, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzoi m43579zyhKqkFVOX() {
        return f46705jtfZsNJMlC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzoi)) {
            return false;
        }
        zzoi zzoiVar = (zzoi) obj;
        int i = this.f46709zyhKqkFVOX;
        if (i == zzoiVar.f46709zyhKqkFVOX) {
            int[] iArr = this.f46706EcrQTnpuWeUzy;
            int[] iArr2 = zzoiVar.f46706EcrQTnpuWeUzy;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f46708ixm;
            Object[] objArr2 = zzoiVar.f46708ixm;
            int i3 = this.f46709zyhKqkFVOX;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f46709zyhKqkFVOX;
        int i2 = i + 527;
        int[] iArr = this.f46706EcrQTnpuWeUzy;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.f46708ixm;
        int i6 = this.f46709zyhKqkFVOX;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzoi m43580DjtfZs(zzoi zzoiVar) {
        if (zzoiVar.equals(f46705jtfZsNJMlC)) {
            return this;
        }
        m43589oBRSAaY();
        int i = this.f46709zyhKqkFVOX + zzoiVar.f46709zyhKqkFVOX;
        m43584qkFVOXoB(i);
        System.arraycopy(zzoiVar.f46706EcrQTnpuWeUzy, 0, this.f46706EcrQTnpuWeUzy, this.f46709zyhKqkFVOX, zzoiVar.f46709zyhKqkFVOX);
        System.arraycopy(zzoiVar.f46708ixm, 0, this.f46708ixm, this.f46709zyhKqkFVOX, zzoiVar.f46709zyhKqkFVOX);
        this.f46709zyhKqkFVOX = i;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m43581RSAaYb() {
        if (this.f46710oBRSAaY) {
            this.f46710oBRSAaY = false;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m43582fZsNJMl(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f46709zyhKqkFVOX; i2++) {
            zznn.m43467EcrQTnpuWeUzy(sb, i, String.valueOf(this.f46706EcrQTnpuWeUzy[i2] >>> 3), this.f46708ixm[i2]);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m43583lCixm() {
        int iM43301ZsNJMlCixm;
        int iM43304zyhKqkFVOX;
        int iM43301ZsNJMlCixm2;
        int i = this.f46707RSAaYb;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f46709zyhKqkFVOX; i3++) {
            int i4 = this.f46706EcrQTnpuWeUzy[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f46708ixm[i3]).getClass();
                    iM43301ZsNJMlCixm2 = zzll.m43301ZsNJMlCixm(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzlg zzlgVar = (zzlg) this.f46708ixm[i3];
                    int iM43301ZsNJMlCixm3 = zzll.m43301ZsNJMlCixm(i7);
                    int iMo43262jtfZsNJMlC = zzlgVar.mo43262jtfZsNJMlC();
                    iM43301ZsNJMlCixm2 = iM43301ZsNJMlCixm3 + zzll.m43301ZsNJMlCixm(iMo43262jtfZsNJMlC) + iMo43262jtfZsNJMlC;
                } else if (i6 == 3) {
                    int iM43301ZsNJMlCixm4 = zzll.m43301ZsNJMlCixm(i5 << 3);
                    iM43301ZsNJMlCixm = iM43301ZsNJMlCixm4 + iM43301ZsNJMlCixm4;
                    iM43304zyhKqkFVOX = ((zzoi) this.f46708ixm[i3]).m43583lCixm();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzmp("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f46708ixm[i3]).getClass();
                    iM43301ZsNJMlCixm2 = zzll.m43301ZsNJMlCixm(i5 << 3) + 4;
                }
                i2 += iM43301ZsNJMlCixm2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.f46708ixm[i3]).longValue();
                iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(i8);
                iM43304zyhKqkFVOX = zzll.m43304zyhKqkFVOX(jLongValue);
            }
            iM43301ZsNJMlCixm2 = iM43301ZsNJMlCixm + iM43304zyhKqkFVOX;
            i2 += iM43301ZsNJMlCixm2;
        }
        this.f46707RSAaYb = i2;
        return i2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m43584qkFVOXoB(int i) {
        int[] iArr = this.f46706EcrQTnpuWeUzy;
        if (i > iArr.length) {
            int i2 = this.f46709zyhKqkFVOX;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f46706EcrQTnpuWeUzy = Arrays.copyOf(iArr, i);
            this.f46708ixm = Arrays.copyOf(this.f46708ixm, i);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m43585puWeUzyhK() {
        int i = this.f46707RSAaYb;
        if (i != -1) {
            return i;
        }
        int iM43301ZsNJMlCixm = 0;
        for (int i2 = 0; i2 < this.f46709zyhKqkFVOX; i2++) {
            int i3 = this.f46706EcrQTnpuWeUzy[i2] >>> 3;
            zzlg zzlgVar = (zzlg) this.f46708ixm[i2];
            int iM43301ZsNJMlCixm2 = zzll.m43301ZsNJMlCixm(8);
            int iM43301ZsNJMlCixm3 = zzll.m43301ZsNJMlCixm(16) + zzll.m43301ZsNJMlCixm(i3);
            int iM43301ZsNJMlCixm4 = zzll.m43301ZsNJMlCixm(24);
            int iMo43262jtfZsNJMlC = zzlgVar.mo43262jtfZsNJMlC();
            iM43301ZsNJMlCixm += iM43301ZsNJMlCixm2 + iM43301ZsNJMlCixm2 + iM43301ZsNJMlCixm3 + iM43301ZsNJMlCixm4 + zzll.m43301ZsNJMlCixm(iMo43262jtfZsNJMlC) + iMo43262jtfZsNJMlC;
        }
        this.f46707RSAaYb = iM43301ZsNJMlCixm;
        return iM43301ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m43586YbLdHgwGPDjtfZsN(int i, Object obj) {
        m43589oBRSAaY();
        m43584qkFVOXoB(this.f46709zyhKqkFVOX + 1);
        int[] iArr = this.f46706EcrQTnpuWeUzy;
        int i2 = this.f46709zyhKqkFVOX;
        iArr[i2] = i;
        this.f46708ixm[i2] = obj;
        this.f46709zyhKqkFVOX = i2 + 1;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m43587jtfZsNJMlC(zzou zzouVar) {
        for (int i = 0; i < this.f46709zyhKqkFVOX; i++) {
            zzouVar.mo43311lCixm(this.f46706EcrQTnpuWeUzy[i] >>> 3, this.f46708ixm[i]);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m43588qkFVOXoBRSAaY(zzou zzouVar) {
        if (this.f46709zyhKqkFVOX != 0) {
            for (int i = 0; i < this.f46709zyhKqkFVOX; i++) {
                int i2 = this.f46706EcrQTnpuWeUzy[i];
                Object obj = this.f46708ixm[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzouVar.mo43330ixm(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzouVar.mo43341qkFVOXoBRSAaY(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzouVar.mo43314EcrQTnpuWeU(i4, (zzlg) obj);
                } else if (i3 == 3) {
                    zzouVar.mo43310DjtfZs(i4);
                    ((zzoi) obj).m43588qkFVOXoBRSAaY(zzouVar);
                    zzouVar.mo43338AaYbLdHgwGPDjtfZ(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzmp("Protocol message tag had invalid wire type."));
                    }
                    zzouVar.mo43333puWeUzyhK(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m43589oBRSAaY() {
        if (!this.f46710oBRSAaY) {
            throw new UnsupportedOperationException();
        }
    }

    private zzoi() {
        this(0, new int[8], new Object[8], true);
    }
}
