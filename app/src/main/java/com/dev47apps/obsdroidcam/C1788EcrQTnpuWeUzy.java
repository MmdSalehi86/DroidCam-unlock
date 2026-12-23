package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᯀÊ㤷Ü㞉Æᨸªᙣº㩀E㾠cᗇrᇕîბQὥø㭝TⰱnᦳÌ㮒p㠇u㪽W㼧õ㞻eᾀUⱱÈ㙜ÉㅖÚᱥzᦰûṥyヿÅ㿿Ã㠋Ä, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1788EcrQTnpuWeUzy implements InterfaceC2263LdHgwGPDjt, Serializable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy f21527EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC2263LdHgwGPDjt f21528hKqkFVOX;

    public C1788EcrQTnpuWeUzy(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        N.m18278jtfZsNJMlC(interfaceC2263LdHgwGPDjt, "left");
        N.m18278jtfZsNJMlC(ecrQTnpuWeUzy, "element");
        this.f21528hKqkFVOX = interfaceC2263LdHgwGPDjt;
        this.f21527EcrQTnpuWeUz = ecrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final String m23465puWeUzyhK(String str, InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        N.m18278jtfZsNJMlC(str, "acc");
        N.m18278jtfZsNJMlC(ecrQTnpuWeUzy, "element");
        if (str.length() == 0) {
            return ecrQTnpuWeUzy.toString();
        }
        return str + ", " + ecrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private final int m23467qkFVOXoBRSAaY() {
        int i = 2;
        C1788EcrQTnpuWeUzy c1788EcrQTnpuWeUzy = this;
        while (true) {
            InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt = c1788EcrQTnpuWeUzy.f21528hKqkFVOX;
            c1788EcrQTnpuWeUzy = interfaceC2263LdHgwGPDjt instanceof C1788EcrQTnpuWeUzy ? (C1788EcrQTnpuWeUzy) interfaceC2263LdHgwGPDjt : null;
            if (c1788EcrQTnpuWeUzy == null) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1788EcrQTnpuWeUzy)) {
            return false;
        }
        C1788EcrQTnpuWeUzy c1788EcrQTnpuWeUzy = (C1788EcrQTnpuWeUzy) obj;
        return c1788EcrQTnpuWeUzy.m23467qkFVOXoBRSAaY() == m23467qkFVOXoBRSAaY() && c1788EcrQTnpuWeUzy.m23469jtfZsNJMlC(this);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt
    public Object fold(Object obj, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ) {
        N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ, "operation");
        return interfaceC1999vIEcrQ.invoke(this.f21528hKqkFVOX.fold(obj, interfaceC1999vIEcrQ), this.f21527EcrQTnpuWeUz);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt
    public InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy get(InterfaceC2263LdHgwGPDjt.ixm ixmVar) {
        N.m18278jtfZsNJMlC(ixmVar, "key");
        C1788EcrQTnpuWeUzy c1788EcrQTnpuWeUzy = this;
        while (true) {
            InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy ecrQTnpuWeUzy = c1788EcrQTnpuWeUzy.f21527EcrQTnpuWeUz.get(ixmVar);
            if (ecrQTnpuWeUzy != null) {
                return ecrQTnpuWeUzy;
            }
            InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt = c1788EcrQTnpuWeUzy.f21528hKqkFVOX;
            if (!(interfaceC2263LdHgwGPDjt instanceof C1788EcrQTnpuWeUzy)) {
                return interfaceC2263LdHgwGPDjt.get(ixmVar);
            }
            c1788EcrQTnpuWeUzy = (C1788EcrQTnpuWeUzy) interfaceC2263LdHgwGPDjt;
        }
    }

    public int hashCode() {
        return this.f21528hKqkFVOX.hashCode() + this.f21527EcrQTnpuWeUz.hashCode();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt
    public InterfaceC2263LdHgwGPDjt minusKey(InterfaceC2263LdHgwGPDjt.ixm ixmVar) {
        N.m18278jtfZsNJMlC(ixmVar, "key");
        if (this.f21527EcrQTnpuWeUz.get(ixmVar) != null) {
            return this.f21528hKqkFVOX;
        }
        InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjtMinusKey = this.f21528hKqkFVOX.minusKey(ixmVar);
        if (interfaceC2263LdHgwGPDjtMinusKey == this.f21528hKqkFVOX) {
            return this;
        }
        return interfaceC2263LdHgwGPDjtMinusKey == C2230YbLdHgw.f22967hKqkFVOX ? this.f21527EcrQTnpuWeUz : new C1788EcrQTnpuWeUzy(interfaceC2263LdHgwGPDjtMinusKey, this.f21527EcrQTnpuWeUz);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt
    public InterfaceC2263LdHgwGPDjt plus(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        return InterfaceC2263LdHgwGPDjt.zyhKqkFVOX.m25419EcrQTnpuWeUzy(this, interfaceC2263LdHgwGPDjt);
    }

    public String toString() {
        return '[' + ((String) fold("", new InterfaceC1999vIEcrQ() { // from class: com.dev47apps.obsdroidcam.㙼Ø㾵X㽥ÞᨥöᝆÒ㺅ä㫒oትB㕻íᨨü㢇ÎᨄÔᐐýℲRᴱSᶡAᖺÑᤞa㺇ê㒃ã㽸æᔡY㤶Ð㮝bᝄÓᇁLሩd㘂H
            @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
            public final Object invoke(Object obj, Object obj2) {
                return C1788EcrQTnpuWeUzy.m23465puWeUzyhK((String) obj, (InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy) obj2);
            }
        })) + ']';
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m23468EcrQTnpuWeUzy(InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        return N.m18265EcrQTnpuWeUzy(get(ecrQTnpuWeUzy.getKey()), ecrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m23469jtfZsNJMlC(C1788EcrQTnpuWeUzy c1788EcrQTnpuWeUzy) {
        while (m23468EcrQTnpuWeUzy(c1788EcrQTnpuWeUzy.f21527EcrQTnpuWeUz)) {
            InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt = c1788EcrQTnpuWeUzy.f21528hKqkFVOX;
            if (!(interfaceC2263LdHgwGPDjt instanceof C1788EcrQTnpuWeUzy)) {
                N.m18267RSAaYb(interfaceC2263LdHgwGPDjt, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return m23468EcrQTnpuWeUzy((InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy) interfaceC2263LdHgwGPDjt);
            }
            c1788EcrQTnpuWeUzy = (C1788EcrQTnpuWeUzy) interfaceC2263LdHgwGPDjt;
        }
        return false;
    }
}
