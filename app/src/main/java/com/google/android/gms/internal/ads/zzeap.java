package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeap {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int[] f36876EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f36877zyhKqkFVOX;

    public zzeap(long j, int[] iArr) {
        this.f36877zyhKqkFVOX = j;
        this.f36876EcrQTnpuWeUzy = iArr;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgwm m34497zyhKqkFVOX(JsonReader jsonReader) {
        zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
        zzgwj zzgwjVar = new zzgwj();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            zzgwm zzgwmVarM37552EcrQTnpuWeU = zzgwm.m37552EcrQTnpuWeU();
            jsonReader.beginObject();
            zzeap zzeapVar = null;
            Long lValueOf = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (Objects.equals(strNextName, "id")) {
                    lValueOf = Long.valueOf(jsonReader.nextLong());
                } else if (Objects.equals(strNextName, "event_types")) {
                    zzgwj zzgwjVar2 = new zzgwj();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        zzgwjVar2.m37550qkFVOXoBRSAaY(Integer.valueOf(jsonReader.nextInt()));
                    }
                    jsonReader.endArray();
                    zzgwmVarM37552EcrQTnpuWeU = zzgwjVar2.m37547fZsNJMl();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (lValueOf != null && !zzgwmVarM37552EcrQTnpuWeU.isEmpty()) {
                long jLongValue = lValueOf.longValue();
                int[] iArr = new int[zzgwmVarM37552EcrQTnpuWeU.size()];
                for (int i = 0; i < zzgwmVarM37552EcrQTnpuWeU.size(); i++) {
                    iArr[i] = ((Integer) zzgwmVarM37552EcrQTnpuWeU.get(i)).intValue();
                }
                zzeapVar = new zzeap(jLongValue, iArr);
            }
            if (zzeapVar != null) {
                zzgwjVar.m37550qkFVOXoBRSAaY(zzeapVar);
            }
        }
        jsonReader.endArray();
        return zzgwjVar.m37547fZsNJMl();
    }
}
