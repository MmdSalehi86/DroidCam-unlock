package androidx.work.impl.model;

import androidx.arch.core.util.Function;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class WorkSpec {

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final String f15987DjtfZsNJMl = Logger.m15677jtfZsNJMlC("WorkSpec");

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final Function f15988ixm = new Function<List<WorkInfoPojo>, List<WorkInfo>>() { // from class: androidx.work.impl.model.WorkSpec.1
        @Override // androidx.arch.core.util.Function
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List apply(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((WorkInfoPojo) it.next()).m15982zyhKqkFVOX());
            }
            return arrayList;
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public WorkInfo.State f15989EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public BackoffPolicy f15990DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f15991RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Constraints f15992fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f15993EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f15994lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f15995RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f15996qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f15997ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f15998puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f15999zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f16000YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f16001zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Data f16002jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f16003qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public OutOfQuotaPolicy f16004OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f16005zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Data f16006oBRSAaY;

    public static class IdAndState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public WorkInfo.State f16007EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public String f16008zyhKqkFVOX;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IdAndState)) {
                return false;
            }
            IdAndState idAndState = (IdAndState) obj;
            if (this.f16007EcrQTnpuWeUzy != idAndState.f16007EcrQTnpuWeUzy) {
                return false;
            }
            return this.f16008zyhKqkFVOX.equals(idAndState.f16008zyhKqkFVOX);
        }

        public int hashCode() {
            return (this.f16008zyhKqkFVOX.hashCode() * 31) + this.f16007EcrQTnpuWeUzy.hashCode();
        }
    }

    public static class WorkInfoPojo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public WorkInfo.State f16009EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f16010RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Data f16011ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public String f16012zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public List f16013jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public List f16014oBRSAaY;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WorkInfoPojo)) {
                return false;
            }
            WorkInfoPojo workInfoPojo = (WorkInfoPojo) obj;
            if (this.f16010RSAaYb != workInfoPojo.f16010RSAaYb) {
                return false;
            }
            String str = this.f16012zyhKqkFVOX;
            if (str == null ? workInfoPojo.f16012zyhKqkFVOX != null : !str.equals(workInfoPojo.f16012zyhKqkFVOX)) {
                return false;
            }
            if (this.f16009EcrQTnpuWeUzy != workInfoPojo.f16009EcrQTnpuWeUzy) {
                return false;
            }
            Data data = this.f16011ixm;
            if (data == null ? workInfoPojo.f16011ixm != null : !data.equals(workInfoPojo.f16011ixm)) {
                return false;
            }
            List list = this.f16014oBRSAaY;
            if (list == null ? workInfoPojo.f16014oBRSAaY != null : !list.equals(workInfoPojo.f16014oBRSAaY)) {
                return false;
            }
            List list2 = this.f16013jtfZsNJMlC;
            List list3 = workInfoPojo.f16013jtfZsNJMlC;
            if (list2 != null) {
                return list2.equals(list3);
            }
            return list3 == null;
        }

        public int hashCode() {
            String str = this.f16012zyhKqkFVOX;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            WorkInfo.State state = this.f16009EcrQTnpuWeUzy;
            int iHashCode2 = (iHashCode + (state != null ? state.hashCode() : 0)) * 31;
            Data data = this.f16011ixm;
            int iHashCode3 = (((iHashCode2 + (data != null ? data.hashCode() : 0)) * 31) + this.f16010RSAaYb) * 31;
            List list = this.f16014oBRSAaY;
            int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List list2 = this.f16013jtfZsNJMlC;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public WorkInfo m15982zyhKqkFVOX() {
            List list = this.f16013jtfZsNJMlC;
            return new WorkInfo(UUID.fromString(this.f16012zyhKqkFVOX), this.f16009EcrQTnpuWeUzy, this.f16011ixm, this.f16014oBRSAaY, (list == null || list.isEmpty()) ? Data.f15621ixm : (Data) this.f16013jtfZsNJMlC.get(0), this.f16010RSAaYb);
        }
    }

    public WorkSpec(String str, String str2) {
        this.f15989EcrQTnpuWeUzy = WorkInfo.State.ENQUEUED;
        Data data = Data.f15621ixm;
        this.f16006oBRSAaY = data;
        this.f16002jtfZsNJMlC = data;
        this.f15992fZsNJMl = Constraints.f15600lCixm;
        this.f15990DjtfZs = BackoffPolicy.EXPONENTIAL;
        this.f15996qkFVOXoB = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        this.f15993EcrQTnpuWeU = -1L;
        this.f16004OXoBRSAaYbL = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f15999zyhKqkFVOX = str;
        this.f15997ixm = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && WorkSpec.class == obj.getClass()) {
            WorkSpec workSpec = (WorkSpec) obj;
            if (this.f16003qkFVOXoBRSAaY != workSpec.f16003qkFVOXoBRSAaY || this.f15998puWeUzyhK != workSpec.f15998puWeUzyhK || this.f15994lCixm != workSpec.f15994lCixm || this.f16000YbLdHgwGPDjtfZsN != workSpec.f16000YbLdHgwGPDjtfZsN || this.f15996qkFVOXoB != workSpec.f15996qkFVOXoB || this.f16001zyhKq != workSpec.f16001zyhKq || this.f15995RSAaYbLdHgwGP != workSpec.f15995RSAaYbLdHgwGP || this.f15993EcrQTnpuWeU != workSpec.f15993EcrQTnpuWeU || this.f16005zyhKqkFVOX != workSpec.f16005zyhKqkFVOX || !this.f15999zyhKqkFVOX.equals(workSpec.f15999zyhKqkFVOX) || this.f15989EcrQTnpuWeUzy != workSpec.f15989EcrQTnpuWeUzy || !this.f15997ixm.equals(workSpec.f15997ixm)) {
                return false;
            }
            String str = this.f15991RSAaYb;
            if (str == null ? workSpec.f15991RSAaYb != null : !str.equals(workSpec.f15991RSAaYb)) {
                return false;
            }
            if (this.f16006oBRSAaY.equals(workSpec.f16006oBRSAaY) && this.f16002jtfZsNJMlC.equals(workSpec.f16002jtfZsNJMlC) && this.f15992fZsNJMl.equals(workSpec.f15992fZsNJMl) && this.f15990DjtfZs == workSpec.f15990DjtfZs && this.f16004OXoBRSAaYbL == workSpec.f16004OXoBRSAaYbL) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f15999zyhKqkFVOX.hashCode() * 31) + this.f15989EcrQTnpuWeUzy.hashCode()) * 31) + this.f15997ixm.hashCode()) * 31;
        String str = this.f15991RSAaYb;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f16006oBRSAaY.hashCode()) * 31) + this.f16002jtfZsNJMlC.hashCode()) * 31;
        long j = this.f16003qkFVOXoBRSAaY;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f15998puWeUzyhK;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f15994lCixm;
        int iHashCode3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f15992fZsNJMl.hashCode()) * 31) + this.f16000YbLdHgwGPDjtfZsN) * 31) + this.f15990DjtfZs.hashCode()) * 31;
        long j4 = this.f15996qkFVOXoB;
        int i3 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f16001zyhKq;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f15995RSAaYbLdHgwGP;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f15993EcrQTnpuWeU;
        return ((((i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.f16005zyhKqkFVOX ? 1 : 0)) * 31) + this.f16004OXoBRSAaYbL.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f15999zyhKqkFVOX + "}";
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m15977EcrQTnpuWeUzy() {
        return !Constraints.f15600lCixm.equals(this.f15992fZsNJMl);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m15978RSAaYb() {
        return this.f15998puWeUzyhK != 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m15979ixm() {
        return this.f15989EcrQTnpuWeUzy == WorkInfo.State.ENQUEUED && this.f16000YbLdHgwGPDjtfZsN > 0;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m15980zyhKqkFVOX() {
        if (m15979ixm()) {
            return this.f16001zyhKq + Math.min(18000000L, this.f15990DjtfZs == BackoffPolicy.LINEAR ? this.f15996qkFVOXoB * ((long) this.f16000YbLdHgwGPDjtfZsN) : (long) Math.scalb(this.f15996qkFVOXoB, this.f16000YbLdHgwGPDjtfZsN - 1));
        }
        if (!m15978RSAaYb()) {
            long jCurrentTimeMillis = this.f16001zyhKq;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f16003qkFVOXoBRSAaY;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j = this.f16001zyhKq;
        long j2 = j == 0 ? jCurrentTimeMillis2 + this.f16003qkFVOXoBRSAaY : j;
        long j3 = this.f15994lCixm;
        long j4 = this.f15998puWeUzyhK;
        if (j3 != j4) {
            return j2 + j4 + (j == 0 ? j3 * (-1) : 0L);
        }
        return j2 + (j != 0 ? j4 : 0L);
    }

    public WorkSpec(WorkSpec workSpec) {
        this.f15989EcrQTnpuWeUzy = WorkInfo.State.ENQUEUED;
        Data data = Data.f15621ixm;
        this.f16006oBRSAaY = data;
        this.f16002jtfZsNJMlC = data;
        this.f15992fZsNJMl = Constraints.f15600lCixm;
        this.f15990DjtfZs = BackoffPolicy.EXPONENTIAL;
        this.f15996qkFVOXoB = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        this.f15993EcrQTnpuWeU = -1L;
        this.f16004OXoBRSAaYbL = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f15999zyhKqkFVOX = workSpec.f15999zyhKqkFVOX;
        this.f15997ixm = workSpec.f15997ixm;
        this.f15989EcrQTnpuWeUzy = workSpec.f15989EcrQTnpuWeUzy;
        this.f15991RSAaYb = workSpec.f15991RSAaYb;
        this.f16006oBRSAaY = new Data(workSpec.f16006oBRSAaY);
        this.f16002jtfZsNJMlC = new Data(workSpec.f16002jtfZsNJMlC);
        this.f16003qkFVOXoBRSAaY = workSpec.f16003qkFVOXoBRSAaY;
        this.f15998puWeUzyhK = workSpec.f15998puWeUzyhK;
        this.f15994lCixm = workSpec.f15994lCixm;
        this.f15992fZsNJMl = new Constraints(workSpec.f15992fZsNJMl);
        this.f16000YbLdHgwGPDjtfZsN = workSpec.f16000YbLdHgwGPDjtfZsN;
        this.f15990DjtfZs = workSpec.f15990DjtfZs;
        this.f15996qkFVOXoB = workSpec.f15996qkFVOXoB;
        this.f16001zyhKq = workSpec.f16001zyhKq;
        this.f15995RSAaYbLdHgwGP = workSpec.f15995RSAaYbLdHgwGP;
        this.f15993EcrQTnpuWeU = workSpec.f15993EcrQTnpuWeU;
        this.f16005zyhKqkFVOX = workSpec.f16005zyhKqkFVOX;
        this.f16004OXoBRSAaYbL = workSpec.f16004OXoBRSAaYbL;
    }
}
