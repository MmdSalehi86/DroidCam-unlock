package androidx.core.content;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes.dex */
class UnusedAppRestrictionsBackportServiceConnection implements ServiceConnection {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ResolvableFuture f4813EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public IUnusedAppRestrictionsBackportService f4814hKqkFVOX;

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IUnusedAppRestrictionsBackportService iUnusedAppRestrictionsBackportServiceM4019Cixm = IUnusedAppRestrictionsBackportService.Stub.m4019Cixm(iBinder);
        this.f4814hKqkFVOX = iUnusedAppRestrictionsBackportServiceM4019Cixm;
        try {
            iUnusedAppRestrictionsBackportServiceM4019Cixm.mo4018oBRSAa(m4087zyhKqkFVOX());
        } catch (RemoteException unused) {
            this.f4813EcrQTnpuWeUz.mo2254AaYbLdHgwGPDjtfZ(0);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f4814hKqkFVOX = null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final IUnusedAppRestrictionsBackportCallback m4087zyhKqkFVOX() {
        return new IUnusedAppRestrictionsBackportCallback.Stub() { // from class: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.1
            @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback
            /* JADX INFO: renamed from: ᖦyᕎÅ㢉Ã㥥Ä㻸ïᢹÝ㙧hᛎô㾥KⷉÏᕺÂ㡹qㄢÍ㱍kⶁF㲄Vⳡç㻃O㨘ÕᦗØこXᕻÞᛂö㚞Ò㨷äṇo㕚B㯝í㭬üᧆÎ */
            public void mo4016yhKqkFVOXoB(boolean z, boolean z2) {
                if (!z) {
                    UnusedAppRestrictionsBackportServiceConnection.this.f4813EcrQTnpuWeUz.mo2254AaYbLdHgwGPDjtfZ(0);
                    Log.e("PackageManagerCompat", "Unable to retrieve the permission revocation setting from the backport");
                } else if (z2) {
                    UnusedAppRestrictionsBackportServiceConnection.this.f4813EcrQTnpuWeUz.mo2254AaYbLdHgwGPDjtfZ(3);
                } else {
                    UnusedAppRestrictionsBackportServiceConnection.this.f4813EcrQTnpuWeUz.mo2254AaYbLdHgwGPDjtfZ(2);
                }
            }
        };
    }
}
