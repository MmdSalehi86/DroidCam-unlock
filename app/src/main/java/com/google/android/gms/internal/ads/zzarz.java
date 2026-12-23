package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import androidx.core.os.BuildCompat;
import com.dev47apps.obsdroidcam.JE;
import com.dev47apps.obsdroidcam.KE;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzarz extends zzarx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f28287EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzbej f28288RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f28289ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f28290zyhKqkFVOX = 0;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ServiceConnection f28291oBRSAaY;

    public zzarz(Context context) {
        this.f28287EcrQTnpuWeUzy = context.getApplicationContext();
        String packageName = (BuildCompat.m4528ixm() && SdkExtensions.getExtensionVersion(34) >= 8 && Process.isSdkSandbox()) ? KE.m17892zyhKqkFVOX(context.getSystemService(JE.m17780zyhKqkFVOX())).getClientPackageName() : context.getPackageName();
        this.f28289ixm = packageName;
    }

    @Override // com.google.android.gms.internal.ads.zzarx
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo30056EcrQTnpuWeUzy(zzasa zzasaVar) {
        ServiceInfo serviceInfo;
        if (mo30059zyhKqkFVOX()) {
            zzasc.m30081zyhKqkFVOX("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            zzasaVar.mo30072ZsNJMlCixm(0);
            return;
        }
        int i = this.f28290zyhKqkFVOX;
        if (i == 1) {
            zzasc.m30080EcrQTnpuWeUzy("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            zzasaVar.mo30072ZsNJMlCixm(3);
            return;
        }
        if (i == 3) {
            zzasc.m30080EcrQTnpuWeUzy("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            zzasaVar.mo30072ZsNJMlCixm(3);
            return;
        }
        zzasc.m30081zyhKqkFVOX("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.f28287EcrQTnpuWeUzy;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f28290zyhKqkFVOX = 0;
            zzasc.m30081zyhKqkFVOX("InstallReferrerClient", "Install Referrer service unavailable on device.");
            zzasaVar.mo30072ZsNJMlCixm(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    zzary zzaryVar = new zzary(this, zzasaVar, null);
                    this.f28291oBRSAaY = zzaryVar;
                    try {
                        if (this.f28287EcrQTnpuWeUzy.bindService(intent2, zzaryVar, 1)) {
                            zzasc.m30081zyhKqkFVOX("InstallReferrerClient", "Service was bonded successfully.");
                            return;
                        }
                        zzasc.m30080EcrQTnpuWeUzy("InstallReferrerClient", "Connection to service is blocked.");
                        this.f28290zyhKqkFVOX = 0;
                        zzasaVar.mo30072ZsNJMlCixm(1);
                        return;
                    } catch (SecurityException unused) {
                        zzasc.m30080EcrQTnpuWeUzy("InstallReferrerClient", "No permission to connect to service.");
                        this.f28290zyhKqkFVOX = 0;
                        zzasaVar.mo30072ZsNJMlCixm(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        zzasc.m30080EcrQTnpuWeUzy("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.f28290zyhKqkFVOX = 0;
        zzasaVar.mo30072ZsNJMlCixm(2);
    }

    @Override // com.google.android.gms.internal.ads.zzarx
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final zzasb mo30057RSAaYb() throws RemoteException {
        if (!mo30059zyhKqkFVOX()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f28289ixm);
        try {
            return new zzasb(this.f28288RSAaYb.mo30914RSAaYbLdHg(bundle));
        } catch (RemoteException e) {
            zzasc.m30080EcrQTnpuWeUzy("InstallReferrerClient", "RemoteException getting install referrer information");
            this.f28290zyhKqkFVOX = 0;
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzarx
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo30058ixm() {
        this.f28290zyhKqkFVOX = 3;
        if (this.f28291oBRSAaY != null) {
            zzasc.m30081zyhKqkFVOX("InstallReferrerClient", "Unbinding from service.");
            this.f28287EcrQTnpuWeUzy.unbindService(this.f28291oBRSAaY);
            this.f28291oBRSAaY = null;
        }
        this.f28288RSAaYb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzarx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo30059zyhKqkFVOX() {
        return (this.f28290zyhKqkFVOX != 2 || this.f28288RSAaYb == null || this.f28291oBRSAaY == null) ? false : true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m30060jtfZsNJMlC(zzbej zzbejVar) {
        this.f28288RSAaYb = zzbejVar;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m30061oBRSAaY(int i) {
        this.f28290zyhKqkFVOX = i;
    }
}
