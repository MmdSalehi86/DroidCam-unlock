package com.dev47apps.obsdroidcam;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import androidx.media3.database.KFkI.NSeizlmZ;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㣗ìḥgὸw㖦á㗀GⶤP㯽DჵjᕕÇᆞt㳅âↀÛ㫊fẟÁ㪵à㧃Z㽼èサÙ㞀sᠮNႀJ㒛Àύð㘩M㩼éሊúფl㶈þ㙵ù㮀ò, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2282gwGPDjtfZsNJMl {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String[] f23027ixm = {"*", "FCM", "GCM", ""};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f23028EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SharedPreferences f23029zyhKqkFVOX;

    public C2282gwGPDjtfZsNJMl(sNJMlCixm snjmlcixm) {
        this.f23029zyhKqkFVOX = snjmlcixm.m22351fZsNJMl().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f23028EcrQTnpuWeUzy = m25439EcrQTnpuWeUzy(snjmlcixm);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m25439EcrQTnpuWeUzy(sNJMlCixm snjmlcixm) {
        String strM24404RSAaYb = snjmlcixm.m22355qkFVOXoB().m24404RSAaYb();
        if (strM24404RSAaYb != null) {
            return strM24404RSAaYb;
        }
        String strM24405ixm = snjmlcixm.m22355qkFVOXoB().m24405ixm();
        if (!strM24405ixm.startsWith("1:") && !strM24405ixm.startsWith("2:")) {
            return strM24405ixm;
        }
        String[] strArrSplit = strM24405ixm.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m25441RSAaYb(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public String m25442lCixm() {
        synchronized (this.f23029zyhKqkFVOX) {
            try {
                for (String str : f23027ixm) {
                    String string = this.f23029zyhKqkFVOX.getString(m25444zyhKqkFVOX(this.f23028EcrQTnpuWeUzy, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = m25441RSAaYb(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String m25443puWeUzyhK() {
        synchronized (this.f23029zyhKqkFVOX) {
            try {
                String string = this.f23029zyhKqkFVOX.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyM25447oBRSAaY = m25447oBRSAaY(string);
                if (publicKeyM25447oBRSAaY == null) {
                    return null;
                }
                return m25440ixm(publicKeyM25447oBRSAaY);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m25444zyhKqkFVOX(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String m25445jtfZsNJMlC() {
        synchronized (this.f23029zyhKqkFVOX) {
            try {
                String strM25446qkFVOXoBRSAaY = m25446qkFVOXoBRSAaY();
                if (strM25446qkFVOXoBRSAaY != null) {
                    return strM25446qkFVOXoBRSAaY;
                }
                return m25443puWeUzyhK();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String m25446qkFVOXoBRSAaY() {
        String string;
        synchronized (this.f23029zyhKqkFVOX) {
            string = this.f23029zyhKqkFVOX.getString("|S|id", null);
        }
        return string;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final PublicKey m25447oBRSAaY(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            Log.w("ContentValues", "Invalid key stored " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m25440ixm(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", NSeizlmZ.AxJ);
            return null;
        }
    }
}
