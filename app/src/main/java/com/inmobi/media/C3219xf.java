package com.inmobi.media;

import android.view.View;
import android.webkit.WebView;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.CreativeType;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.Owner;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3219xf implements InterfaceC2765g1 {
    public final String a;
    public final ImpressionType b;
    public AdSessionContext c;
    public final boolean d;
    public byte e;
    public AdSession f;

    public C3219xf(String str, ImpressionType impressionType, AdSessionContext adSessionContext, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "mAdSessionType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(impressionType, "impressionType");
        this.a = str;
        this.b = impressionType;
        this.c = adSessionContext;
        this.d = z;
    }

    public static boolean a(byte b) {
        if (b > 0) {
            return true;
        }
        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
        AbstractC2619aa.a(new Q2(new Exception("Omid AdSession State Error currentState :: " + ((int) b) + ", expectedState :: 1")));
        return false;
    }

    public static boolean b(byte b) {
        if (b == 1) {
            return true;
        }
        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
        AbstractC2619aa.a(new Q2(new Exception("Omid AdSession State Error currentState :: " + ((int) b) + ", expectedState :: 1")));
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    public final void a(WebView webView, Map map) {
        AdSession adSession;
        AdSession adSession2;
        CreativeType creativeType;
        Owner owner;
        CreativeType creativeType2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "trackingView");
        if (this.f == null) {
            boolean z = this.d;
            Owner owner2 = Owner.JAVASCRIPT;
            CreativeType creativeType3 = CreativeType.DEFINED_BY_JAVASCRIPT;
            switch (this.a) {
                case "native_display_ad":
                    owner2 = Owner.NATIVE;
                    owner = Owner.NONE;
                    creativeType = CreativeType.NATIVE_DISPLAY;
                    break;
                case "html_display_ad":
                    owner = Owner.NONE;
                    creativeType = CreativeType.HTML_DISPLAY;
                    break;
                case "native_video_ad":
                    owner2 = Owner.NATIVE;
                    creativeType2 = CreativeType.VIDEO;
                    creativeType = creativeType2;
                    owner = owner2;
                    break;
                case "html_audio_ad":
                    creativeType2 = CreativeType.AUDIO;
                    creativeType = creativeType2;
                    owner = owner2;
                    break;
                case "html_video_ad":
                    creativeType2 = CreativeType.VIDEO;
                    creativeType = creativeType2;
                    owner = owner2;
                    break;
                default:
                    creativeType = creativeType3;
                    owner = null;
                    break;
            }
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, this.b, owner2, owner, z), this.c);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(adSessionCreateAdSession, WjRk.LdqV);
            this.f = adSessionCreateAdSession;
            if (adSessionCreateAdSession != null) {
                String str = this.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adSessionCreateAdSession, wpHIHuNE.VpRlyRHtAc);
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "native_video_ad")) {
                    MediaEvents.createMediaEvents(adSessionCreateAdSession);
                    AdEvents.createAdEvents(adSessionCreateAdSession);
                } else {
                    AdEvents.createAdEvents(adSessionCreateAdSession);
                }
                this.e = (byte) 1;
            }
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, NSeizlmZ.CbL);
        if (b(this.e) && (adSession2 = this.f) != null) {
            adSession2.registerAdView(webView);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                View view = (View) entry.getKey();
                FriendlyObstructionPurpose friendlyObstructionPurpose = (FriendlyObstructionPurpose) entry.getValue();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(friendlyObstructionPurpose, "obstructionCode");
                if (a(this.e) && (adSession = this.f) != null) {
                    adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
                }
            }
        }
        if (b(this.e)) {
            AdSession adSession3 = this.f;
            if (adSession3 != null) {
                adSession3.start();
            }
            this.e = (byte) 2;
        }
    }
}
