package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.xk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1435xk extends AbstractC1856sNJMlCixm {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f20303oBRSAaY;

    public C1435xk(String str) {
        N.m18278jtfZsNJMlC(str, "source");
        this.f20303oBRSAaY = str;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public String mo18023DjtfZs(String str, boolean z) {
        N.m18278jtfZsNJMlC(str, "keyToMatch");
        int i = this.f21701zyhKqkFVOX;
        try {
            if (mo18028qkFVOXoB() != 6) {
                return null;
            }
            if (!N.m18265EcrQTnpuWeUzy(z ? mo18031YbLdHgwGPDjtfZsN() : m23848ixm(), str)) {
                return null;
            }
            if (mo18028qkFVOXoB() != 5) {
                return null;
            }
            return z ? m23857zyhKqkFVOX() : m23848ixm();
        } finally {
            this.f21701zyhKqkFVOX = i;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public int mo18025EcrQTnpuWeU(int i) {
        if (i < mo18035jtfZsNJMlC().length()) {
            return i;
        }
        return -1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int mo21890XoBRSAaYbLdHgw() {
        char cCharAt;
        int i = this.f21701zyhKqkFVOX;
        if (i == -1) {
            return i;
        }
        while (i < mo18035jtfZsNJMlC().length() && ((cCharAt = mo18035jtfZsNJMlC().charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.f21701zyhKqkFVOX = i;
        return i;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo21891RSAaYbLdHgwGP(char c) {
        if (this.f21701zyhKqkFVOX == -1) {
            m23835xb13f1487(c);
        }
        String strMo18035jtfZsNJMlC = mo18035jtfZsNJMlC();
        while (this.f21701zyhKqkFVOX < strMo18035jtfZsNJMlC.length()) {
            int i = this.f21701zyhKqkFVOX;
            this.f21701zyhKqkFVOX = i + 1;
            char cCharAt = strMo18035jtfZsNJMlC.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == c) {
                    return;
                } else {
                    m23835xb13f1487(c);
                }
            }
        }
        m23835xb13f1487(c);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public byte mo18028qkFVOXoB() {
        byte bM25450zyhKqkFVOX;
        String strMo18035jtfZsNJMlC = mo18035jtfZsNJMlC();
        do {
            int i = this.f21701zyhKqkFVOX;
            if (i == -1 || i >= strMo18035jtfZsNJMlC.length()) {
                return (byte) 10;
            }
            int i2 = this.f21701zyhKqkFVOX;
            this.f21701zyhKqkFVOX = i2 + 1;
            bM25450zyhKqkFVOX = AbstractC2285AaYbLdHgwGPDjtfZ.m25450zyhKqkFVOX(strMo18035jtfZsNJMlC.charAt(i2));
        } while (bM25450zyhKqkFVOX == 3);
        return bM25450zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public String mo18035jtfZsNJMlC() {
        return this.f20303oBRSAaY;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public boolean mo18030YbLdHgw() {
        int iMo21890XoBRSAaYbLdHgw = mo21890XoBRSAaYbLdHgw();
        if (iMo21890XoBRSAaYbLdHgw == mo18035jtfZsNJMlC().length() || iMo21890XoBRSAaYbLdHgw == -1 || mo18035jtfZsNJMlC().charAt(iMo21890XoBRSAaYbLdHgw) != ',') {
            return false;
        }
        this.f21701zyhKqkFVOX++;
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public String mo18031YbLdHgwGPDjtfZsN() {
        mo21891RSAaYbLdHgwGP('\"');
        int i = this.f21701zyhKqkFVOX;
        int iM18519Cixm = Pk.m18519Cixm(mo18035jtfZsNJMlC(), '\"', i, false, 4, null);
        if (iM18519Cixm == -1) {
            m23850EcrQTnpuWeUz((byte) 1);
            throw new C0691h2();
        }
        for (int i2 = i; i2 < iM18519Cixm; i2++) {
            if (mo18035jtfZsNJMlC().charAt(i2) == '\\') {
                return m23856OXoBRSAaYbL(mo18035jtfZsNJMlC(), this.f21701zyhKqkFVOX, i2);
            }
        }
        this.f21701zyhKqkFVOX = iM18519Cixm + 1;
        String strSubstring = mo18035jtfZsNJMlC().substring(i, iM18519Cixm);
        N.m18281oBRSAaY(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public boolean mo18032jtfZsNJMlC() {
        int i = this.f21701zyhKqkFVOX;
        if (i == -1) {
            return false;
        }
        while (i < mo18035jtfZsNJMlC().length()) {
            char cCharAt = mo18035jtfZsNJMlC().charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f21701zyhKqkFVOX = i;
                return m23841zyhKqkFVO(cCharAt);
            }
            i++;
        }
        this.f21701zyhKqkFVOX = i;
        return false;
    }
}
