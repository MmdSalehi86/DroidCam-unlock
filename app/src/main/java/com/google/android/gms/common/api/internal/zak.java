package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zak extends zap {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final SparseArray f25563LdHgwGPDjtfZsNJM;

    public zak(LifecycleFragment lifecycleFragment) {
        super(lifecycleFragment, GoogleApiAvailability.m27830zyhKqkFVOX());
        this.f25563LdHgwGPDjtfZsNJM = new SparseArray();
        this.mLifecycleFragment.mo28063EcrQTnpuWeUzy("AutoManageHelper", this);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static zak m28302lCixm(LifecycleActivity lifecycleActivity) {
        LifecycleFragment fragment = LifecycleCallback.getFragment(lifecycleActivity);
        zak zakVar = (zak) fragment.mo28064RSAaYb("AutoManageHelper", zak.class);
        return zakVar != null ? zakVar : new zak(fragment);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.f25563LdHgwGPDjtfZsNJM.size(); i++) {
            zaj zajVarM28303DjtfZs = m28303DjtfZs(i);
            if (zajVarM28303DjtfZs != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(zajVarM28303DjtfZs.f25562hKqkFVOX);
                printWriter.println(":");
                zajVarM28303DjtfZs.f25561EcrQTnpuWeUz.mo27963jtfZsNJMlC(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        super.onStart();
        SparseArray sparseArray = this.f25563LdHgwGPDjtfZsNJM;
        Log.d("AutoManageHelper", "onStart " + this.f25578hKqkFVOX + " " + String.valueOf(sparseArray));
        if (this.f25577EcrQTnpuWeUz.get() == null) {
            for (int i = 0; i < this.f25563LdHgwGPDjtfZsNJM.size(); i++) {
                zaj zajVarM28303DjtfZs = m28303DjtfZs(i);
                if (zajVarM28303DjtfZs != null) {
                    zajVarM28303DjtfZs.f25561EcrQTnpuWeUz.mo27958RSAaYb();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        super.onStop();
        for (int i = 0; i < this.f25563LdHgwGPDjtfZsNJM.size(); i++) {
            zaj zajVarM28303DjtfZs = m28303DjtfZs(i);
            if (zajVarM28303DjtfZs != null) {
                zajVarM28303DjtfZs.f25561EcrQTnpuWeUz.mo27965oBRSAaY();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo28142EcrQTnpuWeUzy(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        zaj zajVar = (zaj) this.f25563LdHgwGPDjtfZsNJM.get(i);
        if (zajVar != null) {
            m28305YbLdHgwGPDjtfZsN(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = zajVar.f25559VOXoBRSAa;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.mo20407Cixm(connectionResult);
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zaj m28303DjtfZs(int i) {
        if (this.f25563LdHgwGPDjtfZsNJM.size() <= i) {
            return null;
        }
        SparseArray sparseArray = this.f25563LdHgwGPDjtfZsNJM;
        return (zaj) sparseArray.get(sparseArray.keyAt(i));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo28144ixm() {
        for (int i = 0; i < this.f25563LdHgwGPDjtfZsNJM.size(); i++) {
            zaj zajVarM28303DjtfZs = m28303DjtfZs(i);
            if (zajVarM28303DjtfZs != null) {
                zajVarM28303DjtfZs.f25561EcrQTnpuWeUz.mo27958RSAaYb();
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m28305YbLdHgwGPDjtfZsN(int i) {
        zaj zajVar = (zaj) this.f25563LdHgwGPDjtfZsNJM.get(i);
        this.f25563LdHgwGPDjtfZsNJM.remove(i);
        if (zajVar != null) {
            zajVar.f25561EcrQTnpuWeUz.mo27959fZsNJMl(zajVar);
            zajVar.f25561EcrQTnpuWeUz.mo27965oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m28304fZsNJMl(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Preconditions.m28489zyhKq(googleApiClient, "GoogleApiClient instance cannot be null");
        Preconditions.m28492OXoBRSAaYbL(this.f25563LdHgwGPDjtfZsNJM.indexOfKey(i) < 0, pMSxj.dVUD + i);
        zam zamVar = (zam) this.f25577EcrQTnpuWeUz.get();
        Log.d("AutoManageHelper", "starting AutoManage for client " + i + " " + this.f25578hKqkFVOX + " " + String.valueOf(zamVar));
        zaj zajVar = new zaj(this, i, googleApiClient, onConnectionFailedListener);
        googleApiClient.mo27960lCixm(zajVar);
        this.f25563LdHgwGPDjtfZsNJM.put(i, zajVar);
        if (this.f25578hKqkFVOX && zamVar == null) {
            Log.d("AutoManageHelper", "connecting ".concat(googleApiClient.toString()));
            googleApiClient.mo27958RSAaYb();
        }
    }
}
