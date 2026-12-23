package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdzk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzdzl f36808EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f36809zyhKqkFVOX;

    public zzdzk(zzdzl zzdzlVar) {
        Objects.requireNonNull(zzdzlVar);
        this.f36808EcrQTnpuWeUzy = zzdzlVar;
        this.f36809zyhKqkFVOX = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdzk m34426EcrQTnpuWeUzy(zzfkf zzfkfVar) {
        m34430ixm("aai", zzfkfVar.f39320sNJMlCixm);
        m34430ixm("request_id", zzfkfVar.f39296x30d4d93a);
        m34430ixm("ad_format", zzfkf.m35603zyhKqkFVOX(zzfkfVar.f39284EcrQTnpuWeUzy));
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34427RSAaYb() {
        this.f36808EcrQTnpuWeUzy.m34437RSAaYb().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdzj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36807hKqkFVOX.m34431puWeUzyhK();
            }
        });
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ zzdzk m34428fZsNJMl() {
        this.f36809zyhKqkFVOX.putAll(this.f36808EcrQTnpuWeUzy.m34440oBRSAaY());
        return this;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ void m34429lCixm() {
        this.f36808EcrQTnpuWeUzy.m34438ixm().m34452jtfZsNJMlC(this.f36809zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdzk m34430ixm(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f36809zyhKqkFVOX.put(str, str2);
        }
        return this;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ void m34431puWeUzyhK() {
        this.f36808EcrQTnpuWeUzy.m34438ixm().m34448EcrQTnpuWeUzy(this.f36809zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzdzk m34432zyhKqkFVOX(zzfki zzfkiVar) {
        m34430ixm("gqi", zzfkiVar.f39375EcrQTnpuWeUzy);
        return this;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m34433jtfZsNJMlC() {
        this.f36808EcrQTnpuWeUzy.m34437RSAaYb().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdzi
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36806hKqkFVOX.m34429lCixm();
            }
        });
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String m34434qkFVOXoBRSAaY() {
        return this.f36808EcrQTnpuWeUzy.m34438ixm().m34450ixm(this.f36809zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.client.zzt m34435oBRSAaY() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29506FVOXo)).booleanValue()) {
            m34427RSAaYb();
            return com.google.android.gms.ads.internal.util.client.zzt.SUCCESS;
        }
        zzdzl zzdzlVar = this.f36808EcrQTnpuWeUzy;
        return zzdzlVar.m34438ixm().m34454oBRSAaY(this.f36809zyhKqkFVOX);
    }
}
