package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzi {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzao m42797EcrQTnpuWeUzy(zzje zzjeVar) {
        if (zzjeVar == null) {
            return zzao.f46136zyhKqkFVOX;
        }
        int iM43175sNJMlCixm = zzjeVar.m43175sNJMlCixm() - 1;
        if (iM43175sNJMlCixm == 1) {
            return zzjeVar.m43176Cixm() ? new zzas(zzjeVar.m43173XoBRSAaYbLdHgw()) : zzao.f46133AaYbLdHgwGPDjtfZ;
        }
        if (iM43175sNJMlCixm == 2) {
            return zzjeVar.m43171OXoBRS() ? new zzah(Double.valueOf(zzjeVar.m43170xb13f1487())) : new zzah(null);
        }
        if (iM43175sNJMlCixm == 3) {
            return zzjeVar.m43174eUzyhK() ? new zzaf(Boolean.valueOf(zzjeVar.m43177YbLdHgw())) : new zzaf(null);
        }
        if (iM43175sNJMlCixm != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listM43169lCixm = zzjeVar.m43169lCixm();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM43169lCixm.iterator();
        while (it.hasNext()) {
            arrayList.add(m42797EcrQTnpuWeUzy((zzje) it.next()));
        }
        return new zzap(zzjeVar.m43172EcrQTnpuWeU(), arrayList);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzao m42798zyhKqkFVOX(Object obj) {
        if (obj == null) {
            return zzao.f46135OXoBRSAaYbL;
        }
        if (obj instanceof String) {
            return new zzas((String) obj);
        }
        if (obj instanceof Double) {
            return new zzah((Double) obj);
        }
        if (obj instanceof Long) {
            return new zzah(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new zzah(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new zzaf((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            zzae zzaeVar = new zzae();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzaeVar.m42273DjtfZsNJMl(zzaeVar.m42274RSAaYbLdHgwGP(), m42798zyhKqkFVOX(it.next()));
            }
            return zzaeVar;
        }
        zzal zzalVar = new zzal();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            zzao zzaoVarM42798zyhKqkFVOX = m42798zyhKqkFVOX(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                zzalVar.mo42282jtfZsNJMlC((String) string, zzaoVarM42798zyhKqkFVOX);
            }
        }
        return zzalVar;
    }
}
