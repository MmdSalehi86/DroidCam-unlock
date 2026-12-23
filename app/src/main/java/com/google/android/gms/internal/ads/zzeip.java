package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeip implements zzfok {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f37396RSAaYb = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfpw f37397EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfqg f37398ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f37399zyhKqkFVOX;

    public zzeip(String str, zzfqg zzfqgVar, zzfpw zzfpwVar) {
        this.f37399zyhKqkFVOX = str;
        this.f37398ixm = zzfqgVar;
        this.f37397EcrQTnpuWeUzy = zzfpwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ Object mo33448RSAaYb(Object obj) throws zzeed {
        zzeed zzeedVar;
        String strJoin;
        byte[] bArr;
        JSONObject jSONObjectM34802zyhKqkFVOX;
        String strConcat;
        zzeio zzeioVar = (zzeio) obj;
        int iOptInt = zzeioVar.m34802zyhKqkFVOX().optInt("http_timeout_millis", 60000);
        zzcbf zzcbfVarM34801EcrQTnpuWeUzy = zzeioVar.m34801EcrQTnpuWeUzy();
        if (zzcbfVarM34801EcrQTnpuWeUzy.m32071zyhKqkFVOX() != -2) {
            if (zzcbfVarM34801EcrQTnpuWeUzy.m32071zyhKqkFVOX() == 1) {
                if (zzcbfVarM34801EcrQTnpuWeUzy.m32063EcrQTnpuWeUzy() != null) {
                    strJoin = TextUtils.join(", ", zzcbfVarM34801EcrQTnpuWeUzy.m32063EcrQTnpuWeUzy());
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(strJoin);
                } else {
                    strJoin = "";
                }
                zzeedVar = new zzeed(2, "Error building request URL: ".concat(String.valueOf(strJoin)));
            } else {
                zzeedVar = new zzeed(1);
            }
            zzfqg zzfqgVar = this.f37398ixm;
            zzfpw zzfpwVar = this.f37397EcrQTnpuWeUzy;
            zzfpwVar.mo35927ixm(zzeedVar);
            zzfpwVar.mo35922vIEcrQTnpuWeU(false);
            zzfqgVar.m35994zyhKqkFVOX(zzfpwVar);
            throw zzeedVar;
        }
        HashMap map = new HashMap();
        if (zzeioVar.m34801EcrQTnpuWeUzy().m32074qkFVOXoBRSAaY()) {
            String str = this.f37399zyhKqkFVOX;
            if (!TextUtils.isEmpty(str)) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29700gwGPDjtfZsNJ)).booleanValue()) {
                    if (TextUtils.isEmpty(str)) {
                        strConcat = "";
                    } else {
                        Matcher matcher = f37396RSAaYb.matcher(str);
                        strConcat = "";
                        while (matcher.find()) {
                            String strGroup = matcher.group(1);
                            if (strGroup != null) {
                                Locale locale = Locale.ROOT;
                                if (strGroup.toLowerCase(locale).startsWith("id=") || strGroup.toLowerCase(locale).startsWith("ide=")) {
                                    if (!TextUtils.isEmpty(strConcat)) {
                                        strConcat = strConcat.concat("; ");
                                    }
                                    strConcat = strConcat.concat(strGroup);
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strConcat)) {
                        map.put("Cookie", strConcat);
                    }
                } else {
                    map.put("Cookie", str);
                }
            }
        }
        if (zzeioVar.m34801EcrQTnpuWeUzy().m32073jtfZsNJMlC() && (jSONObjectM34802zyhKqkFVOX = zzeioVar.m34802zyhKqkFVOX()) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObjectM34802zyhKqkFVOX.optJSONObject("pii");
            if (jSONObjectOptJSONObject != null) {
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos", ""))) {
                    map.put("x-afma-drt-cookie", jSONObjectOptJSONObject.optString("doritos", ""));
                }
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos_v2", ""))) {
                    map.put("x-afma-drt-v2-cookie", jSONObjectOptJSONObject.optString("doritos_v2", ""));
                }
            } else {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("DSID signal does not exist.");
            }
        }
        byte[] byteArray = new byte[0];
        if (TextUtils.isEmpty(zzeioVar.m34801EcrQTnpuWeUzy().m32065RSAaYb())) {
            bArr = byteArray;
        } else {
            byte[] bytes = zzeioVar.m34801EcrQTnpuWeUzy().m32065RSAaYb().getBytes(StandardCharsets.UTF_8);
            if (zzeioVar.m34801EcrQTnpuWeUzy().m32068qkFVOXoB()) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bytes);
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("gzip compression failed, sending uncompressed.", e);
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "PrepareRequestFunction.apply");
                    byteArray = null;
                }
                if (byteArray != null) {
                    map.put("Content-Encoding", "gzip");
                    bArr = byteArray;
                }
            }
            bArr = bytes;
        }
        String strM32064DjtfZs = !TextUtils.isEmpty(zzeioVar.m34801EcrQTnpuWeUzy().m32064DjtfZs()) ? zzeioVar.m34801EcrQTnpuWeUzy().m32064DjtfZs() : "";
        zzfqg zzfqgVar2 = this.f37398ixm;
        zzfpw zzfpwVar2 = this.f37397EcrQTnpuWeUzy;
        zzfpwVar2.mo35922vIEcrQTnpuWeU(true);
        zzfqgVar2.m35994zyhKqkFVOX(zzfpwVar2);
        return new zzeik(zzeioVar.m34801EcrQTnpuWeUzy().m32075oBRSAaY(), iOptInt, map, bArr, strM32064DjtfZs, zzeioVar.m34801EcrQTnpuWeUzy().m32073jtfZsNJMlC());
    }
}
