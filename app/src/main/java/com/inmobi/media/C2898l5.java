package com.inmobi.media;

import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsCallback;

/* JADX INFO: renamed from: com.inmobi.media.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2898l5 extends CustomTabsCallback {
    public final /* synthetic */ C2924m5 a;

    public C2898l5(C2924m5 c2924m5) {
        this.a = c2924m5;
    }

    @Override // androidx.browser.customtabs.CustomTabsCallback
    public final void onActivityLayout(int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bundle, "extras");
        super.onActivityLayout(i, i2, i3, i4, i5, bundle);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m5", "access$getLOG_TAG$cp(...)");
        Y2 y2 = this.a.c;
        if (y2 != null) {
            y2.a(i, i2, i3, i4, i5);
        }
    }

    @Override // androidx.browser.customtabs.CustomTabsCallback
    public final void onNavigationEvent(int i, Bundle bundle) {
        super.onNavigationEvent(i, bundle);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m5", "access$getLOG_TAG$cp(...)");
        Y2 y2 = this.a.c;
        if (y2 != null) {
            C2950n5 c2950n5 = y2.g;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 6 && c2950n5.c == null) {
                            if (c2950n5.d == 4) {
                                c2950n5.c = Boolean.TRUE;
                            } else {
                                c2950n5.c = Boolean.FALSE;
                            }
                            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c2950n5.c, Boolean.TRUE)) {
                                C2833ii c2833ii = (C2833ii) c2950n5.e.get();
                                if (c2833ii != null) {
                                    Za za = Za.LPCompleteSuccess;
                                    C2904lb c2904lb = c2950n5.a;
                                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za, "landingPageFunnelState");
                                    c2833ii.a.getLandingPageHandler().a(za, c2904lb, (Integer) 8003);
                                }
                                C2833ii c2833ii2 = (C2833ii) c2950n5.e.get();
                                if (c2833ii2 != null) {
                                    InterfaceC3213x9 interfaceC3213x9 = c2833ii2.a.i;
                                    if (interfaceC3213x9 != null) {
                                        String str = GestureDetectorOnGestureListenerC3222xi.i1;
                                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
                                        ((C3239y9) interfaceC3213x9).a(str, "onCCTPageLoadedSuccessfully");
                                    }
                                    c2833ii2.a.D();
                                }
                            } else {
                                C2833ii c2833ii3 = (C2833ii) c2950n5.e.get();
                                if (c2833ii3 != null) {
                                    Za za2 = Za.j;
                                    C2904lb c2904lb2 = c2950n5.a;
                                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za2, "landingPageFunnelState");
                                    c2833ii3.a.getLandingPageHandler().a(za2, c2904lb2, (Integer) 8005);
                                }
                            }
                        }
                    } else if (c2950n5.c == null) {
                        c2950n5.c = Boolean.FALSE;
                        C2833ii c2833ii4 = (C2833ii) c2950n5.e.get();
                        if (c2833ii4 != null) {
                            Za za3 = Za.j;
                            C2904lb c2904lb3 = c2950n5.a;
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za3, "landingPageFunnelState");
                            c2833ii4.a.getLandingPageHandler().a(za3, c2904lb3, (Integer) 8004);
                        }
                    }
                } else if (c2950n5.c == null) {
                    c2950n5.c = Boolean.TRUE;
                    C2833ii c2833ii5 = (C2833ii) c2950n5.e.get();
                    if (c2833ii5 != null) {
                        O2.a(c2833ii5, Za.LPCompleteSuccess, c2950n5.a);
                    }
                    C2833ii c2833ii6 = (C2833ii) c2950n5.e.get();
                    if (c2833ii6 != null) {
                        InterfaceC3213x9 interfaceC3213x10 = c2833ii6.a.i;
                        if (interfaceC3213x10 != null) {
                            String str2 = GestureDetectorOnGestureListenerC3222xi.i1;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$cp(...)");
                            ((C3239y9) interfaceC3213x10).a(str2, "onCCTPageLoadedSuccessfully");
                        }
                        c2833ii6.a.D();
                    }
                }
            } else if (!c2950n5.b) {
                c2950n5.b = true;
                C2833ii c2833ii7 = (C2833ii) c2950n5.e.get();
                if (c2833ii7 != null) {
                    O2.a(c2833ii7, Za.LPPageStart, c2950n5.a);
                }
            }
            c2950n5.d = i;
            if (i == 1) {
                C2833ii c2833ii8 = (C2833ii) y2.i.get();
                if (c2833ii8 != null) {
                    GestureDetectorOnGestureListenerC3222xi.g1.getClass();
                    c2833ii8.a(C2705di.a("IN_NATIVE_BROWSER", "onPageStart"));
                    return;
                }
                return;
            }
            if (i == 4) {
                C2833ii c2833ii9 = (C2833ii) y2.i.get();
                if (c2833ii9 != null) {
                    GestureDetectorOnGestureListenerC3222xi.g1.getClass();
                    c2833ii9.a(C2705di.a("IN_NATIVE_BROWSER", "onNavigatingAway"));
                    return;
                }
                return;
            }
            if (i == 5) {
                C2833ii c2833ii10 = (C2833ii) y2.i.get();
                if (c2833ii10 != null) {
                    GestureDetectorOnGestureListenerC3222xi.g1.getClass();
                    c2833ii10.a(C2705di.a("IN_NATIVE_BROWSER", "onVisible"));
                }
                C2833ii c2833ii11 = (C2833ii) y2.i.get();
                if (c2833ii11 != null) {
                    InterfaceC3213x9 interfaceC3213x11 = c2833ii11.a.i;
                    if (interfaceC3213x11 != null) {
                        String str3 = GestureDetectorOnGestureListenerC3222xi.i1;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$cp(...)");
                        ((C3239y9) interfaceC3213x11).a(str3, "onCCTScreenDisplayed");
                    }
                    c2833ii11.a.getListener().f(c2833ii11.a);
                    c2833ii11.a.b((String) null, (String) null, (String) null);
                    return;
                }
                return;
            }
            if (i != 6) {
                return;
            }
            C2833ii c2833ii12 = (C2833ii) y2.i.get();
            if (c2833ii12 != null) {
                GestureDetectorOnGestureListenerC3222xi.g1.getClass();
                c2833ii12.a(C2705di.a("IN_NATIVE_BROWSER", "onHidden"));
            }
            C2833ii c2833ii13 = (C2833ii) y2.i.get();
            if (c2833ii13 != null) {
                InterfaceC3213x9 interfaceC3213x12 = c2833ii13.a.i;
                if (interfaceC3213x12 != null) {
                    String str4 = GestureDetectorOnGestureListenerC3222xi.i1;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$cp(...)");
                    ((C3239y9) interfaceC3213x12).a(str4, "onCCTScreenDismissed");
                }
                c2833ii13.a.W();
            }
        }
    }
}
