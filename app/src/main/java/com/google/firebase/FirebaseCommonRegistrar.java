package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.dev47apps.obsdroidcam.AbstractC0646g2;
import com.dev47apps.obsdroidcam.C1895EcrQTnpuWeU;
import com.dev47apps.obsdroidcam.C2292YbLdHgwGPDjt;
import com.dev47apps.obsdroidcam.I2;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ String m46604EcrQTnpuWeUzy(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? "" : String.valueOf(applicationInfo.minSdkVersion);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ String m46605RSAaYb(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        return (i < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ String m46606ixm(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ String m46607zyhKqkFVOX(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? m46608oBRSAaY(installerPackageName) : "";
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m46608oBRSAaY(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1895EcrQTnpuWeU.m23974ixm());
        arrayList.add(C2292YbLdHgwGPDjt.m25465jtfZsNJMlC());
        arrayList.add(I2.m17651EcrQTnpuWeUzy("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(I2.m17651EcrQTnpuWeUzy("fire-core", "21.0.0"));
        arrayList.add(I2.m17651EcrQTnpuWeUzy("device-name", m46608oBRSAaY(Build.PRODUCT)));
        arrayList.add(I2.m17651EcrQTnpuWeUzy("device-model", m46608oBRSAaY(Build.DEVICE)));
        arrayList.add(I2.m17651EcrQTnpuWeUzy("device-brand", m46608oBRSAaY(Build.BRAND)));
        arrayList.add(I2.m17652ixm("android-target-sdk", new I2.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.ᖘvᬖIᧂóᰂÊ㿔ÜᔊÆᘓªᒎº㒥EἜcⴢrⅅîれQᑙø㲥Tᓢn㧜Ìⴓp㲓uᮘWⱤõᅢeᭆUⴵÈᝨÉጹÚ
            @Override // com.dev47apps.obsdroidcam.I2.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final String mo17654zyhKqkFVOX(Object obj) {
                return FirebaseCommonRegistrar.m46606ixm((Context) obj);
            }
        }));
        arrayList.add(I2.m17652ixm("android-min-sdk", new I2.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.㘠yᡍÅ㧏Ã㔱Ä㘑ïⵍÝሦhᝯôᤓK㻔ÏᆜÂᅾqᣨÍᨽk㲀F㱤V㨯ç㲙O
            @Override // com.dev47apps.obsdroidcam.I2.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final String mo17654zyhKqkFVOX(Object obj) {
                return FirebaseCommonRegistrar.m46604EcrQTnpuWeUzy((Context) obj);
            }
        }));
        arrayList.add(I2.m17652ixm("android-platform", new I2.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.㾂ÄⰉï㩯Ý㸴hᴽôⶎKჍÏᗲÂᇸqⲳÍភkቛF㭛Vᤊç
            @Override // com.dev47apps.obsdroidcam.I2.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final String mo17654zyhKqkFVOX(Object obj) {
                return FirebaseCommonRegistrar.m46605RSAaYb((Context) obj);
            }
        }));
        arrayList.add(I2.m17652ixm("android-installer", new I2.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.㼎y㣪ÅᏆÃ㸇Ä㒒ï㜃Ýᦥh㙝ôᓷK㵵Ï㝤Âቶq㟋Í㯢kᬳF㷑V〹ç㴽O㨢ÕᦖØ㩜XᲶÞცöᙙÒㇰä㬱oℐB㕋í
            @Override // com.dev47apps.obsdroidcam.I2.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final String mo17654zyhKqkFVOX(Object obj) {
                return FirebaseCommonRegistrar.m46607zyhKqkFVOX((Context) obj);
            }
        }));
        String strM20323zyhKqkFVOX = AbstractC0646g2.m20323zyhKqkFVOX();
        if (strM20323zyhKqkFVOX != null) {
            arrayList.add(I2.m17651EcrQTnpuWeUzy("kotlin", strM20323zyhKqkFVOX));
        }
        return arrayList;
    }
}
