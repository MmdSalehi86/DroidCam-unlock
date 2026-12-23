package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbnw extends UnifiedNativeAd {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbmf f30694ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbnv f30695zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f30692EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VideoController f30693RSAaYb = new VideoController();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List f30696oBRSAaY = new ArrayList();

    public zzbnw(zzbnv zzbnvVar) {
        zzbme zzbmcVar;
        this.f30695zyhKqkFVOX = zzbnvVar;
        zzbmf zzbmfVar = null;
        try {
            List listMo31595RSAaYb = zzbnvVar.mo31595RSAaYb();
            if (listMo31595RSAaYb != null) {
                for (Object obj : listMo31595RSAaYb) {
                    if (obj instanceof IBinder) {
                        IBinder iBinder = (IBinder) obj;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                        zzbmcVar = iInterfaceQueryLocalInterface instanceof zzbme ? (zzbme) iInterfaceQueryLocalInterface : new zzbmc(iBinder);
                    } else {
                        zzbmcVar = null;
                    }
                    if (zzbmcVar != null) {
                        this.f30692EcrQTnpuWeUzy.add(new zzbmf(zzbmcVar));
                    }
                }
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
        try {
            List listMo31609hKqkFVOX = this.f30695zyhKqkFVOX.mo31609hKqkFVOX();
            if (listMo31609hKqkFVOX != null) {
                for (Object obj2 : listMo31609hKqkFVOX) {
                    com.google.android.gms.ads.internal.client.zzdg zzdgVarM26701hKqkFVOXoBRS = obj2 instanceof IBinder ? com.google.android.gms.ads.internal.client.zzdf.m26701hKqkFVOXoBRS((IBinder) obj2) : null;
                    if (zzdgVarM26701hKqkFVOXoBRS != null) {
                        this.f30696oBRSAaY.add(new com.google.android.gms.ads.internal.client.zzdh(zzdgVarM26701hKqkFVOXoBRS));
                    }
                }
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e2);
        }
        try {
            zzbme zzbmeVarMo31606jtfZsNJMlC = this.f30695zyhKqkFVOX.mo31606jtfZsNJMlC();
            if (zzbmeVarMo31606jtfZsNJMlC != null) {
                zzbmfVar = new zzbmf(zzbmeVarMo31606jtfZsNJMlC);
            }
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e3);
        }
        this.f30694ixm = zzbmfVar;
        try {
            if (this.f30695zyhKqkFVOX.mo31594DjtfZs() != null) {
                new zzbly(this.f30695zyhKqkFVOX.mo31594DjtfZs());
            }
        } catch (RemoteException e4) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e4);
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final List mo26499EcrQTnpuWeUzy() {
        return this.f30692EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final NativeAd.Image mo26500RSAaYb() {
        return this.f30694ixm;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final VideoController mo26501fZsNJMl() {
        try {
            zzbnv zzbnvVar = this.f30695zyhKqkFVOX;
            if (zzbnvVar.mo31605zyhKq() != null) {
                this.f30693RSAaYb.m26443EcrQTnpuWeUzy(zzbnvVar.mo31605zyhKq());
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Exception occurred while getting video controller", e);
        }
        return this.f30693RSAaYb;
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final String mo26502lCixm() {
        try {
            return this.f30695zyhKqkFVOX.mo31601qkFVOXoB();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final String mo26503ixm() {
        try {
            return this.f30695zyhKqkFVOX.mo31608oBRSAaY();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final String mo26504puWeUzyhK() {
        try {
            return this.f30695zyhKqkFVOX.mo31597lCixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final String mo26505zyhKqkFVOX() {
        try {
            return this.f30695zyhKqkFVOX.mo31602ixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final Object mo26506YbLdHgwGPDjtfZsN() {
        try {
            IObjectWrapper iObjectWrapperMo31598VOXoBRSAa = this.f30695zyhKqkFVOX.mo31598VOXoBRSAa();
            if (iObjectWrapperMo31598VOXoBRSAa != null) {
                return ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo31598VOXoBRSAa);
            }
            return null;
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final String mo26507jtfZsNJMlC() {
        try {
            return this.f30695zyhKqkFVOX.mo31603puWeUzyhK();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Double mo26508qkFVOXoBRSAaY() {
        try {
            double dMo31596fZsNJMl = this.f30695zyhKqkFVOX.mo31596fZsNJMl();
            if (dMo31596fZsNJMl == -1.0d) {
                return null;
            }
            return Double.valueOf(dMo31596fZsNJMl);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.UnifiedNativeAd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final String mo26509oBRSAaY() {
        try {
            return this.f30695zyhKqkFVOX.mo31604YbLdHgwGPDjtfZsN();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }
}
