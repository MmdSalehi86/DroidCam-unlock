package com.dev47apps.obsdroidcam;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1318v1 extends AbstractC1970EcrQTnpuWeUz {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayList f20143jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1318v1(A0 a0, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        super(a0, interfaceC1907DjtfZs, null);
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "nodeConsumer");
        this.f20143jtfZsNJMlC = new ArrayList();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1970EcrQTnpuWeUz
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public void mo20748fZsNJMlCixm(String str, N0 n0) {
        N.m18278jtfZsNJMlC(str, "key");
        N.m18278jtfZsNJMlC(n0, "element");
        this.f20143jtfZsNJMlC.add(Integer.parseInt(str), n0);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0608f9
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
    public String mo20290(InterfaceC0213Eh interfaceC0213Eh, int i) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "descriptor");
        return String.valueOf(i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1970EcrQTnpuWeUz
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public N0 mo20749qkFVOXoB() {
        return new B0(this.f20143jtfZsNJMlC);
    }
}
