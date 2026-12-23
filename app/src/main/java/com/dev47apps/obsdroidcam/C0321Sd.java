package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0321Sd implements InterfaceC0238Ia {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f17713EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InterfaceC0230Ha f17714RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f17715ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public OutputStream f17716zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final C0343Vd f17717oBRSAaY = new C0343Vd(this);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Charset f17711jtfZsNJMlC = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final C2014qkFVOXoB f17712qkFVOXoBRSAaY = C2014qkFVOXoB.m24453zyhKqkFVOX("key").m24456EcrQTnpuWeUzy(C2525TnpuWeUzyhK.m25972EcrQTnpuWeUzy().m25973ixm(1).m25974zyhKqkFVOX()).m24457zyhKqkFVOX();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final C2014qkFVOXoB f17710puWeUzyhK = C2014qkFVOXoB.m24453zyhKqkFVOX("value").m24456EcrQTnpuWeUzy(C2525TnpuWeUzyhK.m25972EcrQTnpuWeUzy().m25973ixm(2).m25974zyhKqkFVOX()).m24457zyhKqkFVOX();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final InterfaceC0230Ha f17709lCixm = new InterfaceC0230Ha() { // from class: com.dev47apps.obsdroidcam.Rd
        @Override // com.dev47apps.obsdroidcam.InterfaceC2247xba0a6426
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final void mo17532zyhKqkFVOX(Object obj, Object obj2) {
            C0321Sd.m18781EcrQTnpuWeUzy((Map.Entry) obj, (InterfaceC0238Ia) obj2);
        }
    };

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Sd$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static /* synthetic */ class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f17718zyhKqkFVOX;

        static {
            int[] iArr = new int[InterfaceC0289Od.zyhKqkFVOX.values().length];
            f17718zyhKqkFVOX = iArr;
            try {
                iArr[InterfaceC0289Od.zyhKqkFVOX.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17718zyhKqkFVOX[InterfaceC0289Od.zyhKqkFVOX.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17718zyhKqkFVOX[InterfaceC0289Od.zyhKqkFVOX.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C0321Sd(OutputStream outputStream, Map map, Map map2, InterfaceC0230Ha interfaceC0230Ha) {
        this.f17716zyhKqkFVOX = outputStream;
        this.f17713EcrQTnpuWeUzy = map;
        this.f17715ixm = map2;
        this.f17714RSAaYb = interfaceC0230Ha;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m18781EcrQTnpuWeUzy(Map.Entry entry, InterfaceC0238Ia interfaceC0238Ia) {
        interfaceC0238Ia.mo17683zyhKqkFVOX(f17712qkFVOXoBRSAaY, entry.getKey());
        interfaceC0238Ia.mo17683zyhKqkFVOX(f17710puWeUzyhK, entry.getValue());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static ByteBuffer m18782DjtfZs(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m18783OXoBRSAaYbL(C2014qkFVOXoB c2014qkFVOXoB) {
        InterfaceC0289Od interfaceC0289Od = (InterfaceC0289Od) c2014qkFVOXoB.m24455ixm(InterfaceC0289Od.class);
        if (interfaceC0289Od != null) {
            return interfaceC0289Od.tag();
        }
        throw new tfZsNJ("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static InterfaceC0289Od m18784zyhKqkFVOX(C2014qkFVOXoB c2014qkFVOXoB) {
        InterfaceC0289Od interfaceC0289Od = (InterfaceC0289Od) c2014qkFVOXoB.m24455ixm(InterfaceC0289Od.class);
        if (interfaceC0289Od != null) {
            return interfaceC0289Od;
        }
        throw new tfZsNJ("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public C0321Sd m18785fZsNJMl(C2014qkFVOXoB c2014qkFVOXoB, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            InterfaceC0289Od interfaceC0289OdM18784zyhKqkFVOX = m18784zyhKqkFVOX(c2014qkFVOXoB);
            int i = zyhKqkFVOX.f17718zyhKqkFVOX[interfaceC0289OdM18784zyhKqkFVOX.intEncoding().ordinal()];
            if (i == 1) {
                m18788DjtfZsNJMl(interfaceC0289OdM18784zyhKqkFVOX.tag() << 3);
                m18791ixm(j);
                return this;
            }
            if (i == 2) {
                m18788DjtfZsNJMl(interfaceC0289OdM18784zyhKqkFVOX.tag() << 3);
                m18791ixm((j >> 63) ^ (j << 1));
                return this;
            }
            if (i == 3) {
                m18788DjtfZsNJMl((interfaceC0289OdM18784zyhKqkFVOX.tag() << 3) | 1);
                this.f17716zyhKqkFVOX.write(m18782DjtfZs(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public C0321Sd m18786EcrQTnpuWeU(Object obj) {
        if (obj == null) {
            return this;
        }
        InterfaceC0230Ha interfaceC0230Ha = (InterfaceC0230Ha) this.f17713EcrQTnpuWeUzy.get(obj.getClass());
        if (interfaceC0230Ha != null) {
            interfaceC0230Ha.mo17532zyhKqkFVOX(obj, this);
            return this;
        }
        throw new tfZsNJ("No encoder for " + obj.getClass());
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0238Ia
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0321Sd mo17682RSAaYb(C2014qkFVOXoB c2014qkFVOXoB, long j) {
        return m18785fZsNJMl(c2014qkFVOXoB, j, true);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m18788DjtfZsNJMl(int i) throws IOException {
        while ((i & (-128)) != 0) {
            this.f17716zyhKqkFVOX.write((i & 127) | 128);
            i >>>= 7;
        }
        this.f17716zyhKqkFVOX.write(i & 127);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final C0321Sd m18789RSAaYbLdHgwGP(Np np, C2014qkFVOXoB c2014qkFVOXoB, Object obj, boolean z) {
        this.f17717oBRSAaY.m19225RSAaYb(c2014qkFVOXoB, z);
        np.mo17532zyhKqkFVOX(obj, this.f17717oBRSAaY);
        return this;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long m18790qkFVOXoB(InterfaceC0230Ha interfaceC0230Ha, Object obj) throws IOException {
        F2 f2 = new F2();
        try {
            OutputStream outputStream = this.f17716zyhKqkFVOX;
            this.f17716zyhKqkFVOX = f2;
            try {
                interfaceC0230Ha.mo17532zyhKqkFVOX(obj, this);
                this.f17716zyhKqkFVOX = outputStream;
                long jM17402zyhKqkFVOX = f2.m17402zyhKqkFVOX();
                f2.close();
                return jM17402zyhKqkFVOX;
            } catch (Throwable th) {
                this.f17716zyhKqkFVOX = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f2.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m18791ixm(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.f17716zyhKqkFVOX.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f17716zyhKqkFVOX.write(((int) j) & 127);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public InterfaceC0238Ia m18792ixm(C2014qkFVOXoB c2014qkFVOXoB, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        m18788DjtfZsNJMl((m18783OXoBRSAaYbL(c2014qkFVOXoB) << 3) | 1);
        this.f17716zyhKqkFVOX.write(m18782DjtfZs(8).putDouble(d).array());
        return this;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public C0321Sd m18793puWeUzyhK(C2014qkFVOXoB c2014qkFVOXoB, int i, boolean z) throws IOException {
        if (!z || i != 0) {
            InterfaceC0289Od interfaceC0289OdM18784zyhKqkFVOX = m18784zyhKqkFVOX(c2014qkFVOXoB);
            int i2 = zyhKqkFVOX.f17718zyhKqkFVOX[interfaceC0289OdM18784zyhKqkFVOX.intEncoding().ordinal()];
            if (i2 == 1) {
                m18788DjtfZsNJMl(interfaceC0289OdM18784zyhKqkFVOX.tag() << 3);
                m18788DjtfZsNJMl(i);
                return this;
            }
            if (i2 == 2) {
                m18788DjtfZsNJMl(interfaceC0289OdM18784zyhKqkFVOX.tag() << 3);
                m18788DjtfZsNJMl((i << 1) ^ (i >> 31));
                return this;
            }
            if (i2 == 3) {
                m18788DjtfZsNJMl((interfaceC0289OdM18784zyhKqkFVOX.tag() << 3) | 5);
                this.f17716zyhKqkFVOX.write(m18782DjtfZs(4).putInt(i).array());
                return this;
            }
        }
        return this;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0238Ia
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public InterfaceC0238Ia mo17683zyhKqkFVOX(C2014qkFVOXoB c2014qkFVOXoB, Object obj) {
        return m18796jtfZsNJMlC(c2014qkFVOXoB, obj, true);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public C0321Sd m18794YbLdHgwGPDjtfZsN(C2014qkFVOXoB c2014qkFVOXoB, boolean z, boolean z2) {
        return m18793puWeUzyhK(c2014qkFVOXoB, z ? 1 : 0, z2);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final C0321Sd m18795zyhKq(InterfaceC0230Ha interfaceC0230Ha, C2014qkFVOXoB c2014qkFVOXoB, Object obj, boolean z) throws IOException {
        long jM18790qkFVOXoB = m18790qkFVOXoB(interfaceC0230Ha, obj);
        if (z && jM18790qkFVOXoB == 0) {
            return this;
        }
        m18788DjtfZsNJMl((m18783OXoBRSAaYbL(c2014qkFVOXoB) << 3) | 2);
        m18791ixm(jM18790qkFVOXoB);
        interfaceC0230Ha.mo17532zyhKqkFVOX(obj, this);
        return this;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public InterfaceC0238Ia m18796jtfZsNJMlC(C2014qkFVOXoB c2014qkFVOXoB, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    m18788DjtfZsNJMl((m18783OXoBRSAaYbL(c2014qkFVOXoB) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f17711jtfZsNJMlC);
                    m18788DjtfZsNJMl(bytes.length);
                    this.f17716zyhKqkFVOX.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m18796jtfZsNJMlC(c2014qkFVOXoB, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m18795zyhKq(f17709lCixm, c2014qkFVOXoB, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return m18792ixm(c2014qkFVOXoB, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return m18798oBRSAaY(c2014qkFVOXoB, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return m18785fZsNJMl(c2014qkFVOXoB, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return m18794YbLdHgwGPDjtfZsN(c2014qkFVOXoB, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    InterfaceC0230Ha interfaceC0230Ha = (InterfaceC0230Ha) this.f17713EcrQTnpuWeUzy.get(obj.getClass());
                    if (interfaceC0230Ha != null) {
                        return m18795zyhKq(interfaceC0230Ha, c2014qkFVOXoB, obj, z);
                    }
                    Np np = (Np) this.f17715ixm.get(obj.getClass());
                    if (np != null) {
                        return m18789RSAaYbLdHgwGP(np, c2014qkFVOXoB, obj, z);
                    }
                    if (obj instanceof InterfaceC0273Md) {
                        return m18797qkFVOXoBRSAaY(c2014qkFVOXoB, ((InterfaceC0273Md) obj).getNumber());
                    }
                    return obj instanceof Enum ? m18797qkFVOXoBRSAaY(c2014qkFVOXoB, ((Enum) obj).ordinal()) : m18795zyhKq(this.f17714RSAaYb, c2014qkFVOXoB, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    m18788DjtfZsNJMl((m18783OXoBRSAaYbL(c2014qkFVOXoB) << 3) | 2);
                    m18788DjtfZsNJMl(bArr.length);
                    this.f17716zyhKqkFVOX.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public C0321Sd m18797qkFVOXoBRSAaY(C2014qkFVOXoB c2014qkFVOXoB, int i) {
        return m18793puWeUzyhK(c2014qkFVOXoB, i, true);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public InterfaceC0238Ia m18798oBRSAaY(C2014qkFVOXoB c2014qkFVOXoB, float f, boolean z) throws IOException {
        if (z && f == 0.0f) {
            return this;
        }
        m18788DjtfZsNJMl((m18783OXoBRSAaYbL(c2014qkFVOXoB) << 3) | 5);
        this.f17716zyhKqkFVOX.write(m18782DjtfZs(4).putFloat(f).array());
        return this;
    }
}
