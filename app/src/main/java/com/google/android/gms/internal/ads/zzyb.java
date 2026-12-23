package com.google.android.gms.internal.ads;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzyb extends zzws {

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final zzak f45112DjtfZsNJMl;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final List f45113DjtfZs;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long[][] f45114EcrQTnpuWeU;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f45115RSAaYbLdHgwGP = -1;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzbf[] f45116qkFVOXoB;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final zzxm[] f45117YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final ArrayList f45118zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zzwv f45119OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public zzxz f45120zyhKqkFVOX;

    static {
        zzz zzzVar = new zzz();
        zzzVar.m41333zyhKqkFVOX("MergingMediaSource");
        f45112DjtfZsNJMl = zzzVar.m41332ixm();
    }

    public zzyb(boolean z, boolean z2, zzwv zzwvVar, zzxm... zzxmVarArr) {
        this.f45117YbLdHgwGPDjtfZsN = zzxmVarArr;
        this.f45119OXoBRSAaYbL = zzwvVar;
        this.f45118zyhKq = new ArrayList(Arrays.asList(zzxmVarArr));
        this.f45113DjtfZs = new ArrayList(zzxmVarArr.length);
        int i = 0;
        while (true) {
            int length = zzxmVarArr.length;
            if (i >= length) {
                this.f45116qkFVOXoB = new zzbf[length];
                this.f45114EcrQTnpuWeU = new long[0][];
                new HashMap();
                zzgyb.m37623zyhKqkFVOX(8).m37621EcrQTnpuWeUzy(2).mo37620ixm();
                return;
            }
            this.f45113DjtfZs.add(new ArrayList());
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final zzxi mo41244fZsNJMl(zzxk zzxkVar, zzabl zzablVar, long j) {
        zzbf[] zzbfVarArr = this.f45116qkFVOXoB;
        zzxm[] zzxmVarArr = this.f45117YbLdHgwGPDjtfZsN;
        int length = zzxmVarArr.length;
        zzxi[] zzxiVarArr = new zzxi[length];
        int iMo30793oBRSAaY = zzbfVarArr[0].mo30793oBRSAaY(zzxkVar.f45073zyhKqkFVOX);
        for (int i = 0; i < length; i++) {
            zzxk zzxkVarM41253zyhKqkFVOX = zzxkVar.m41253zyhKqkFVOX(zzbfVarArr[i].mo30792jtfZsNJMlC(iMo30793oBRSAaY));
            zzxiVarArr[i] = zzxmVarArr[i].mo41244fZsNJMl(zzxkVarM41253zyhKqkFVOX, zzablVar, j - this.f45114EcrQTnpuWeU[iMo30793oBRSAaY][i]);
            ((List) this.f45113DjtfZs.get(i)).add(new zzya(zzxkVarM41253zyhKqkFVOX, zzxiVarArr[i], null));
        }
        return new zzxy(this.f45119OXoBRSAaYbL, this.f45114EcrQTnpuWeU[iMo30793oBRSAaY], zzxiVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzws, com.google.android.gms.internal.ads.zzwj
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo41175EcrQTnpuWeU() {
        super.mo41175EcrQTnpuWeU();
        Arrays.fill(this.f45116qkFVOXoB, (Object) null);
        this.f45115RSAaYbLdHgwGP = -1;
        this.f45120zyhKqkFVOX = null;
        ArrayList arrayList = this.f45118zyhKq;
        arrayList.clear();
        Collections.addAll(arrayList, this.f45117YbLdHgwGPDjtfZsN);
    }

    @Override // com.google.android.gms.internal.ads.zzws
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public final /* bridge */ /* synthetic */ zzxk mo41223RSAaY(Object obj, zzxk zzxkVar) {
        int iIntValue = ((Integer) obj).intValue();
        List list = this.f45113DjtfZs;
        List list2 = (List) list.get(iIntValue);
        for (int i = 0; i < list2.size(); i++) {
            if (((zzya) list2.get(i)).m41266zyhKqkFVOX().equals(zzxkVar)) {
                return ((zzya) ((List) list.get(0)).get(i)).m41266zyhKqkFVOX();
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public final zzak mo41254x6428a58a() {
        zzxm[] zzxmVarArr = this.f45117YbLdHgwGPDjtfZsN;
        return zzxmVarArr.length > 0 ? zzxmVarArr[0].mo41254x6428a58a() : f45112DjtfZsNJMl;
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo41250ixm(zzxi zzxiVar) {
        zzxy zzxyVar = (zzxy) zzxiVar;
        int i = 0;
        while (true) {
            zzxm[] zzxmVarArr = this.f45117YbLdHgwGPDjtfZsN;
            if (i >= zzxmVarArr.length) {
                return;
            }
            List list = (List) this.f45113DjtfZs.get(i);
            zzxi zzxiVarM41264EcrQTnpuWeUzy = zzxyVar.m41264EcrQTnpuWeUzy(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (((zzya) list.get(i2)).m41265EcrQTnpuWeUzy().equals(zzxiVarM41264EcrQTnpuWeUzy)) {
                    list.remove(i2);
                    break;
                }
            }
            zzxmVarArr[i].mo41250ixm(zzxyVar.m41264EcrQTnpuWeUzy(i));
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzws, com.google.android.gms.internal.ads.zzwj
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo41187zyhKq(zzin zzinVar) {
        super.mo41187zyhKq(zzinVar);
        int i = 0;
        while (true) {
            zzxm[] zzxmVarArr = this.f45117YbLdHgwGPDjtfZsN;
            if (i >= zzxmVarArr.length) {
                return;
            }
            m41224EcrQTnpuWeUz(Integer.valueOf(i), zzxmVarArr[i]);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwj, com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo41189jtfZsNJMlC(zzak zzakVar) {
        this.f45117YbLdHgwGPDjtfZsN[0].mo41189jtfZsNJMlC(zzakVar);
    }

    @Override // com.google.android.gms.internal.ads.zzws, com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo41226zyhKqkFVOX() throws zzxz {
        zzxz zzxzVar = this.f45120zyhKqkFVOX;
        if (zzxzVar != null) {
            throw zzxzVar;
        }
        super.mo41226zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzws
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final /* bridge */ /* synthetic */ void mo41227hKqkFVOX(Object obj, zzxm zzxmVar, zzbf zzbfVar) {
        int iMo30790ixm;
        Integer num = (Integer) obj;
        if (this.f45120zyhKqkFVOX != null) {
            return;
        }
        if (this.f45115RSAaYbLdHgwGP == -1) {
            iMo30790ixm = zzbfVar.mo30790ixm();
            this.f45115RSAaYbLdHgwGP = iMo30790ixm;
        } else {
            int iMo30790ixm2 = zzbfVar.mo30790ixm();
            int i = this.f45115RSAaYbLdHgwGP;
            if (iMo30790ixm2 != i) {
                this.f45120zyhKqkFVOX = new zzxz(0);
                return;
            }
            iMo30790ixm = i;
        }
        if (this.f45114EcrQTnpuWeU.length == 0) {
            this.f45114EcrQTnpuWeU = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iMo30790ixm, this.f45116qkFVOXoB.length);
        }
        ArrayList arrayList = this.f45118zyhKq;
        arrayList.remove(zzxmVar);
        zzbf[] zzbfVarArr = this.f45116qkFVOXoB;
        zzbfVarArr[num.intValue()] = zzbfVar;
        if (arrayList.isEmpty()) {
            m41192OXoBRSAaYbL(zzbfVarArr[0]);
        }
    }
}
