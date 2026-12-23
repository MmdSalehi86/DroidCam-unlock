package androidx.work.impl.model;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.Data;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RoomDatabase f15963zyhKqkFVOX;

    /* JADX INFO: renamed from: androidx.work.impl.model.RawWorkInfoDao_Impl$1, reason: invalid class name */
    class AnonymousClass1 implements Callable<List<WorkSpec.WorkInfoPojo>> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ RawWorkInfoDao_Impl f15964EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ SupportSQLiteQuery f15965zyhKqkFVOX;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List call() {
            Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f15964EcrQTnpuWeUzy.f15963zyhKqkFVOX, this.f15965zyhKqkFVOX, true, null);
            try {
                int iM14887EcrQTnpuWeUzy = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "id");
                int iM14887EcrQTnpuWeUzy2 = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "state");
                int iM14887EcrQTnpuWeUzy3 = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "output");
                int iM14887EcrQTnpuWeUzy4 = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = new ArrayMap();
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy)) {
                        String string = cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy);
                        if (((ArrayList) arrayMap.get(string)) == null) {
                            arrayMap.put(string, new ArrayList());
                        }
                    }
                    if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy)) {
                        String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy);
                        if (((ArrayList) arrayMap2.get(string2)) == null) {
                            arrayMap2.put(string2, new ArrayList());
                        }
                    }
                }
                cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
                this.f15964EcrQTnpuWeUzy.m15963ixm(arrayMap);
                this.f15964EcrQTnpuWeUzy.m15962EcrQTnpuWeUzy(arrayMap2);
                ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
                while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                    ArrayList arrayList2 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy) ? (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy)) : null;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    if (iM14887EcrQTnpuWeUzy != -1) {
                        workInfoPojo.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy);
                    }
                    if (iM14887EcrQTnpuWeUzy2 != -1) {
                        workInfoPojo.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14887EcrQTnpuWeUzy2));
                    }
                    if (iM14887EcrQTnpuWeUzy3 != -1) {
                        workInfoPojo.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14887EcrQTnpuWeUzy3));
                    }
                    if (iM14887EcrQTnpuWeUzy4 != -1) {
                        workInfoPojo.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14887EcrQTnpuWeUzy4);
                    }
                    workInfoPojo.f16014oBRSAaY = arrayList2;
                    workInfoPojo.f16013jtfZsNJMlC = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                return arrayList;
            } finally {
                cursorM14890EcrQTnpuWeUzy.close();
            }
        }
    }

    public RawWorkInfoDao_Impl(RoomDatabase roomDatabase) {
        this.f15963zyhKqkFVOX = roomDatabase;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m15962EcrQTnpuWeUzy(ArrayMap arrayMap) {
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
                    m15962EcrQTnpuWeUzy(arrayMap2);
                    arrayMap2 = new ArrayMap(999);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                m15962EcrQTnpuWeUzy(arrayMap2);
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
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f15963zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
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

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m15963ixm(ArrayMap arrayMap) {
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
                    m15963ixm(arrayMap2);
                    arrayMap2 = new ArrayMap(999);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                m15963ixm(arrayMap2);
                return;
            }
            return;
        }
        StringBuilder sbM14894EcrQTnpuWeUzy = StringUtil.m14894EcrQTnpuWeUzy();
        sbM14894EcrQTnpuWeUzy.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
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
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f15963zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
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

    @Override // androidx.work.impl.model.RawWorkInfoDao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public List mo15958zyhKqkFVOX(SupportSQLiteQuery supportSQLiteQuery) {
        this.f15963zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f15963zyhKqkFVOX, supportSQLiteQuery, true, null);
        try {
            int iM14887EcrQTnpuWeUzy = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "id");
            int iM14887EcrQTnpuWeUzy2 = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "state");
            int iM14887EcrQTnpuWeUzy3 = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "output");
            int iM14887EcrQTnpuWeUzy4 = CursorUtil.m14887EcrQTnpuWeUzy(cursorM14890EcrQTnpuWeUzy, "run_attempt_count");
            ArrayMap arrayMap = new ArrayMap();
            ArrayMap arrayMap2 = new ArrayMap();
            while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy)) {
                    String string = cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy);
                    if (((ArrayList) arrayMap.get(string)) == null) {
                        arrayMap.put(string, new ArrayList());
                    }
                }
                if (!cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy)) {
                    String string2 = cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy);
                    if (((ArrayList) arrayMap2.get(string2)) == null) {
                        arrayMap2.put(string2, new ArrayList());
                    }
                }
            }
            cursorM14890EcrQTnpuWeUzy.moveToPosition(-1);
            m15963ixm(arrayMap);
            m15962EcrQTnpuWeUzy(arrayMap2);
            ArrayList arrayList = new ArrayList(cursorM14890EcrQTnpuWeUzy.getCount());
            while (cursorM14890EcrQTnpuWeUzy.moveToNext()) {
                ArrayList arrayList2 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy) ? (ArrayList) arrayMap.get(cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                ArrayList arrayList3 = !cursorM14890EcrQTnpuWeUzy.isNull(iM14887EcrQTnpuWeUzy) ? (ArrayList) arrayMap2.get(cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy)) : null;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                }
                WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                if (iM14887EcrQTnpuWeUzy != -1) {
                    workInfoPojo.f16012zyhKqkFVOX = cursorM14890EcrQTnpuWeUzy.getString(iM14887EcrQTnpuWeUzy);
                }
                if (iM14887EcrQTnpuWeUzy2 != -1) {
                    workInfoPojo.f16009EcrQTnpuWeUzy = WorkTypeConverters.m16032qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getInt(iM14887EcrQTnpuWeUzy2));
                }
                if (iM14887EcrQTnpuWeUzy3 != -1) {
                    workInfoPojo.f16011ixm = Data.m15650qkFVOXoBRSAaY(cursorM14890EcrQTnpuWeUzy.getBlob(iM14887EcrQTnpuWeUzy3));
                }
                if (iM14887EcrQTnpuWeUzy4 != -1) {
                    workInfoPojo.f16010RSAaYb = cursorM14890EcrQTnpuWeUzy.getInt(iM14887EcrQTnpuWeUzy4);
                }
                workInfoPojo.f16014oBRSAaY = arrayList2;
                workInfoPojo.f16013jtfZsNJMlC = arrayList3;
                arrayList.add(workInfoPojo);
            }
            return arrayList;
        } finally {
            cursorM14890EcrQTnpuWeUzy.close();
        }
    }
}
