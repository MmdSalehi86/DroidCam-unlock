package androidx.media3.common.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class CopyOnWriteMultiset<E> implements Iterable<E> {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f8138hKqkFVOX = new Object();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f8137EcrQTnpuWeUz = new HashMap();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Set f8135VOXoBRSAa = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public List f8136RSAaY = Collections.EMPTY_LIST;

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator<E> it;
        synchronized (this.f8138hKqkFVOX) {
            it = this.f8136RSAaY.iterator();
        }
        return it;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m8095RSAaYb(Object obj) {
        int iIntValue;
        synchronized (this.f8138hKqkFVOX) {
            try {
                iIntValue = this.f8137EcrQTnpuWeUz.containsKey(obj) ? ((Integer) this.f8137EcrQTnpuWeUz.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m8096ixm(Object obj) {
        synchronized (this.f8138hKqkFVOX) {
            try {
                ArrayList arrayList = new ArrayList(this.f8136RSAaY);
                arrayList.add(obj);
                this.f8136RSAaY = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f8137EcrQTnpuWeUz.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f8135VOXoBRSAa);
                    hashSet.add(obj);
                    this.f8135VOXoBRSAa = Collections.unmodifiableSet(hashSet);
                }
                this.f8137EcrQTnpuWeUz.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Set m8097jtfZsNJMlC() {
        Set set;
        synchronized (this.f8138hKqkFVOX) {
            set = this.f8135VOXoBRSAa;
        }
        return set;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m8098qkFVOXoBRSAaY(Object obj) {
        synchronized (this.f8138hKqkFVOX) {
            try {
                Integer num = (Integer) this.f8137EcrQTnpuWeUz.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f8136RSAaY);
                arrayList.remove(obj);
                this.f8136RSAaY = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f8137EcrQTnpuWeUz.remove(obj);
                    HashSet hashSet = new HashSet(this.f8135VOXoBRSAa);
                    hashSet.remove(obj);
                    this.f8135VOXoBRSAa = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f8137EcrQTnpuWeUz.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
