package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class zzicu extends zzicx {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final byte[] f43328VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f43329RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f43330LdHgwGPDjtfZsNJM;

    public zzicu(byte[] bArr, int i, int i2) {
        super(null);
        zzida.m39348jtfZsNJMlC(i, i + i2, bArr.length);
        this.f43328VOXoBRSAa = bArr;
        this.f43329RSAaY = i;
        this.f43330LdHgwGPDjtfZsNJM = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final byte mo39321DjtfZs(int i) {
        return this.f43328VOXoBRSAa[this.f43329RSAaY + i];
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo39322EcrQTnpuWeU(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.f43328VOXoBRSAa, this.f43329RSAaY + i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzicx
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean mo39323XoBRSAaYbLdHgw(zzida zzidaVar, int i, int i2) {
        if (i2 > zzidaVar.mo39329qkFVOXoB()) {
            int i3 = this.f43330LdHgwGPDjtfZsNJM;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 18 + String.valueOf(i3).length());
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(i3);
            throw new IllegalArgumentException(sb.toString());
        }
        int i4 = i + i2;
        if (i4 <= zzidaVar.mo39329qkFVOXoB()) {
            if (zzidaVar instanceof zzicy) {
                return zzida.m39349qkFVOXoBRSAaY(this.f43328VOXoBRSAa, this.f43329RSAaY, ((zzicy) zzidaVar).m39337eUzyhK(), i, i2);
            }
            if (zzidaVar instanceof zzicu) {
                zzicu zzicuVar = (zzicu) zzidaVar;
                return zzida.m39349qkFVOXoBRSAaY(this.f43328VOXoBRSAa, this.f43329RSAaY, zzicuVar.f43328VOXoBRSAa, zzicuVar.f43329RSAaY + i, i2);
            }
            zzida zzidaVarMo39328RSAaYbLdHgwGP = zzidaVar.mo39328RSAaYbLdHgwGP(i, i4);
            int i5 = this.f43329RSAaY;
            return zzidaVarMo39328RSAaYbLdHgwGP.equals(mo39328RSAaYbLdHgwGP(i5, i2 + i5));
        }
        int iMo39329qkFVOXoB = zzidaVar.mo39329qkFVOXoB();
        int length = String.valueOf(i).length();
        StringBuilder sb2 = new StringBuilder(length + 24 + String.valueOf(i2).length() + 2 + String.valueOf(iMo39329qkFVOXoB).length());
        sb2.append("Ran off end of other: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        sb2.append(", ");
        sb2.append(iMo39329qkFVOXoB);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int mo39324lCixm(int i, int i2, int i3) {
        return zzier.m39648EcrQTnpuWeUzy(i, this.f43328VOXoBRSAa, this.f43329RSAaY + i2, i3);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final /* synthetic */ byte[] m39325eUzyhK() {
        return this.f43328VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean mo39326DjtfZsNJMl(zzida zzidaVar) {
        return ((zzidaVar instanceof zzicy) || (zzidaVar instanceof zzicu)) ? mo39323XoBRSAaYbLdHgw(zzidaVar, 0, this.f43330LdHgwGPDjtfZsNJM) : zzidaVar.mo39326DjtfZsNJMl(this);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final /* synthetic */ int m39327OXoBRSAa() {
        return this.f43329RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzida mo39328RSAaYbLdHgwGP(int i, int i2) {
        int iM39348jtfZsNJMlC = zzida.m39348jtfZsNJMlC(i, i2, this.f43330LdHgwGPDjtfZsNJM);
        return iM39348jtfZsNJMlC == 0 ? zzida.f43338EcrQTnpuWeUz : new zzicu(this.f43328VOXoBRSAa, this.f43329RSAaY + i, iM39348jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int mo39329qkFVOXoB() {
        return this.f43330LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzida mo39330zyhKq(int i, int i2) {
        int iM39348jtfZsNJMlC = zzida.m39348jtfZsNJMlC(i, i2, this.f43330LdHgwGPDjtfZsNJM);
        return iM39348jtfZsNJMlC == 0 ? zzida.f43338EcrQTnpuWeUz : new zzicu(this.f43328VOXoBRSAa, this.f43329RSAaY + i, iM39348jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final zzide mo39331xm() {
        return zzide.m39404jtfZsNJMlC(this.f43328VOXoBRSAa, this.f43329RSAaY, this.f43330LdHgwGPDjtfZsNJM, true);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo39332OXoBRSAaYbL(zzicr zzicrVar) {
        zzicrVar.mo39319zyhKqkFVOX(this.f43328VOXoBRSAa, this.f43329RSAaY, this.f43330LdHgwGPDjtfZsNJM);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final ByteBuffer mo39333zyhKqkFVOX() {
        return ByteBuffer.wrap(this.f43328VOXoBRSAa, this.f43329RSAaY, this.f43330LdHgwGPDjtfZsNJM).asReadOnlyBuffer();
    }
}
