package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzv extends zzk {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final CharSequence f45409VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzp f45410RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean f45412LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f45413jtfZsNJMlC = 0;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f45411zyhKqkFVO = Integer.MAX_VALUE;

    public zzv(zzw zzwVar, CharSequence charSequence) {
        this.f45410RSAaY = zzwVar.m41487EcrQTnpuWeUzy();
        this.f45412LdHgwGPDjtfZsNJM = zzwVar.m41488ixm();
        this.f45409VOXoBRSAa = charSequence;
    }

    @Override // com.google.android.gms.internal.common.zzk
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo41475EcrQTnpuWeUzy() {
        int iMo41485jtfZsNJMlC;
        int i = this.f45413jtfZsNJMlC;
        while (true) {
            int i2 = this.f45413jtfZsNJMlC;
            if (i2 == -1) {
                m41476ixm();
                return null;
            }
            int iMo41484RSAaYb = mo41484RSAaYb(i2);
            if (iMo41484RSAaYb == -1) {
                iMo41484RSAaYb = this.f45409VOXoBRSAa.length();
                this.f45413jtfZsNJMlC = -1;
                iMo41485jtfZsNJMlC = -1;
            } else {
                iMo41485jtfZsNJMlC = mo41485jtfZsNJMlC(iMo41484RSAaYb);
                this.f45413jtfZsNJMlC = iMo41485jtfZsNJMlC;
            }
            if (iMo41485jtfZsNJMlC == i) {
                int i3 = iMo41485jtfZsNJMlC + 1;
                this.f45413jtfZsNJMlC = i3;
                if (i3 > this.f45409VOXoBRSAa.length()) {
                    this.f45413jtfZsNJMlC = -1;
                }
            } else {
                if (i < iMo41484RSAaYb) {
                    this.f45409VOXoBRSAa.charAt(i);
                }
                if (i < iMo41484RSAaYb) {
                    this.f45409VOXoBRSAa.charAt(iMo41484RSAaYb - 1);
                }
                if (!this.f45412LdHgwGPDjtfZsNJM || i != iMo41484RSAaYb) {
                    int i4 = this.f45411zyhKqkFVO;
                    if (i4 == 1) {
                        CharSequence charSequence = this.f45409VOXoBRSAa;
                        int length = charSequence.length();
                        this.f45413jtfZsNJMlC = -1;
                        if (length > i) {
                            charSequence.charAt(length - 1);
                        }
                        iMo41484RSAaYb = length;
                    } else {
                        this.f45411zyhKqkFVO = i4 - 1;
                    }
                    return this.f45409VOXoBRSAa.subSequence(i, iMo41484RSAaYb).toString();
                }
                i = this.f45413jtfZsNJMlC;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract int mo41484RSAaYb(int i);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract int mo41485jtfZsNJMlC(int i);
}
