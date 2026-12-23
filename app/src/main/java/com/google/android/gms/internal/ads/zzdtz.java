package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdtz extends zzbsd implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzblo {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzdpo f36364VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzea f36366EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public View f36368hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f36365RSAaY = false;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f36367LdHgwGPDjtfZsNJM = false;

    public zzdtz(zzdpo zzdpoVar, zzdpt zzdptVar) {
        this.f36368hKqkFVOX = zzdptVar.m34014fZsNJMl();
        this.f36366EcrQTnpuWeUz = zzdptVar.m34009hKqkFVOXoB();
        this.f36364VOXoBRSAa = zzdpoVar;
        if (zzdptVar.m34035ixm() != null) {
            zzdptVar.m34035ixm().mo32699RSAaYbLdHgwGPDjt(this);
        }
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static final void m34238hKqkFVOXoBRS(zzbsh zzbshVar, int i) {
        try {
            zzbshVar.mo31700EcrQTnpuWeUz(i);
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private final void m34239jtfZsNJMlC() {
        View view;
        zzdpo zzdpoVar = this.f36364VOXoBRSAa;
        if (zzdpoVar == null || (view = this.f36368hKqkFVOX) == null) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        zzdpoVar.m33962SAaYbLdH(view, map, map, zzdpo.m33942ixm(view));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    private final void m34240oBRSAaY() {
        View view = this.f36368hKqkFVOX;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f36368hKqkFVOX);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        m34239jtfZsNJMlC();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m34239jtfZsNJMlC();
    }

    @Override // com.google.android.gms.internal.ads.zzbse
    public final void zzc() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        m34240oBRSAaY();
        zzdpo zzdpoVar = this.f36364VOXoBRSAa;
        if (zzdpoVar != null) {
            zzdpoVar.mo33285zyhKqkFVOX();
        }
        this.f36364VOXoBRSAa = null;
        this.f36368hKqkFVOX = null;
        this.f36366EcrQTnpuWeUz = null;
        this.f36365RSAaY = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbse
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final com.google.android.gms.ads.internal.client.zzea mo31695EcrQTnpuWeUzy() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        if (!this.f36365RSAaY) {
            return this.f36366EcrQTnpuWeUz;
        }
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("getVideoController: Instream ad should not be used after destroyed");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbse
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final zzbmb mo31696RSAaYb() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        if (this.f36365RSAaY) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("getVideoController: Instream ad should not be used after destroyed");
            return null;
        }
        zzdpo zzdpoVar = this.f36364VOXoBRSAa;
        if (zzdpoVar == null || zzdpoVar.m33954VOXoBRSAa() == null) {
            return null;
        }
        return zzdpoVar.m33954VOXoBRSAa().m33995zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzbse
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public final void mo31697YbLdHgwGPDjtfZsN(IObjectWrapper iObjectWrapper) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        mo31698LdHgwGPDjtfZsNJMl(iObjectWrapper, new zzdtx(this));
    }

    @Override // com.google.android.gms.internal.ads.zzbse
    /* JADX INFO: renamed from: ⵊÓᏣL㩊dⰬH㽄ì㵌gẂw㬞á㾪GᧅP㑌D㣋j㷿Ç㸭tἼâዕÛᄌf㛨Á㸝àℼZ㚢è㐎Ù㝻sᱽN㞑JᴈÀしð㙌M㘠éᡍú㧏l㔱þ */
    public final void mo31698LdHgwGPDjtfZsNJMl(IObjectWrapper iObjectWrapper, zzbsh zzbshVar) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        if (this.f36365RSAaY) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Instream ad can not be shown after destroy().");
            m34238hKqkFVOXoBRS(zzbshVar, 2);
            return;
        }
        View view = this.f36368hKqkFVOX;
        if (view == null || this.f36366EcrQTnpuWeUz == null) {
            String str = view == null ? "can not get video view." : "can not get video controller.";
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Instream internal error: ".concat(str));
            m34238hKqkFVOXoBRS(zzbshVar, 0);
            return;
        }
        if (this.f36367LdHgwGPDjtfZsNJM) {
            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Instream ad should not be used again.");
            m34238hKqkFVOXoBRS(zzbshVar, 1);
            return;
        }
        this.f36367LdHgwGPDjtfZsNJM = true;
        m34240oBRSAaY();
        ((ViewGroup) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper)).addView(this.f36368hKqkFVOX, new ViewGroup.LayoutParams(-1, -1));
        com.google.android.gms.ads.internal.zzt.m27406ixm();
        zzcge.m32334zyhKqkFVOX(this.f36368hKqkFVOX, this);
        com.google.android.gms.ads.internal.zzt.m27406ixm();
        zzcge.m32333EcrQTnpuWeUzy(this.f36368hKqkFVOX, this);
        m34239jtfZsNJMlC();
        try {
            zzbshVar.mo31699ixm();
        } catch (RemoteException e) {
            int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzblo
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo31497zyhKqkFVOX() {
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdty
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    this.f36363hKqkFVOX.zzc();
                } catch (RemoteException e) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
                }
            }
        });
    }
}
