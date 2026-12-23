package com.vungle.ads.fpd;

import com.dev47apps.obsdroidcam.AbstractC0293Oh;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC0285Nh;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B3\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eHÇ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u0018¨\u0006!"}, d2 = {"Lcom/vungle/ads/fpd/Demographic;", "", "<init>", "()V", "", "seen1", "ageRange", "gender", "Lcom/dev47apps/obsdroidcam/Oh;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Lcom/dev47apps/obsdroidcam/Oh;)V", "self", "Lcom/dev47apps/obsdroidcam/ṝYᛣÐ㣟b㱹ÓṺLⲈdᅧH㔠ìⴏg㯤w㻈á㸞GⳛP㑯D㢕j;", "output", "Lcom/dev47apps/obsdroidcam/Eh;", "serialDesc", "Lcom/dev47apps/obsdroidcam/Ho;", "write$Self", "(Lcom/vungle/ads/fpd/Demographic;Lcom/dev47apps/obsdroidcam/ṝYᛣÐ㣟b㱹ÓṺLⲈdᅧH㔠ìⴏg㯤w㻈á㸞GⳛP㑯D㢕j;Lcom/dev47apps/obsdroidcam/Eh;)V", "Lcom/vungle/ads/fpd/LiftoffGender;", "setGender", "(Lcom/vungle/ads/fpd/LiftoffGender;)Lcom/vungle/ads/fpd/Demographic;", "age", "setAgeRange", "(I)Lcom/vungle/ads/fpd/Demographic;", "lengthOfResidence", "setLengthOfResidence", "homeValue", "setMedianHomeValueUSD", "housingCost", "setMonthlyHousingCosts", "Companion", "$serializer", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@InterfaceC0285Nh
public final class Demographic {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Integer a;
    public Integer b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/vungle/ads/fpd/Demographic$Companion;", "", "Lcom/dev47apps/obsdroidcam/S1;", "Lcom/vungle/ads/fpd/Demographic;", "serializer", "()Lcom/dev47apps/obsdroidcam/S1;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public final S1 serializer() {
            return Demographic$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public Demographic() {
    }

    public static final void write$Self(Demographic self, InterfaceC1859YbLdHgwGPDj output, InterfaceC0213Eh serialDesc) {
        N.m18278jtfZsNJMlC(self, "self");
        N.m18278jtfZsNJMlC(output, "output");
        N.m18278jtfZsNJMlC(serialDesc, "serialDesc");
        if (output.mo21539zyhKq(serialDesc, 0) || self.a != null) {
            output.mo17502EcrQTnpuWeUz(serialDesc, 0, C1496z.f20386zyhKqkFVOX, self.a);
        }
        if (!output.mo21539zyhKq(serialDesc, 1) && self.b == null) {
            return;
        }
        output.mo17502EcrQTnpuWeUz(serialDesc, 1, C1496z.f20386zyhKqkFVOX, self.b);
    }

    public final Demographic setAgeRange(int age) {
        this.a = Integer.valueOf(AgeRange.INSTANCE.fromAge$vungle_ads_release(age).getId());
        return this;
    }

    public final Demographic setGender(LiftoffGender gender) {
        N.m18278jtfZsNJMlC(gender, "gender");
        this.b = Integer.valueOf(gender.getValue());
        return this;
    }

    public final Demographic setLengthOfResidence(int lengthOfResidence) {
        return this;
    }

    public final Demographic setMedianHomeValueUSD(int homeValue) {
        return this;
    }

    public final Demographic setMonthlyHousingCosts(int housingCost) {
        return this;
    }

    public /* synthetic */ Demographic(int i, Integer num, Integer num2, AbstractC0293Oh abstractC0293Oh) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
    }
}
