package com.inmobi.media;

import android.content.Context;
import android.location.Location;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.android.gms.appset.AppSetIdInfo;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3173vl extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3173vl(Context context, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = context;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3173vl(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3173vl(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01af  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (com.inmobi.media.C3172vk.b(r18) == r1) goto L22;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Context context;
        String string;
        String string2;
        String string3;
        String string4;
        int i;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = this.a;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            String str = IYMZFCeqcg.YDWbdaND;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            if (C3225xl.b) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            C3027q4 c3027q4 = AbstractC2768g4.a;
            this.a = 1;
            Object objB = AbstractC2768g4.a.b(this);
            if (objB != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objB = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objB != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        Yk.a();
        AppSetIdInfo appSetIdInfo = F1.a;
        String str2 = F8.a;
        F5 f5 = F5.a;
        f5.getClass();
        F5.h();
        F5.q();
        ((Boolean) F5.q.getValue()).getClass();
        ((Number) F5.f.getValue(f5, F5.b[0])).intValue();
        int i3 = AbstractC2884kh.a;
        Context context2 = AbstractC2757fj.a;
        if (i3 != Integer.MIN_VALUE) {
            AbstractC2884kh.a = i3;
            if (context2 != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Pa.a(context2, "user_info_store").a("user_age", i3, false);
            }
        }
        String str3 = AbstractC2884kh.c;
        Context context3 = AbstractC2757fj.a;
        if (str3 != null) {
            AbstractC2884kh.c = str3;
            if (context3 != null) {
                ConcurrentHashMap concurrentHashMap2 = Qa.b;
                Pa.a(context3, "user_info_store").a("user_age_group", str3, false);
            }
        }
        String str4 = AbstractC2884kh.d;
        Context context4 = AbstractC2757fj.a;
        AbstractC2884kh.d = str4;
        if (context4 != null && str4 != null) {
            ConcurrentHashMap concurrentHashMap3 = Qa.b;
            Pa.a(context4, "user_info_store").a("user_area_code", str4, false);
        }
        String str5 = AbstractC2884kh.e;
        Context context5 = AbstractC2757fj.a;
        if (str5 != null) {
            AbstractC2884kh.e = str5;
            if (context5 != null) {
                ConcurrentHashMap concurrentHashMap4 = Qa.b;
                Pa.a(context5, "user_info_store").a("user_post_code", str5, false);
            }
        }
        String str6 = AbstractC2884kh.f;
        Context context6 = AbstractC2757fj.a;
        if (str6 != null) {
            AbstractC2884kh.f = str6;
            if (context6 != null) {
                ConcurrentHashMap concurrentHashMap5 = Qa.b;
                Pa.a(context6, "user_info_store").a("user_city_code", str6, false);
            }
        }
        String str7 = AbstractC2884kh.g;
        Context context7 = AbstractC2757fj.a;
        if (str7 != null) {
            AbstractC2884kh.g = str7;
            if (context7 != null) {
                ConcurrentHashMap concurrentHashMap6 = Qa.b;
                Pa.a(context7, "user_info_store").a("user_state_code", str7, false);
            }
        }
        String str8 = AbstractC2884kh.h;
        Context context8 = AbstractC2757fj.a;
        if (str8 != null) {
            AbstractC2884kh.h = str8;
            if (context8 != null) {
                ConcurrentHashMap concurrentHashMap7 = Qa.b;
                Pa.a(context8, "user_info_store").a("user_country_code", str8, false);
            }
        }
        int i4 = AbstractC2884kh.i;
        Context context9 = AbstractC2757fj.a;
        if (i4 != Integer.MIN_VALUE) {
            AbstractC2884kh.i = i4;
            if (context9 != null) {
                ConcurrentHashMap concurrentHashMap8 = Qa.b;
                Pa.a(context9, "user_info_store").a("user_yob", i4, false);
            }
        }
        String str9 = AbstractC2884kh.j;
        Context context10 = AbstractC2757fj.a;
        if (str9 != null) {
            AbstractC2884kh.j = str9;
            if (context10 != null) {
                ConcurrentHashMap concurrentHashMap9 = Qa.b;
                Pa.a(context10, "user_info_store").a("user_gender", str9, false);
            }
        }
        String str10 = AbstractC2884kh.k;
        Context context11 = AbstractC2757fj.a;
        if (str10 != null) {
            AbstractC2884kh.k = str10;
            if (context11 != null) {
                ConcurrentHashMap concurrentHashMap10 = Qa.b;
                Pa.a(context11, "user_info_store").a("user_education", str10, false);
            }
        }
        String str11 = AbstractC2884kh.l;
        Context context12 = AbstractC2757fj.a;
        if (str11 != null) {
            AbstractC2884kh.l = str11;
            if (context12 != null) {
                ConcurrentHashMap concurrentHashMap11 = Qa.b;
                Pa.a(context12, "user_info_store").a("user_language", str11, false);
            }
        }
        String str12 = AbstractC2884kh.m;
        Context context13 = AbstractC2757fj.a;
        if (str12 != null) {
            AbstractC2884kh.m = str12;
            if (context13 != null) {
                ConcurrentHashMap concurrentHashMap12 = Qa.b;
                Pa.a(context13, "user_info_store").a("user_interest", str12, false);
            }
        }
        Location location = AbstractC2884kh.n;
        Context context14 = AbstractC2757fj.a;
        if (location != null) {
            AbstractC2884kh.n = location;
            if (context14 != null) {
                String strA = AbstractC2884kh.a(location);
                ConcurrentHashMap concurrentHashMap13 = Qa.b;
                Pa.a(context14, "user_info_store").a("user_location", strA, false);
            }
        }
        int i5 = AbstractC2884kh.a;
        int i6 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        if (i5 == Integer.MIN_VALUE) {
            Context context15 = AbstractC2757fj.a;
            if (context15 != null) {
                ConcurrentHashMap concurrentHashMap14 = Qa.b;
                Qa qaA = Pa.a(context15, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_age", "key");
                i6 = qaA.a.getInt("user_age", BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
            }
            AbstractC2884kh.a = i6;
        }
        if (AbstractC2884kh.c == null) {
            Context context16 = AbstractC2757fj.a;
            if (context16 == null) {
                string10 = null;
            } else {
                ConcurrentHashMap concurrentHashMap15 = Qa.b;
                Qa qaA2 = Pa.a(context16, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_age_group", "key");
                string10 = qaA2.a.getString("user_age_group", null);
            }
            AbstractC2884kh.c = string10;
        }
        if (AbstractC2884kh.d == null) {
            Context context17 = AbstractC2757fj.a;
            if (context17 == null) {
                string9 = null;
            } else {
                ConcurrentHashMap concurrentHashMap16 = Qa.b;
                Qa qaA3 = Pa.a(context17, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_area_code", "key");
                string9 = qaA3.a.getString("user_area_code", null);
            }
            AbstractC2884kh.d = string9;
        }
        if (AbstractC2884kh.e == null) {
            Context context18 = AbstractC2757fj.a;
            if (context18 == null) {
                string8 = null;
            } else {
                ConcurrentHashMap concurrentHashMap17 = Qa.b;
                Qa qaA4 = Pa.a(context18, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_post_code", "key");
                string8 = qaA4.a.getString("user_post_code", null);
            }
            AbstractC2884kh.e = string8;
        }
        if (AbstractC2884kh.f == null) {
            Context context19 = AbstractC2757fj.a;
            if (context19 == null) {
                string7 = null;
            } else {
                ConcurrentHashMap concurrentHashMap18 = Qa.b;
                Qa qaA5 = Pa.a(context19, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_city_code", "key");
                string7 = qaA5.a.getString("user_city_code", null);
            }
            AbstractC2884kh.f = string7;
        }
        if (AbstractC2884kh.g == null) {
            Context context20 = AbstractC2757fj.a;
            if (context20 == null) {
                string6 = null;
            } else {
                ConcurrentHashMap concurrentHashMap19 = Qa.b;
                Qa qaA6 = Pa.a(context20, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_state_code", "key");
                string6 = qaA6.a.getString("user_state_code", null);
            }
            AbstractC2884kh.g = string6;
        }
        if (AbstractC2884kh.h == null) {
            Context context21 = AbstractC2757fj.a;
            if (context21 == null) {
                string5 = null;
            } else {
                ConcurrentHashMap concurrentHashMap20 = Qa.b;
                Qa qaA7 = Pa.a(context21, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_country_code", "key");
                string5 = qaA7.a.getString("user_country_code", null);
            }
            AbstractC2884kh.h = string5;
        }
        if (AbstractC2884kh.i == Integer.MIN_VALUE) {
            Context context22 = AbstractC2757fj.a;
            if (context22 == null) {
                i = Integer.MIN_VALUE;
            } else {
                ConcurrentHashMap concurrentHashMap21 = Qa.b;
                Qa qaA8 = Pa.a(context22, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_yob", "key");
                i = qaA8.a.getInt("user_yob", BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
            }
            AbstractC2884kh.i = i;
        }
        if (AbstractC2884kh.j == null) {
            Context context23 = AbstractC2757fj.a;
            if (context23 == null) {
                string4 = null;
            } else {
                ConcurrentHashMap concurrentHashMap22 = Qa.b;
                Qa qaA9 = Pa.a(context23, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_gender", "key");
                string4 = qaA9.a.getString("user_gender", null);
            }
            AbstractC2884kh.j = string4;
        }
        if (AbstractC2884kh.k == null) {
            Context context24 = AbstractC2757fj.a;
            if (context24 == null) {
                string3 = null;
            } else {
                ConcurrentHashMap concurrentHashMap23 = Qa.b;
                Qa qaA10 = Pa.a(context24, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_education", "key");
                string3 = qaA10.a.getString("user_education", null);
            }
            AbstractC2884kh.k = string3;
        }
        if (AbstractC2884kh.l == null) {
            Context context25 = AbstractC2757fj.a;
            if (context25 == null) {
                string2 = null;
            } else {
                ConcurrentHashMap concurrentHashMap24 = Qa.b;
                Qa qaA11 = Pa.a(context25, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_language", "key");
                string2 = qaA11.a.getString("user_language", null);
            }
            AbstractC2884kh.l = string2;
        }
        if (AbstractC2884kh.m == null) {
            Context context26 = AbstractC2757fj.a;
            if (context26 == null) {
                string = null;
            } else {
                ConcurrentHashMap concurrentHashMap25 = Qa.b;
                Qa qaA12 = Pa.a(context26, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_interest", "key");
                string = qaA12.a.getString("user_interest", null);
            }
            AbstractC2884kh.m = string;
        }
        AbstractC2884kh.b();
        if (AbstractC2884kh.b == null && (context = AbstractC2757fj.a) != null) {
            ConcurrentHashMap concurrentHashMap26 = Qa.b;
            Qa qaA13 = Pa.a(context, "user_info_store");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_age_restricted", "key");
            AbstractC2884kh.b = Boolean.valueOf(qaA13.a.getBoolean("user_age_restricted", false));
        }
        C3147ul c3147ul = new C3147ul(this.b, null);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3147ul, "runnable");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(AbstractC2757fj.h, null, null, new C2731ej(c3147ul, null), 3, null);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        this.a = 2;
    }
}
