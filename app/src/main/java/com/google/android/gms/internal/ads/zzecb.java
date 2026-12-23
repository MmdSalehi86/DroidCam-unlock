package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.util.Base64;
import com.google.android.gms.common.wrappers.Wrappers;
import java.io.ByteArrayOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ApplicationInfo f36962EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f36965zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f36966oBRSAaY = "";

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f36964ixm = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30141RSAaYbLd)).intValue();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f36963RSAaYb = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29728BRSAaYbLdHgwGPDj)).intValue();

    public zzecb(Context context) {
        this.f36965zyhKqkFVOX = context;
        this.f36962EcrQTnpuWeUzy = context.getApplicationInfo();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final JSONObject m34565zyhKqkFVOX() throws JSONException {
        String strM27291Cixm;
        String strEncodeToString;
        JSONObject jSONObject = new JSONObject();
        try {
            Context context = this.f36965zyhKqkFVOX;
            String str = this.f36962EcrQTnpuWeUzy.packageName;
            zzgam zzgamVar = com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs;
            jSONObject.put("name", Wrappers.m28797zyhKqkFVOX(context).m28790RSAaYb(str));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("packageName", this.f36962EcrQTnpuWeUzy.packageName);
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        Drawable drawable = null;
        try {
            strM27291Cixm = com.google.android.gms.ads.internal.util.zzs.m27291Cixm(this.f36965zyhKqkFVOX);
        } catch (RemoteException unused2) {
            strM27291Cixm = null;
        }
        jSONObject.put("adMobAppId", strM27291Cixm);
        if (this.f36966oBRSAaY.isEmpty()) {
            try {
                drawable = (Drawable) Wrappers.m28797zyhKqkFVOX(this.f36965zyhKqkFVOX).m28796oBRSAaY(this.f36962EcrQTnpuWeUzy.packageName).f5286EcrQTnpuWeUzy;
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            if (drawable == null) {
                strEncodeToString = "";
            } else {
                int i = this.f36964ixm;
                int i2 = this.f36963RSAaYb;
                drawable.setBounds(0, 0, i, i2);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                drawable.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.f36966oBRSAaY = strEncodeToString;
        }
        if (!this.f36966oBRSAaY.isEmpty()) {
            jSONObject.put("icon", this.f36966oBRSAaY);
            jSONObject.put("iconWidthPx", this.f36964ixm);
            jSONObject.put("iconHeightPx", this.f36963RSAaYb);
        }
        return jSONObject;
    }
}
