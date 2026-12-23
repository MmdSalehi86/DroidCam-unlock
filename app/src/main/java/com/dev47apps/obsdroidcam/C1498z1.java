package com.dev47apps.obsdroidcam;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1498z1 implements InterfaceC0238Ia, Op {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f20389RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final JsonWriter f20390ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final InterfaceC0230Ha f20392jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f20393qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Map f20394oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public C1498z1 f20391zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f20388EcrQTnpuWeUzy = true;

    public C1498z1(Writer writer, Map map, Map map2, InterfaceC0230Ha interfaceC0230Ha, boolean z) {
        this.f20390ixm = new JsonWriter(writer);
        this.f20389RSAaYb = map;
        this.f20394oBRSAaY = map2;
        this.f20392jtfZsNJMlC = interfaceC0230Ha;
        this.f20393qkFVOXoBRSAaY = z;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m21988DjtfZs(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0238Ia
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public InterfaceC0238Ia mo17682RSAaYb(C2014qkFVOXoB c2014qkFVOXoB, long j) {
        return m21994puWeUzyhK(c2014qkFVOXoB.m24454EcrQTnpuWeUzy(), j);
    }

    @Override // com.dev47apps.obsdroidcam.Op
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1498z1 mo18387ixm(boolean z) throws IOException {
        m21999zyhKqkFVOX();
        this.f20390ixm.value(z);
        return this;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final C1498z1 m21990EcrQTnpuWeU(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        m21999zyhKqkFVOX();
        this.f20390ixm.name(str);
        return m21997jtfZsNJMlC(obj, false);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public C1498z1 m21991lCixm(String str, Object obj) {
        return this.f20393qkFVOXoBRSAaY ? m21990EcrQTnpuWeU(str, obj) : m21992RSAaYbLdHgwGP(str, obj);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final C1498z1 m21992RSAaYbLdHgwGP(String str, Object obj) throws IOException {
        m21999zyhKqkFVOX();
        this.f20390ixm.name(str);
        if (obj != null) {
            return m21997jtfZsNJMlC(obj, false);
        }
        this.f20390ixm.nullValue();
        return this;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m21993qkFVOXoB() {
        m21999zyhKqkFVOX();
        this.f20390ixm.flush();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public C1498z1 m21994puWeUzyhK(String str, long j) throws IOException {
        m21999zyhKqkFVOX();
        this.f20390ixm.name(str);
        return m22000oBRSAaY(j);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0238Ia
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public InterfaceC0238Ia mo17683zyhKqkFVOX(C2014qkFVOXoB c2014qkFVOXoB, Object obj) {
        return m21991lCixm(c2014qkFVOXoB.m24454EcrQTnpuWeUzy(), obj);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public C1498z1 m21995YbLdHgwGPDjtfZsN(byte[] bArr) throws IOException {
        m21999zyhKqkFVOX();
        if (bArr == null) {
            this.f20390ixm.nullValue();
            return this;
        }
        this.f20390ixm.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public C1498z1 m21996zyhKq(InterfaceC0230Ha interfaceC0230Ha, Object obj, boolean z) throws IOException {
        if (!z) {
            this.f20390ixm.beginObject();
        }
        interfaceC0230Ha.mo17532zyhKqkFVOX(obj, this);
        if (!z) {
            this.f20390ixm.endObject();
        }
        return this;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public C1498z1 m21997jtfZsNJMlC(Object obj, boolean z) {
        int i = 0;
        if (z && m21988DjtfZs(obj)) {
            throw new tfZsNJ(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f20390ixm.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f20390ixm.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f20390ixm.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m21997jtfZsNJMlC(it.next(), false);
                }
                this.f20390ixm.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f20390ixm.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m21991lCixm((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new tfZsNJ(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.f20390ixm.endObject();
                return this;
            }
            InterfaceC0230Ha interfaceC0230Ha = (InterfaceC0230Ha) this.f20389RSAaYb.get(obj.getClass());
            if (interfaceC0230Ha != null) {
                return m21996zyhKq(interfaceC0230Ha, obj, z);
            }
            Np np = (Np) this.f20394oBRSAaY.get(obj.getClass());
            if (np != null) {
                np.mo17532zyhKqkFVOX(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m21996zyhKq(this.f20392jtfZsNJMlC, obj, z);
            }
            mo18386EcrQTnpuWeUzy(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return m21995YbLdHgwGPDjtfZsN((byte[]) obj);
        }
        this.f20390ixm.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                this.f20390ixm.value(iArr[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                m22000oBRSAaY(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.f20390ixm.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.f20390ixm.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                m21997jtfZsNJMlC(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                m21997jtfZsNJMlC(obj2, false);
            }
        }
        this.f20390ixm.endArray();
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.Op
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1498z1 mo18386EcrQTnpuWeUzy(String str) throws IOException {
        m21999zyhKqkFVOX();
        this.f20390ixm.value(str);
        return this;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m21999zyhKqkFVOX() throws IOException {
        if (!this.f20388EcrQTnpuWeUzy) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        C1498z1 c1498z1 = this.f20391zyhKqkFVOX;
        if (c1498z1 != null) {
            c1498z1.m21999zyhKqkFVOX();
            this.f20391zyhKqkFVOX.f20388EcrQTnpuWeUzy = false;
            this.f20391zyhKqkFVOX = null;
            this.f20390ixm.endObject();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public C1498z1 m22000oBRSAaY(long j) throws IOException {
        m21999zyhKqkFVOX();
        this.f20390ixm.value(j);
        return this;
    }
}
