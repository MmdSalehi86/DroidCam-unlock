package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
class ActivityChooserModel extends DataSetObservable {

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final String f1043zyhKq = "ActivityChooserModel";

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Context f1046RSAaYb;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public OnChooseActivityListener f1049qkFVOXoB;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Intent f1054jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f1056oBRSAaY;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final Object f1042RSAaYbLdHgwGP = new Object();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final Map f1041EcrQTnpuWeU = new HashMap();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f1052zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f1044EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f1050ixm = new ArrayList();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ActivitySorter f1055qkFVOXoBRSAaY = new DefaultSorter();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f1051puWeUzyhK = 50;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f1048lCixm = true;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f1047fZsNJMl = false;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f1053YbLdHgwGPDjtfZsN = true;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f1045DjtfZs = false;

    public interface ActivityChooserModelClient {
    }

    public static final class ActivityResolveInfo implements Comparable<ActivityResolveInfo> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public float f1057EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final ResolveInfo f1058hKqkFVOX;

        public ActivityResolveInfo(ResolveInfo resolveInfo) {
            this.f1058hKqkFVOX = resolveInfo;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && ActivityResolveInfo.class == obj.getClass() && Float.floatToIntBits(this.f1057EcrQTnpuWeUz) == Float.floatToIntBits(((ActivityResolveInfo) obj).f1057EcrQTnpuWeUz);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f1057EcrQTnpuWeUz) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.f1058hKqkFVOX.toString() + "; weight:" + new BigDecimal(this.f1057EcrQTnpuWeUz) + "]";
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(ActivityResolveInfo activityResolveInfo) {
            return Float.floatToIntBits(activityResolveInfo.f1057EcrQTnpuWeUz) - Float.floatToIntBits(this.f1057EcrQTnpuWeUz);
        }
    }

    public interface ActivitySorter {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo977zyhKqkFVOX(Intent intent, List list, List list2);
    }

    public static final class DefaultSorter implements ActivitySorter {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Map f1059zyhKqkFVOX = new HashMap();

        @Override // androidx.appcompat.widget.ActivityChooserModel.ActivitySorter
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo977zyhKqkFVOX(Intent intent, List list, List list2) {
            Map map = this.f1059zyhKqkFVOX;
            map.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ActivityResolveInfo activityResolveInfo = (ActivityResolveInfo) list.get(i);
                activityResolveInfo.f1057EcrQTnpuWeUz = 0.0f;
                ActivityInfo activityInfo = activityResolveInfo.f1058hKqkFVOX.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), activityResolveInfo);
            }
            float f = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                HistoricalRecord historicalRecord = (HistoricalRecord) list2.get(size2);
                ActivityResolveInfo activityResolveInfo2 = (ActivityResolveInfo) map.get(historicalRecord.f1062zyhKqkFVOX);
                if (activityResolveInfo2 != null) {
                    activityResolveInfo2.f1057EcrQTnpuWeUz += historicalRecord.f1061ixm * f;
                    f *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    public static final class HistoricalRecord {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f1060EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final float f1061ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ComponentName f1062zyhKqkFVOX;

        public HistoricalRecord(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || HistoricalRecord.class != obj.getClass()) {
                return false;
            }
            HistoricalRecord historicalRecord = (HistoricalRecord) obj;
            ComponentName componentName = this.f1062zyhKqkFVOX;
            if (componentName == null) {
                if (historicalRecord.f1062zyhKqkFVOX != null) {
                    return false;
                }
            } else if (!componentName.equals(historicalRecord.f1062zyhKqkFVOX)) {
                return false;
            }
            return this.f1060EcrQTnpuWeUzy == historicalRecord.f1060EcrQTnpuWeUzy && Float.floatToIntBits(this.f1061ixm) == Float.floatToIntBits(historicalRecord.f1061ixm);
        }

        public int hashCode() {
            ComponentName componentName = this.f1062zyhKqkFVOX;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.f1060EcrQTnpuWeUzy;
            return ((((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.f1061ixm);
        }

        public String toString() {
            return "[; activity:" + this.f1062zyhKqkFVOX + "; time:" + this.f1060EcrQTnpuWeUzy + "; weight:" + new BigDecimal(this.f1061ixm) + "]";
        }

        public HistoricalRecord(ComponentName componentName, long j, float f) {
            this.f1062zyhKqkFVOX = componentName;
            this.f1060EcrQTnpuWeUzy = j;
            this.f1061ixm = f;
        }
    }

    public interface OnChooseActivityListener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        boolean mo978zyhKqkFVOX(ActivityChooserModel activityChooserModel, Intent intent);
    }

    public final class PersistHistoryAsyncTask extends AsyncTask<Object, Void, Void> {
        public PersistHistoryAsyncTask() {
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0076 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Void doInBackground(Object... objArr) {
            List list = (List) objArr[0];
            String str = (String) objArr[1];
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = ActivityChooserModel.this.f1046RSAaYb.openFileOutput(str, 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, "historical-records");
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        HistoricalRecord historicalRecord = (HistoricalRecord) list.remove(0);
                        xmlSerializerNewSerializer.startTag(null, "historical-record");
                        xmlSerializerNewSerializer.attribute(null, "activity", historicalRecord.f1062zyhKqkFVOX.flattenToString());
                        xmlSerializerNewSerializer.attribute(null, "time", String.valueOf(historicalRecord.f1060EcrQTnpuWeUzy));
                        xmlSerializerNewSerializer.attribute(null, "weight", String.valueOf(historicalRecord.f1061ixm));
                        xmlSerializerNewSerializer.endTag(null, "historical-record");
                    }
                    xmlSerializerNewSerializer.endTag(null, "historical-records");
                    xmlSerializerNewSerializer.endDocument();
                } catch (IOException e) {
                    Log.e(ActivityChooserModel.f1043zyhKq, "Error writing historical record file: " + ActivityChooserModel.this.f1056oBRSAaY, e);
                } catch (IllegalStateException e2) {
                    Log.e(ActivityChooserModel.f1043zyhKq, "Error writing historical record file: " + ActivityChooserModel.this.f1056oBRSAaY, e2);
                } catch (IllegalArgumentException e3) {
                    Log.e(ActivityChooserModel.f1043zyhKq, "Error writing historical record file: " + ActivityChooserModel.this.f1056oBRSAaY, e3);
                } finally {
                    ActivityChooserModel.this.f1048lCixm = true;
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                }
                return null;
            } catch (FileNotFoundException e4) {
                Log.e(ActivityChooserModel.f1043zyhKq, "Error writing historical record file: " + str, e4);
                return null;
            }
        }
    }

    public ActivityChooserModel(Context context, String str) {
        this.f1046RSAaYb = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(".xml")) {
            this.f1056oBRSAaY = str;
            return;
        }
        this.f1056oBRSAaY = str + ".xml";
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ActivityChooserModel m960RSAaYb(Context context, String str) {
        ActivityChooserModel activityChooserModel;
        synchronized (f1042RSAaYbLdHgwGP) {
            try {
                Map map = f1041EcrQTnpuWeU;
                activityChooserModel = (ActivityChooserModel) map.get(str);
                if (activityChooserModel == null) {
                    activityChooserModel = new ActivityChooserModel(context, str);
                    map.put(str, activityChooserModel);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return activityChooserModel;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Intent m961EcrQTnpuWeUzy(int i) {
        synchronized (this.f1052zyhKqkFVOX) {
            try {
                if (this.f1054jtfZsNJMlC == null) {
                    return null;
                }
                m968ixm();
                ActivityInfo activityInfo = ((ActivityResolveInfo) this.f1044EcrQTnpuWeUzy.get(i)).f1058hKqkFVOX.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.f1054jtfZsNJMlC);
                intent.setComponent(componentName);
                if (this.f1049qkFVOXoB != null) {
                    if (this.f1049qkFVOXoB.mo978zyhKqkFVOX(this, new Intent(intent))) {
                        return null;
                    }
                }
                m970zyhKqkFVOX(new HistoricalRecord(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m962DjtfZs() {
        int size = this.f1050ixm.size() - this.f1051puWeUzyhK;
        if (size <= 0) {
            return;
        }
        this.f1053YbLdHgwGPDjtfZsN = true;
        for (int i = 0; i < size; i++) {
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m963fZsNJMl() {
        if (!this.f1045DjtfZs || this.f1054jtfZsNJMlC == null) {
            return false;
        }
        this.f1045DjtfZs = false;
        this.f1044EcrQTnpuWeUzy.clear();
        List<ResolveInfo> listQueryIntentActivities = this.f1046RSAaYb.getPackageManager().queryIntentActivities(this.f1054jtfZsNJMlC, 0);
        int size = listQueryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.f1044EcrQTnpuWeUzy.add(new ActivityResolveInfo(listQueryIntentActivities.get(i)));
        }
        return true;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m964EcrQTnpuWeU() {
        if (this.f1055qkFVOXoBRSAaY == null || this.f1054jtfZsNJMlC == null || this.f1044EcrQTnpuWeUzy.isEmpty() || this.f1050ixm.isEmpty()) {
            return false;
        }
        this.f1055qkFVOXoBRSAaY.mo977zyhKqkFVOX(this.f1054jtfZsNJMlC, this.f1044EcrQTnpuWeUzy, Collections.unmodifiableList(this.f1050ixm));
        return true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int m965lCixm() {
        int size;
        synchronized (this.f1052zyhKqkFVOX) {
            m968ixm();
            size = this.f1050ixm.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m966RSAaYbLdHgwGP(int i) {
        synchronized (this.f1052zyhKqkFVOX) {
            try {
                m968ixm();
                ActivityResolveInfo activityResolveInfo = (ActivityResolveInfo) this.f1044EcrQTnpuWeUzy.get(i);
                ActivityResolveInfo activityResolveInfo2 = (ActivityResolveInfo) this.f1044EcrQTnpuWeUzy.get(0);
                float f = activityResolveInfo2 != null ? (activityResolveInfo2.f1057EcrQTnpuWeUz - activityResolveInfo.f1057EcrQTnpuWeUz) + 5.0f : 1.0f;
                ActivityInfo activityInfo = activityResolveInfo.f1058hKqkFVOX.activityInfo;
                m970zyhKqkFVOX(new HistoricalRecord(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m967qkFVOXoB() throws IOException {
        if (!this.f1048lCixm || !this.f1053YbLdHgwGPDjtfZsN || TextUtils.isEmpty(this.f1056oBRSAaY)) {
            return false;
        }
        this.f1048lCixm = false;
        this.f1047fZsNJMl = true;
        m972zyhKq();
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m968ixm() {
        boolean zM963fZsNJMl = m963fZsNJMl() | m967qkFVOXoB();
        m962DjtfZs();
        if (zM963fZsNJMl) {
            m964EcrQTnpuWeU();
            notifyChanged();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ResolveInfo m969puWeUzyhK() {
        synchronized (this.f1052zyhKqkFVOX) {
            try {
                m968ixm();
                if (this.f1044EcrQTnpuWeUzy.isEmpty()) {
                    return null;
                }
                return ((ActivityResolveInfo) this.f1044EcrQTnpuWeUzy.get(0)).f1058hKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m970zyhKqkFVOX(HistoricalRecord historicalRecord) {
        boolean zAdd = this.f1050ixm.add(historicalRecord);
        if (zAdd) {
            this.f1053YbLdHgwGPDjtfZsN = true;
            m962DjtfZs();
            m971YbLdHgwGPDjtfZsN();
            m964EcrQTnpuWeU();
            notifyChanged();
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m971YbLdHgwGPDjtfZsN() {
        if (!this.f1047fZsNJMl) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.f1053YbLdHgwGPDjtfZsN) {
            this.f1053YbLdHgwGPDjtfZsN = false;
            if (TextUtils.isEmpty(this.f1056oBRSAaY)) {
                return;
            }
            new PersistHistoryAsyncTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f1050ixm), this.f1056oBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int m973jtfZsNJMlC() {
        int size;
        synchronized (this.f1052zyhKqkFVOX) {
            m968ixm();
            size = this.f1044EcrQTnpuWeUzy.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m974qkFVOXoBRSAaY(ResolveInfo resolveInfo) {
        synchronized (this.f1052zyhKqkFVOX) {
            try {
                m968ixm();
                List list = this.f1044EcrQTnpuWeUzy;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((ActivityResolveInfo) list.get(i)).f1058hKqkFVOX == resolveInfo) {
                        return i;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ResolveInfo m975oBRSAaY(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.f1052zyhKqkFVOX) {
            m968ixm();
            resolveInfo = ((ActivityResolveInfo) this.f1044EcrQTnpuWeUzy.get(i)).f1058hKqkFVOX;
        }
        return resolveInfo;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m972zyhKq() throws IOException {
        try {
            FileInputStream fileInputStreamOpenFileInput = this.f1046RSAaYb.openFileInput(this.f1056oBRSAaY);
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                    for (int next = 0; next != 1 && next != 2; next = xmlPullParserNewPullParser.next()) {
                    }
                    if (!"historical-records".equals(xmlPullParserNewPullParser.getName())) {
                        throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                    }
                    List list = this.f1050ixm;
                    list.clear();
                    while (true) {
                        int next2 = xmlPullParserNewPullParser.next();
                        if (next2 == 1) {
                            if (fileInputStreamOpenFileInput != null) {
                                fileInputStreamOpenFileInput.close();
                                return;
                            }
                            return;
                        } else if (next2 != 3 && next2 != 4) {
                            if (!heJnkK.xacGFbztTzs.equals(xmlPullParserNewPullParser.getName())) {
                                throw new XmlPullParserException("Share records file not well-formed.");
                            }
                            list.add(new HistoricalRecord(xmlPullParserNewPullParser.getAttributeValue(null, "activity"), Long.parseLong(xmlPullParserNewPullParser.getAttributeValue(null, "time")), Float.parseFloat(xmlPullParserNewPullParser.getAttributeValue(null, "weight"))));
                        }
                    }
                } catch (IOException e) {
                    Log.e(f1043zyhKq, "Error reading historical recrod file: " + this.f1056oBRSAaY, e);
                    if (fileInputStreamOpenFileInput == null) {
                        return;
                    }
                    fileInputStreamOpenFileInput.close();
                } catch (XmlPullParserException e2) {
                    Log.e(f1043zyhKq, "Error reading historical recrod file: " + this.f1056oBRSAaY, e2);
                    if (fileInputStreamOpenFileInput == null) {
                        return;
                    }
                    fileInputStreamOpenFileInput.close();
                }
            } catch (Throwable th) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException | IOException unused2) {
        }
    }
}
