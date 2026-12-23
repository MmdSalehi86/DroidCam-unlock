package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0266Le extends AbstractC1856sNJMlCixm {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f17211jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final C1955ixm f17212qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final InterfaceC0277Mh f17213oBRSAaY;

    public /* synthetic */ C0266Le(InterfaceC0277Mh interfaceC0277Mh, char[] cArr, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(interfaceC0277Mh, (i & 2) != 0 ? new char[Http2.INITIAL_MAX_FRAME_SIZE] : cArr);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String mo18023DjtfZs(String str, boolean z) {
        N.m18278jtfZsNJMlC(str, "keyToMatch");
        return null;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int m18024zyhKq(char c, int i) {
        C1955ixm c1955ixmMo18035jtfZsNJMlC = mo18035jtfZsNJMlC();
        int length = c1955ixmMo18035jtfZsNJMlC.length();
        while (i < length) {
            if (c1955ixmMo18035jtfZsNJMlC.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int mo18025EcrQTnpuWeU(int i) {
        if (i < mo18035jtfZsNJMlC().length()) {
            return i;
        }
        this.f21701zyhKqkFVOX = i;
        mo18033xm();
        return (this.f21701zyhKqkFVOX != 0 || mo18035jtfZsNJMlC().length() == 0) ? -1 : 0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public String mo18026eUzyhK(int i, int i2) {
        return mo18035jtfZsNJMlC().m24227oBRSAaY(i, i2);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m18027YbLdHgwGPDjtfZsN(int i) {
        char[] cArrM24222EcrQTnpuWeUzy = mo18035jtfZsNJMlC().m24222EcrQTnpuWeUzy();
        if (i != 0) {
            int i2 = this.f21701zyhKqkFVOX;
            AbstractC2188Cixm.m25242oBRSAaY(cArrM24222EcrQTnpuWeUzy, cArrM24222EcrQTnpuWeUzy, 0, i2, i2 + i);
        }
        int length = mo18035jtfZsNJMlC().length();
        while (i != length) {
            int iMo18191zyhKqkFVOX = this.f17213oBRSAaY.mo18191zyhKqkFVOX(cArrM24222EcrQTnpuWeUzy, i, length - i);
            if (iMo18191zyhKqkFVOX == -1) {
                mo18035jtfZsNJMlC().m24226jtfZsNJMlC(i);
                this.f17211jtfZsNJMlC = -1;
                break;
            }
            i += iMo18191zyhKqkFVOX;
        }
        this.f21701zyhKqkFVOX = 0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public byte mo18028qkFVOXoB() {
        mo18033xm();
        C1955ixm c1955ixmMo18035jtfZsNJMlC = mo18035jtfZsNJMlC();
        int i = this.f21701zyhKqkFVOX;
        while (true) {
            int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(i);
            if (iMo18025EcrQTnpuWeU == -1) {
                this.f21701zyhKqkFVOX = iMo18025EcrQTnpuWeU;
                return (byte) 10;
            }
            int i2 = iMo18025EcrQTnpuWeU + 1;
            byte bM25450zyhKqkFVOX = AbstractC2285AaYbLdHgwGPDjtfZ.m25450zyhKqkFVOX(c1955ixmMo18035jtfZsNJMlC.charAt(iMo18025EcrQTnpuWeU));
            if (bM25450zyhKqkFVOX != 3) {
                this.f21701zyhKqkFVOX = i2;
                return bM25450zyhKqkFVOX;
            }
            i = i2;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1955ixm mo18035jtfZsNJMlC() {
        return this.f17212qkFVOXoBRSAaY;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean mo18030YbLdHgw() {
        int iMo21890XoBRSAaYbLdHgw = mo21890XoBRSAaYbLdHgw();
        if (iMo21890XoBRSAaYbLdHgw >= mo18035jtfZsNJMlC().length() || iMo21890XoBRSAaYbLdHgw == -1 || mo18035jtfZsNJMlC().charAt(iMo21890XoBRSAaYbLdHgw) != ',') {
            return false;
        }
        this.f21701zyhKqkFVOX++;
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public String mo18031YbLdHgwGPDjtfZsN() {
        mo21891RSAaYbLdHgwGP('\"');
        int i = this.f21701zyhKqkFVOX;
        int iM18024zyhKq = m18024zyhKq('\"', i);
        if (iM18024zyhKq == -1) {
            int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(i);
            if (iMo18025EcrQTnpuWeU != -1) {
                return m23856OXoBRSAaYbL(mo18035jtfZsNJMlC(), this.f21701zyhKqkFVOX, iMo18025EcrQTnpuWeU);
            }
            m23850EcrQTnpuWeUz((byte) 1);
            throw new C0691h2();
        }
        for (int i2 = i; i2 < iM18024zyhKq; i2++) {
            if (mo18035jtfZsNJMlC().charAt(i2) == '\\') {
                return m23856OXoBRSAaYbL(mo18035jtfZsNJMlC(), this.f21701zyhKqkFVOX, i2);
            }
        }
        this.f21701zyhKqkFVOX = iM18024zyhKq + 1;
        return mo18026eUzyhK(i, iM18024zyhKq);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean mo18032jtfZsNJMlC() {
        mo18033xm();
        int i = this.f21701zyhKqkFVOX;
        while (true) {
            int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(i);
            if (iMo18025EcrQTnpuWeU == -1) {
                this.f21701zyhKqkFVOX = iMo18025EcrQTnpuWeU;
                return false;
            }
            char cCharAt = mo18035jtfZsNJMlC().charAt(iMo18025EcrQTnpuWeU);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f21701zyhKqkFVOX = iMo18025EcrQTnpuWeU;
                return m23841zyhKqkFVO(cCharAt);
            }
            i = iMo18025EcrQTnpuWeU + 1;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void mo18033xm() {
        int length = mo18035jtfZsNJMlC().length() - this.f21701zyhKqkFVOX;
        if (length > this.f17211jtfZsNJMlC) {
            return;
        }
        m18027YbLdHgwGPDjtfZsN(length);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1856sNJMlCixm
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo18034oBRSAaY(int i, int i2) {
        StringBuilder sbM23852LdHgwGPDjtfZsNJM = m23852LdHgwGPDjtfZsNJM();
        sbM23852LdHgwGPDjtfZsNJM.append(mo18035jtfZsNJMlC().m24222EcrQTnpuWeUzy(), i, i2 - i);
        N.m18281oBRSAaY(sbM23852LdHgwGPDjtfZsNJM, "this.append(value, start…x, endIndex - startIndex)");
    }

    public C0266Le(InterfaceC0277Mh interfaceC0277Mh, char[] cArr) {
        N.m18278jtfZsNJMlC(interfaceC0277Mh, "reader");
        N.m18278jtfZsNJMlC(cArr, "charsBuffer");
        this.f17213oBRSAaY = interfaceC0277Mh;
        this.f17211jtfZsNJMlC = 128;
        this.f17212qkFVOXoBRSAaY = new C1955ixm(cArr);
        m18027YbLdHgwGPDjtfZsN(0);
    }
}
