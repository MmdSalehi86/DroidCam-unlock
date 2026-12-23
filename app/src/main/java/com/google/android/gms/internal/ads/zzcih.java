package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.dev47apps.obsdroidcam.CG;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcih implements zzhp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhp f31753EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public zzht f31754DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f31755RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public volatile zzbhb f31757lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f31758ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Uri f31759puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f31760zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public InputStream f31762jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f31763qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f31764oBRSAaY;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f31756fZsNJMl = false;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f31761YbLdHgwGPDjtfZsN = false;

    public zzcih(Context context, zzhp zzhpVar, String str, int i, zzin zzinVar, zzcig zzcigVar) {
        this.f31760zyhKqkFVOX = context;
        this.f31753EcrQTnpuWeUzy = zzhpVar;
        this.f31758ixm = str;
        this.f31755RSAaYb = i;
        new AtomicLong(-1L);
        this.f31764oBRSAaY = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29513x2c73e2ee)).booleanValue();
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        return this.f31759puWeUzyhK;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo32545EcrQTnpuWeUzy(zzin zzinVar) {
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m32546ixm() {
        if (!this.f31764oBRSAaY) {
            return false;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29556x2afb572)).booleanValue() || this.f31756fZsNJMl) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30033WeUzyhKqkFVOX)).booleanValue() && !this.f31761YbLdHgwGPDjtfZsN;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public /* synthetic */ Map mo32547puWeUzyhK() {
        return CG.m17172zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws IOException {
        Long l;
        if (this.f31763qkFVOXoBRSAaY) {
            throw new IOException("Attempt to open an already open CacheDataSource.");
        }
        this.f31763qkFVOXoBRSAaY = true;
        Uri uri = zzhtVar.f42773zyhKqkFVOX;
        this.f31759puWeUzyhK = uri;
        this.f31754DjtfZs = zzhtVar;
        this.f31757lCixm = zzbhb.m31057x30d4d93a(uri);
        zzbgy zzbgyVarM31041ixm = null;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29508JMlCi)).booleanValue()) {
            if (this.f31757lCixm != null) {
                this.f31757lCixm.f29330lCixm = zzhtVar.f42776oBRSAaY;
                this.f31757lCixm.f29335ZsNJMlCixm = zzgua.m37411zyhKqkFVOX(this.f31758ixm);
                this.f31757lCixm.f29331EcrQTnpuWeU = this.f31755RSAaYb;
                zzbgyVarM31041ixm = com.google.android.gms.ads.internal.zzt.m27412zyhKq().m31041ixm(this.f31757lCixm);
            }
            if (zzbgyVarM31041ixm != null && zzbgyVarM31041ixm.m31052zyhKqkFVOX()) {
                this.f31756fZsNJMl = zzbgyVarM31041ixm.m31053sNJMlC();
                this.f31761YbLdHgwGPDjtfZsN = zzbgyVarM31041ixm.m31050xm();
                if (!m32546ixm()) {
                    this.f31762jtfZsNJMlC = zzbgyVarM31041ixm.m31048x30d4d93a();
                    return -1L;
                }
            }
        } else if (this.f31757lCixm != null) {
            this.f31757lCixm.f29330lCixm = zzhtVar.f42776oBRSAaY;
            this.f31757lCixm.f29335ZsNJMlCixm = zzgua.m37411zyhKqkFVOX(this.f31758ixm);
            this.f31757lCixm.f29331EcrQTnpuWeU = this.f31755RSAaYb;
            if (this.f31757lCixm.f29334zyhKqkFVO) {
                l = (Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30346YbLdHgwGPDjtfZsNJ);
            } else {
                l = (Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30036PDjtfZsNJMlCix);
            }
            long jLongValue = l.longValue();
            com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
            com.google.android.gms.ads.internal.zzt.m27420jtfZsNJMlC();
            Future futureM31067zyhKqkFVOX = zzbhm.m31067zyhKqkFVOX(this.f31760zyhKqkFVOX, this.f31757lCixm);
            try {
                try {
                    zzbhn zzbhnVar = (zzbhn) futureM31067zyhKqkFVOX.get(jLongValue, TimeUnit.MILLISECONDS);
                    zzbhnVar.m31071ixm();
                    this.f31756fZsNJMl = zzbhnVar.m31070RSAaYb();
                    this.f31761YbLdHgwGPDjtfZsN = zzbhnVar.m31072jtfZsNJMlC();
                    zzbhnVar.m31073oBRSAaY();
                    if (!m32546ixm()) {
                        this.f31762jtfZsNJMlC = zzbhnVar.m31069EcrQTnpuWeUzy();
                    }
                } catch (InterruptedException unused) {
                    futureM31067zyhKqkFVOX.cancel(false);
                    Thread.currentThread().interrupt();
                } catch (ExecutionException | TimeoutException unused2) {
                    futureM31067zyhKqkFVOX.cancel(false);
                }
            } catch (Throwable unused3) {
            }
            com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
            throw null;
        }
        if (this.f31757lCixm != null) {
            zzhs zzhsVarM38716EcrQTnpuWeUzy = zzhtVar.m38716EcrQTnpuWeUzy();
            zzhsVarM38716EcrQTnpuWeUzy.m38600zyhKqkFVOX(Uri.parse(this.f31757lCixm.f29339hKqkFVOX));
            this.f31754DjtfZs = zzhsVarM38716EcrQTnpuWeUzy.m38601oBRSAaY();
        }
        return this.f31753EcrQTnpuWeUzy.mo32548zyhKqkFVOX(this.f31754DjtfZs);
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo32549qkFVOXoBRSAaY() throws IOException {
        if (!this.f31763qkFVOXoBRSAaY) {
            throw new IOException("Attempt to close an already closed CacheDataSource.");
        }
        this.f31763qkFVOXoBRSAaY = false;
        this.f31759puWeUzyhK = null;
        InputStream inputStream = this.f31762jtfZsNJMlC;
        if (inputStream == null) {
            this.f31753EcrQTnpuWeUzy.mo32549qkFVOXoBRSAaY();
        } else {
            IOUtils.m28764zyhKqkFVOX(inputStream);
            this.f31762jtfZsNJMlC = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f31763qkFVOXoBRSAaY) {
            throw new IOException("Attempt to read closed CacheDataSource.");
        }
        InputStream inputStream = this.f31762jtfZsNJMlC;
        return inputStream != null ? inputStream.read(bArr, i, i2) : this.f31753EcrQTnpuWeUzy.mo29380VOXoBRSAaYb(bArr, i, i2);
    }
}
