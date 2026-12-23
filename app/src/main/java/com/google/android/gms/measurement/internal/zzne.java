package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzne implements ServiceConnection, BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zznk f48651VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile zzgn f48652EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile boolean f48653hKqkFVOX;

    public zzne(zznk zznkVar) {
        Objects.requireNonNull(zznkVar);
        this.f48651VOXoBRSAa = zznkVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45108RSAaYbLdHgwGP();
        synchronized (this) {
            try {
                Preconditions.m28484qkFVOXoB(this.f48652EcrQTnpuWeUz);
                this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzmz(this, (zzga) this.f48652EcrQTnpuWeUz.m28408Cixm()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f48652EcrQTnpuWeUz = null;
                this.f48653hKqkFVOX = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        zzib zzibVar = this.f48651VOXoBRSAa.f48345zyhKqkFVOX;
        zzibVar.mo45126EcrQTnpuWeUzy().m45108RSAaYbLdHgwGP();
        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Service connection suspended");
        zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzna(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45108RSAaYbLdHgwGP();
        synchronized (this) {
            if (iBinder == null) {
                this.f48653hKqkFVOX = false;
                this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Service connected with null binder");
                return;
            }
            zzga zzfyVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    zzfyVar = iInterfaceQueryLocalInterface instanceof zzga ? (zzga) iInterfaceQueryLocalInterface : new zzfy(iBinder);
                    this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Bound to IMeasurementService interface");
                } else {
                    this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Service connect failed to get IMeasurementService");
            }
            if (zzfyVar == null) {
                this.f48653hKqkFVOX = false;
                try {
                    ConnectionTracker connectionTrackerM28709EcrQTnpuWeUzy = ConnectionTracker.m28709EcrQTnpuWeUzy();
                    zznk zznkVar = this.f48651VOXoBRSAa;
                    connectionTrackerM28709EcrQTnpuWeUzy.m28714ixm(zznkVar.f48345zyhKqkFVOX.mo45158oBRSAaY(), zznkVar.m45345YbLdHgw());
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzmx(this, zzfyVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzib zzibVar = this.f48651VOXoBRSAa.f48345zyhKqkFVOX;
        zzibVar.mo45126EcrQTnpuWeUzy().m45108RSAaYbLdHgwGP();
        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Service disconnected");
        zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzmy(this, componentName));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45307EcrQTnpuWeUzy() {
        if (this.f48652EcrQTnpuWeUz != null && (this.f48652EcrQTnpuWeUz.m28413zyhKqkFVOX() || this.f48652EcrQTnpuWeUz.m28420jtfZsNJMlC())) {
            this.f48652EcrQTnpuWeUz.mo27895lCixm();
        }
        this.f48652EcrQTnpuWeUz = null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m45308RSAaYb(boolean z) {
        this.f48653hKqkFVOX = false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m45309ixm() {
        zznk zznkVar = this.f48651VOXoBRSAa;
        zznkVar.mo44836puWeUzyhK();
        Context contextMo45158oBRSAaY = zznkVar.f48345zyhKqkFVOX.mo45158oBRSAaY();
        synchronized (this) {
            try {
                if (this.f48653hKqkFVOX) {
                    this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Connection attempt already in progress");
                    return;
                }
                if (this.f48652EcrQTnpuWeUz != null && (this.f48652EcrQTnpuWeUz.m28420jtfZsNJMlC() || this.f48652EcrQTnpuWeUz.m28413zyhKqkFVOX())) {
                    this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Already awaiting connection attempt");
                    return;
                }
                this.f48652EcrQTnpuWeUz = new zzgn(contextMo45158oBRSAaY, Looper.getMainLooper(), this, this);
                this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Connecting to remote service");
                this.f48653hKqkFVOX = true;
                Preconditions.m28484qkFVOXoB(this.f48652EcrQTnpuWeUz);
                this.f48652EcrQTnpuWeUz.m28421xm();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45310zyhKqkFVOX(Intent intent) {
        zznk zznkVar = this.f48651VOXoBRSAa;
        zznkVar.mo44836puWeUzyhK();
        Context contextMo45158oBRSAaY = zznkVar.f48345zyhKqkFVOX.mo45158oBRSAaY();
        ConnectionTracker connectionTrackerM28709EcrQTnpuWeUzy = ConnectionTracker.m28709EcrQTnpuWeUzy();
        synchronized (this) {
            try {
                if (this.f48653hKqkFVOX) {
                    this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Connection attempt already in progress");
                    return;
                }
                zznk zznkVar2 = this.f48651VOXoBRSAa;
                zznkVar2.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Using local app measurement service");
                this.f48653hKqkFVOX = true;
                connectionTrackerM28709EcrQTnpuWeUzy.m28715zyhKqkFVOX(contextMo45158oBRSAaY, intent, zznkVar2.m45345YbLdHgw(), Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        zznk zznkVar = this.f48651VOXoBRSAa;
        zznkVar.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45108RSAaYbLdHgwGP();
        zzgt zzgtVarM45161hKqkFVOX = zznkVar.f48345zyhKqkFVOX.m45161hKqkFVOX();
        if (zzgtVarM45161hKqkFVOX != null) {
            zzgtVarM45161hKqkFVOX.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f48653hKqkFVOX = false;
            this.f48652EcrQTnpuWeUz = null;
        }
        this.f48651VOXoBRSAa.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zznd(this, connectionResult));
    }
}
