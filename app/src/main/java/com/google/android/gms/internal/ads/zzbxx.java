package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.google.android.gms.ads.impl.R;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbxx extends zzbyg {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Context f31052RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String f31053lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f31054ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f31055puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f31056jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long f31057qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f31058oBRSAaY;

    public zzbxx(zzcku zzckuVar, Map map) {
        super(zzckuVar, "createCalendarEvent");
        this.f31054ixm = map;
        this.f31052RSAaYb = zzckuVar.mo32494puWeUzyhK();
        this.f31058oBRSAaY = m31970YbLdHgwGPDjtfZsN("description");
        this.f31055puWeUzyhK = m31970YbLdHgwGPDjtfZsN("summary");
        this.f31056jtfZsNJMlC = m31966DjtfZs("start_ticks");
        this.f31057qkFVOXoBRSAaY = m31966DjtfZs("end_ticks");
        this.f31053lCixm = m31970YbLdHgwGPDjtfZsN("location");
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final long m31966DjtfZs(String str) {
        String str2 = (String) this.f31054ixm.get(str);
        if (str2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ Context m31967fZsNJMl() {
        return this.f31052RSAaYb;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Intent m31968lCixm() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", this.f31058oBRSAaY);
        data.putExtra("eventLocation", this.f31053lCixm);
        data.putExtra("description", this.f31055puWeUzyhK);
        long j = this.f31056jtfZsNJMlC;
        if (j > -1) {
            data.putExtra("beginTime", j);
        }
        long j2 = this.f31057qkFVOXoBRSAaY;
        if (j2 > -1) {
            data.putExtra("endTime", j2);
        }
        data.setFlags(268435456);
        return data;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m31969puWeUzyhK() {
        Context context = this.f31052RSAaYb;
        if (context == null) {
            m31991EcrQTnpuWeUzy("Activity context is not available.");
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        if (!new zzbhx(context).m31334EcrQTnpuWeUzy()) {
            m31991EcrQTnpuWeUzy("This feature is not available on the device.");
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        AlertDialog.Builder builderM27305zyhKq = com.google.android.gms.ads.internal.util.zzs.m27305zyhKq(context);
        Resources resourcesM32267lCixm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32267lCixm();
        builderM27305zyhKq.setTitle(resourcesM32267lCixm != null ? resourcesM32267lCixm.getString(R.string.s5) : "Create calendar event");
        builderM27305zyhKq.setMessage(resourcesM32267lCixm != null ? resourcesM32267lCixm.getString(R.string.s6) : "Allow Ad to create a calendar event?");
        builderM27305zyhKq.setPositiveButton(resourcesM32267lCixm != null ? resourcesM32267lCixm.getString(R.string.s3) : "Accept", new zzbxv(this));
        builderM27305zyhKq.setNegativeButton(resourcesM32267lCixm != null ? resourcesM32267lCixm.getString(R.string.s4) : "Decline", new zzbxw(this));
        builderM27305zyhKq.create().show();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final String m31970YbLdHgwGPDjtfZsN(String str) {
        Map map = this.f31054ixm;
        return TextUtils.isEmpty((CharSequence) map.get(str)) ? "" : (String) map.get(str);
    }
}
