package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.internal.Buffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzigg extends zzida {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final int[] f43552lCixm = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f43553VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzida f43554RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int f43555zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzida f43556LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int f43557jtfZsNJMlC;

    public /* synthetic */ zzigg(zzida zzidaVar, zzida zzidaVar2, byte[] bArr) {
        this(zzidaVar, zzidaVar2);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static int m39756OXoBRS(int i) {
        int[] iArr = f43552lCixm;
        int length = iArr.length;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static zzida m39757eUzyhK(zzida zzidaVar, zzida zzidaVar2) {
        int iMo39329qkFVOXoB = zzidaVar.mo39329qkFVOXoB();
        int iMo39329qkFVOXoB2 = zzidaVar2.mo39329qkFVOXoB();
        byte[] bArr = new byte[iMo39329qkFVOXoB + iMo39329qkFVOXoB2];
        zzidaVar.m39352Cixm(bArr, 0, 0, iMo39329qkFVOXoB);
        zzidaVar2.m39352Cixm(bArr, 0, iMo39329qkFVOXoB, iMo39329qkFVOXoB2);
        return zzida.m39344zyhKqkFVO(bArr);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static zzida m39758OXoBRSAa(zzida zzidaVar, zzida zzidaVar2) {
        if (zzidaVar2.mo39329qkFVOXoB() == 0) {
            return zzidaVar;
        }
        if (zzidaVar.mo39329qkFVOXoB() == 0) {
            return zzidaVar2;
        }
        int iMo39329qkFVOXoB = zzidaVar.mo39329qkFVOXoB() + zzidaVar2.mo39329qkFVOXoB();
        if (iMo39329qkFVOXoB < 128) {
            return m39757eUzyhK(zzidaVar, zzidaVar2);
        }
        if (zzidaVar instanceof zzigg) {
            zzigg zziggVar = (zzigg) zzidaVar;
            zzida zzidaVar3 = zziggVar.f43556LdHgwGPDjtfZsNJM;
            if (zzidaVar3.mo39329qkFVOXoB() + zzidaVar2.mo39329qkFVOXoB() < 128) {
                return new zzigg(zziggVar.f43554RSAaY, m39757eUzyhK(zzidaVar3, zzidaVar2));
            }
            zzida zzidaVar4 = zziggVar.f43554RSAaY;
            if (zzidaVar4.mo39335sNJMlCixm() > zzidaVar3.mo39335sNJMlCixm() && zziggVar.f43555zyhKqkFVO > zzidaVar2.mo39335sNJMlCixm()) {
                return new zzigg(zzidaVar4, new zzigg(zzidaVar3, zzidaVar2));
            }
        }
        return iMo39329qkFVOXoB >= m39756OXoBRS(Math.max(zzidaVar.mo39335sNJMlCixm(), zzidaVar2.mo39335sNJMlCixm()) + 1) ? new zzigg(zzidaVar, zzidaVar2) : zzige.m39753zyhKqkFVOX(zzidaVar, zzidaVar2, new ArrayDeque());
    }

    @Override // com.google.android.gms.internal.ads.zzida, java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new zzigd(this);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final byte mo39321DjtfZs(int i) {
        int i2 = this.f43557jtfZsNJMlC;
        return i < i2 ? this.f43554RSAaY.mo39321DjtfZs(i) : this.f43556LdHgwGPDjtfZsNJM.mo39321DjtfZs(i - i2);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo39322EcrQTnpuWeU(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.f43557jtfZsNJMlC;
        if (i4 <= i5) {
            this.f43554RSAaY.mo39322EcrQTnpuWeU(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.f43556LdHgwGPDjtfZsNJM.mo39322EcrQTnpuWeU(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.f43554RSAaY.mo39322EcrQTnpuWeU(bArr, i, i2, i6);
            this.f43556LdHgwGPDjtfZsNJM.mo39322EcrQTnpuWeU(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final /* synthetic */ zzida m39759XoBRSAaYbLdHgw() {
        return this.f43556LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final int mo39324lCixm(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.f43557jtfZsNJMlC;
        if (i4 <= i5) {
            return this.f43554RSAaY.mo39324lCixm(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.f43556LdHgwGPDjtfZsNJM.mo39324lCixm(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.f43556LdHgwGPDjtfZsNJM.mo39324lCixm(this.f43554RSAaY.mo39324lCixm(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final int mo39335sNJMlCixm() {
        return this.f43555zyhKqkFVO;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final boolean mo39326DjtfZsNJMl(zzida zzidaVar) {
        byte[] bArr = null;
        zzigf zzigfVar = new zzigf(this, bArr);
        zzicx zzicxVarM39754EcrQTnpuWeUzy = zzigfVar.next();
        zzigf zzigfVar2 = new zzigf(zzidaVar, bArr);
        zzicx zzicxVarM39754EcrQTnpuWeUzy2 = zzigfVar2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int iMo39329qkFVOXoB = zzicxVarM39754EcrQTnpuWeUzy.mo39329qkFVOXoB() - i;
            int iMo39329qkFVOXoB2 = zzicxVarM39754EcrQTnpuWeUzy2.mo39329qkFVOXoB() - i2;
            int iMin = Math.min(iMo39329qkFVOXoB, iMo39329qkFVOXoB2);
            if (!(i == 0 ? zzicxVarM39754EcrQTnpuWeUzy.mo39323XoBRSAaYbLdHgw(zzicxVarM39754EcrQTnpuWeUzy2, i2, iMin) : zzicxVarM39754EcrQTnpuWeUzy2.mo39323XoBRSAaYbLdHgw(zzicxVarM39754EcrQTnpuWeUzy, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.f43553VOXoBRSAa;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iMo39329qkFVOXoB) {
                i = 0;
                zzicxVarM39754EcrQTnpuWeUzy = zzigfVar.next();
            } else {
                i += iMin;
                zzicxVarM39754EcrQTnpuWeUzy = zzicxVarM39754EcrQTnpuWeUzy;
            }
            if (iMin == iMo39329qkFVOXoB2) {
                zzicxVarM39754EcrQTnpuWeUzy2 = zzigfVar2.next();
                i2 = 0;
            } else {
                i2 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final zzida mo39328RSAaYbLdHgwGP(int i, int i2) {
        int i3 = this.f43553VOXoBRSAa;
        int iM39348jtfZsNJMlC = zzida.m39348jtfZsNJMlC(i, i2, i3);
        if (iM39348jtfZsNJMlC == 0) {
            return zzida.f43338EcrQTnpuWeUz;
        }
        if (iM39348jtfZsNJMlC == i3) {
            return this;
        }
        int i4 = this.f43557jtfZsNJMlC;
        if (i2 <= i4) {
            return this.f43554RSAaY.mo39330zyhKq(i, i2);
        }
        int i5 = i2 - i4;
        if (i >= i4) {
            return this.f43556LdHgwGPDjtfZsNJM.mo39330zyhKq(i - i4, i5);
        }
        zzida zzidaVar = this.f43554RSAaY;
        return new zzigg(zzidaVar.mo39330zyhKq(i, zzidaVar.mo39329qkFVOXoB()), this.f43556LdHgwGPDjtfZsNJM.mo39330zyhKq(0, i5));
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final int mo39329qkFVOXoB() {
        return this.f43553VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final zzida mo39330zyhKq(int i, int i2) {
        return mo39328RSAaYbLdHgwGP(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final boolean mo39336AaYbLdHgwGPDjtfZ() {
        return this.f43553VOXoBRSAa >= m39756OXoBRS(this.f43555zyhKqkFVO);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final zzide mo39331xm() {
        ArrayList arrayList = new ArrayList();
        zzigf zzigfVar = new zzigf(this, null);
        while (zzigfVar.hasNext()) {
            arrayList.add(zzigfVar.next().mo39333zyhKqkFVOX());
        }
        int i = zzide.f43355oBRSAaY;
        return zzide.m39405oBRSAaY(new zzieu(arrayList), Buffer.SEGMENTING_THRESHOLD);
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo39332OXoBRSAaYbL(zzicr zzicrVar) {
        this.f43554RSAaY.mo39332OXoBRSAaYbL(zzicrVar);
        this.f43556LdHgwGPDjtfZsNJM.mo39332OXoBRSAaYbL(zzicrVar);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final /* synthetic */ zzida m39760VOXoBRSAaYb() {
        return this.f43554RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzida
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final zzicv iterator() {
        return new zzigd(this);
    }

    public zzigg(zzida zzidaVar, zzida zzidaVar2) {
        this.f43554RSAaY = zzidaVar;
        this.f43556LdHgwGPDjtfZsNJM = zzidaVar2;
        int iMo39329qkFVOXoB = zzidaVar.mo39329qkFVOXoB();
        this.f43557jtfZsNJMlC = iMo39329qkFVOXoB;
        this.f43553VOXoBRSAa = iMo39329qkFVOXoB + zzidaVar2.mo39329qkFVOXoB();
        this.f43555zyhKqkFVO = Math.max(zzidaVar.mo39335sNJMlCixm(), zzidaVar2.mo39335sNJMlCixm()) + 1;
    }
}
