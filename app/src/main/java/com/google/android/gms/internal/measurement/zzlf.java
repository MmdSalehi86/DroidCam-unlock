package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
class zzlf extends zzle {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final byte[] f46533VOXoBRSAa;

    public zzlf(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f46533VOXoBRSAa = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzlg) || mo43262jtfZsNJMlC() != ((zzlg) obj).mo43262jtfZsNJMlC()) {
            return false;
        }
        if (mo43262jtfZsNJMlC() == 0) {
            return true;
        }
        if (!(obj instanceof zzlf)) {
            return obj.equals(this);
        }
        zzlf zzlfVar = (zzlf) obj;
        int iM43270RSAaYbLdHgwGP = m43270RSAaYbLdHgwGP();
        int iM43270RSAaYbLdHgwGP2 = zzlfVar.m43270RSAaYbLdHgwGP();
        if (iM43270RSAaYbLdHgwGP != 0 && iM43270RSAaYbLdHgwGP2 != 0 && iM43270RSAaYbLdHgwGP != iM43270RSAaYbLdHgwGP2) {
            return false;
        }
        int iMo43262jtfZsNJMlC = mo43262jtfZsNJMlC();
        if (iMo43262jtfZsNJMlC > zzlfVar.mo43262jtfZsNJMlC()) {
            int iMo43262jtfZsNJMlC2 = mo43262jtfZsNJMlC();
            StringBuilder sb = new StringBuilder(String.valueOf(iMo43262jtfZsNJMlC).length() + 18 + String.valueOf(iMo43262jtfZsNJMlC2).length());
            sb.append("Length too large: ");
            sb.append(iMo43262jtfZsNJMlC);
            sb.append(iMo43262jtfZsNJMlC2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iMo43262jtfZsNJMlC > zzlfVar.mo43262jtfZsNJMlC()) {
            int iMo43262jtfZsNJMlC3 = zzlfVar.mo43262jtfZsNJMlC();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo43262jtfZsNJMlC).length() + 27 + String.valueOf(iMo43262jtfZsNJMlC3).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(iMo43262jtfZsNJMlC);
            sb2.append(", ");
            sb2.append(iMo43262jtfZsNJMlC3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f46533VOXoBRSAa;
        byte[] bArr2 = zzlfVar.f46533VOXoBRSAa;
        zzlfVar.mo43263zyhKqkFVOX();
        int i = 0;
        int i2 = 0;
        while (i < iMo43262jtfZsNJMlC) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo43265DjtfZs(zzky zzkyVar) {
        ((zzlj) zzkyVar).m43279EcrQTnpuWeU(this.f46533VOXoBRSAa, 0, mo43262jtfZsNJMlC());
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public byte mo43260RSAaYb(int i) {
        return this.f46533VOXoBRSAa[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int mo43266qkFVOXoB(int i, int i2, int i3) {
        return zzmo.m43433ixm(i, this.f46533VOXoBRSAa, 0, i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public byte mo43261ixm(int i) {
        return this.f46533VOXoBRSAa[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public int mo43262jtfZsNJMlC() {
        return this.f46533VOXoBRSAa.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzlg mo43267qkFVOXoBRSAaY(int i, int i2) {
        int iM43268EcrQTnpuWeU = zzlg.m43268EcrQTnpuWeU(0, i2, mo43262jtfZsNJMlC());
        return iM43268EcrQTnpuWeU == 0 ? zzlg.f46534EcrQTnpuWeUz : new zzlb(this.f46533VOXoBRSAa, 0, iM43268EcrQTnpuWeU);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public int mo43263zyhKqkFVOX() {
        return 0;
    }
}
