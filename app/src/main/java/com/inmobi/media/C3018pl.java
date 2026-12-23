package com.inmobi.media;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.C1451y;
import com.inmobi.unifiedId.InMobiUserDataModel;
import com.inmobi.unifiedId.InMobiUserDataTypes;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3018pl extends H9 {
    public final Zk b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3018pl(String str, Zk zk, String str2, int i, int i2, int i3) {
        super(str);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zk, "uidMap");
        this.b = zk;
        this.c = str2;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    public final Ze a() {
        String string;
        InMobiUserDataTypes emailId;
        InMobiUserDataTypes phoneNumber;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Objects.toString(C2823i7.a);
        String str = (String) AbstractC2884kh.a().get("u-age");
        if (str != null) {
        }
        String string2 = AbstractC2966nl.b().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
        linkedHashMap.put("ufids", string2);
        C3205x1 c3205x1 = Yk.a;
        Boolean bool = c3205x1 != null ? c3205x1.c : null;
        if (bool == null || (string = bool.toString()) == null) {
            string = SqRlGGiSd.TUCDpOykivdFbEe;
        }
        linkedHashMap.put("lat", string);
        linkedHashMap.put("mk-version", AbstractC2783gj.a());
        String str2 = E1.a;
        if (str2 != null) {
        }
        linkedHashMap.put("ua", AbstractC2757fj.c());
        linkedHashMap.put("ts", String.valueOf(System.currentTimeMillis()));
        String str3 = this.c;
        if (str3 != null) {
        }
        InMobiUserDataModel inMobiUserDataModel = C2823i7.b;
        if (inMobiUserDataModel == null || (emailId = inMobiUserDataModel.getEmailId()) == null || (emailId.getMd5() == null && emailId.getSha1() == null && emailId.getSha256() == null)) {
            emailId = null;
        }
        if (emailId != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(emailId, "obj");
        }
        InMobiUserDataModel inMobiUserDataModel2 = C2823i7.b;
        if (inMobiUserDataModel2 == null || (phoneNumber = inMobiUserDataModel2.getPhoneNumber()) == null || (phoneNumber.getMd5() == null && phoneNumber.getSha1() == null && phoneNumber.getSha256() == null)) {
            phoneNumber = null;
        }
        if (phoneNumber != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(phoneNumber, "obj");
        }
        InMobiUserDataModel inMobiUserDataModel3 = C2823i7.b;
        HashMap<String, String> extras = inMobiUserDataModel3 != null ? inMobiUserDataModel3.getExtras() : null;
        if (extras != null) {
            linkedHashMap.putAll(extras);
        }
        linkedHashMap.putAll(this.b.a());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        linkedHashMap.putAll(E1.e);
        linkedHashMap.putAll(F5.a.a(false));
        linkedHashMap.putAll(H8.a());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "<this>");
        JSONObject jSONObjectB = AbstractC2719e7.b();
        if (jSONObjectB != null) {
            String string3 = jSONObjectB.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string3, "toString(...)");
            linkedHashMap.put("consentObject", string3);
        }
        String str4 = this.a;
        C2771g7 c2771g7 = new C2771g7(linkedHashMap);
        int i = this.d;
        int i2 = this.e;
        C1451y c1451y = AbstractC2779gf.a;
        Vi vi = new Vi(i, i2 * 1000, 0);
        long j = this.f * 1000;
        return new Ze(str4, null, new Ok(j, j, j), c2771g7, vi, 32);
    }
}
