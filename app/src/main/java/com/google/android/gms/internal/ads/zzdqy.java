package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.util.Clock;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdqy implements View.OnClickListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzbns f36104VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzbpq f36105RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public WeakReference f36106zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Clock f36107EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String f36108LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Long f36109jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzdux f36110hKqkFVOX;

    public zzdqy(zzdux zzduxVar, Clock clock) {
        this.f36110hKqkFVOX = zzduxVar;
        this.f36107EcrQTnpuWeUz = clock;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeakReference weakReference = this.f36106zyhKqkFVO;
        if (weakReference == null || weakReference.get() != view) {
            return;
        }
        if (this.f36108LdHgwGPDjtfZsNJM != null && this.f36109jtfZsNJMlC != null) {
            HashMap map = new HashMap();
            map.put("id", this.f36108LdHgwGPDjtfZsNJM);
            map.put("time_interval", String.valueOf(this.f36107EcrQTnpuWeUz.mo28736zyhKqkFVOX() - this.f36109jtfZsNJMlC.longValue()));
            map.put("messageType", "onePointFiveClick");
            this.f36110hKqkFVOX.m34271jtfZsNJMlC("sendMessageToNativeJs", map);
        }
        m34137RSAaYb();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbns m34136EcrQTnpuWeUzy() {
        return this.f36104VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34137RSAaYb() {
        View view;
        this.f36108LdHgwGPDjtfZsNJM = null;
        this.f36109jtfZsNJMlC = null;
        WeakReference weakReference = this.f36106zyhKqkFVO;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        view.setClickable(false);
        view.setOnClickListener(null);
        this.f36106zyhKqkFVO = null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34138ixm() {
        if (this.f36104VOXoBRSAa == null || this.f36109jtfZsNJMlC == null) {
            return;
        }
        m34137RSAaYb();
        try {
            this.f36104VOXoBRSAa.mo31592RSAaYb();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34139zyhKqkFVOX(final zzbns zzbnsVar) {
        this.f36104VOXoBRSAa = zzbnsVar;
        zzbpq zzbpqVar = this.f36105RSAaY;
        if (zzbpqVar != null) {
            this.f36110hKqkFVOX.m34273oBRSAaY("/unconfirmedClick", zzbpqVar);
        }
        zzbpq zzbpqVar2 = new zzbpq() { // from class: com.google.android.gms.internal.ads.zzdqx
            @Override // com.google.android.gms.internal.ads.zzbpq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
                zzdqy zzdqyVar = this.f36103zyhKqkFVOX;
                try {
                    zzdqyVar.f36109jtfZsNJMlC = Long.valueOf(Long.parseLong((String) map.get("timestamp")));
                } catch (NumberFormatException unused) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Failed to call parse unconfirmedClickTimestamp.");
                }
                zzbns zzbnsVar2 = zzbnsVar;
                zzdqyVar.f36108LdHgwGPDjtfZsNJM = (String) map.get("id");
                String str = (String) map.get("asset_id");
                if (zzbnsVar2 == null) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Received unconfirmed click but UnconfirmedClickListener is null.");
                } else {
                    try {
                        zzbnsVar2.mo31593sNJMlCixm(str);
                    } catch (RemoteException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
                    }
                }
            }
        };
        this.f36105RSAaY = zzbpqVar2;
        this.f36110hKqkFVOX.m34262RSAaYb("/unconfirmedClick", zzbpqVar2);
    }
}
