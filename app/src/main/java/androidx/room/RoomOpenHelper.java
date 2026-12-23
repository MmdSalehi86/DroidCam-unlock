package androidx.room;

import android.database.Cursor;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RoomOpenHelper extends SupportSQLiteOpenHelper.Callback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public DatabaseConfiguration f14631EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f14632RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Delegate f14633ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f14634oBRSAaY;

    public static abstract class Delegate {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f14635zyhKqkFVOX;

        public Delegate(int i) {
            this.f14635zyhKqkFVOX = i;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract void mo14851EcrQTnpuWeUzy(SupportSQLiteDatabase supportSQLiteDatabase);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract void mo14852RSAaYb(SupportSQLiteDatabase supportSQLiteDatabase);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract void mo14853ixm(SupportSQLiteDatabase supportSQLiteDatabase);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m14854puWeUzyhK(SupportSQLiteDatabase supportSQLiteDatabase) {
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract void mo14855zyhKqkFVOX(SupportSQLiteDatabase supportSQLiteDatabase);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void mo14856jtfZsNJMlC(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ValidationResult mo14857qkFVOXoBRSAaY(SupportSQLiteDatabase supportSQLiteDatabase) {
            m14854puWeUzyhK(supportSQLiteDatabase);
            return new ValidationResult(true, null);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void mo14858oBRSAaY(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }

    public static class ValidationResult {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f14636EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f14637zyhKqkFVOX;

        public ValidationResult(boolean z, String str) {
            this.f14637zyhKqkFVOX = z;
            this.f14636EcrQTnpuWeUzy = str;
        }
    }

    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate, String str, String str2) {
        super(delegate.f14635zyhKqkFVOX);
        this.f14631EcrQTnpuWeUzy = databaseConfiguration;
        this.f14633ixm = delegate;
        this.f14632RSAaYb = str;
        this.f14634oBRSAaY = str2;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m14841fZsNJMl(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor cursorMo14931Cixm = supportSQLiteDatabase.mo14931Cixm("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cursorMo14931Cixm.moveToFirst() && cursorMo14931Cixm.getInt(0) == 0) {
                z = true;
            }
            return z;
        } finally {
            cursorMo14931Cixm.close();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m14842YbLdHgwGPDjtfZsN(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor cursorMo14931Cixm = supportSQLiteDatabase.mo14931Cixm("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (cursorMo14931Cixm.moveToFirst() && cursorMo14931Cixm.getInt(0) != 0) {
                z = true;
            }
            return z;
        } finally {
            cursorMo14931Cixm.close();
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo14843EcrQTnpuWeUzy(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.mo14843EcrQTnpuWeUzy(supportSQLiteDatabase);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m14844DjtfZs(SupportSQLiteDatabase supportSQLiteDatabase) {
        m14846lCixm(supportSQLiteDatabase);
        supportSQLiteDatabase.mo14926EcrQTnpuWeU(RoomMasterTable.m14840zyhKqkFVOX(this.f14632RSAaYb));
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo14845RSAaYb(SupportSQLiteDatabase supportSQLiteDatabase) {
        boolean zM14841fZsNJMl = m14841fZsNJMl(supportSQLiteDatabase);
        this.f14633ixm.mo14855zyhKqkFVOX(supportSQLiteDatabase);
        if (!zM14841fZsNJMl) {
            ValidationResult validationResultMo14857qkFVOXoBRSAaY = this.f14633ixm.mo14857qkFVOXoBRSAaY(supportSQLiteDatabase);
            if (!validationResultMo14857qkFVOXoBRSAaY.f14637zyhKqkFVOX) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + validationResultMo14857qkFVOXoBRSAaY.f14636EcrQTnpuWeUzy);
            }
        }
        m14844DjtfZs(supportSQLiteDatabase);
        this.f14633ixm.mo14853ixm(supportSQLiteDatabase);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m14846lCixm(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.mo14926EcrQTnpuWeU("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo14848jtfZsNJMlC(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.mo14848jtfZsNJMlC(supportSQLiteDatabase);
        m14847puWeUzyhK(supportSQLiteDatabase);
        this.f14633ixm.mo14852RSAaYb(supportSQLiteDatabase);
        this.f14631EcrQTnpuWeUzy = null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo14850oBRSAaY(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
        mo14849qkFVOXoBRSAaY(supportSQLiteDatabase, i, i2);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo14849qkFVOXoBRSAaY(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
        List listM14838ixm;
        DatabaseConfiguration databaseConfiguration = this.f14631EcrQTnpuWeUzy;
        if (databaseConfiguration == null || (listM14838ixm = databaseConfiguration.f14522RSAaYb.m14838ixm(i, i2)) == null) {
            DatabaseConfiguration databaseConfiguration2 = this.f14631EcrQTnpuWeUzy;
            if (databaseConfiguration2 != null && !databaseConfiguration2.m14766zyhKqkFVOX(i, i2)) {
                this.f14633ixm.mo14851EcrQTnpuWeUzy(supportSQLiteDatabase);
                this.f14633ixm.mo14855zyhKqkFVOX(supportSQLiteDatabase);
                return;
            }
            throw new IllegalStateException(JmghxPSwNM.PhR + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f14633ixm.mo14856jtfZsNJMlC(supportSQLiteDatabase);
        Iterator it = listM14838ixm.iterator();
        while (it.hasNext()) {
            ((Migration) it.next()).mo14883zyhKqkFVOX(supportSQLiteDatabase);
        }
        ValidationResult validationResultMo14857qkFVOXoBRSAaY = this.f14633ixm.mo14857qkFVOXoBRSAaY(supportSQLiteDatabase);
        if (validationResultMo14857qkFVOXoBRSAaY.f14637zyhKqkFVOX) {
            this.f14633ixm.mo14858oBRSAaY(supportSQLiteDatabase);
            m14844DjtfZs(supportSQLiteDatabase);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + validationResultMo14857qkFVOXoBRSAaY.f14636EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m14847puWeUzyhK(SupportSQLiteDatabase supportSQLiteDatabase) {
        String string;
        if (m14842YbLdHgwGPDjtfZsN(supportSQLiteDatabase)) {
            Cursor cursorMo14930sNJMlCixm = supportSQLiteDatabase.mo14930sNJMlCixm(new SimpleSQLiteQuery("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                if (cursorMo14930sNJMlCixm.moveToFirst()) {
                    string = cursorMo14930sNJMlCixm.getString(0);
                } else {
                    string = null;
                }
                cursorMo14930sNJMlCixm.close();
                if (!this.f14632RSAaYb.equals(string) && !this.f14634oBRSAaY.equals(string)) {
                    throw new IllegalStateException(MQgzfL.ksFIy);
                }
                return;
            } catch (Throwable th) {
                cursorMo14930sNJMlCixm.close();
                throw th;
            }
        }
        ValidationResult validationResultMo14857qkFVOXoBRSAaY = this.f14633ixm.mo14857qkFVOXoBRSAaY(supportSQLiteDatabase);
        if (validationResultMo14857qkFVOXoBRSAaY.f14637zyhKqkFVOX) {
            this.f14633ixm.mo14858oBRSAaY(supportSQLiteDatabase);
            m14844DjtfZs(supportSQLiteDatabase);
        } else {
            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + validationResultMo14857qkFVOXoBRSAaY.f14636EcrQTnpuWeUzy);
        }
    }
}
