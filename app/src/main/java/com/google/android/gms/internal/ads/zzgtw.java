package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgtw extends zzgsr {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final CharSequence f41736VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f41737RSAaY = 0;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f41738LdHgwGPDjtfZsNJM = Integer.MAX_VALUE;

    public zzgtw(zzgty zzgtyVar, CharSequence charSequence) {
        this.f41736VOXoBRSAa = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.zzgsr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo37355EcrQTnpuWeUzy() {
        int iMo37396jtfZsNJMlC;
        int i = this.f41737RSAaY;
        while (true) {
            int i2 = this.f41737RSAaY;
            if (i2 == -1) {
                m37356ixm();
                return null;
            }
            int iMo37395RSAaYb = mo37395RSAaYb(i2);
            if (iMo37395RSAaYb == -1) {
                iMo37395RSAaYb = this.f41736VOXoBRSAa.length();
                this.f41737RSAaY = -1;
                iMo37396jtfZsNJMlC = -1;
            } else {
                iMo37396jtfZsNJMlC = mo37396jtfZsNJMlC(iMo37395RSAaYb);
                this.f41737RSAaY = iMo37396jtfZsNJMlC;
            }
            if (iMo37396jtfZsNJMlC != i) {
                if (i < iMo37395RSAaYb) {
                    this.f41736VOXoBRSAa.charAt(i);
                }
                if (i < iMo37395RSAaYb) {
                    this.f41736VOXoBRSAa.charAt(iMo37395RSAaYb - 1);
                }
                int i3 = this.f41738LdHgwGPDjtfZsNJM;
                if (i3 == 1) {
                    CharSequence charSequence = this.f41736VOXoBRSAa;
                    int length = charSequence.length();
                    this.f41737RSAaY = -1;
                    if (length > i) {
                        charSequence.charAt(length - 1);
                    }
                    iMo37395RSAaYb = length;
                } else {
                    this.f41738LdHgwGPDjtfZsNJM = i3 - 1;
                }
                return this.f41736VOXoBRSAa.subSequence(i, iMo37395RSAaYb).toString();
            }
            int i4 = iMo37396jtfZsNJMlC + 1;
            this.f41737RSAaY = i4;
            if (i4 > this.f41736VOXoBRSAa.length()) {
                this.f41737RSAaY = -1;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract int mo37395RSAaYb(int i);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract int mo37396jtfZsNJMlC(int i);
}
