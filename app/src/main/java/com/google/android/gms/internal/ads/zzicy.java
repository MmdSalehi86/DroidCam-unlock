package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzicy extends zzicx {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final byte[] f43331VOXoBRSAa;

    public zzicy(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f43331VOXoBRSAa = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final byte mo39321DjtfZs(int i) {
        return this.f43331VOXoBRSAa[i];
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo39322EcrQTnpuWeU(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.f43331VOXoBRSAa, i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzicx
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final boolean mo39323XoBRSAaYbLdHgw(zzida zzidaVar, int i, int i2) {
        if (i2 > zzidaVar.mo39329qkFVOXoB()) {
            byte[] bArr = this.f43331VOXoBRSAa;
            int length = String.valueOf(i2).length();
            int length2 = bArr.length;
            StringBuilder sb = new StringBuilder(length + 18 + String.valueOf(length2).length());
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = i + i2;
        if (i3 <= zzidaVar.mo39329qkFVOXoB()) {
            if (zzidaVar instanceof zzicy) {
                return zzida.m39349qkFVOXoBRSAaY(this.f43331VOXoBRSAa, 0, ((zzicy) zzidaVar).f43331VOXoBRSAa, i, i2);
            }
            if (!(zzidaVar instanceof zzicu)) {
                return zzidaVar.mo39328RSAaYbLdHgwGP(i, i3).equals(mo39328RSAaYbLdHgwGP(0, i2));
            }
            zzicu zzicuVar = (zzicu) zzidaVar;
            return zzida.m39349qkFVOXoBRSAaY(this.f43331VOXoBRSAa, 0, zzicuVar.m39325eUzyhK(), zzicuVar.m39327OXoBRSAa() + i, i2);
        }
        int iMo39329qkFVOXoB = zzidaVar.mo39329qkFVOXoB();
        int length3 = String.valueOf(i).length();
        StringBuilder sb2 = new StringBuilder(length3 + 24 + String.valueOf(i2).length() + 2 + String.valueOf(iMo39329qkFVOXoB).length());
        sb2.append("Ran off end of other: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        sb2.append(", ");
        sb2.append(iMo39329qkFVOXoB);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final int mo39324lCixm(int i, int i2, int i3) {
        return zzier.m39648EcrQTnpuWeUzy(i, this.f43331VOXoBRSAa, i2, i3);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final /* synthetic */ byte[] m39337eUzyhK() {
        return this.f43331VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final boolean mo39326DjtfZsNJMl(zzida zzidaVar) {
        if (zzidaVar instanceof zzicy) {
            return Arrays.equals(this.f43331VOXoBRSAa, ((zzicy) zzidaVar).f43331VOXoBRSAa);
        }
        return zzidaVar instanceof zzicu ? mo39323XoBRSAaYbLdHgw(zzidaVar, 0, this.f43331VOXoBRSAa.length) : zzidaVar.mo39326DjtfZsNJMl(this);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final zzida mo39328RSAaYbLdHgwGP(int i, int i2) {
        byte[] bArr = this.f43331VOXoBRSAa;
        int iM39348jtfZsNJMlC = zzida.m39348jtfZsNJMlC(i, i2, bArr.length);
        return iM39348jtfZsNJMlC == 0 ? zzida.f43338EcrQTnpuWeUz : new zzicu(bArr, i, iM39348jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final int mo39329qkFVOXoB() {
        return this.f43331VOXoBRSAa.length;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final zzida mo39330zyhKq(int i, int i2) {
        byte[] bArr = this.f43331VOXoBRSAa;
        int iM39348jtfZsNJMlC = zzida.m39348jtfZsNJMlC(i, i2, bArr.length);
        return iM39348jtfZsNJMlC == 0 ? zzida.f43338EcrQTnpuWeUz : new zzicu(bArr, i, iM39348jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final zzide mo39331xm() {
        byte[] bArr = this.f43331VOXoBRSAa;
        return zzide.m39404jtfZsNJMlC(bArr, 0, bArr.length, true);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo39332OXoBRSAaYbL(zzicr zzicrVar) {
        byte[] bArr = this.f43331VOXoBRSAa;
        zzicrVar.mo39319zyhKqkFVOX(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final ByteBuffer mo39333zyhKqkFVOX() {
        return ByteBuffer.wrap(this.f43331VOXoBRSAa).asReadOnlyBuffer();
    }
}
