package com.dev47apps.obsdroidcam;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Qd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0305Qd extends AbstractC1946sNJMlCixm implements RandomAccess {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final C0305Qd f17592RSAaY = new C0305Qd(new Object[0], 0, false);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f17593VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object[] f17594EcrQTnpuWeUz;

    public C0305Qd(Object[] objArr, int i, boolean z) {
        super(z);
        this.f17594EcrQTnpuWeUz = objArr;
        this.f17593VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private String m18643DjtfZs(int i) {
        return "Index:" + i + ", Size:" + this.f17593VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Object[] m18644RSAaYb(int i) {
        return new Object[i];
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static C0305Qd m18645jtfZsNJMlC() {
        return f17592RSAaY;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private void m18646qkFVOXoBRSAaY(int i) {
        if (i < 0 || i >= this.f17593VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m18643DjtfZs(i));
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m24209ixm();
        int i = this.f17593VOXoBRSAa;
        Object[] objArr = this.f17594EcrQTnpuWeUz;
        if (i == objArr.length) {
            this.f17594EcrQTnpuWeUz = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f17594EcrQTnpuWeUz;
        int i2 = this.f17593VOXoBRSAa;
        this.f17593VOXoBRSAa = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        m18646qkFVOXoBRSAaY(i);
        return this.f17594EcrQTnpuWeUz[i];
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.List
    public Object remove(int i) {
        m24209ixm();
        m18646qkFVOXoBRSAaY(i);
        Object[] objArr = this.f17594EcrQTnpuWeUz;
        Object obj = objArr[i];
        int i2 = this.f17593VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f17593VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        m24209ixm();
        m18646qkFVOXoBRSAaY(i);
        Object[] objArr = this.f17594EcrQTnpuWeUz;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f17593VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.J.lCixm
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0305Qd mo17745oBRSAaY(int i) {
        if (i >= this.f17593VOXoBRSAa) {
            return new C0305Qd(Arrays.copyOf(this.f17594EcrQTnpuWeUz, i), this.f17593VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        int i2;
        m24209ixm();
        if (i >= 0 && i <= (i2 = this.f17593VOXoBRSAa)) {
            Object[] objArr = this.f17594EcrQTnpuWeUz;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] objArrM18644RSAaYb = m18644RSAaYb(((i2 * 3) / 2) + 1);
                System.arraycopy(this.f17594EcrQTnpuWeUz, 0, objArrM18644RSAaYb, 0, i);
                System.arraycopy(this.f17594EcrQTnpuWeUz, i, objArrM18644RSAaYb, i + 1, this.f17593VOXoBRSAa - i);
                this.f17594EcrQTnpuWeUz = objArrM18644RSAaYb;
            }
            this.f17594EcrQTnpuWeUz[i] = obj;
            this.f17593VOXoBRSAa++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m18643DjtfZs(i));
    }
}
