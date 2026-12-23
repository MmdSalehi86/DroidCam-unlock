package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import androidx.core.util.Consumer;
import com.android.billingclient.api.ixm;
import com.android.billingclient.api.qkFVOXoBRSAaY;
import com.dev47apps.obsdroidcam.C1550yhKqkFVOXoB;
import com.dev47apps.obsdroidcam.C2543fZsNJMlCixm;
import com.dev47apps.obsdroidcam.GF;
import com.dev47apps.obsdroidcam.HF;
import com.dev47apps.obsdroidcam.IF;
import com.dev47apps.obsdroidcam.InterfaceC0487ce;
import com.dev47apps.obsdroidcam.InterfaceC0704hF;
import com.dev47apps.obsdroidcam.InterfaceC1248td;
import com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2389Cixm;
import com.dev47apps.obsdroidcam.JF;
import com.dev47apps.obsdroidcam.KqkFVOXoBR;
import com.dev47apps.obsdroidcam.PF;
import com.dev47apps.obsdroidcam.QF;
import com.dev47apps.obsdroidcam.YF;
import com.google.android.gms.internal.play_billing.zzau;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzct;
import com.google.android.gms.internal.play_billing.zzcy;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import com.google.android.gms.internal.play_billing.zzp;
import com.google.android.gms.internal.play_billing.zzr;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.android.billingclient.api.㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class qkFVOXoBRSAaY extends zyhKqkFVOX {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public volatile ScheduledExecutorService f16324xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public volatile IF f16325OXoBRS;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Context f16326eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public volatile int f16327OXoBRSAa;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public volatile zzau f16328YbLdHgw;

    public qkFVOXoBRSAaY(String str, Context context, QF qf, ExecutorService executorService, BillingClient.Builder builder) {
        super(null, context, null, null, builder);
        this.f16327OXoBRSAa = 0;
        this.f16326eUzyhK = context;
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public static /* synthetic */ Object m16329xad4fce11(qkFVOXoBRSAaY qkfvoxobrsaay, int i, zzp zzpVar) {
        String str;
        try {
            if (qkfvoxobrsaay.f16328YbLdHgw == null) {
                throw null;
            }
            zzau zzauVar = qkfvoxobrsaay.f16328YbLdHgw;
            String packageName = qkfvoxobrsaay.f16326eUzyhK.getPackageName();
            if (i == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i == 4) {
                str = "CONSUME_ASYNC";
            } else if (i != 5) {
                str = i != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            zzauVar.mo43932Cixm(packageName, str, new HF(zzpVar));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e) {
            qkfvoxobrsaay.m16344npuWeUzy(zzic.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, puWeUzyhK.f16259zyhKqkFVO);
            zzc.m44000zyhKq("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            zzpVar.m44578EcrQTnpuWeUzy(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public static final boolean m16332EcrQTnpuWeUzy(int i) {
        return i > 0;
    }

    @Override // com.android.billingclient.api.zyhKqkFVOX, com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo16138EcrQTnpuWeUzy(final C2543fZsNJMlCixm c2543fZsNJMlCixm, final KqkFVOXoBR kqkFVOXoBR) {
        m16342qkFVOXoBRSAaY(4, new Consumer() { // from class: com.dev47apps.obsdroidcam.xF
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                kqkFVOXoBR.mo23262zyhKqkFVOX((ixm) obj, c2543fZsNJMlCixm.m25988zyhKqkFVOX());
            }
        }, new Runnable() { // from class: com.dev47apps.obsdroidcam.yF
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò*/.mo16138EcrQTnpuWeUzy(c2543fZsNJMlCixm, kqkFVOXoBR);
            }
        });
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final synchronized void m16337lCixm() {
        m16341XoBRSAaYbLdH(27);
        try {
            try {
                JF jf = null;
                if (this.f16325OXoBRS != null && this.f16328YbLdHgw != null) {
                    zzc.m43989DjtfZs("BillingClientTesting", "Unbinding from Billing Override Service.");
                    this.f16326eUzyhK.unbindService(this.f16325OXoBRS);
                    this.f16325OXoBRS = new IF(this, jf);
                }
                this.f16328YbLdHgw = null;
                if (this.f16324xb13f1487 != null) {
                    this.f16324xb13f1487.shutdownNow();
                    this.f16324xb13f1487 = null;
                }
            } catch (RuntimeException e) {
                zzc.m44000zyhKq("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
            }
            this.f16327OXoBRSAa = 3;
        } catch (Throwable th) {
            this.f16327OXoBRSAa = 3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final synchronized ScheduledExecutorService m16338xb6ca75cb() {
        try {
            if (this.f16324xb13f1487 == null) {
                this.f16324xb13f1487 = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f16324xb13f1487;
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final ixm m16339kFVOXoB(int i, int i2) {
        ixm ixmVarM16228zyhKqkFVOX = puWeUzyhK.m16228zyhKqkFVOX(i2, "Billing override value was set by a license tester.");
        m16344npuWeUzy(zzic.LICENSE_TESTER_BILLING_OVERRIDE, i, ixmVarM16228zyhKqkFVOX);
        return ixmVarM16228zyhKqkFVOX;
    }

    @Override // com.android.billingclient.api.zyhKqkFVOX, com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo16140lCixm(InterfaceC1920RSAaYbLdHgwGPDjt interfaceC1920RSAaYbLdHgwGPDjt) {
        m16345fZsNJMl();
        super.mo16140lCixm(interfaceC1920RSAaYbLdHgwGPDjt);
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final zzcy m16340TnpuWeUzyhK(final int i) {
        if (m16346OXoBRSAaYbLdHg()) {
            return zzu.m44582zyhKqkFVOX(new zzr() { // from class: com.dev47apps.obsdroidcam.zF
                @Override // com.google.android.gms.internal.play_billing.zzr
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final Object mo18639zyhKqkFVOX(zzp zzpVar) {
                    return qkFVOXoBRSAaY.m16329xad4fce11(this.f20407zyhKqkFVOX, i, zzpVar);
                }
            });
        }
        zzc.m43995qkFVOXoB("BillingClientTesting", "Billing Override Service is not ready.");
        m16344npuWeUzy(zzic.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, 28, puWeUzyhK.m16228zyhKqkFVOX(-1, "Billing Override Service connection is disconnected."));
        return zzct.m44042zyhKqkFVOX(0);
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final void m16341XoBRSAaYbLdH(int i) {
        int i2 = PF.f17491zyhKqkFVOX;
        zzhz zzhzVarM18430ixm = PF.m18430ixm(i, zzij.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(zzhzVarM18430ixm, "ApiSuccess should not be null");
        m16274yhKqkFVOX().mo18629fZsNJMl(zzhzVarM18430ixm);
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final void m16342qkFVOXoBRSAaY(int i, Consumer consumer, Runnable runnable) {
        zzct.m44041ixm(zzct.m44040EcrQTnpuWeUzy(m16340TnpuWeUzyhK(i), 28500L, TimeUnit.MILLISECONDS, m16338xb6ca75cb()), new GF(this, i, consumer, runnable), m16298YbLdHgwGPDjtfZsN());
    }

    @Override // com.android.billingclient.api.zyhKqkFVOX, com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo16141ixm() {
        m16337lCixm();
        super.mo16141ixm();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final int m16343hKqkFVOXoB(zzcy zzcyVar) {
        try {
            return ((Integer) zzcyVar.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            m16344npuWeUzy(zzic.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, puWeUzyhK.f16259zyhKqkFVO);
            zzc.m44000zyhKq("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
            return 0;
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            m16344npuWeUzy(zzic.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, puWeUzyhK.f16259zyhKqkFVO);
            zzc.m44000zyhKq("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
            return 0;
        }
    }

    @Override // com.android.billingclient.api.zyhKqkFVOX, com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo16143zyhKqkFVOX(final C1550yhKqkFVOXoB c1550yhKqkFVOXoB, final InterfaceC2389Cixm interfaceC2389Cixm) {
        Objects.requireNonNull(interfaceC2389Cixm);
        m16342qkFVOXoBRSAaY(3, new Consumer() { // from class: com.dev47apps.obsdroidcam.AF
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                interfaceC2389Cixm.mo25524zyhKqkFVOX((ixm) obj);
            }
        }, new Runnable() { // from class: com.dev47apps.obsdroidcam.CF
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò*/.mo16143zyhKqkFVOX(c1550yhKqkFVOXoB, interfaceC2389Cixm);
            }
        });
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final void m16344npuWeUzy(zzic zzicVar, int i, ixm ixmVar) {
        int i2 = PF.f17491zyhKqkFVOX;
        zzhv zzhvVarM18429EcrQTnpuWeUzy = PF.m18429EcrQTnpuWeUzy(zzicVar, i, ixmVar, null, zzij.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(zzhvVarM18429EcrQTnpuWeUzy, "ApiFailure should not be null");
        m16274yhKqkFVOX().mo18634YbLdHgwGPDjtfZsN(zzhvVarM18429EcrQTnpuWeUzy);
    }

    @Override // com.android.billingclient.api.zyhKqkFVOX, com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo16144qkFVOXoBRSAaY(final jtfZsNJMlC jtfzsnjmlc, final InterfaceC1248td interfaceC1248td) {
        m16342qkFVOXoBRSAaY(7, new Consumer() { // from class: com.dev47apps.obsdroidcam.vF
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                C0756ie c0756ie = new C0756ie(new ArrayList(), new ArrayList());
                interfaceC1248td.mo21451zyhKqkFVOX((ixm) obj, c0756ie);
            }
        }, new Runnable() { // from class: com.dev47apps.obsdroidcam.wF
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò*/.mo16144qkFVOXoBRSAaY(jtfzsnjmlc, interfaceC1248td);
            }
        });
    }

    @Override // com.android.billingclient.api.zyhKqkFVOX, com.android.billingclient.api.BillingClient
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final ixm mo16145oBRSAaY(final Activity activity, final EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        Consumer consumer = new Consumer() { // from class: com.dev47apps.obsdroidcam.DF
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò*/.m16302HgwGPDjtfZsNJMl((ixm) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.dev47apps.obsdroidcam.EF
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò*/.mo16145oBRSAaY(activity, ecrQTnpuWeUzy);
            }
        };
        int iM16343hKqkFVOXoB = m16343hKqkFVOXoB(m16340TnpuWeUzyhK(2));
        if (m16332EcrQTnpuWeUzy(iM16343hKqkFVOXoB)) {
            ixm ixmVarM16339kFVOXoB = m16339kFVOXoB(2, iM16343hKqkFVOXoB);
            consumer.accept(ixmVarM16339kFVOXoB);
            return ixmVarM16339kFVOXoB;
        }
        try {
            return (ixm) callable.call();
        } catch (Exception e) {
            zzic zzicVar = zzic.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            ixm ixmVar = puWeUzyhK.f16268puWeUzyhK;
            m16344npuWeUzy(zzicVar, 2, ixmVar);
            zzc.m44000zyhKq("BillingClientTesting", "An internal error occurred.", e);
            return ixmVar;
        }
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final synchronized void m16345fZsNJMl() {
        if (m16346OXoBRSAaYbLdHg()) {
            zzc.m43989DjtfZs("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            m16341XoBRSAaYbLdH(26);
            return;
        }
        if (this.f16327OXoBRSAa == 1) {
            zzc.m43995qkFVOXoB("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.f16327OXoBRSAa == 3) {
            zzc.m43995qkFVOXoB("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            m16344npuWeUzy(zzic.BILLING_CLIENT_CLOSED, 26, puWeUzyhK.m16228zyhKqkFVOX(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.f16327OXoBRSAa = 1;
        zzc.m43989DjtfZs("BillingClientTesting", "Starting Billing Override Service setup.");
        this.f16325OXoBRS = new IF(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.f16326eUzyhK;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        zzic zzicVar = zzic.REASON_UNSPECIFIED;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzicVar = zzic.INTENT_SERVICE_NOT_FOUND;
        } else {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    zzicVar = zzic.BILLING_SERVICE_BLOCKED;
                    zzc.m43995qkFVOXoB("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.f16325OXoBRS, 1)) {
                        zzc.m43989DjtfZs("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        zzicVar = zzic.BILLING_SERVICE_BLOCKED;
                        zzc.m43995qkFVOXoB("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.f16327OXoBRSAa = 0;
        zzc.m43989DjtfZs("BillingClientTesting", "Billing Override Service unavailable on device.");
        m16344npuWeUzy(zzicVar, 26, puWeUzyhK.m16228zyhKqkFVOX(2, "Billing Override Service unavailable on device."));
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final synchronized boolean m16346OXoBRSAaYbLdHg() {
        return (this.f16327OXoBRSAa != 2 || this.f16328YbLdHgw == null || this.f16325OXoBRS == null) ? false : true;
    }

    public qkFVOXoBRSAaY(String str, RSAaYb rSAaYb, Context context, YF yf, QF qf, ExecutorService executorService, BillingClient.Builder builder) {
        super(null, rSAaYb, context, null, null, null, builder);
        this.f16327OXoBRSAa = 0;
        this.f16326eUzyhK = context;
    }

    public qkFVOXoBRSAaY(String str, RSAaYb rSAaYb, Context context, InterfaceC0487ce interfaceC0487ce, InterfaceC0704hF interfaceC0704hF, QF qf, ExecutorService executorService, BillingClient.Builder builder) {
        super(null, rSAaYb, context, interfaceC0487ce, null, null, null, builder);
        this.f16327OXoBRSAa = 0;
        this.f16326eUzyhK = context;
    }
}
