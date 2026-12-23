package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.applovin.sdk.AppLovinEventTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1941RSAaY implements InterfaceC0541dn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ConnectivityManager f21996EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final URL f21997RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f21998ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC2180qkFVOXoBR f21999zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final InterfaceC2192KqkFVOXoB f22000jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f22001qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final InterfaceC2192KqkFVOXoB f22002oBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final URL f22003EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f22004ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f22005zyhKqkFVOX;

        public EcrQTnpuWeUzy(int i, URL url, long j) {
            this.f22005zyhKqkFVOX = i;
            this.f22003EcrQTnpuWeUzy = url;
            this.f22004ixm = j;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final qkFVOXoBRSAa f22006EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String f22007ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final URL f22008zyhKqkFVOX;

        public zyhKqkFVOX(URL url, qkFVOXoBRSAa qkfvoxobrsaa, String str) {
            this.f22008zyhKqkFVOX = url;
            this.f22006EcrQTnpuWeUzy = qkfvoxobrsaa;
            this.f22007ixm = str;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public zyhKqkFVOX m24203zyhKqkFVOX(URL url) {
            return new zyhKqkFVOX(url, this.f22006EcrQTnpuWeUzy, this.f22007ixm);
        }
    }

    public C1941RSAaY(Context context, InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB, InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB2, int i) {
        this.f21999zyhKqkFVOX = qkFVOXoBRSAa.m23042EcrQTnpuWeUzy();
        this.f21998ixm = context;
        this.f21996EcrQTnpuWeUzy = (ConnectivityManager) context.getSystemService("connectivity");
        this.f21997RSAaYb = m24195qkFVOXoB(qkFVOXoBRSAaYbL.f20803ixm);
        this.f22002oBRSAaY = interfaceC2192KqkFVOXoB2;
        this.f22000jtfZsNJMlC = interfaceC2192KqkFVOXoB;
        this.f22001qkFVOXoBRSAaY = i;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static InputStream m24192DjtfZs(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ zyhKqkFVOX m24193RSAaYb(zyhKqkFVOX zyhkqkfvox, EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        URL url = ecrQTnpuWeUzy.f22003EcrQTnpuWeUzy;
        if (url == null) {
            return null;
        }
        N3.m18283EcrQTnpuWeUzy("CctTransportBackend", "Following redirect to: %s", url);
        return zyhkqkfvox.m24203zyhKqkFVOX(ecrQTnpuWeUzy.f22003EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static URL m24195qkFVOXoB(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m24197puWeUzyhK(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            N3.m18284RSAaYb("CctTransportBackend", "Unable to find version code for package", e);
            return -1;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static long m24198YbLdHgwGPDjtfZsN() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m24199jtfZsNJMlC(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return AbstractC0876l9.EcrQTnpuWeUzy.UNKNOWN_MOBILE_SUBTYPE.m20686oBRSAaY();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return AbstractC0876l9.EcrQTnpuWeUzy.COMBINED.m20686oBRSAaY();
        }
        if (AbstractC0876l9.EcrQTnpuWeUzy.m20685RSAaYb(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m24200qkFVOXoBRSAaY(NetworkInfo networkInfo) {
        return networkInfo == null ? AbstractC0876l9.ixm.NONE.m20688oBRSAaY() : networkInfo.getType();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0541dn
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public AbstractC1549xa5e45888 mo20071EcrQTnpuWeUzy(AbstractC2570dHgwGPDjtfZsNJM abstractC2570dHgwGPDjtfZsNJM) {
        qkFVOXoBRSAa qkfvoxobrsaaM24201lCixm = m24201lCixm(abstractC2570dHgwGPDjtfZsNJM);
        URL urlM24195qkFVOXoB = this.f21997RSAaYb;
        String strM22592RSAaYb = null;
        if (abstractC2570dHgwGPDjtfZsNJM.mo23906ixm() != null) {
            try {
                qkFVOXoBRSAaYbL qkfvoxobrsaayblM22590ixm = qkFVOXoBRSAaYbL.m22590ixm(abstractC2570dHgwGPDjtfZsNJM.mo23906ixm());
                strM22592RSAaYb = qkfvoxobrsaayblM22590ixm.m22592RSAaYb() != null ? qkfvoxobrsaayblM22590ixm.m22592RSAaYb() : null;
                if (qkfvoxobrsaayblM22590ixm.m22594oBRSAaY() != null) {
                    urlM24195qkFVOXoB = m24195qkFVOXoB(qkfvoxobrsaayblM22590ixm.m22594oBRSAaY());
                }
            } catch (IllegalArgumentException unused) {
                return AbstractC1549xa5e45888.m22133zyhKqkFVOX();
            }
        }
        try {
            EcrQTnpuWeUzy ecrQTnpuWeUzy = (EcrQTnpuWeUzy) AbstractC0267Lf.m18036zyhKqkFVOX(5, new zyhKqkFVOX(urlM24195qkFVOXoB, qkfvoxobrsaaM24201lCixm, strM22592RSAaYb), new InterfaceC2420ZsNJMlCixm() { // from class: com.dev47apps.obsdroidcam.々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS
                @Override // com.dev47apps.obsdroidcam.InterfaceC2420ZsNJMlCixm
                public final Object apply(Object obj) {
                    return this.f22186zyhKqkFVOX.m24202oBRSAaY((C1941RSAaY.zyhKqkFVOX) obj);
                }
            }, new InterfaceC0283Nf() { // from class: com.dev47apps.obsdroidcam.㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ
                @Override // com.dev47apps.obsdroidcam.InterfaceC0283Nf
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final Object mo18308zyhKqkFVOX(Object obj, Object obj2) {
                    return C1941RSAaY.m24193RSAaYb((C1941RSAaY.zyhKqkFVOX) obj, (C1941RSAaY.EcrQTnpuWeUzy) obj2);
                }
            });
            int i = ecrQTnpuWeUzy.f22005zyhKqkFVOX;
            if (i == 200) {
                return AbstractC1549xa5e45888.m22135oBRSAaY(ecrQTnpuWeUzy.f22004ixm);
            }
            if (i < 500 && i != 404) {
                return i == 400 ? AbstractC1549xa5e45888.m22132RSAaYb() : AbstractC1549xa5e45888.m22133zyhKqkFVOX();
            }
            return AbstractC1549xa5e45888.m22134jtfZsNJMlC();
        } catch (IOException e) {
            N3.m18284RSAaYb("CctTransportBackend", "Could not make request to the backend", e);
            return AbstractC1549xa5e45888.m22134jtfZsNJMlC();
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final qkFVOXoBRSAa m24201lCixm(AbstractC2570dHgwGPDjtfZsNJM abstractC2570dHgwGPDjtfZsNJM) {
        I3.zyhKqkFVOX zyhkqkfvoxM17655fZsNJMl;
        HashMap map = new HashMap();
        for (AbstractC2131XoBRSA abstractC2131XoBRSA : abstractC2570dHgwGPDjtfZsNJM.mo23905EcrQTnpuWeUzy()) {
            String strMo22273fZsNJMl = abstractC2131XoBRSA.mo22273fZsNJMl();
            if (map.containsKey(strMo22273fZsNJMl)) {
                ((List) map.get(strMo22273fZsNJMl)).add(abstractC2131XoBRSA);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC2131XoBRSA);
                map.put(strMo22273fZsNJMl, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            AbstractC2131XoBRSA abstractC2131XoBRSA2 = (AbstractC2131XoBRSA) ((List) entry.getValue()).get(0);
            K3.zyhKqkFVOX zyhkqkfvoxMo17864EcrQTnpuWeUzy = K3.m17856zyhKqkFVOX().mo17871jtfZsNJMlC(EnumC0666ge.DEFAULT).mo17872qkFVOXoBRSAaY(this.f22000jtfZsNJMlC.mo18332zyhKqkFVOX()).mo17869puWeUzyhK(this.f22002oBRSAaY.mo18332zyhKqkFVOX()).mo17864EcrQTnpuWeUzy(AbstractC2383fZsNJMlCix.m25703zyhKqkFVOX().mo25358ixm(AbstractC2383fZsNJMlCix.EcrQTnpuWeUzy.ANDROID_FIREBASE).mo25357EcrQTnpuWeUzy(oBRS.m24612zyhKqkFVOX().mo23323qkFVOXoB(Integer.valueOf(abstractC2131XoBRSA2.m24896qkFVOXoBRSAaY("sdk-version"))).mo23321fZsNJMl(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("model")).mo23328jtfZsNJMlC(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("hardware")).mo23320RSAaYb(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("device")).mo23319DjtfZs(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy(AppLovinEventTypes.USER_VIEWED_PRODUCT)).mo23327YbLdHgwGPDjtfZsN(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("os-uild")).mo23325puWeUzyhK(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("manufacturer")).mo23330oBRSAaY(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("fingerprint")).mo23324ixm(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("country")).mo23329qkFVOXoBRSAaY(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("locale")).mo23322lCixm(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("mcc_mnc")).mo23318EcrQTnpuWeUzy(abstractC2131XoBRSA2.m24892EcrQTnpuWeUzy("application_build")).mo23326zyhKqkFVOX()).mo25359zyhKqkFVOX());
            try {
                zyhkqkfvoxMo17864EcrQTnpuWeUzy.m17867lCixm(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                zyhkqkfvoxMo17864EcrQTnpuWeUzy.m17866fZsNJMl((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (AbstractC2131XoBRSA abstractC2131XoBRSA3 : (List) entry.getValue()) {
                XoBRSAaY xoBRSAaYMo22277oBRSAaY = abstractC2131XoBRSA3.mo22277oBRSAaY();
                C1944fZsNJMlCixm c1944fZsNJMlCixmM25065EcrQTnpuWeUzy = xoBRSAaYMo22277oBRSAaY.m25065EcrQTnpuWeUzy();
                if (c1944fZsNJMlCixmM25065EcrQTnpuWeUzy.equals(C1944fZsNJMlCixm.m24205EcrQTnpuWeUzy("proto"))) {
                    zyhkqkfvoxM17655fZsNJMl = I3.m17655fZsNJMl(xoBRSAaYMo22277oBRSAaY.m25066zyhKqkFVOX());
                } else if (c1944fZsNJMlCixmM25065EcrQTnpuWeUzy.equals(C1944fZsNJMlCixm.m24205EcrQTnpuWeUzy("json"))) {
                    zyhkqkfvoxM17655fZsNJMl = I3.m17656lCixm(new String(xoBRSAaYMo22277oBRSAaY.m25066zyhKqkFVOX(), Charset.forName("UTF-8")));
                } else {
                    N3.m18288qkFVOXoBRSAaY("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", c1944fZsNJMlCixmM25065EcrQTnpuWeUzy);
                }
                zyhkqkfvoxM17655fZsNJMl.mo17667ixm(abstractC2131XoBRSA3.mo22276jtfZsNJMlC()).mo17666RSAaYb(abstractC2131XoBRSA3.mo22275YbLdHgwGPDjtfZsN()).mo17668puWeUzyhK(abstractC2131XoBRSA3.m24895puWeUzyhK("tz-offset")).mo17672oBRSAaY(AbstractC0876l9.m20682zyhKqkFVOX().mo20690ixm(AbstractC0876l9.ixm.m20687RSAaYb(abstractC2131XoBRSA3.m24896qkFVOXoBRSAaY("net-type"))).mo20689EcrQTnpuWeUzy(AbstractC0876l9.EcrQTnpuWeUzy.m20685RSAaYb(abstractC2131XoBRSA3.m24896qkFVOXoBRSAaY("mobile-subtype"))).mo20691zyhKqkFVOX());
                if (abstractC2131XoBRSA3.mo22272RSAaYb() != null) {
                    zyhkqkfvoxM17655fZsNJMl.mo17665EcrQTnpuWeUzy(abstractC2131XoBRSA3.mo22272RSAaYb());
                }
                arrayList3.add(zyhkqkfvoxM17655fZsNJMl.mo17669zyhKqkFVOX());
            }
            zyhkqkfvoxMo17864EcrQTnpuWeUzy.mo17868ixm(arrayList3);
            arrayList2.add(zyhkqkfvoxMo17864EcrQTnpuWeUzy.mo17870zyhKqkFVOX());
        }
        return qkFVOXoBRSAa.m23043zyhKqkFVOX(arrayList2);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0541dn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public AbstractC2131XoBRSA mo20072zyhKqkFVOX(AbstractC2131XoBRSA abstractC2131XoBRSA) {
        NetworkInfo activeNetworkInfo = this.f21996EcrQTnpuWeUzy.getActiveNetworkInfo();
        return abstractC2131XoBRSA.m24893DjtfZs().m24899zyhKqkFVOX("sdk-version", Build.VERSION.SDK_INT).m24898ixm("model", Build.MODEL).m24898ixm("hardware", Build.HARDWARE).m24898ixm("device", Build.DEVICE).m24898ixm(AppLovinEventTypes.USER_VIEWED_PRODUCT, Build.PRODUCT).m24898ixm("os-uild", Build.ID).m24898ixm("manufacturer", Build.MANUFACTURER).m24898ixm("fingerprint", Build.FINGERPRINT).m24897EcrQTnpuWeUzy("tz-offset", m24198YbLdHgwGPDjtfZsN()).m24899zyhKqkFVOX("net-type", m24200qkFVOXoBRSAaY(activeNetworkInfo)).m24899zyhKqkFVOX("mobile-subtype", m24199jtfZsNJMlC(activeNetworkInfo)).m24898ixm("country", Locale.getDefault().getCountry()).m24898ixm("locale", Locale.getDefault().getLanguage()).m24898ixm("mcc_mnc", m24194fZsNJMl(this.f21998ixm).getSimOperator()).m24898ixm("application_build", Integer.toString(m24197puWeUzyhK(this.f21998ixm))).mo22278RSAaYb();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final EcrQTnpuWeUzy m24202oBRSAaY(zyhKqkFVOX zyhkqkfvox) throws IOException {
        N3.m18287jtfZsNJMlC("CctTransportBackend", "Making request to: %s", zyhkqkfvox.f22008zyhKqkFVOX);
        HttpURLConnection httpURLConnection = (HttpURLConnection) zyhkqkfvox.f22008zyhKqkFVOX.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f22001qkFVOXoBRSAaY);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.8"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = zyhkqkfvox.f22007ixm;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f21999zyhKqkFVOX.mo17762zyhKqkFVOX(zyhkqkfvox.f22006EcrQTnpuWeUzy, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    N3.m18287jtfZsNJMlC("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    N3.m18283EcrQTnpuWeUzy("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    N3.m18283EcrQTnpuWeUzy("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new EcrQTnpuWeUzy(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new EcrQTnpuWeUzy(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM24192DjtfZs = m24192DjtfZs(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy(responseCode, null, L3.m17996EcrQTnpuWeUzy(new BufferedReader(new InputStreamReader(inputStreamM24192DjtfZs))).mo17998ixm());
                            if (inputStreamM24192DjtfZs != null) {
                                inputStreamM24192DjtfZs.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return ecrQTnpuWeUzy;
                        } catch (Throwable th) {
                            if (inputStreamM24192DjtfZs != null) {
                                try {
                                    inputStreamM24192DjtfZs.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        } catch (tfZsNJ e) {
            e = e;
            N3.m18284RSAaYb("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new EcrQTnpuWeUzy(Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            N3.m18284RSAaYb("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new EcrQTnpuWeUzy(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            N3.m18284RSAaYb("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new EcrQTnpuWeUzy(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE, null, 0L);
        } catch (IOException e4) {
            e = e4;
            N3.m18284RSAaYb("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new EcrQTnpuWeUzy(Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE, null, 0L);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static TelephonyManager m24194fZsNJMl(Context context) {
        return (TelephonyManager) context.getSystemService(FVRkcAUBdBL.iXKhr);
    }

    public C1941RSAaY(Context context, InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB, InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB2) {
        this(context, interfaceC2192KqkFVOXoB, interfaceC2192KqkFVOXoB2, 130000);
    }
}
