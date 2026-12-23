package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataList extends Table {

    public static final class Vector extends BaseVector {
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static MetadataList m6262fZsNJMl(ByteBuffer byteBuffer, MetadataList metadataList) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return metadataList.m6268qkFVOXoBRSAaY(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static MetadataList m6263lCixm(ByteBuffer byteBuffer) {
        return m6262fZsNJMl(byteBuffer, new MetadataList());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m6264DjtfZs() {
        int iM6269EcrQTnpuWeUzy = m6269EcrQTnpuWeUzy(6);
        if (iM6269EcrQTnpuWeUzy != 0) {
            return m6274oBRSAaY(iM6269EcrQTnpuWeUzy);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m6265qkFVOXoB() {
        int iM6269EcrQTnpuWeUzy = m6269EcrQTnpuWeUzy(4);
        if (iM6269EcrQTnpuWeUzy != 0) {
            return this.f6173EcrQTnpuWeUzy.getInt(iM6269EcrQTnpuWeUzy + this.f6176zyhKqkFVOX);
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m6266puWeUzyhK(int i, ByteBuffer byteBuffer) {
        m6271ixm(i, byteBuffer);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public MetadataItem m6267YbLdHgwGPDjtfZsN(MetadataItem metadataItem, int i) {
        int iM6269EcrQTnpuWeUzy = m6269EcrQTnpuWeUzy(6);
        if (iM6269EcrQTnpuWeUzy != 0) {
            return metadataItem.m6261qkFVOXoBRSAaY(m6272zyhKqkFVOX(m6270RSAaYb(iM6269EcrQTnpuWeUzy) + (i * 4)), this.f6173EcrQTnpuWeUzy);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public MetadataList m6268qkFVOXoBRSAaY(int i, ByteBuffer byteBuffer) {
        m6266puWeUzyhK(i, byteBuffer);
        return this;
    }
}
