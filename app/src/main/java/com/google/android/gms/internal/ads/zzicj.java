package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzici;
import com.google.android.gms.internal.ads.zzicj;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzicj<MessageType extends zzicj<MessageType, BuilderType>, BuilderType extends zzici<MessageType, BuilderType>> implements zzifp {
    protected transient int zzq = 0;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static void m39280RSAaYbLdHgwGP(Iterable iterable, List list) {
        zzici.m39273OXoBRSAaYbL(iterable, list);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void mo39281DjtfZs(int i) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public byte[] m39282fZsNJMl() {
        try {
            int iMo39617EcrQTnpuWeUzy = mo39617EcrQTnpuWeUzy();
            byte[] bArr = new byte[iMo39617EcrQTnpuWeUzy];
            boolean z = zzidj.f43372EcrQTnpuWeUzy;
            zzidg zzidgVar = new zzidg(bArr, 0, iMo39617EcrQTnpuWeUzy);
            mo39290jtfZsNJMlC(zzidgVar);
            zzidgVar.m39495jtfZsNJMlC();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(m39283EcrQTnpuWeU("byte array"), e);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final String m39283EcrQTnpuWeU(String str) {
        String name = getClass().getName();
        StringBuilder sb = new StringBuilder(name.length() + 18 + String.valueOf(str).length() + 44);
        sb.append("Serializing ");
        sb.append(name);
        sb.append(" to a ");
        sb.append(str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int mo39284qkFVOXoB(zzigh zzighVar) {
        return mo39286YbLdHgwGPDjtfZsN();
    }

    @Override // com.google.android.gms.internal.ads.zzifp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzida mo39285zyhKqkFVOX() {
        try {
            int iMo39617EcrQTnpuWeUzy = mo39617EcrQTnpuWeUzy();
            zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
            byte[] bArr = new byte[iMo39617EcrQTnpuWeUzy];
            boolean z = zzidj.f43372EcrQTnpuWeUzy;
            zzidg zzidgVar = new zzidg(bArr, 0, iMo39617EcrQTnpuWeUzy);
            mo39290jtfZsNJMlC(zzidgVar);
            return zzicw.m39334zyhKqkFVOX(zzidgVar, bArr);
        } catch (IOException e) {
            throw new RuntimeException(m39283EcrQTnpuWeU("ByteString"), e);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int mo39286YbLdHgwGPDjtfZsN() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public zzigs m39287zyhKq() {
        return new zzigs(this);
    }

    @Override // com.google.android.gms.internal.ads.zzifp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo39288qkFVOXoBRSAaY(OutputStream outputStream) {
        zzidi zzidiVar = new zzidi(outputStream, zzidj.m39490EcrQTnpuWeUzy(mo39617EcrQTnpuWeUzy()));
        mo39290jtfZsNJMlC(zzidiVar);
        zzidiVar.mo39474LdHgwGPDjtfZsNJM();
    }
}
