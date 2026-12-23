package com.inmobi.compliance;

import com.dev47apps.obsdroidcam.N;
import com.inmobi.media.AbstractC2742f4;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/inmobi/compliance/InMobiPrivacyCompliance;", "", "", "doNotSell", "Lcom/dev47apps/obsdroidcam/Ho;", "setDoNotSell", "(Z)V", "", "privacyString", "setUSPrivacyString", "(Ljava/lang/String;)V", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiPrivacyCompliance {
    public static final InMobiPrivacyCompliance INSTANCE = new InMobiPrivacyCompliance();

    public static final void setDoNotSell(boolean doNotSell) {
        AbstractC2742f4.a.put("do_not_sell", doNotSell ? "1" : "0");
    }

    public static final void setUSPrivacyString(String privacyString) {
        N.m18278jtfZsNJMlC(privacyString, "privacyString");
        HashMap map = AbstractC2742f4.a;
        N.m18278jtfZsNJMlC(privacyString, "privacyString");
        AbstractC2742f4.a.put("us_privacy", privacyString);
    }
}
