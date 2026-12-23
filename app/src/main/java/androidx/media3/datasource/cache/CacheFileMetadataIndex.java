package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.Assertions;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class CacheFileMetadataIndex {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String[] f8563ixm = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f8564EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DatabaseProvider f8565zyhKqkFVOX;

    public CacheFileMetadataIndex(DatabaseProvider databaseProvider) {
        this.f8565zyhKqkFVOX = databaseProvider;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m8654RSAaYb(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m8655zyhKqkFVOX(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Map m8656EcrQTnpuWeUzy() throws DatabaseIOException {
        try {
            Cursor cursorM8657ixm = m8657ixm();
            try {
                HashMap map = new HashMap(cursorM8657ixm.getCount());
                while (cursorM8657ixm.moveToNext()) {
                    map.put((String) Assertions.m8066oBRSAaY(cursorM8657ixm.getString(0)), new CacheFileMetadata(cursorM8657ixm.getLong(1), cursorM8657ixm.getLong(2)));
                }
                cursorM8657ixm.close();
                return map;
            } catch (Throwable th) {
                if (cursorM8657ixm != null) {
                    try {
                        cursorM8657ixm.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Cursor m8657ixm() {
        Assertions.m8066oBRSAaY(this.f8564EcrQTnpuWeUzy);
        return this.f8565zyhKqkFVOX.getReadableDatabase().query(this.f8564EcrQTnpuWeUzy, f8563ixm, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m8658puWeUzyhK(String str, long j, long j2) throws DatabaseIOException {
        Assertions.m8066oBRSAaY(this.f8564EcrQTnpuWeUzy);
        try {
            SQLiteDatabase writableDatabase = this.f8565zyhKqkFVOX.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow(this.f8564EcrQTnpuWeUzy, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m8659jtfZsNJMlC(String str) throws DatabaseIOException {
        Assertions.m8066oBRSAaY(this.f8564EcrQTnpuWeUzy);
        try {
            this.f8565zyhKqkFVOX.getWritableDatabase().delete(this.f8564EcrQTnpuWeUzy, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m8660qkFVOXoBRSAaY(Set set) throws DatabaseIOException {
        Assertions.m8066oBRSAaY(this.f8564EcrQTnpuWeUzy);
        try {
            SQLiteDatabase writableDatabase = this.f8565zyhKqkFVOX.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f8564EcrQTnpuWeUzy, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m8661oBRSAaY(long j) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j);
            this.f8564EcrQTnpuWeUzy = m8654RSAaYb(hexString);
            if (VersionTable.m8477EcrQTnpuWeUzy(this.f8565zyhKqkFVOX.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f8565zyhKqkFVOX.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.m8478RSAaYb(writableDatabase, 2, hexString, 1);
                    m8655zyhKqkFVOX(writableDatabase, this.f8564EcrQTnpuWeUzy);
                    writableDatabase.execSQL("CREATE TABLE " + this.f8564EcrQTnpuWeUzy + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
