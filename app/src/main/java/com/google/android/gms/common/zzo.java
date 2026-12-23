package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzo {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Context f26093lCixm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static volatile com.google.android.gms.common.internal.zzad f26098qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzm f26096zyhKqkFVOX = new zzd(zzj.m28806xa7fb02d5("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzm f26091EcrQTnpuWeUzy = new zze(zzj.m28806xa7fb02d5("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzm f26094ixm = new zzf(zzj.m28806xa7fb02d5("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzm f26092RSAaYb = new zzg(zzj.m28806xa7fb02d5("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzm f26099oBRSAaY = new zzh(zzj.m28806xa7fb02d5("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzm f26097jtfZsNJMlC = new zzi(zzj.m28806xa7fb02d5("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Object f26095puWeUzyhK = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m28808EcrQTnpuWeUzy() {
        if (f26098qkFVOXoBRSAaY != null) {
            return;
        }
        Preconditions.m28484qkFVOXoB(f26093lCixm);
        synchronized (f26095puWeUzyhK) {
            try {
                if (f26098qkFVOXoBRSAaY == null) {
                    f26098qkFVOXoBRSAaY = com.google.android.gms.common.internal.zzac.m28625AaYbLdH(DynamiteModule.m28871oBRSAaY(f26093lCixm, DynamiteModule.f26150jtfZsNJMlC, "com.google.android.gms.googlecertificates").m28873RSAaYb("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzy m28809RSAaYb(String str, zzj zzjVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return m28812jtfZsNJMlC(str, zzjVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzy m28810ixm(zzw zzwVar) {
        zzy zzyVarM28825RSAaYb;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            Preconditions.m28484qkFVOXoB(f26093lCixm);
            try {
                m28808EcrQTnpuWeUzy();
                Preconditions.m28484qkFVOXoB(f26093lCixm);
                zzp zzpVarM28821EcrQTnpuWeUzy = zzwVar.m28821EcrQTnpuWeUzy(f26093lCixm);
                try {
                    zzr zzrVarMo28621NJMlC = zzwVar.m28822zyhKqkFVOX() ? f26098qkFVOXoBRSAaY.mo28621NJMlC(zzpVarM28821EcrQTnpuWeUzy) : f26098qkFVOXoBRSAaY.mo28623(zzpVarM28821EcrQTnpuWeUzy);
                    if (zzrVarMo28621NJMlC.m28816zyhKqkFVOX()) {
                        zzyVarM28825RSAaYb = zzy.m28827jtfZsNJMlC(zzrVarMo28621NJMlC.m28815AaYbLdH(), zzrVarMo28621NJMlC.zzc());
                    } else {
                        String strZzb = zzrVarMo28621NJMlC.zzb();
                        PackageManager.NameNotFoundException nameNotFoundException = zzrVarMo28621NJMlC.m28814x30d4d93a() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strZzb == null) {
                            strZzb = "error checking package certificate";
                        }
                        zzyVarM28825RSAaYb = zzy.m28828qkFVOXoBRSAaY(zzrVarMo28621NJMlC.m28815AaYbLdH(), zzrVarMo28621NJMlC.m28814x30d4d93a(), strZzb, nameNotFoundException);
                    }
                } catch (RemoteException e) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                    zzyVarM28825RSAaYb = zzy.m28825RSAaYb("module call", e);
                }
            } catch (DynamiteModule.LoadingException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                zzyVarM28825RSAaYb = zzy.m28825RSAaYb("module init: ".concat(String.valueOf(e2.getMessage())), e2);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zzyVarM28825RSAaYb;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static synchronized void m28811zyhKqkFVOX(Context context) {
        if (f26093lCixm != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f26093lCixm = context.getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzy m28812jtfZsNJMlC(final String str, final zzj zzjVar, final boolean z, boolean z2) {
        try {
            m28808EcrQTnpuWeUzy();
            Preconditions.m28484qkFVOXoB(f26093lCixm);
            try {
                return f26098qkFVOXoBRSAaY.mo28624rQTnpuWeU(new zzt(str, zzjVar, z, z2), ObjectWrapper.m28858xa7fb02d5(f26093lCixm.getPackageManager())) ? zzy.m28824EcrQTnpuWeUzy() : new zzx(new Callable() { // from class: com.google.android.gms.common.zzl
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return zzo.m28813oBRSAaY(z, str, zzjVar);
                    }
                }, null);
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return zzy.m28825RSAaYb("module call", e);
            }
        } catch (DynamiteModule.LoadingException e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            return zzy.m28825RSAaYb("module init: ".concat(String.valueOf(e2.getMessage())), e2);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ String m28813oBRSAaY(boolean z, String str, zzj zzjVar) {
        String str2 = (z || !m28812jtfZsNJMlC(str, zzjVar, true, false).f26127zyhKqkFVOX) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestM28720EcrQTnpuWeUzy = AndroidUtilsLight.m28720EcrQTnpuWeUzy("SHA-256");
        Preconditions.m28484qkFVOXoB(messageDigestM28720EcrQTnpuWeUzy);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, Hex.m28760zyhKqkFVOX(messageDigestM28720EcrQTnpuWeUzy.digest(zzjVar.mo28807DjtfZsNJ())), Boolean.valueOf(z), "12451000.false");
    }
}
