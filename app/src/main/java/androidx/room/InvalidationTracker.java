package androidx.room;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.coordinatorlayout.vvWU.tyUi;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public class InvalidationTracker {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final String[] f14545qkFVOXoB = {"UPDATE", tyUi.SFTNvHDDUnzASMA, "INSERT"};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String[] f14546EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final RoomDatabase f14548RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final InvalidationLiveDataContainer f14550lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Map f14551ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ObservedTableTracker f14552puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public MultiInstanceInvalidationClient f14554YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public volatile SupportSQLiteStatement f14556qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public AtomicBoolean f14557oBRSAaY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public volatile boolean f14555jtfZsNJMlC = false;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final SafeIterableMap f14549fZsNJMl = new SafeIterableMap();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Runnable f14547DjtfZs = new Runnable() { // from class: androidx.room.InvalidationTracker.1
        @Override // java.lang.Runnable
        public void run() {
            Lock lockM14815puWeUzyhK = InvalidationTracker.this.f14548RSAaYb.m14815puWeUzyhK();
            Set setM14791zyhKqkFVOX = null;
            try {
                try {
                    lockM14815puWeUzyhK.lock();
                    if (!InvalidationTracker.this.m14780RSAaYb()) {
                        lockM14815puWeUzyhK.unlock();
                        return;
                    }
                    if (!InvalidationTracker.this.f14557oBRSAaY.compareAndSet(true, false)) {
                        lockM14815puWeUzyhK.unlock();
                        return;
                    }
                    if (InvalidationTracker.this.f14548RSAaYb.m14812qkFVOXoB()) {
                        lockM14815puWeUzyhK.unlock();
                        return;
                    }
                    RoomDatabase roomDatabase = InvalidationTracker.this.f14548RSAaYb;
                    if (roomDatabase.f14607qkFVOXoBRSAaY) {
                        SupportSQLiteDatabase writableDatabase = roomDatabase.m14808fZsNJMl().getWritableDatabase();
                        writableDatabase.mo14935qkFVOXoBRSAaY();
                        try {
                            setM14791zyhKqkFVOX = m14791zyhKqkFVOX();
                            writableDatabase.mo14936jtfZsNJMlC();
                            writableDatabase.mo14927XoBRSAaYbLdHgw();
                        } catch (Throwable th) {
                            writableDatabase.mo14927XoBRSAaYbLdHgw();
                            throw th;
                        }
                    } else {
                        setM14791zyhKqkFVOX = m14791zyhKqkFVOX();
                    }
                    lockM14815puWeUzyhK.unlock();
                    if (setM14791zyhKqkFVOX == null || setM14791zyhKqkFVOX.isEmpty()) {
                        return;
                    }
                    synchronized (InvalidationTracker.this.f14549fZsNJMl) {
                        try {
                            Iterator it = InvalidationTracker.this.f14549fZsNJMl.iterator();
                            while (it.hasNext()) {
                                ((ObserverWrapper) ((Map.Entry) it.next()).getValue()).m14799zyhKqkFVOX(setM14791zyhKqkFVOX);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    lockM14815puWeUzyhK.unlock();
                    throw th3;
                }
            } catch (SQLiteException e) {
                e = e;
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
            } catch (IllegalStateException e2) {
                e = e2;
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Set m14791zyhKqkFVOX() {
            HashSet hashSet = new HashSet();
            Cursor cursorM14821OXoBRSAaYbL = InvalidationTracker.this.f14548RSAaYb.m14821OXoBRSAaYbL(new SimpleSQLiteQuery("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (cursorM14821OXoBRSAaYbL.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(cursorM14821OXoBRSAaYbL.getInt(0)));
                } catch (Throwable th) {
                    cursorM14821OXoBRSAaYbL.close();
                    throw th;
                }
            }
            cursorM14821OXoBRSAaYbL.close();
            if (!hashSet.isEmpty()) {
                InvalidationTracker.this.f14556qkFVOXoBRSAaY.mo14945DjtfZsNJMl();
            }
            return hashSet;
        }
    };

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final HashMap f14553zyhKqkFVOX = new HashMap();

    public static class ObservedTableTracker {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean[] f14559EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f14560RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int[] f14561ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long[] f14562zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f14563oBRSAaY;

        public ObservedTableTracker(int i) {
            long[] jArr = new long[i];
            this.f14562zyhKqkFVOX = jArr;
            boolean[] zArr = new boolean[i];
            this.f14559EcrQTnpuWeUzy = zArr;
            this.f14561ixm = new int[i];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m14792EcrQTnpuWeUzy(int... iArr) {
            boolean z;
            synchronized (this) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = this.f14562zyhKqkFVOX;
                        long j = jArr[i];
                        jArr[i] = 1 + j;
                        if (j == 0) {
                            z = true;
                            this.f14560RSAaYb = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14793RSAaYb() {
            synchronized (this) {
                this.f14563oBRSAaY = false;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m14794ixm(int... iArr) {
            boolean z;
            synchronized (this) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = this.f14562zyhKqkFVOX;
                        long j = jArr[i];
                        jArr[i] = j - 1;
                        if (j == 1) {
                            z = true;
                            this.f14560RSAaYb = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int[] m14795zyhKqkFVOX() {
            synchronized (this) {
                try {
                    if (this.f14560RSAaYb && !this.f14563oBRSAaY) {
                        int length = this.f14562zyhKqkFVOX.length;
                        int i = 0;
                        while (true) {
                            int i2 = 1;
                            if (i >= length) {
                                this.f14563oBRSAaY = true;
                                this.f14560RSAaYb = false;
                                return this.f14561ixm;
                            }
                            boolean z = this.f14562zyhKqkFVOX[i] > 0;
                            boolean[] zArr = this.f14559EcrQTnpuWeUzy;
                            if (z != zArr[i]) {
                                int[] iArr = this.f14561ixm;
                                if (!z) {
                                    i2 = 2;
                                }
                                iArr[i] = i2;
                            } else {
                                this.f14561ixm[i] = 0;
                            }
                            zArr[i] = z;
                            i++;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static abstract class Observer {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String[] f14564zyhKqkFVOX;

        public Observer(String[] strArr) {
            this.f14564zyhKqkFVOX = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract void mo14796EcrQTnpuWeUzy(Set set);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean mo14797zyhKqkFVOX() {
            return false;
        }
    }

    public static class ObserverWrapper {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String[] f14565EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Set f14566RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Observer f14567ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int[] f14568zyhKqkFVOX;

        public ObserverWrapper(Observer observer, int[] iArr, String[] strArr) {
            this.f14567ixm = observer;
            this.f14568zyhKqkFVOX = iArr;
            this.f14565EcrQTnpuWeUzy = strArr;
            if (iArr.length != 1) {
                this.f14566RSAaYb = null;
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(strArr[0]);
            this.f14566RSAaYb = Collections.unmodifiableSet(hashSet);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14798EcrQTnpuWeUzy(String[] strArr) {
            Set set = null;
            if (this.f14565EcrQTnpuWeUzy.length == 1) {
                for (String str : strArr) {
                    if (str.equalsIgnoreCase(this.f14565EcrQTnpuWeUzy[0])) {
                        set = this.f14566RSAaYb;
                        break;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str2 : strArr) {
                    for (String str3 : this.f14565EcrQTnpuWeUzy) {
                        if (str3.equalsIgnoreCase(str2)) {
                            hashSet.add(str3);
                            break;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.f14567ixm.mo14796EcrQTnpuWeUzy(set);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14799zyhKqkFVOX(Set set) {
            int length = this.f14568zyhKqkFVOX.length;
            Set hashSet = null;
            for (int i = 0; i < length; i++) {
                if (set.contains(Integer.valueOf(this.f14568zyhKqkFVOX[i]))) {
                    if (length == 1) {
                        hashSet = this.f14566RSAaYb;
                    } else {
                        if (hashSet == null) {
                            hashSet = new HashSet(length);
                        }
                        hashSet.add(this.f14565EcrQTnpuWeUzy[i]);
                    }
                }
            }
            if (hashSet != null) {
                this.f14567ixm.mo14796EcrQTnpuWeUzy(hashSet);
            }
        }
    }

    public static class WeakObserver extends Observer {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final InvalidationTracker f14569EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final WeakReference f14570ixm;

        public WeakObserver(InvalidationTracker invalidationTracker, Observer observer) {
            super(observer.f14564zyhKqkFVOX);
            this.f14569EcrQTnpuWeUzy = invalidationTracker;
            this.f14570ixm = new WeakReference(observer);
        }

        @Override // androidx.room.InvalidationTracker.Observer
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo14796EcrQTnpuWeUzy(Set set) {
            Observer observer = (Observer) this.f14570ixm.get();
            if (observer == null) {
                this.f14569EcrQTnpuWeUzy.m14784puWeUzyhK(this);
            } else {
                observer.mo14796EcrQTnpuWeUzy(set);
            }
        }
    }

    public InvalidationTracker(RoomDatabase roomDatabase, Map map, Map map2, String... strArr) {
        this.f14548RSAaYb = roomDatabase;
        this.f14552puWeUzyhK = new ObservedTableTracker(strArr.length);
        this.f14551ixm = map2;
        this.f14550lCixm = new InvalidationLiveDataContainer(roomDatabase);
        int length = strArr.length;
        this.f14546EcrQTnpuWeUzy = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f14553zyhKqkFVOX.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) map.get(strArr[i]);
            if (str2 != null) {
                this.f14546EcrQTnpuWeUzy[i] = str2.toLowerCase(locale);
            } else {
                this.f14546EcrQTnpuWeUzy[i] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.f14553zyhKqkFVOX.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap map3 = this.f14553zyhKqkFVOX;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m14777ixm(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m14778EcrQTnpuWeUzy(Observer observer) {
        m14785zyhKqkFVOX(new WeakObserver(this, observer));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m14780RSAaYb() {
        if (!this.f14548RSAaYb.m14822zyhKqkFVOX()) {
            return false;
        }
        if (!this.f14555jtfZsNJMlC) {
            this.f14548RSAaYb.m14808fZsNJMl().getWritableDatabase();
        }
        if (this.f14555jtfZsNJMlC) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m14781fZsNJMl(Context context, String str) {
        this.f14554YbLdHgwGPDjtfZsN = new MultiInstanceInvalidationClient(context, str, this, this.f14548RSAaYb.m14817YbLdHgwGPDjtfZsN());
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String[] m14782lCixm(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f14551ixm.containsKey(lowerCase)) {
                hashSet.addAll((Collection) this.f14551ixm.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m14783qkFVOXoB() {
        if (this.f14548RSAaYb.m14822zyhKqkFVOX()) {
            m14787zyhKq(this.f14548RSAaYb.m14808fZsNJMl().getWritableDatabase());
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m14784puWeUzyhK(Observer observer) {
        ObserverWrapper observerWrapper;
        synchronized (this.f14549fZsNJMl) {
            observerWrapper = (ObserverWrapper) this.f14549fZsNJMl.mo1648zyhKq(observer);
        }
        if (observerWrapper == null || !this.f14552puWeUzyhK.m14794ixm(observerWrapper.f14568zyhKqkFVOX)) {
            return;
        }
        m14783qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m14785zyhKqkFVOX(Observer observer) {
        ObserverWrapper observerWrapper;
        String[] strArrM14782lCixm = m14782lCixm(observer.f14564zyhKqkFVOX);
        int[] iArr = new int[strArrM14782lCixm.length];
        int length = strArrM14782lCixm.length;
        for (int i = 0; i < length; i++) {
            Integer num = (Integer) this.f14553zyhKqkFVOX.get(strArrM14782lCixm[i].toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + strArrM14782lCixm[i]);
            }
            iArr[i] = num.intValue();
        }
        ObserverWrapper observerWrapper2 = new ObserverWrapper(observer, iArr, strArrM14782lCixm);
        synchronized (this.f14549fZsNJMl) {
            observerWrapper = (ObserverWrapper) this.f14549fZsNJMl.mo1647qkFVOXoB(observer, observerWrapper2);
        }
        if (observerWrapper == null && this.f14552puWeUzyhK.m14792EcrQTnpuWeUzy(iArr)) {
            m14783qkFVOXoB();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m14786YbLdHgwGPDjtfZsN(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        supportSQLiteDatabase.mo14926EcrQTnpuWeU("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f14546EcrQTnpuWeUzy[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f14545qkFVOXoB) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            m14777ixm(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append("room_table_modification_log");
            sb.append(" SET ");
            sb.append("invalidated");
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append("table_id");
            sb.append(" = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            supportSQLiteDatabase.mo14926EcrQTnpuWeU(sb.toString());
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m14787zyhKq(SupportSQLiteDatabase supportSQLiteDatabase) {
        if (supportSQLiteDatabase.mo14937Cixm()) {
            return;
        }
        while (true) {
            try {
                Lock lockM14815puWeUzyhK = this.f14548RSAaYb.m14815puWeUzyhK();
                lockM14815puWeUzyhK.lock();
                try {
                    int[] iArrM14795zyhKqkFVOX = this.f14552puWeUzyhK.m14795zyhKqkFVOX();
                    if (iArrM14795zyhKqkFVOX == null) {
                        lockM14815puWeUzyhK.unlock();
                        return;
                    }
                    int length = iArrM14795zyhKqkFVOX.length;
                    supportSQLiteDatabase.mo14935qkFVOXoBRSAaY();
                    for (int i = 0; i < length; i++) {
                        try {
                            int i2 = iArrM14795zyhKqkFVOX[i];
                            if (i2 == 1) {
                                m14786YbLdHgwGPDjtfZsN(supportSQLiteDatabase, i);
                            } else if (i2 == 2) {
                                m14779DjtfZs(supportSQLiteDatabase, i);
                            }
                        } catch (Throwable th) {
                            supportSQLiteDatabase.mo14927XoBRSAaYbLdHgw();
                            throw th;
                        }
                    }
                    supportSQLiteDatabase.mo14936jtfZsNJMlC();
                    supportSQLiteDatabase.mo14927XoBRSAaYbLdHgw();
                    this.f14552puWeUzyhK.m14793RSAaYb();
                    lockM14815puWeUzyhK.unlock();
                } catch (Throwable th2) {
                    lockM14815puWeUzyhK.unlock();
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException e) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m14788jtfZsNJMlC(String... strArr) {
        synchronized (this.f14549fZsNJMl) {
            try {
                for (Map.Entry entry : this.f14549fZsNJMl) {
                    if (!((Observer) entry.getKey()).mo14797zyhKqkFVOX()) {
                        ((ObserverWrapper) entry.getValue()).m14798EcrQTnpuWeUzy(strArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m14789qkFVOXoBRSAaY() {
        if (this.f14557oBRSAaY.compareAndSet(false, true)) {
            this.f14548RSAaYb.m14817YbLdHgwGPDjtfZsN().execute(this.f14547DjtfZs);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m14790oBRSAaY(SupportSQLiteDatabase supportSQLiteDatabase) {
        synchronized (this) {
            try {
                if (this.f14555jtfZsNJMlC) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                supportSQLiteDatabase.mo14926EcrQTnpuWeU("PRAGMA temp_store = MEMORY;");
                supportSQLiteDatabase.mo14926EcrQTnpuWeU("PRAGMA recursive_triggers='ON';");
                supportSQLiteDatabase.mo14926EcrQTnpuWeU("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                m14787zyhKq(supportSQLiteDatabase);
                this.f14556qkFVOXoBRSAaY = supportSQLiteDatabase.mo14932ixm("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.f14555jtfZsNJMlC = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m14779DjtfZs(SupportSQLiteDatabase supportSQLiteDatabase, int i) {
        String str = this.f14546EcrQTnpuWeUzy[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f14545qkFVOXoB) {
            sb.setLength(0);
            sb.append(xcsxTCsNzokgj.hNWfJN);
            m14777ixm(sb, str, str2);
            supportSQLiteDatabase.mo14926EcrQTnpuWeU(sb.toString());
        }
    }
}
