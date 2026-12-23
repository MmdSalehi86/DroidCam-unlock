package androidx.room.util;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class TableInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f14692EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Set f14693RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Set f14694ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f14695zyhKqkFVOX;

    public static class Column {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f14696EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean f14697RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f14698ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f14699zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final String f14700jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f14701qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f14702oBRSAaY;

        public Column(String str, String str2, boolean z, int i, String str3, int i2) {
            this.f14699zyhKqkFVOX = str;
            this.f14696EcrQTnpuWeUzy = str2;
            this.f14697RSAaYb = z;
            this.f14702oBRSAaY = i;
            this.f14698ixm = m14902zyhKqkFVOX(str2);
            this.f14700jtfZsNJMlC = str3;
            this.f14701qkFVOXoBRSAaY = i2;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m14902zyhKqkFVOX(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                return 2;
            }
            if (upperCase.contains("BLOB")) {
                return 5;
            }
            return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                Column column = (Column) obj;
                if (this.f14702oBRSAaY != column.f14702oBRSAaY || !this.f14699zyhKqkFVOX.equals(column.f14699zyhKqkFVOX) || this.f14697RSAaYb != column.f14697RSAaYb) {
                    return false;
                }
                if (this.f14701qkFVOXoBRSAaY == 1 && column.f14701qkFVOXoBRSAaY == 2 && (str3 = this.f14700jtfZsNJMlC) != null && !str3.equals(column.f14700jtfZsNJMlC)) {
                    return false;
                }
                if (this.f14701qkFVOXoBRSAaY == 2 && column.f14701qkFVOXoBRSAaY == 1 && (str2 = column.f14700jtfZsNJMlC) != null && !str2.equals(this.f14700jtfZsNJMlC)) {
                    return false;
                }
                int i = this.f14701qkFVOXoBRSAaY;
                if ((i == 0 || i != column.f14701qkFVOXoBRSAaY || ((str = this.f14700jtfZsNJMlC) == null ? column.f14700jtfZsNJMlC == null : str.equals(column.f14700jtfZsNJMlC))) && this.f14698ixm == column.f14698ixm) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f14699zyhKqkFVOX.hashCode() * 31) + this.f14698ixm) * 31) + (this.f14697RSAaYb ? 1231 : 1237)) * 31) + this.f14702oBRSAaY;
        }

        public String toString() {
            return "Column{name='" + this.f14699zyhKqkFVOX + "', type='" + this.f14696EcrQTnpuWeUzy + "', affinity='" + this.f14698ixm + "', notNull=" + this.f14697RSAaYb + ", primaryKeyPosition=" + this.f14702oBRSAaY + ", defaultValue='" + this.f14700jtfZsNJMlC + "'}";
        }
    }

    public static class ForeignKey {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f14703EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final List f14704RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String f14705ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f14706zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final List f14707oBRSAaY;

        public ForeignKey(String str, String str2, String str3, List list, List list2) {
            this.f14706zyhKqkFVOX = str;
            this.f14703EcrQTnpuWeUzy = str2;
            this.f14705ixm = str3;
            this.f14704RSAaYb = Collections.unmodifiableList(list);
            this.f14707oBRSAaY = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ForeignKey foreignKey = (ForeignKey) obj;
            if (this.f14706zyhKqkFVOX.equals(foreignKey.f14706zyhKqkFVOX) && this.f14703EcrQTnpuWeUzy.equals(foreignKey.f14703EcrQTnpuWeUzy) && this.f14705ixm.equals(foreignKey.f14705ixm) && this.f14704RSAaYb.equals(foreignKey.f14704RSAaYb)) {
                return this.f14707oBRSAaY.equals(foreignKey.f14707oBRSAaY);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f14706zyhKqkFVOX.hashCode() * 31) + this.f14703EcrQTnpuWeUzy.hashCode()) * 31) + this.f14705ixm.hashCode()) * 31) + this.f14704RSAaYb.hashCode()) * 31) + this.f14707oBRSAaY.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f14706zyhKqkFVOX + "', onDelete='" + this.f14703EcrQTnpuWeUzy + "', onUpdate='" + this.f14705ixm + '\'' + heJnkK.MMTzNtbH + this.f14704RSAaYb + ", referenceColumnNames=" + this.f14707oBRSAaY + '}';
        }
    }

    public static class ForeignKeyWithSequence implements Comparable<ForeignKeyWithSequence> {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final String f14708VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final String f14709RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final int f14710EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f14711hKqkFVOX;

        public ForeignKeyWithSequence(int i, int i2, String str, String str2) {
            this.f14711hKqkFVOX = i;
            this.f14710EcrQTnpuWeUz = i2;
            this.f14708VOXoBRSAa = str;
            this.f14709RSAaY = str2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(ForeignKeyWithSequence foreignKeyWithSequence) {
            int i = this.f14711hKqkFVOX - foreignKeyWithSequence.f14711hKqkFVOX;
            return i == 0 ? this.f14710EcrQTnpuWeUz - foreignKeyWithSequence.f14710EcrQTnpuWeUz : i;
        }
    }

    public static class Index {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f14712EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final List f14713ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f14714zyhKqkFVOX;

        public Index(String str, boolean z, List list) {
            this.f14714zyhKqkFVOX = str;
            this.f14712EcrQTnpuWeUzy = z;
            this.f14713ixm = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Index index = (Index) obj;
            if (this.f14712EcrQTnpuWeUzy == index.f14712EcrQTnpuWeUzy && this.f14713ixm.equals(index.f14713ixm)) {
                return this.f14714zyhKqkFVOX.startsWith("index_") ? index.f14714zyhKqkFVOX.startsWith("index_") : this.f14714zyhKqkFVOX.equals(index.f14714zyhKqkFVOX);
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f14714zyhKqkFVOX.startsWith("index_") ? -1184239155 : this.f14714zyhKqkFVOX.hashCode()) * 31) + (this.f14712EcrQTnpuWeUzy ? 1 : 0)) * 31) + this.f14713ixm.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f14714zyhKqkFVOX + "', unique=" + this.f14712EcrQTnpuWeUzy + ", columns=" + this.f14713ixm + '}';
        }
    }

    public TableInfo(String str, Map map, Set set, Set set2) {
        this.f14695zyhKqkFVOX = str;
        this.f14692EcrQTnpuWeUzy = Collections.unmodifiableMap(map);
        this.f14694ixm = Collections.unmodifiableSet(set);
        this.f14693RSAaYb = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Map m14896EcrQTnpuWeUzy(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Cursor cursorMo14931Cixm = supportSQLiteDatabase.mo14931Cixm("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorMo14931Cixm.getColumnCount() > 0) {
                int columnIndex = cursorMo14931Cixm.getColumnIndex("name");
                int columnIndex2 = cursorMo14931Cixm.getColumnIndex("type");
                int columnIndex3 = cursorMo14931Cixm.getColumnIndex("notnull");
                int columnIndex4 = cursorMo14931Cixm.getColumnIndex("pk");
                int columnIndex5 = cursorMo14931Cixm.getColumnIndex("dflt_value");
                while (cursorMo14931Cixm.moveToNext()) {
                    String string = cursorMo14931Cixm.getString(columnIndex);
                    map.put(string, new Column(string, cursorMo14931Cixm.getString(columnIndex2), cursorMo14931Cixm.getInt(columnIndex3) != 0, cursorMo14931Cixm.getInt(columnIndex4), cursorMo14931Cixm.getString(columnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorMo14931Cixm.close();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Set m14897RSAaYb(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorMo14931Cixm = supportSQLiteDatabase.mo14931Cixm("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorMo14931Cixm.getColumnIndex("id");
            int columnIndex2 = cursorMo14931Cixm.getColumnIndex("seq");
            int columnIndex3 = cursorMo14931Cixm.getColumnIndex("table");
            int columnIndex4 = cursorMo14931Cixm.getColumnIndex("on_delete");
            int columnIndex5 = cursorMo14931Cixm.getColumnIndex("on_update");
            List<ForeignKeyWithSequence> listM14898ixm = m14898ixm(cursorMo14931Cixm);
            int count = cursorMo14931Cixm.getCount();
            for (int i = 0; i < count; i++) {
                cursorMo14931Cixm.moveToPosition(i);
                if (cursorMo14931Cixm.getInt(columnIndex2) == 0) {
                    int i2 = cursorMo14931Cixm.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (ForeignKeyWithSequence foreignKeyWithSequence : listM14898ixm) {
                        if (foreignKeyWithSequence.f14711hKqkFVOX == i2) {
                            arrayList.add(foreignKeyWithSequence.f14708VOXoBRSAa);
                            arrayList2.add(foreignKeyWithSequence.f14709RSAaY);
                        }
                    }
                    hashSet.add(new ForeignKey(cursorMo14931Cixm.getString(columnIndex3), cursorMo14931Cixm.getString(columnIndex4), cursorMo14931Cixm.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            cursorMo14931Cixm.close();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static List m14898ixm(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new ForeignKeyWithSequence(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static TableInfo m14899zyhKqkFVOX(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        return new TableInfo(str, m14896EcrQTnpuWeUzy(supportSQLiteDatabase, str), m14897RSAaYb(supportSQLiteDatabase, str), m14900jtfZsNJMlC(supportSQLiteDatabase, str));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Set m14900jtfZsNJMlC(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Cursor cursorMo14931Cixm = supportSQLiteDatabase.mo14931Cixm("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorMo14931Cixm.getColumnIndex("name");
            int columnIndex2 = cursorMo14931Cixm.getColumnIndex("origin");
            int columnIndex3 = cursorMo14931Cixm.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (cursorMo14931Cixm.moveToNext()) {
                    if ("c".equals(cursorMo14931Cixm.getString(columnIndex2))) {
                        String string = cursorMo14931Cixm.getString(columnIndex);
                        boolean z = true;
                        if (cursorMo14931Cixm.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        Index indexM14901oBRSAaY = m14901oBRSAaY(supportSQLiteDatabase, string, z);
                        if (indexM14901oBRSAaY == null) {
                            cursorMo14931Cixm.close();
                            return null;
                        }
                        hashSet.add(indexM14901oBRSAaY);
                    }
                }
                cursorMo14931Cixm.close();
                return hashSet;
            }
            cursorMo14931Cixm.close();
            return null;
        } catch (Throwable th) {
            cursorMo14931Cixm.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Index m14901oBRSAaY(SupportSQLiteDatabase supportSQLiteDatabase, String str, boolean z) {
        Cursor cursorMo14931Cixm = supportSQLiteDatabase.mo14931Cixm("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorMo14931Cixm.getColumnIndex("seqno");
            int columnIndex2 = cursorMo14931Cixm.getColumnIndex("cid");
            int columnIndex3 = cursorMo14931Cixm.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorMo14931Cixm.moveToNext()) {
                    if (cursorMo14931Cixm.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorMo14931Cixm.getInt(columnIndex)), cursorMo14931Cixm.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new Index(str, z, arrayList);
            }
            return null;
        } finally {
            cursorMo14931Cixm.close();
        }
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) obj;
        String str = this.f14695zyhKqkFVOX;
        if (str == null ? tableInfo.f14695zyhKqkFVOX != null : !str.equals(tableInfo.f14695zyhKqkFVOX)) {
            return false;
        }
        Map map = this.f14692EcrQTnpuWeUzy;
        if (map == null ? tableInfo.f14692EcrQTnpuWeUzy != null : !map.equals(tableInfo.f14692EcrQTnpuWeUzy)) {
            return false;
        }
        Set set2 = this.f14694ixm;
        if (set2 == null ? tableInfo.f14694ixm != null : !set2.equals(tableInfo.f14694ixm)) {
            return false;
        }
        Set set3 = this.f14693RSAaYb;
        if (set3 == null || (set = tableInfo.f14693RSAaYb) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f14695zyhKqkFVOX;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f14692EcrQTnpuWeUzy;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set set = this.f14694ixm;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.f14695zyhKqkFVOX + "', columns=" + this.f14692EcrQTnpuWeUzy + ", foreignKeys=" + this.f14694ixm + ", indices=" + this.f14693RSAaYb + '}';
    }
}
