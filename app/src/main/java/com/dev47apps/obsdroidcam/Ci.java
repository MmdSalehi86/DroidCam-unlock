package com.dev47apps.obsdroidcam;

import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: loaded from: classes3.dex */
public final class Ci extends AbstractC0665gd implements S1 {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Ci f16641ixm = new Ci();

    public Ci() {
        super(vIEcrQTnpu.m22605RSAaY(Di.f16689zyhKqkFVOX));
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0665gd
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public short[] mo17200OXoBRSAaYbL() {
        return new short[0];
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0665gd
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo17193lCixm(InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, short[] sArr, int i) {
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "encoder");
        N.m18278jtfZsNJMlC(sArr, AppLovinEventTypes.USER_VIEWED_CONTENT);
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC1859YbLdHgwGPDj.mo17520hKqkFVOX(getDescriptor(), i2, sArr[i2]);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2451XoBRSA, com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo17196puWeUzyhK(InterfaceC1660Cixm interfaceC1660Cixm, int i, Bi bi, boolean z) {
        N.m18278jtfZsNJMlC(interfaceC1660Cixm, "decoder");
        N.m18278jtfZsNJMlC(bi, "builder");
        bi.m17132oBRSAaY(interfaceC1660Cixm.mo17363YbLdHgwGPDjtfZsN(getDescriptor(), i));
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo17201oBRSAaY(short[] sArr) {
        N.m18278jtfZsNJMlC(sArr, "<this>");
        return sArr.length;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Bi mo17197YbLdHgwGPDjtfZsN(short[] sArr) {
        N.m18278jtfZsNJMlC(sArr, "<this>");
        return new Bi(sArr);
    }
}
