package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzdn extends zzdc {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final CharSequence f45642VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f45643RSAaY = 0;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f45644LdHgwGPDjtfZsNJM = Integer.MAX_VALUE;

    public zzdn(zzdo zzdoVar, CharSequence charSequence) {
        this.f45642VOXoBRSAa = charSequence;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdc
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo41600EcrQTnpuWeUzy() {
        int iMo41607RSAaYb;
        int i = this.f45643RSAaY;
        while (true) {
            int i2 = this.f45643RSAaY;
            if (i2 == -1) {
                m41601ixm();
                return null;
            }
            int iMo41608jtfZsNJMlC = mo41608jtfZsNJMlC(i2);
            if (iMo41608jtfZsNJMlC == -1) {
                iMo41608jtfZsNJMlC = this.f45642VOXoBRSAa.length();
                this.f45643RSAaY = -1;
                iMo41607RSAaYb = -1;
            } else {
                iMo41607RSAaYb = mo41607RSAaYb(iMo41608jtfZsNJMlC);
                this.f45643RSAaY = iMo41607RSAaYb;
            }
            if (iMo41607RSAaYb != i) {
                if (i < iMo41608jtfZsNJMlC) {
                    this.f45642VOXoBRSAa.charAt(i);
                }
                if (i < iMo41608jtfZsNJMlC) {
                    this.f45642VOXoBRSAa.charAt(iMo41608jtfZsNJMlC - 1);
                }
                int i3 = this.f45644LdHgwGPDjtfZsNJM;
                if (i3 == 1) {
                    CharSequence charSequence = this.f45642VOXoBRSAa;
                    int length = charSequence.length();
                    this.f45643RSAaY = -1;
                    if (length > i) {
                        charSequence.charAt(length - 1);
                    }
                    iMo41608jtfZsNJMlC = length;
                } else {
                    this.f45644LdHgwGPDjtfZsNJM = i3 - 1;
                }
                return this.f45642VOXoBRSAa.subSequence(i, iMo41608jtfZsNJMlC).toString();
            }
            int i4 = iMo41607RSAaYb + 1;
            this.f45643RSAaY = i4;
            if (i4 > this.f45642VOXoBRSAa.length()) {
                this.f45643RSAaY = -1;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract int mo41607RSAaYb(int i);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract int mo41608jtfZsNJMlC(int i);
}
