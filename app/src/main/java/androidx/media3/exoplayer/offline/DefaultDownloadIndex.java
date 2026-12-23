package androidx.media3.exoplayer.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.dev47apps.obsdroidcam.AbstractC1721oBRSAa;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultDownloadIndex implements WritableDownloadIndex {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String f10039jtfZsNJMlC = m10552EcrQTnpuWeU(3, 4);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final String[] f10040qkFVOXoBRSAaY = {"id", "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f10041EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object f10042RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final DatabaseProvider f10043ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f10044zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f10045oBRSAaY;

    public static final class DownloadCursorImpl implements DownloadCursor {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Cursor f10046hKqkFVOX;

        @Override // androidx.media3.exoplayer.offline.DownloadCursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f10046hKqkFVOX.close();
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public int getPosition() {
            return this.f10046hKqkFVOX.getPosition();
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public /* synthetic */ boolean moveToNext() {
            return AbstractC1721oBRSAa.m23208zyhKqkFVOX(this);
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        public boolean moveToPosition(int i) {
            return this.f10046hKqkFVOX.moveToPosition(i);
        }

        @Override // androidx.media3.exoplayer.offline.DownloadCursor
        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public Download mo10570YbLdHgwG() {
            return DefaultDownloadIndex.m10556zyhKq(this.f10046hKqkFVOX);
        }

        public DownloadCursorImpl(Cursor cursor) {
            this.f10046hKqkFVOX = cursor;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static List m10551fZsNJMl(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : Util.m8412DjtfZsNJ(str, ",")) {
                String[] strArrM8412DjtfZsNJ = Util.m8412DjtfZsNJ(str2, "\\.");
                Assertions.m8065qkFVOXoBRSAaY(strArrM8412DjtfZsNJ.length == 3);
                arrayList.add(new StreamKey(Integer.parseInt(strArrM8412DjtfZsNJ[0]), Integer.parseInt(strArrM8412DjtfZsNJ[1]), Integer.parseInt(strArrM8412DjtfZsNJ[2])));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static String m10552EcrQTnpuWeU(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("state");
        sb.append(" IN (");
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(iArr[i]);
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Download m10554RSAaYbLdHgwGP(Cursor cursor) {
        DownloadRequest downloadRequestM10650zyhKqkFVOX = new DownloadRequest.Builder((String) Assertions.m8066oBRSAaY(cursor.getString(0)), Uri.parse((String) Assertions.m8066oBRSAaY(cursor.getString(2)))).m10652oBRSAaY(m10557zyhKqkFVOX(cursor.getString(1))).m10651jtfZsNJMlC(m10551fZsNJMl(cursor.getString(3))).m10647EcrQTnpuWeUzy(cursor.getString(4)).m10649ixm(cursor.getBlob(5)).m10650zyhKqkFVOX();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.f10107zyhKqkFVOX = cursor.getLong(13);
        downloadProgress.f10106EcrQTnpuWeUzy = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new Download(downloadRequestM10650zyhKqkFVOX, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static String m10555YbLdHgwGPDjtfZsN(List list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            StreamKey streamKey = (StreamKey) list.get(i);
            sb.append(streamKey.f7776hKqkFVOX);
            sb.append('.');
            sb.append(streamKey.f7775EcrQTnpuWeUz);
            sb.append('.');
            sb.append(streamKey.f7774VOXoBRSAa);
            sb.append(',');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static Download m10556zyhKq(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.Builder builderM10651jtfZsNJMlC = new DownloadRequest.Builder((String) Assertions.m8066oBRSAaY(cursor.getString(0)), Uri.parse((String) Assertions.m8066oBRSAaY(cursor.getString(2)))).m10652oBRSAaY(cursor.getString(1)).m10651jtfZsNJMlC(m10551fZsNJMl(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestM10650zyhKqkFVOX = builderM10651jtfZsNJMlC.m10648RSAaYb(blob).m10647EcrQTnpuWeUzy(cursor.getString(4)).m10649ixm(cursor.getBlob(5)).m10650zyhKqkFVOX();
        DownloadProgress downloadProgress = new DownloadProgress();
        downloadProgress.f10107zyhKqkFVOX = cursor.getLong(13);
        downloadProgress.f10106EcrQTnpuWeUzy = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new Download(downloadRequestM10650zyhKqkFVOX, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, downloadProgress);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static String m10557zyhKqkFVOX(String str) {
        if ("dash".equals(str)) {
            return "application/dash+xml";
        }
        if ("hls".equals(str)) {
            return "application/x-mpegURL";
        }
        return "ss".equals(str) ? "application/vnd.ms-sstr+xml" : "video/x-unknown";
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo10558EcrQTnpuWeUzy() throws DatabaseIOException {
        m10559DjtfZs();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f10043ixm.getWritableDatabase().update(this.f10041EcrQTnpuWeUzy, contentValues, null, null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m10559DjtfZs() {
        synchronized (this.f10042RSAaYb) {
            if (this.f10045oBRSAaY) {
                return;
            }
            try {
                int iM8477EcrQTnpuWeUzy = VersionTable.m8477EcrQTnpuWeUzy(this.f10043ixm.getReadableDatabase(), 0, this.f10044zyhKqkFVOX);
                if (iM8477EcrQTnpuWeUzy != 3) {
                    SQLiteDatabase writableDatabase = this.f10043ixm.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        VersionTable.m8478RSAaYb(writableDatabase, 0, this.f10044zyhKqkFVOX, 3);
                        List listM10568OXoBRSAaYbL = iM8477EcrQTnpuWeUzy == 2 ? m10568OXoBRSAaYbL(writableDatabase) : new ArrayList();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f10041EcrQTnpuWeUzy);
                        writableDatabase.execSQL("CREATE TABLE " + this.f10041EcrQTnpuWeUzy + " (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        Iterator it = listM10568OXoBRSAaYbL.iterator();
                        while (it.hasNext()) {
                            m10561DjtfZsNJMl((Download) it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.f10045oBRSAaY = true;
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo10560RSAaYb(Download download) throws DatabaseIOException {
        m10559DjtfZs();
        try {
            m10561DjtfZsNJMl(download, this.f10043ixm.getWritableDatabase());
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m10561DjtfZsNJMl(Download download, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = download.f10054zyhKqkFVOX.f10112LdHgwGPDjtfZsNJM;
        if (bArr == null) {
            bArr = Util.f8242jtfZsNJMlC;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", download.f10054zyhKqkFVOX.f10114hKqkFVOX);
        contentValues.put("mime_type", download.f10054zyhKqkFVOX.f10108VOXoBRSAa);
        contentValues.put("uri", download.f10054zyhKqkFVOX.f10111EcrQTnpuWeUz.toString());
        contentValues.put("stream_keys", m10555YbLdHgwGPDjtfZsN(download.f10054zyhKqkFVOX.f10109RSAaY));
        contentValues.put("custom_cache_key", download.f10054zyhKqkFVOX.f10113jtfZsNJMlC);
        contentValues.put("data", download.f10054zyhKqkFVOX.f10110zyhKqkFVO);
        contentValues.put("state", Integer.valueOf(download.f10050EcrQTnpuWeUzy));
        contentValues.put("start_time_ms", Long.valueOf(download.f10052ixm));
        contentValues.put("update_time_ms", Long.valueOf(download.f10051RSAaYb));
        contentValues.put("content_length", Long.valueOf(download.f10057oBRSAaY));
        contentValues.put("stop_reason", Integer.valueOf(download.f10055jtfZsNJMlC));
        contentValues.put("failure_reason", Integer.valueOf(download.f10056qkFVOXoBRSAaY));
        contentValues.put("percent_downloaded", Float.valueOf(download.m10575EcrQTnpuWeUzy()));
        contentValues.put("bytes_downloaded", Long.valueOf(download.m10577zyhKqkFVOX()));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.f10041EcrQTnpuWeUzy, null, contentValues);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Cursor m10562qkFVOXoB(String str, String[] strArr) throws DatabaseIOException {
        try {
            return this.f10043ixm.getReadableDatabase().query(this.f10041EcrQTnpuWeUzy, f10040qkFVOXoBRSAaY, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void mo10564puWeUzyhK(int i) throws DatabaseIOException {
        m10559DjtfZs();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i));
            this.f10043ixm.getWritableDatabase().update(this.f10041EcrQTnpuWeUzy, contentValues, f10039jtfZsNJMlC, null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.DownloadIndex
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public DownloadCursor mo10565zyhKqkFVOX(int... iArr) throws DatabaseIOException {
        m10559DjtfZs();
        return new DownloadCursorImpl(m10562qkFVOXoB(m10552EcrQTnpuWeU(iArr), null));
    }

    @Override // androidx.media3.exoplayer.offline.DownloadIndex
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Download mo10566jtfZsNJMlC(String str) throws DatabaseIOException {
        m10559DjtfZs();
        try {
            Cursor cursorM10562qkFVOXoB = m10562qkFVOXoB("id = ?", new String[]{str});
            try {
                if (cursorM10562qkFVOXoB.getCount() == 0) {
                    cursorM10562qkFVOXoB.close();
                    return null;
                }
                cursorM10562qkFVOXoB.moveToNext();
                Download downloadM10556zyhKq = m10556zyhKq(cursorM10562qkFVOXoB);
                cursorM10562qkFVOXoB.close();
                return downloadM10556zyhKq;
            } catch (Throwable th) {
                if (cursorM10562qkFVOXoB != null) {
                    try {
                        cursorM10562qkFVOXoB.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
        throw new DatabaseIOException(e);
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo10567qkFVOXoBRSAaY(String str) throws DatabaseIOException {
        m10559DjtfZs();
        try {
            this.f10043ixm.getWritableDatabase().delete(this.f10041EcrQTnpuWeUzy, "id = ?", new String[]{str});
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo10569oBRSAaY() throws DatabaseIOException {
        m10559DjtfZs();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f10043ixm.getWritableDatabase().update(this.f10041EcrQTnpuWeUzy, contentValues, "state = 2", null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final List m10568OXoBRSAaYbL(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!Util.m8367xb182ba07(sQLiteDatabase, this.f10041EcrQTnpuWeUzy)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.f10041EcrQTnpuWeUzy, new String[]{bSkeQy.WUJSuuh, "title", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(m10554RSAaYbLdHgwGP(cursorQuery));
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.offline.WritableDownloadIndex
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo10563ixm(String str, int i) throws DatabaseIOException {
        m10559DjtfZs();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i));
            this.f10043ixm.getWritableDatabase().update(this.f10041EcrQTnpuWeUzy, contentValues, f10039jtfZsNJMlC + GTuSOo.KYjAdtQwXamwfkQ + "id = ?", new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
