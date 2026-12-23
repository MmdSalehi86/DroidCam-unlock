package androidx.work.impl.model;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.Data;

/* JADX INFO: loaded from: classes.dex */
public final class WorkProgressDao_Impl implements WorkProgressDao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final EntityInsertionAdapter f15980EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final SharedSQLiteStatement f15981RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SharedSQLiteStatement f15982ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RoomDatabase f15983zyhKqkFVOX;

    public WorkProgressDao_Impl(RoomDatabase roomDatabase) {
        this.f15983zyhKqkFVOX = roomDatabase;
        this.f15980EcrQTnpuWeUzy = new EntityInsertionAdapter<WorkProgress>(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void mo14768qkFVOXoBRSAaY(SupportSQLiteStatement supportSQLiteStatement, WorkProgress workProgress) throws Throwable {
                String str = workProgress.f15979zyhKqkFVOX;
                if (str == null) {
                    supportSQLiteStatement.mo14863zyhKq(1);
                } else {
                    supportSQLiteStatement.mo14868zyhKqkFVOX(1, str);
                }
                byte[] bArrM15648YbLdHgwGPDjtfZsN = Data.m15648YbLdHgwGPDjtfZsN(workProgress.f15978EcrQTnpuWeUzy);
                if (bArrM15648YbLdHgwGPDjtfZsN == null) {
                    supportSQLiteStatement.mo14863zyhKq(2);
                } else {
                    supportSQLiteStatement.mo14861lCixm(2, bArrM15648YbLdHgwGPDjtfZsN);
                }
            }
        };
        this.f15982ixm = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "DELETE from WorkProgress where work_spec_id=?";
            }
        };
        this.f15981RSAaYb = new SharedSQLiteStatement(roomDatabase) { // from class: androidx.work.impl.model.WorkProgressDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public String mo14877RSAaYb() {
                return "DELETE FROM WorkProgress";
            }
        };
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo15973EcrQTnpuWeUzy() {
        this.f15983zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f15981RSAaYb.m14879zyhKqkFVOX();
        this.f15983zyhKqkFVOX.m14814ixm();
        try {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f15983zyhKqkFVOX.m14813ixm();
        } finally {
            this.f15983zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f15981RSAaYb.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo15974ixm(WorkProgress workProgress) {
        this.f15983zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        this.f15983zyhKqkFVOX.m14814ixm();
        try {
            this.f15980EcrQTnpuWeUzy.m14767puWeUzyhK(workProgress);
            this.f15983zyhKqkFVOX.m14813ixm();
        } finally {
            this.f15983zyhKqkFVOX.m14820qkFVOXoBRSAaY();
        }
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15975zyhKqkFVOX(String str) {
        this.f15983zyhKqkFVOX.m14805EcrQTnpuWeUzy();
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = this.f15982ixm.m14879zyhKqkFVOX();
        if (str == null) {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14863zyhKq(1);
        } else {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14868zyhKqkFVOX(1, str);
        }
        this.f15983zyhKqkFVOX.m14814ixm();
        try {
            supportSQLiteStatementM14879zyhKqkFVOX.mo14945DjtfZsNJMl();
            this.f15983zyhKqkFVOX.m14813ixm();
        } finally {
            this.f15983zyhKqkFVOX.m14820qkFVOXoBRSAaY();
            this.f15982ixm.m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }
}
