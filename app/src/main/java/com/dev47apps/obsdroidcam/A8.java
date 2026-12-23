package com.dev47apps.obsdroidcam;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes2.dex */
public final class A8 implements Comparable, Parcelable {
    public static final Parcelable.Creator<A8> CREATOR = new zyhKqkFVOX();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f16473VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f16474RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public String f16475zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f16476EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f16477LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long f16478jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Calendar f16479hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.A8$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public A8[] newArray(int i) {
            return new A8[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public A8 createFromParcel(Parcel parcel) {
            return A8.m16927puWeUzyhK(parcel.readInt(), parcel.readInt());
        }
    }

    public A8(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM21679ixm = AbstractC1350vp.m21679ixm(calendar);
        this.f16479hKqkFVOX = calendarM21679ixm;
        this.f16476EcrQTnpuWeUz = calendarM21679ixm.get(2);
        this.f16473VOXoBRSAa = calendarM21679ixm.get(1);
        this.f16474RSAaY = calendarM21679ixm.getMaximum(7);
        this.f16477LdHgwGPDjtfZsNJM = calendarM21679ixm.getActualMaximum(5);
        this.f16478jtfZsNJMlC = calendarM21679ixm.getTimeInMillis();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static A8 m16925fZsNJMl() {
        return new A8(AbstractC1350vp.m21677lCixm());
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static A8 m16926lCixm(long j) {
        Calendar calendarM21682YbLdHgwGPDjtfZsN = AbstractC1350vp.m21682YbLdHgwGPDjtfZsN();
        calendarM21682YbLdHgwGPDjtfZsN.setTimeInMillis(j);
        return new A8(calendarM21682YbLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static A8 m16927puWeUzyhK(int i, int i2) {
        Calendar calendarM21682YbLdHgwGPDjtfZsN = AbstractC1350vp.m21682YbLdHgwGPDjtfZsN();
        calendarM21682YbLdHgwGPDjtfZsN.set(1, i);
        calendarM21682YbLdHgwGPDjtfZsN.set(2, i2);
        return new A8(calendarM21682YbLdHgwGPDjtfZsN);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A8)) {
            return false;
        }
        A8 a8 = (A8) obj;
        return this.f16476EcrQTnpuWeUz == a8.f16476EcrQTnpuWeUz && this.f16473VOXoBRSAa == a8.f16473VOXoBRSAa;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f16476EcrQTnpuWeUz), Integer.valueOf(this.f16473VOXoBRSAa)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16473VOXoBRSAa);
        parcel.writeInt(this.f16476EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long m16928DjtfZs(int i) {
        Calendar calendarM21679ixm = AbstractC1350vp.m21679ixm(this.f16479hKqkFVOX);
        calendarM21679ixm.set(5, i);
        return calendarM21679ixm.getTimeInMillis();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public String m16929EcrQTnpuWeU() {
        if (this.f16475zyhKqkFVO == null) {
            this.f16475zyhKqkFVO = eUzyhKqkFVOX.m22744jtfZsNJMlC(this.f16479hKqkFVOX.getTimeInMillis());
        }
        return this.f16475zyhKqkFVO;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int m16930DjtfZsNJMl(A8 a8) {
        if (this.f16479hKqkFVOX instanceof GregorianCalendar) {
            return ((a8.f16473VOXoBRSAa - this.f16473VOXoBRSAa) * 12) + (a8.f16476EcrQTnpuWeUz - this.f16476EcrQTnpuWeUz);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m16931qkFVOXoB(long j) {
        Calendar calendarM21679ixm = AbstractC1350vp.m21679ixm(this.f16479hKqkFVOX);
        calendarM21679ixm.setTimeInMillis(j);
        return calendarM21679ixm.get(5);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int m16932YbLdHgwGPDjtfZsN(int i) {
        int i2 = this.f16479hKqkFVOX.get(7);
        if (i <= 0) {
            i = this.f16479hKqkFVOX.getFirstDayOfWeek();
        }
        int i3 = i2 - i;
        return i3 < 0 ? i3 + this.f16474RSAaY : i3;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public A8 m16933OXoBRSAaYbL(int i) {
        Calendar calendarM21679ixm = AbstractC1350vp.m21679ixm(this.f16479hKqkFVOX);
        calendarM21679ixm.add(2, i);
        return new A8(calendarM21679ixm);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long m16934zyhKqkFVOX() {
        return this.f16479hKqkFVOX.getTimeInMillis();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(A8 a8) {
        return this.f16479hKqkFVOX.compareTo(a8.f16479hKqkFVOX);
    }
}
