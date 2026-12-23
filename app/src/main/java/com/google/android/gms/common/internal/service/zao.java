package com.google.android.gms.common.internal.service;

import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final class zao extends GoogleApi implements TelemetryLoggingClient {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final Api.AbstractClientBuilder f25791DjtfZs;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final Api f25792qkFVOXoB;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final Api.ClientKey f25793YbLdHgwGPDjtfZsN;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        f25793YbLdHgwGPDjtfZsN = clientKey;
        zan zanVar = new zan();
        f25791DjtfZs = zanVar;
        f25792qkFVOXoB = new Api("ClientTelemetry.API", zanVar, clientKey);
    }

    public zao(Context context, TelemetryLoggingOptions telemetryLoggingOptions) {
        super(context, f25792qkFVOXoB, telemetryLoggingOptions, GoogleApi.Settings.f25207ixm);
    }

    @Override // com.google.android.gms.common.internal.TelemetryLoggingClient
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Task mo28509zyhKqkFVOX(final TelemetryData telemetryData) {
        TaskApiCall.Builder builderM28092zyhKqkFVOX = TaskApiCall.m28092zyhKqkFVOX();
        builderM28092zyhKqkFVOX.m28099RSAaYb(com.google.android.gms.internal.base.zaf.f45353zyhKqkFVOX);
        builderM28092zyhKqkFVOX.m28100ixm(false);
        builderM28092zyhKqkFVOX.m28098EcrQTnpuWeUzy(new RemoteCall() { // from class: com.google.android.gms.common.internal.service.zam
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) {
                Api.ClientKey clientKey = zao.f25793YbLdHgwGPDjtfZsN;
                ((zai) ((zap) obj).m28408Cixm()).m28586ZsNJMlCi(telemetryData);
                ((TaskCompletionSource) obj2).setResult(null);
            }
        });
        return m27944ixm(builderM28092zyhKqkFVOX.m28101zyhKqkFVOX());
    }
}
