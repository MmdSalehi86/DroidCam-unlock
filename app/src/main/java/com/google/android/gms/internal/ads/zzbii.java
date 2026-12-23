package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbii {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f29472zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f29470EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f29471ixm = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m31364EcrQTnpuWeUzy(zzbih zzbihVar) {
        this.f29470EcrQTnpuWeUzy.add(zzbihVar);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m31365RSAaYb(SharedPreferences.Editor editor, int i, JSONObject jSONObject) {
        for (zzbih zzbihVar : this.f29472zyhKqkFVOX) {
            if (zzbihVar.m31360qkFVOXoB() == 1) {
                zzbihVar.mo31351EcrQTnpuWeUzy(editor, zzbihVar.mo31353ixm(jSONObject));
            }
        }
        if (jSONObject != null) {
            editor.putString("flag_configuration", jSONObject.toString());
        } else {
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Flag Json is null.");
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m31366ixm(zzbih zzbihVar) {
        this.f29471ixm.add(zzbihVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31367zyhKqkFVOX(zzbih zzbihVar) {
        this.f29472zyhKqkFVOX.add(zzbihVar);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final List m31368jtfZsNJMlC() {
        List listM31369oBRSAaY = m31369oBRSAaY();
        Iterator it = this.f29471ixm.iterator();
        while (it.hasNext()) {
            String str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb((zzbih) it.next());
            if (!TextUtils.isEmpty(str)) {
                listM31369oBRSAaY.add(str);
            }
        }
        listM31369oBRSAaY.addAll(zzbir.m31384EcrQTnpuWeUzy());
        return listM31369oBRSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List m31369oBRSAaY() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f29470EcrQTnpuWeUzy.iterator();
        while (it.hasNext()) {
            String str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb((zzbih) it.next());
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        arrayList.addAll(zzbir.m31386zyhKqkFVOX());
        return arrayList;
    }
}
