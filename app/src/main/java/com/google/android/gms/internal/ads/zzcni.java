package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcni implements zzbak {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzgda f32204EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f32205hKqkFVOX;

    public zzcni(Context context, VersionInfoParcel versionInfoParcel) {
        this.f32205hKqkFVOX = context;
        int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30273AaYbLdH)).intValue();
        int i = 2;
        if (iIntValue != 1) {
            i = (iIntValue == 2 || iIntValue != 3) ? 3 : 4;
        }
        zzgdw zzgdwVarM36884kFVOXoBRSAaY = zzgdx.m36884kFVOXoBRSAaY();
        zzgdwVarM36884kFVOXoBRSAaY.m36882Cixm(((Float) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29818qkFVOXoBRSAa)).floatValue());
        zzgdx zzgdxVar = (zzgdx) zzgdwVarM36884kFVOXoBRSAaY.m39587LdHgwGPDjtfZsNJM();
        zzgdy zzgdyVarM36893hKqkFVOXoB = zzgdz.m36893hKqkFVOXoB();
        zzgdyVarM36893hKqkFVOXoB.m36892Cixm(((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29804puWeUzyhKq)).booleanValue());
        zzgdyVarM36893hKqkFVOXoB.m36891XoBRSAaYbLdHgw(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29904ixm)).longValue());
        zzgdz zzgdzVar = (zzgdz) zzgdyVarM36893hKqkFVOXoB.m39587LdHgwGPDjtfZsNJM();
        zzgdd zzgddVarM36824qkFVOXoBRSAaY = zzgdf.m36824qkFVOXoBRSAaY();
        zzgddVarM36824qkFVOXoBRSAaY.m36815zyhKq(i);
        zzgddVarM36824qkFVOXoBRSAaY.m36816XoBRSAaYbLdHgw(versionInfoParcel.f24340hKqkFVOX);
        zzgddVarM36824qkFVOXoBRSAaY.m36818YbLdHgwGPDjtfZsN(3);
        zzgddVarM36824qkFVOXoBRSAaY.m36820Cixm(((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29531hKqkFVOX)).booleanValue());
        zzgddVarM36824qkFVOXoBRSAaY.m36819sNJMlCixm(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30336wGPDjtfZ)).intValue() == -1);
        zzgddVarM36824qkFVOXoBRSAaY.m36822VOXoBRSAaYb(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29932LdHgwGPDjtfZsNJMl)).intValue());
        zzgddVarM36824qkFVOXoBRSAaY.m36814OXoBRS(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29526qkFVOX)).longValue());
        zzgddVarM36824qkFVOXoBRSAaY.m36821YbLdHgw(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29884x4ee7de3e)).intValue());
        zzgddVarM36824qkFVOXoBRSAaY.m36817eUzyhK(zzgdxVar);
        zzgddVarM36824qkFVOXoBRSAaY.m36813xb13f1487(zzgdzVar);
        zzgda zzgdaVarM36804zyhKqkFVOX = zzgda.m36804zyhKqkFVOX(context, zzcfr.f31541zyhKqkFVOX, (zzgdf) zzgddVarM36824qkFVOXoBRSAaY.m39587LdHgwGPDjtfZsNJM());
        this.f32204EcrQTnpuWeUz = zzgdaVarM36804zyhKqkFVOX;
        zzgdaVarM36804zyhKqkFVOX.m36805EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final String mo27360DjtfZs(Context context, View view, Activity activity) {
        return this.f32204EcrQTnpuWeUz.m36806RSAaYb(context, null, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo27361RSAaYb(int i, int i2, int i3) {
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        Context context = this.f32205hKqkFVOX;
        float fM27012oBRSAaY = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, i);
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        float fM27012oBRSAaY2 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, i2);
        zzgda zzgdaVar = this.f32204EcrQTnpuWeUz;
        long j = i3;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, j, 0, fM27012oBRSAaY, fM27012oBRSAaY2, 0);
        zzgdaVar.m36810qkFVOXoBRSAaY(motionEventObtain);
        motionEventObtain.recycle();
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        float fM27012oBRSAaY3 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, i);
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, j, 2, fM27012oBRSAaY3, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, i2), 0);
        zzgdaVar.m36810qkFVOXoBRSAaY(motionEventObtain2);
        motionEventObtain2.recycle();
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        float fM27012oBRSAaY4 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, i);
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, j, 1, fM27012oBRSAaY4, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, i2), 0);
        zzgdaVar.m36810qkFVOXoBRSAaY(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo27362fZsNJMl(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final String mo27364lCixm(Context context) {
        return this.f32204EcrQTnpuWeUz.m36807ixm(context);
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo27369puWeUzyhK(StackTraceElement[] stackTraceElementArr) {
        this.f32204EcrQTnpuWeUz.m36809jtfZsNJMlC(Arrays.asList(stackTraceElementArr));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m32865zyhKqkFVOX() {
        int iM36808puWeUzyhK = this.f32204EcrQTnpuWeUz.m36808puWeUzyhK() - 1;
        if (iM36808puWeUzyhK == 1) {
            return "1.0";
        }
        if (iM36808puWeUzyhK != 2) {
            return iM36808puWeUzyhK != 3 ? "uns" : "3.0";
        }
        return "2.0";
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final String mo27371YbLdHgwGPDjtfZsN(Context context, String str, View view) {
        return this.f32204EcrQTnpuWeUz.m36811oBRSAaY(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final String mo27373jtfZsNJMlC(Context context, String str, View view, Activity activity) {
        return this.f32204EcrQTnpuWeUz.m36811oBRSAaY(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final String mo27374qkFVOXoBRSAaY(Context context) {
        return this.f32204EcrQTnpuWeUz.m36807ixm(context);
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo27376oBRSAaY(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        this.f32204EcrQTnpuWeUz.m36810qkFVOXoBRSAaY(motionEvent);
    }
}
