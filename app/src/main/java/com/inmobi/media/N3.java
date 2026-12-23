package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.webkit.WebResourceResponse;
import android.widget.RelativeLayout;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.AaYbLdHgwGP;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1322v5;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C1345vk;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class N3 {
    public static final boolean a(String str) {
        return str != null && str.length() > 0;
    }

    public static final int b(float f) {
        try {
            return AbstractC1322v5.m21637EcrQTnpuWeUzy(f);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final int c(float f) {
        try {
            return (int) (f / R5.b());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final WebResourceResponse a(InputStream inputStream, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inputStream, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "mimeType");
        Map mapM18934ixm = com.dev47apps.obsdroidcam.U4.m18934ixm(AbstractC1393wn.m21734zyhKqkFVOX("Access-Control-Allow-Origin", "*"));
        F5.a.getClass();
        return F5.x() ? new WebResourceResponse(str, "UTF-8", 200, "OK", mapM18934ixm, inputStream) : new WebResourceResponse(str, "UTF-8", inputStream);
    }

    public static final int a(int i) {
        try {
            return (int) (i / R5.b());
        } catch (Exception unused) {
            return i;
        }
    }

    public static final float a(float f) {
        return b(f * 10.0f) / 10.0f;
    }

    public static final String a(AaYbLdHgwGP aaYbLdHgwGP, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("\"main\"", "startMarker");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ZygoteInit.java", "endMarker");
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            if (aaYbLdHgwGP != null) {
                int i2 = i;
                boolean z = false;
                do {
                    try {
                        String utf8Line = aaYbLdHgwGP.readUtf8Line();
                        if (utf8Line == null) {
                            break;
                        }
                        if (i > 0 && !z) {
                            sb2.append(utf8Line);
                            sb2.append("\n");
                            i--;
                        }
                        if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(utf8Line, "\"main\"", false, 2, null)) {
                            com.dev47apps.obsdroidcam.Ik.m17698qkFVOXoB(sb2);
                            z = true;
                        }
                        if (z) {
                            i2--;
                            sb.append(utf8Line);
                            sb.append("\n");
                        }
                        if (com.dev47apps.obsdroidcam.Pk.m18505zyhKq(utf8Line, "ZygoteInit.java", false, 2, null)) {
                            break;
                        }
                    } catch (IOException e) {
                        Log.e("CommonExt", "Error reading from input stream", e);
                    }
                } while (i2 > 0);
            }
            if (sb.length() == 0) {
                String string = sb2.toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                if (aaYbLdHgwGP != null) {
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(aaYbLdHgwGP, "<this>");
                    try {
                        aaYbLdHgwGP.close();
                    } catch (IOException unused) {
                    }
                }
                return string;
            }
            String string2 = sb.toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
            if (aaYbLdHgwGP != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(aaYbLdHgwGP, "<this>");
                try {
                    aaYbLdHgwGP.close();
                } catch (IOException unused2) {
                }
            }
            return string2;
        } catch (Throwable th) {
            if (aaYbLdHgwGP != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(aaYbLdHgwGP, "<this>");
                try {
                    aaYbLdHgwGP.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    public static final boolean a(Context context) {
        int i;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "<this>");
        F5.a.getClass();
        if (Build.VERSION.SDK_INT < 35) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(packageInfo, "getPackageInfo(...)");
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            i = applicationInfo != null ? applicationInfo.targetSdkVersion : -1;
        } catch (Exception unused) {
        }
        return i >= 35;
    }

    public static final void a(Vo vo, RelativeLayout.LayoutParams layoutParams, Tf tf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vo, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(layoutParams, SqRlGGiSd.vmVvkx);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        vo.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        Uo uo = (Uo) vo.a.get(tf);
        int i = uo != null ? uo.a : 0;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        Uo uo2 = (Uo) vo.a.get(tf);
        int i2 = uo2 != null ? uo2.c : 0;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        Uo uo3 = (Uo) vo.a.get(tf);
        layoutParams.setMargins(i, 0, i2, uo3 != null ? uo3.d : 0);
    }

    public static final String a(HashMap map) {
        String strEncode;
        String strEncode2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "<this>");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String string = com.dev47apps.obsdroidcam.Pk.m18515XoBRSAaYbLdH((String) entry.getValue()).toString();
            if (string.length() != 0) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                C1345vk c1345vk = C1345vk.f20184zyhKqkFVOX;
                Locale locale = Locale.US;
                try {
                    strEncode = URLEncoder.encode(str, "UTF-8");
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strEncode, "encode(...)");
                } catch (UnsupportedEncodingException unused) {
                    strEncode = "";
                }
                try {
                    strEncode2 = URLEncoder.encode(string, "UTF-8");
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strEncode2, "encode(...)");
                } catch (UnsupportedEncodingException unused2) {
                    strEncode2 = "";
                }
                String str2 = String.format(locale, "%s=%s", Arrays.copyOf(new Object[]{strEncode, strEncode2}, 2));
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "format(...)");
                sb.append(str2);
            }
        }
        String string2 = sb.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
        return string2;
    }

    public static final String a(oBRSAaYbLdH obrsaaybldh) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(obrsaaybldh, "<this>");
        String strEncodeToString = Base64.encodeToString(obrsaaybldh.readByteArray(), 0);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public static final void a(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        if (interfaceC2206gwGPDjtfZsNJM == null) {
            return;
        }
        try {
            AbstractC2145VOXoBRSAa.m25058ixm(interfaceC2206gwGPDjtfZsNJM, null, 1, null);
        } catch (IllegalStateException unused) {
        }
    }

    public static final InterfaceC0912m0 a(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, long j, long j2, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "action");
        return AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new J3(j, interfaceC1907DjtfZs, j2, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Hh hh, InterfaceC1907DjtfZs interfaceC1907DjtfZs, vIEcrQTn viecrqtn) {
        L3 l3;
        if (viecrqtn instanceof L3) {
            l3 = (L3) viecrqtn;
            int i = l3.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                l3.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                l3 = new L3(viecrqtn);
            }
        } else {
            l3 = new L3(viecrqtn);
        }
        Object obj = l3.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = l3.b;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                M3 m3 = new M3(interfaceC1907DjtfZs, null);
                l3.b = 1;
                if (hh.a(m3, l3) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
        } catch (IllegalStateException e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intentFilter, "filter");
        try {
            F5.a.getClass();
            if (Build.VERSION.SDK_INT >= 33) {
                return context.registerReceiver(broadcastReceiver, intentFilter, 2);
            }
            return context.registerReceiver(broadcastReceiver, intentFilter);
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
            return null;
        }
    }
}
