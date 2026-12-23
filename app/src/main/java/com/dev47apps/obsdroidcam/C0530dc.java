package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.internal.http2.Http2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0530dc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final sNJMlCixm f18818EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public File f18819zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.dc$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public enum zyhKqkFVOX {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public C0530dc(sNJMlCixm snjmlcixm) {
        this.f18818EcrQTnpuWeUzy = snjmlcixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public AbstractC0574ec m20003EcrQTnpuWeUzy(AbstractC0574ec abstractC0574ec) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", abstractC0574ec.mo20133RSAaYb());
            jSONObject.put("Status", abstractC0574ec.mo20146qkFVOXoBRSAaY().ordinal());
            jSONObject.put("AuthToken", abstractC0574ec.mo20131EcrQTnpuWeUzy());
            jSONObject.put("RefreshToken", abstractC0574ec.mo20145jtfZsNJMlC());
            jSONObject.put("TokenCreationEpochInSecs", abstractC0574ec.mo20142puWeUzyhK());
            jSONObject.put("ExpiresInSecs", abstractC0574ec.mo20141ixm());
            jSONObject.put("FisError", abstractC0574ec.mo20149oBRSAaY());
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f18818EcrQTnpuWeUzy.m22351fZsNJMl().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(m20006zyhKqkFVOX())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return abstractC0574ec;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public AbstractC0574ec m20004RSAaYb() {
        JSONObject jSONObjectM20005ixm = m20005ixm();
        String strOptString = jSONObjectM20005ixm.optString("Fid", null);
        int iOptInt = jSONObjectM20005ixm.optInt("Status", zyhKqkFVOX.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectM20005ixm.optString("AuthToken", null);
        String strOptString3 = jSONObjectM20005ixm.optString("RefreshToken", null);
        long jOptLong = jSONObjectM20005ixm.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectM20005ixm.optLong("ExpiresInSecs", 0L);
        return AbstractC0574ec.m20130zyhKqkFVOX().mo20151RSAaYb(strOptString).mo20156qkFVOXoBRSAaY(zyhKqkFVOX.values()[iOptInt]).mo20150EcrQTnpuWeUzy(strOptString2).mo20155jtfZsNJMlC(strOptString3).mo20153puWeUzyhK(jOptLong).mo20152ixm(jOptLong2).mo20157oBRSAaY(jSONObjectM20005ixm.optString("FisError", null)).mo20154zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final JSONObject m20005ixm() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
        try {
            FileInputStream fileInputStream = new FileInputStream(m20006zyhKqkFVOX());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, Http2.INITIAL_MAX_FRAME_SIZE);
                    if (i < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final File m20006zyhKqkFVOX() {
        if (this.f18819zyhKqkFVOX == null) {
            synchronized (this) {
                try {
                    if (this.f18819zyhKqkFVOX == null) {
                        this.f18819zyhKqkFVOX = new File(this.f18818EcrQTnpuWeUzy.m22351fZsNJMl().getFilesDir(), "PersistedInstallation." + this.f18818EcrQTnpuWeUzy.m22358zyhKq() + ".json");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f18819zyhKqkFVOX;
    }
}
