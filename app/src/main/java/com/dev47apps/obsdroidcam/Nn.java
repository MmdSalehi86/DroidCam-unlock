package com.dev47apps.obsdroidcam;

import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class Nn implements Collection, K1 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int[] f17407hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Nn$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Iterator, K1 {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f17408EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int[] f17409hKqkFVOX;

        public zyhKqkFVOX(int[] iArr) {
            N.m18278jtfZsNJMlC(iArr, "array");
            this.f17409hKqkFVOX = iArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f17408EcrQTnpuWeUz < this.f17409hKqkFVOX.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return Mn.m18241RSAaYb(m18331EcrQTnpuWeUzy());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m18331EcrQTnpuWeUzy() {
            int i = this.f17408EcrQTnpuWeUz;
            int[] iArr = this.f17409hKqkFVOX;
            if (i >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f17408EcrQTnpuWeUz));
            }
            this.f17408EcrQTnpuWeUz = i + 1;
            return Mn.m18245oBRSAaY(iArr[i]);
        }
    }

    public /* synthetic */ Nn(int[] iArr) {
        this.f17407hKqkFVOX = iArr;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int[] m18315RSAaYb(int i) {
        return m18325jtfZsNJMlC(new int[i]);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final int m18316EcrQTnpuWeU(int[] iArr, int i) {
        return Mn.m18245oBRSAaY(iArr[i]);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static Iterator m18317lCixm(int[] iArr) {
        return new zyhKqkFVOX(iArr);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static String m18318sNJMlCixm(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int m18319DjtfZsNJMl(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static boolean m18320RSAaYbLdHgwGP(int[] iArr, Object obj) {
        return (obj instanceof Nn) && N.m18265EcrQTnpuWeUzy(iArr, ((Nn) obj).m18328AaYbLdHgwGPDjtfZ());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m18321qkFVOXoB(int[] iArr, int i) {
        return AbstractC1803YbLdHgwGPDjtf.m23631AaYbLdHgwGPDjtfZ(iArr, i);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static boolean m18322ixm(int[] iArr) {
        return iArr.length == 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final /* synthetic */ Nn m18323ixm(int[] iArr) {
        return new Nn(iArr);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static boolean m18324zyhKq(int[] iArr, Collection collection) {
        N.m18278jtfZsNJMlC(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof Mn) || !AbstractC1803YbLdHgwGPDjtf.m23631AaYbLdHgwGPDjtfZ(iArr, ((Mn) obj).m18246YbLdHgwGPDjtfZsN())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int[] m18325jtfZsNJMlC(int[] iArr) {
        N.m18278jtfZsNJMlC(iArr, "storage");
        return iArr;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final void m18326xm(int[] iArr, int i, int i2) {
        iArr[i] = i2;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m18327OXoBRSAaYbL(int[] iArr) {
        return iArr.length;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Mn) {
            return m18329qkFVOXoBRSAaY(((Mn) obj).m18246YbLdHgwGPDjtfZsN());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "elements");
        return m18324zyhKq(this.f17407hKqkFVOX, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m18320RSAaYbLdHgwGP(this.f17407hKqkFVOX, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m18319DjtfZsNJMl(this.f17407hKqkFVOX);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m18322ixm(this.f17407hKqkFVOX);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return m18317lCixm(this.f17407hKqkFVOX);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return AbstractC2510EcrQTnpu.m25934zyhKqkFVOX(this);
    }

    public String toString() {
        return m18318sNJMlCixm(this.f17407hKqkFVOX);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final /* synthetic */ int[] m18328AaYbLdHgwGPDjtfZ() {
        return this.f17407hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m18329qkFVOXoBRSAaY(int i) {
        return m18321qkFVOXoB(this.f17407hKqkFVOX, i);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int size() {
        return m18327OXoBRSAaYbL(this.f17407hKqkFVOX);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException(wOsbJFEvz.uVRgC);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "array");
        return AbstractC2510EcrQTnpu.m25933EcrQTnpuWeUzy(this, objArr);
    }
}
