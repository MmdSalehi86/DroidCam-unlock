package androidx.work.impl.utils;

import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.model.WorkTypeConverters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class RawQueries {
    private RawQueries() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static SupportSQLiteQuery m16072EcrQTnpuWeUzy(WorkQuery workQuery) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
        List listM15702EcrQTnpuWeUzy = workQuery.m15702EcrQTnpuWeUzy();
        String str = " AND";
        String str2 = " WHERE";
        if (!listM15702EcrQTnpuWeUzy.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(listM15702EcrQTnpuWeUzy.size());
            Iterator it = listM15702EcrQTnpuWeUzy.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(WorkTypeConverters.m16026fZsNJMl((WorkInfo.State) it.next())));
            }
            sb.append(" WHERE");
            sb.append(" state IN (");
            m16073zyhKqkFVOX(sb, arrayList2.size());
            sb.append(")");
            arrayList.addAll(arrayList2);
            str2 = " AND";
        }
        List listM15705zyhKqkFVOX = workQuery.m15705zyhKqkFVOX();
        if (!listM15705zyhKqkFVOX.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(listM15705zyhKqkFVOX.size());
            Iterator it2 = listM15705zyhKqkFVOX.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((UUID) it2.next()).toString());
            }
            sb.append(str2);
            sb.append(" id IN (");
            m16073zyhKqkFVOX(sb, listM15705zyhKqkFVOX.size());
            sb.append(")");
            arrayList.addAll(arrayList3);
            str2 = " AND";
        }
        List listM15704ixm = workQuery.m15704ixm();
        if (listM15704ixm.isEmpty()) {
            str = str2;
        } else {
            sb.append(str2);
            sb.append(" id IN (SELECT work_spec_id FROM worktag WHERE tag IN (");
            m16073zyhKqkFVOX(sb, listM15704ixm.size());
            sb.append("))");
            arrayList.addAll(listM15704ixm);
        }
        List listM15703RSAaYb = workQuery.m15703RSAaYb();
        if (!listM15703RSAaYb.isEmpty()) {
            sb.append(str);
            sb.append(" id IN (SELECT work_spec_id FROM workname WHERE name IN (");
            m16073zyhKqkFVOX(sb, listM15703RSAaYb.size());
            sb.append("))");
            arrayList.addAll(listM15703RSAaYb);
        }
        sb.append(";");
        return new SimpleSQLiteQuery(sb.toString(), arrayList.toArray());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m16073zyhKqkFVOX(StringBuilder sb, int i) {
        if (i <= 0) {
            return;
        }
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",");
            sb.append("?");
        }
    }
}
