package com.dev47apps.obsdroidcam;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ሂOᡑÕᏼØ㣠X㗪Þⲟö㠭Òᑩä㝂o㓚Bㄵí㮶üᢙÎᜎÔ㥔ýⱲRᜱS㒱A㣩Ñ㛴aዉêᅒã㞂æ㬐Y㶶Ðㄸb㼺Ó㙚Lᚴd㛋Hἷìစg, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class OXoBRSAaYbLdHg implements InterfaceC0107 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Future f20639hKqkFVOX;

    public OXoBRSAaYbLdHg(Future future) {
        this.f20639hKqkFVOX = future;
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f20639hKqkFVOX + ']';
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0107
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo20411lCixm() {
        this.f20639hKqkFVOX.cancel(false);
    }
}
