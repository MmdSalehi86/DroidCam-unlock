package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC1287uF;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbtw implements zzbsn, zzbtv {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final HashSet f30914EcrQTnpuWeUz = new HashSet();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzbtv f30915hKqkFVOX;

    public zzbtw(zzbtv zzbtvVar) {
        this.f30915hKqkFVOX = zzbtvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbsn, com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo31708EcrQTnpuWeUzy(String str) {
        this.f30915hKqkFVOX.mo31708EcrQTnpuWeUzy(str);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m31748RSAaYb() {
        HashSet<AbstractMap.SimpleEntry> hashSet = this.f30914EcrQTnpuWeUz;
        for (AbstractMap.SimpleEntry simpleEntry : hashSet) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Unregistering eventhandler: ".concat(String.valueOf(((zzbpq) simpleEntry.getValue()).toString())));
            this.f30915hKqkFVOX.mo31727oBRSAaY((String) simpleEntry.getKey(), (zzbpq) simpleEntry.getValue());
        }
        hashSet.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzbtv
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo31722EcrQTnpuWeU(String str, zzbpq zzbpqVar) {
        this.f30915hKqkFVOX.mo31722EcrQTnpuWeU(str, zzbpqVar);
        this.f30914EcrQTnpuWeUz.add(new AbstractMap.SimpleEntry(str, zzbpqVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbsm
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public /* synthetic */ void mo31706XoBRSAaYbLdH(String str, Map map) {
        AbstractC1287uF.m21580RSAaYb(this, str, map);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public /* synthetic */ void mo31725ixm(String str, JSONObject jSONObject) {
        AbstractC1287uF.m21582zyhKqkFVOX(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzbsn, com.google.android.gms.internal.ads.zzbsm
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo31707zyhKqkFVOX(String str, JSONObject jSONObject) {
        AbstractC1287uF.m21581ixm(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzbsn, com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public /* synthetic */ void mo31709qkFVOXoBRSAaY(String str, String str2) {
        AbstractC1287uF.m21579EcrQTnpuWeUzy(this, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzbtv
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo31727oBRSAaY(String str, zzbpq zzbpqVar) {
        this.f30915hKqkFVOX.mo31727oBRSAaY(str, zzbpqVar);
        this.f30914EcrQTnpuWeUz.remove(new AbstractMap.SimpleEntry(str, zzbpqVar));
    }
}
