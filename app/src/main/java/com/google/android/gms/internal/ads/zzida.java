package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzida implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final zzida f43338EcrQTnpuWeUz = new zzicy(zzier.f43471zyhKqkFVOX);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f43339hKqkFVOX = 0;

    static {
        int i = zzicn.f43314zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static zzida m39341lCixm(byte[] bArr, boolean z) {
        return bArr.length == 0 ? f43338EcrQTnpuWeUz : new zzicy(bArr);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzicz m39342RSAaYb() {
        return new zzicz(128);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static zzida m39343EcrQTnpuWeU(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f43338EcrQTnpuWeUz : m39346ixm(iterable.iterator(), size);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static zzida m39344zyhKqkFVO(byte[] bArr) {
        try {
            return m39341lCixm(bArr, false);
        } catch (zziet e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static zzida m39345ZsNJMlCixm(String str) {
        return str.isEmpty() ? f43338EcrQTnpuWeUz : new zzicy(str.getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static zzida m39346ixm(Iterator it, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(String.format(Locale.ROOT, "length (%s) must be >= 1", Integer.valueOf(i)));
        }
        if (i == 1) {
            return (zzida) it.next();
        }
        int i2 = i >>> 1;
        zzida zzidaVarM39346ixm = m39346ixm(it, i2);
        zzida zzidaVarM39346ixm2 = m39346ixm(it, i - i2);
        if (Integer.MAX_VALUE - zzidaVarM39346ixm.mo39329qkFVOXoB() >= zzidaVarM39346ixm2.mo39329qkFVOXoB()) {
            return zzigg.m39758OXoBRSAa(zzidaVarM39346ixm, zzidaVarM39346ixm2);
        }
        int iMo39329qkFVOXoB = zzidaVarM39346ixm.mo39329qkFVOXoB();
        int iMo39329qkFVOXoB2 = zzidaVarM39346ixm2.mo39329qkFVOXoB();
        StringBuilder sb = new StringBuilder(String.valueOf(iMo39329qkFVOXoB).length() + 31 + String.valueOf(iMo39329qkFVOXoB2).length());
        sb.append("ByteString would be too long: ");
        sb.append(iMo39329qkFVOXoB);
        sb.append("+");
        sb.append(iMo39329qkFVOXoB2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static zzida m39347LdHgwGPDjtfZsNJM(byte[] bArr, int i, int i2) {
        try {
            return m39350jtfZsNJMlC(bArr, i, i2, false);
        } catch (zziet e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m39348jtfZsNJMlC(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static /* synthetic */ boolean m39349qkFVOXoBRSAaY(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        m39348jtfZsNJMlC(i, i4, bArr.length);
        m39348jtfZsNJMlC(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static zzida m39350jtfZsNJMlC(byte[] bArr, int i, int i2, boolean z) {
        if (i2 == 0) {
            return f43338EcrQTnpuWeUz;
        }
        m39348jtfZsNJMlC(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new zzicy(bArr2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzida)) {
            return false;
        }
        zzida zzidaVar = (zzida) obj;
        int iMo39329qkFVOXoB = mo39329qkFVOXoB();
        if (iMo39329qkFVOXoB != zzidaVar.mo39329qkFVOXoB()) {
            return false;
        }
        if (iMo39329qkFVOXoB == 0) {
            return true;
        }
        int i = this.f43339hKqkFVOX;
        int i2 = zzidaVar.f43339hKqkFVOX;
        if (i == 0 || i2 == 0 || i == i2) {
            return mo39326DjtfZsNJMl(zzidaVar);
        }
        return false;
    }

    public final int hashCode() {
        int iMo39324lCixm = this.f43339hKqkFVOX;
        if (iMo39324lCixm == 0) {
            int iMo39329qkFVOXoB = mo39329qkFVOXoB();
            iMo39324lCixm = mo39324lCixm(iMo39329qkFVOXoB, 0, iMo39329qkFVOXoB);
            if (iMo39324lCixm == 0) {
                iMo39324lCixm = 1;
            }
            this.f43339hKqkFVOX = iMo39324lCixm;
        }
        return iMo39324lCixm;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(mo39329qkFVOXoB()), mo39329qkFVOXoB() <= 50 ? zzigp.m39816zyhKqkFVOX(m39353ixm()) : zzigp.m39816zyhKqkFVOX(mo39328RSAaYbLdHgwGP(0, 47).m39353ixm()).concat("..."));
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public abstract byte mo39321DjtfZs(int i);

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public abstract void mo39322EcrQTnpuWeU(byte[] bArr, int i, int i2, int i3);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m39351VOXoBRSAa() {
        return mo39329qkFVOXoB() == 0;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public abstract int mo39324lCixm(int i, int i2, int i3);

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public abstract int mo39335sNJMlCixm();

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public abstract boolean mo39326DjtfZsNJMl(zzida zzidaVar);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public abstract zzida mo39328RSAaYbLdHgwGP(int i, int i2);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public abstract int mo39329qkFVOXoB();

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m39352Cixm(byte[] bArr, int i, int i2, int i3) {
        m39348jtfZsNJMlC(0, i3, mo39329qkFVOXoB());
        m39348jtfZsNJMlC(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            mo39322EcrQTnpuWeU(bArr, 0, i2, i3);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] m39353ixm() {
        int iMo39329qkFVOXoB = mo39329qkFVOXoB();
        if (iMo39329qkFVOXoB == 0) {
            return zzier.f43471zyhKqkFVOX;
        }
        byte[] bArr = new byte[iMo39329qkFVOXoB];
        mo39322EcrQTnpuWeU(bArr, 0, 0, iMo39329qkFVOXoB);
        return bArr;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public abstract zzida mo39330zyhKq(int i, int i2);

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public abstract boolean mo39336AaYbLdHgwGPDjtfZ();

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public abstract zzide mo39331xm();

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public abstract void mo39332OXoBRSAaYbL(zzicr zzicrVar);

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public abstract ByteBuffer mo39333zyhKqkFVOX();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public zzicv iterator() {
        return new zzics(this);
    }
}
