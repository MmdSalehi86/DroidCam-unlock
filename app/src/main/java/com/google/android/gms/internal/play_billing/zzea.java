package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class zzea extends zzed {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final byte[] f47055VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f47056RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f47057LdHgwGPDjtfZsNJM;

    public zzea(byte[] bArr, int i, int i2) {
        super(null);
        zzeg.m44106RSAaYbLdHgwGP(i, i + i2, bArr.length);
        this.f47055VOXoBRSAa = bArr;
        this.f47056RSAaY = i;
        this.f47057LdHgwGPDjtfZsNJM = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzeg mo44096DjtfZs(int i, int i2) {
        int iM44106RSAaYbLdHgwGP = zzeg.m44106RSAaYbLdHgwGP(i, i2, this.f47057LdHgwGPDjtfZsNJM);
        return iM44106RSAaYbLdHgwGP == 0 ? zzeg.f47059EcrQTnpuWeUz : new zzea(this.f47055VOXoBRSAa, this.f47056RSAaY + i, iM44106RSAaYbLdHgwGP);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte mo44097RSAaYb(int i) {
        return this.f47055VOXoBRSAa[this.f47056RSAaY + i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo44098qkFVOXoB(zzdx zzdxVar) throws zzel {
        ((zzek) zzdxVar).m44115VOXoBRSAa(this.f47055VOXoBRSAa, this.f47056RSAaY, this.f47057LdHgwGPDjtfZsNJM);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte mo44099ixm(int i) {
        int i2 = this.f47057LdHgwGPDjtfZsNJM;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f47055VOXoBRSAa[this.f47056RSAaY + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean mo44100zyhKq(zzeg zzegVar) {
        boolean z = zzegVar instanceof zzee;
        if (!z && !(zzegVar instanceof zzea)) {
            return zzegVar.mo44100zyhKq(this);
        }
        int i = this.f47057LdHgwGPDjtfZsNJM;
        if (i > zzegVar.mo44102qkFVOXoBRSAaY()) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > zzegVar.mo44102qkFVOXoBRSAaY()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + i + ", " + zzegVar.mo44102qkFVOXoBRSAaY());
        }
        if (z) {
            return zzeg.m44107zyhKqkFVOX(this.f47055VOXoBRSAa, this.f47056RSAaY, ((zzee) zzegVar).f47058VOXoBRSAa, 0, i);
        }
        if (zzegVar instanceof zzea) {
            zzea zzeaVar = (zzea) zzegVar;
            return zzeg.m44107zyhKqkFVOX(this.f47055VOXoBRSAa, this.f47056RSAaY, zzeaVar.f47055VOXoBRSAa, zzeaVar.f47056RSAaY, i);
        }
        zzeg zzegVarMo44096DjtfZs = zzegVar.mo44096DjtfZs(0, i);
        int i2 = this.f47056RSAaY;
        return zzegVarMo44096DjtfZs.equals(mo44096DjtfZs(i2, i + i2));
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int mo44101jtfZsNJMlC(int i, int i2, int i3) {
        return zzfm.m44258EcrQTnpuWeUzy(i, this.f47055VOXoBRSAa, this.f47056RSAaY, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzeg
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int mo44102qkFVOXoBRSAaY() {
        return this.f47057LdHgwGPDjtfZsNJM;
    }
}
