package com.vungle.ads.fpd;

import com.dev47apps.obsdroidcam.AbstractC0293Oh;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC0285Nh;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ(\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fHÇ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/vungle/ads/fpd/Location;", "", "<init>", "()V", "", "seen1", "Lcom/dev47apps/obsdroidcam/Oh;", "serializationConstructorMarker", "(ILcom/dev47apps/obsdroidcam/Oh;)V", "self", "Lcom/dev47apps/obsdroidcam/ṝYᛣÐ㣟b㱹ÓṺLⲈdᅧH㔠ìⴏg㯤w㻈á㸞GⳛP㑯D㢕j;", "output", "Lcom/dev47apps/obsdroidcam/Eh;", "serialDesc", "Lcom/dev47apps/obsdroidcam/Ho;", "write$Self", "(Lcom/vungle/ads/fpd/Location;Lcom/dev47apps/obsdroidcam/ṝYᛣÐ㣟b㱹ÓṺLⲈdᅧH㔠ìⴏg㯤w㻈á㸞GⳛP㑯D㢕j;Lcom/dev47apps/obsdroidcam/Eh;)V", "", "country", "setCountry", "(Ljava/lang/String;)Lcom/vungle/ads/fpd/Location;", "regionState", "setRegionState", "dma", "setDma", "(I)Lcom/vungle/ads/fpd/Location;", "Companion", "$serializer", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@InterfaceC0285Nh
public final class Location {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/vungle/ads/fpd/Location$Companion;", "", "Lcom/dev47apps/obsdroidcam/S1;", "Lcom/vungle/ads/fpd/Location;", "serializer", "()Lcom/dev47apps/obsdroidcam/S1;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public final S1 serializer() {
            return Location$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public Location() {
    }

    public static final void write$Self(Location self, InterfaceC1859YbLdHgwGPDj output, InterfaceC0213Eh serialDesc) {
        N.m18278jtfZsNJMlC(self, "self");
        N.m18278jtfZsNJMlC(output, "output");
        N.m18278jtfZsNJMlC(serialDesc, "serialDesc");
    }

    public final Location setCountry(String country) {
        N.m18278jtfZsNJMlC(country, "country");
        return this;
    }

    public final Location setDma(int dma) {
        return this;
    }

    public final Location setRegionState(String regionState) {
        N.m18278jtfZsNJMlC(regionState, "regionState");
        return this;
    }

    public /* synthetic */ Location(int i, AbstractC0293Oh abstractC0293Oh) {
    }
}
