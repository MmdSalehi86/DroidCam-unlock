package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.dev47apps.obsdroidcam.AbstractC2302bLdHgwGPDjtf;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zap extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Handler f25575VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final GoogleApiAvailability f25576RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AtomicReference f25577EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public volatile boolean f25578hKqkFVOX;

    public zap(LifecycleFragment lifecycleFragment, GoogleApiAvailability googleApiAvailability) {
        super(lifecycleFragment);
        this.f25577EcrQTnpuWeUz = new AtomicReference(null);
        this.f25575VOXoBRSAa = new com.google.android.gms.internal.base.zau(Looper.getMainLooper());
        this.f25576RSAaY = googleApiAvailability;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int m28312oBRSAaY(zam zamVar) {
        if (zamVar == null) {
            return -1;
        }
        return zamVar.m28309zyhKqkFVOX();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onActivityResult(int i, int i2, Intent intent) {
        zam zamVar = (zam) this.f25577EcrQTnpuWeUz.get();
        if (i != 1) {
            if (i == 2) {
                int iMo27834lCixm = this.f25576RSAaY.mo27834lCixm(getActivity());
                if (iMo27834lCixm == 0) {
                    m28313RSAaYb();
                    return;
                } else {
                    if (zamVar == null) {
                        return;
                    }
                    if (zamVar.m28308EcrQTnpuWeUzy().m27821AaYbLdH() == 18 && iMo27834lCixm == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            m28313RSAaYb();
            return;
        } else if (i2 == 0) {
            if (zamVar != null) {
                m28315zyhKqkFVOX(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, zamVar.m28308EcrQTnpuWeUzy().toString()), m28312oBRSAaY(zamVar));
                return;
            }
            return;
        }
        if (zamVar != null) {
            m28315zyhKqkFVOX(zamVar.m28308EcrQTnpuWeUzy(), zamVar.m28309zyhKqkFVOX());
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m28315zyhKqkFVOX(new ConnectionResult(13, null), m28312oBRSAaY((zam) this.f25577EcrQTnpuWeUz.get()));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f25577EcrQTnpuWeUz.set(bundle.getBoolean("resolving_error", false) ? new zam(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        zam zamVar = (zam) this.f25577EcrQTnpuWeUz.get();
        if (zamVar == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", zamVar.m28309zyhKqkFVOX());
        bundle.putInt("failed_status", zamVar.m28308EcrQTnpuWeUzy().m27821AaYbLdH());
        bundle.putParcelable("failed_resolution", zamVar.m28308EcrQTnpuWeUzy().m27822xm());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStart() {
        super.onStart();
        this.f25578hKqkFVOX = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStop() {
        super.onStop();
        this.f25578hKqkFVOX = false;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract void mo28142EcrQTnpuWeUzy(ConnectionResult connectionResult, int i);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m28313RSAaYb() {
        this.f25577EcrQTnpuWeUz.set(null);
        mo28144ixm();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract void mo28144ixm();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m28314puWeUzyhK(ConnectionResult connectionResult, int i) {
        AtomicReference atomicReference;
        zam zamVar = new zam(connectionResult, i);
        do {
            atomicReference = this.f25577EcrQTnpuWeUz;
            if (AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(atomicReference, null, zamVar)) {
                this.f25575VOXoBRSAa.post(new zao(this, zamVar));
                return;
            }
        } while (atomicReference.get() == null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m28315zyhKqkFVOX(ConnectionResult connectionResult, int i) {
        this.f25577EcrQTnpuWeUz.set(null);
        mo28142EcrQTnpuWeUzy(connectionResult, i);
    }
}
