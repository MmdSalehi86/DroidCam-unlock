package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgww<E> extends zzgwi<E> implements Set<E> {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public transient zzgwm f41888EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static zzgww m37587lCixm(int i, Object... objArr) {
        if (i == 0) {
            return zzgyn.f41935ZsNJMlCixm;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzgyx(obj);
        }
        int iM37598xm = m37598xm(i);
        Object[] objArr2 = new Object[iM37598xm];
        int i2 = iM37598xm - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            zzgyf.m37626EcrQTnpuWeUzy(obj2, i5);
            int iHashCode = obj2.hashCode();
            int iM37533zyhKqkFVOX = zzgwf.m37533zyhKqkFVOX(iHashCode);
            while (true) {
                int i6 = iM37533zyhKqkFVOX & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM37533zyhKqkFVOX++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new zzgyx(obj4);
        }
        if (m37598xm(i4) < iM37598xm / 2) {
            return m37587lCixm(i4, objArr);
        }
        if (m37591ZsNJMlCixm(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new zzgyn(objArr, i3, objArr2, i2, i4);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static zzgww m37588EcrQTnpuWeU(Object obj) {
        return new zzgyx(obj);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static zzgww m37590lCixm(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        int length = objArr.length;
        int i = length + 6;
        Object[] objArr2 = new Object[i];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, length);
        return m37587lCixm(i, objArr2);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static boolean m37591ZsNJMlCixm(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static zzgww m37592sNJMlCixm(Collection collection) {
        if ((collection instanceof zzgww) && !(collection instanceof SortedSet)) {
            zzgww zzgwwVar = (zzgww) collection;
            if (!zzgwwVar.mo37542qkFVOXoB()) {
                return zzgwwVar;
            }
        }
        Object[] array = collection.toArray();
        return m37587lCixm(array.length, array);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static zzgww m37593DjtfZsNJMl(Object obj, Object obj2, Object obj3, Object obj4) {
        return m37587lCixm(4, obj, obj2, obj3, obj4);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static zzgww m37594RSAaYbLdHgwGP() {
        return zzgyn.f41935ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static zzgww m37595ixm(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m37587lCixm(5, obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static zzgwv m37596LdHgwGPDjtfZsNJM(int i) {
        zzgvi.m37466EcrQTnpuWeUzy(i, "expectedSize");
        return new zzgwv(i, true);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static zzgww m37597AaYbLdHgwGPDjtfZ(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m37587lCixm(length, (Object[]) objArr.clone()) : new zzgyx(objArr[0]);
        }
        return zzgyn.f41935ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static int m37598xm(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            zzgtj.m37377EcrQTnpuWeUzy(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static zzgww m37599OXoBRSAaYbL(Object obj, Object obj2, Object obj3) {
        return m37587lCixm(3, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static zzgww m37600zyhKqkFVOX(Object obj, Object obj2) {
        return m37587lCixm(2, obj, obj2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzgww) && mo37603hKqkFVOX() && ((zzgww) obj).mo37603hKqkFVOX() && hashCode() != obj.hashCode()) {
            return false;
        }
        return zzgyw.m37639RSAaYb(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzgyw.m37640ixm(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgwi
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public zzgwm mo37540DjtfZs() {
        zzgwm zzgwmVar = this.f41888EcrQTnpuWeUz;
        if (zzgwmVar != null) {
            return zzgwmVar;
        }
        zzgwm zzgwmVarMo37602VOXoBRSAa = mo37602VOXoBRSAa();
        this.f41888EcrQTnpuWeUz = zzgwmVarMo37602VOXoBRSAa;
        return zzgwmVarMo37602VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzgwm mo37602VOXoBRSAa() {
        Object[] array = toArray();
        zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
        return zzgwm.m37559LdHgwGPDjtfZsNJM(array, array.length);
    }

    @Override // com.google.android.gms.internal.ads.zzgwi, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: merged with bridge method [inline-methods] */
    public abstract zzgza iterator();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean mo37603hKqkFVOX() {
        return false;
    }
}
