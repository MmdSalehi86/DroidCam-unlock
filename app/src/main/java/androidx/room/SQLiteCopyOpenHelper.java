package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.room.util.CopyLock;
import androidx.room.util.DBUtil;
import androidx.room.util.FileUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes.dex */
class SQLiteCopyOpenHelper implements SupportSQLiteOpenHelper {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final File f14661VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f14662RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f14663zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f14664EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final SupportSQLiteOpenHelper f14665LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public DatabaseConfiguration f14666jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f14667hKqkFVOX;

    public SQLiteCopyOpenHelper(Context context, String str, File file, int i, SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        this.f14667hKqkFVOX = context;
        this.f14664EcrQTnpuWeUz = str;
        this.f14661VOXoBRSAa = file;
        this.f14662RSAaY = i;
        this.f14665LdHgwGPDjtfZsNJM = supportSQLiteOpenHelper;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f14665LdHgwGPDjtfZsNJM.close();
        this.f14663zyhKqkFVO = false;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public String getDatabaseName() {
        return this.f14665LdHgwGPDjtfZsNJM.getDatabaseName();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public synchronized SupportSQLiteDatabase getWritableDatabase() {
        try {
            if (!this.f14663zyhKqkFVO) {
                m14872RSAaYb();
                this.f14663zyhKqkFVO = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f14665LdHgwGPDjtfZsNJM.getWritableDatabase();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f14665LdHgwGPDjtfZsNJM.setWriteAheadLoggingEnabled(z);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m14872RSAaYb() {
        String databaseName = getDatabaseName();
        File databasePath = this.f14667hKqkFVOX.getDatabasePath(databaseName);
        DatabaseConfiguration databaseConfiguration = this.f14666jtfZsNJMlC;
        CopyLock copyLock = new CopyLock(databaseName, this.f14667hKqkFVOX.getFilesDir(), databaseConfiguration == null || databaseConfiguration.f14523fZsNJMl);
        try {
            copyLock.m14885EcrQTnpuWeUzy();
            if (!databasePath.exists()) {
                try {
                    m14874zyhKqkFVOX(databasePath);
                    copyLock.m14886ixm();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            }
            if (this.f14666jtfZsNJMlC == null) {
                copyLock.m14886ixm();
                return;
            }
            try {
                int iM14891ixm = DBUtil.m14891ixm(databasePath);
                int i = this.f14662RSAaY;
                if (iM14891ixm == i) {
                    copyLock.m14886ixm();
                    return;
                }
                if (this.f14666jtfZsNJMlC.m14766zyhKqkFVOX(iM14891ixm, i)) {
                    copyLock.m14886ixm();
                    return;
                }
                if (this.f14667hKqkFVOX.deleteDatabase(databaseName)) {
                    try {
                        m14874zyhKqkFVOX(databasePath);
                    } catch (IOException e2) {
                        Log.w("ROOM", "Unable to copy database file.", e2);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                copyLock.m14886ixm();
                return;
            } catch (IOException e3) {
                Log.w("ROOM", "Unable to read database version.", e3);
                copyLock.m14886ixm();
                return;
            }
        } catch (Throwable th) {
            copyLock.m14886ixm();
            throw th;
        }
        copyLock.m14886ixm();
        throw th;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m14873ixm(DatabaseConfiguration databaseConfiguration) {
        this.f14666jtfZsNJMlC = databaseConfiguration;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m14874zyhKqkFVOX(File file) throws Throwable {
        ReadableByteChannel channel;
        if (this.f14664EcrQTnpuWeUz != null) {
            channel = Channels.newChannel(this.f14667hKqkFVOX.getAssets().open(this.f14664EcrQTnpuWeUz));
        } else {
            if (this.f14661VOXoBRSAa == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.f14661VOXoBRSAa).getChannel();
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f14667hKqkFVOX.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileUtil.m14893zyhKqkFVOX(channel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }
}
