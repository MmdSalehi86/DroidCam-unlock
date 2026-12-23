package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.RSAaYb;
import com.android.billingclient.api.ixm;
import com.dev47apps.obsdroidcam.C0799je;
import com.dev47apps.obsdroidcam.InterfaceC0443be;
import com.dev47apps.obsdroidcam.InterfaceC0487ce;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.media.AbstractC3169vh;
import com.inmobi.media.C2962nh;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class Ah {
    public InterfaceC1907DjtfZs a;
    public BillingClient b;
    public final AtomicInteger c = new AtomicInteger(0);
    public final C2962nh d = new C2962nh();
    public final int e = 2;

    public static final void a(ixm ixmVar, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ixmVar, "<unused var>");
    }

    public static final void b(ixm ixmVar, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ixmVar, "<unused var>");
    }

    public static BillingClient b(Context context) {
        try {
            return BillingClient.m16137jtfZsNJMlC(context).m16148ixm(RSAaYb.m16212ixm().m16215EcrQTnpuWeUzy().m16216zyhKqkFVOX()).m16147RSAaYb(new InterfaceC0487ce() { // from class: com.dev47apps.obsdroidcam.㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo
                @Override // com.dev47apps.obsdroidcam.InterfaceC0487ce
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo19753zyhKqkFVOX(ixm ixmVar, List list) {
                    com.inmobi.media.Ah.b(ixmVar, list);
                }
            }).m16149zyhKqkFVOX();
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
            e.getMessage();
            return null;
        } catch (NoClassDefFoundError e2) {
            InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e2));
            e2.getMessage();
            return null;
        }
    }

    public final void a(Context context, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onComplete");
        try {
            this.a = interfaceC1907DjtfZs;
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            if (string == null) {
                a(new C3014ph((short) 2236), (C2962nh) null);
                return;
            }
            BillingClient billingClient = (BillingClient) a(string).invoke(context);
            if (billingClient == null) {
                a(new C3014ph((short) 2233), (C2962nh) null);
                return;
            }
            this.b = billingClient;
            InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N
                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                public final Object invoke(Object obj) {
                    return com.inmobi.media.Ah.a(this.f20475hKqkFVOX, (AbstractC3169vh) obj);
                }
            };
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs2, "onComplete");
            BillingClient billingClient2 = this.b;
            if (billingClient2 != null) {
                billingClient2.mo16140lCixm(new C3195wh(interfaceC1907DjtfZs2, this));
            }
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
            e.getMessage();
            a(new C3014ph((short) 2237), (C2962nh) null);
        }
    }

    public static final void b(final Ah ah, final InterfaceC1907DjtfZs interfaceC1907DjtfZs, ixm ixmVar, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ixmVar, "<unused var>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "purchasesResult");
        C2962nh c2962nh = ah.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Purchase purchase = (Purchase) obj;
            if (purchase.m16169oBRSAaY() == 1 && purchase.m16165puWeUzyhK()) {
                arrayList.add(obj);
            }
        }
        c2962nh.a = arrayList.size();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ah.b(interfaceC1907DjtfZs, ah);
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final com.dev47apps.obsdroidcam.Ho a(final Ah ah, AbstractC3169vh abstractC3169vh) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3169vh, "result");
        if (abstractC3169vh instanceof C3117th) {
            ah.a(new C2988oh(String.valueOf(((C3117th) abstractC3169vh).a)), (C2962nh) null);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        ah.a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Ah.a(this.f21852hKqkFVOX, (C2962nh) obj);
            }
        });
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final void b(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Ah ah) {
        interfaceC1907DjtfZs.invoke(ah.d);
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Ah ah, C2962nh c2962nh) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2962nh, "data");
        if (ah.c.incrementAndGet() != ah.e) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        int i = c2962nh.a;
        if (i == 0 && c2962nh.b == 0) {
            ah.a(new C3014ph((short) 2234), (C2962nh) null);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        com.dev47apps.obsdroidcam.Fk.m17466DjtfZs("No of In-App Purchases: " + i + "\n                                    | and No of Subscriptions: " + c2962nh.b + "\n                                ", null, 1, null);
        ah.a(C3040qh.a, c2962nh);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final InterfaceC1907DjtfZs a(String str) {
        if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "6", false, 2, null)) {
            return new C3221xh(this);
        }
        if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "7", false, 2, null)) {
            return new C3247yh(this);
        }
        return new C3273zh(this);
    }

    public final void a(AbstractC3065rh abstractC3065rh, C2962nh c2962nh) {
        AbstractC3091sh.a(abstractC3065rh);
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.a;
        if (interfaceC1907DjtfZs != null) {
            interfaceC1907DjtfZs.invoke(c2962nh);
        }
    }

    public static BillingClient a(Context context) {
        try {
            return BillingClient.m16137jtfZsNJMlC(context).enablePendingPurchases().m16147RSAaYb(new InterfaceC0487ce() { // from class: com.dev47apps.obsdroidcam.ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ
                @Override // com.dev47apps.obsdroidcam.InterfaceC0487ce
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo19753zyhKqkFVOX(ixm ixmVar, List list) {
                    com.inmobi.media.Ah.a(ixmVar, list);
                }
            }).m16149zyhKqkFVOX();
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
            e.getMessage();
            return null;
        } catch (NoClassDefFoundError e2) {
            InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e2));
            e2.getMessage();
            return null;
        }
    }

    public final void a(final InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onComplete");
        C0799je.zyhKqkFVOX zyhkqkfvoxM20570EcrQTnpuWeUzy = C0799je.m20570EcrQTnpuWeUzy();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(zyhkqkfvoxM20570EcrQTnpuWeUzy, "newBuilder(...)");
        zyhkqkfvoxM20570EcrQTnpuWeUzy.m20575EcrQTnpuWeUzy("inapp");
        C0799je.zyhKqkFVOX zyhkqkfvoxM20570EcrQTnpuWeUzy2 = C0799je.m20570EcrQTnpuWeUzy();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(zyhkqkfvoxM20570EcrQTnpuWeUzy2, "newBuilder(...)");
        zyhkqkfvoxM20570EcrQTnpuWeUzy2.m20575EcrQTnpuWeUzy("subs");
        BillingClient billingClient = this.b;
        if (billingClient != null) {
            billingClient.mo16142puWeUzyhK(zyhkqkfvoxM20570EcrQTnpuWeUzy.m20576zyhKqkFVOX(), new InterfaceC0443be() { // from class: com.dev47apps.obsdroidcam.㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ
                @Override // com.dev47apps.obsdroidcam.InterfaceC0443be
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo19709zyhKqkFVOX(ixm ixmVar, List list) {
                    com.inmobi.media.Ah.b(this.f23509zyhKqkFVOX, interfaceC1907DjtfZs, ixmVar, list);
                }
            });
        }
        BillingClient billingClient2 = this.b;
        if (billingClient2 != null) {
            billingClient2.mo16142puWeUzyhK(zyhkqkfvoxM20570EcrQTnpuWeUzy2.m20576zyhKqkFVOX(), new InterfaceC0443be() { // from class: com.dev47apps.obsdroidcam.㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi
                @Override // com.dev47apps.obsdroidcam.InterfaceC0443be
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo19709zyhKqkFVOX(ixm ixmVar, List list) {
                    com.inmobi.media.Ah.a(this.f23453zyhKqkFVOX, interfaceC1907DjtfZs, ixmVar, list);
                }
            });
        }
    }

    public static final void a(final Ah ah, final InterfaceC1907DjtfZs interfaceC1907DjtfZs, ixm ixmVar, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ixmVar, "<unused var>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "purchasesResult");
        C2962nh c2962nh = ah.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Purchase purchase = (Purchase) obj;
            if (purchase.m16169oBRSAaY() == 1 && purchase.m16165puWeUzyhK()) {
                arrayList.add(obj);
            }
        }
        c2962nh.b = arrayList.size();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Ah.a(interfaceC1907DjtfZs, ah);
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Ah ah) {
        interfaceC1907DjtfZs.invoke(ah.d);
    }
}
