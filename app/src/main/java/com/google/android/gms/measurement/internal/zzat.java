package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.google.android.gms.common.internal.Preconditions;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f47703EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzav f47704ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f47705zyhKqkFVOX;

    public zzat(zzav zzavVar, String str) {
        Objects.requireNonNull(zzavVar);
        this.f47704ixm = zzavVar;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        this.f47705zyhKqkFVOX = str;
        this.f47703EcrQTnpuWeUzy = -1L;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List m44703zyhKqkFVOX() {
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f47704ixm.m44718yhKqkFVOXoB().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", JmghxPSwNM.xCpFuMeVibj, "realtime"}, "app_id = ? and rowid > ?", new String[]{this.f47705zyhKqkFVOX, String.valueOf(this.f47703EcrQTnpuWeUzy)}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(3);
                        boolean z = cursorQuery.getLong(5) == 1;
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j > this.f47703EcrQTnpuWeUzy) {
                            this.f47703EcrQTnpuWeUzy = j;
                        }
                        try {
                            com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzhs.m42723zyhKq(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            zzhrVar.m42711eUzyhK(string);
                            zzhrVar.m42705xb13f1487(cursorQuery.getLong(2));
                            arrayList.add(new zzas(j, j2, z, (com.google.android.gms.internal.measurement.zzhs) zzhrVar.m43395ixm()));
                        } catch (IOException e) {
                            this.f47704ixm.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm(dlDaqGe.NIRe, zzgt.m44916AaYbLdHgwGPDjtfZ(this.f47705zyhKqkFVOX), e);
                        }
                    } while (cursorQuery.moveToNext());
                } else {
                    arrayList = Collections.EMPTY_LIST;
                }
            } catch (SQLiteException e2) {
                this.f47704ixm.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Error querying raw events batch. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(this.f47705zyhKqkFVOX), e2);
            }
            return arrayList;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public zzat(zzav zzavVar, String str, long j) {
        Objects.requireNonNull(zzavVar);
        this.f47704ixm = zzavVar;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        this.f47705zyhKqkFVOX = str;
        this.f47703EcrQTnpuWeUzy = zzavVar.m44763zyhK("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)}, -1L);
    }
}
