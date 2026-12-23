package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.util.IOUtils;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzecq;
import com.google.android.gms.internal.ads.zzecr;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzax {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public zzecr f24445qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f24443zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f24440EcrQTnpuWeUzy = "";

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f24442ixm = "";

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f24441RSAaYb = false;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f24446oBRSAaY = false;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f24444jtfZsNJMlC = "";

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final String m27105RSAaYbLdHgwGP(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put("User-Agent", com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27323VOXoBRSAaYb(context, str2));
        InterfaceFutureC0647g3 interfaceFutureC0647g3M27143EcrQTnpuWeUzy = new zzbl(context).m27143EcrQTnpuWeUzy(0, str, map, null);
        try {
            return (String) interfaceFutureC0647g3M27143EcrQTnpuWeUzy.get(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30353Cixm)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            String strValueOf = String.valueOf(str);
            int i = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Interrupted while retrieving a response from: ".concat(strValueOf), e);
            interfaceFutureC0647g3M27143EcrQTnpuWeUzy.cancel(true);
            return null;
        } catch (TimeoutException e2) {
            String strValueOf2 = String.valueOf(str);
            int i2 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Timeout while retrieving a response from: ".concat(strValueOf2), e2);
            interfaceFutureC0647g3M27143EcrQTnpuWeUzy.cancel(true);
            return null;
        } catch (Exception e3) {
            String strValueOf3 = String.valueOf(str);
            int i3 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error retrieving a response from: ".concat(strValueOf3), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzecr m27106EcrQTnpuWeUzy() {
        return this.f24445qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m27107DjtfZs(boolean z) {
        synchronized (this.f24443zyhKqkFVOX) {
            this.f24441RSAaYb = z;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m27108RSAaYb(Context context, String str, String str2) {
        String strM27105RSAaYbLdHgwGP = m27105RSAaYbLdHgwGP(context, m27110EcrQTnpuWeU(context, (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30239wGPDjtfZsNJMl), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strM27105RSAaYbLdHgwGP)) {
            int i = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Not linked for in app preview.");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM27105RSAaYbLdHgwGP.trim());
            String strOptString = jSONObject.optString("gct");
            this.f24444jtfZsNJMlC = jSONObject.optString("status");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue()) {
                String str3 = this.f24444jtfZsNJMlC;
                boolean z = "0".equals(str3) || "2".equals(str3);
                m27109fZsNJMl(z);
                zzg zzgVarM32287OXoBRSAaYbL = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL();
                if (!z) {
                    str = "";
                }
                zzgVarM32287OXoBRSAaYbL.mo27247(str);
            }
            synchronized (this.f24443zyhKqkFVOX) {
                this.f24442ixm = strOptString;
            }
            return true;
        } catch (JSONException e) {
            int i2 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Fail to get in app preview response json.", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m27109fZsNJMl(boolean z) {
        synchronized (this.f24443zyhKqkFVOX) {
            try {
                this.f24446oBRSAaY = z;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27219LdHgwGPDj(z);
                    zzecr zzecrVar = this.f24445qkFVOXoBRSAaY;
                    if (zzecrVar != null) {
                        zzecrVar.m34599ixm(z);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a A[Catch: all -> 0x0029, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0013, B:7:0x0018, B:12:0x0034, B:14:0x003c, B:16:0x0051, B:19:0x0063, B:11:0x002b, B:20:0x006a, B:21:0x006c), top: B:26:0x000b, inners: #1, #2 }] */
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final Uri m27110EcrQTnpuWeU(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        synchronized (this.f24443zyhKqkFVOX) {
            if (TextUtils.isEmpty(this.f24440EcrQTnpuWeUzy)) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                try {
                    str5 = new String(IOUtils.m28762RSAaYb(context.openFileInput("debug_signals_id.txt"), true), StandardCharsets.UTF_8);
                } catch (IOException unused) {
                    int i = zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Error reading from internal storage.");
                    str5 = "";
                }
                this.f24440EcrQTnpuWeUzy = str5;
                if (TextUtils.isEmpty(str5)) {
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    this.f24440EcrQTnpuWeUzy = UUID.randomUUID().toString();
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    String str6 = this.f24440EcrQTnpuWeUzy;
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        fileOutputStreamOpenFileOutput.write(str6.getBytes(StandardCharsets.UTF_8));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e) {
                        int i2 = zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error writing to file in internal storage.", e);
                    }
                    str4 = this.f24440EcrQTnpuWeUzy;
                } else {
                    str4 = this.f24440EcrQTnpuWeUzy;
                }
            } else {
                str4 = this.f24440EcrQTnpuWeUzy;
            }
            throw th;
        }
        builderBuildUpon.appendQueryParameter("linkedDeviceId", str4);
        builderBuildUpon.appendQueryParameter("adSlotPath", str2);
        builderBuildUpon.appendQueryParameter("afmaVersion", str3);
        return builderBuildUpon.build();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String m27111lCixm() {
        String str;
        synchronized (this.f24443zyhKqkFVOX) {
            str = this.f24442ixm;
        }
        return str;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m27112qkFVOXoB() {
        boolean z;
        synchronized (this.f24443zyhKqkFVOX) {
            z = this.f24441RSAaYb;
        }
        return z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m27113ixm(Context context) {
        zzecr zzecrVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue() || (zzecrVar = this.f24445qkFVOXoBRSAaY) == null) {
            return;
        }
        zzecrVar.m34590EcrQTnpuWeU(new zzau(this, context), zzecq.DEBUG_MENU);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m27114puWeUzyhK(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = m27110EcrQTnpuWeU(context, (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29642x24939dd0), str3, str).buildUpon();
        builderBuildUpon.appendQueryParameter("debugData", str2);
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        zzs.m27290RSAaYbLdHgwGP(context, str, builderBuildUpon.build().toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m27115zyhKqkFVOX(zzecr zzecrVar) {
        this.f24445qkFVOXoBRSAaY = zzecrVar;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m27116YbLdHgwGPDjtfZsN() {
        boolean z;
        synchronized (this.f24443zyhKqkFVOX) {
            z = this.f24446oBRSAaY;
        }
        return z;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m27117zyhKq(Context context, String str, boolean z, boolean z2) {
        if (context instanceof Activity) {
            zzs.f24569DjtfZs.post(new zzaw(this, context, str, z, z2));
        } else {
            int i = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("Can not create dialog without Activity Context");
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m27118jtfZsNJMlC(Context context, String str, String str2) {
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        zzs.m27296EcrQTnpuWeUz(context, m27110EcrQTnpuWeU(context, (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30360zyhKqkFVO), str, str2));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m27119qkFVOXoBRSAaY(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || !m27112qkFVOXoB()) {
            return false;
        }
        int i = zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Sending troubleshooting signals to the server.");
        m27114puWeUzyhK(context, str, str2, str3);
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m27120oBRSAaY(Context context, String str, String str2) {
        String strM27105RSAaYbLdHgwGP = m27105RSAaYbLdHgwGP(context, m27110EcrQTnpuWeU(context, (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29634ixm), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strM27105RSAaYbLdHgwGP)) {
            int i = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Not linked for debug signals.");
            return false;
        }
        try {
            boolean zEquals = "1".equals(new JSONObject(strM27105RSAaYbLdHgwGP.trim()).optString("debug_mode"));
            m27109fZsNJMl(zEquals);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue()) {
                zzg zzgVarM32287OXoBRSAaYbL = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL();
                if (true != zEquals) {
                    str = "";
                }
                zzgVarM32287OXoBRSAaYbL.mo27247(str);
            }
            return zEquals;
        } catch (JSONException e) {
            int i2 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Fail to get debug mode response json.", e);
            return false;
        }
    }
}
