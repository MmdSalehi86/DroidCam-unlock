package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcxf extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public View f35095EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f35096hKqkFVOX;

    public zzcxf(Context context) {
        super(context);
        this.f35096hKqkFVOX = context;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzcxf m33377zyhKqkFVOX(Context context, View view, zzfkf zzfkfVar) {
        Resources resources;
        DisplayMetrics displayMetrics;
        zzcxf zzcxfVar = new zzcxf(context);
        List list = zzfkfVar.f39315lCixm;
        if (!list.isEmpty() && (resources = zzcxfVar.f35096hKqkFVOX.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            zzfkg zzfkgVar = (zzfkg) list.get(0);
            float f = zzfkgVar.f39373zyhKqkFVOX;
            float f2 = displayMetrics.density;
            zzcxfVar.setLayoutParams(new FrameLayout.LayoutParams((int) (f * f2), (int) (zzfkgVar.f39371EcrQTnpuWeUzy * f2)));
        }
        zzcxfVar.f35095EcrQTnpuWeUz = view;
        zzcxfVar.addView(view);
        com.google.android.gms.ads.internal.zzt.m27406ixm();
        zzcge.m32333EcrQTnpuWeUzy(zzcxfVar, zzcxfVar);
        com.google.android.gms.ads.internal.zzt.m27406ixm();
        zzcge.m32334zyhKqkFVOX(zzcxfVar, zzcxfVar);
        JSONObject jSONObject = zzfkfVar.f39287RSAaYbLdHg;
        RelativeLayout relativeLayout = new RelativeLayout(zzcxfVar.f35096hKqkFVOX);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            zzcxfVar.m33378EcrQTnpuWeUzy(jSONObjectOptJSONObject, relativeLayout, 10);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("footer");
        if (jSONObjectOptJSONObject2 != null) {
            zzcxfVar.m33378EcrQTnpuWeUzy(jSONObjectOptJSONObject2, relativeLayout, 12);
        }
        zzcxfVar.addView(relativeLayout);
        return zzcxfVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f35095EcrQTnpuWeUz.setY(-iArr[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f35095EcrQTnpuWeUz.setY(-iArr[1]);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m33378EcrQTnpuWeUzy(JSONObject jSONObject, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(this.f35096hKqkFVOX);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        int iM33379ixm = m33379ixm(jSONObject.optDouble("padding", 0.0d));
        textView.setPadding(0, iM33379ixm, 0, iM33379ixm);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, m33379ixm(jSONObject.optDouble("height", 15.0d)));
        layoutParams.addRule(i);
        relativeLayout.addView(textView, layoutParams);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m33379ixm(double d) {
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        return com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(this.f35096hKqkFVOX, (int) d);
    }
}
