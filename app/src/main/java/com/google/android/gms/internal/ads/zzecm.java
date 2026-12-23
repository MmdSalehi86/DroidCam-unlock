package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdwz f37010EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzebw f37013zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f37014oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f37012ixm = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f37011RSAaYb = new ArrayList();

    public zzecm(zzebw zzebwVar, zzdwz zzdwzVar) {
        this.f37013zyhKqkFVOX = zzebwVar;
        this.f37010EcrQTnpuWeUzy = zzdwzVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final JSONArray m34582EcrQTnpuWeUzy() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f37012ixm) {
            try {
                if (!this.f37014oBRSAaY) {
                    zzebw zzebwVar = this.f37013zyhKqkFVOX;
                    if (!zzebwVar.m34558oBRSAaY()) {
                        m34585zyhKqkFVOX();
                        return jSONArray;
                    }
                    m34584ixm(zzebwVar.m34539RSAaYb());
                }
                Iterator it = this.f37011RSAaYb.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((zzecl) it.next()).m34581zyhKqkFVOX());
                }
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m34584ixm(List list) {
        zzdwy zzdwyVarM34334ixm;
        zzdwy zzdwyVarM34334ixm2;
        zzbxq zzbxqVar;
        synchronized (this.f37012ixm) {
            try {
                if (this.f37014oBRSAaY) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbrp zzbrpVar = (zzbrp) it.next();
                    String string = (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29663fZsNJMlCix)).booleanValue() || (zzdwyVarM34334ixm2 = this.f37010EcrQTnpuWeUzy.m34334ixm(zzbrpVar.f30825hKqkFVOX)) == null || (zzbxqVar = zzdwyVarM34334ixm2.f36629ixm) == null) ? "" : zzbxqVar.toString();
                    String str = string;
                    boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30215RSAaYbLdH)).booleanValue() && (zzdwyVarM34334ixm = this.f37010EcrQTnpuWeUzy.m34334ixm(zzbrpVar.f30825hKqkFVOX)) != null && zzdwyVarM34334ixm.f36628RSAaYb;
                    List list2 = this.f37011RSAaYb;
                    String str2 = zzbrpVar.f30825hKqkFVOX;
                    list2.add(new zzecl(str2, str, this.f37010EcrQTnpuWeUzy.m34333RSAaYb(str2), zzbrpVar.f30824EcrQTnpuWeUz ? 1 : 0, zzbrpVar.f30823RSAaY, zzbrpVar.f30822VOXoBRSAa, z));
                }
                this.f37014oBRSAaY = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34585zyhKqkFVOX() {
        this.f37013zyhKqkFVOX.m34537EcrQTnpuWeUzy(new zzeck(this));
    }
}
