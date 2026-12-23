package com.dev47apps.obsdroidcam;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.u9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1281u9 extends EcrQTnpuWeUzyhK.lCixm {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final ByteBuffer f20100LdHgwGPDjtfZsNJM;

    public C1281u9(ByteBuffer byteBuffer) {
        J.m17735EcrQTnpuWeUzy(byteBuffer, "buffer");
        this.f20100LdHgwGPDjtfZsNJM = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EcrQTnpuWeUzyhK)) {
            return false;
        }
        EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK = (EcrQTnpuWeUzyhK) obj;
        if (size() != ecrQTnpuWeUzyhK.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        return obj instanceof C1281u9 ? this.f20100LdHgwGPDjtfZsNJM.equals(((C1281u9) obj).f20100LdHgwGPDjtfZsNJM) : this.f20100LdHgwGPDjtfZsNJM.equals(ecrQTnpuWeUzyhK.mo21564RSAaYb());
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    public int size() {
        return this.f20100LdHgwGPDjtfZsNJM.remaining();
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ByteBuffer mo21564RSAaYb() {
        return this.f20100LdHgwGPDjtfZsNJM.asReadOnlyBuffer();
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void mo21565EcrQTnpuWeU(byte[] bArr, int i, int i2, int i3) {
        ByteBuffer byteBufferSlice = this.f20100LdHgwGPDjtfZsNJM.slice();
        AbstractC0421b0.m19681EcrQTnpuWeUzy(byteBufferSlice, i);
        byteBufferSlice.get(bArr, i2, i3);
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void mo21566XoBRSAaYbLdHgw(AbstractC1706AaYbLdH abstractC1706AaYbLdH) {
        abstractC1706AaYbLdH.mo23094zyhKqkFVOX(this.f20100LdHgwGPDjtfZsNJM.slice());
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public QTnpuWeUzyhKqkFV mo21567lCixm() {
        return QTnpuWeUzyhKqkFV.m22370fZsNJMl(this.f20100LdHgwGPDjtfZsNJM, true);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final ByteBuffer m21568eUzyhK(int i, int i2) {
        if (i < this.f20100LdHgwGPDjtfZsNJM.position() || i2 > this.f20100LdHgwGPDjtfZsNJM.limit() || i > i2) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2)));
        }
        ByteBuffer byteBufferSlice = this.f20100LdHgwGPDjtfZsNJM.slice();
        AbstractC0421b0.m19681EcrQTnpuWeUzy(byteBufferSlice, i - this.f20100LdHgwGPDjtfZsNJM.position());
        AbstractC0421b0.m19682zyhKqkFVOX(byteBufferSlice, i2 - this.f20100LdHgwGPDjtfZsNJM.position());
        return byteBufferSlice;
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public EcrQTnpuWeUzyhK mo21569AaYbLdHgwGPDjtfZ(int i, int i2) {
        try {
            return new C1281u9(m21568eUzyhK(i, i2));
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public byte mo21570jtfZsNJMlC(int i) {
        try {
            return this.f20100LdHgwGPDjtfZsNJM.get(i);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int mo21571xm(int i, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + this.f20100LdHgwGPDjtfZsNJM.get(i4);
        }
        return i;
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean mo21572OXoBRSAaYbL() {
        return AbstractC1395wp.m21753OXoBRSAaYbL(this.f20100LdHgwGPDjtfZsNJM);
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public byte mo21573zyhKqkFVOX(int i) {
        return mo21570jtfZsNJMlC(i);
    }

    @Override // com.dev47apps.obsdroidcam.EcrQTnpuWeUzyhK
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public String mo21574jtfZsNJMlC(Charset charset) {
        byte[] bArrM23753hKqkFVOX;
        int length;
        int iArrayOffset;
        if (this.f20100LdHgwGPDjtfZsNJM.hasArray()) {
            bArrM23753hKqkFVOX = this.f20100LdHgwGPDjtfZsNJM.array();
            iArrayOffset = this.f20100LdHgwGPDjtfZsNJM.arrayOffset() + this.f20100LdHgwGPDjtfZsNJM.position();
            length = this.f20100LdHgwGPDjtfZsNJM.remaining();
        } else {
            bArrM23753hKqkFVOX = m23753hKqkFVOX();
            length = bArrM23753hKqkFVOX.length;
            iArrayOffset = 0;
        }
        return new String(bArrM23753hKqkFVOX, iArrayOffset, length, charset);
    }
}
