package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.dev47apps.obsdroidcam.AbstractC2188Cixm;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;
import com.dev47apps.obsdroidcam.N;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0001H\u0001¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u001a\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00028\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b%\u0010\u001cJ'\u0010&\u001a\u00020\n2\u0016\u0010\b\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b&\u0010\tJ!\u0010'\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b'\u0010\u001cJ\u0019\u0010(\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u001fJ!\u0010+\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010\u001cJ'\u0010+\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010,\u001a\u00028\u00012\u0006\u0010-\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b2\u0010\u0012J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u00100J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u00100R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, d2 = {"Landroidx/collection/SimpleArrayMap;", "K", "V", "", "", "capacity", "<init>", "(I)V", "map", "(Landroidx/collection/SimpleArrayMap;)V", "Lcom/dev47apps/obsdroidcam/Ho;", "clear", "()V", "minimumCapacity", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "key", "", "containsKey", "(Ljava/lang/Object;)Z", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "(Ljava/lang/Object;)I", "value", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "defaultValue", "getOrDefault", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "index", "㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ", "(I)Ljava/lang/Object;", "ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò", "ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎", "(ILjava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "put", "㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "size", "()I", "other", "equals", "hashCode", "", "toString", "()Ljava/lang/String;", "hash", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Ljava/lang/Object;I)I", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "", "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ", "[I", "hashes", "", "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz", "[Ljava/lang/Object;", "array", "ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã", "I", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class SimpleArrayMap<K, V> {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters and from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters and from kotlin metadata */
    public Object[] array;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters and from kotlin metadata */
    public int[] hashes;

    public SimpleArrayMap() {
        this(0, 1, null);
    }

    public void clear() {
        if (this.size > 0) {
            this.hashes = ContainerHelpersKt.f2404zyhKqkFVOX;
            this.array = ContainerHelpersKt.f2403ixm;
            this.size = 0;
        }
        if (this.size > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object key) {
        return m2203RSAaYb(key) >= 0;
    }

    public boolean containsValue(Object value) {
        return m2208zyhKqkFVOX(value) >= 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        try {
            if (other instanceof SimpleArrayMap) {
                if (getSize() != ((SimpleArrayMap) other).getSize()) {
                    return false;
                }
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) other;
                int i = this.size;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objM2209jtfZsNJMlC = m2209jtfZsNJMlC(i2);
                    Object objM2204fZsNJMl = m2204fZsNJMl(i2);
                    Object obj = simpleArrayMap.get(objM2209jtfZsNJMlC);
                    if (objM2204fZsNJMl == null) {
                        if (obj != null || !simpleArrayMap.containsKey(objM2209jtfZsNJMlC)) {
                            return false;
                        }
                    } else if (!N.m18265EcrQTnpuWeUzy(objM2204fZsNJMl, obj)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(other instanceof Map) || getSize() != ((Map) other).size()) {
                return false;
            }
            int i3 = this.size;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objM2209jtfZsNJMlC2 = m2209jtfZsNJMlC(i4);
                Object objM2204fZsNJMl2 = m2204fZsNJMl(i4);
                Object obj2 = ((Map) other).get(objM2209jtfZsNJMlC2);
                if (objM2204fZsNJMl2 == null) {
                    if (obj2 != null || !((Map) other).containsKey(objM2209jtfZsNJMlC2)) {
                        return false;
                    }
                } else if (!N.m18265EcrQTnpuWeUzy(objM2204fZsNJMl2, obj2)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public Object get(Object key) {
        int iM2203RSAaYb = m2203RSAaYb(key);
        if (iM2203RSAaYb >= 0) {
            return this.array[(iM2203RSAaYb << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object key, Object defaultValue) {
        int iM2203RSAaYb = m2203RSAaYb(key);
        return iM2203RSAaYb >= 0 ? this.array[(iM2203RSAaYb << 1) + 1] : defaultValue;
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.array;
        int i = this.size;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return this.size <= 0;
    }

    public Object put(Object key, Object value) {
        int i = this.size;
        int iHashCode = key != null ? key.hashCode() : 0;
        int iM2206ixm = key != null ? m2206ixm(key, iHashCode) : m2211oBRSAaY();
        if (iM2206ixm >= 0) {
            int i2 = (iM2206ixm << 1) + 1;
            Object[] objArr = this.array;
            Object obj = objArr[i2];
            objArr[i2] = value;
            return obj;
        }
        int i3 = ~iM2206ixm;
        int[] iArr = this.hashes;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            N.m18281oBRSAaY(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i4 << 1);
            N.m18281oBRSAaY(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
            if (i != this.size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.hashes;
            int i5 = i3 + 1;
            AbstractC2188Cixm.m25238jtfZsNJMlC(iArr2, iArr2, i5, i3, i);
            Object[] objArr2 = this.array;
            AbstractC2188Cixm.m25235puWeUzyhK(objArr2, objArr2, i5 << 1, i3 << 1, this.size << 1);
        }
        int i6 = this.size;
        if (i == i6) {
            int[] iArr3 = this.hashes;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.array;
                int i7 = i3 << 1;
                objArr3[i7] = key;
                objArr3[i7 + 1] = value;
                this.size = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object key, Object value) {
        Object obj = get(key);
        return obj == null ? put(key, value) : obj;
    }

    public Object remove(Object key) {
        int iM2203RSAaYb = m2203RSAaYb(key);
        if (iM2203RSAaYb >= 0) {
            return m2207puWeUzyhK(iM2203RSAaYb);
        }
        return null;
    }

    public Object replace(Object key, Object value) {
        int iM2203RSAaYb = m2203RSAaYb(key);
        if (iM2203RSAaYb >= 0) {
            return m2205lCixm(iM2203RSAaYb, value);
        }
        return null;
    }

    /* JADX INFO: renamed from: size, reason: from getter */
    public int getSize() {
        return this.size;
    }

    public String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objM2209jtfZsNJMlC = m2209jtfZsNJMlC(i2);
            if (objM2209jtfZsNJMlC != sb) {
                sb.append(objM2209jtfZsNJMlC);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objM2204fZsNJMl = m2204fZsNJMl(i2);
            if (objM2204fZsNJMl != sb) {
                sb.append(objM2204fZsNJMl);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m2202EcrQTnpuWeUzy(int minimumCapacity) {
        int i = this.size;
        int[] iArr = this.hashes;
        if (iArr.length < minimumCapacity) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, minimumCapacity);
            N.m18281oBRSAaY(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, minimumCapacity * 2);
            N.m18281oBRSAaY(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
        }
        if (this.size != i) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m2203RSAaYb(Object key) {
        return key == null ? m2211oBRSAaY() : m2206ixm(key, key.hashCode());
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Object m2204fZsNJMl(int index) {
        if (index >= 0 && index < this.size) {
            return this.array[(index << 1) + 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + index).toString());
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Object m2205lCixm(int index, Object value) {
        if (index < 0 || index >= this.size) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + index).toString());
        }
        int i = (index << 1) + 1;
        Object[] objArr = this.array;
        Object obj = objArr[i];
        objArr[i] = value;
        return obj;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m2206ixm(Object key, int hash) {
        int i = this.size;
        if (i == 0) {
            return -1;
        }
        int iM2230zyhKqkFVOX = ContainerHelpersKt.m2230zyhKqkFVOX(this.hashes, i, hash);
        if (iM2230zyhKqkFVOX < 0 || N.m18265EcrQTnpuWeUzy(key, this.array[iM2230zyhKqkFVOX << 1])) {
            return iM2230zyhKqkFVOX;
        }
        int i2 = iM2230zyhKqkFVOX + 1;
        while (i2 < i && this.hashes[i2] == hash) {
            if (N.m18265EcrQTnpuWeUzy(key, this.array[i2 << 1])) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM2230zyhKqkFVOX - 1; i3 >= 0 && this.hashes[i3] == hash; i3--) {
            if (N.m18265EcrQTnpuWeUzy(key, this.array[i3 << 1])) {
                return i3;
            }
        }
        return ~i2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Object m2207puWeUzyhK(int index) {
        int i;
        if (index < 0 || index >= (i = this.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + index).toString());
        }
        Object[] objArr = this.array;
        int i2 = index << 1;
        Object obj = objArr[i2 + 1];
        if (i <= 1) {
            clear();
            return obj;
        }
        int i3 = i - 1;
        int[] iArr = this.hashes;
        if (iArr.length <= 8 || i >= iArr.length / 3) {
            if (index < i3) {
                int i4 = index + 1;
                AbstractC2188Cixm.m25238jtfZsNJMlC(iArr, iArr, index, i4, i);
                Object[] objArr2 = this.array;
                AbstractC2188Cixm.m25235puWeUzyhK(objArr2, objArr2, i2, i4 << 1, i << 1);
            }
            Object[] objArr3 = this.array;
            int i5 = i3 << 1;
            objArr3[i5] = null;
            objArr3[i5 + 1] = null;
        } else {
            int i6 = i > 8 ? i + (i >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i6);
            N.m18281oBRSAaY(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i6 << 1);
            N.m18281oBRSAaY(objArrCopyOf, "copyOf(this, newSize)");
            this.array = objArrCopyOf;
            if (i != this.size) {
                throw new ConcurrentModificationException();
            }
            if (index > 0) {
                AbstractC2188Cixm.m25238jtfZsNJMlC(iArr, this.hashes, 0, 0, index);
                AbstractC2188Cixm.m25235puWeUzyhK(objArr, this.array, 0, 0, i2);
            }
            if (index < i3) {
                int i7 = index + 1;
                AbstractC2188Cixm.m25238jtfZsNJMlC(iArr, this.hashes, index, i7, i);
                AbstractC2188Cixm.m25235puWeUzyhK(objArr, this.array, i2, i7 << 1, i << 1);
            }
        }
        if (i != this.size) {
            throw new ConcurrentModificationException();
        }
        this.size = i3;
        return obj;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m2208zyhKqkFVOX(Object value) {
        int i = this.size * 2;
        Object[] objArr = this.array;
        if (value == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (N.m18265EcrQTnpuWeUzy(value, objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Object m2209jtfZsNJMlC(int index) {
        if (index >= 0 && index < this.size) {
            return this.array[index << 1];
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + index).toString());
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m2210qkFVOXoBRSAaY(SimpleArrayMap map) {
        N.m18278jtfZsNJMlC(map, "map");
        int i = map.size;
        m2202EcrQTnpuWeUzy(this.size + i);
        if (this.size != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(map.m2209jtfZsNJMlC(i2), map.m2204fZsNJMl(i2));
            }
        } else if (i > 0) {
            AbstractC2188Cixm.m25238jtfZsNJMlC(map.hashes, this.hashes, 0, 0, i);
            AbstractC2188Cixm.m25235puWeUzyhK(map.array, this.array, 0, 0, i << 1);
            this.size = i;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m2211oBRSAaY() {
        int i = this.size;
        if (i == 0) {
            return -1;
        }
        int iM2230zyhKqkFVOX = ContainerHelpersKt.m2230zyhKqkFVOX(this.hashes, i, 0);
        if (iM2230zyhKqkFVOX < 0 || this.array[iM2230zyhKqkFVOX << 1] == null) {
            return iM2230zyhKqkFVOX;
        }
        int i2 = iM2230zyhKqkFVOX + 1;
        while (i2 < i && this.hashes[i2] == 0) {
            if (this.array[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM2230zyhKqkFVOX - 1; i3 >= 0 && this.hashes[i3] == 0; i3--) {
            if (this.array[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public SimpleArrayMap(int i) {
        this.hashes = i == 0 ? ContainerHelpersKt.f2404zyhKqkFVOX : new int[i];
        this.array = i == 0 ? ContainerHelpersKt.f2403ixm : new Object[i << 1];
    }

    public boolean remove(Object key, Object value) {
        int iM2203RSAaYb = m2203RSAaYb(key);
        if (iM2203RSAaYb < 0 || !N.m18265EcrQTnpuWeUzy(value, m2204fZsNJMl(iM2203RSAaYb))) {
            return false;
        }
        m2207puWeUzyhK(iM2203RSAaYb);
        return true;
    }

    public boolean replace(Object key, Object oldValue, Object newValue) {
        int iM2203RSAaYb = m2203RSAaYb(key);
        if (iM2203RSAaYb < 0 || !N.m18265EcrQTnpuWeUzy(oldValue, m2204fZsNJMl(iM2203RSAaYb))) {
            return false;
        }
        m2205lCixm(iM2203RSAaYb, newValue);
        return true;
    }

    public /* synthetic */ SimpleArrayMap(int i, int i2, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public SimpleArrayMap(SimpleArrayMap simpleArrayMap) {
        this(0, 1, null);
        if (simpleArrayMap != null) {
            m2210qkFVOXoBRSAaY(simpleArrayMap);
        }
    }
}
