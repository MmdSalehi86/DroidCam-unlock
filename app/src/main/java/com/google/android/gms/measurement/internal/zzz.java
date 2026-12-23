package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Long f48902EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzad f48903RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f48904ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public com.google.android.gms.internal.measurement.zzhs f48905zyhKqkFVOX;

    public /* synthetic */ zzz(zzad zzadVar, byte[] bArr) {
        Objects.requireNonNull(zzadVar);
        this.f48903RSAaYb = zzadVar;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzhs m45666zyhKqkFVOX(String str, com.google.android.gms.internal.measurement.zzhs zzhsVar) {
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj;
        String strM42729XoBRSAaYbLdHgw = zzhsVar.m42729XoBRSAaYbLdHgw();
        List listM42724lCixm = zzhsVar.m42724lCixm();
        zzad zzadVar = this.f48903RSAaYb;
        zzpf zzpfVar = zzadVar.f48736EcrQTnpuWeUzy;
        zzpfVar.m45507qkFVOXoBRSAaY();
        Long l = (Long) zzpj.m45554lCixm(zzhsVar, "_eid");
        if (l != null) {
            if (strM42729XoBRSAaYbLdHgw.equals("_ep")) {
                Preconditions.m28484qkFVOXoB(l);
                zzpfVar.m45507qkFVOXoBRSAaY();
                String str2 = (String) zzpj.m45554lCixm(zzhsVar, "_en");
                ?? r7 = 0;
                if (TextUtils.isEmpty(str2)) {
                    zzadVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44908EcrQTnpuWeUzy("Extra parameter without an event name. eventId", l);
                    return null;
                }
                if (this.f48905zyhKqkFVOX == null || this.f48902EcrQTnpuWeUzy == null || l.longValue() != this.f48902EcrQTnpuWeUzy.longValue()) {
                    zzav zzavVarM45481hKqkFVO = zzpfVar.m45481hKqkFVO();
                    zzavVarM45481hKqkFVO.mo44836puWeUzyhK();
                    zzavVarM45481hKqkFVO.m45418fZsNJMl();
                    try {
                        try {
                            cursorRawQuery = zzavVarM45481hKqkFVO.m44718yhKqkFVOXoB().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        pairCreate = Pair.create((com.google.android.gms.internal.measurement.zzhs) ((com.google.android.gms.internal.measurement.zzhr) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzhs.m42723zyhKq(), cursorRawQuery.getBlob(0))).m43395ixm(), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                    } catch (IOException e) {
                                        zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Failed to merge main event. appId, eventId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), l, e);
                                        cursorRawQuery.close();
                                        pairCreate = null;
                                    }
                                    if (pairCreate != null || (obj = pairCreate.first) == null) {
                                        this.f48903RSAaYb.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44910ixm("Extra parameter without existing main event. eventName, eventId", str2, l);
                                        return null;
                                    }
                                    this.f48905zyhKqkFVOX = (com.google.android.gms.internal.measurement.zzhs) obj;
                                    this.f48904ixm = ((Long) pairCreate.second).longValue();
                                    this.f48903RSAaYb.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY();
                                    this.f48902EcrQTnpuWeUzy = (Long) zzpj.m45554lCixm(this.f48905zyhKqkFVOX, "_eid");
                                } else {
                                    zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Main event not found");
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error selecting main event", e);
                                if (cursorRawQuery != null) {
                                }
                                pairCreate = null;
                                if (pairCreate != null) {
                                }
                                this.f48903RSAaYb.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44910ixm("Extra parameter without existing main event. eventName, eventId", str2, l);
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r7 = zzpfVar;
                            if (r7 != 0) {
                                r7.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        cursorRawQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (r7 != 0) {
                            r7.close();
                        }
                        throw th;
                    }
                    cursorRawQuery.close();
                    pairCreate = null;
                    if (pairCreate != null) {
                    }
                    this.f48903RSAaYb.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44910ixm("Extra parameter without existing main event. eventName, eventId", str2, l);
                    return null;
                }
                long j = this.f48904ixm - 1;
                this.f48904ixm = j;
                if (j <= 0) {
                    zzav zzavVarM45481hKqkFVO2 = this.f48903RSAaYb.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                    zzavVarM45481hKqkFVO2.mo44836puWeUzyhK();
                    zzavVarM45481hKqkFVO2.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Clearing complex main event info. appId", str);
                    try {
                        zzavVarM45481hKqkFVO2.m44718yhKqkFVOXoB().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e4) {
                        zzavVarM45481hKqkFVO2.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error clearing complex main event", e4);
                    }
                } else {
                    this.f48903RSAaYb.f48736EcrQTnpuWeUzy.m45481hKqkFVO().m44728EcrQTnpuWeU(str, l, this.f48904ixm, this.f48905zyhKqkFVOX);
                }
                ArrayList arrayList = new ArrayList();
                for (com.google.android.gms.internal.measurement.zzhw zzhwVar : this.f48905zyhKqkFVOX.m42724lCixm()) {
                    this.f48903RSAaYb.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY();
                    if (zzpj.m45562OXoBRSAaYbL(zzhsVar, zzhwVar.m42769EcrQTnpuWeU()) == null) {
                        arrayList.add(zzhwVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.f48903RSAaYb.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44908EcrQTnpuWeUzy("No unique parameters in main event. eventName", str2);
                } else {
                    arrayList.addAll(listM42724lCixm);
                    listM42724lCixm = arrayList;
                }
                strM42729XoBRSAaYbLdHgw = str2;
            } else {
                this.f48902EcrQTnpuWeUzy = l;
                this.f48905zyhKqkFVOX = zzhsVar;
                zzpfVar.m45507qkFVOXoBRSAaY();
                long jLongValue = ((Long) zzpj.m45561xm(zzhsVar, "_epc", 0L)).longValue();
                this.f48904ixm = jLongValue;
                if (jLongValue <= 0) {
                    zzadVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU().m44908EcrQTnpuWeUzy("Complex event with zero extra param count. eventName", strM42729XoBRSAaYbLdHgw);
                } else {
                    zzpfVar.m45481hKqkFVO().m44728EcrQTnpuWeU(str, (Long) Preconditions.m28484qkFVOXoB(l), this.f48904ixm, zzhsVar);
                }
            }
        }
        com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) zzhsVar.m43420zyhKqkFVOX();
        zzhrVar.m42711eUzyhK(strM42729XoBRSAaYbLdHgw);
        zzhrVar.m42707EcrQTnpuWeU();
        zzhrVar.m42704lCixm(listM42724lCixm);
        return (com.google.android.gms.internal.measurement.zzhs) zzhrVar.m43395ixm();
    }
}
