package com.dev47apps.obsdroidcam;

import android.os.Handler;
import android.os.Message;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.ixm;
import com.android.billingclient.api.jtfZsNJMlC;
import com.android.billingclient.api.oBRSAaY;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㾞ÿᄸCⲥµ㓰ñⶳåმi㗍x㕛mᔀË㰂ë㧩㽠, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2584Cixm {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int f23588DjtfZs = 0;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int f23589fZsNJMl = 2;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int f23590EcrQTnpuWeU = 1;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int f23591lCixm = 4;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int f23593RSAaYbLdHgwGP = -1;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int f23594qkFVOXoB = -4;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int f23595puWeUzyhK = 2;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int f23596YbLdHgwGPDjtfZsN = 1;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int f23597zyhKq = -2;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static int f23599zyhKqkFVOX = 2;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final MainActivity f23600EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final BillingClient f23601RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Handler f23602ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final InterfaceC0487ce f23604jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final InterfaceC1248td f23605qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final String[] f23598OXoBRSAaYbL = {null, "d_obs_sub1", "d_obs_pro1"};

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final String[] f23592DjtfZsNJMl = {null, "subs", "inapp"};

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f23603zyhKqkFVOX = 0;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final InterfaceC1920RSAaYbLdHgwGPDjt f23606oBRSAaY = new zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㾞ÿᄸCⲥµ㓰ñⶳåმi㗍x㕛mᔀË㰂ë㧩㽠$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements InterfaceC0487ce {
        public EcrQTnpuWeUzy() {
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC0487ce
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo19753zyhKqkFVOX(com.android.billingclient.api.ixm ixmVar, List list) {
            boolean z;
            if (ixmVar.m16222ixm() == 0 || ixmVar.m16222ixm() == 7) {
                if (list == null || list.size() <= 0) {
                    z = false;
                } else {
                    Iterator it = list.iterator();
                    z = false;
                    while (it.hasNext()) {
                        if (C2584Cixm.this.m26068EcrQTnpuWeU((Purchase) it.next())) {
                            z = true;
                        }
                    }
                }
                if (!z) {
                    C2584Cixm c2584Cixm = C2584Cixm.this;
                    int i = c2584Cixm.f23603zyhKqkFVOX;
                    if (i > 0) {
                        c2584Cixm.m26070qkFVOXoB(i);
                    } else {
                        c2584Cixm.f23602ixm.sendMessageDelayed(C2584Cixm.this.f23602ixm.obtainMessage(15, C2584Cixm.f23589fZsNJMl, C2584Cixm.this.f23603zyhKqkFVOX), 500L);
                    }
                }
            } else if (ixmVar.m16222ixm() != 1) {
                UB.m18950qkFVOXoBRSAaY(ixmVar.m16223zyhKqkFVOX(), "code=", Integer.valueOf(ixmVar.m16222ixm()));
                if (ixmVar.m16222ixm() != 5) {
                    C2584Cixm.this.f23602ixm.sendMessageDelayed(C2584Cixm.this.f23602ixm.obtainMessage(5, R.string.app_name, R.string.e_iap_failed), 500L);
                }
            }
            C2584Cixm.this.f23603zyhKqkFVOX = 0;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㾞ÿᄸCⲥµ㓰ñⶳåმi㗍x㕛mᔀË㰂ë㧩㽠$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static class RSAaYb {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public String f23608EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f23609ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public String f23610zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㾞ÿᄸCⲥµ㓰ñⶳåმi㗍x㕛mᔀË㰂ë㧩㽠$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm implements InterfaceC1248td {
        public ixm() {
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1248td
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo21451zyhKqkFVOX(com.android.billingclient.api.ixm ixmVar, C0756ie c0756ie) {
            if (ixmVar.m16222ixm() != 0) {
                UB.m18950qkFVOXoBRSAaY("Sku error: " + ixmVar.m16222ixm());
                C2584Cixm.this.f23602ixm.obtainMessage(5, R.string.app_name, R.string.e_iap_response).sendToTarget();
                return;
            }
            List listM20470zyhKqkFVOX = c0756ie.m20470zyhKqkFVOX();
            if (listM20470zyhKqkFVOX.isEmpty()) {
                C2584Cixm.this.f23602ixm.obtainMessage(5, R.string.app_name, R.string.e_iap_response).sendToTarget();
                return;
            }
            oBRSAaY obrsaay = (oBRSAaY) listM20470zyhKqkFVOX.get(0);
            if (obrsaay == null) {
                C2584Cixm.this.f23602ixm.obtainMessage(5, R.string.app_name, R.string.e_iap_response).sendToTarget();
                return;
            }
            for (String str : C2584Cixm.f23598OXoBRSAaYbL) {
                if (str != null && str.equals(obrsaay.m16349ixm())) {
                    if (C2584Cixm.this.m26072zyhKq(obrsaay)) {
                        return;
                    }
                    Message.obtain(C2584Cixm.this.f23602ixm, 5, R.string.app_name, R.string.e_iap_start).sendToTarget();
                    return;
                }
            }
            C2584Cixm.this.f23602ixm.obtainMessage(5, R.string.app_name, R.string.e_iap_start).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㾞ÿᄸCⲥµ㓰ñⶳåმi㗍x㕛mᔀË㰂ë㧩㽠$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements InterfaceC1920RSAaYbLdHgwGPDjt {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List f23613zyhKqkFVOX = new ArrayList(1);

        public zyhKqkFVOX() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static /* synthetic */ void m26073EcrQTnpuWeUzy(zyhKqkFVOX zyhkqkfvox, com.android.billingclient.api.ixm ixmVar, List list) {
            zyhkqkfvox.getClass();
            if (ixmVar.m16222ixm() == 0 || ixmVar.m16222ixm() == 7) {
                zyhkqkfvox.f23613zyhKqkFVOX.addAll(list);
            }
            C2584Cixm.this.f23604jtfZsNJMlC.mo19753zyhKqkFVOX(com.android.billingclient.api.ixm.m16217RSAaYb().m16225RSAaYb(0).m16227zyhKqkFVOX(), zyhkqkfvox.f23613zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ void m26074zyhKqkFVOX(final zyhKqkFVOX zyhkqkfvox, com.android.billingclient.api.ixm ixmVar, List list) {
            zyhkqkfvox.getClass();
            if (ixmVar.m16222ixm() == 0 || ixmVar.m16222ixm() == 7) {
                zyhkqkfvox.f23613zyhKqkFVOX.addAll(list);
            }
            C2584Cixm.this.f23601RSAaYb.mo16142puWeUzyhK(C0799je.m20570EcrQTnpuWeUzy().m20575EcrQTnpuWeUzy("subs").m20576zyhKqkFVOX(), new InterfaceC0443be() { // from class: com.dev47apps.obsdroidcam.ᕕÚᆞz㳅ûↀy㫊ÅẟÃ㪵Ä㧃ï㽼Ýサh㞀ôᠮKႀÏ㒛Âύq㘩Í㩼kሊFფV㶈ç㙵O㮀Õ㱬Ø㚠X㪫Þ㯚öὔÒ㷣äᛤo㮍BⅬíヰüᔘÎጆÔ㴚ý
                @Override // com.dev47apps.obsdroidcam.InterfaceC0443be
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo19709zyhKqkFVOX(ixm ixmVar2, List list2) {
                    C2584Cixm.zyhKqkFVOX.m26073EcrQTnpuWeUzy(this.f20907zyhKqkFVOX, ixmVar2, list2);
                }
            });
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt
        public void onBillingServiceDisconnected() {
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt
        public void onBillingSetupFinished(com.android.billingclient.api.ixm ixmVar) {
            if (ixmVar.m16222ixm() == 0) {
                this.f23613zyhKqkFVOX.clear();
                C2584Cixm.this.f23601RSAaYb.mo16142puWeUzyhK(C0799je.m20570EcrQTnpuWeUzy().m20575EcrQTnpuWeUzy("inapp").m20576zyhKqkFVOX(), new InterfaceC0443be() { // from class: com.dev47apps.obsdroidcam.ᔱñ㡲å㦛iₒxᯅmዠËጟë㺖㧅ᡅạ㬲㼩ⱄⲊᓆ㒷ⶭᚔᒣጂ㣓㠗㿳
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0443be
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final void mo19709zyhKqkFVOX(ixm ixmVar2, List list) {
                        C2584Cixm.zyhKqkFVOX.m26074zyhKqkFVOX(this.f20891zyhKqkFVOX, ixmVar2, list);
                    }
                });
                return;
            }
            UB.m18950qkFVOXoBRSAaY("State: " + ixmVar.m16222ixm());
            UB.m18950qkFVOXoBRSAaY(ixmVar.m16223zyhKqkFVOX());
            Message.obtain(C2584Cixm.this.f23602ixm, 5, R.string.app_name, R.string.e_iap_service).sendToTarget();
        }
    }

    public C2584Cixm(MainActivity mainActivity) {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy();
        this.f23604jtfZsNJMlC = ecrQTnpuWeUzy;
        this.f23605qkFVOXoBRSAaY = new ixm();
        this.f23600EcrQTnpuWeUzy = mainActivity;
        this.f23602ixm = mainActivity.f16843ZsNJMlCixm;
        this.f23601RSAaYb = BillingClient.m16137jtfZsNJMlC(mainActivity).m16147RSAaYb(ecrQTnpuWeUzy).m16148ixm(com.android.billingclient.api.RSAaYb.m16212ixm().m16215EcrQTnpuWeUzy().m16216zyhKqkFVOX()).m16146EcrQTnpuWeUzy().m16149zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m26057EcrQTnpuWeUzy(com.android.billingclient.api.ixm ixmVar, String str) {
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ void m26060ixm(C2584Cixm c2584Cixm, com.android.billingclient.api.ixm ixmVar) {
        c2584Cixm.getClass();
        if (ixmVar.m16222ixm() == 0) {
            c2584Cixm.f23602ixm.obtainMessage(15, f23596YbLdHgwGPDjtfZsN, 0).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m26062zyhKqkFVOX(C2584Cixm c2584Cixm, com.android.billingclient.api.ixm ixmVar, C0756ie c0756ie) {
        oBRSAaY obrsaay;
        List<oBRSAaY.C0013oBRSAaY> listM16354oBRSAaY;
        c2584Cixm.getClass();
        List listM20470zyhKqkFVOX = c0756ie.m20470zyhKqkFVOX();
        if (ixmVar.m16222ixm() != 0 || listM20470zyhKqkFVOX.isEmpty() || (obrsaay = (oBRSAaY) listM20470zyhKqkFVOX.get(0)) == null) {
            return;
        }
        if (obrsaay.m16348RSAaYb().equals("inapp") && obrsaay.m16351zyhKqkFVOX() != null) {
            String strM16358zyhKqkFVOX = obrsaay.m16351zyhKqkFVOX().m16358zyhKqkFVOX();
            Settings.m18815DjtfZsNJMl(c2584Cixm.f23600EcrQTnpuWeUzy, "lldI", System.currentTimeMillis());
            Settings.m18818ixm(c2584Cixm.f23600EcrQTnpuWeUzy, "lllI" + obrsaay.m16349ixm().hashCode(), strM16358zyhKqkFVOX);
            return;
        }
        if (!obrsaay.m16348RSAaYb().equals("subs") || (listM16354oBRSAaY = obrsaay.m16354oBRSAaY()) == null) {
            return;
        }
        for (oBRSAaY.C0013oBRSAaY c0013oBRSAaY : listM16354oBRSAaY) {
            if (c0013oBRSAaY != null) {
                for (oBRSAaY.ixm ixmVar2 : c0013oBRSAaY.m16362EcrQTnpuWeUzy().m16359zyhKqkFVOX()) {
                    if (ixmVar2.m16361zyhKqkFVOX().equalsIgnoreCase("P1Y")) {
                        String str = ixmVar2.m16360EcrQTnpuWeUzy() + "/year";
                        Settings.m18818ixm(c2584Cixm.f23600EcrQTnpuWeUzy, "lllI" + obrsaay.m16349ixm().hashCode(), str);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m26066DjtfZs() {
        if (this.f23601RSAaYb.mo16139RSAaYb()) {
            m26071YbLdHgwGPDjtfZsN("subs");
            m26071YbLdHgwGPDjtfZsN("inapp");
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m26067fZsNJMl(String str) {
        this.f23601RSAaYb.mo16138EcrQTnpuWeUzy(C2543fZsNJMlCixm.m25986EcrQTnpuWeUzy().m25989EcrQTnpuWeUzy(str).m25990zyhKqkFVOX(), new KqkFVOXoBR() { // from class: com.dev47apps.obsdroidcam.㿒Ú㖊z㵿û㿅yᱻÅᄭÃ㨮Äᘣï㪪Ý㿽hᗗôᶣK㿟ÏᆰÂၕqᎉÍ㹺kὈFιV㕴ç㾲O
            @Override // com.dev47apps.obsdroidcam.KqkFVOXoBR
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo23262zyhKqkFVOX(ixm ixmVar, String str2) {
                C2584Cixm.m26057EcrQTnpuWeUzy(ixmVar, str2);
            }
        });
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m26068EcrQTnpuWeU(Purchase purchase) {
        boolean z;
        int i;
        Iterator it = purchase.m16161RSAaYb().iterator();
        loop0: while (true) {
            z = false;
            if (!it.hasNext()) {
                i = 0;
                break;
            }
            String str = (String) it.next();
            i = 0;
            for (String str2 : f23598OXoBRSAaYbL) {
                if (str2 != null && str2.equals(str)) {
                    break loop0;
                }
                i++;
            }
        }
        if (i > 0 && i < f23598OXoBRSAaYbL.length && purchase.m16164ixm().equals(this.f23600EcrQTnpuWeUzy.f16844EcrQTnpuWeUz.packageName)) {
            RSAaYb rSAaYb = new RSAaYb();
            rSAaYb.f23608EcrQTnpuWeUzy = purchase.m16166zyhKqkFVOX();
            rSAaYb.f23610zyhKqkFVOX = purchase.m16167jtfZsNJMlC();
            rSAaYb.f23609ixm = purchase.m16163lCixm();
            z = true;
            if (purchase.m16169oBRSAaY() != 1 || purchase.m16165puWeUzyhK()) {
                if (purchase.m16169oBRSAaY() != 1) {
                    rSAaYb.f23609ixm = true;
                }
                this.f23602ixm.obtainMessage(15, f23588DjtfZs, i, rSAaYb).sendToTarget();
            } else {
                this.f23601RSAaYb.mo16143zyhKqkFVOX(C1550yhKqkFVOXoB.m22148EcrQTnpuWeUzy().m22151EcrQTnpuWeUzy(purchase.m16167jtfZsNJMlC()).m22152zyhKqkFVOX(), new InterfaceC2389Cixm() { // from class: com.dev47apps.obsdroidcam.㧑ª㪯ºᓁE㥮cᇚr㙾îⵔQᖤø㙬Tᕪn㤦ÌᑝpᯘuቍWⰝõᆭeスUᒘÈῧÉℏÚㄠzⳂûⰷyሢÅドÃᗱÄᔫï㧘Ý㢩hጦô㥩KᵔÏ㲧ÂⲺq
                    @Override // com.dev47apps.obsdroidcam.InterfaceC2389Cixm
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                    public final void mo25524zyhKqkFVOX(ixm ixmVar) {
                        C2584Cixm.m26060ixm(this.f23072zyhKqkFVOX, ixmVar);
                    }
                });
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m26069RSAaYbLdHgwGP(int i) {
        this.f23603zyhKqkFVOX = i;
        if (this.f23601RSAaYb.mo16139RSAaYb()) {
            this.f23606oBRSAaY.onBillingSetupFinished(com.android.billingclient.api.ixm.m16217RSAaYb().m16225RSAaYb(0).m16227zyhKqkFVOX());
        } else {
            this.f23601RSAaYb.mo16140lCixm(this.f23606oBRSAaY);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m26070qkFVOXoB(int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(jtfZsNJMlC.EcrQTnpuWeUzy.m16313zyhKqkFVOX().m16318EcrQTnpuWeUzy(f23598OXoBRSAaYbL[i]).m16319ixm(f23592DjtfZsNJMl[i]).m16320zyhKqkFVOX());
        this.f23601RSAaYb.mo16144qkFVOXoBRSAaY(jtfZsNJMlC.m16310zyhKqkFVOX().m16322EcrQTnpuWeUzy(arrayList).m16323zyhKqkFVOX(), this.f23605qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m26071YbLdHgwGPDjtfZsN(String str) {
        ArrayList arrayList = new ArrayList(1);
        int i = 0;
        while (true) {
            String[] strArr = f23598OXoBRSAaYbL;
            if (i >= strArr.length) {
                this.f23601RSAaYb.mo16144qkFVOXoBRSAaY(jtfZsNJMlC.m16310zyhKqkFVOX().m16322EcrQTnpuWeUzy(arrayList).m16323zyhKqkFVOX(), new InterfaceC1248td() { // from class: com.dev47apps.obsdroidcam.㲝wᎋáẶG㵚PㅊDចj㑑ÇⅫtርâゅÛᣌf㦉Á㜧àពZᭇè㢊Ù㴅sẝNⵛJᗵÀ㴺ð㔇M䀀éᆍú㦠lᵕþ㠑ùᩋò㓬ÿ
                    @Override // com.dev47apps.obsdroidcam.InterfaceC1248td
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final void mo21451zyhKqkFVOX(ixm ixmVar, C0756ie c0756ie) {
                        C2584Cixm.m26062zyhKqkFVOX(this.f23327zyhKqkFVOX, ixmVar, c0756ie);
                    }
                });
                return;
            }
            String[] strArr2 = f23592DjtfZsNJMl;
            String str2 = strArr2[i];
            if (str2 != null && str2.equals(str)) {
                arrayList.add(jtfZsNJMlC.EcrQTnpuWeUzy.m16313zyhKqkFVOX().m16318EcrQTnpuWeUzy(strArr[i]).m16319ixm(strArr2[i]).m16320zyhKqkFVOX());
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m26072zyhKq(oBRSAaY obrsaay) {
        ArrayList arrayList = new ArrayList(1);
        if (obrsaay.m16348RSAaYb().equals("subs")) {
            List<oBRSAaY.C0013oBRSAaY> listM16354oBRSAaY = obrsaay.m16354oBRSAaY();
            if (listM16354oBRSAaY == null || listM16354oBRSAaY.isEmpty()) {
                return false;
            }
            for (oBRSAaY.C0013oBRSAaY c0013oBRSAaY : listM16354oBRSAaY) {
                if (c0013oBRSAaY != null) {
                    Iterator it = c0013oBRSAaY.m16362EcrQTnpuWeUzy().m16359zyhKqkFVOX().iterator();
                    while (it.hasNext()) {
                        if (((oBRSAaY.ixm) it.next()).m16361zyhKqkFVOX().equalsIgnoreCase("P1Y")) {
                            arrayList.add(com.android.billingclient.api.EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy.m16191EcrQTnpuWeUzy().m16199ixm(obrsaay).m16198EcrQTnpuWeUzy(((oBRSAaY.C0013oBRSAaY) listM16354oBRSAaY.get(0)).m16363zyhKqkFVOX()).m16200zyhKqkFVOX());
                        }
                    }
                }
            }
        } else {
            arrayList.add(com.android.billingclient.api.EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy.m16191EcrQTnpuWeUzy().m16199ixm(obrsaay).m16200zyhKqkFVOX());
        }
        if (arrayList.isEmpty()) {
            UB.m18950qkFVOXoBRSAaY("LP SZ 0 " + obrsaay.m16348RSAaYb());
            return false;
        }
        int iM16222ixm = this.f23601RSAaYb.mo16145oBRSAaY(this.f23600EcrQTnpuWeUzy, com.android.billingclient.api.EcrQTnpuWeUzy.m16174zyhKqkFVOX().m16210EcrQTnpuWeUzy(arrayList).m16211zyhKqkFVOX()).m16222ixm();
        if (iM16222ixm == 0) {
            return true;
        }
        UB.m18950qkFVOXoBRSAaY("PF Error: " + iM16222ixm);
        return false;
    }
}
