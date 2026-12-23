package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zaaj implements zabf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f25370EcrQTnpuWeUzy = false;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zabi f25371zyhKqkFVOX;

    public zaaj(zabi zabiVar) {
        this.f25371zyhKqkFVOX = zabiVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo28150EcrQTnpuWeUzy() {
        if (this.f25370EcrQTnpuWeUzy) {
            this.f25370EcrQTnpuWeUzy = false;
            this.f25371zyhKqkFVOX.m28210DjtfZs(new zaai(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo28151RSAaYb(int i) {
        this.f25371zyhKqkFVOX.m28215YbLdHgwGPDjtfZsN(null);
        this.f25371zyhKqkFVOX.f25458YbLdHgw.mo28198EcrQTnpuWeUzy(i, this.f25370EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m28152lCixm() {
        if (this.f25370EcrQTnpuWeUzy) {
            this.f25370EcrQTnpuWeUzy = false;
            this.f25371zyhKqkFVOX.f25455OXoBRSAa.f25437AaYbLdHgwGPDjtfZ.m28299EcrQTnpuWeUzy();
            mo28155jtfZsNJMlC();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo28153ixm(ConnectionResult connectionResult, Api api, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo28154zyhKqkFVOX(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean mo28155jtfZsNJMlC() {
        if (this.f25370EcrQTnpuWeUzy) {
            return false;
        }
        Set set = this.f25371zyhKqkFVOX.f25455OXoBRSAa.f25428sNJMlCixm;
        if (set == null || set.isEmpty()) {
            this.f25371zyhKqkFVOX.m28215YbLdHgwGPDjtfZsN(null);
            return true;
        }
        this.f25370EcrQTnpuWeUzy = true;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((zada) it.next()).m28295lCixm();
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final BaseImplementation.ApiMethodImpl mo28156qkFVOXoBRSAaY(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        try {
            this.f25371zyhKqkFVOX.f25455OXoBRSAa.f25437AaYbLdHgwGPDjtfZ.m28300zyhKqkFVOX(apiMethodImpl);
            zabe zabeVar = this.f25371zyhKqkFVOX.f25455OXoBRSAa;
            Api.Client client = (Api.Client) zabeVar.f25430RSAaYbLdHgwGP.get(apiMethodImpl.m28004ixm());
            Preconditions.m28489zyhKq(client, "Appropriate Api was not requested.");
            if (client.mo27901zyhKqkFVOX() || !this.f25371zyhKqkFVOX.f25452zyhKqkFVO.containsKey(apiMethodImpl.m28004ixm())) {
                apiMethodImpl.m28007xm(client);
                return apiMethodImpl;
            }
            apiMethodImpl.m28006AaYbLdHgwGPDjtfZ(new Status(17));
            return apiMethodImpl;
        } catch (DeadObjectException unused) {
            this.f25371zyhKqkFVOX.m28210DjtfZs(new zaah(this, this));
            return apiMethodImpl;
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo28157oBRSAaY() {
    }
}
