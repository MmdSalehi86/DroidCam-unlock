package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SystemIdInfoDao_Impl implements SystemIdInfoDao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final EntityInsertionAdapter f15968EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SharedSQLiteStatement f15969ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RoomDatabase f15970zyhKqkFVOX;

    public SystemIdInfoDao_Impl(RoomDatabase roomDatabase) {
        this.f15970zyhKqkFVOX = roomDatabase;
        this.f15968EcrQTnpuWeUzy = new EntityInsertionAdapter<SystemIdInfo>(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void mo14768qkFVOXoBRSAaY(SupportSQLiteStatement supportSQLiteStatement, SystemIdInfo systemIdInfo) {
                String str = systemIdInfo.f15967zyhKqkFVOX;
                if (str == null) {
                    supportSQLiteStatement.mo14863zyhKq(1);
                } else {
                    supportSQLiteStatement.mo14868zyhKqkFVOX(1, str);
                }
                supportSQLiteStatement.mo14867LdHgwGPDjtfZsNJM(2, systemIdInfo.f15966EcrQTnpuWeUzy);
            }
        };
        this.f15969ixm = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.SystemIdInfoDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            }
        };
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo15965EcrQTnpuWeUzy(SystemIdInfo systemIdInfo) {
        this.f15970zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        this.f15970zyhKqkFVOX.m14814ixm();
        try {
            this.f15968EcrQTnpuWeUzy.m14767puWeUzyhK(systemIdInfo);
            this.f15970zyhKqkFVOX.m14813ixm();
        } finally {
            this.f15970zyhKqkFVOX.m14820qkFVOXoBRSAaY();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo15966RSAaYb(String str) {
        this.f15970zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f15969ixm.m14879zyhKqkFVOX();
        if (str == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(1);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14868zyhKqkFVOX(1, str);
        }
        this.f15970zyhKqkFVOX.m14814ixm();
        try {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f15970zyhKqkFVOX.m14813ixm();
        } finally {
            this.f15970zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f15969ixm.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public SystemIdInfo mo15967ixm(String str) {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            roomSQLiteQueryM14859RSAaYb.mo14863zyhKq(1);
        } else {
            roomSQLiteQueryM14859RSAaYb.mo14868zyhKqkFVOX(1, str);
        }
        this.f15970zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f15970zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
        try {
            return cursorM14890EcrQTnpuWeUzy.moveToFirst() ? new SystemIdInfo(cursorM14890EcrQTnpuWeUzy.getString(CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "work_spec_id")), cursorM14890EcrQTnpuWeUzy.getInt(CursorUtil.m14888ixm(cursorM14890EcrQTnpuWeUzy, "system_id"))) : null;
        } finally {
            cursorM14890EcrQTnpuWeUzy.close();
            roomSQLiteQueryM14859RSAaYb.m14862fZsNJMl();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public List mo15968zyhKqkFVOX() {
        RoomSQLiteQuery roomSQLiteQueryM14859RSAaYb = RoomSQLiteQuery.m14859RSAaYb("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f15970zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        Cursor cursorM14890EcrQTnpuWeUzy = DBUtil.m14890EcrQTnpuWeUzy(this.f15970zyhKqkFVOX, roomSQLiteQueryM14859RSAaYb, false, null);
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
}
