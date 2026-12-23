package com.vungle.ads.internal.platform;

import android.content.Context;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC0189Bh;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1803YbLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.Pk;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    public static boolean a() {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        String lowerCase4;
        String lowerCase5;
        String str = Build.FINGERPRINT;
        String str2 = "";
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        String str3 = Build.MODEL;
        if (str3 != null) {
            lowerCase2 = str3.toLowerCase(Locale.ROOT);
            N.m18281oBRSAaY(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase2 == null) {
                lowerCase2 = "";
            }
        } else {
            lowerCase2 = "";
        }
        String str4 = Build.PRODUCT;
        if (str4 != null) {
            lowerCase3 = str4.toLowerCase(Locale.ROOT);
            N.m18281oBRSAaY(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase3 == null) {
                lowerCase3 = "";
            }
        } else {
            lowerCase3 = "";
        }
        String str5 = Build.BRAND;
        if (str5 != null) {
            lowerCase4 = str5.toLowerCase(Locale.ROOT);
            N.m18281oBRSAaY(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase4 == null) {
                lowerCase4 = "";
            }
        } else {
            lowerCase4 = "";
        }
        String str6 = Build.MANUFACTURER;
        if (str6 != null) {
            lowerCase5 = str6.toLowerCase(Locale.ROOT);
            N.m18281oBRSAaY(lowerCase5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase5 == null) {
                lowerCase5 = "";
            }
        } else {
            lowerCase5 = "";
        }
        String str7 = Build.BOARD;
        if (str7 != null) {
            String lowerCase6 = str7.toLowerCase(Locale.ROOT);
            N.m18281oBRSAaY(lowerCase6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase6 != null) {
                str2 = lowerCase6;
            }
        }
        String[] strArr = Build.SUPPORTED_ABIS;
        N.m18281oBRSAaY(strArr, "SUPPORTED_ABIS");
        String lowerCase7 = AbstractC1803YbLdHgwGPDjtf.m23610xb13f1487(strArr, null, null, null, 0, null, null, 63, null).toLowerCase(Locale.ROOT);
        N.m18281oBRSAaY(lowerCase7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return Pk.m18505zyhKq(lowerCase, "generic", false, 2, null) || Pk.m18505zyhKq(lowerCase, "emulator", false, 2, null) || Pk.m18505zyhKq(lowerCase2, "google_sdk", false, 2, null) || Pk.m18505zyhKq(lowerCase2, "emulator", false, 2, null) || Pk.m18505zyhKq(lowerCase3, "sdk", false, 2, null) || Pk.m18505zyhKq(lowerCase3, "vbox", false, 2, null) || Pk.m18505zyhKq(lowerCase4, "generic", false, 2, null) || Pk.m18505zyhKq(lowerCase5, "genymotion", false, 2, null) || Pk.m18505zyhKq(str2, "nox", false, 2, null) || Pk.m18505zyhKq(lowerCase7, "x86", false, 2, null);
    }

    public static String b(Context context) {
        Object objM17575EcrQTnpuWeUzy;
        N.m18278jtfZsNJMlC(context, "context");
        if (Build.VERSION.SDK_INT < 28) {
            return "n/a";
        }
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            String string = Settings.Global.getString(context.getContentResolver(), "private_dns_mode");
            if (string == null) {
                string = "opportunistic";
            } else {
                N.m18281oBRSAaY(string, "Settings.Global.getStrin…mode\") ?: \"opportunistic\"");
            }
            if (N.m18265EcrQTnpuWeUzy(string, "hostname")) {
                String string2 = Settings.Global.getString(context.getContentResolver(), "private_dns_specifier");
                if (string2 == null) {
                    string2 = "";
                } else {
                    N.m18281oBRSAaY(string2, "Settings.Global.getStrin…ate_dns_specifier\") ?: \"\"");
                }
                string = "hostname(" + string2 + ')';
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(string);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = AppLovinMediationProvider.UNKNOWN;
        }
        return (String) objM17575EcrQTnpuWeUzy;
    }

    public static int c(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        Object systemService = context.getSystemService("sensor");
        N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        return ((SensorManager) systemService).getSensorList(-1).size();
    }

    public static boolean d(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        return Settings.canDrawOverlays(context);
    }

    public static boolean e(Context context) {
        Object objM17575EcrQTnpuWeUzy;
        boolean zA;
        N.m18278jtfZsNJMlC(context, "context");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            Object systemService = context.getSystemService("connectivity");
            N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                zA = false;
            } else {
                N.m18281oBRSAaY(activeNetwork, "cm.activeNetwork ?: return@runCatching false");
                LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
                zA = a(linkProperties != null ? linkProperties.getHttpProxy() : null);
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Boolean.valueOf(zA));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Boolean bool = Boolean.FALSE;
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = bool;
        }
        return ((Boolean) objM17575EcrQTnpuWeUzy).booleanValue();
    }

    public static boolean f(Context context) {
        Object objM17575EcrQTnpuWeUzy;
        N.m18278jtfZsNJMlC(context, "context");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            Object systemService = context.getSystemService("connectivity");
            N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network[] allNetworks = connectivityManager.getAllNetworks();
            N.m18281oBRSAaY(allNetworks, "cm.allNetworks");
            boolean z = false;
            for (Network network : allNetworks) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                    z = true;
                    break;
                }
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Boolean.valueOf(z));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Boolean bool = Boolean.FALSE;
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = bool;
        }
        return ((Boolean) objM17575EcrQTnpuWeUzy).booleanValue();
    }

    public static boolean a(ProxyInfo proxyInfo) {
        if (proxyInfo == null) {
            return false;
        }
        String host = proxyInfo.getHost();
        return (host != null && host.length() > 0 && proxyInfo.getPort() > 0) || (proxyInfo.getPacFileUrl() != null && !N.m18265EcrQTnpuWeUzy(proxyInfo.getPacFileUrl(), Uri.EMPTY));
    }

    public static String a(Context context) {
        Object objM17575EcrQTnpuWeUzy;
        String string;
        Object obj = AppLovinMediationProvider.UNKNOWN;
        N.m18278jtfZsNJMlC(context, "context");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            Object systemService = context.getSystemService("connectivity");
            N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                string = "none";
            } else {
                N.m18281oBRSAaY(activeNetwork, "cm.activeNetwork ?: return@runCatching \"none\"");
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    string = AppLovinMediationProvider.UNKNOWN;
                } else {
                    N.m18281oBRSAaY(networkCapabilities, "cm.getNetworkCapabilitie…urn@runCatching \"unknown\"");
                    StringBuilder sb = new StringBuilder();
                    if (networkCapabilities.hasTransport(1)) {
                        sb.append("wifi");
                    } else if (networkCapabilities.hasTransport(0)) {
                        sb.append("cellular");
                    } else if (networkCapabilities.hasTransport(3)) {
                        sb.append("ethernet");
                    } else {
                        sb.append("other");
                    }
                    if (networkCapabilities.hasTransport(4)) {
                        sb.append("+vpn");
                    }
                    if (connectivityManager.isActiveNetworkMetered()) {
                        sb.append("+metered");
                    }
                    string = sb.toString();
                    N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
                }
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(string);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        if (!C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            obj = objM17575EcrQTnpuWeUzy;
        }
        return (String) obj;
    }

    public static String a(Throwable th) {
        boolean z;
        if (th == null) {
            return "none";
        }
        Iterator it = AbstractC0189Bh.m17125jtfZsNJMlC(th, d.a).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((Throwable) it.next()) instanceof CertificateException) {
                z = true;
                break;
            }
        }
        boolean z2 = th instanceof SSLHandshakeException;
        if (z2 && z) {
            return "SSL_CERT_ERROR";
        }
        if (z2) {
            return "SSL_HANDSHAKE";
        }
        if (th instanceof SSLPeerUnverifiedException) {
            return "SSL_PEER_UNVERIFIED";
        }
        if (th instanceof SSLException) {
            return "SSL_ERROR";
        }
        if (th instanceof UnknownHostException) {
            return "DNS_FAILURE";
        }
        if (th instanceof ConnectException) {
            return "CONNECT_FAILURE";
        }
        if (th instanceof SocketTimeoutException) {
            return "TIMEOUT";
        }
        if (th instanceof SocketException) {
            SocketException socketException = (SocketException) th;
            String message = socketException.getMessage();
            if (message != null && Pk.m18540VOXoBRSAaYb(message, "reset", true)) {
                return "CONNECTION_RESET";
            }
            String message2 = socketException.getMessage();
            if (message2 != null && Pk.m18540VOXoBRSAaYb(message2, "abort", true)) {
                return "CONNECTION_ABORT";
            }
            String message3 = socketException.getMessage();
            return (message3 == null || !Pk.m18540VOXoBRSAaYb(message3, "closed", true)) ? OinyKsWeRKQE.HcNgngq : "CONNECTION_CLOSED";
        }
        String simpleName = th.getClass().getSimpleName();
        N.m18281oBRSAaY(simpleName, "cause.javaClass.simpleName");
        return simpleName;
    }
}
