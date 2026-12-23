package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
final class zzegk implements zzdfx {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzcdz f37284EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f37285hKqkFVOX;

    public zzegk(Context context, zzcdz zzcdzVar) {
        this.f37285hKqkFVOX = context;
        this.f37284EcrQTnpuWeUz = zzcdzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdfx
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public final void mo33387qkFVOXoBRSAaY(zzcbd zzcbdVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdfx
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public final void mo33388Cixm(zzfkq zzfkqVar) {
        String str = zzfkqVar.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy.f39394oBRSAaY;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzcdz zzcdzVar = this.f37284EcrQTnpuWeUz;
        Context context = this.f37285hKqkFVOX;
        zzcdzVar.m32204ixm(context, zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX.f39441RSAaYb);
        zzcdzVar.m32202qkFVOXoB(context, str);
    }
}
