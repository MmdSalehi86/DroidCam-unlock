package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdzw {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzdzq f36848jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f36849oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f36844EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f36846ixm = false;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f36845RSAaYb = false;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f36847zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL();

    public zzdzw(String str, zzdzq zzdzqVar) {
        this.f36849oBRSAaY = str;
        this.f36848jtfZsNJMlC = zzdzqVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m34456EcrQTnpuWeUzy(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29920ixm)).booleanValue()) {
            Map mapM34461qkFVOXoBRSAaY = m34461qkFVOXoBRSAaY();
            mapM34461qkFVOXoBRSAaY.put("action", "adapter_init_finished");
            mapM34461qkFVOXoBRSAaY.put("ancn", str);
            this.f36844EcrQTnpuWeUzy.add(mapM34461qkFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m34457RSAaYb(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29920ixm)).booleanValue()) {
            Map mapM34461qkFVOXoBRSAaY = m34461qkFVOXoBRSAaY();
            mapM34461qkFVOXoBRSAaY.put("action", "aaia");
            mapM34461qkFVOXoBRSAaY.put("aair", "MalformedJson");
            this.f36844EcrQTnpuWeUzy.add(mapM34461qkFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m34458ixm(String str, String str2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29920ixm)).booleanValue()) {
            Map mapM34461qkFVOXoBRSAaY = m34461qkFVOXoBRSAaY();
            mapM34461qkFVOXoBRSAaY.put("action", "adapter_init_finished");
            mapM34461qkFVOXoBRSAaY.put("ancn", str);
            mapM34461qkFVOXoBRSAaY.put("rqe", str2);
            this.f36844EcrQTnpuWeUzy.add(mapM34461qkFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m34459zyhKqkFVOX(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29920ixm)).booleanValue()) {
            Map mapM34461qkFVOXoBRSAaY = m34461qkFVOXoBRSAaY();
            mapM34461qkFVOXoBRSAaY.put("action", "adapter_init_started");
            mapM34461qkFVOXoBRSAaY.put("ancn", str);
            this.f36844EcrQTnpuWeUzy.add(mapM34461qkFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized void m34460jtfZsNJMlC() {
        try {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29920ixm)).booleanValue() && !this.f36845RSAaYb) {
                Map mapM34461qkFVOXoBRSAaY = m34461qkFVOXoBRSAaY();
                mapM34461qkFVOXoBRSAaY.put("action", "init_finished");
                List list = this.f36844EcrQTnpuWeUzy;
                list.add(mapM34461qkFVOXoBRSAaY);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.f36848jtfZsNJMlC.m34448EcrQTnpuWeUzy((Map) it.next());
                }
                this.f36845RSAaYb = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Map m34461qkFVOXoBRSAaY() {
        Map mapM34447puWeUzyhK = this.f36848jtfZsNJMlC.m34447puWeUzyhK();
        mapM34447puWeUzyhK.put("tms", Long.toString(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy(), 10));
        mapM34447puWeUzyhK.put("tid", this.f36847zyhKqkFVOX.mo27216lCixm() ? "" : this.f36849oBRSAaY);
        return mapM34447puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized void m34462oBRSAaY() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29920ixm)).booleanValue() && !this.f36846ixm) {
            Map mapM34461qkFVOXoBRSAaY = m34461qkFVOXoBRSAaY();
            mapM34461qkFVOXoBRSAaY.put("action", "init_started");
            this.f36844EcrQTnpuWeUzy.add(mapM34461qkFVOXoBRSAaY);
            this.f36846ixm = true;
        }
    }
}
