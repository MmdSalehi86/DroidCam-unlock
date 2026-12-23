package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zact extends com.google.android.gms.signin.internal.zac implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final Api.AbstractClientBuilder f25525lCixm = com.google.android.gms.signin.zad.f48942ixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Api.AbstractClientBuilder f25526VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Set f25527RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public zacs f25528zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Handler f25529EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final ClientSettings f25530LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public com.google.android.gms.signin.zae f25531jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f25532hKqkFVOX;

    public zact(Context context, Handler handler, ClientSettings clientSettings) {
        Api.AbstractClientBuilder abstractClientBuilder = f25525lCixm;
        this.f25532hKqkFVOX = context;
        this.f25529EcrQTnpuWeUz = handler;
        this.f25530LdHgwGPDjtfZsNJM = (ClientSettings) Preconditions.m28489zyhKq(clientSettings, "ClientSettings must not be null");
        this.f25527RSAaY = clientSettings.m28442jtfZsNJMlC();
        this.f25526VOXoBRSAa = abstractClientBuilder;
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28277ZsNJMlCi(zact zactVar, com.google.android.gms.signin.internal.zak zakVar) {
        ConnectionResult connectionResultM45680x30d4d93a = zakVar.m45680x30d4d93a();
        if (connectionResultM45680x30d4d93a.m27824sNJMlC()) {
            com.google.android.gms.common.internal.zav zavVar = (com.google.android.gms.common.internal.zav) Preconditions.m28484qkFVOXoB(zakVar.m45681AaYbLdH());
            ConnectionResult connectionResultM28613x30d4d93a = zavVar.m28613x30d4d93a();
            if (!connectionResultM28613x30d4d93a.m27824sNJMlC()) {
                String strValueOf = String.valueOf(connectionResultM28613x30d4d93a);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zactVar.f25528zyhKqkFVO.mo28264EcrQTnpuWeUzy(connectionResultM28613x30d4d93a);
                zactVar.f25531jtfZsNJMlC.mo27895lCixm();
                return;
            }
            zactVar.f25528zyhKqkFVO.mo28267ixm(zavVar.m28614AaYbLdH(), zactVar.f25527RSAaY);
        } else {
            zactVar.f25528zyhKqkFVO.mo28264EcrQTnpuWeUzy(connectionResultM45680x30d4d93a);
        }
        zactVar.f25531jtfZsNJMlC.mo27895lCixm();
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        this.f25531jtfZsNJMlC.mo45675qkFVOXoB(this);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        this.f25528zyhKqkFVO.mo28265RSAaYb(i);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ */
    public final void mo28161QTnpuWeUzyhK(com.google.android.gms.signin.internal.zak zakVar) {
        this.f25529EcrQTnpuWeUz.post(new zacr(this, zakVar));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final void m28278Cixm(zacs zacsVar) {
        com.google.android.gms.signin.zae zaeVar = this.f25531jtfZsNJMlC;
        if (zaeVar != null) {
            zaeVar.mo27895lCixm();
        }
        this.f25530LdHgwGPDjtfZsNJM.m28441YbLdHgwGPDjtfZsN(Integer.valueOf(System.identityHashCode(this)));
        Api.AbstractClientBuilder abstractClientBuilder = this.f25526VOXoBRSAa;
        Context context = this.f25532hKqkFVOX;
        Handler handler = this.f25529EcrQTnpuWeUz;
        ClientSettings clientSettings = this.f25530LdHgwGPDjtfZsNJM;
        this.f25531jtfZsNJMlC = abstractClientBuilder.mo27886ixm(context, handler.getLooper(), clientSettings, clientSettings.m28443qkFVOXoBRSAaY(), this, this);
        this.f25528zyhKqkFVO = zacsVar;
        Set set = this.f25527RSAaY;
        if (set == null || set.isEmpty()) {
            this.f25529EcrQTnpuWeUz.post(new zacq(this));
        } else {
            this.f25531jtfZsNJMlC.mo45674lCixm();
        }
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo20407Cixm(ConnectionResult connectionResult) {
        this.f25528zyhKqkFVO.mo28264EcrQTnpuWeUzy(connectionResult);
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public final void m28279XoB() {
        com.google.android.gms.signin.zae zaeVar = this.f25531jtfZsNJMlC;
        if (zaeVar != null) {
            zaeVar.mo27895lCixm();
        }
    }
}
