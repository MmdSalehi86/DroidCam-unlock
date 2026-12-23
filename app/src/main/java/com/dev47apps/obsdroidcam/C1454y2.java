package com.dev47apps.obsdroidcam;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1454y2 extends AbstractC1946sNJMlCixm implements InterfaceC1499z2, RandomAccess {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final C1454y2 f20343VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final InterfaceC1499z2 f20344RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final List f20345EcrQTnpuWeUz;

    static {
        C1454y2 c1454y2 = new C1454y2(false);
        f20343VOXoBRSAa = c1454y2;
        f20344RSAaY = c1454y2;
    }

    public C1454y2(boolean z) {
        super(z);
        this.f20345EcrQTnpuWeUz = Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static String m21941jtfZsNJMlC(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof EcrQTnpuWeUzyhK ? ((EcrQTnpuWeUzyhK) obj).m23749zyhKqkFVO() : J.m17737fZsNJMl((byte[]) obj);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m24209ixm();
        this.f20345EcrQTnpuWeUz.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20345EcrQTnpuWeUz.size();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1499z2
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public Object mo18576vIEcrQTnpuWeU(int i) {
        return this.f20345EcrQTnpuWeUz.get(i);
    }

    @Override // com.dev47apps.obsdroidcam.J.lCixm
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1454y2 mo17745oBRSAaY(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f20345EcrQTnpuWeUz);
        return new C1454y2(arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void add(int i, String str) {
        m24209ixm();
        this.f20345EcrQTnpuWeUz.add(i, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1499z2
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public List mo18578RSAaY() {
        return Collections.unmodifiableList(this.f20345EcrQTnpuWeUz);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public String remove(int i) {
        m24209ixm();
        Object objRemove = this.f20345EcrQTnpuWeUz.remove(i);
        ((AbstractList) this).modCount++;
        return m21941jtfZsNJMlC(objRemove);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, com.dev47apps.obsdroidcam.J.lCixm
    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â */
    public /* bridge */ /* synthetic */ boolean mo17747zyhK() {
        return super.mo17747zyhK();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1499z2
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo18579YbLdHgwGPDjtfZsN(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) {
        m24209ixm();
        this.f20345EcrQTnpuWeUz.add(ecrQTnpuWeUzyhK);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public String set(int i, String str) {
        m24209ixm();
        return m21941jtfZsNJMlC(this.f20345EcrQTnpuWeUz.set(i, str));
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public String get(int i) {
        Object obj = this.f20345EcrQTnpuWeUz.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof EcrQTnpuWeUzyhK) {
            EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK = (EcrQTnpuWeUzyhK) obj;
            String strM23749zyhKqkFVO = ecrQTnpuWeUzyhK.m23749zyhKqkFVO();
            if (ecrQTnpuWeUzyhK.mo21572OXoBRSAaYbL()) {
                this.f20345EcrQTnpuWeUz.set(i, strM23749zyhKqkFVO);
            }
            return strM23749zyhKqkFVO;
        }
        byte[] bArr = (byte[]) obj;
        String strM17737fZsNJMl = J.m17737fZsNJMl(bArr);
        if (J.m17743qkFVOXoBRSAaY(bArr)) {
            this.f20345EcrQTnpuWeUz.set(i, strM17737fZsNJMl);
        }
        return strM17737fZsNJMl;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1499z2
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public InterfaceC1499z2 mo18580tfZsNJMlCixm() {
        return mo17747zyhK() ? new Po(this) : this;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        m24209ixm();
        if (collection instanceof InterfaceC1499z2) {
            collection = ((InterfaceC1499z2) collection).mo18578RSAaY();
        }
        boolean zAddAll = this.f20345EcrQTnpuWeUz.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public C1454y2(int i) {
        this(new ArrayList(i));
    }

    public C1454y2(ArrayList arrayList) {
        this.f20345EcrQTnpuWeUz = arrayList;
    }
}
