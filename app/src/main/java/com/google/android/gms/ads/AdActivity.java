package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbzb;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;

/* JADX INFO: loaded from: classes2.dex */
public final class AdActivity extends Activity {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzbzb f23843hKqkFVOX;

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26910Cixm(i, i2, intent);
            }
        } catch (Exception e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null && !zzbzbVar.mo26924oBRSAaY()) {
                return;
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        super.onBackPressed();
        try {
            zzbzb zzbzbVar2 = this.f23843hKqkFVOX;
            if (zzbzbVar2 != null) {
                zzbzbVar2.mo26920ixm();
            }
        } catch (RemoteException e2) {
            zzo.m27054lCixm("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26917SAaYbLdH(ObjectWrapper.m28858xa7fb02d5(configuration));
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zzo.m27057zyhKqkFVOX("AdActivity onCreate");
        zzbzb zzbzbVarM26549qkFVOXoBRSAaY = zzay.m26556EcrQTnpuWeUzy().m26549qkFVOXoBRSAaY(this);
        this.f23843hKqkFVOX = zzbzbVarM26549qkFVOXoBRSAaY;
        if (zzbzbVarM26549qkFVOXoBRSAaY == null) {
            zzo.m27054lCixm("#007 Could not call remote method.", null);
            finish();
            return;
        }
        try {
            zzbzbVarM26549qkFVOXoBRSAaY.mo26912ixm(bundle);
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        zzo.m27057zyhKqkFVOX("AdActivity onDestroy");
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26911DjtfZs();
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        zzo.m27057zyhKqkFVOX("AdActivity onPause");
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26915lCixm();
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26925x6fab2f24(i, strArr, iArr);
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        zzo.m27057zyhKqkFVOX("AdActivity onResume");
        super.onResume();
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26914fZsNJMl();
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26919Cixm(bundle);
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        zzo.m27057zyhKqkFVOX("AdActivity onStart");
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26921puWeUzyhK();
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        zzo.m27057zyhKqkFVOX("AdActivity onStop");
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26923OXoBRSAaYbL();
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26913RSAaYb();
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        m26363zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m26363zyhKqkFVOX() {
        zzbzb zzbzbVar = this.f23843hKqkFVOX;
        if (zzbzbVar != null) {
            try {
                zzbzbVar.mo26918RSAaYbLdHgwGP();
            } catch (RemoteException e) {
                zzo.m27054lCixm("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        zzo.m27057zyhKqkFVOX("AdActivity onRestart");
        try {
            zzbzb zzbzbVar = this.f23843hKqkFVOX;
            if (zzbzbVar != null) {
                zzbzbVar.mo26922YbLdHgwGPDjtfZsN();
            }
        } catch (RemoteException e) {
            zzo.m27054lCixm(wOsbJFEvz.hhAqRs, e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        m26363zyhKqkFVOX();
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        m26363zyhKqkFVOX();
    }
}
