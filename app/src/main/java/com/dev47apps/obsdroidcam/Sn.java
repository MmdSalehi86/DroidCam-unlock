package com.dev47apps.obsdroidcam;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class Sn implements Collection, K1 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long[] f17778hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Sn$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Iterator, K1 {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f17779EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final long[] f17780hKqkFVOX;

        public zyhKqkFVOX(long[] jArr) {
            N.m18278jtfZsNJMlC(jArr, "array");
            this.f17780hKqkFVOX = jArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f17779EcrQTnpuWeUz < this.f17780hKqkFVOX.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return Rn.m18723RSAaYb(m18870EcrQTnpuWeUzy());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long m18870EcrQTnpuWeUzy() {
            int i = this.f17779EcrQTnpuWeUz;
            long[] jArr = this.f17780hKqkFVOX;
            if (i >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f17779EcrQTnpuWeUz));
            }
            this.f17779EcrQTnpuWeUz = i + 1;
            return Rn.m18727oBRSAaY(jArr[i]);
        }
    }

    public /* synthetic */ Sn(long[] jArr) {
        this.f17778hKqkFVOX = jArr;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static long[] m18854RSAaYb(int i) {
        return m18864jtfZsNJMlC(new long[i]);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final long m18855EcrQTnpuWeU(long[] jArr, int i) {
        return Rn.m18727oBRSAaY(jArr[i]);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static Iterator m18856lCixm(long[] jArr) {
        return new zyhKqkFVOX(jArr);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static String m18857sNJMlCixm(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int m18858DjtfZsNJMl(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static boolean m18859RSAaYbLdHgwGP(long[] jArr, Object obj) {
        return (obj instanceof Sn) && N.m18265EcrQTnpuWeUzy(jArr, ((Sn) obj).m18867AaYbLdHgwGPDjtfZ());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m18860qkFVOXoB(long[] jArr, long j) {
        return AbstractC1803YbLdHgwGPDjtf.m23637hKqkFVOX(jArr, j);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static boolean m18861ixm(long[] jArr) {
        return jArr.length == 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final /* synthetic */ Sn m18862ixm(long[] jArr) {
        return new Sn(jArr);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static boolean m18863zyhKq(long[] jArr, Collection collection) {
        N.m18278jtfZsNJMlC(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof Rn) || !AbstractC1803YbLdHgwGPDjtf.m23637hKqkFVOX(jArr, ((Rn) obj).m18728YbLdHgwGPDjtfZsN())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static long[] m18864jtfZsNJMlC(long[] jArr) {
        N.m18278jtfZsNJMlC(jArr, "storage");
        return jArr;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final void m18865xm(long[] jArr, int i, long j) {
        jArr[i] = j;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m18866OXoBRSAaYbL(long[] jArr) {
        return jArr.length;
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
        if (obj instanceof Rn) {
            return m18868qkFVOXoBRSAaY(((Rn) obj).m18728YbLdHgwGPDjtfZsN());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "elements");
        return m18863zyhKq(this.f17778hKqkFVOX, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m18859RSAaYbLdHgwGP(this.f17778hKqkFVOX, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m18858DjtfZsNJMl(this.f17778hKqkFVOX);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m18861ixm(this.f17778hKqkFVOX);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return m18856lCixm(this.f17778hKqkFVOX);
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
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return AbstractC2510EcrQTnpu.m25934zyhKqkFVOX(this);
    }

    public String toString() {
        return m18857sNJMlCixm(this.f17778hKqkFVOX);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final /* synthetic */ long[] m18867AaYbLdHgwGPDjtfZ() {
        return this.f17778hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m18868qkFVOXoBRSAaY(long j) {
        return m18860qkFVOXoB(this.f17778hKqkFVOX, j);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int size() {
        return m18866OXoBRSAaYbL(this.f17778hKqkFVOX);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "array");
        return AbstractC2510EcrQTnpu.m25933EcrQTnpuWeUzy(this, objArr);
    }
}
