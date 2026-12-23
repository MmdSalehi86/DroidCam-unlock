package com.dev47apps.obsdroidcam;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Q extends S {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Q$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX extends AbstractList implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final int f17573VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final int f17574EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int[] f17575hKqkFVOX;

        public zyhKqkFVOX(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && Q.m18593fZsNJMl(this.f17575hKqkFVOX, ((Integer) obj).intValue(), this.f17574EcrQTnpuWeUz, this.f17573VOXoBRSAa) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zyhKqkFVOX)) {
                return super.equals(obj);
            }
            zyhKqkFVOX zyhkqkfvox = (zyhKqkFVOX) obj;
            int size = size();
            if (zyhkqkfvox.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f17575hKqkFVOX[this.f17574EcrQTnpuWeUz + i] != zyhkqkfvox.f17575hKqkFVOX[zyhkqkfvox.f17574EcrQTnpuWeUz + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM18594lCixm = 1;
            for (int i = this.f17574EcrQTnpuWeUz; i < this.f17573VOXoBRSAa; i++) {
                iM18594lCixm = (iM18594lCixm * 31) + Q.m18594lCixm(this.f17575hKqkFVOX[i]);
            }
            return iM18594lCixm;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM18593fZsNJMl;
            if (!(obj instanceof Integer) || (iM18593fZsNJMl = Q.m18593fZsNJMl(this.f17575hKqkFVOX, ((Integer) obj).intValue(), this.f17574EcrQTnpuWeUz, this.f17573VOXoBRSAa)) < 0) {
                return -1;
            }
            return iM18593fZsNJMl - this.f17574EcrQTnpuWeUz;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM18600YbLdHgwGPDjtfZsN;
            if (!(obj instanceof Integer) || (iM18600YbLdHgwGPDjtfZsN = Q.m18600YbLdHgwGPDjtfZsN(this.f17575hKqkFVOX, ((Integer) obj).intValue(), this.f17574EcrQTnpuWeUz, this.f17573VOXoBRSAa)) < 0) {
                return -1;
            }
            return iM18600YbLdHgwGPDjtfZsN - this.f17574EcrQTnpuWeUz;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f17573VOXoBRSAa - this.f17574EcrQTnpuWeUz;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            AbstractC0342Vc.m19220zyhKq(i, i2, size());
            if (i == i2) {
                return Collections.EMPTY_LIST;
            }
            int[] iArr = this.f17575hKqkFVOX;
            int i3 = this.f17574EcrQTnpuWeUz;
            return new zyhKqkFVOX(iArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f17575hKqkFVOX[this.f17574EcrQTnpuWeUz]);
            int i = this.f17574EcrQTnpuWeUz;
            while (true) {
                i++;
                if (i >= this.f17573VOXoBRSAa) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f17575hKqkFVOX[i]);
            }
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer set(int i, Integer num) {
            AbstractC0342Vc.m19217puWeUzyhK(i, size());
            int[] iArr = this.f17575hKqkFVOX;
            int i2 = this.f17574EcrQTnpuWeUz;
            int i3 = iArr[i2 + i];
            iArr[i2 + i] = ((Integer) AbstractC0342Vc.m19211fZsNJMl(num)).intValue();
            return Integer.valueOf(i3);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer get(int i) {
            AbstractC0342Vc.m19217puWeUzyhK(i, size());
            return Integer.valueOf(this.f17575hKqkFVOX[this.f17574EcrQTnpuWeUz + i]);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int[] m18607jtfZsNJMlC() {
            return Arrays.copyOfRange(this.f17575hKqkFVOX, this.f17574EcrQTnpuWeUz, this.f17573VOXoBRSAa);
        }

        public zyhKqkFVOX(int[] iArr, int i, int i2) {
            this.f17575hKqkFVOX = iArr;
            this.f17574EcrQTnpuWeUz = i;
            this.f17573VOXoBRSAa = i2;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m18591DjtfZs(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return j < -2147483648L ? BRSAaYbLdHgw.MUTABLE_FLAG_MASK : (int) j;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m18592RSAaYb(long j) {
        int i = (int) j;
        AbstractC0342Vc.m19222qkFVOXoBRSAaY(((long) i) == j, "Out of range: %s", j);
        return i;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m18593fZsNJMl(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Integer m18595RSAaYbLdHgwGP(String str, int i) {
        Long lM19173oBRSAaY = V3.m19173oBRSAaY(str, i);
        if (lM19173oBRSAaY == null || lM19173oBRSAaY.longValue() != lM19173oBRSAaY.intValue()) {
            return null;
        }
        return Integer.valueOf(lM19173oBRSAaY.intValue());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int[] m18596qkFVOXoB(Collection collection) {
        if (collection instanceof zyhKqkFVOX) {
            return ((zyhKqkFVOX) collection).m18607jtfZsNJMlC();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = ((Number) AbstractC0342Vc.m19211fZsNJMl(array[i])).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static List m18597ixm(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new zyhKqkFVOX(iArr);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m18598puWeUzyhK(byte b, byte b2, byte b3, byte b4) {
        return (b << 24) | ((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m18600YbLdHgwGPDjtfZsN(int[] iArr, int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            if (iArr[i4] == i) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static Integer m18601zyhKq(String str) {
        return m18595RSAaYbLdHgwGP(str, 10);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m18602jtfZsNJMlC(int i, int i2, int i3) {
        AbstractC0342Vc.m19221jtfZsNJMlC(i2 <= i3, "min (%s) must be less than or equal to max (%s)", i2, i3);
        return Math.min(Math.max(i, i2), i3);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m18603qkFVOXoBRSAaY(byte[] bArr) {
        AbstractC0342Vc.m19221jtfZsNJMlC(bArr.length >= 4, "array too small: %s < %s", bArr.length, 4);
        return m18598puWeUzyhK(bArr[0], bArr[1], bArr[2], bArr[3]);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m18604oBRSAaY(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m18594lCixm(int i) {
        return i;
    }
}
