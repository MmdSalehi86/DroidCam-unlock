package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzgvt extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final Object f41836EcrQTnpuWeU = new Object();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public transient Set f41837lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public transient Object[] f41838VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public transient Object[] f41839RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public transient Set f41840zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public transient Collection f41841ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public transient int[] f41842EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public transient int f41843LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public transient int f41844jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public transient Object f41845hKqkFVOX;

    public zzgvt() {
        m37474RSAaYb(3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (m37498oBRSAaY()) {
            return;
        }
        m37495qkFVOXoBRSAaY();
        Map mapM37494jtfZsNJMlC = m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            this.f41843LdHgwGPDjtfZsNJM = zzhah.m37721ixm(size(), 3, 1073741823);
            mapM37494jtfZsNJMlC.clear();
            this.f41845hKqkFVOX = null;
            this.f41844jtfZsNJMlC = 0;
            return;
        }
        Arrays.fill(m37497zyhKqkFVOX(), 0, this.f41844jtfZsNJMlC, (Object) null);
        Arrays.fill(m37496OXoBRSAaYbL(), 0, this.f41844jtfZsNJMlC, (Object) null);
        Object obj = this.f41845hKqkFVOX;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(m37476EcrQTnpuWeU(), 0, this.f41844jtfZsNJMlC, 0);
        this.f41844jtfZsNJMlC = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapM37494jtfZsNJMlC = m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.containsKey(obj);
        }
        return m37484qkFVOXoB(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapM37494jtfZsNJMlC = m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.containsValue(obj);
        }
        for (int i = 0; i < this.f41844jtfZsNJMlC; i++) {
            if (Objects.equals(obj, m37496OXoBRSAaYbL()[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f41837lCixm;
        if (set != null) {
            return set;
        }
        zzgvo zzgvoVar = new zzgvo(this, null);
        this.f41837lCixm = zzgvoVar;
        return zzgvoVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapM37494jtfZsNJMlC = m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.get(obj);
        }
        int iM37484qkFVOXoB = m37484qkFVOXoB(obj);
        if (iM37484qkFVOXoB == -1) {
            return null;
        }
        return m37496OXoBRSAaYbL()[iM37484qkFVOXoB];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f41840zyhKqkFVO;
        if (set != null) {
            return set;
        }
        zzgvq zzgvqVar = new zzgvq(this, null);
        this.f41840zyhKqkFVO = zzgvqVar;
        return zzgvqVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i;
        if (m37498oBRSAaY()) {
            zzgtj.m37380fZsNJMl(m37498oBRSAaY(), "Arrays already allocated");
            int i2 = this.f41843LdHgwGPDjtfZsNJM;
            int iMax = Math.max(i2 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f41845hKqkFVOX = zzgvu.m37504zyhKqkFVOX(iMax2);
            m37487EcrQTnpuWeUz(iMax2 - 1);
            this.f41842EcrQTnpuWeUz = new int[i2];
            this.f41838VOXoBRSAa = new Object[i2];
            this.f41839RSAaY = new Object[i2];
        }
        Map mapM37494jtfZsNJMlC = m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.put(obj, obj2);
        }
        int[] iArrM37476EcrQTnpuWeU = m37476EcrQTnpuWeU();
        Object[] objArrM37497zyhKqkFVOX = m37497zyhKqkFVOX();
        Object[] objArrM37496OXoBRSAaYbL = m37496OXoBRSAaYbL();
        int i3 = this.f41844jtfZsNJMlC;
        int i4 = i3 + 1;
        int iM37532EcrQTnpuWeUzy = zzgwf.m37532EcrQTnpuWeUzy(obj);
        int iM37490YbLdHgwGPDjtfZsN = m37490YbLdHgwGPDjtfZsN();
        int i5 = iM37532EcrQTnpuWeUzy & iM37490YbLdHgwGPDjtfZsN;
        Object obj3 = this.f41845hKqkFVOX;
        Objects.requireNonNull(obj3);
        int iM37501EcrQTnpuWeUzy = zzgvu.m37501EcrQTnpuWeUzy(obj3, i5);
        if (iM37501EcrQTnpuWeUzy == 0) {
            if (i4 > iM37490YbLdHgwGPDjtfZsN) {
                iM37490YbLdHgwGPDjtfZsN = m37479RSAaY(iM37490YbLdHgwGPDjtfZsN, zzgvu.m37502RSAaYb(iM37490YbLdHgwGPDjtfZsN), iM37532EcrQTnpuWeUzy, i3);
            } else {
                Object obj4 = this.f41845hKqkFVOX;
                Objects.requireNonNull(obj4);
                zzgvu.m37503ixm(obj4, i5, i4);
            }
            i = 1;
        } else {
            int i6 = ~iM37490YbLdHgwGPDjtfZsN;
            int i7 = iM37532EcrQTnpuWeUzy & i6;
            int i8 = 0;
            while (true) {
                int i9 = iM37501EcrQTnpuWeUzy - 1;
                int i10 = iArrM37476EcrQTnpuWeU[i9];
                i = 1;
                int i11 = i10 & i6;
                if (i11 == i7 && Objects.equals(obj, objArrM37497zyhKqkFVOX[i9])) {
                    Object obj5 = objArrM37496OXoBRSAaYbL[i9];
                    objArrM37496OXoBRSAaYbL[i9] = obj2;
                    return obj5;
                }
                int i12 = i10 & iM37490YbLdHgwGPDjtfZsN;
                i8++;
                if (i12 == 0) {
                    if (i8 < 9) {
                        if (i4 <= iM37490YbLdHgwGPDjtfZsN) {
                            iArrM37476EcrQTnpuWeU[i9] = (i4 & iM37490YbLdHgwGPDjtfZsN) | i11;
                            break;
                        }
                        iM37490YbLdHgwGPDjtfZsN = m37479RSAaY(iM37490YbLdHgwGPDjtfZsN, zzgvu.m37502RSAaYb(iM37490YbLdHgwGPDjtfZsN), iM37532EcrQTnpuWeUzy, i3);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m37490YbLdHgwGPDjtfZsN() + 1, 1.0f);
                    int iM37477lCixm = m37477lCixm();
                    while (iM37477lCixm >= 0) {
                        linkedHashMap.put(m37497zyhKqkFVOX()[iM37477lCixm], m37496OXoBRSAaYbL()[iM37477lCixm]);
                        iM37477lCixm = m37475fZsNJMl(iM37477lCixm);
                    }
                    this.f41845hKqkFVOX = linkedHashMap;
                    this.f41842EcrQTnpuWeUz = null;
                    this.f41838VOXoBRSAa = null;
                    this.f41839RSAaY = null;
                    m37495qkFVOXoBRSAaY();
                    return linkedHashMap.put(obj, obj2);
                }
                iM37501EcrQTnpuWeUzy = i12;
            }
        }
        int length = m37476EcrQTnpuWeU().length;
        if (i4 > length) {
            int i13 = i;
            int iMin = Math.min(1073741823, (Math.max(i13, length >>> 1) + length) | i13);
            if (iMin != length) {
                this.f41842EcrQTnpuWeUz = Arrays.copyOf(m37476EcrQTnpuWeU(), iMin);
                this.f41838VOXoBRSAa = Arrays.copyOf(m37497zyhKqkFVOX(), iMin);
                this.f41839RSAaY = Arrays.copyOf(m37496OXoBRSAaYbL(), iMin);
            }
        }
        m37476EcrQTnpuWeU()[i3] = (~iM37490YbLdHgwGPDjtfZsN) & iM37532EcrQTnpuWeUzy;
        m37497zyhKqkFVOX()[i3] = obj;
        m37496OXoBRSAaYbL()[i3] = obj2;
        this.f41844jtfZsNJMlC = i4;
        m37495qkFVOXoBRSAaY();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapM37494jtfZsNJMlC = m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.remove(obj);
        }
        Object objM37492zyhKq = m37492zyhKq(obj);
        if (objM37492zyhKq == f41836EcrQTnpuWeU) {
            return null;
        }
        return objM37492zyhKq;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapM37494jtfZsNJMlC = m37494jtfZsNJMlC();
        return mapM37494jtfZsNJMlC != null ? mapM37494jtfZsNJMlC.size() : this.f41844jtfZsNJMlC;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f41841ZsNJMlCixm;
        if (collection != null) {
            return collection;
        }
        zzgvs zzgvsVar = new zzgvs(this, null);
        this.f41841ZsNJMlCixm = zzgvsVar;
        return zzgvsVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object[] m37497zyhKqkFVOX() {
        Object[] objArr = this.f41838VOXoBRSAa;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m37474RSAaYb(int i) {
        this.f41843LdHgwGPDjtfZsNJM = zzhah.m37721ixm(i, 1, 1073741823);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m37475fZsNJMl(int i) {
        int i2 = i + 1;
        if (i2 < this.f41844jtfZsNJMlC) {
            return i2;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m37477lCixm() {
        return isEmpty() ? -1 : 0;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final int m37490YbLdHgwGPDjtfZsN() {
        return (1 << (this.f41843LdHgwGPDjtfZsNJM & 31)) - 1;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int m37479RSAaY(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object objM37504zyhKqkFVOX = zzgvu.m37504zyhKqkFVOX(i2);
        if (i4 != 0) {
            zzgvu.m37503ixm(objM37504zyhKqkFVOX, i3 & i5, i4 + 1);
        }
        Object obj = this.f41845hKqkFVOX;
        Objects.requireNonNull(obj);
        int[] iArrM37476EcrQTnpuWeU = m37476EcrQTnpuWeU();
        for (int i6 = 0; i6 <= i; i6++) {
            int iM37501EcrQTnpuWeUzy = zzgvu.m37501EcrQTnpuWeUzy(obj, i6);
            while (iM37501EcrQTnpuWeUzy != 0) {
                int i7 = iM37501EcrQTnpuWeUzy - 1;
                int i8 = iArrM37476EcrQTnpuWeU[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iM37501EcrQTnpuWeUzy2 = zzgvu.m37501EcrQTnpuWeUzy(objM37504zyhKqkFVOX, i10);
                zzgvu.m37503ixm(objM37504zyhKqkFVOX, i10, iM37501EcrQTnpuWeUzy);
                iArrM37476EcrQTnpuWeU[i7] = ((~i5) & i9) | (iM37501EcrQTnpuWeUzy2 & i5);
                iM37501EcrQTnpuWeUzy = i8 & i;
            }
        }
        this.f41845hKqkFVOX = objM37504zyhKqkFVOX;
        m37487EcrQTnpuWeUz(i5);
        return i5;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final /* synthetic */ void m37480lCixm(int i, Object obj) {
        m37496OXoBRSAaYbL()[i] = obj;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final /* synthetic */ int m37481sNJMlCixm() {
        return this.f41843LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final /* synthetic */ Object m37482DjtfZsNJMl(int i) {
        return m37497zyhKqkFVOX()[i];
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ Object m37483RSAaYbLdHgwGP() {
        Object obj = this.f41845hKqkFVOX;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final /* synthetic */ Object m37485ixm(int i) {
        return m37496OXoBRSAaYbL()[i];
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object[] m37496OXoBRSAaYbL() {
        Object[] objArr = this.f41839RSAaY;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m37487EcrQTnpuWeUz(int i) {
        this.f41843LdHgwGPDjtfZsNJM = ((32 - Integer.numberOfLeadingZeros(i)) & 31) | (this.f41843LdHgwGPDjtfZsNJM & (-32));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m37488puWeUzyhK(int i, int i2) {
        Object obj = this.f41845hKqkFVOX;
        Objects.requireNonNull(obj);
        int[] iArrM37476EcrQTnpuWeU = m37476EcrQTnpuWeU();
        Object[] objArrM37497zyhKqkFVOX = m37497zyhKqkFVOX();
        Object[] objArrM37496OXoBRSAaYbL = m37496OXoBRSAaYbL();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrM37497zyhKqkFVOX[i] = null;
            objArrM37496OXoBRSAaYbL[i] = null;
            iArrM37476EcrQTnpuWeU[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = objArrM37497zyhKqkFVOX[i3];
        objArrM37497zyhKqkFVOX[i] = obj2;
        objArrM37496OXoBRSAaYbL[i] = objArrM37496OXoBRSAaYbL[i3];
        objArrM37497zyhKqkFVOX[i3] = null;
        objArrM37496OXoBRSAaYbL[i3] = null;
        iArrM37476EcrQTnpuWeU[i] = iArrM37476EcrQTnpuWeU[i3];
        iArrM37476EcrQTnpuWeU[i3] = 0;
        int iM37532EcrQTnpuWeUzy = zzgwf.m37532EcrQTnpuWeUzy(obj2) & i2;
        int iM37501EcrQTnpuWeUzy = zzgvu.m37501EcrQTnpuWeUzy(obj, iM37532EcrQTnpuWeUzy);
        if (iM37501EcrQTnpuWeUzy == size) {
            zzgvu.m37503ixm(obj, iM37532EcrQTnpuWeUzy, i4);
            return;
        }
        while (true) {
            int i5 = iM37501EcrQTnpuWeUzy - 1;
            int i6 = iArrM37476EcrQTnpuWeU[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                iArrM37476EcrQTnpuWeU[i5] = (i6 & (~i2)) | (i2 & i4);
                return;
            }
            iM37501EcrQTnpuWeUzy = i7;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final int[] m37476EcrQTnpuWeU() {
        int[] iArr = this.f41842EcrQTnpuWeUz;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final int m37484qkFVOXoB(Object obj) {
        if (m37498oBRSAaY()) {
            return -1;
        }
        int iM37532EcrQTnpuWeUzy = zzgwf.m37532EcrQTnpuWeUzy(obj);
        int iM37490YbLdHgwGPDjtfZsN = m37490YbLdHgwGPDjtfZsN();
        Object obj2 = this.f41845hKqkFVOX;
        Objects.requireNonNull(obj2);
        int iM37501EcrQTnpuWeUzy = zzgvu.m37501EcrQTnpuWeUzy(obj2, iM37532EcrQTnpuWeUzy & iM37490YbLdHgwGPDjtfZsN);
        if (iM37501EcrQTnpuWeUzy != 0) {
            int i = ~iM37490YbLdHgwGPDjtfZsN;
            int i2 = iM37532EcrQTnpuWeUzy & i;
            do {
                int i3 = iM37501EcrQTnpuWeUzy - 1;
                int i4 = m37476EcrQTnpuWeU()[i3];
                if ((i4 & i) == i2 && Objects.equals(obj, m37497zyhKqkFVOX()[i3])) {
                    return i3;
                }
                iM37501EcrQTnpuWeUzy = i4 & iM37490YbLdHgwGPDjtfZsN;
            } while (iM37501EcrQTnpuWeUzy != 0);
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final /* synthetic */ int m37493AaYbLdHgwGPDjtfZ() {
        return this.f41844jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map m37494jtfZsNJMlC() {
        Object obj = this.f41845hKqkFVOX;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m37495qkFVOXoBRSAaY() {
        this.f41843LdHgwGPDjtfZsNJM += 32;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m37498oBRSAaY() {
        return this.f41845hKqkFVOX == null;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object m37492zyhKq(Object obj) {
        if (!m37498oBRSAaY()) {
            int iM37490YbLdHgwGPDjtfZsN = m37490YbLdHgwGPDjtfZsN();
            Object obj2 = this.f41845hKqkFVOX;
            Objects.requireNonNull(obj2);
            int iM37505oBRSAaY = zzgvu.m37505oBRSAaY(obj, null, iM37490YbLdHgwGPDjtfZsN, obj2, m37476EcrQTnpuWeU(), m37497zyhKqkFVOX(), null);
            if (iM37505oBRSAaY != -1) {
                Object obj3 = m37496OXoBRSAaYbL()[iM37505oBRSAaY];
                m37488puWeUzyhK(iM37505oBRSAaY, iM37490YbLdHgwGPDjtfZsN);
                this.f41844jtfZsNJMlC--;
                m37495qkFVOXoBRSAaY();
                return obj3;
            }
        }
        return f41836EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ void m37500hKqkFVOX(int i) {
        this.f41844jtfZsNJMlC = i;
    }

    public zzgvt(int i) {
        m37474RSAaYb(8);
    }
}
