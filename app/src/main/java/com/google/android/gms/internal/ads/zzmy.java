package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzmy extends zziw {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final /* synthetic */ int f44209YbLdHgwGPDjtfZsN = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f44210RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final HashMap f44211fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Object[] f44212lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzbf[] f44213puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int[] f44214jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int[] f44215qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f44216oBRSAaY;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzmy(Collection collection, zzzf zzzfVar) {
        zzbf[] zzbfVarArr = new zzbf[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            zzbfVarArr[i2] = ((zzmg) it.next()).mo40207EcrQTnpuWeUzy();
            i2++;
        }
        Object[] objArr = new Object[collection.size()];
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            objArr[i] = ((zzmg) it2.next()).mo40209zyhKqkFVOX();
            i++;
        }
        this(zzbfVarArr, objArr, zzzfVar);
    }

    @Override // com.google.android.gms.internal.ads.zziw
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final int mo40090EcrQTnpuWeU(int i) {
        return zzfl.m35701YbLdHgw(this.f44214jtfZsNJMlC, i + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zziw
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final int mo40091lCixm(int i) {
        return this.f44215qkFVOXoBRSAaY[i];
    }

    @Override // com.google.android.gms.internal.ads.zziw
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final zzbf mo40093DjtfZsNJMl(int i) {
        return this.f44213puWeUzyhK[i];
    }

    @Override // com.google.android.gms.internal.ads.zziw
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final int mo40094ixm(int i) {
        return this.f44214jtfZsNJMlC[i];
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final int mo30790ixm() {
        return this.f44216oBRSAaY;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzmy m40465EcrQTnpuWeUz(zzzf zzzfVar) {
        zzbf[] zzbfVarArr = this.f44213puWeUzyhK;
        zzbf[] zzbfVarArr2 = new zzbf[zzbfVarArr.length];
        for (int i = 0; i < zzbfVarArr.length; i++) {
            zzbfVarArr2[i] = new zzmx(this, zzbfVarArr[i]);
        }
        return new zzmy(zzbfVarArr2, this.f44212lCixm, zzzfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo30791zyhKqkFVOX() {
        return this.f44210RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zziw
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final Object mo40096xm(int i) {
        return this.f44212lCixm[i];
    }

    @Override // com.google.android.gms.internal.ads.zziw
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final int mo40097OXoBRSAaYbL(Object obj) {
        Integer num = (Integer) this.f44211fZsNJMl.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.internal.ads.zziw
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final int mo40098zyhKqkFVOX(int i) {
        return zzfl.m35701YbLdHgw(this.f44215qkFVOXoBRSAaY, i + 1, false, false);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List m40466hKqkFVOX() {
        return Arrays.asList(this.f44213puWeUzyhK);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzmy(zzbf[] zzbfVarArr, Object[] objArr, zzzf zzzfVar) {
        super(false, zzzfVar);
        int i = 0;
        this.f44213puWeUzyhK = zzbfVarArr;
        int length = zzbfVarArr.length;
        this.f44214jtfZsNJMlC = new int[length];
        this.f44215qkFVOXoBRSAaY = new int[length];
        this.f44212lCixm = objArr;
        this.f44211fZsNJMl = new HashMap();
        int iMo30791zyhKqkFVOX = 0;
        int iMo30790ixm = 0;
        int i2 = 0;
        while (i < zzbfVarArr.length) {
            zzbf zzbfVar = zzbfVarArr[i];
            this.f44213puWeUzyhK[i2] = zzbfVar;
            this.f44215qkFVOXoBRSAaY[i2] = iMo30791zyhKqkFVOX;
            this.f44214jtfZsNJMlC[i2] = iMo30790ixm;
            iMo30791zyhKqkFVOX += zzbfVar.mo30791zyhKqkFVOX();
            iMo30790ixm += this.f44213puWeUzyhK[i2].mo30790ixm();
            this.f44211fZsNJMl.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.f44210RSAaYb = iMo30791zyhKqkFVOX;
        this.f44216oBRSAaY = iMo30790ixm;
    }
}
