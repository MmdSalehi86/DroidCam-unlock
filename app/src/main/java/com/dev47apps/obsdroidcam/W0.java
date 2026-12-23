package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes3.dex */
public abstract class W0 {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final U0 m19250EcrQTnpuWeUzy(Number number, String str) {
        N.m18278jtfZsNJMlC(number, "value");
        N.m18278jtfZsNJMlC(str, "output");
        return new U0("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m19253lCixm(str, 0, 1, null)));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final U0 m19251RSAaYb(InterfaceC0213Eh interfaceC0213Eh) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "keyDescriptor");
        return new U0("Value of type '" + interfaceC0213Eh.mo17156zyhKqkFVOX() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + interfaceC0213Eh.mo17159oBRSAaY() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final Void m19252fZsNJMl(AbstractC1856sNJMlCixm abstractC1856sNJMlCixm, Number number) {
        N.m18278jtfZsNJMlC(abstractC1856sNJMlCixm, "<this>");
        N.m18278jtfZsNJMlC(number, "result");
        AbstractC1856sNJMlCixm.m23830hKqkFVOX(abstractC1856sNJMlCixm, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static /* synthetic */ CharSequence m19253lCixm(CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return m19255puWeUzyhK(charSequence, i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final U0 m19254ixm(Number number, String str, String str2) {
        N.m18278jtfZsNJMlC(number, "value");
        N.m18278jtfZsNJMlC(str, "key");
        N.m18278jtfZsNJMlC(str2, "output");
        return new U0(m19257YbLdHgwGPDjtfZsN(number, str, str2));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final CharSequence m19255puWeUzyhK(CharSequence charSequence, int i) {
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                return (i2 <= 0 ? "" : ".....") + charSequence.subSequence(AbstractC0218Fe.m17451EcrQTnpuWeUzy(i2, 0), AbstractC0218Fe.m17452RSAaYb(i3, charSequence.length())).toString() + (i3 >= charSequence.length() ? "" : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final M0 m19256zyhKqkFVOX(Number number, String str, String str2) {
        N.m18278jtfZsNJMlC(number, "value");
        N.m18278jtfZsNJMlC(str, "key");
        N.m18278jtfZsNJMlC(str2, "output");
        return m19260oBRSAaY(-1, m19257YbLdHgwGPDjtfZsN(number, str, str2));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final String m19257YbLdHgwGPDjtfZsN(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m19253lCixm(str2, 0, 1, null));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final M0 m19258jtfZsNJMlC(int i, String str, CharSequence charSequence) {
        N.m18278jtfZsNJMlC(str, "message");
        N.m18278jtfZsNJMlC(charSequence, "input");
        return m19260oBRSAaY(i, str + "\nJSON input: " + ((Object) m19255puWeUzyhK(charSequence, i)));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final M0 m19259qkFVOXoBRSAaY(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "key");
        N.m18278jtfZsNJMlC(str2, "input");
        return m19260oBRSAaY(-1, "Encountered unknown key '" + str + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: " + ((Object) m19253lCixm(str2, 0, 1, null)));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final M0 m19260oBRSAaY(int i, String str) {
        N.m18278jtfZsNJMlC(str, "message");
        if (i >= 0) {
            str = "Unexpected JSON token at offset " + i + ": " + str;
        }
        return new M0(str);
    }
}
