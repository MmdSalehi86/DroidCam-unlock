package com.dev47apps.obsdroidcam;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C1228t1 extends AbstractC1970EcrQTnpuWeUz {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map f20025jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1228t1(A0 a0, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        super(a0, interfaceC1907DjtfZs, null);
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "nodeConsumer");
        this.f20025jtfZsNJMlC = new LinkedHashMap();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1970EcrQTnpuWeUz
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public void mo20748fZsNJMlCixm(String str, N0 n0) {
        N.m18278jtfZsNJMlC(str, "key");
        N.m18278jtfZsNJMlC(n0, "element");
        this.f20025jtfZsNJMlC.put(str, n0);
    }

    @Override // com.dev47apps.obsdroidcam.Fl, com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo17502EcrQTnpuWeUz(InterfaceC0213Eh interfaceC0213Eh, int i, InterfaceC0309Qh interfaceC0309Qh, Object obj) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "descriptor");
        N.m18278jtfZsNJMlC(interfaceC0309Qh, "serializer");
        if (obj != null || this.f22084RSAaYb.m17396jtfZsNJMlC()) {
            super.mo17502EcrQTnpuWeUz(interfaceC0213Eh, i, interfaceC0309Qh, obj);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1970EcrQTnpuWeUz
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public N0 mo20749qkFVOXoB() {
        return new C0645g1(this.f20025jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final Map m21393sNJMlC() {
        return this.f20025jtfZsNJMlC;
    }
}
