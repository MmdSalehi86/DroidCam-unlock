package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zabu implements BaseGmsClient.ConnectionProgressReportCallbacks, zacs {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ApiKey f25487EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Api.Client f25490zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ GoogleApiManager f25491jtfZsNJMlC;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public IAccountAccessor f25489ixm = null;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Set f25488RSAaYb = null;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f25492oBRSAaY = false;

    public zabu(GoogleApiManager googleApiManager, Api.Client client, ApiKey apiKey) {
        this.f25491jtfZsNJMlC = googleApiManager;
        this.f25490zyhKqkFVOX = client;
        this.f25487EcrQTnpuWeUzy = apiKey;
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo28264EcrQTnpuWeUzy(ConnectionResult connectionResult) {
        zabq zabqVar = (zabq) this.f25491jtfZsNJMlC.f25285EcrQTnpuWeU.get(this.f25487EcrQTnpuWeUzy);
        if (zabqVar != null) {
            zabqVar.m28240ZsNJMlCixm(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo28265RSAaYb(int i) {
        zabq zabqVar = (zabq) this.f25491jtfZsNJMlC.f25285EcrQTnpuWeU.get(this.f25487EcrQTnpuWeUzy);
        if (zabqVar != null) {
            if (zabqVar.f25477ZsNJMlCixm) {
                zabqVar.m28240ZsNJMlCixm(new ConnectionResult(17));
            } else {
                zabqVar.onConnectionSuspended(i);
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m28266lCixm() {
        IAccountAccessor iAccountAccessor;
        if (!this.f25492oBRSAaY || (iAccountAccessor = this.f25489ixm) == null) {
            return;
        }
        this.f25490zyhKqkFVOX.mo27893RSAaYb(iAccountAccessor, this.f25488RSAaYb);
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo28267ixm(IAccountAccessor iAccountAccessor, Set set) {
        if (iAccountAccessor == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            mo28264EcrQTnpuWeUzy(new ConnectionResult(4));
        } else {
            this.f25489ixm = iAccountAccessor;
            this.f25488RSAaYb = set;
            m28266lCixm();
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo28159zyhKqkFVOX(ConnectionResult connectionResult) {
        this.f25491jtfZsNJMlC.f25292OXoBRSAa.post(new zabt(this, connectionResult));
    }
}
