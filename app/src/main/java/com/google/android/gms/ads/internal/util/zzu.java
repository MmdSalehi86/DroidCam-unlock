package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.zzbiq;

/* JADX INFO: loaded from: classes2.dex */
public class zzu extends zzt {
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final boolean m27330DjtfZs(int i, int i2, int i3) {
        return Math.abs(i - i2) <= i3;
    }

    @Override // com.google.android.gms.ads.internal.util.zzz
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean mo27331RSAaYb(Activity activity, Configuration configuration) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29879RSAaYbLdHgwGPDjt)).booleanValue()) {
            return false;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29955zyhKq)).booleanValue()) {
            return activity.isInMultiWindowMode();
        }
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        int iM27012oBRSAaY = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, configuration.screenHeightDp);
        int iM27012oBRSAaY2 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, configuration.screenWidthDp);
        WindowManager windowManager = (WindowManager) activity.getApplicationContext().getSystemService("window");
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        DisplayMetrics displayMetricsM27274Cixm = zzs.m27274Cixm(windowManager);
        int i = displayMetricsM27274Cixm.heightPixels;
        int i2 = displayMetricsM27274Cixm.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        int iRound = ((int) Math.round(((double) activity.getResources().getDisplayMetrics().density) + 0.5d)) * ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29498MlCixm)).intValue();
        return (m27330DjtfZs(i, iM27012oBRSAaY + dimensionPixelSize, iRound) && m27330DjtfZs(i2, iM27012oBRSAaY2, iRound)) ? false : true;
    }
}
