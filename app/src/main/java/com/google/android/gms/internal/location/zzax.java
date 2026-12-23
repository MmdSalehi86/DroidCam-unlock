package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.util.Log;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.location.LocationStatusCodes;

/* JADX INFO: loaded from: classes2.dex */
final class zzax extends zzaj {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public BaseImplementation.ResultHolder f46030hKqkFVOX;

    public zzax(BaseImplementation.ResultHolder resultHolder) {
        this.f46030hKqkFVOX = resultHolder;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m42199AaYbLdH(int i) {
        if (this.f46030hKqkFVOX == null) {
            Log.wtf("LocationClientImpl", "onRemoveGeofencesResult called multiple times", new Exception());
            return;
        }
        this.f46030hKqkFVOX.mo28005zyhKqkFVOX(LocationStatusCodes.m44617EcrQTnpuWeUzy(LocationStatusCodes.m44618zyhKqkFVOX(i)));
        this.f46030hKqkFVOX = null;
    }

    @Override // com.google.android.gms.internal.location.zzak
    /* JADX INFO: renamed from: 㚛ÉၹÚ㹹zⰖûᲄy㬺ÅᐕÃ㭦Ä㑧ïቢÝℤhᝊô㳱K㨶ÏᕧÂ㠟qᎩÍ㬕k㤬FᜐVⅣç㜹O㿕Õ㝣ØᒠX㺚ÞჴöᴂÒḅäታo㓺B */
    public final void mo42158zyhKqkFVOXoB(int i, PendingIntent pendingIntent) {
        m42199AaYbLdH(i);
    }

    @Override // com.google.android.gms.internal.location.zzak
    /* JADX INFO: renamed from: 㝊YሑÐᨹb㳕Ó㐾LⲁdနHᗿìᲦg㶙wᒤá㱨GᅆPⅇDᆷj㨎ÇၚtᤀâᶠÛ㼵fᨫÁᘃàㆣZ㕸è㮪Ù㵼sᶨNỚJ㴖À */
    public final void mo42159YbLdHgwGPDjtfZsNJ(int i, String[] strArr) {
        Log.wtf("LocationClientImpl", "Unexpected call to onAddGeofencesResult", new Exception());
    }

    @Override // com.google.android.gms.internal.location.zzak
    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo */
    public final void mo42160hKqkFVOXo(int i, String[] strArr) {
        m42199AaYbLdH(i);
    }
}
