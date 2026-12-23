package com.dev47apps.obsdroidcam;

import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㴖ÕჳØጶXᏳÞ㐥ö㕫Òⱸä㧊oᗓBᇬí㑀üᾐÎᎺÔ㦳ýⶖR㔓SᇭA, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2451XoBRSA extends AbstractC2137YbLdHgwGPDjtfZsN {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final S1 f23369zyhKqkFVOX;

    public /* synthetic */ AbstractC2451XoBRSA(S1 s1, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(s1);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public abstract InterfaceC0213Eh getDescriptor();

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        int iMo17201oBRSAaY = mo17201oBRSAaY(obj);
        InterfaceC0213Eh descriptor = getDescriptor();
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo17483lCixm = interfaceC2499zyhKqkFVOX.mo17483lCixm(descriptor, iMo17201oBRSAaY);
        Iterator itMo19310RSAaYb = mo19310RSAaYb(obj);
        for (int i = 0; i < iMo17201oBRSAaY; i++) {
            interfaceC1859YbLdHgwGPDjMo17483lCixm.mo17500ixm(getDescriptor(), i, this.f23369zyhKqkFVOX, itMo19310RSAaYb.next());
        }
        interfaceC1859YbLdHgwGPDjMo17483lCixm.mo17501ixm(descriptor);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo17196puWeUzyhK(InterfaceC1660Cixm interfaceC1660Cixm, int i, Object obj, boolean z) {
        N.m18278jtfZsNJMlC(interfaceC1660Cixm, "decoder");
        mo19452zyhKq(obj, i, InterfaceC1660Cixm.zyhKqkFVOX.m22789ixm(interfaceC1660Cixm, getDescriptor(), i, this.f23369zyhKqkFVOX, null, 8, null));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public abstract void mo19452zyhKq(Object obj, int i, Object obj2);

    @Override // com.dev47apps.obsdroidcam.AbstractC2137YbLdHgwGPDjtfZsN
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo18422qkFVOXoBRSAaY(InterfaceC1660Cixm interfaceC1660Cixm, Object obj, int i, int i2) {
        N.m18278jtfZsNJMlC(interfaceC1660Cixm, "decoder");
        if (i2 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i3 = 0; i3 < i2; i3++) {
            mo17196puWeUzyhK(interfaceC1660Cixm, i + i3, obj, false);
        }
    }

    public AbstractC2451XoBRSA(S1 s1) {
        super(null);
        this.f23369zyhKqkFVOX = s1;
    }
}
