package com.dev47apps.obsdroidcam;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0876l9 {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l9$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public enum EcrQTnpuWeUzy {
        UNKNOWN_MOBILE_SUBTYPE(0),
        GPRS(1),
        EDGE(2),
        UMTS(3),
        CDMA(4),
        EVDO_0(5),
        EVDO_A(6),
        RTT(7),
        HSDPA(8),
        HSUPA(9),
        HSPA(10),
        IDEN(11),
        EVDO_B(12),
        LTE(13),
        EHRPD(14),
        HSPAP(15),
        GSM(16),
        TD_SCDMA(17),
        IWLAN(18),
        LTE_CA(19),
        COMBINED(100);


        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public static final SparseArray f19407x6428a58a;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f19419hKqkFVOX;

        static {
            EcrQTnpuWeUzy ecrQTnpuWeUzy = UNKNOWN_MOBILE_SUBTYPE;
            EcrQTnpuWeUzy ecrQTnpuWeUzy2 = GPRS;
            EcrQTnpuWeUzy ecrQTnpuWeUzy3 = EDGE;
            EcrQTnpuWeUzy ecrQTnpuWeUzy4 = UMTS;
            EcrQTnpuWeUzy ecrQTnpuWeUzy5 = CDMA;
            EcrQTnpuWeUzy ecrQTnpuWeUzy6 = EVDO_0;
            EcrQTnpuWeUzy ecrQTnpuWeUzy7 = EVDO_A;
            EcrQTnpuWeUzy ecrQTnpuWeUzy8 = RTT;
            EcrQTnpuWeUzy ecrQTnpuWeUzy9 = HSDPA;
            EcrQTnpuWeUzy ecrQTnpuWeUzy10 = HSUPA;
            EcrQTnpuWeUzy ecrQTnpuWeUzy11 = HSPA;
            EcrQTnpuWeUzy ecrQTnpuWeUzy12 = IDEN;
            EcrQTnpuWeUzy ecrQTnpuWeUzy13 = EVDO_B;
            EcrQTnpuWeUzy ecrQTnpuWeUzy14 = LTE;
            EcrQTnpuWeUzy ecrQTnpuWeUzy15 = EHRPD;
            EcrQTnpuWeUzy ecrQTnpuWeUzy16 = HSPAP;
            EcrQTnpuWeUzy ecrQTnpuWeUzy17 = GSM;
            EcrQTnpuWeUzy ecrQTnpuWeUzy18 = TD_SCDMA;
            EcrQTnpuWeUzy ecrQTnpuWeUzy19 = IWLAN;
            EcrQTnpuWeUzy ecrQTnpuWeUzy20 = LTE_CA;
            SparseArray sparseArray = new SparseArray();
            f19407x6428a58a = sparseArray;
            sparseArray.put(0, ecrQTnpuWeUzy);
            sparseArray.put(1, ecrQTnpuWeUzy2);
            sparseArray.put(2, ecrQTnpuWeUzy3);
            sparseArray.put(3, ecrQTnpuWeUzy4);
            sparseArray.put(4, ecrQTnpuWeUzy5);
            sparseArray.put(5, ecrQTnpuWeUzy6);
            sparseArray.put(6, ecrQTnpuWeUzy7);
            sparseArray.put(7, ecrQTnpuWeUzy8);
            sparseArray.put(8, ecrQTnpuWeUzy9);
            sparseArray.put(9, ecrQTnpuWeUzy10);
            sparseArray.put(10, ecrQTnpuWeUzy11);
            sparseArray.put(11, ecrQTnpuWeUzy12);
            sparseArray.put(12, ecrQTnpuWeUzy13);
            sparseArray.put(13, ecrQTnpuWeUzy14);
            sparseArray.put(14, ecrQTnpuWeUzy15);
            sparseArray.put(15, ecrQTnpuWeUzy16);
            sparseArray.put(16, ecrQTnpuWeUzy17);
            sparseArray.put(17, ecrQTnpuWeUzy18);
            sparseArray.put(18, ecrQTnpuWeUzy19);
            sparseArray.put(19, ecrQTnpuWeUzy20);
        }

        EcrQTnpuWeUzy(int i) {
            this.f19419hKqkFVOX = i;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static EcrQTnpuWeUzy m20685RSAaYb(int i) {
            return (EcrQTnpuWeUzy) f19407x6428a58a.get(i);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int m20686oBRSAaY() {
            return this.f19419hKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l9$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public enum ixm {
        MOBILE(0),
        WIFI(1),
        MOBILE_MMS(2),
        MOBILE_SUPL(3),
        MOBILE_DUN(4),
        MOBILE_HIPRI(5),
        WIMAX(6),
        BLUETOOTH(7),
        DUMMY(8),
        ETHERNET(9),
        MOBILE_FOTA(10),
        MOBILE_IMS(11),
        MOBILE_CBS(12),
        WIFI_P2P(13),
        MOBILE_IA(14),
        MOBILE_EMERGENCY(15),
        PROXY(16),
        VPN(17),
        NONE(-1);


        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public static final SparseArray f19432YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f19441hKqkFVOX;

        static {
            ixm ixmVar = MOBILE;
            ixm ixmVar2 = WIFI;
            ixm ixmVar3 = MOBILE_MMS;
            ixm ixmVar4 = MOBILE_SUPL;
            ixm ixmVar5 = MOBILE_DUN;
            ixm ixmVar6 = MOBILE_HIPRI;
            ixm ixmVar7 = WIMAX;
            ixm ixmVar8 = BLUETOOTH;
            ixm ixmVar9 = DUMMY;
            ixm ixmVar10 = ETHERNET;
            ixm ixmVar11 = MOBILE_FOTA;
            ixm ixmVar12 = MOBILE_IMS;
            ixm ixmVar13 = MOBILE_CBS;
            ixm ixmVar14 = WIFI_P2P;
            ixm ixmVar15 = MOBILE_IA;
            ixm ixmVar16 = MOBILE_EMERGENCY;
            ixm ixmVar17 = PROXY;
            ixm ixmVar18 = VPN;
            ixm ixmVar19 = NONE;
            SparseArray sparseArray = new SparseArray();
            f19432YbLdHgwGPDjtfZsN = sparseArray;
            sparseArray.put(0, ixmVar);
            sparseArray.put(1, ixmVar2);
            sparseArray.put(2, ixmVar3);
            sparseArray.put(3, ixmVar4);
            sparseArray.put(4, ixmVar5);
            sparseArray.put(5, ixmVar6);
            sparseArray.put(6, ixmVar7);
            sparseArray.put(7, ixmVar8);
            sparseArray.put(8, ixmVar9);
            sparseArray.put(9, ixmVar10);
            sparseArray.put(10, ixmVar11);
            sparseArray.put(11, ixmVar12);
            sparseArray.put(12, ixmVar13);
            sparseArray.put(13, ixmVar14);
            sparseArray.put(14, ixmVar15);
            sparseArray.put(15, ixmVar16);
            sparseArray.put(16, ixmVar17);
            sparseArray.put(17, ixmVar18);
            sparseArray.put(-1, ixmVar19);
        }

        ixm(int i) {
            this.f19441hKqkFVOX = i;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static ixm m20687RSAaYb(int i) {
            return (ixm) f19432YbLdHgwGPDjtfZsN.get(i);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int m20688oBRSAaY() {
            return this.f19441hKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l9$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract zyhKqkFVOX mo20689EcrQTnpuWeUzy(EcrQTnpuWeUzy ecrQTnpuWeUzy);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract zyhKqkFVOX mo20690ixm(ixm ixmVar);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract AbstractC0876l9 mo20691zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zyhKqkFVOX m20682zyhKqkFVOX() {
        return new C2224Cixm.EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract EcrQTnpuWeUzy mo20683EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract ixm mo20684ixm();
}
