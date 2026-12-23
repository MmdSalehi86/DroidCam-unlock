package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.AtomicFile;
import androidx.media3.common.util.Util;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.AbstractC1801Cixm;
import com.dev47apps.obsdroidcam.AbstractC1819ZsNJM;
import com.dev47apps.obsdroidcam.Oo;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
class CachedContentIndex {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SparseArray f8590EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final SparseBooleanArray f8591RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SparseBooleanArray f8592ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final HashMap f8593zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Storage f8594jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Storage f8595oBRSAaY;

    public static final class DatabaseStorage implements Storage {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final String[] f8596oBRSAaY = {QoFXof.cgtg, "key", "metadata"};

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final SparseArray f8597EcrQTnpuWeUzy = new SparseArray();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public String f8598RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public String f8599ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final DatabaseProvider f8600zyhKqkFVOX;

        public DatabaseStorage(DatabaseProvider databaseProvider) {
            this.f8600zyhKqkFVOX = databaseProvider;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static void m8707DjtfZs(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static void m8708fZsNJMl(DatabaseProvider databaseProvider, String str) throws DatabaseIOException {
            try {
                String strM8709zyhKq = m8709zyhKq(str);
                SQLiteDatabase writableDatabase = databaseProvider.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.m8479ixm(writableDatabase, 1, str);
                    m8707DjtfZs(writableDatabase, strM8709zyhKq);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static String m8709zyhKq(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean mo8710EcrQTnpuWeUzy() throws DatabaseIOException {
            try {
                return VersionTable.m8477EcrQTnpuWeUzy(this.f8600zyhKqkFVOX.getReadableDatabase(), 1, (String) Assertions.m8066oBRSAaY(this.f8599ixm)) != -1;
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo8711RSAaYb(long j) {
            String hexString = Long.toHexString(j);
            this.f8599ixm = hexString;
            this.f8598RSAaYb = m8709zyhKq(hexString);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m8712lCixm(SQLiteDatabase sQLiteDatabase, CachedContent cachedContent) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CachedContentIndex.m8694OXoBRSAaYbL(cachedContent.m8676RSAaYb(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(cachedContent.f8586zyhKqkFVOX));
            contentValues.put("key", cachedContent.f8583EcrQTnpuWeUzy);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) Assertions.m8066oBRSAaY(this.f8598RSAaYb), null, contentValues);
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final void m8713RSAaYbLdHgwGP(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
            VersionTable.m8478RSAaYb(sQLiteDatabase, 1, (String) Assertions.m8066oBRSAaY(this.f8599ixm), 1);
            m8707DjtfZs(sQLiteDatabase, (String) Assertions.m8066oBRSAaY(this.f8598RSAaYb));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f8598RSAaYb + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final Cursor m8714qkFVOXoB() {
            return this.f8600zyhKqkFVOX.getReadableDatabase().query((String) Assertions.m8066oBRSAaY(this.f8598RSAaYb), f8596oBRSAaY, null, null, null, null, null);
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo8715ixm(HashMap map) throws DatabaseIOException {
            if (this.f8597EcrQTnpuWeUzy.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f8600zyhKqkFVOX.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i = 0; i < this.f8597EcrQTnpuWeUzy.size(); i++) {
                    try {
                        CachedContent cachedContent = (CachedContent) this.f8597EcrQTnpuWeUzy.valueAt(i);
                        if (cachedContent == null) {
                            m8718YbLdHgwGPDjtfZsN(writableDatabase, this.f8597EcrQTnpuWeUzy.keyAt(i));
                        } else {
                            m8712lCixm(writableDatabase, cachedContent);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f8597EcrQTnpuWeUzy.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void mo8716puWeUzyhK() throws DatabaseIOException {
            m8708fZsNJMl(this.f8600zyhKqkFVOX, (String) Assertions.m8066oBRSAaY(this.f8599ixm));
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo8717zyhKqkFVOX(HashMap map) throws DatabaseIOException {
            try {
                SQLiteDatabase writableDatabase = this.f8600zyhKqkFVOX.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m8713RSAaYbLdHgwGP(writableDatabase);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        m8712lCixm(writableDatabase, (CachedContent) it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f8597EcrQTnpuWeUzy.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void mo8719jtfZsNJMlC(CachedContent cachedContent, boolean z) {
            if (z) {
                this.f8597EcrQTnpuWeUzy.delete(cachedContent.f8586zyhKqkFVOX);
            } else {
                this.f8597EcrQTnpuWeUzy.put(cachedContent.f8586zyhKqkFVOX, null);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void mo8720qkFVOXoBRSAaY(HashMap map, SparseArray sparseArray) throws DatabaseIOException {
            Assertions.m8065qkFVOXoBRSAaY(this.f8597EcrQTnpuWeUzy.size() == 0);
            try {
                if (VersionTable.m8477EcrQTnpuWeUzy(this.f8600zyhKqkFVOX.getReadableDatabase(), 1, (String) Assertions.m8066oBRSAaY(this.f8599ixm)) != 1) {
                    SQLiteDatabase writableDatabase = this.f8600zyhKqkFVOX.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        m8713RSAaYbLdHgwGP(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorM8714qkFVOXoB = m8714qkFVOXoB();
                while (cursorM8714qkFVOXoB.moveToNext()) {
                    try {
                        CachedContent cachedContent = new CachedContent(cursorM8714qkFVOXoB.getInt(0), (String) Assertions.m8066oBRSAaY(cursorM8714qkFVOXoB.getString(1)), CachedContentIndex.m8691RSAaYbLdHgwGP(new DataInputStream(new ByteArrayInputStream(cursorM8714qkFVOXoB.getBlob(2)))));
                        map.put(cachedContent.f8583EcrQTnpuWeUzy, cachedContent);
                        sparseArray.put(cachedContent.f8586zyhKqkFVOX, cachedContent.f8583EcrQTnpuWeUzy);
                    } catch (Throwable th2) {
                        if (cursorM8714qkFVOXoB != null) {
                            try {
                                cursorM8714qkFVOXoB.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                cursorM8714qkFVOXoB.close();
            } catch (SQLiteException e) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void mo8721oBRSAaY(CachedContent cachedContent) {
            this.f8597EcrQTnpuWeUzy.put(cachedContent.f8586zyhKqkFVOX, cachedContent);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m8718YbLdHgwGPDjtfZsN(SQLiteDatabase sQLiteDatabase, int i) {
            sQLiteDatabase.delete((String) Assertions.m8066oBRSAaY(this.f8598RSAaYb), NIUmUeJA.ByOKubThXBIeEDc, new String[]{Integer.toString(i)});
        }
    }

    public static class LegacyStorage implements Storage {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Cipher f8601EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final SecureRandom f8602RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final SecretKeySpec f8603ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f8604zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f8605jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ReusableBufferedOutputStream f8606qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final AtomicFile f8607oBRSAaY;

        public LegacyStorage(File file, byte[] bArr, boolean z) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            Assertions.m8065qkFVOXoBRSAaY((bArr == null && z) ? false : true);
            if (bArr != null) {
                Assertions.m8063zyhKqkFVOX(bArr.length == 16);
                try {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                Assertions.m8063zyhKqkFVOX(!z);
                cipher = null;
                secretKeySpec = null;
            }
            this.f8604zyhKqkFVOX = z;
            this.f8601EcrQTnpuWeUzy = cipher;
            this.f8603ixm = secretKeySpec;
            this.f8602RSAaYb = z ? new SecureRandom() : null;
            this.f8607oBRSAaY = new AtomicFile(file);
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo8710EcrQTnpuWeUzy() {
            return this.f8607oBRSAaY.m8069ixm();
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final void m8722DjtfZs(CachedContent cachedContent, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(cachedContent.f8586zyhKqkFVOX);
            dataOutputStream.writeUTF(cachedContent.f8583EcrQTnpuWeUzy);
            CachedContentIndex.m8694OXoBRSAaYbL(cachedContent.m8676RSAaYb(), dataOutputStream);
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo8711RSAaYb(long j) {
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final CachedContent m8723fZsNJMl(int i, DataInputStream dataInputStream) throws IOException {
            DefaultContentMetadata defaultContentMetadataM8691RSAaYbLdHgwGP;
            int i2 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i < 2) {
                long j = dataInputStream.readLong();
                ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                ContentMetadataMutations.m8730qkFVOXoBRSAaY(contentMetadataMutations, j);
                defaultContentMetadataM8691RSAaYbLdHgwGP = DefaultContentMetadata.f8610ixm.m8743oBRSAaY(contentMetadataMutations);
            } else {
                defaultContentMetadataM8691RSAaYbLdHgwGP = CachedContentIndex.m8691RSAaYbLdHgwGP(dataInputStream);
            }
            return new CachedContent(i2, utf, defaultContentMetadataM8691RSAaYbLdHgwGP);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int m8724lCixm(CachedContent cachedContent, int i) {
            int i2;
            int iHashCode;
            int iHashCode2 = (cachedContent.f8586zyhKqkFVOX * 31) + cachedContent.f8583EcrQTnpuWeUzy.hashCode();
            if (i < 2) {
                long jM23666zyhKqkFVOX = AbstractC1819ZsNJM.m23666zyhKqkFVOX(cachedContent.m8676RSAaYb());
                i2 = iHashCode2 * 31;
                iHashCode = (int) (jM23666zyhKqkFVOX ^ (jM23666zyhKqkFVOX >>> 32));
            } else {
                i2 = iHashCode2 * 31;
                iHashCode = cachedContent.m8676RSAaYb().hashCode();
            }
            return i2 + iHashCode;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final void m8725qkFVOXoB(HashMap map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamM8071jtfZsNJMlC = this.f8607oBRSAaY.m8071jtfZsNJMlC();
                ReusableBufferedOutputStream reusableBufferedOutputStream = this.f8606qkFVOXoBRSAaY;
                if (reusableBufferedOutputStream == null) {
                    this.f8606qkFVOXoBRSAaY = new ReusableBufferedOutputStream(outputStreamM8071jtfZsNJMlC);
                } else {
                    reusableBufferedOutputStream.m8747zyhKqkFVOX(outputStreamM8071jtfZsNJMlC);
                }
                ReusableBufferedOutputStream reusableBufferedOutputStream2 = this.f8606qkFVOXoBRSAaY;
                DataOutputStream dataOutputStream2 = new DataOutputStream(reusableBufferedOutputStream2);
                try {
                    dataOutputStream2.writeInt(2);
                    dataOutputStream2.writeInt(this.f8604zyhKqkFVOX ? 1 : 0);
                    if (this.f8604zyhKqkFVOX) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) Util.m8338lCixm(this.f8602RSAaYb)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) Util.m8338lCixm(this.f8601EcrQTnpuWeUzy)).init(1, (Key) Util.m8338lCixm(this.f8603ixm), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(reusableBufferedOutputStream2, this.f8601EcrQTnpuWeUzy));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    int iM8724lCixm = 0;
                    for (CachedContent cachedContent : map.values()) {
                        m8722DjtfZs(cachedContent, dataOutputStream2);
                        iM8724lCixm += m8724lCixm(cachedContent, 2);
                    }
                    dataOutputStream2.writeInt(iM8724lCixm);
                    this.f8607oBRSAaY.m8067EcrQTnpuWeUzy(dataOutputStream2);
                    Util.m8373qkFVOXoB(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    Util.m8373qkFVOXoB(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo8715ixm(HashMap map) throws Throwable {
            if (this.f8605jtfZsNJMlC) {
                mo8717zyhKqkFVOX(map);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo8716puWeUzyhK() {
            this.f8607oBRSAaY.m8070zyhKqkFVOX();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo8717zyhKqkFVOX(HashMap map) throws Throwable {
            m8725qkFVOXoB(map);
            this.f8605jtfZsNJMlC = false;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final boolean m8726YbLdHgwGPDjtfZsN(HashMap map, SparseArray sparseArray) throws Throwable {
            if (!this.f8607oBRSAaY.m8069ixm()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f8607oBRSAaY.m8068RSAaYb());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream2.readInt();
                    if (i >= 0 && i <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f8601EcrQTnpuWeUzy == null) {
                                Util.m8373qkFVOXoB(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f8601EcrQTnpuWeUzy.init(2, (Key) Util.m8338lCixm(this.f8603ixm), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f8601EcrQTnpuWeUzy));
                            } catch (InvalidAlgorithmParameterException e) {
                                e = e;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.f8604zyhKqkFVOX) {
                            this.f8605jtfZsNJMlC = true;
                        }
                        int i2 = dataInputStream2.readInt();
                        int iM8724lCixm = 0;
                        for (int i3 = 0; i3 < i2; i3++) {
                            CachedContent cachedContentM8723fZsNJMl = m8723fZsNJMl(i, dataInputStream2);
                            map.put(cachedContentM8723fZsNJMl.f8583EcrQTnpuWeUzy, cachedContentM8723fZsNJMl);
                            sparseArray.put(cachedContentM8723fZsNJMl.f8586zyhKqkFVOX, cachedContentM8723fZsNJMl.f8583EcrQTnpuWeUzy);
                            iM8724lCixm += m8724lCixm(cachedContentM8723fZsNJMl, i);
                        }
                        int i4 = dataInputStream2.readInt();
                        boolean z = dataInputStream2.read() == -1;
                        if (i4 == iM8724lCixm && z) {
                            Util.m8373qkFVOXoB(dataInputStream2);
                            return true;
                        }
                        Util.m8373qkFVOXoB(dataInputStream2);
                        return false;
                    }
                    Util.m8373qkFVOXoB(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.m8373qkFVOXoB(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.m8373qkFVOXoB(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo8719jtfZsNJMlC(CachedContent cachedContent, boolean z) {
            this.f8605jtfZsNJMlC = true;
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo8720qkFVOXoBRSAaY(HashMap map, SparseArray sparseArray) {
            Assertions.m8065qkFVOXoBRSAaY(!this.f8605jtfZsNJMlC);
            if (m8726YbLdHgwGPDjtfZsN(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f8607oBRSAaY.m8070zyhKqkFVOX();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo8721oBRSAaY(CachedContent cachedContent) {
            this.f8605jtfZsNJMlC = true;
        }
    }

    public interface Storage {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        boolean mo8710EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo8711RSAaYb(long j);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo8715ixm(HashMap map);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        void mo8716puWeUzyhK();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo8717zyhKqkFVOX(HashMap map);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        void mo8719jtfZsNJMlC(CachedContent cachedContent, boolean z);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        void mo8720qkFVOXoBRSAaY(HashMap map, SparseArray sparseArray);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        void mo8721oBRSAaY(CachedContent cachedContent);
    }

    public CachedContentIndex(DatabaseProvider databaseProvider, File file, byte[] bArr, boolean z, boolean z2) {
        Assertions.m8065qkFVOXoBRSAaY((databaseProvider == null && file == null) ? false : true);
        this.f8593zyhKqkFVOX = new HashMap();
        this.f8590EcrQTnpuWeUzy = new SparseArray();
        this.f8592ixm = new SparseBooleanArray();
        this.f8591RSAaYb = new SparseBooleanArray();
        DatabaseStorage databaseStorage = databaseProvider != null ? new DatabaseStorage(databaseProvider) : null;
        LegacyStorage legacyStorage = file != null ? new LegacyStorage(new File(file, "cached_content_index.exi"), bArr, z) : null;
        if (databaseStorage == null || (legacyStorage != null && z2)) {
            this.f8595oBRSAaY = (Storage) Util.m8338lCixm(legacyStorage);
            this.f8594jtfZsNJMlC = databaseStorage;
        } else {
            this.f8595oBRSAaY = databaseStorage;
            this.f8594jtfZsNJMlC = legacyStorage;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m8690fZsNJMl(SparseArray sparseArray) {
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i < size && i == sparseArray.keyAt(i)) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static DefaultContentMetadata m8691RSAaYbLdHgwGP(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                throw new IOException("Invalid value size: " + i3);
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = Util.f8242jtfZsNJMlC;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new DefaultContentMetadata(map);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m8692qkFVOXoB(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m8694OXoBRSAaYbL(DefaultContentMetadata defaultContentMetadata, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setM8742jtfZsNJMlC = defaultContentMetadata.m8742jtfZsNJMlC();
        dataOutputStream.writeInt(setM8742jtfZsNJMlC.size());
        for (Map.Entry entry : setM8742jtfZsNJMlC) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m8695DjtfZs(long j) {
        Storage storage;
        this.f8595oBRSAaY.mo8711RSAaYb(j);
        Storage storage2 = this.f8594jtfZsNJMlC;
        if (storage2 != null) {
            storage2.mo8711RSAaYb(j);
        }
        if (this.f8595oBRSAaY.mo8710EcrQTnpuWeUzy() || (storage = this.f8594jtfZsNJMlC) == null || !storage.mo8710EcrQTnpuWeUzy()) {
            this.f8595oBRSAaY.mo8720qkFVOXoBRSAaY(this.f8593zyhKqkFVOX, this.f8590EcrQTnpuWeUzy);
        } else {
            this.f8594jtfZsNJMlC.mo8720qkFVOXoBRSAaY(this.f8593zyhKqkFVOX, this.f8590EcrQTnpuWeUzy);
            this.f8595oBRSAaY.mo8717zyhKqkFVOX(this.f8593zyhKqkFVOX);
        }
        Storage storage3 = this.f8594jtfZsNJMlC;
        if (storage3 != null) {
            storage3.mo8716puWeUzyhK();
            this.f8594jtfZsNJMlC = null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m8696RSAaYb(String str, ContentMetadataMutations contentMetadataMutations) {
        CachedContent cachedContentM8701YbLdHgwGPDjtfZsN = m8701YbLdHgwGPDjtfZsN(str);
        if (cachedContentM8701YbLdHgwGPDjtfZsN.m8674EcrQTnpuWeUzy(contentMetadataMutations)) {
            this.f8595oBRSAaY.mo8721oBRSAaY(cachedContentM8701YbLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m8697EcrQTnpuWeU() {
        Oo ooMo20168xm = AbstractC1801Cixm.m23598OXoBRSAaYbL(this.f8593zyhKqkFVOX.keySet()).iterator();
        while (ooMo20168xm.hasNext()) {
            m8702zyhKq((String) ooMo20168xm.next());
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public String m8698lCixm(int i) {
        return (String) this.f8590EcrQTnpuWeUzy.get(i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final CachedContent m8699ixm(String str) {
        int iM8690fZsNJMl = m8690fZsNJMl(this.f8590EcrQTnpuWeUzy);
        CachedContent cachedContent = new CachedContent(iM8690fZsNJMl, str);
        this.f8593zyhKqkFVOX.put(str, cachedContent);
        this.f8590EcrQTnpuWeUzy.put(iM8690fZsNJMl, str);
        this.f8591RSAaYb.put(iM8690fZsNJMl, true);
        this.f8595oBRSAaY.mo8721oBRSAaY(cachedContent);
        return cachedContent;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ContentMetadata m8700puWeUzyhK(String str) {
        CachedContent cachedContentM8703jtfZsNJMlC = m8703jtfZsNJMlC(str);
        return cachedContentM8703jtfZsNJMlC != null ? cachedContentM8703jtfZsNJMlC.m8676RSAaYb() : DefaultContentMetadata.f8610ixm;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public CachedContent m8701YbLdHgwGPDjtfZsN(String str) {
        CachedContent cachedContent = (CachedContent) this.f8593zyhKqkFVOX.get(str);
        return cachedContent == null ? m8699ixm(str) : cachedContent;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m8702zyhKq(String str) {
        CachedContent cachedContent = (CachedContent) this.f8593zyhKqkFVOX.get(str);
        if (cachedContent != null && cachedContent.m8685qkFVOXoBRSAaY() && cachedContent.m8678lCixm()) {
            this.f8593zyhKqkFVOX.remove(str);
            int i = cachedContent.f8586zyhKqkFVOX;
            boolean z = this.f8591RSAaYb.get(i);
            this.f8595oBRSAaY.mo8719jtfZsNJMlC(cachedContent, z);
            if (z) {
                this.f8590EcrQTnpuWeUzy.remove(i);
                this.f8591RSAaYb.delete(i);
            } else {
                this.f8590EcrQTnpuWeUzy.put(i, null);
                this.f8592ixm.put(i, true);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public CachedContent m8703jtfZsNJMlC(String str) {
        return (CachedContent) this.f8593zyhKqkFVOX.get(str);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Collection m8704qkFVOXoBRSAaY() {
        return Collections.unmodifiableCollection(this.f8593zyhKqkFVOX.values());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m8705zyhKqkFVOX() {
        this.f8595oBRSAaY.mo8715ixm(this.f8593zyhKqkFVOX);
        int size = this.f8592ixm.size();
        for (int i = 0; i < size; i++) {
            this.f8590EcrQTnpuWeUzy.remove(this.f8592ixm.keyAt(i));
        }
        this.f8592ixm.clear();
        this.f8591RSAaYb.clear();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m8706oBRSAaY(String str) {
        return m8701YbLdHgwGPDjtfZsN(str).f8586zyhKqkFVOX;
    }
}
