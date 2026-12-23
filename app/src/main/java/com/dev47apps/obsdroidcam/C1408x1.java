package com.dev47apps.obsdroidcam;

import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1408x1 extends C1228t1 {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f20276puWeUzyhK;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public String f20277qkFVOXoBRSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408x1(A0 a0, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        super(a0, interfaceC1907DjtfZs);
        N.m18278jtfZsNJMlC(a0, "json");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "nodeConsumer");
        this.f20276puWeUzyhK = true;
    }

    @Override // com.dev47apps.obsdroidcam.C1228t1, com.dev47apps.obsdroidcam.AbstractC1970EcrQTnpuWeUz
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public void mo20748fZsNJMlCixm(String str, N0 n0) {
        N.m18278jtfZsNJMlC(str, "key");
        N.m18278jtfZsNJMlC(n0, "element");
        if (!this.f20276puWeUzyhK) {
            Map mapM21393sNJMlC = m21393sNJMlC();
            String str2 = this.f20277qkFVOXoBRSAaY;
            if (str2 == null) {
                N.m18280zyhKqkFVOX("tag");
                str2 = null;
            }
            mapM21393sNJMlC.put(str2, n0);
            this.f20276puWeUzyhK = true;
            return;
        }
        if (n0 instanceof AbstractC0823k1) {
            this.f20277qkFVOXoBRSAaY = ((AbstractC0823k1) n0).mo19606ixm();
            this.f20276puWeUzyhK = false;
        } else {
            if (n0 instanceof C0645g1) {
                throw W0.m19251RSAaYb(C0735i1.f19170zyhKqkFVOX.getDescriptor());
            }
            if (!(n0 instanceof B0)) {
                throw new C0572ea();
            }
            throw W0.m19251RSAaYb(C0.f16594zyhKqkFVOX.getDescriptor());
        }
    }

    @Override // com.dev47apps.obsdroidcam.C1228t1, com.dev47apps.obsdroidcam.AbstractC1970EcrQTnpuWeUz
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public N0 mo20749qkFVOXoB() {
        return new C0645g1(m21393sNJMlC());
    }
}
