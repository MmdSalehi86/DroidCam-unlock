package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp extends GoogleApi<Api.ApiOptions.NoOptions> implements AppSetIdClient {

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final Api f45341RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final Api.ClientKey f45342qkFVOXoB;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final Api.AbstractClientBuilder f45343zyhKq;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final GoogleApiAvailabilityLight f45344DjtfZs;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Context f45345YbLdHgwGPDjtfZsN;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        f45342qkFVOXoB = clientKey;
        zzn zznVar = new zzn();
        f45343zyhKq = zznVar;
        f45341RSAaYbLdHgwGP = new Api("AppSet.API", zznVar, clientKey);
    }

    public zzp(Context context, GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        super(context, f45341RSAaYbLdHgwGP, Api.ApiOptions.f25168RSAaYbLdHgwGP, GoogleApi.Settings.f25207ixm);
        this.f45345YbLdHgwGPDjtfZsN = context;
        this.f45344DjtfZs = googleApiAvailabilityLight;
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task getAppSetIdInfo() {
        return this.f45344DjtfZs.mo27832fZsNJMl(this.f45345YbLdHgwGPDjtfZsN, 212800000) == 0 ? m27938RSAaYb(TaskApiCall.m28092zyhKqkFVOX().m28099RSAaYb(com.google.android.gms.appset.zze.zza).m28098EcrQTnpuWeUzy(new RemoteCall() { // from class: com.google.android.gms.internal.appset.zzm
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) {
                ((zzg) ((zzd) obj).m28408Cixm()).m41409DjtfZsNJ(new com.google.android.gms.appset.zza(null, null), new zzo(this.f45339zyhKqkFVOX, (TaskCompletionSource) obj2));
            }
        }).m28100ixm(false).m28102oBRSAaY(27601).m28101zyhKqkFVOX()) : Tasks.forException(new ApiException(new Status(17)));
    }
}
