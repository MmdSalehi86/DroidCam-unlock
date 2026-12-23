package com.inmobi.media;

import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoWcdma;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class S2 {
    public String a;
    public int b;
    public int c;

    public S2() {
    }

    public static String a(String str, int i, int i2, int i3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "mcc");
        return str + "#" + i + "#" + i2 + "#" + i3;
    }

    public S2(CellInfo cellInfo, String str, String str2, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "mcc");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "mnc");
        if (cellInfo instanceof CellInfoGsm) {
            this.c = i;
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            this.b = cellInfoGsm.getCellSignalStrength().getDbm();
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(cellIdentity, "getCellIdentity(...)");
            this.a = a(str, str2, cellIdentity.getLac(), cellIdentity.getCid(), -1, Integer.MAX_VALUE);
            return;
        }
        if (cellInfo instanceof CellInfoCdma) {
            this.c = i;
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            this.b = cellInfoCdma.getCellSignalStrength().getDbm();
            CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(cellIdentity2, "getCellIdentity(...)");
            this.a = a(str, cellIdentity2.getSystemId(), cellIdentity2.getNetworkId(), cellIdentity2.getBasestationId());
            return;
        }
        if (cellInfo instanceof CellInfoWcdma) {
            this.c = i;
            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
            this.b = cellInfoWcdma.getCellSignalStrength().getDbm();
            CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(cellIdentity3, "getCellIdentity(...)");
            this.a = a(str, str2, cellIdentity3.getLac(), cellIdentity3.getCid(), cellIdentity3.getPsc(), Integer.MAX_VALUE);
        }
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "mcc");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "mnc");
        Object objValueOf = QoFXof.EoY;
        Object objValueOf2 = i3 == -1 ? objValueOf : Integer.valueOf(i3);
        if (i4 != Integer.MAX_VALUE) {
            objValueOf = Integer.valueOf(i4);
        }
        return str + "#" + str2 + "#" + i + "#" + i2 + "#" + objValueOf2 + "#" + objValueOf;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.a);
            int i = this.b;
            if (i != Integer.MAX_VALUE) {
                jSONObject.put("ss", i);
            }
            jSONObject.put("nt", this.c);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
