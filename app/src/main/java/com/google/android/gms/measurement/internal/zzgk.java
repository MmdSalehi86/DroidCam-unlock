package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgk extends zzg {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String[] f48026oBRSAaY = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f48027RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgi f48028ixm;

    public zzgk(zzib zzibVar) {
        super(zzibVar);
        Context contextMo45158oBRSAaY = this.f48345zyhKqkFVOX.mo45158oBRSAaY();
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        this.f48028ixm = new zzgi(this, contextMo45158oBRSAaY, "google_app_measurement_local.db");
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m44886EcrQTnpuWeU(zzbg zzbgVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzbh.m44822zyhKqkFVOX(zzbgVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return m44892EcrQTnpuWeUz(0, bArrMarshall);
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44911zyhKqkFVOX("Event is too long for local database. Sending event directly to service");
        return false;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m44887lCixm() {
        return m44892EcrQTnpuWeUz(3, new byte[0]);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final SQLiteDatabase m44888sNJMlCixm() {
        if (this.f48027RSAaYb) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f48028ixm.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f48027RSAaYb = true;
        return null;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m44889DjtfZsNJMl(zzbe zzbeVar) {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        byte[] bArrM45651Cixm = zzibVar.m45152LdHgwGPDjtfZsNJM().m45651Cixm(zzbeVar);
        if (bArrM45651Cixm == null) {
            zzibVar.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44911zyhKqkFVOX("Null default event parameters; not writing to database");
            return false;
        }
        if (bArrM45651Cixm.length <= 131072) {
            return m44892EcrQTnpuWeUz(4, bArrM45651Cixm);
        }
        zzibVar.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44911zyhKqkFVOX("Default event parameters too long for local database. Sending directly to service");
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m44890RSAaYbLdHgwGP() {
        int iDelete;
        mo44836puWeUzyhK();
        try {
            SQLiteDatabase sQLiteDatabaseM44888sNJMlCixm = m44888sNJMlCixm();
            if (sQLiteDatabaseM44888sNJMlCixm == null || (iDelete = sQLiteDatabaseM44888sNJMlCixm.delete("messages", null, null)) <= 0) {
                return;
            }
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error resetting local analytics data. error", e);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo44867qkFVOXoB() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0193  */
    /* JADX WARN: Code duplicated, block: B:107:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0131 A[Catch: all -> 0x0164, TryCatch #1 {all -> 0x0164, blocks: (B:30:0x008d, B:32:0x0093, B:43:0x00b3, B:45:0x00d7, B:47:0x00e1, B:49:0x00e9, B:59:0x0103, B:73:0x012b, B:75:0x0131, B:76:0x0134, B:93:0x016b, B:83:0x0154), top: B:107:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:86:0x015b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0160 A[PHI: r8 r10 r17
  0x0160: PHI (r8v5 int) = (r8v3 int), (r8v3 int), (r8v6 int) binds: [B:79:0x014c, B:96:0x0182, B:87:0x015e] A[DONT_GENERATE, DONT_INLINE]
  0x0160: PHI (r10v8 android.database.sqlite.SQLiteDatabase) = 
  (r10v6 android.database.sqlite.SQLiteDatabase)
  (r10v7 android.database.sqlite.SQLiteDatabase)
  (r10v9 android.database.sqlite.SQLiteDatabase)
 binds: [B:79:0x014c, B:96:0x0182, B:87:0x015e] A[DONT_GENERATE, DONT_INLINE]
  0x0160: PHI (r17v7 boolean) = (r17v4 boolean), (r17v5 boolean), (r17v8 boolean) binds: [B:79:0x014c, B:96:0x0182, B:87:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x017f  */
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean m44892EcrQTnpuWeUz(int i, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM44888sNJMlCixm;
        boolean z;
        boolean z2;
        Cursor cursorRawQuery;
        mo44836puWeUzyhK();
        boolean z3 = false;
        z3 = false;
        if (!this.f48027RSAaYb) {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzal zzalVarM45141sNJMlCixm = zzibVar.m45141sNJMlCixm();
            zzfw zzfwVar = zzfx.f47900lCixm;
            Cursor cursor = null;
            cursor = null;
            zzr zzrVarM44879RSAaYbLdHgwGP = zzalVarM45141sNJMlCixm.m44673EcrQTnpuWeU(null, zzfwVar) ? this.f48345zyhKqkFVOX.m45142OXoBRSAa().m44879RSAaYbLdHgwGP(null) : null;
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i));
            contentValues.put("entry", bArr);
            if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfwVar) && zzrVarM44879RSAaYbLdHgwGP != null) {
                contentValues.put("app_version", zzrVarM44879RSAaYbLdHgwGP.f48865VOXoBRSAa);
                contentValues.put("app_version_int", Long.valueOf(zzrVarM44879RSAaYbLdHgwGP.f48864EcrQTnpuWeU));
            }
            zzibVar.m45141sNJMlCixm();
            int i2 = 0;
            int i3 = 5;
            for (int i4 = 5; i2 < i4; i4 = 5) {
                try {
                    sQLiteDatabaseM44888sNJMlCixm = m44888sNJMlCixm();
                    if (sQLiteDatabaseM44888sNJMlCixm == null) {
                        this.f48027RSAaYb = true;
                    } else {
                        try {
                            sQLiteDatabaseM44888sNJMlCixm.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseM44888sNJMlCixm.rawQuery("select count(1) from messages", null);
                            long j = 0;
                            if (cursorRawQuery != null) {
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        j = cursorRawQuery.getLong(z3 ? 1 : 0);
                                    }
                                } catch (SQLiteDatabaseLockedException unused) {
                                    z = z3 ? 1 : 0;
                                    SystemClock.sleep(i3);
                                    i3 += 20;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                        sQLiteDatabaseM44888sNJMlCixm.close();
                                    }
                                    i2++;
                                    z3 = z;
                                } catch (SQLiteFullException e) {
                                    e = e;
                                    z = z3 ? 1 : 0;
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error writing entry; local database full", e);
                                    this.f48027RSAaYb = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                        sQLiteDatabaseM44888sNJMlCixm.close();
                                    }
                                    i2++;
                                    z3 = z;
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                    if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                        try {
                                            if (sQLiteDatabaseM44888sNJMlCixm.inTransaction()) {
                                                sQLiteDatabaseM44888sNJMlCixm.endTransaction();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                                sQLiteDatabaseM44888sNJMlCixm.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error writing entry to local database", e);
                                    this.f48027RSAaYb = z2;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                        sQLiteDatabaseM44888sNJMlCixm.close();
                                    }
                                    i2++;
                                    z3 = z;
                                }
                            }
                            if (j >= 100000) {
                                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Data loss, local db full");
                                long j2 = 100001 - j;
                                long jDelete = sQLiteDatabaseM44888sNJMlCixm.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                if (jDelete != j2) {
                                    zzgr zzgrVarM44924RSAaYbLdHgwGP = zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP();
                                    z = z3 ? 1 : 0;
                                    try {
                                        try {
                                            z2 = true;
                                            try {
                                                zzgrVarM44924RSAaYbLdHgwGP.m44909RSAaYb("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                            } catch (SQLiteFullException e3) {
                                                e = e3;
                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error writing entry; local database full", e);
                                                this.f48027RSAaYb = true;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                                    sQLiteDatabaseM44888sNJMlCixm.close();
                                                }
                                                i2++;
                                                z3 = z;
                                            } catch (SQLiteException e4) {
                                                e = e4;
                                                if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                                    if (sQLiteDatabaseM44888sNJMlCixm.inTransaction()) {
                                                        sQLiteDatabaseM44888sNJMlCixm.endTransaction();
                                                    }
                                                }
                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error writing entry to local database", e);
                                                this.f48027RSAaYb = z2;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                                    sQLiteDatabaseM44888sNJMlCixm.close();
                                                }
                                                i2++;
                                                z3 = z;
                                            }
                                        } catch (SQLiteDatabaseLockedException unused2) {
                                            SystemClock.sleep(i3);
                                            i3 += 20;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                                sQLiteDatabaseM44888sNJMlCixm.close();
                                            }
                                            i2++;
                                            z3 = z;
                                        }
                                    } catch (SQLiteFullException e5) {
                                        e = e5;
                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error writing entry; local database full", e);
                                        this.f48027RSAaYb = true;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                            sQLiteDatabaseM44888sNJMlCixm.close();
                                        }
                                        i2++;
                                        z3 = z;
                                    } catch (SQLiteException e6) {
                                        e = e6;
                                        z2 = true;
                                        if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                            if (sQLiteDatabaseM44888sNJMlCixm.inTransaction()) {
                                                sQLiteDatabaseM44888sNJMlCixm.endTransaction();
                                            }
                                        }
                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error writing entry to local database", e);
                                        this.f48027RSAaYb = z2;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                            sQLiteDatabaseM44888sNJMlCixm.close();
                                        }
                                        i2++;
                                        z3 = z;
                                    }
                                } else {
                                    z = z3 ? 1 : 0;
                                    z2 = true;
                                }
                            } else {
                                z = z3 ? 1 : 0;
                                z2 = true;
                            }
                            sQLiteDatabaseM44888sNJMlCixm.insertOrThrow("messages", null, contentValues);
                            sQLiteDatabaseM44888sNJMlCixm.setTransactionSuccessful();
                            sQLiteDatabaseM44888sNJMlCixm.endTransaction();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabaseM44888sNJMlCixm.close();
                            return z2;
                        } catch (SQLiteDatabaseLockedException unused3) {
                            z = z3 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteFullException e7) {
                            e = e7;
                            z = z3 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteException e8) {
                            e = e8;
                            z = z3 ? 1 : 0;
                            z2 = true;
                            cursorRawQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                sQLiteDatabaseM44888sNJMlCixm.close();
                            }
                            throw th;
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused4) {
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseM44888sNJMlCixm = null;
                    cursorRawQuery = null;
                } catch (SQLiteFullException e9) {
                    e = e9;
                    z = z3 ? 1 : 0;
                    sQLiteDatabaseM44888sNJMlCixm = null;
                    cursorRawQuery = null;
                } catch (SQLiteException e10) {
                    e = e10;
                    z = z3 ? 1 : 0;
                    z2 = true;
                    sQLiteDatabaseM44888sNJMlCixm = null;
                    cursorRawQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabaseM44888sNJMlCixm = null;
                }
            }
            boolean z4 = z3 ? 1 : 0;
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Failed to write entry to local database");
            return z4;
        }
        return z3;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean m44893AaYbLdHgwGPDjtfZ() {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        Context contextMo45158oBRSAaY = zzibVar.mo45158oBRSAaY();
        zzibVar.m45141sNJMlCixm();
        return contextMo45158oBRSAaY.getDatabasePath("google_app_measurement_local.db").exists();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0068 A[PHI: r4
  0x0068: PHI (r4v4 int) = (r4v2 int), (r4v1 int), (r4v1 int) binds: [B:28:0x0066, B:25:0x005f, B:32:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m44894xm() {
        mo44836puWeUzyhK();
        if (!this.f48027RSAaYb && m44893AaYbLdHgwGPDjtfZ()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseM44888sNJMlCixm = m44888sNJMlCixm();
                            if (sQLiteDatabaseM44888sNJMlCixm != null) {
                                sQLiteDatabaseM44888sNJMlCixm.beginTransaction();
                                sQLiteDatabaseM44888sNJMlCixm.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseM44888sNJMlCixm.setTransactionSuccessful();
                                sQLiteDatabaseM44888sNJMlCixm.endTransaction();
                                sQLiteDatabaseM44888sNJMlCixm.close();
                                return true;
                            }
                            this.f48027RSAaYb = true;
                        } catch (SQLiteFullException e) {
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error deleting app launch break from local database", e);
                            this.f48027RSAaYb = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteException e2) {
                        if (0 != 0) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                                throw th;
                            }
                        }
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error deleting app launch break from local database", e2);
                        this.f48027RSAaYb = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i);
                    i += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m44895OXoBRSAaYbL(zzah zzahVar) {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        byte[] bArrM45651Cixm = zzibVar.m45152LdHgwGPDjtfZsNJM().m45651Cixm(zzahVar);
        if (bArrM45651Cixm.length <= 131072) {
            return m44892EcrQTnpuWeUz(2, bArrM45651Cixm);
        }
        zzibVar.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44911zyhKqkFVOX("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m44896zyhKqkFVOX(zzpk zzpkVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzpl.m45588zyhKqkFVOX(zzpkVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return m44892EcrQTnpuWeUz(1, bArrMarshall);
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44911zyhKqkFVOX("User property too long for local database. Sending directly to service");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0336 A[Catch: all -> 0x036b, TryCatch #6 {all -> 0x036b, blocks: (B:38:0x00df, B:40:0x00e5, B:42:0x00f8, B:44:0x00fe, B:56:0x0135, B:61:0x014d, B:63:0x0152, B:181:0x0330, B:183:0x0336, B:184:0x0339, B:191:0x035b, B:201:0x0377, B:78:0x0187, B:79:0x018a, B:77:0x0183, B:87:0x019d, B:89:0x01b1, B:96:0x01cc, B:97:0x01d5, B:98:0x01d8, B:94:0x01c6, B:101:0x01dc, B:105:0x01f2, B:119:0x0219, B:120:0x0223, B:121:0x0226, B:117:0x0213, B:124:0x022c, B:128:0x0240, B:142:0x0265, B:144:0x026f, B:145:0x0272, B:140:0x025f, B:148:0x0277, B:149:0x0287, B:156:0x02c6, B:158:0x02e3, B:159:0x02f2), top: B:224:0x0330 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x034b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0362  */
    /* JADX WARN: Code duplicated, block: B:196:0x0367 A[PHI: r6 r11 r13 r17 r19 r21
  0x0367: PHI (r6v14 int) = (r6v7 int), (r6v10 int), (r6v15 int) binds: [B:187:0x034e, B:204:0x038c, B:195:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x0367: PHI (r11v3 int) = (r11v1 int), (r11v1 int), (r11v4 int) binds: [B:187:0x034e, B:204:0x038c, B:195:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x0367: PHI (r13v9 ??) = (r13v5 ??), (r13v7 ??), (r13v10 ??) binds: [B:187:0x034e, B:204:0x038c, B:195:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x0367: PHI (r17v8 java.lang.String) = (r17v3 java.lang.String), (r17v5 java.lang.String), (r17v9 java.lang.String) binds: [B:187:0x034e, B:204:0x038c, B:195:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x0367: PHI (r19v8 java.lang.String) = (r19v3 java.lang.String), (r19v5 java.lang.String), (r19v9 java.lang.String) binds: [B:187:0x034e, B:204:0x038c, B:195:0x0365] A[DONT_GENERATE, DONT_INLINE]
  0x0367: PHI (r21v8 java.lang.String) = (r21v3 java.lang.String), (r21v5 java.lang.String), (r21v9 java.lang.String) binds: [B:187:0x034e, B:204:0x038c, B:195:0x0365] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x0389  */
    /* JADX WARN: Code duplicated, block: B:208:0x039e  */
    /* JADX WARN: Code duplicated, block: B:210:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:224:0x0330 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x038f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [android.database.sqlite.SQLiteClosable, android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [android.database.sqlite.SQLiteClosable] */
    /* JADX WARN: Type inference failed for: r13v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [android.database.sqlite.SQLiteClosable] */
    /* JADX WARN: Type inference failed for: r15v5, types: [com.google.android.gms.measurement.internal.zzal] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r17v43 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final List m44891ixm(int i) {
        Cursor cursor;
        ?? r13;
        ?? M44888sNJMlCixm;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        long j;
        ?? r17;
        ?? r16;
        long j2;
        String string;
        zzib zzibVar;
        int i2;
        int i3;
        zzbe zzbeVarCreateFromParcel;
        zzah zzahVarCreateFromParcel;
        zzpk zzpkVarCreateFromParcel;
        String str = "entry";
        String str2 = "type";
        String str3 = "rowid";
        mo44836puWeUzyhK();
        ?? r6 = 0;
        if (this.f48027RSAaYb) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!m44893AaYbLdHgwGPDjtfZ()) {
            return arrayList;
        }
        int i4 = 0;
        int i5 = 5;
        int i6 = 0;
        for (int i7 = 5; i6 < i7; i7 = 5) {
            try {
                M44888sNJMlCixm = m44888sNJMlCixm();
                try {
                    if (M44888sNJMlCixm == 0) {
                        this.f48027RSAaYb = true;
                        return r6;
                    }
                    try {
                        M44888sNJMlCixm.beginTransaction();
                        try {
                            cursorQuery2 = M44888sNJMlCixm.query(WjRk.IzSnNUvfLvvtHWv, new String[]{str3}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                            try {
                                long j3 = -1;
                                if (cursorQuery2.moveToFirst()) {
                                    j = cursorQuery2.getLong(i4);
                                    cursorQuery2.close();
                                } else {
                                    cursorQuery2.close();
                                    j = -1;
                                }
                                if (j != -1) {
                                    String[] strArr = new String[1];
                                    strArr[i4] = String.valueOf(j);
                                    r16 = "rowid<?";
                                    r17 = strArr;
                                } else {
                                    ?? r18 = r6;
                                    r17 = r18;
                                    r16 = r18;
                                }
                                String[] strArr2 = {str3, str2, str};
                                zzib zzibVar2 = this.f48345zyhKqkFVOX;
                                ?? M45141sNJMlCixm = zzibVar2.m45141sNJMlCixm();
                                int i8 = 1;
                                zzfw zzfwVar = zzfx.f47900lCixm;
                                boolean zM44673EcrQTnpuWeU = M45141sNJMlCixm.m44673EcrQTnpuWeU(r6, zzfwVar);
                                int i9 = 4;
                                int i10 = 3;
                                int i11 = 2;
                                if (zM44673EcrQTnpuWeU) {
                                    strArr2 = new String[i7];
                                    strArr2[i4] = str3;
                                    strArr2[1] = str2;
                                    strArr2[2] = str;
                                    strArr2[3] = "app_version";
                                    strArr2[4] = "app_version_int";
                                }
                                String[] strArr3 = strArr2;
                                zzib zzibVar3 = zzibVar2;
                                cursorQuery = M44888sNJMlCixm.query("messages", strArr3, r16, r17, null, null, "rowid asc", Integer.toString(100));
                                while (cursorQuery.moveToNext()) {
                                    try {
                                        j3 = cursorQuery.getLong(i4);
                                        int i12 = cursorQuery.getInt(i8);
                                        byte[] blob = cursorQuery.getBlob(i11);
                                        try {
                                            if (zzibVar3.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfwVar)) {
                                                string = cursorQuery.getString(i10);
                                                j2 = cursorQuery.getLong(i9);
                                            } else {
                                                j2 = 0;
                                                string = null;
                                            }
                                            String str4 = str;
                                            long j4 = j2;
                                            str2 = str2;
                                            if (i12 == 0) {
                                                try {
                                                    Parcel parcelObtain = Parcel.obtain();
                                                    zzibVar = zzibVar3;
                                                    try {
                                                        str3 = str3;
                                                        try {
                                                            try {
                                                                parcelObtain.unmarshall(blob, 0, blob.length);
                                                                parcelObtain.setDataPosition(0);
                                                                zzbg zzbgVarCreateFromParcel = zzbg.CREATOR.createFromParcel(parcelObtain);
                                                                try {
                                                                    parcelObtain.recycle();
                                                                    if (zzbgVarCreateFromParcel != null) {
                                                                        arrayList.add(new zzgj(zzbgVarCreateFromParcel, string, j4));
                                                                    }
                                                                    str = str4;
                                                                    i3 = 2;
                                                                    i2 = 3;
                                                                    i4 = 0;
                                                                } catch (SQLiteDatabaseLockedException unused) {
                                                                    str = str4;
                                                                    i4 = 0;
                                                                    SystemClock.sleep(i5);
                                                                    i5 += 20;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    if (M44888sNJMlCixm != 0) {
                                                                        M44888sNJMlCixm.close();
                                                                    }
                                                                    i6++;
                                                                    i4 = i4;
                                                                    str = str;
                                                                    str2 = str2;
                                                                    str3 = str3;
                                                                    r6 = 0;
                                                                } catch (SQLiteFullException e) {
                                                                    e = e;
                                                                    str = str4;
                                                                    i4 = 0;
                                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error reading entries from local database", e);
                                                                    this.f48027RSAaYb = true;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    if (M44888sNJMlCixm != 0) {
                                                                        M44888sNJMlCixm.close();
                                                                    }
                                                                    i6++;
                                                                    i4 = i4;
                                                                    str = str;
                                                                    str2 = str2;
                                                                    str3 = str3;
                                                                    r6 = 0;
                                                                } catch (SQLiteException e2) {
                                                                    e = e2;
                                                                    str = str4;
                                                                    i4 = 0;
                                                                    if (M44888sNJMlCixm != 0) {
                                                                        try {
                                                                            if (M44888sNJMlCixm.inTransaction()) {
                                                                                M44888sNJMlCixm.endTransaction();
                                                                            }
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            cursor = cursorQuery;
                                                                            r13 = M44888sNJMlCixm;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                            }
                                                                            if (r13 != 0) {
                                                                                r13.close();
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error reading entries from local database", e);
                                                                    this.f48027RSAaYb = true;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    if (M44888sNJMlCixm != 0) {
                                                                        M44888sNJMlCixm.close();
                                                                    }
                                                                    i6++;
                                                                    i4 = i4;
                                                                    str = str;
                                                                    str2 = str2;
                                                                    str3 = str3;
                                                                    r6 = 0;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                parcelObtain.recycle();
                                                                throw th;
                                                            }
                                                        } catch (SafeParcelReader.ParseException unused2) {
                                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load event from local database");
                                                            parcelObtain.recycle();
                                                        }
                                                    } catch (SafeParcelReader.ParseException unused3) {
                                                        str3 = str3;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                } catch (SQLiteDatabaseLockedException unused4) {
                                                    str3 = str3;
                                                } catch (SQLiteFullException e3) {
                                                    e = e3;
                                                    str3 = str3;
                                                } catch (SQLiteException e4) {
                                                    e = e4;
                                                    str3 = str3;
                                                }
                                            } else {
                                                zzibVar = zzibVar3;
                                                str3 = str3;
                                                if (i12 == 1) {
                                                    Parcel parcelObtain2 = Parcel.obtain();
                                                    try {
                                                        try {
                                                            parcelObtain2.unmarshall(blob, 0, blob.length);
                                                            parcelObtain2.setDataPosition(0);
                                                            zzpkVarCreateFromParcel = zzpk.CREATOR.createFromParcel(parcelObtain2);
                                                            parcelObtain2.recycle();
                                                        } catch (Throwable th4) {
                                                            parcelObtain2.recycle();
                                                            throw th4;
                                                        }
                                                    } catch (SafeParcelReader.ParseException unused5) {
                                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load user property from local database");
                                                        parcelObtain2.recycle();
                                                        zzpkVarCreateFromParcel = null;
                                                    }
                                                    if (zzpkVarCreateFromParcel != null) {
                                                        arrayList.add(new zzgj(zzpkVarCreateFromParcel, string, j4));
                                                    }
                                                    str = str4;
                                                    i3 = 2;
                                                    i2 = 3;
                                                    i4 = 0;
                                                } else {
                                                    i3 = 2;
                                                    if (i12 == 2) {
                                                        Parcel parcelObtain3 = Parcel.obtain();
                                                        try {
                                                            str = str4;
                                                            try {
                                                                try {
                                                                    parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                    parcelObtain3.setDataPosition(0);
                                                                    zzahVarCreateFromParcel = zzah.CREATOR.createFromParcel(parcelObtain3);
                                                                    try {
                                                                        parcelObtain3.recycle();
                                                                        if (zzahVarCreateFromParcel != null) {
                                                                            arrayList.add(new zzgj(zzahVarCreateFromParcel, string, j4));
                                                                        }
                                                                        i2 = 3;
                                                                        i4 = 0;
                                                                    } catch (SQLiteDatabaseLockedException unused6) {
                                                                        i4 = 0;
                                                                        SystemClock.sleep(i5);
                                                                        i5 += 20;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (M44888sNJMlCixm != 0) {
                                                                            M44888sNJMlCixm.close();
                                                                        }
                                                                        i6++;
                                                                        i4 = i4;
                                                                        str = str;
                                                                        str2 = str2;
                                                                        str3 = str3;
                                                                        r6 = 0;
                                                                    } catch (SQLiteFullException e5) {
                                                                        e = e5;
                                                                        i4 = 0;
                                                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error reading entries from local database", e);
                                                                        this.f48027RSAaYb = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (M44888sNJMlCixm != 0) {
                                                                            M44888sNJMlCixm.close();
                                                                        }
                                                                        i6++;
                                                                        i4 = i4;
                                                                        str = str;
                                                                        str2 = str2;
                                                                        str3 = str3;
                                                                        r6 = 0;
                                                                    } catch (SQLiteException e6) {
                                                                        e = e6;
                                                                        i4 = 0;
                                                                        if (M44888sNJMlCixm != 0) {
                                                                            if (M44888sNJMlCixm.inTransaction()) {
                                                                                M44888sNJMlCixm.endTransaction();
                                                                            }
                                                                        }
                                                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error reading entries from local database", e);
                                                                        this.f48027RSAaYb = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (M44888sNJMlCixm != 0) {
                                                                            M44888sNJMlCixm.close();
                                                                        }
                                                                        i6++;
                                                                        i4 = i4;
                                                                        str = str;
                                                                        str2 = str2;
                                                                        str3 = str3;
                                                                        r6 = 0;
                                                                    }
                                                                } catch (SafeParcelReader.ParseException unused7) {
                                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load conditional user property from local database");
                                                                    parcelObtain3.recycle();
                                                                    zzahVarCreateFromParcel = null;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                parcelObtain3.recycle();
                                                                throw th;
                                                            }
                                                        } catch (SafeParcelReader.ParseException unused8) {
                                                            str = str4;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            str = str4;
                                                        }
                                                    } else {
                                                        str = str4;
                                                        if (i12 == 4) {
                                                            Parcel parcelObtain4 = Parcel.obtain();
                                                            try {
                                                                i4 = 0;
                                                                try {
                                                                    try {
                                                                        parcelObtain4.unmarshall(blob, 0, blob.length);
                                                                        parcelObtain4.setDataPosition(0);
                                                                        zzbeVarCreateFromParcel = zzbe.CREATOR.createFromParcel(parcelObtain4);
                                                                        try {
                                                                            parcelObtain4.recycle();
                                                                            if (zzbeVarCreateFromParcel != null) {
                                                                                arrayList.add(new zzgj(zzbeVarCreateFromParcel, string, j4));
                                                                            }
                                                                            i2 = 3;
                                                                        } catch (SQLiteDatabaseLockedException unused9) {
                                                                            SystemClock.sleep(i5);
                                                                            i5 += 20;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            if (M44888sNJMlCixm != 0) {
                                                                                M44888sNJMlCixm.close();
                                                                            }
                                                                            i6++;
                                                                            i4 = i4;
                                                                            str = str;
                                                                            str2 = str2;
                                                                            str3 = str3;
                                                                            r6 = 0;
                                                                        } catch (SQLiteFullException e7) {
                                                                            e = e7;
                                                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error reading entries from local database", e);
                                                                            this.f48027RSAaYb = true;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            if (M44888sNJMlCixm != 0) {
                                                                                M44888sNJMlCixm.close();
                                                                            }
                                                                            i6++;
                                                                            i4 = i4;
                                                                            str = str;
                                                                            str2 = str2;
                                                                            str3 = str3;
                                                                            r6 = 0;
                                                                        } catch (SQLiteException e8) {
                                                                            e = e8;
                                                                            if (M44888sNJMlCixm != 0) {
                                                                                if (M44888sNJMlCixm.inTransaction()) {
                                                                                    M44888sNJMlCixm.endTransaction();
                                                                                }
                                                                            }
                                                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error reading entries from local database", e);
                                                                            this.f48027RSAaYb = true;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            if (M44888sNJMlCixm != 0) {
                                                                                M44888sNJMlCixm.close();
                                                                            }
                                                                            i6++;
                                                                            i4 = i4;
                                                                            str = str;
                                                                            str2 = str2;
                                                                            str3 = str3;
                                                                            r6 = 0;
                                                                        }
                                                                    } catch (SafeParcelReader.ParseException unused10) {
                                                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load default event parameters from local database");
                                                                        parcelObtain4.recycle();
                                                                        zzbeVarCreateFromParcel = null;
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    parcelObtain4.recycle();
                                                                    throw th;
                                                                }
                                                            } catch (SafeParcelReader.ParseException unused11) {
                                                                i4 = 0;
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                            }
                                                        } else {
                                                            i2 = 3;
                                                            i4 = 0;
                                                            if (i12 == 3) {
                                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Skipping app launch break");
                                                            } else {
                                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Unknown record type in local database");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i10 = i2;
                                            i4 = i4;
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                            i8 = 1;
                                            i9 = 4;
                                            i11 = i3;
                                            zzibVar3 = zzibVar;
                                        } catch (SQLiteDatabaseLockedException unused12) {
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                        } catch (SQLiteFullException e9) {
                                            e = e9;
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                        } catch (SQLiteException e10) {
                                            e = e10;
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused13) {
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        i4 = i4;
                                    } catch (SQLiteFullException e11) {
                                        e = e11;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        i4 = i4;
                                    } catch (SQLiteException e12) {
                                        e = e12;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        i4 = i4;
                                    }
                                }
                                if (M44888sNJMlCixm.delete("messages", "rowid <= ?", new String[]{Long.toString(j3)}) < arrayList.size()) {
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Fewer entries removed from local database than expected");
                                }
                                M44888sNJMlCixm.setTransactionSuccessful();
                                M44888sNJMlCixm.endTransaction();
                                cursorQuery.close();
                                M44888sNJMlCixm.close();
                                return arrayList;
                            } catch (Throwable th9) {
                                th = th9;
                                if (cursorQuery2 != null) {
                                    try {
                                        cursorQuery2.close();
                                    } catch (SQLiteDatabaseLockedException unused14) {
                                        cursorQuery = null;
                                        SystemClock.sleep(i5);
                                        i5 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (M44888sNJMlCixm != 0) {
                                            M44888sNJMlCixm.close();
                                        }
                                        i6++;
                                        i4 = i4;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        r6 = 0;
                                    } catch (SQLiteFullException e13) {
                                        e = e13;
                                        M44888sNJMlCixm = M44888sNJMlCixm;
                                        cursorQuery = null;
                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error reading entries from local database", e);
                                        this.f48027RSAaYb = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (M44888sNJMlCixm != 0) {
                                            M44888sNJMlCixm.close();
                                        }
                                        i6++;
                                        i4 = i4;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        r6 = 0;
                                    } catch (SQLiteException e14) {
                                        e = e14;
                                        M44888sNJMlCixm = M44888sNJMlCixm;
                                        cursorQuery = null;
                                        if (M44888sNJMlCixm != 0) {
                                            if (M44888sNJMlCixm.inTransaction()) {
                                                M44888sNJMlCixm.endTransaction();
                                            }
                                        }
                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error reading entries from local database", e);
                                        this.f48027RSAaYb = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (M44888sNJMlCixm != 0) {
                                            M44888sNJMlCixm.close();
                                        }
                                        i6++;
                                        i4 = i4;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        r6 = 0;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            cursorQuery2 = null;
                        }
                    } catch (SQLiteDatabaseLockedException unused15) {
                        str = str;
                        str2 = str2;
                        str3 = str3;
                        i4 = i4;
                    } catch (SQLiteFullException e15) {
                        e = e15;
                        str = str;
                        str2 = str2;
                        str3 = str3;
                        i4 = i4;
                        M44888sNJMlCixm = M44888sNJMlCixm;
                    } catch (SQLiteException e16) {
                        e = e16;
                        str = str;
                        str2 = str2;
                        str3 = str3;
                        i4 = i4;
                        M44888sNJMlCixm = M44888sNJMlCixm;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    cursor = null;
                    r13 = M44888sNJMlCixm;
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (r13 != 0) {
                        r13.close();
                    }
                    throw th;
                }
            } catch (SQLiteDatabaseLockedException unused16) {
                str = str;
                str2 = str2;
                str3 = str3;
                i4 = i4;
                M44888sNJMlCixm = 0;
            } catch (SQLiteFullException e17) {
                e = e17;
                str = str;
                str2 = str2;
                str3 = str3;
                i4 = i4;
                M44888sNJMlCixm = 0;
            } catch (SQLiteException e18) {
                e = e18;
                str = str;
                str2 = str2;
                str3 = str3;
                i4 = i4;
                M44888sNJMlCixm = 0;
            } catch (Throwable th12) {
                th = th12;
                cursor = null;
                r13 = 0;
            }
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Failed to read events from database in reasonable time");
        return null;
    }
}
