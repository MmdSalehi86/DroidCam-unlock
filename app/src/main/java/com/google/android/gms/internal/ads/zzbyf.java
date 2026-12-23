package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyf extends zzbyg implements zzbpq {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f31091DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Context f31092RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f31093fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f31094lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f31095RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f31096qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzcku f31097ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public float f31098puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f31099YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f31100zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzbhx f31101jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public DisplayMetrics f31102qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final WindowManager f31103oBRSAaY;

    public zzbyf(zzcku zzckuVar, Context context, zzbhx zzbhxVar) {
        super(zzckuVar, "");
        this.f31094lCixm = -1;
        this.f31093fZsNJMl = -1;
        this.f31091DjtfZs = -1;
        this.f31096qkFVOXoB = -1;
        this.f31100zyhKq = -1;
        this.f31095RSAaYbLdHgwGP = -1;
        this.f31097ixm = zzckuVar;
        this.f31092RSAaYb = context;
        this.f31101jtfZsNJMlC = zzbhxVar;
        this.f31103oBRSAaY = (WindowManager) context.getSystemService("window");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060 A[PHI: r4
  0x0060: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:11:0x003f, B:17:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m31990puWeUzyhK(int i, int i2) {
        int i3;
        Context context = this.f31092RSAaYb;
        int i4 = 0;
        if (context instanceof Activity) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            i3 = com.google.android.gms.ads.internal.util.zzs.m27286sNJMlCixm((Activity) context)[0];
        } else {
            i3 = 0;
        }
        zzcku zzckuVar = this.f31097ixm;
        if (zzckuVar.mo32708YbLdHgw() == null || !zzckuVar.mo32708YbLdHgw().m32857qkFVOXoBRSAaY()) {
            int width = zzckuVar.getWidth();
            int height = zzckuVar.getHeight();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29698fZsNJMlCix)).booleanValue()) {
                if (width == 0) {
                    width = zzckuVar.mo32708YbLdHgw() != null ? zzckuVar.mo32708YbLdHgw().f32194ixm : 0;
                }
                if (height != 0) {
                    i4 = height;
                } else if (zzckuVar.mo32708YbLdHgw() != null) {
                    i4 = zzckuVar.mo32708YbLdHgw().f32193EcrQTnpuWeUzy;
                }
            } else {
                i4 = height;
            }
            this.f31100zyhKq = com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27014DjtfZs(context, width);
            this.f31095RSAaYbLdHgwGP = com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27014DjtfZs(context, i4);
        }
        m31996oBRSAaY(i, i2 - i3, this.f31100zyhKq, this.f31095RSAaYbLdHgwGP);
        zzckuVar.mo32722tfZsNJMlCixm().mo32743fZsNJMlCix(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        JSONObject jSONObjectPut;
        this.f31102qkFVOXoBRSAaY = new DisplayMetrics();
        Display defaultDisplay = this.f31103oBRSAaY.getDefaultDisplay();
        defaultDisplay.getMetrics(this.f31102qkFVOXoBRSAaY);
        this.f31098puWeUzyhK = this.f31102qkFVOXoBRSAaY.density;
        this.f31099YbLdHgwGPDjtfZsN = defaultDisplay.getRotation();
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        DisplayMetrics displayMetrics = this.f31102qkFVOXoBRSAaY;
        this.f31094lCixm = com.google.android.gms.ads.internal.util.client.zzf.m27003ixm(displayMetrics, displayMetrics.widthPixels);
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        DisplayMetrics displayMetrics2 = this.f31102qkFVOXoBRSAaY;
        this.f31093fZsNJMl = com.google.android.gms.ads.internal.util.client.zzf.m27003ixm(displayMetrics2, displayMetrics2.heightPixels);
        zzcku zzckuVar = this.f31097ixm;
        Activity activityMo32494puWeUzyhK = zzckuVar.mo32494puWeUzyhK();
        if (activityMo32494puWeUzyhK == null || activityMo32494puWeUzyhK.getWindow() == null) {
            this.f31091DjtfZs = this.f31094lCixm;
            this.f31096qkFVOXoB = this.f31093fZsNJMl;
        } else {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            int[] iArrM27308xm = com.google.android.gms.ads.internal.util.zzs.m27308xm(activityMo32494puWeUzyhK);
            com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
            this.f31091DjtfZs = com.google.android.gms.ads.internal.util.client.zzf.m27003ixm(this.f31102qkFVOXoBRSAaY, iArrM27308xm[0]);
            com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
            this.f31096qkFVOXoB = com.google.android.gms.ads.internal.util.client.zzf.m27003ixm(this.f31102qkFVOXoBRSAaY, iArrM27308xm[1]);
        }
        if (zzckuVar.mo32708YbLdHgw().m32857qkFVOXoBRSAaY()) {
            this.f31100zyhKq = this.f31094lCixm;
            this.f31095RSAaYbLdHgwGP = this.f31093fZsNJMl;
        } else {
            zzckuVar.measure(0, 0);
        }
        m31995qkFVOXoBRSAaY(this.f31094lCixm, this.f31093fZsNJMl, this.f31091DjtfZs, this.f31096qkFVOXoB, this.f31098puWeUzyhK, this.f31099YbLdHgwGPDjtfZsN);
        zzbye zzbyeVar = new zzbye();
        zzbhx zzbhxVar = this.f31101jtfZsNJMlC;
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        zzbyeVar.m31980EcrQTnpuWeUzy(zzbhxVar.m31335ixm(intent));
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        zzbyeVar.m31986zyhKqkFVOX(zzbhxVar.m31335ixm(intent2));
        zzbyeVar.m31984ixm(zzbhxVar.m31334EcrQTnpuWeUzy());
        zzbyeVar.m31981RSAaYb(zzbhxVar.m31336zyhKqkFVOX());
        zzbyeVar.m31989oBRSAaY(true);
        boolean zM31987jtfZsNJMlC = zzbyeVar.m31987jtfZsNJMlC();
        boolean zM31988qkFVOXoBRSAaY = zzbyeVar.m31988qkFVOXoBRSAaY();
        boolean zM31985puWeUzyhK = zzbyeVar.m31985puWeUzyhK();
        boolean zM31983lCixm = zzbyeVar.m31983lCixm();
        try {
            jSONObjectPut = new JSONObject().put("sms", zM31987jtfZsNJMlC).put("tel", zM31988qkFVOXoBRSAaY).put("calendar", zM31985puWeUzyhK).put("storePicture", zM31983lCixm).put("inlineVideo", zzbyeVar.m31982fZsNJMl());
        } catch (JSONException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error occurred while obtaining the MRAID capabilities.", e);
            jSONObjectPut = null;
        }
        zzckuVar.mo31707zyhKqkFVOX("onDeviceFeaturesReceived", jSONObjectPut);
        int[] iArr = new int[2];
        zzckuVar.getLocationOnScreen(iArr);
        Context context = this.f31092RSAaYb;
        m31990puWeUzyhK(com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27014DjtfZs(context, iArr[0]), com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27014DjtfZs(context, iArr[1]));
        if (com.google.android.gms.ads.internal.util.client.zzo.m27053fZsNJMl(2)) {
            com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(KLiisXuGtUW.oPV);
        }
        m31993ixm(zzckuVar.mo32491RSAaYbLdHgwGP().f24340hKqkFVOX);
    }
}
