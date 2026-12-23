package androidx.work.impl.model;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.WorkInfo;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class WorkSpecDao_Impl implements WorkSpecDao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final EntityInsertionAdapter f16015EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final SharedSQLiteStatement f16016RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final SharedSQLiteStatement f16017fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final SharedSQLiteStatement f16018lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SharedSQLiteStatement f16019ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final SharedSQLiteStatement f16020puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RoomDatabase f16021zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final SharedSQLiteStatement f16022jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final SharedSQLiteStatement f16023qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final SharedSQLiteStatement f16024oBRSAaY;

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$10, reason: invalid class name */
    class AnonymousClass10 implements Callable<List<String>> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ WorkSpecDao_Impl f16026EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ RoomSQLiteQuery f16027zyhKqkFVOX;

        public void finalize() {
            this.f16027zyhKqkFVOX.m14862fZsNJMl();
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List call() {
            this.f16026EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14814ixm();
            try {
                Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16026EcrQTnpuWeUzy.f16021zyhKqkFVOX, this.f16027zyhKqkFVOX, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                    while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                        arrayList.add(cursorM14890EcrQTnpuWeUzy.getString(0));
                    }
                    this.f16026EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14813ixm();
                    cursorM14890EcrQTnpuWeUzy.close();
                    this.f16026EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM14890EcrQTnpuWeUzy.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f16026EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$11, reason: invalid class name */
    class AnonymousClass11 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ WorkSpecDao_Impl f16028EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ RoomSQLiteQuery f16029zyhKqkFVOX;

        public void finalize() {
            this.f16029zyhKqkFVOX.m14862fZsNJMl();
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List call() {
            this.f16028EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14814ixm();
            try {
                Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16028EcrQTnpuWeUzy.f16021zyhKqkFVOX, this.f16029zyhKqkFVOX, true, null);
                try {
                    int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
                    int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, SqRlGGiSd.EQADplHwEhGOR);
                    int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
                    int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                    ArrayMap arrayMap = new ArrayMap();
                    ArrayMap arrayMap2 = new ArrayMap();
                    while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                        if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                            String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                            if (((ArrayList) arrayMap.get(string)) == null) {
                                arrayMap.put(string, new ArrayList());
                            }
                        }
                        if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                            String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                            if (((ArrayList) arrayMap2.get(string2)) == null) {
                                arrayMap2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
                    this.f16028EcrQTnpuWeUzy.m16014LdHgwGPDjtfZsNJM(arrayMap);
                    this.f16028EcrQTnpuWeUzy.m16013RSAaY(arrayMap2);
                    ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                    while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                        ArrayList arrayList2 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                        workInfoPojo.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        workInfoPojo.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2));
                        workInfoPojo.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm3));
                        workInfoPojo.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4);
                        workInfoPojo.f16014oBRSAaY = arrayList2;
                        workInfoPojo.f16013jtfZsNJMlC = arrayList3;
                        arrayList.add(workInfoPojo);
                    }
                    this.f16028EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14813ixm();
                    cursorM14890EcrQTnpuWeUzy.close();
                    this.f16028EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM14890EcrQTnpuWeUzy.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f16028EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$12, reason: invalid class name */
    class AnonymousClass12 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ WorkSpecDao_Impl f16030EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ RoomSQLiteQuery f16031zyhKqkFVOX;

        public void finalize() {
            this.f16031zyhKqkFVOX.m14862fZsNJMl();
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List call() {
            this.f16030EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14814ixm();
            try {
                Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16030EcrQTnpuWeUzy.f16021zyhKqkFVOX, this.f16031zyhKqkFVOX, true, null);
                try {
                    int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
                    int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
                    int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
                    int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                    ArrayMap arrayMap = new ArrayMap();
                    ArrayMap arrayMap2 = new ArrayMap();
                    while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                        if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                            String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                            if (((ArrayList) arrayMap.get(string)) == null) {
                                arrayMap.put(string, new ArrayList());
                            }
                        }
                        if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                            String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                            if (((ArrayList) arrayMap2.get(string2)) == null) {
                                arrayMap2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
                    this.f16030EcrQTnpuWeUzy.m16014LdHgwGPDjtfZsNJM(arrayMap);
                    this.f16030EcrQTnpuWeUzy.m16013RSAaY(arrayMap2);
                    ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                    while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                        ArrayList arrayList2 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                        workInfoPojo.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        workInfoPojo.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2));
                        workInfoPojo.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm3));
                        workInfoPojo.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4);
                        workInfoPojo.f16014oBRSAaY = arrayList2;
                        workInfoPojo.f16013jtfZsNJMlC = arrayList3;
                        arrayList.add(workInfoPojo);
                    }
                    this.f16030EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14813ixm();
                    cursorM14890EcrQTnpuWeUzy.close();
                    this.f16030EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM14890EcrQTnpuWeUzy.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f16030EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$13, reason: invalid class name */
    class AnonymousClass13 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ WorkSpecDao_Impl f16032EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ RoomSQLiteQuery f16033zyhKqkFVOX;

        public void finalize() {
            this.f16033zyhKqkFVOX.m14862fZsNJMl();
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List call() {
            this.f16032EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14814ixm();
            try {
                Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16032EcrQTnpuWeUzy.f16021zyhKqkFVOX, this.f16033zyhKqkFVOX, true, null);
                try {
                    int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
                    int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
                    int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
                    int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                    ArrayMap arrayMap = new ArrayMap();
                    ArrayMap arrayMap2 = new ArrayMap();
                    while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                        if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                            String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                            if (((ArrayList) arrayMap.get(string)) == null) {
                                arrayMap.put(string, new ArrayList());
                            }
                        }
                        if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                            String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                            if (((ArrayList) arrayMap2.get(string2)) == null) {
                                arrayMap2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
                    this.f16032EcrQTnpuWeUzy.m16014LdHgwGPDjtfZsNJM(arrayMap);
                    this.f16032EcrQTnpuWeUzy.m16013RSAaY(arrayMap2);
                    ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                    while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                        ArrayList arrayList2 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                        workInfoPojo.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        workInfoPojo.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2));
                        workInfoPojo.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm3));
                        workInfoPojo.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4);
                        workInfoPojo.f16014oBRSAaY = arrayList2;
                        workInfoPojo.f16013jtfZsNJMlC = arrayList3;
                        arrayList.add(workInfoPojo);
                    }
                    this.f16032EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14813ixm();
                    cursorM14890EcrQTnpuWeUzy.close();
                    this.f16032EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                    return arrayList;
                } catch (Throwable th) {
                    cursorM14890EcrQTnpuWeUzy.close();
                    throw th;
                }
            } catch (Throwable th2) {
                this.f16032EcrQTnpuWeUzy.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.model.WorkSpecDao_Impl$14, reason: invalid class name */
    class AnonymousClass14 implements Callable<Long> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ WorkSpecDao_Impl f16034EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ RoomSQLiteQuery f16035zyhKqkFVOX;

        public void finalize() {
            this.f16035zyhKqkFVOX.m14862fZsNJMl();
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Long call() {
            Long lValueOf = null;
            Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16034EcrQTnpuWeUzy.f16021zyhKqkFVOX, this.f16035zyhKqkFVOX, false, null);
            try {
                if (cursorM14890EcrQTnpuWeUzy.moveToFirst() && !cursorM14890EcrQTnpuWeUzy.isNull(0)) {
                    lValueOf = Long.valueOf(cursorM14890EcrQTnpuWeUzy.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorM14890EcrQTnpuWeUzy.close();
            }
        }
    }

    public WorkSpecDao_Impl(RoomDatabase roomDatabase) {
        this.f16021zyhKqkFVOX = roomDatabase;
        this.f16015EcrQTnpuWeUzy = new EntityInsertionAdapter<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void mo14768qkFVOXoBRSAaY(SupportSQLiteStatement supportSQLiteStatement, WorkSpec workSpec) throws Throwable {
                String str = workSpec.f15999zyhKqkFVOX;
                if (str == null) {
                    supportSQLiteStatement.mo14863zyhKq(1);
                } else {
                    supportSQLiteStatement.mo14868zyhKqkFVOX(1, str);
                }
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(2, WorkTypeConverters.m16026fZsNJMl(workSpec.f15989EcrQTnpuWeUzy));
                String str2 = workSpec.f15997ixm;
                if (str2 == null) {
                    supportSQLiteStatement.mo14863zyhKq(3);
                } else {
                    supportSQLiteStatement.mo14868zyhKqkFVOX(3, str2);
                }
                String str3 = workSpec.f15991RSAaYb;
                if (str3 == null) {
                    supportSQLiteStatement.mo14863zyhKq(4);
                } else {
                    supportSQLiteStatement.mo14868zyhKqkFVOX(4, str3);
                }
                byte[] bArrM15648YbLdHgwGPDjtfZsN = Data.m15648YbLdHgwGPDjtfZsN(workSpec.f16006oBRSAaY);
                if (bArrM15648YbLdHgwGPDjtfZsN == null) {
                    supportSQLiteStatement.mo14863zyhKq(5);
                } else {
                    supportSQLiteStatement.mo14861lCixm(5, bArrM15648YbLdHgwGPDjtfZsN);
                }
                byte[] bArrM15648YbLdHgwGPDjtfZsN2 = Data.m15648YbLdHgwGPDjtfZsN(workSpec.f16002jtfZsNJMlC);
                if (bArrM15648YbLdHgwGPDjtfZsN2 == null) {
                    supportSQLiteStatement.mo14863zyhKq(6);
                } else {
                    supportSQLiteStatement.mo14861lCixm(6, bArrM15648YbLdHgwGPDjtfZsN2);
                }
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(7, workSpec.f16003qkFVOXoBRSAaY);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(8, workSpec.f15998puWeUzyhK);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(9, workSpec.f15994lCixm);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(10, workSpec.f16000YbLdHgwGPDjtfZsN);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(11, WorkTypeConverters.m16030zyhKqkFVOX(workSpec.f15990DjtfZs));
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(12, workSpec.f15996qkFVOXoB);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(13, workSpec.f16001zyhKq);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(14, workSpec.f15995RSAaYbLdHgwGP);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(15, workSpec.f15993EcrQTnpuWeU);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(16, workSpec.f16005zyhKqkFVOX ? 1L : 0L);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(17, WorkTypeConverters.m16027lCixm(workSpec.f16004OXoBRSAaYbL));
                Constraints constraints = workSpec.f15992fZsNJMl;
                if (constraints == null) {
                    supportSQLiteStatement.mo14863zyhKq(18);
                    supportSQLiteStatement.mo14863zyhKq(19);
                    supportSQLiteStatement.mo14863zyhKq(20);
                    supportSQLiteStatement.mo14863zyhKq(21);
                    supportSQLiteStatement.mo14863zyhKq(22);
                    supportSQLiteStatement.mo14863zyhKq(23);
                    supportSQLiteStatement.mo14863zyhKq(24);
                    supportSQLiteStatement.mo14863zyhKq(25);
                    return;
                }
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(18, WorkTypeConverters.m16029puWeUzyhK(constraints.m15620EcrQTnpuWeUzy()));
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(19, constraints.m15634qkFVOXoBRSAaY() ? 1L : 0L);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(20, constraints.m15629puWeUzyhK() ? 1L : 0L);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(21, constraints.m15633jtfZsNJMlC() ? 1L : 0L);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(22, constraints.m15625lCixm() ? 1L : 0L);
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(23, constraints.m15628ixm());
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(24, constraints.m15622RSAaYb());
                byte[] bArrM16028ixm = WorkTypeConverters.m16028ixm(constraints.m15630zyhKqkFVOX());
                if (bArrM16028ixm == null) {
                    supportSQLiteStatement.mo14863zyhKq(25);
                } else {
                    supportSQLiteStatement.mo14861lCixm(25, bArrM16028ixm);
                }
            }
        };
        this.f16019ixm = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "DELETE FROM workspec WHERE id=?";
            }
        };
        this.f16016RSAaYb = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "UPDATE workspec SET output=? WHERE id=?";
            }
        };
        this.f16024oBRSAaY = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "UPDATE workspec SET period_start_time=? WHERE id=?";
            }
        };
        this.f16022jtfZsNJMlC = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            }
        };
        this.f16023qkFVOXoBRSAaY = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            }
        };
        this.f16020puWeUzyhK = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            }
        };
        this.f16018lCixm = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            }
        };
        this.f16017fZsNJMl = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            }
        };
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public int mo15983EcrQTnpuWeUzy(WorkInfo.State state, String... strArr) {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        StringBuilder sbM14894EcrQTnpuWeUzy = StringUtil.m14894EcrQTnpuWeUzy();
        sbM14894EcrQTnpuWeUzy.append("UPDATE workspec SET state=");
        sbM14894EcrQTnpuWeUzy.append("?");
        sbM14894EcrQTnpuWeUzy.append(" WHERE id IN (");
        StringUtil.m14895zyhKqkFVOX(sbM14894EcrQTnpuWeUzy, strArr.length);
        sbM14894EcrQTnpuWeUzy.append(")");
        SupportSQLiteStatement supportSQLiteStatementM14807RSAaYb = this.f16021zyhKqkFVOX.m14807RSAaYb(sbM14894EcrQTnpuWeUzy.toString());
        supportSQLiteStatementM14807RSAaYb.mo14867LdHgwGPDjtfZsNJM(1, WorkTypeConverters.m16026fZsNJMl(state));
        int i = 2;
        for (String str : strArr) {
            if (str == null) {
                supportSQLiteStatementM14807RSAaYb.mo14863zyhKq(i);
            } else {
                supportSQLiteStatementM14807RSAaYb.mo14868zyhKqkFVOX(i, str);
            }
            i++;
        }
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            int iMo14945DjtfZsNJMl = supportSQLiteStatementM14807RSAaYb.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
            return iMo14945DjtfZsNJMl;
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public List mo15984DjtfZs() {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)", 0);
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
            while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                arrayList.add(cursorM14890EcrQTnpuWeUzy.getString(0));
            }
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            return arrayList;
        } catch (Throwable th) {
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo15985RSAaYb(String str, long j) {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f16020puWeUzyhK.m14879zyhKqkFVOX();
        supportSQLiteStatementM14879zyhKqkFVOX.mo14867LdHgwGPDjtfZsNJM(1, j);
        if (str == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(2);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14868zyhKqkFVOX(2, str);
        }
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            int iMo14945DjtfZsNJMl = supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
            return iMo14945DjtfZsNJMl;
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f16020puWeUzyhK.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo15986fZsNJMl(String str, Data data) throws Throwable {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f16016RSAaYb.m14879zyhKqkFVOX();
        byte[] bArrM15648YbLdHgwGPDjtfZsN = Data.m15648YbLdHgwGPDjtfZsN(data);
        if (bArrM15648YbLdHgwGPDjtfZsN == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(1);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14861lCixm(1, bArrM15648YbLdHgwGPDjtfZsN);
        }
        if (str == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(2);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14868zyhKqkFVOX(2, str);
        }
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f16016RSAaYb.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public WorkInfo.State mo15987EcrQTnpuWeU(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            return cursorM14890EcrQTnpuWeUzy.moveToFirst() ? WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(0)) : null;
        } finally {
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public List mo15988lCixm() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "required_network_type");
            int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_charging");
            int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_device_idle");
            int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_battery_not_low");
            int iM14888ixm5 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_storage_not_low");
            int iM14888ixm6 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_content_update_delay");
            int iM14888ixm7 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_max_content_delay");
            int iM14888ixm8 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "content_uri_triggers");
            int iM14888ixm9 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
            int iM14888ixm10 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
            int iM14888ixm11 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "worker_class_name");
            int iM14888ixm12 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input_merger_class_name");
            int iM14888ixm13 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input");
            int iM14888ixm14 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
            try {
                int iM14888ixm15 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "initial_delay");
                int iM14888ixm16 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "interval_duration");
                int iM14888ixm17 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "flex_duration");
                int iM14888ixm18 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                int iM14888ixm19 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_policy");
                int iM14888ixm20 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_delay_duration");
                int iM14888ixm21 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "period_start_time");
                int iM14888ixm22 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "minimum_retention_duration");
                int iM14888ixm23 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "schedule_requested_at");
                int iM14888ixm24 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_in_foreground");
                int iM14888ixm25 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "out_of_quota_policy");
                int i = iM14888ixm14;
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm9);
                    int i2 = iM14888ixm9;
                    String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm11);
                    int i3 = iM14888ixm11;
                    Constraints constraints = new Constraints();
                    int i4 = iM14888ixm;
                    constraints.m15631YbLdHgwGPDjtfZsN(WorkTypeConverters.m16033oBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm)));
                    constraints.m15627qkFVOXoB(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2) != 0);
                    constraints.m15632zyhKq(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm3) != 0);
                    constraints.m15621DjtfZs(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4) != 0);
                    constraints.m15626RSAaYbLdHgwGP(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm5) != 0);
                    int i5 = iM14888ixm2;
                    int i6 = iM14888ixm3;
                    constraints.m15624EcrQTnpuWeU(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm6));
                    constraints.m15635zyhKqkFVOX(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm7));
                    constraints.m15623fZsNJMl(WorkTypeConverters.m16024EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.f15989EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm10));
                    workSpec.f15991RSAaYb = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm12);
                    workSpec.f16006oBRSAaY = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm13));
                    int i7 = i;
                    workSpec.f16002jtfZsNJMlC = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(i7));
                    i = i7;
                    int i8 = iM14888ixm15;
                    workSpec.f16003qkFVOXoBRSAaY = cursorM14890EcrQTnpuWeUzy.getLong(i8);
                    int i9 = iM14888ixm13;
                    int i10 = iM14888ixm16;
                    workSpec.f15998puWeUzyhK = cursorM14890EcrQTnpuWeUzy.getLong(i10);
                    int i11 = iM14888ixm4;
                    int i12 = iM14888ixm17;
                    workSpec.f15994lCixm = cursorM14890EcrQTnpuWeUzy.getLong(i12);
                    int i13 = iM14888ixm18;
                    workSpec.f16000YbLdHgwGPDjtfZsN = cursorM14890EcrQTnpuWeUzy.getInt(i13);
                    int i14 = iM14888ixm19;
                    workSpec.f15990DjtfZs = WorkTypeConverters.m16025RSAaYb(cursorM14890EcrQTnpuWeUzy.getInt(i14));
                    iM14888ixm17 = i12;
                    int i15 = iM14888ixm20;
                    workSpec.f15996qkFVOXoB = cursorM14890EcrQTnpuWeUzy.getLong(i15);
                    int i16 = iM14888ixm21;
                    workSpec.f16001zyhKq = cursorM14890EcrQTnpuWeUzy.getLong(i16);
                    iM14888ixm21 = i16;
                    int i17 = iM14888ixm22;
                    workSpec.f15995RSAaYbLdHgwGP = cursorM14890EcrQTnpuWeUzy.getLong(i17);
                    int i18 = iM14888ixm23;
                    workSpec.f15993EcrQTnpuWeU = cursorM14890EcrQTnpuWeUzy.getLong(i18);
                    int i19 = iM14888ixm24;
                    workSpec.f16005zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getInt(i19) != 0;
                    int i20 = iM14888ixm25;
                    workSpec.f16004OXoBRSAaYbL = WorkTypeConverters.m16031jtfZsNJMlC(cursorM14890EcrQTnpuWeUzy.getInt(i20));
                    workSpec.f15992fZsNJMl = constraints;
                    arrayList.add(workSpec);
                    iM14888ixm20 = i15;
                    iM14888ixm4 = i11;
                    iM14888ixm19 = i14;
                    iM14888ixm25 = i20;
                    iM14888ixm2 = i5;
                    iM14888ixm13 = i9;
                    iM14888ixm15 = i8;
                    iM14888ixm16 = i10;
                    iM14888ixm18 = i13;
                    iM14888ixm23 = i18;
                    iM14888ixm9 = i2;
                    iM14888ixm11 = i3;
                    iM14888ixm = i4;
                    iM14888ixm24 = i19;
                    iM14888ixm22 = i17;
                    iM14888ixm3 = i6;
                }
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public int mo15989VOXoBRSAa() {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f16018lCixm.m14879zyhKqkFVOX();
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            int iMo14945DjtfZsNJMl = supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
            return iMo14945DjtfZsNJMl;
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f16018lCixm.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m16013RSAaY(ArrayMap arrayMap) {
        ArrayList arrayList;
        Set<String> setKeySet = arrayMap.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (arrayMap.getSize() > 999) {
            ArrayMap arrayMap2 = new ArrayMap(999);
            int size = arrayMap.getSize();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                arrayMap2.put((String) arrayMap.m2209jtfZsNJMlC(i), (ArrayList) arrayMap.m2204fZsNJMl(i));
                i++;
                i2++;
                if (i2 == 999) {
                    m16013RSAaY(arrayMap2);
                    arrayMap2 = new ArrayMap(999);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                m16013RSAaY(arrayMap2);
                return;
            }
            return;
        }
        StringBuilder sbM14894EcrQTnpuWeUzy = StringUtil.m14894EcrQTnpuWeUzy();
        sbM14894EcrQTnpuWeUzy.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        StringUtil.m14895zyhKqkFVOX(sbM14894EcrQTnpuWeUzy, size2);
        sbM14894EcrQTnpuWeUzy.append(")");
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb(sbM14894EcrQTnpuWeUzy.toString(), size2);
        int i3 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(i3);
            } else {
                roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(i3, str);
            }
            i3++;
        }
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            int iM14887EcrQTnpuWeUzy = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "work_spec_id");
            if (iM14887EcrQTnpuWeUzy == -1) {
                cursorM14890EcrQTnpuWeUzy.close();
                return;
            }
            while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy) && (arrayList = (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy))) != null) {
                    arrayList.add(Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(0)));
                }
            }
            cursorM14890EcrQTnpuWeUzy.close();
        } catch (Throwable th) {
            cursorM14890EcrQTnpuWeUzy.close();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public List mo15990lCixm(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
            while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                arrayList.add(Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(0)));
            }
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            return arrayList;
        } catch (Throwable th) {
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public void mo15991sNJMlCixm(String str, long j) {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f16024oBRSAaY.m14879zyhKqkFVOX();
        supportSQLiteStatementM14879zyhKqkFVOX.mo14867LdHgwGPDjtfZsNJM(1, j);
        if (str == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(2);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14868zyhKqkFVOX(2, str);
        }
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f16024oBRSAaY.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public List mo15992DjtfZsNJMl(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, true, null);
            try {
                int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
                int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
                int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
                int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = new ArrayMap();
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                        String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        if (((ArrayList) arrayMap.get(string)) == null) {
                            arrayMap.put(string, new ArrayList());
                        }
                    }
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                        String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        if (((ArrayList) arrayMap2.get(string2)) == null) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                    }
                }
                cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
                m16014LdHgwGPDjtfZsNJM(arrayMap);
                m16013RSAaY(arrayMap2);
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    ArrayList arrayList2 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                    workInfoPojo.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2));
                    workInfoPojo.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm3));
                    workInfoPojo.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4);
                    workInfoPojo.f16014oBRSAaY = arrayList2;
                    workInfoPojo.f16013jtfZsNJMlC = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.f16021zyhKqkFVOX.m14813ixm();
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
                this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                return arrayList;
            } catch (Throwable th) {
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo15994qkFVOXoB() {
        boolean z = false;
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            if (cursorM14890EcrQTnpuWeUzy.moveToFirst() && cursorM14890EcrQTnpuWeUzy.getInt(0) != 0) {
                z = true;
            }
            return z;
        } finally {
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public List mo15995ixm(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
            while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                arrayList.add(cursorM14890EcrQTnpuWeUzy.getString(0));
            }
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            return arrayList;
        } catch (Throwable th) {
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo15996ixm() {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f16017fZsNJMl.m14879zyhKqkFVOX();
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f16017fZsNJMl.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public List mo15997EcrQTnpuWeUz(int i) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        roomSQLiteQueryM14859RSAaYb.mo14867LdHgwGPDjtfZsNJM(1, i);
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "required_network_type");
            int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_charging");
            int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_device_idle");
            int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_battery_not_low");
            int iM14888ixm5 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_storage_not_low");
            int iM14888ixm6 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_content_update_delay");
            int iM14888ixm7 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_max_content_delay");
            int iM14888ixm8 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "content_uri_triggers");
            int iM14888ixm9 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
            int iM14888ixm10 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
            int iM14888ixm11 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "worker_class_name");
            int iM14888ixm12 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input_merger_class_name");
            int iM14888ixm13 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input");
            int iM14888ixm14 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
            try {
                int iM14888ixm15 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "initial_delay");
                int iM14888ixm16 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "interval_duration");
                int iM14888ixm17 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "flex_duration");
                int iM14888ixm18 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                int iM14888ixm19 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_policy");
                int iM14888ixm20 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_delay_duration");
                int iM14888ixm21 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "period_start_time");
                int iM14888ixm22 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "minimum_retention_duration");
                int iM14888ixm23 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "schedule_requested_at");
                int iM14888ixm24 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_in_foreground");
                int iM14888ixm25 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "out_of_quota_policy");
                int i2 = iM14888ixm14;
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm9);
                    int i3 = iM14888ixm9;
                    String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm11);
                    int i4 = iM14888ixm11;
                    Constraints constraints = new Constraints();
                    int i5 = iM14888ixm;
                    constraints.m15631YbLdHgwGPDjtfZsN(WorkTypeConverters.m16033oBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm)));
                    constraints.m15627qkFVOXoB(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2) != 0);
                    constraints.m15632zyhKq(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm3) != 0);
                    constraints.m15621DjtfZs(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4) != 0);
                    constraints.m15626RSAaYbLdHgwGP(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm5) != 0);
                    int i6 = iM14888ixm2;
                    int i7 = iM14888ixm3;
                    constraints.m15624EcrQTnpuWeU(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm6));
                    constraints.m15635zyhKqkFVOX(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm7));
                    constraints.m15623fZsNJMl(WorkTypeConverters.m16024EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.f15989EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm10));
                    workSpec.f15991RSAaYb = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm12);
                    workSpec.f16006oBRSAaY = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm13));
                    int i8 = i2;
                    workSpec.f16002jtfZsNJMlC = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(i8));
                    i2 = i8;
                    int i9 = iM14888ixm15;
                    workSpec.f16003qkFVOXoBRSAaY = cursorM14890EcrQTnpuWeUzy.getLong(i9);
                    int i10 = iM14888ixm12;
                    int i11 = iM14888ixm16;
                    workSpec.f15998puWeUzyhK = cursorM14890EcrQTnpuWeUzy.getLong(i11);
                    int i12 = iM14888ixm4;
                    int i13 = iM14888ixm17;
                    workSpec.f15994lCixm = cursorM14890EcrQTnpuWeUzy.getLong(i13);
                    int i14 = iM14888ixm18;
                    workSpec.f16000YbLdHgwGPDjtfZsN = cursorM14890EcrQTnpuWeUzy.getInt(i14);
                    int i15 = iM14888ixm19;
                    workSpec.f15990DjtfZs = WorkTypeConverters.m16025RSAaYb(cursorM14890EcrQTnpuWeUzy.getInt(i15));
                    iM14888ixm17 = i13;
                    int i16 = iM14888ixm20;
                    workSpec.f15996qkFVOXoB = cursorM14890EcrQTnpuWeUzy.getLong(i16);
                    int i17 = iM14888ixm21;
                    workSpec.f16001zyhKq = cursorM14890EcrQTnpuWeUzy.getLong(i17);
                    iM14888ixm21 = i17;
                    int i18 = iM14888ixm22;
                    workSpec.f15995RSAaYbLdHgwGP = cursorM14890EcrQTnpuWeUzy.getLong(i18);
                    int i19 = iM14888ixm23;
                    workSpec.f15993EcrQTnpuWeU = cursorM14890EcrQTnpuWeUzy.getLong(i19);
                    int i20 = iM14888ixm24;
                    workSpec.f16005zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getInt(i20) != 0;
                    int i21 = iM14888ixm25;
                    workSpec.f16004OXoBRSAaYbL = WorkTypeConverters.m16031jtfZsNJMlC(cursorM14890EcrQTnpuWeUzy.getInt(i21));
                    workSpec.f15992fZsNJMl = constraints;
                    arrayList.add(workSpec);
                    iM14888ixm20 = i16;
                    iM14888ixm4 = i12;
                    iM14888ixm19 = i15;
                    iM14888ixm25 = i21;
                    iM14888ixm2 = i6;
                    iM14888ixm12 = i10;
                    iM14888ixm15 = i9;
                    iM14888ixm16 = i11;
                    iM14888ixm18 = i14;
                    iM14888ixm23 = i19;
                    iM14888ixm9 = i3;
                    iM14888ixm11 = i4;
                    iM14888ixm = i5;
                    iM14888ixm24 = i20;
                    iM14888ixm22 = i18;
                    iM14888ixm3 = i7;
                }
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo15998puWeUzyhK(WorkSpec workSpec) {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            this.f16015EcrQTnpuWeUzy.m14767puWeUzyhK(workSpec);
            this.f16021zyhKqkFVOX.m14813ixm();
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15999zyhKqkFVOX(String str) {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f16019ixm.m14879zyhKqkFVOX();
        if (str == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(1);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f16019ixm.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public List mo16001zyhKq(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
            while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                arrayList.add(cursorM14890EcrQTnpuWeUzy.getString(0));
            }
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            return arrayList;
        } catch (Throwable th) {
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public List mo16002AaYbLdHgwGPDjtfZ(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, true, null);
            try {
                int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
                int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
                int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
                int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = new ArrayMap();
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                        String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        if (((ArrayList) arrayMap.get(string)) == null) {
                            arrayMap.put(string, new ArrayList());
                        }
                    }
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                        String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        if (((ArrayList) arrayMap2.get(string2)) == null) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                    }
                }
                cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
                m16014LdHgwGPDjtfZsNJM(arrayMap);
                m16013RSAaY(arrayMap2);
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    ArrayList arrayList2 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                    workInfoPojo.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2));
                    workInfoPojo.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm3));
                    workInfoPojo.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4);
                    workInfoPojo.f16014oBRSAaY = arrayList2;
                    workInfoPojo.f16013jtfZsNJMlC = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.f16021zyhKqkFVOX.m14813ixm();
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
                this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                return arrayList;
            } catch (Throwable th) {
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public List mo16003jtfZsNJMlC(long j) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        roomSQLiteQueryM14859RSAaYb.mo14867LdHgwGPDjtfZsNJM(1, j);
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "required_network_type");
            int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_charging");
            int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_device_idle");
            int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_battery_not_low");
            int iM14888ixm5 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_storage_not_low");
            int iM14888ixm6 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_content_update_delay");
            int iM14888ixm7 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_max_content_delay");
            int iM14888ixm8 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "content_uri_triggers");
            int iM14888ixm9 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
            int iM14888ixm10 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
            int iM14888ixm11 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "worker_class_name");
            int iM14888ixm12 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input_merger_class_name");
            int iM14888ixm13 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input");
            int iM14888ixm14 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
            try {
                int iM14888ixm15 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "initial_delay");
                int iM14888ixm16 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "interval_duration");
                int iM14888ixm17 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "flex_duration");
                int iM14888ixm18 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                int iM14888ixm19 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_policy");
                int iM14888ixm20 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_delay_duration");
                int iM14888ixm21 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "period_start_time");
                int iM14888ixm22 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "minimum_retention_duration");
                int iM14888ixm23 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "schedule_requested_at");
                int iM14888ixm24 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_in_foreground");
                int iM14888ixm25 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "out_of_quota_policy");
                int i = iM14888ixm14;
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm9);
                    int i2 = iM14888ixm9;
                    String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm11);
                    int i3 = iM14888ixm11;
                    Constraints constraints = new Constraints();
                    int i4 = iM14888ixm;
                    constraints.m15631YbLdHgwGPDjtfZsN(WorkTypeConverters.m16033oBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm)));
                    constraints.m15627qkFVOXoB(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2) != 0);
                    constraints.m15632zyhKq(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm3) != 0);
                    constraints.m15621DjtfZs(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4) != 0);
                    constraints.m15626RSAaYbLdHgwGP(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm5) != 0);
                    int i5 = iM14888ixm2;
                    int i6 = iM14888ixm3;
                    constraints.m15624EcrQTnpuWeU(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm6));
                    constraints.m15635zyhKqkFVOX(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm7));
                    constraints.m15623fZsNJMl(WorkTypeConverters.m16024EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.f15989EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm10));
                    workSpec.f15991RSAaYb = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm12);
                    workSpec.f16006oBRSAaY = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm13));
                    int i7 = i;
                    workSpec.f16002jtfZsNJMlC = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(i7));
                    int i8 = iM14888ixm15;
                    i = i7;
                    workSpec.f16003qkFVOXoBRSAaY = cursorM14890EcrQTnpuWeUzy.getLong(i8);
                    int i9 = iM14888ixm12;
                    int i10 = iM14888ixm16;
                    workSpec.f15998puWeUzyhK = cursorM14890EcrQTnpuWeUzy.getLong(i10);
                    int i11 = iM14888ixm4;
                    int i12 = iM14888ixm17;
                    workSpec.f15994lCixm = cursorM14890EcrQTnpuWeUzy.getLong(i12);
                    int i13 = iM14888ixm18;
                    workSpec.f16000YbLdHgwGPDjtfZsN = cursorM14890EcrQTnpuWeUzy.getInt(i13);
                    int i14 = iM14888ixm19;
                    workSpec.f15990DjtfZs = WorkTypeConverters.m16025RSAaYb(cursorM14890EcrQTnpuWeUzy.getInt(i14));
                    iM14888ixm17 = i12;
                    int i15 = iM14888ixm20;
                    workSpec.f15996qkFVOXoB = cursorM14890EcrQTnpuWeUzy.getLong(i15);
                    int i16 = iM14888ixm21;
                    workSpec.f16001zyhKq = cursorM14890EcrQTnpuWeUzy.getLong(i16);
                    iM14888ixm21 = i16;
                    int i17 = iM14888ixm22;
                    workSpec.f15995RSAaYbLdHgwGP = cursorM14890EcrQTnpuWeUzy.getLong(i17);
                    int i18 = iM14888ixm23;
                    workSpec.f15993EcrQTnpuWeU = cursorM14890EcrQTnpuWeUzy.getLong(i18);
                    int i19 = iM14888ixm24;
                    workSpec.f16005zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getInt(i19) != 0;
                    int i20 = iM14888ixm25;
                    workSpec.f16004OXoBRSAaYbL = WorkTypeConverters.m16031jtfZsNJMlC(cursorM14890EcrQTnpuWeUzy.getInt(i20));
                    workSpec.f15992fZsNJMl = constraints;
                    arrayList.add(workSpec);
                    iM14888ixm20 = i15;
                    iM14888ixm4 = i11;
                    iM14888ixm19 = i14;
                    iM14888ixm2 = i5;
                    iM14888ixm25 = i20;
                    iM14888ixm12 = i9;
                    iM14888ixm15 = i8;
                    iM14888ixm16 = i10;
                    iM14888ixm18 = i13;
                    iM14888ixm23 = i18;
                    iM14888ixm9 = i2;
                    iM14888ixm11 = i3;
                    iM14888ixm = i4;
                    iM14888ixm24 = i19;
                    iM14888ixm22 = i17;
                    iM14888ixm3 = i6;
                }
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public int mo16004xm(String str) {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f16022jtfZsNJMlC.m14879zyhKqkFVOX();
        if (str == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(1);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            int iMo14945DjtfZsNJMl = supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
            return iMo14945DjtfZsNJMl;
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f16022jtfZsNJMlC.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public int mo16006OXoBRSAaYbL(String str) {
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f16023qkFVOXoBRSAaY.m14879zyhKqkFVOX();
        if (str == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(1);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            int iMo14945DjtfZsNJMl = supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f16021zyhKqkFVOX.m14813ixm();
            return iMo14945DjtfZsNJMl;
        } finally {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f16023qkFVOXoBRSAaY.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public WorkSpec mo16007zyhKqkFVOX(String str) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        WorkSpec workSpec;
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "required_network_type");
            int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_charging");
            int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_device_idle");
            int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_battery_not_low");
            int iM14888ixm5 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_storage_not_low");
            int iM14888ixm6 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_content_update_delay");
            int iM14888ixm7 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_max_content_delay");
            int iM14888ixm8 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "content_uri_triggers");
            int iM14888ixm9 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
            int iM14888ixm10 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
            int iM14888ixm11 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "worker_class_name");
            int iM14888ixm12 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input_merger_class_name");
            int iM14888ixm13 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input");
            int iM14888ixm14 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
            try {
                int iM14888ixm15 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "initial_delay");
                int iM14888ixm16 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "interval_duration");
                int iM14888ixm17 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "flex_duration");
                int iM14888ixm18 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                int iM14888ixm19 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_policy");
                int iM14888ixm20 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_delay_duration");
                int iM14888ixm21 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "period_start_time");
                int iM14888ixm22 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "minimum_retention_duration");
                int iM14888ixm23 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "schedule_requested_at");
                int iM14888ixm24 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_in_foreground");
                int iM14888ixm25 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "out_of_quota_policy");
                if (cursorM14890EcrQTnpuWeUzy.moveToFirst()) {
                    String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm9);
                    String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm11);
                    Constraints constraints = new Constraints();
                    constraints.m15631YbLdHgwGPDjtfZsN(WorkTypeConverters.m16033oBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm)));
                    constraints.m15627qkFVOXoB(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2) != 0);
                    constraints.m15632zyhKq(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm3) != 0);
                    constraints.m15621DjtfZs(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4) != 0);
                    constraints.m15626RSAaYbLdHgwGP(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm5) != 0);
                    constraints.m15624EcrQTnpuWeU(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm6));
                    constraints.m15635zyhKqkFVOX(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm7));
                    constraints.m15623fZsNJMl(WorkTypeConverters.m16024EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm8)));
                    WorkSpec workSpec2 = new WorkSpec(string, string2);
                    workSpec2.f15989EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm10));
                    workSpec2.f15991RSAaYb = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm12);
                    workSpec2.f16006oBRSAaY = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm13));
                    workSpec2.f16002jtfZsNJMlC = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm14));
                    workSpec2.f16003qkFVOXoBRSAaY = cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm15);
                    workSpec2.f15998puWeUzyhK = cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm16);
                    workSpec2.f15994lCixm = cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm17);
                    workSpec2.f16000YbLdHgwGPDjtfZsN = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm18);
                    workSpec2.f15990DjtfZs = WorkTypeConverters.m16025RSAaYb(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm19));
                    workSpec2.f15996qkFVOXoB = cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm20);
                    workSpec2.f16001zyhKq = cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm21);
                    workSpec2.f15995RSAaYbLdHgwGP = cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm22);
                    workSpec2.f15993EcrQTnpuWeU = cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm23);
                    workSpec2.f16005zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm24) != 0;
                    workSpec2.f16004OXoBRSAaYbL = WorkTypeConverters.m16031jtfZsNJMlC(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm25));
                    workSpec2.f15992fZsNJMl = constraints;
                    workSpec = workSpec2;
                } else {
                    workSpec = null;
                }
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                return workSpec;
            } catch (Throwable th) {
                th = th;
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public List mo16008oBRSAaY(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
            int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
            ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
            while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                WorkSpec.IdAndState idAndState = new WorkSpec.IdAndState();
                idAndState.f16008zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                idAndState.f16007EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2));
                arrayList.add(idAndState);
            }
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            return arrayList;
        } catch (Throwable th) {
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public List mo16009hKqkFVOX(List list) {
        StringBuilder sbM14894EcrQTnpuWeUzy = StringUtil.m14894EcrQTnpuWeUzy();
        sbM14894EcrQTnpuWeUzy.append("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        StringUtil.m14895zyhKqkFVOX(sbM14894EcrQTnpuWeUzy, size);
        sbM14894EcrQTnpuWeUzy.append(")");
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb(sbM14894EcrQTnpuWeUzy.toString(), size);
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(i);
            } else {
                roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(i, str);
            }
            i++;
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, true, null);
            try {
                int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
                int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
                int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
                int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = new ArrayMap();
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                        String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        if (((ArrayList) arrayMap.get(string)) == null) {
                            arrayMap.put(string, new ArrayList());
                        }
                    }
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                        String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        if (((ArrayList) arrayMap2.get(string2)) == null) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                    }
                }
                cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
                m16014LdHgwGPDjtfZsNJM(arrayMap);
                m16013RSAaY(arrayMap2);
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    ArrayList arrayList2 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                    workInfoPojo.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2));
                    workInfoPojo.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm3));
                    workInfoPojo.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4);
                    workInfoPojo.f16014oBRSAaY = arrayList2;
                    workInfoPojo.f16013jtfZsNJMlC = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.f16021zyhKqkFVOX.m14813ixm();
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
                this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                return arrayList;
            } catch (Throwable th) {
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public WorkSpec.WorkInfoPojo mo15993RSAaYbLdHgwGP(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb(NucPvexsjct.GNaRFMEjOtuIav, 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        this.f16021zyhKqkFVOX.m14814ixm();
        try {
            WorkSpec.WorkInfoPojo workInfoPojo = null;
            Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, true, null);
            try {
                int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
                int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
                int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
                int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = new ArrayMap();
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                        String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        if (((ArrayList) arrayMap.get(string)) == null) {
                            arrayMap.put(string, new ArrayList());
                        }
                    }
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm)) {
                        String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                        if (((ArrayList) arrayMap2.get(string2)) == null) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                    }
                }
                cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
                m16014LdHgwGPDjtfZsNJM(arrayMap);
                m16013RSAaY(arrayMap2);
                if (cursorM14890EcrQTnpuWeUzy.moveToFirst()) {
                    ArrayList arrayList = !cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm)) : null;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    ArrayList arrayList2 = cursorM14890EcrQTnpuWeUzy.isNull(iM14888ixm) ? null : (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo2 = new WorkSpec.WorkInfoPojo();
                    workInfoPojo2.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm);
                    workInfoPojo2.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2));
                    workInfoPojo2.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm3));
                    workInfoPojo2.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4);
                    workInfoPojo2.f16014oBRSAaY = arrayList;
                    workInfoPojo2.f16013jtfZsNJMlC = arrayList2;
                    workInfoPojo = workInfoPojo2;
                }
                this.f16021zyhKqkFVOX.m14813ixm();
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
                this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
                return workInfoPojo;
            } catch (Throwable th) {
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            this.f16021zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            throw th2;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public List mo16000YbLdHgwGPDjtfZsN() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "required_network_type");
            int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_charging");
            int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_device_idle");
            int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_battery_not_low");
            int iM14888ixm5 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_storage_not_low");
            int iM14888ixm6 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, QoFXof.HtCppwTJCBjVz);
            int iM14888ixm7 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_max_content_delay");
            int iM14888ixm8 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "content_uri_triggers");
            int iM14888ixm9 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
            int iM14888ixm10 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
            int iM14888ixm11 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "worker_class_name");
            int iM14888ixm12 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input_merger_class_name");
            int iM14888ixm13 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input");
            int iM14888ixm14 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
            try {
                int iM14888ixm15 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "initial_delay");
                int iM14888ixm16 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, SpZuYIVeht.dbOuWqYor);
                int iM14888ixm17 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "flex_duration");
                int iM14888ixm18 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                int iM14888ixm19 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_policy");
                int iM14888ixm20 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_delay_duration");
                int iM14888ixm21 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "period_start_time");
                int iM14888ixm22 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "minimum_retention_duration");
                int iM14888ixm23 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "schedule_requested_at");
                int iM14888ixm24 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_in_foreground");
                int iM14888ixm25 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "out_of_quota_policy");
                int i = iM14888ixm14;
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm9);
                    int i2 = iM14888ixm9;
                    String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm11);
                    int i3 = iM14888ixm11;
                    Constraints constraints = new Constraints();
                    int i4 = iM14888ixm;
                    constraints.m15631YbLdHgwGPDjtfZsN(WorkTypeConverters.m16033oBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm)));
                    constraints.m15627qkFVOXoB(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2) != 0);
                    constraints.m15632zyhKq(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm3) != 0);
                    constraints.m15621DjtfZs(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4) != 0);
                    constraints.m15626RSAaYbLdHgwGP(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm5) != 0);
                    int i5 = iM14888ixm2;
                    int i6 = iM14888ixm3;
                    constraints.m15624EcrQTnpuWeU(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm6));
                    constraints.m15635zyhKqkFVOX(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm7));
                    constraints.m15623fZsNJMl(WorkTypeConverters.m16024EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.f15989EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm10));
                    workSpec.f15991RSAaYb = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm12);
                    workSpec.f16006oBRSAaY = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm13));
                    int i7 = i;
                    workSpec.f16002jtfZsNJMlC = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(i7));
                    i = i7;
                    int i8 = iM14888ixm15;
                    workSpec.f16003qkFVOXoBRSAaY = cursorM14890EcrQTnpuWeUzy.getLong(i8);
                    int i9 = iM14888ixm13;
                    int i10 = iM14888ixm16;
                    workSpec.f15998puWeUzyhK = cursorM14890EcrQTnpuWeUzy.getLong(i10);
                    int i11 = iM14888ixm4;
                    int i12 = iM14888ixm17;
                    workSpec.f15994lCixm = cursorM14890EcrQTnpuWeUzy.getLong(i12);
                    int i13 = iM14888ixm18;
                    workSpec.f16000YbLdHgwGPDjtfZsN = cursorM14890EcrQTnpuWeUzy.getInt(i13);
                    int i14 = iM14888ixm19;
                    workSpec.f15990DjtfZs = WorkTypeConverters.m16025RSAaYb(cursorM14890EcrQTnpuWeUzy.getInt(i14));
                    iM14888ixm17 = i12;
                    int i15 = iM14888ixm20;
                    workSpec.f15996qkFVOXoB = cursorM14890EcrQTnpuWeUzy.getLong(i15);
                    int i16 = iM14888ixm21;
                    workSpec.f16001zyhKq = cursorM14890EcrQTnpuWeUzy.getLong(i16);
                    iM14888ixm21 = i16;
                    int i17 = iM14888ixm22;
                    workSpec.f15995RSAaYbLdHgwGP = cursorM14890EcrQTnpuWeUzy.getLong(i17);
                    int i18 = iM14888ixm23;
                    workSpec.f15993EcrQTnpuWeU = cursorM14890EcrQTnpuWeUzy.getLong(i18);
                    int i19 = iM14888ixm24;
                    workSpec.f16005zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getInt(i19) != 0;
                    int i20 = iM14888ixm25;
                    workSpec.f16004OXoBRSAaYbL = WorkTypeConverters.m16031jtfZsNJMlC(cursorM14890EcrQTnpuWeUzy.getInt(i20));
                    workSpec.f15992fZsNJMl = constraints;
                    arrayList.add(workSpec);
                    iM14888ixm20 = i15;
                    iM14888ixm4 = i11;
                    iM14888ixm19 = i14;
                    iM14888ixm25 = i20;
                    iM14888ixm2 = i5;
                    iM14888ixm13 = i9;
                    iM14888ixm15 = i8;
                    iM14888ixm16 = i10;
                    iM14888ixm18 = i13;
                    iM14888ixm23 = i18;
                    iM14888ixm9 = i2;
                    iM14888ixm11 = i3;
                    iM14888ixm = i4;
                    iM14888ixm24 = i19;
                    iM14888ixm22 = i17;
                    iM14888ixm3 = i6;
                }
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
        }
    }

    @Override // androidx.work.impl.model.WorkSpecDao
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public List mo16005qkFVOXoBRSAaY(int i) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        roomSQLiteQueryM14859RSAaYb.mo14867LdHgwGPDjtfZsNJM(1, i);
        this.f16021zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            int iM14888ixm = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "required_network_type");
            int iM14888ixm2 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_charging");
            int iM14888ixm3 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_device_idle");
            int iM14888ixm4 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_battery_not_low");
            int iM14888ixm5 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "requires_storage_not_low");
            int iM14888ixm6 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_content_update_delay");
            int iM14888ixm7 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "trigger_max_content_delay");
            int iM14888ixm8 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "content_uri_triggers");
            int iM14888ixm9 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "id");
            int iM14888ixm10 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "state");
            int iM14888ixm11 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "worker_class_name");
            int iM14888ixm12 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input_merger_class_name");
            int iM14888ixm13 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "input");
            int iM14888ixm14 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "output");
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
            try {
                int iM14888ixm15 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "initial_delay");
                int iM14888ixm16 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "interval_duration");
                int iM14888ixm17 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "flex_duration");
                int iM14888ixm18 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                int iM14888ixm19 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_policy");
                int iM14888ixm20 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "backoff_delay_duration");
                int iM14888ixm21 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "period_start_time");
                int iM14888ixm22 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, wOsbJFEvz.mgzLWvbmgH);
                int iM14888ixm23 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "schedule_requested_at");
                int iM14888ixm24 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "run_in_foreground");
                int iM14888ixm25 = CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "out_of_quota_policy");
                int i2 = iM14888ixm14;
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    String string = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm9);
                    int i3 = iM14888ixm9;
                    String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm11);
                    int i4 = iM14888ixm11;
                    Constraints constraints = new Constraints();
                    int i5 = iM14888ixm;
                    constraints.m15631YbLdHgwGPDjtfZsN(WorkTypeConverters.m16033oBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm)));
                    constraints.m15627qkFVOXoB(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm2) != 0);
                    constraints.m15632zyhKq(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm3) != 0);
                    constraints.m15621DjtfZs(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm4) != 0);
                    constraints.m15626RSAaYbLdHgwGP(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm5) != 0);
                    int i6 = iM14888ixm2;
                    int i7 = iM14888ixm3;
                    constraints.m15624EcrQTnpuWeU(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm6));
                    constraints.m15635zyhKqkFVOX(cursorM14890EcrQTnpuWeUzy.getLong(iM14888ixm7));
                    constraints.m15623fZsNJMl(WorkTypeConverters.m16024EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.f15989EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14888ixm10));
                    workSpec.f15991RSAaYb = cursorM14890EcrQTnpuWeUzy.getString(iM14888ixm12);
                    workSpec.f16006oBRSAaY = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14888ixm13));
                    int i8 = i2;
                    workSpec.f16002jtfZsNJMlC = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(i8));
                    i2 = i8;
                    int i9 = iM14888ixm15;
                    workSpec.f16003qkFVOXoBRSAaY = cursorM14890EcrQTnpuWeUzy.getLong(i9);
                    int i10 = iM14888ixm12;
                    int i11 = iM14888ixm16;
                    workSpec.f15998puWeUzyhK = cursorM14890EcrQTnpuWeUzy.getLong(i11);
                    int i12 = iM14888ixm4;
                    int i13 = iM14888ixm17;
                    workSpec.f15994lCixm = cursorM14890EcrQTnpuWeUzy.getLong(i13);
                    int i14 = iM14888ixm18;
                    workSpec.f16000YbLdHgwGPDjtfZsN = cursorM14890EcrQTnpuWeUzy.getInt(i14);
                    int i15 = iM14888ixm19;
                    workSpec.f15990DjtfZs = WorkTypeConverters.m16025RSAaYb(cursorM14890EcrQTnpuWeUzy.getInt(i15));
                    iM14888ixm17 = i13;
                    int i16 = iM14888ixm20;
                    workSpec.f15996qkFVOXoB = cursorM14890EcrQTnpuWeUzy.getLong(i16);
                    int i17 = iM14888ixm21;
                    workSpec.f16001zyhKq = cursorM14890EcrQTnpuWeUzy.getLong(i17);
                    iM14888ixm21 = i17;
                    int i18 = iM14888ixm22;
                    workSpec.f15995RSAaYbLdHgwGP = cursorM14890EcrQTnpuWeUzy.getLong(i18);
                    int i19 = iM14888ixm23;
                    workSpec.f15993EcrQTnpuWeU = cursorM14890EcrQTnpuWeUzy.getLong(i19);
                    int i20 = iM14888ixm24;
                    workSpec.f16005zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getInt(i20) != 0;
                    int i21 = iM14888ixm25;
                    workSpec.f16004OXoBRSAaYbL = WorkTypeConverters.m16031jtfZsNJMlC(cursorM14890EcrQTnpuWeUzy.getInt(i21));
                    workSpec.f15992fZsNJMl = constraints;
                    arrayList.add(workSpec);
                    iM14888ixm20 = i16;
                    iM14888ixm4 = i12;
                    iM14888ixm19 = i15;
                    iM14888ixm25 = i21;
                    iM14888ixm2 = i6;
                    iM14888ixm12 = i10;
                    iM14888ixm15 = i9;
                    iM14888ixm16 = i11;
                    iM14888ixm18 = i14;
                    iM14888ixm23 = i19;
                    iM14888ixm9 = i3;
                    iM14888ixm11 = i4;
                    iM14888ixm = i5;
                    iM14888ixm24 = i20;
                    iM14888ixm22 = i18;
                    iM14888ixm3 = i7;
                }
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM14890EcrQTnpuWeUzy.close();
                roomSQLiteQuery.m14862fZsNJMl();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryM14859RSAaYb;
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m16014LdHgwGPDjtfZsNJM(ArrayMap arrayMap) {
        ArrayList arrayList;
        Set<String> setKeySet = arrayMap.keySet();
        if (!setKeySet.isEmpty()) {
            if (arrayMap.getSize() > 999) {
                ArrayMap arrayMap2 = new ArrayMap(999);
                int size = arrayMap.getSize();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    arrayMap2.put((String) arrayMap.m2209jtfZsNJMlC(i), (ArrayList) arrayMap.m2204fZsNJMl(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        m16014LdHgwGPDjtfZsNJM(arrayMap2);
                        arrayMap2 = new ArrayMap(999);
                        i2 = 0;
                    }
                }
                if (i2 > 0) {
                    m16014LdHgwGPDjtfZsNJM(arrayMap2);
                    return;
                }
                return;
            }
            StringBuilder sbM14894EcrQTnpuWeUzy = StringUtil.m14894EcrQTnpuWeUzy();
            sbM14894EcrQTnpuWeUzy.append(SqRlGGiSd.csdGkU);
            int size2 = setKeySet.size();
            StringUtil.m14895zyhKqkFVOX(sbM14894EcrQTnpuWeUzy, size2);
            sbM14894EcrQTnpuWeUzy.append(")");
            RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb(sbM14894EcrQTnpuWeUzy.toString(), size2);
            int i3 = 1;
            for (String str : setKeySet) {
                if (str == null) {
                    roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(i3);
                } else {
                    roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(i3, str);
                }
                i3++;
            }
            Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16021zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
            try {
                int iM14887EcrQTnpuWeUzy = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "work_spec_id");
                if (iM14887EcrQTnpuWeUzy == -1) {
                    cursorM14890EcrQTnpuWeUzy.close();
                    return;
                }
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy) && (arrayList = (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy))) != null) {
                        arrayList.add(cursorM14890EcrQTnpuWeUzy.getString(0));
                    }
                }
                cursorM14890EcrQTnpuWeUzy.close();
            } catch (Throwable th) {
                cursorM14890EcrQTnpuWeUzy.close();
                throw th;
            }
        }
    }
}
