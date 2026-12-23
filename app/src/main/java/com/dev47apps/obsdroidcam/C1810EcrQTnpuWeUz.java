package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᲹE㕶c㐢rᶥîゝQⶂø㟧T㐑nᎂÌ㘯p㒡u㑾W㻜õᒈeⲻUᔭÈ〼ÉㆅÚㄜz, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1810EcrQTnpuWeUz extends AbstractC1745zyhKqkFVO implements RSAaYbLdHgwGPDjtf, Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Enum[] f21569hKqkFVOX;

    public C1810EcrQTnpuWeUz(Enum[] enumArr) {
        N.m18278jtfZsNJMlC(enumArr, "entries");
        this.f21569hKqkFVOX = enumArr;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1612fZsNJMl, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return m23649jtfZsNJMlC((Enum) obj);
        }
        return false;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1612fZsNJMl
    public int getSize() {
        return this.f21569hKqkFVOX.length;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1745zyhKqkFVO, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return m23647qkFVOXoB((Enum) obj);
        }
        return -1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1745zyhKqkFVO, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return m23648zyhKq((Enum) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m23647qkFVOXoB(Enum r3) {
        N.m18278jtfZsNJMlC(r3, "element");
        int iOrdinal = r3.ordinal();
        if (((Enum) AbstractC1803YbLdHgwGPDjtf.m23609lCixm(this.f21569hKqkFVOX, iOrdinal)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m23648zyhKq(Enum r2) {
        N.m18278jtfZsNJMlC(r2, "element");
        return indexOf(r2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m23649jtfZsNJMlC(Enum r3) {
        N.m18278jtfZsNJMlC(r3, "element");
        return ((Enum) AbstractC1803YbLdHgwGPDjtf.m23609lCixm(this.f21569hKqkFVOX, r3.ordinal())) == r3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1745zyhKqkFVO, java.util.List
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Enum get(int i) {
        AbstractC1745zyhKqkFVO.Companion.m23298EcrQTnpuWeUzy(i, this.f21569hKqkFVOX.length);
        return this.f21569hKqkFVOX[i];
    }
}
