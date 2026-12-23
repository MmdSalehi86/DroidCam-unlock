package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzdqp implements zzblr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f36073EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzdrq f36074zyhKqkFVOX;

    public zzdqp(zzdrq zzdrqVar, ViewGroup viewGroup) {
        this.f36074zyhKqkFVOX = zzdrqVar;
        this.f36073EcrQTnpuWeUzy = viewGroup;
    }

    @Override // com.google.android.gms.internal.ads.zzblr
    public final JSONObject zzc() {
        return this.f36074zyhKqkFVOX.mo34108EcrQTnpuWeU();
    }

    @Override // com.google.android.gms.internal.ads.zzblr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo31503EcrQTnpuWeUzy(MotionEvent motionEvent) {
        this.f36074zyhKqkFVOX.onTouch(null, motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzblr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo31504zyhKqkFVOX() {
        zzgwm zzgwmVar = zzdqo.f36058YbLdHgw;
        zzdrq zzdrqVar = this.f36074zyhKqkFVOX;
        Map mapMo34111puWeUzyhK = zzdrqVar.mo34111puWeUzyhK();
        if (mapMo34111puWeUzyhK == null) {
            return;
        }
        int size = zzgwmVar.size();
        int i = 0;
        while (i < size) {
            Object obj = mapMo34111puWeUzyhK.get((String) zzgwmVar.get(i));
            i++;
            if (obj != null) {
                zzdrqVar.onClick(this.f36073EcrQTnpuWeUzy);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzblr
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final JSONObject mo31505qkFVOXoBRSAaY() {
        return this.f36074zyhKqkFVOX.mo34115OXoBRSAaYbL();
    }
}
