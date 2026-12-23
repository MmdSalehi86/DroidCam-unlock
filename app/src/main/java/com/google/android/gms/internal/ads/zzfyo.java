package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzfyo implements zzfxj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfyp f40245EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfxg f40246RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfza f40247ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f40248zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f40249oBRSAaY;

    public zzfyo(Object obj, zzfyp zzfypVar, zzfza zzfzaVar, zzfxg zzfxgVar, boolean z) {
        this.f40248zyhKqkFVOX = obj;
        this.f40245EcrQTnpuWeUzy = zzfypVar;
        this.f40247ixm = zzfzaVar;
        this.f40246RSAaYb = zzfxgVar;
        this.f40249oBRSAaY = z;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static String m36556lCixm(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzaze zzazeVarM30628SAaYbLdH = zzazf.m30628SAaYbLdH();
        zzazeVarM30628SAaYbLdH.m30626YbLdHgw(5);
        zzazeVarM30628SAaYbLdH.m30625Cixm(zzida.m39347LdHgwGPDjtfZsNJM(bArr, 0, bArr.length));
        return Base64.encodeToString(((zzazf) zzazeVarM30628SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), 11);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final synchronized void mo36510EcrQTnpuWeUzy(String str, MotionEvent motionEvent) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map mapMo30732ixm = this.f40247ixm.mo30732ixm();
            mapMo30732ixm.put("aid", null);
            mapMo30732ixm.put("evt", motionEvent);
            Object obj = this.f40248zyhKqkFVOX;
            obj.getClass().getDeclaredMethod("he", Map.class).invoke(obj, mapMo30732ixm);
            this.f40246RSAaYb.mo36488EcrQTnpuWeUzy(Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            throw new zzfyy(2005, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final synchronized String mo36511RSAaYb(Context context, String str, View view, Activity activity) {
        byte[] bArrM36557fZsNJMl;
        try {
            Map mapZzc = this.f40247ixm.zzc();
            mapZzc.put("f", "v");
            mapZzc.put("ctx", context);
            mapZzc.put("aid", null);
            mapZzc.put("view", view);
            mapZzc.put("act", activity);
            bArrM36557fZsNJMl = m36557fZsNJMl(null, mapZzc);
            if (this.f40249oBRSAaY) {
                mapZzc.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return m36556lCixm(bArrM36557fZsNJMl);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final synchronized byte[] m36557fZsNJMl(Map map, Map map2) {
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            obj = this.f40248zyhKqkFVOX;
        } catch (Exception e) {
            this.f40246RSAaYb.mo36490ixm(2007, System.currentTimeMillis() - jCurrentTimeMillis, e);
            return null;
        }
        return (byte[]) obj.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(obj, null, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final synchronized String mo36512ixm(Context context, String str) {
        byte[] bArrM36557fZsNJMl;
        try {
            Map mapMo30730EcrQTnpuWeUzy = this.f40247ixm.mo30730EcrQTnpuWeUzy();
            mapMo30730EcrQTnpuWeUzy.put("f", "q");
            mapMo30730EcrQTnpuWeUzy.put("ctx", context);
            mapMo30730EcrQTnpuWeUzy.put("aid", null);
            bArrM36557fZsNJMl = m36557fZsNJMl(null, mapMo30730EcrQTnpuWeUzy);
            if (this.f40249oBRSAaY) {
                mapMo30730EcrQTnpuWeUzy.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return m36556lCixm(bArrM36557fZsNJMl);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized int m36558puWeUzyhK() {
        Object obj;
        try {
            obj = this.f40248zyhKqkFVOX;
        } catch (Exception e) {
            throw new zzfyy(2006, e);
        }
        return ((Integer) obj.getClass().getDeclaredMethod(NIUmUeJA.wnIbfdzzaCEdU, null).invoke(obj, null)).intValue();
    }

    @Override // com.google.android.gms.internal.ads.zzfxj
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final synchronized String mo36513zyhKqkFVOX(Context context, String str, String str2, View view, Activity activity) {
        byte[] bArrM36557fZsNJMl;
        try {
            Map mapMo30734qkFVOXoBRSAaY = this.f40247ixm.mo30734qkFVOXoBRSAaY();
            mapMo30734qkFVOXoBRSAaY.put("f", "c");
            mapMo30734qkFVOXoBRSAaY.put("ctx", context);
            mapMo30734qkFVOXoBRSAaY.put("cs", str2);
            mapMo30734qkFVOXoBRSAaY.put("aid", null);
            mapMo30734qkFVOXoBRSAaY.put("view", view);
            mapMo30734qkFVOXoBRSAaY.put("act", activity);
            bArrM36557fZsNJMl = m36557fZsNJMl(null, mapMo30734qkFVOXoBRSAaY);
            if (this.f40249oBRSAaY) {
                mapMo30734qkFVOXoBRSAaY.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return m36556lCixm(bArrM36557fZsNJMl);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized boolean m36559jtfZsNJMlC() {
        Object obj;
        try {
            obj = this.f40248zyhKqkFVOX;
        } catch (Exception e) {
            throw new zzfyy(2001, e);
        }
        return ((Boolean) obj.getClass().getDeclaredMethod("init", null).invoke(obj, null)).booleanValue();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized void m36560qkFVOXoBRSAaY() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = this.f40248zyhKqkFVOX;
            obj.getClass().getDeclaredMethod("close", null).invoke(obj, null);
            this.f40246RSAaYb.mo36488EcrQTnpuWeUzy(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            throw new zzfyy(2003, e);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfyp m36561oBRSAaY() {
        return this.f40245EcrQTnpuWeUzy;
    }
}
