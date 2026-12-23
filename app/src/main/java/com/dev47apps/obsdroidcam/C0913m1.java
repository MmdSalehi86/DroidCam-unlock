package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0913m1 extends AbstractC1970EcrQTnpuWeUz {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public N0 f19514jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0913m1(A0 a0, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        super(a0, interfaceC1907DjtfZs, null);
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "nodeConsumer");
        m17503YbLdHgwG("primitive");
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1970EcrQTnpuWeUz
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public void mo20748fZsNJMlCixm(String str, N0 n0) {
        N.m18278jtfZsNJMlC(str, "key");
        N.m18278jtfZsNJMlC(n0, "element");
        if (str != "primitive") {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
        }
        if (this.f19514jtfZsNJMlC != null) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
        this.f19514jtfZsNJMlC = n0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1970EcrQTnpuWeUz
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public N0 mo20749qkFVOXoB() {
        N0 n0 = this.f19514jtfZsNJMlC;
        if (n0 != null) {
            return n0;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }
}
