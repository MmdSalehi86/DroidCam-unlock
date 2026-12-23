package com.dev47apps.obsdroidcam;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᨶNᎀJᚻÀẴð㬗Mᣏé㸌úᆇlᏺþⁿùḼò㠚ÿ㼖Cᔽµ㜽ñᦠåፖiᲤx㯓m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1769NJMlCixm extends AbstractC1882OXoBRSAa {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final zyhKqkFVOX f21489RSAaY = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final Object[] f21490LdHgwGPDjtfZsNJM = new Object[0];

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f21491VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object[] f21492EcrQTnpuWeUz = f21490LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f21493hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᨶNᎀJᚻÀẴð㬗Mᣏé㸌úᆇlᏺþⁿùḼò㠚ÿ㼖Cᔽµ㜽ñᦠåፖiᲤx㯓m$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private final void m23408zyhKq(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f21492EcrQTnpuWeUz;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f21490LdHgwGPDjtfZsNJM) {
            this.f21492EcrQTnpuWeUz = new Object[AbstractC0218Fe.m17451EcrQTnpuWeUzy(i, 10)];
        } else {
            m23418qkFVOXoBRSAaY(AbstractC1745zyhKqkFVO.Companion.m23304oBRSAaY(objArr.length, i));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        m23412DjtfZsNJMl();
        m23408zyhKq(size() + collection.size());
        m23416jtfZsNJMlC(m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m23412DjtfZsNJMl();
        m23408zyhKq(size() + 1);
        int iM23414qkFVOXoB = m23414qkFVOXoB(this.f21493hKqkFVOX);
        this.f21493hKqkFVOX = iM23414qkFVOXoB;
        this.f21492EcrQTnpuWeUz[iM23414qkFVOXoB] = obj;
        this.f21491VOXoBRSAa = size() + 1;
    }

    public final void addLast(Object obj) {
        m23412DjtfZsNJMl();
        m23408zyhKq(size() + 1);
        this.f21492EcrQTnpuWeUz[m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size())] = obj;
        this.f21491VOXoBRSAa = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            m23412DjtfZsNJMl();
            m23420zyhKqkFVOX(this.f21493hKqkFVOX, m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size()));
        }
        this.f21493hKqkFVOX = 0;
        this.f21491VOXoBRSAa = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        AbstractC1745zyhKqkFVO.Companion.m23298EcrQTnpuWeUzy(i, size());
        return this.f21492EcrQTnpuWeUz[m23419OXoBRSAaYbL(this.f21493hKqkFVOX + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size());
        int length = this.f21493hKqkFVOX;
        if (length < iM23419OXoBRSAaYbL) {
            while (length < iM23419OXoBRSAaYbL) {
                if (N.m18265EcrQTnpuWeUzy(obj, this.f21492EcrQTnpuWeUz[length])) {
                    i = this.f21493hKqkFVOX;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM23419OXoBRSAaYbL) {
            return -1;
        }
        int length2 = this.f21492EcrQTnpuWeUz.length;
        while (length < length2) {
            if (N.m18265EcrQTnpuWeUzy(obj, this.f21492EcrQTnpuWeUz[length])) {
                i = this.f21493hKqkFVOX;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iM23419OXoBRSAaYbL; i2++) {
            if (N.m18265EcrQTnpuWeUzy(obj, this.f21492EcrQTnpuWeUz[i2])) {
                length = i2 + this.f21492EcrQTnpuWeUz.length;
                i = this.f21493hKqkFVOX;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iM23617zyhKqkFVO;
        int i;
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size());
        int i2 = this.f21493hKqkFVOX;
        if (i2 < iM23419OXoBRSAaYbL) {
            iM23617zyhKqkFVO = iM23419OXoBRSAaYbL - 1;
            if (i2 <= iM23617zyhKqkFVO) {
                while (!N.m18265EcrQTnpuWeUzy(obj, this.f21492EcrQTnpuWeUz[iM23617zyhKqkFVO])) {
                    if (iM23617zyhKqkFVO != i2) {
                        iM23617zyhKqkFVO--;
                    }
                }
                i = this.f21493hKqkFVOX;
                return iM23617zyhKqkFVO - i;
            }
            return -1;
        }
        if (i2 > iM23419OXoBRSAaYbL) {
            for (int i3 = iM23419OXoBRSAaYbL - 1; -1 < i3; i3--) {
                if (N.m18265EcrQTnpuWeUzy(obj, this.f21492EcrQTnpuWeUz[i3])) {
                    iM23617zyhKqkFVO = i3 + this.f21492EcrQTnpuWeUz.length;
                    i = this.f21493hKqkFVOX;
                    return iM23617zyhKqkFVO - i;
                }
            }
            iM23617zyhKqkFVO = AbstractC1803YbLdHgwGPDjtf.m23617zyhKqkFVO(this.f21492EcrQTnpuWeUz);
            int i4 = this.f21493hKqkFVOX;
            if (i4 <= iM23617zyhKqkFVO) {
                while (!N.m18265EcrQTnpuWeUzy(obj, this.f21492EcrQTnpuWeUz[iM23617zyhKqkFVO])) {
                    if (iM23617zyhKqkFVO != i4) {
                        iM23617zyhKqkFVO--;
                    }
                }
                i = this.f21493hKqkFVOX;
                return iM23617zyhKqkFVO - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iM23419OXoBRSAaYbL;
        N.m18278jtfZsNJMlC(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f21492EcrQTnpuWeUz.length != 0) {
            int iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size());
            int i = this.f21493hKqkFVOX;
            if (i < iM23419OXoBRSAaYbL2) {
                iM23419OXoBRSAaYbL = i;
                while (i < iM23419OXoBRSAaYbL2) {
                    Object obj = this.f21492EcrQTnpuWeUz[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.f21492EcrQTnpuWeUz[iM23419OXoBRSAaYbL] = obj;
                        iM23419OXoBRSAaYbL++;
                    }
                    i++;
                }
                AbstractC2188Cixm.m25228EcrQTnpuWeU(this.f21492EcrQTnpuWeUz, null, iM23419OXoBRSAaYbL, iM23419OXoBRSAaYbL2);
            } else {
                int length = this.f21492EcrQTnpuWeUz.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.f21492EcrQTnpuWeUz;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f21492EcrQTnpuWeUz[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(i2);
                for (int i3 = 0; i3 < iM23419OXoBRSAaYbL2; i3++) {
                    Object[] objArr2 = this.f21492EcrQTnpuWeUz;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.f21492EcrQTnpuWeUz[iM23419OXoBRSAaYbL] = obj3;
                        iM23419OXoBRSAaYbL = m23413RSAaYbLdHgwGP(iM23419OXoBRSAaYbL);
                    }
                }
                z = z2;
            }
            if (z) {
                m23412DjtfZsNJMl();
                this.f21491VOXoBRSAa = m23409EcrQTnpuWeU(iM23419OXoBRSAaYbL - this.f21493hKqkFVOX);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m23412DjtfZsNJMl();
        Object[] objArr = this.f21492EcrQTnpuWeUz;
        int i = this.f21493hKqkFVOX;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f21493hKqkFVOX = m23413RSAaYbLdHgwGP(i);
        this.f21491VOXoBRSAa = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m23412DjtfZsNJMl();
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(this));
        Object[] objArr = this.f21492EcrQTnpuWeUz;
        Object obj = objArr[iM23419OXoBRSAaYbL];
        objArr[iM23419OXoBRSAaYbL] = null;
        this.f21491VOXoBRSAa = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        AbstractC1745zyhKqkFVO.Companion.m23299RSAaYb(i, i2, size());
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            remove(i);
            return;
        }
        m23412DjtfZsNJMl();
        if (i < size() - i2) {
            m23417xm(i, i2);
            int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + i3);
            m23420zyhKqkFVOX(this.f21493hKqkFVOX, iM23419OXoBRSAaYbL);
            this.f21493hKqkFVOX = iM23419OXoBRSAaYbL;
        } else {
            m23411sNJMlCixm(i, i2);
            int iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size());
            m23420zyhKqkFVOX(m23409EcrQTnpuWeU(iM23419OXoBRSAaYbL2 - i3), iM23419OXoBRSAaYbL2);
        }
        this.f21491VOXoBRSAa = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iM23419OXoBRSAaYbL;
        N.m18278jtfZsNJMlC(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f21492EcrQTnpuWeUz.length != 0) {
            int iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size());
            int i = this.f21493hKqkFVOX;
            if (i < iM23419OXoBRSAaYbL2) {
                iM23419OXoBRSAaYbL = i;
                while (i < iM23419OXoBRSAaYbL2) {
                    Object obj = this.f21492EcrQTnpuWeUz[i];
                    if (collection.contains(obj)) {
                        this.f21492EcrQTnpuWeUz[iM23419OXoBRSAaYbL] = obj;
                        iM23419OXoBRSAaYbL++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                AbstractC2188Cixm.m25228EcrQTnpuWeU(this.f21492EcrQTnpuWeUz, null, iM23419OXoBRSAaYbL, iM23419OXoBRSAaYbL2);
            } else {
                int length = this.f21492EcrQTnpuWeUz.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.f21492EcrQTnpuWeUz;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.f21492EcrQTnpuWeUz[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(i2);
                for (int i3 = 0; i3 < iM23419OXoBRSAaYbL2; i3++) {
                    Object[] objArr2 = this.f21492EcrQTnpuWeUz;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.f21492EcrQTnpuWeUz[iM23419OXoBRSAaYbL] = obj3;
                        iM23419OXoBRSAaYbL = m23413RSAaYbLdHgwGP(iM23419OXoBRSAaYbL);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                m23412DjtfZsNJMl();
                this.f21491VOXoBRSAa = m23409EcrQTnpuWeU(iM23419OXoBRSAaYbL - this.f21493hKqkFVOX);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        AbstractC1745zyhKqkFVO.Companion.m23298EcrQTnpuWeUzy(i, size());
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + i);
        Object[] objArr = this.f21492EcrQTnpuWeUz;
        Object obj2 = objArr[iM23419OXoBRSAaYbL];
        objArr[iM23419OXoBRSAaYbL] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "array");
        if (objArr.length < size()) {
            objArr = AbstractC1971ZsNJMlC.m24306zyhKqkFVOX(objArr, size());
        }
        Object[] objArr2 = objArr;
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size());
        int i = this.f21493hKqkFVOX;
        if (i < iM23419OXoBRSAaYbL) {
            AbstractC2188Cixm.m25236YbLdHgwGPDjtfZsN(this.f21492EcrQTnpuWeUz, objArr2, 0, i, iM23419OXoBRSAaYbL, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.f21492EcrQTnpuWeUz;
            AbstractC2188Cixm.m25235puWeUzyhK(objArr3, objArr2, 0, this.f21493hKqkFVOX, objArr3.length);
            Object[] objArr4 = this.f21492EcrQTnpuWeUz;
            AbstractC2188Cixm.m25235puWeUzyhK(objArr4, objArr2, objArr4.length - this.f21493hKqkFVOX, 0, iM23419OXoBRSAaYbL);
        }
        return AbstractC1959MlCi.m24251oBRSAaY(size(), objArr2);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1882OXoBRSAa
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public Object mo19624RSAaYb(int i) {
        AbstractC1745zyhKqkFVO.Companion.m23298EcrQTnpuWeUzy(i, size());
        if (i == AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        m23412DjtfZsNJMl();
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + i);
        Object obj = this.f21492EcrQTnpuWeUz[iM23419OXoBRSAaYbL];
        if (i < (size() >> 1)) {
            int i2 = this.f21493hKqkFVOX;
            if (iM23419OXoBRSAaYbL >= i2) {
                Object[] objArr = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr, objArr, i2 + 1, i2, iM23419OXoBRSAaYbL);
            } else {
                Object[] objArr2 = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr2, objArr2, 1, 0, iM23419OXoBRSAaYbL);
                Object[] objArr3 = this.f21492EcrQTnpuWeUz;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.f21493hKqkFVOX;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.f21492EcrQTnpuWeUz;
            int i4 = this.f21493hKqkFVOX;
            objArr4[i4] = null;
            this.f21493hKqkFVOX = m23413RSAaYbLdHgwGP(i4);
        } else {
            int iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(this));
            if (iM23419OXoBRSAaYbL <= iM23419OXoBRSAaYbL2) {
                Object[] objArr5 = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr5, objArr5, iM23419OXoBRSAaYbL, iM23419OXoBRSAaYbL + 1, iM23419OXoBRSAaYbL2 + 1);
            } else {
                Object[] objArr6 = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr6, objArr6, iM23419OXoBRSAaYbL, iM23419OXoBRSAaYbL + 1, objArr6.length);
                Object[] objArr7 = this.f21492EcrQTnpuWeUz;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC2188Cixm.m25235puWeUzyhK(objArr7, objArr7, 0, 1, iM23419OXoBRSAaYbL2 + 1);
            }
            this.f21492EcrQTnpuWeUz[iM23419OXoBRSAaYbL2] = null;
        }
        this.f21491VOXoBRSAa = size() - 1;
        return obj;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int m23409EcrQTnpuWeU(int i) {
        return i < 0 ? i + this.f21492EcrQTnpuWeUz.length : i;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Object m23410lCixm() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m23411sNJMlCixm(int i, int i2) {
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + i2);
        int iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + i);
        int size = size();
        while (true) {
            size -= i2;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f21492EcrQTnpuWeUz;
            i2 = Math.min(size, Math.min(objArr.length - iM23419OXoBRSAaYbL, objArr.length - iM23419OXoBRSAaYbL2));
            Object[] objArr2 = this.f21492EcrQTnpuWeUz;
            int i3 = iM23419OXoBRSAaYbL + i2;
            AbstractC2188Cixm.m25235puWeUzyhK(objArr2, objArr2, iM23419OXoBRSAaYbL2, iM23419OXoBRSAaYbL, i3);
            iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(i3);
            iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(iM23419OXoBRSAaYbL2 + i2);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m23412DjtfZsNJMl() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final int m23413RSAaYbLdHgwGP(int i) {
        if (i == AbstractC1803YbLdHgwGPDjtf.m23617zyhKqkFVO(this.f21492EcrQTnpuWeUz)) {
            return 0;
        }
        return i + 1;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m23414qkFVOXoB(int i) {
        return i == 0 ? AbstractC1803YbLdHgwGPDjtf.m23617zyhKqkFVO(this.f21492EcrQTnpuWeUz) : i - 1;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Object m23415ixm() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1882OXoBRSAa
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo19626ixm() {
        return this.f21491VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m23416jtfZsNJMlC(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f21492EcrQTnpuWeUz.length;
        while (i < length && it.hasNext()) {
            this.f21492EcrQTnpuWeUz[i] = it.next();
            i++;
        }
        int i2 = this.f21493hKqkFVOX;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f21492EcrQTnpuWeUz[i3] = it.next();
        }
        this.f21491VOXoBRSAa = size() + collection.size();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m23417xm(int i, int i2) {
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + (i - 1));
        int iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + (i2 - 1));
        while (i > 0) {
            int i3 = iM23419OXoBRSAaYbL + 1;
            int iMin = Math.min(i, Math.min(i3, iM23419OXoBRSAaYbL2 + 1));
            Object[] objArr = this.f21492EcrQTnpuWeUz;
            int i4 = iM23419OXoBRSAaYbL2 - iMin;
            int i5 = iM23419OXoBRSAaYbL - iMin;
            AbstractC2188Cixm.m25235puWeUzyhK(objArr, objArr, i4 + 1, i5 + 1, i3);
            iM23419OXoBRSAaYbL = m23409EcrQTnpuWeU(i5);
            iM23419OXoBRSAaYbL2 = m23409EcrQTnpuWeU(i4);
            i -= iMin;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m23418qkFVOXoBRSAaY(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.f21492EcrQTnpuWeUz;
        AbstractC2188Cixm.m25235puWeUzyhK(objArr2, objArr, 0, this.f21493hKqkFVOX, objArr2.length);
        Object[] objArr3 = this.f21492EcrQTnpuWeUz;
        int length = objArr3.length;
        int i2 = this.f21493hKqkFVOX;
        AbstractC2188Cixm.m25235puWeUzyhK(objArr3, objArr, length - i2, 0, i2);
        this.f21493hKqkFVOX = 0;
        this.f21492EcrQTnpuWeUz = objArr;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m23419OXoBRSAaYbL(int i) {
        Object[] objArr = this.f21492EcrQTnpuWeUz;
        return i >= objArr.length ? i - objArr.length : i;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m23420zyhKqkFVOX(int i, int i2) {
        if (i < i2) {
            AbstractC2188Cixm.m25228EcrQTnpuWeU(this.f21492EcrQTnpuWeUz, null, i, i2);
            return;
        }
        Object[] objArr = this.f21492EcrQTnpuWeUz;
        AbstractC2188Cixm.m25228EcrQTnpuWeU(objArr, null, i, objArr.length);
        AbstractC2188Cixm.m25228EcrQTnpuWeU(this.f21492EcrQTnpuWeUz, null, 0, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        AbstractC1745zyhKqkFVO.Companion.m23300ixm(i, size());
        if (i == size()) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        m23412DjtfZsNJMl();
        m23408zyhKq(size() + 1);
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + i);
        if (i < ((size() + 1) >> 1)) {
            int iM23414qkFVOXoB = m23414qkFVOXoB(iM23419OXoBRSAaYbL);
            int iM23414qkFVOXoB2 = m23414qkFVOXoB(this.f21493hKqkFVOX);
            int i2 = this.f21493hKqkFVOX;
            if (iM23414qkFVOXoB >= i2) {
                Object[] objArr = this.f21492EcrQTnpuWeUz;
                objArr[iM23414qkFVOXoB2] = objArr[i2];
                AbstractC2188Cixm.m25235puWeUzyhK(objArr, objArr, i2, i2 + 1, iM23414qkFVOXoB + 1);
            } else {
                Object[] objArr2 = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr2, objArr2, i2 - 1, i2, objArr2.length);
                Object[] objArr3 = this.f21492EcrQTnpuWeUz;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC2188Cixm.m25235puWeUzyhK(objArr3, objArr3, 0, 1, iM23414qkFVOXoB + 1);
            }
            this.f21492EcrQTnpuWeUz[iM23414qkFVOXoB] = obj;
            this.f21493hKqkFVOX = iM23414qkFVOXoB2;
        } else {
            int iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size());
            if (iM23419OXoBRSAaYbL < iM23419OXoBRSAaYbL2) {
                Object[] objArr4 = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr4, objArr4, iM23419OXoBRSAaYbL + 1, iM23419OXoBRSAaYbL, iM23419OXoBRSAaYbL2);
            } else {
                Object[] objArr5 = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr5, objArr5, 1, 0, iM23419OXoBRSAaYbL2);
                Object[] objArr6 = this.f21492EcrQTnpuWeUz;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC2188Cixm.m25235puWeUzyhK(objArr6, objArr6, iM23419OXoBRSAaYbL + 1, iM23419OXoBRSAaYbL, objArr6.length - 1);
            }
            this.f21492EcrQTnpuWeUz[iM23419OXoBRSAaYbL] = obj;
        }
        this.f21491VOXoBRSAa = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        N.m18278jtfZsNJMlC(collection, "elements");
        AbstractC1745zyhKqkFVO.Companion.m23300ixm(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        m23412DjtfZsNJMl();
        m23408zyhKq(size() + collection.size());
        int iM23419OXoBRSAaYbL = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + size());
        int iM23419OXoBRSAaYbL2 = m23419OXoBRSAaYbL(this.f21493hKqkFVOX + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.f21493hKqkFVOX;
            int length = i2 - size;
            if (iM23419OXoBRSAaYbL2 < i2) {
                Object[] objArr = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr, objArr, length, i2, objArr.length);
                if (size >= iM23419OXoBRSAaYbL2) {
                    Object[] objArr2 = this.f21492EcrQTnpuWeUz;
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr2, objArr2, objArr2.length - size, 0, iM23419OXoBRSAaYbL2);
                } else {
                    Object[] objArr3 = this.f21492EcrQTnpuWeUz;
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f21492EcrQTnpuWeUz;
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr4, objArr4, 0, size, iM23419OXoBRSAaYbL2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr5, objArr5, length, i2, iM23419OXoBRSAaYbL2);
            } else {
                Object[] objArr6 = this.f21492EcrQTnpuWeUz;
                length += objArr6.length;
                int i3 = iM23419OXoBRSAaYbL2 - i2;
                int length2 = objArr6.length - length;
                if (length2 >= i3) {
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr6, objArr6, length, i2, iM23419OXoBRSAaYbL2);
                } else {
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr6, objArr6, length, i2, i2 + length2);
                    Object[] objArr7 = this.f21492EcrQTnpuWeUz;
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr7, objArr7, 0, this.f21493hKqkFVOX + length2, iM23419OXoBRSAaYbL2);
                }
            }
            this.f21493hKqkFVOX = length;
            m23416jtfZsNJMlC(m23409EcrQTnpuWeU(iM23419OXoBRSAaYbL2 - size), collection);
        } else {
            int i4 = iM23419OXoBRSAaYbL2 + size;
            if (iM23419OXoBRSAaYbL2 < iM23419OXoBRSAaYbL) {
                int i5 = size + iM23419OXoBRSAaYbL;
                Object[] objArr8 = this.f21492EcrQTnpuWeUz;
                if (i5 <= objArr8.length) {
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr8, objArr8, i4, iM23419OXoBRSAaYbL2, iM23419OXoBRSAaYbL);
                } else if (i4 >= objArr8.length) {
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr8, objArr8, i4 - objArr8.length, iM23419OXoBRSAaYbL2, iM23419OXoBRSAaYbL);
                } else {
                    int length3 = iM23419OXoBRSAaYbL - (i5 - objArr8.length);
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr8, objArr8, 0, length3, iM23419OXoBRSAaYbL);
                    Object[] objArr9 = this.f21492EcrQTnpuWeUz;
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr9, objArr9, i4, iM23419OXoBRSAaYbL2, length3);
                }
            } else {
                Object[] objArr10 = this.f21492EcrQTnpuWeUz;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr10, objArr10, size, 0, iM23419OXoBRSAaYbL);
                Object[] objArr11 = this.f21492EcrQTnpuWeUz;
                if (i4 >= objArr11.length) {
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr11, objArr11, i4 - objArr11.length, iM23419OXoBRSAaYbL2, objArr11.length);
                } else {
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f21492EcrQTnpuWeUz;
                    AbstractC2188Cixm.m25235puWeUzyhK(objArr12, objArr12, i4, iM23419OXoBRSAaYbL2, objArr12.length - size);
                }
            }
            m23416jtfZsNJMlC(iM23419OXoBRSAaYbL2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
