package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkTagDao_Impl implements WorkTagDao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final EntityInsertionAdapter f16046EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RoomDatabase f16047zyhKqkFVOX;

    public WorkTagDao_Impl(RoomDatabase roomDatabase) {
        this.f16047zyhKqkFVOX = roomDatabase;
        this.f16046EcrQTnpuWeUzy = new EntityInsertionAdapter<WorkTag>(roomDatabase) { // from class: androidx.work.impl.model.WorkTagDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void mo14768qkFVOXoBRSAaY(SupportSQLiteStatement supportSQLiteStatement, WorkTag workTag) {
                String str = workTag.f16045zyhKqkFVOX;
                if (str == null) {
                    supportSQLiteStatement.mo14863zyhKq(1);
                } else {
                    supportSQLiteStatement.mo14868zyhKqkFVOX(1, str);
                }
                String str2 = workTag.f16044EcrQTnpuWeUzy;
                if (str2 == null) {
                    supportSQLiteStatement.mo14863zyhKq(2);
                } else {
                    supportSQLiteStatement.mo14868zyhKqkFVOX(2, str2);
                }
            }
        };
    }

    @Override // androidx.work.impl.model.WorkTagDao
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public List mo16021EcrQTnpuWeUzy(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f16047zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f16047zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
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

    @Override // androidx.work.impl.model.WorkTagDao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo16022zyhKqkFVOX(WorkTag workTag) {
        this.f16047zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        this.f16047zyhKqkFVOX.m14814ixm();
        try {
            this.f16046EcrQTnpuWeUzy.m14767puWeUzyhK(workTag);
            this.f16047zyhKqkFVOX.m14813ixm();
        } finally {
            this.f16047zyhKqkFVOX.m14820qkFVOXoBRSAaY();
        }
    }
}
