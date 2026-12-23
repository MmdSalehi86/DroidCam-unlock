package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.textclassifier.TextClassifier;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import androidx.core.view.WindowCompat;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.applovin.shadow.okio.Segment;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbhp;
import com.google.android.gms.internal.ads.zzbih;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbog;
import com.google.android.gms.internal.ads.zzboi;
import com.google.android.gms.internal.ads.zzbyg;
import com.google.android.gms.internal.ads.zzbyu;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzcku;
import com.google.android.gms.internal.ads.zzclk;
import com.google.android.gms.internal.ads.zzcmq;
import com.google.android.gms.internal.ads.zzcms;
import com.google.android.gms.internal.ads.zzcne;
import com.google.android.gms.internal.ads.zzdde;
import com.google.android.gms.internal.ads.zzdky;
import com.google.android.gms.internal.ads.zzdzk;
import com.google.android.gms.internal.ads.zzdzl;
import com.google.android.gms.internal.ads.zzeks;
import com.google.android.gms.internal.ads.zzekt;
import com.google.android.gms.internal.ads.zzell;
import com.google.android.gms.internal.ads.zzeln;
import com.google.android.gms.internal.ads.zzgam;
import com.google.android.gms.internal.ads.zzgua;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class zzm extends zzbza implements zzah {

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final int f24285x6428a58a = Color.argb(0, 0, 0, 0);

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public WebChromeClient.CustomViewCallback f24286lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f24287xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f24288OXoBRS;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzcku f24291VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzj f24292RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public FrameLayout f24294zyhKqkFVO;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public Toolbar f24298YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public zzi f24300Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public AdOverlayInfoParcel f24301EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public Runnable f24302YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public zzu f24303LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Activity f24307hKqkFVOX;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f24306jtfZsNJMlC = false;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f24296ZsNJMlCixm = false;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f24290EcrQTnpuWeU = false;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f24293XoBRSAaYbLdHgw = false;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f24305Cixm = 1;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Object f24295eUzyhK = new Object();

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final View.OnClickListener f24297OXoBRSAa = new zzd(this);

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f24304VOXoBRSAaYb = false;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f24299sNJMlCixm = false;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f24289zyhKq = true;

    public zzm(Activity activity) {
        this.f24307hKqkFVOX = activity;
    }

    /* JADX INFO: renamed from: 㾼Wⷈõᬐe㓙U㯡ÈᯑÉ㲒Úーzᴃûᥟy㫩Å㳧Ã㦔Ä㮴ïΐÝ㟩h㸆ô〡K㩛ÏずÂ㩺qᏱÍ㢛k㩽FⲕV㯷ç㭅O㥙Õ, reason: contains not printable characters */
    public static final void m26930WeUzyhKqkFVO(zzeln zzelnVar, View view) {
        if (zzelnVar == null || view == null) {
            return;
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30010EcrQTnpuWeUzyh)).booleanValue() && zzelnVar.m34922EcrQTnpuWeUzy()) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34909ixm(zzelnVar.m34923zyhKqkFVOX(), view);
    }

    public final void zzc() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel != null && this.f24306jtfZsNJMlC) {
            m26938xd324ba0f(adOverlayInfoParcel.f24232EcrQTnpuWeU);
        }
        if (this.f24294zyhKqkFVO != null) {
            this.f24307hKqkFVOX.setContentView(this.f24300Cixm);
            this.f24287xb13f1487 = true;
            this.f24294zyhKqkFVO.removeAllViews();
            this.f24294zyhKqkFVO = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.f24286lCixm;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.f24286lCixm = null;
        }
        this.f24306jtfZsNJMlC = false;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m26931EcrQTnpuWeUzy() {
        this.f24305Cixm = 3;
        Activity activity = this.f24307hKqkFVOX;
        activity.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.f24243Cixm != 5) {
            return;
        }
        activity.overridePendingTransition(0, 0);
        zzcku zzckuVar = this.f24291VOXoBRSAa;
        if (zzckuVar != null) {
            zzckuVar.mo32718Cixm(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    /* JADX INFO: renamed from: ႫBᙷíⴙü〧Î㱪Ô㷡ýᧃRᏦSᨖA㿘Ñ㖺a㪝êゃãᐙæℋY㚣Ðⶹb㷉ÓḹL, reason: contains not printable characters */
    public final void m26932BRSAaYbL(boolean z) throws zzh {
        boolean z2;
        Resources.Theme theme;
        ?? r2;
        if (!this.f24287xb13f1487) {
            this.f24307hKqkFVOX.requestWindowFeature(1);
        }
        Activity activity = this.f24307hKqkFVOX;
        Window window = activity.getWindow();
        if (window == null) {
            throw new zzh("Invalid activity, no window available.");
        }
        zzcku zzckuVar = this.f24301EcrQTnpuWeUz.f24234RSAaY;
        zzcms zzcmsVarMo32722tfZsNJMlCixm = zzckuVar != null ? zzckuVar.mo32722tfZsNJMlCixm() : null;
        boolean z3 = zzcmsVarMo32722tfZsNJMlCixm != null && zzcmsVarMo32722tfZsNJMlCixm.mo32738fZsNJMl();
        this.f24293XoBRSAaYbLdHgw = false;
        if (z3) {
            int i = this.f24301EcrQTnpuWeUz.f24232EcrQTnpuWeU;
            if (i == 6) {
                z2 = activity.getResources().getConfiguration().orientation == 1;
                this.f24293XoBRSAaYbLdHgw = z2;
            } else if (i == 7) {
                z2 = activity.getResources().getConfiguration().orientation == 2;
                this.f24293XoBRSAaYbLdHgw = z2;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 41);
        sb.append("Delay onShow to next orientation change: ");
        sb.append(z2);
        String string = sb.toString();
        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string);
        m26938xd324ba0f(this.f24301EcrQTnpuWeUz.f24232EcrQTnpuWeU);
        window.setFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Hardware acceleration on the AdActivity window enabled.");
        if (this.f24290EcrQTnpuWeU) {
            this.f24300Cixm.setBackgroundColor(f24285x6428a58a);
        } else {
            this.f24300Cixm.setBackgroundColor(-16777216);
        }
        activity.setContentView(this.f24300Cixm);
        this.f24287xb13f1487 = true;
        if (z) {
            try {
                com.google.android.gms.ads.internal.zzt.m27408puWeUzyhK();
                zzcku zzckuVar2 = this.f24301EcrQTnpuWeUz.f24234RSAaY;
                zzcne zzcneVarMo32708YbLdHgw = zzckuVar2 != null ? zzckuVar2.mo32708YbLdHgw() : null;
                zzcku zzckuVar3 = this.f24301EcrQTnpuWeUz.f24234RSAaY;
                String strMo32673vIEcrQTnpuWeU = zzckuVar3 != null ? zzckuVar3.mo32673vIEcrQTnpuWeU() : null;
                AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
                VersionInfoParcel versionInfoParcel = adOverlayInfoParcel.f24237eUzyhK;
                zzcku zzckuVar4 = adOverlayInfoParcel.f24234RSAaY;
                String str = strMo32673vIEcrQTnpuWeU;
                theme = null;
                boolean z4 = false;
                zzcku zzckuVarM32791zyhKqkFVOX = zzclk.m32791zyhKqkFVOX(activity, zzcneVarMo32708YbLdHgw, str, true, z3, null, null, versionInfoParcel, null, null, zzckuVar4 != null ? zzckuVar4.mo32484fZsNJMl() : null, zzbhp.m31075zyhKqkFVOX(), null, null, null, null, null);
                this.f24291VOXoBRSAa = zzckuVarM32791zyhKqkFVOX;
                zzcms zzcmsVarMo32722tfZsNJMlCixm2 = zzckuVarM32791zyhKqkFVOX.mo32722tfZsNJMlCixm();
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.f24301EcrQTnpuWeUz;
                zzbog zzbogVar = adOverlayInfoParcel2.f24230OXoBRS;
                zzboi zzboiVar = adOverlayInfoParcel2.f24246LdHgwGPDjtfZsNJM;
                zzad zzadVar = adOverlayInfoParcel2.f24238ZsNJMlCixm;
                zzcku zzckuVar5 = adOverlayInfoParcel2.f24234RSAaY;
                zzcmsVarMo32722tfZsNJMlCixm2.mo32765EcrQTnpuWeUzyhK(null, zzbogVar, null, zzboiVar, zzadVar, true, null, zzckuVar5 != null ? zzckuVar5.mo32722tfZsNJMlCixm().mo32775jtfZsNJMlC() : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                this.f24291VOXoBRSAa.mo32722tfZsNJMlCixm().mo32787x9b5a29ab(new zzcmq() { // from class: com.google.android.gms.ads.internal.overlay.zzg
                    @Override // com.google.android.gms.internal.ads.zzcmq
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                    public final /* synthetic */ void mo26928zyhKqkFVOX(boolean z5, int i3, String str2, String str3) {
                        zzcku zzckuVar6 = this.f24275hKqkFVOX.f24291VOXoBRSAa;
                        if (zzckuVar6 != null) {
                            zzckuVar6.mo32701sNJMlCixm();
                        }
                    }
                });
                AdOverlayInfoParcel adOverlayInfoParcel3 = this.f24301EcrQTnpuWeUz;
                String str2 = adOverlayInfoParcel3.f24235XoBRSAaYbLdHgw;
                if (str2 != null) {
                    this.f24291VOXoBRSAa.loadUrl(str2);
                } else {
                    String str3 = adOverlayInfoParcel3.f24228lCixm;
                    if (str3 == null) {
                        throw new zzh("No URL or HTML to display in ad overlay.");
                    }
                    this.f24291VOXoBRSAa.loadDataWithBaseURL(adOverlayInfoParcel3.f24250jtfZsNJMlC, str3, "text/html", "UTF-8", null);
                }
                zzcku zzckuVar6 = this.f24301EcrQTnpuWeUz.f24234RSAaY;
                r2 = z4;
                if (zzckuVar6 != null) {
                    zzckuVar6.mo32712Cixm(this);
                    r2 = z4;
                }
            } catch (Exception e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error obtaining webview.", e);
                throw new zzh("Could not obtain webview for the overlay.", e);
            }
        } else {
            theme = null;
            r2 = 0;
            zzcku zzckuVar7 = this.f24301EcrQTnpuWeUz.f24234RSAaY;
            this.f24291VOXoBRSAa = zzckuVar7;
            zzckuVar7.mo32674yhKqkFVOX(this.f24307hKqkFVOX);
        }
        if (this.f24301EcrQTnpuWeUz.f24239x6428a58a) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.f24291VOXoBRSAa.mo32702Cixm(), r2);
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30199Cixm)).booleanValue() && Build.VERSION.SDK_INT >= 27) {
                this.f24291VOXoBRSAa.mo32702Cixm().setTextClassifier(TextClassifier.NO_OP);
            }
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30315qkFVOXoBRS)).booleanValue()) {
                this.f24291VOXoBRSAa.mo32702Cixm().setDownloadListener(new DownloadListener() { // from class: com.google.android.gms.ads.internal.overlay.zze
                    @Override // android.webkit.DownloadListener
                    public final /* synthetic */ void onDownloadStart(String str4, String str5, String str6, String str7, long j) {
                        int i3 = zzm.f24285x6428a58a;
                    }
                });
            }
        }
        this.f24291VOXoBRSAa.mo32718Cixm(this);
        zzcku zzckuVar8 = this.f24301EcrQTnpuWeUz.f24234RSAaY;
        if (zzckuVar8 != null) {
            m26930WeUzyhKqkFVO(zzckuVar8.mo32681xb13f1487(), this.f24300Cixm);
        }
        if (this.f24301EcrQTnpuWeUz.f24243Cixm != 5) {
            ViewParent parent = this.f24291VOXoBRSAa.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f24291VOXoBRSAa.mo32711ixm());
            }
            if (this.f24290EcrQTnpuWeU) {
                this.f24291VOXoBRSAa.mo32709zyhK();
            }
            if (!this.f24301EcrQTnpuWeUz.f24239x6428a58a || Build.VERSION.SDK_INT < 24) {
                this.f24300Cixm.addView(this.f24291VOXoBRSAa.mo32711ixm(), -1, -1);
            } else {
                Toolbar toolbar = new Toolbar(this.f24307hKqkFVOX);
                this.f24298YbLdHgwGPDjtfZsN = toolbar;
                toolbar.setId(View.generateViewId());
                this.f24291VOXoBRSAa.mo32711ixm().setId(View.generateViewId());
                this.f24298YbLdHgwGPDjtfZsN.setBackgroundColor(-12303292);
                this.f24298YbLdHgwGPDjtfZsN.setVisibility(r2);
                try {
                    this.f24298YbLdHgwGPDjtfZsN.setNavigationIcon(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32267lCixm().getDrawable(R.drawable.admob_close_button_white_cross, theme));
                } catch (Resources.NotFoundException | NullPointerException e2) {
                    com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Error obtaining close icon.", e2);
                }
                this.f24298YbLdHgwGPDjtfZsN.setNavigationOnClickListener(this.f24297OXoBRSAa);
                this.f24298YbLdHgwGPDjtfZsN.setTitleMarginStart(r2);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(10);
                this.f24300Cixm.addView(this.f24298YbLdHgwGPDjtfZsN, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(3, this.f24298YbLdHgwGPDjtfZsN.getId());
                layoutParams2.addRule(12);
                this.f24300Cixm.addView(this.f24291VOXoBRSAa.mo32711ixm(), layoutParams2);
                m26946wGPDjtfZ(this.f24298YbLdHgwGPDjtfZsN);
            }
        }
        if (!z && !this.f24293XoBRSAaYbLdHgw) {
            m26940Cixm();
        }
        if (this.f24301EcrQTnpuWeUz.f24243Cixm != 5) {
            m26943xf6a01a9e(z3);
            if (this.f24291VOXoBRSAa.mo32679fZsNJMlCixm()) {
                m26941xdf894851(z3, true);
                return;
            }
            return;
        }
        Activity activity2 = this.f24307hKqkFVOX;
        zzeks zzeksVarM34894oBRSAaY = zzekt.m34894oBRSAaY();
        zzeksVarM34894oBRSAaY.mo34859zyhKqkFVOX(activity2);
        zzeksVarM34894oBRSAaY.mo34856EcrQTnpuWeUzy(this);
        zzeksVarM34894oBRSAaY.mo34858ixm(this.f24301EcrQTnpuWeUz.f24229xb13f1487);
        zzeksVarM34894oBRSAaY.mo34857RSAaYb(this.f24301EcrQTnpuWeUz.f24248VOXoBRSAaYb);
        try {
            m26944QTnpuWeUzyhK(zzeksVarM34894oBRSAaY.mo34860oBRSAaY());
        } catch (RemoteException | zzh e3) {
            throw new zzh(e3.getMessage(), e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ႽÿᝌCᰒµⳲñ㤗åヴiቇxᅗmငË㤢ë㭠ᗷዶတ㩭ᇹᓶ㫵㚝㦭㶵ỏ㛬ㆫ㸫ᰀᨾ㶩ᒮ */
    public final void mo26910Cixm(int i, int i2, Intent intent) {
        zzdzl zzdzlVarMo32759sNJMlCixm;
        AdOverlayInfoParcel adOverlayInfoParcel;
        if (i == 236) {
            zzbih zzbihVar = zzbiq.f30163tfZsNJMlCixm;
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 66);
                sb.append("Callback from intent launch with requestCode: 236 and resultCode: ");
                sb.append(i2);
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
                zzcku zzckuVar = this.f24291VOXoBRSAa;
                if (zzckuVar == null || zzckuVar.mo32722tfZsNJMlCixm() == null || (zzdzlVarMo32759sNJMlCixm = zzckuVar.mo32722tfZsNJMlCixm().mo32759sNJMlCixm()) == null || (adOverlayInfoParcel = this.f24301EcrQTnpuWeUz) == null || !((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
                    return;
                }
                zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVarMo32759sNJMlCixm.m34439zyhKqkFVOX();
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "hilca");
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("gqi", zzgua.m37411zyhKqkFVOX(adOverlayInfoParcel.f24229xb13f1487));
                StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length());
                sb2.append(i2);
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("hilr", sb2.toString());
                if (i2 == -1 && intent != null) {
                    String stringExtra = intent.getStringExtra("callerPackage");
                    String stringExtra2 = intent.getStringExtra("loadingStage");
                    if (stringExtra != null) {
                        zzdzkVarM34439zyhKqkFVOX.m34430ixm("hilcp", stringExtra);
                    }
                    if (stringExtra2 != null) {
                        zzdzkVarM34439zyhKqkFVOX.m34430ixm("hills", stringExtra2);
                    }
                }
                zzdzkVarM34439zyhKqkFVOX.m34433jtfZsNJMlC();
            }
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m26933yhKqkFVOXoB(boolean z) {
        if (z) {
            this.f24300Cixm.setBackgroundColor(0);
        } else {
            this.f24300Cixm.setBackgroundColor(-16777216);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo26911DjtfZs() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) != null) {
            zzrVar.mo26960VOXoBRSAa();
        }
        zzcku zzckuVar = this.f24291VOXoBRSAa;
        if (zzckuVar != null) {
            try {
                this.f24300Cixm.removeView(zzckuVar.mo32711ixm());
            } catch (NullPointerException unused) {
            }
        }
        m26948gwGPDjtfZsNJMl();
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᅰiᕭxᅌmᣮËᦱë㮗ᜠ㱿㘈㺒㮖ᙕ㵷 */
    public void mo26912ixm(Bundle bundle) {
        zzr zzrVar;
        if (!this.f24287xb13f1487) {
            this.f24307hKqkFVOX.requestWindowFeature(1);
        }
        this.f24296ZsNJMlCixm = bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false);
        try {
            Activity activity = this.f24307hKqkFVOX;
            AdOverlayInfoParcel adOverlayInfoParcelM26901x30d4d93a = AdOverlayInfoParcel.m26901x30d4d93a(activity.getIntent());
            this.f24301EcrQTnpuWeUz = adOverlayInfoParcelM26901x30d4d93a;
            if (adOverlayInfoParcelM26901x30d4d93a == null) {
                throw new zzh("Could not get info for ad overlay.");
            }
            if (adOverlayInfoParcelM26901x30d4d93a.f24239x6428a58a) {
                if (Build.VERSION.SDK_INT >= 28) {
                    activity.setShowWhenLocked(true);
                } else {
                    activity.getWindow().addFlags(524288);
                }
            }
            if (this.f24301EcrQTnpuWeUz.f24237eUzyhK.f24336VOXoBRSAa > 7500000) {
                this.f24305Cixm = 4;
            }
            if (activity.getIntent() != null) {
                this.f24289zyhKq = activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
            com.google.android.gms.ads.internal.zzl zzlVar = adOverlayInfoParcel.f24245YbLdHgw;
            if (zzlVar != null) {
                boolean z = zzlVar.f24625hKqkFVOX;
                this.f24290EcrQTnpuWeU = z;
                if (z) {
                    if (adOverlayInfoParcel.f24243Cixm != 5 && zzlVar.f24624jtfZsNJMlC != -1) {
                        new zzl(this, null).mo27124EcrQTnpuWeUzy();
                    }
                }
            } else if (adOverlayInfoParcel.f24243Cixm == 5) {
                this.f24290EcrQTnpuWeU = true;
                if (adOverlayInfoParcel.f24243Cixm != 5) {
                    new zzl(this, null).mo27124EcrQTnpuWeUzy();
                }
            } else {
                this.f24290EcrQTnpuWeU = false;
            }
            if (bundle == null) {
                if (this.f24289zyhKq) {
                    zzdde zzddeVar = this.f24301EcrQTnpuWeUz.f24231zyhKq;
                    if (zzddeVar != null) {
                        zzddeVar.m33610zyhKqkFVOX();
                    }
                    zzr zzrVar2 = this.f24301EcrQTnpuWeUz.f24233VOXoBRSAa;
                    if (zzrVar2 != null) {
                        zzrVar2.mo26967jtfZsNJMlC();
                    }
                }
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.f24301EcrQTnpuWeUz;
                if (adOverlayInfoParcel2.f24243Cixm != 1) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = adOverlayInfoParcel2.f24244EcrQTnpuWeUz;
                    if (zzaVar != null) {
                        zzaVar.mo26339zyhKq();
                    }
                    zzdky zzdkyVar = this.f24301EcrQTnpuWeUz.f24241YbLdHgwGPDjtfZsN;
                    if (zzdkyVar != null) {
                        zzdkyVar.mo32737lCixm();
                    }
                }
            }
            AdOverlayInfoParcel adOverlayInfoParcel3 = this.f24301EcrQTnpuWeUz;
            if (adOverlayInfoParcel3 != null && (zzrVar = adOverlayInfoParcel3.f24233VOXoBRSAa) != null) {
                zzrVar.mo26965zyhKqkFV();
            }
            AdOverlayInfoParcel adOverlayInfoParcel4 = this.f24301EcrQTnpuWeUz;
            zzi zziVar = new zzi(activity, adOverlayInfoParcel4.f24240OXoBRSAa, adOverlayInfoParcel4.f24237eUzyhK.f24340hKqkFVOX, adOverlayInfoParcel4.f24242sNJMlCixm);
            this.f24300Cixm = zziVar;
            zziVar.setId(1000);
            com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27339lCixm(activity);
            AdOverlayInfoParcel adOverlayInfoParcel5 = this.f24301EcrQTnpuWeUz;
            int i = adOverlayInfoParcel5.f24243Cixm;
            if (i == 1) {
                m26932BRSAaYbL(false);
                return;
            }
            if (i == 2) {
                this.f24292RSAaY = new zzj(adOverlayInfoParcel5.f24234RSAaY);
                m26932BRSAaYbL(false);
            } else if (i == 3) {
                m26932BRSAaYbL(true);
            } else {
                if (i != 5) {
                    throw new zzh("Could not determine ad overlay type.");
                }
                m26932BRSAaYbL(false);
            }
        } catch (zzh e) {
            String message = e.getMessage();
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(message);
            this.f24305Cixm = 4;
            this.f24307hKqkFVOX.finish();
        }
    }

    /* JADX INFO: renamed from: ᇬa㑀êᾐãᎺæ㦳YⶖÐ㔓bᇭÓᾱLᤅdᴕHよìỽgႽwᝌáᰒGⳲP㤗DヴjቇÇᅗtငâ㤢Û㭠fᗷÁዶàတZ, reason: contains not printable characters */
    public final void m26934aYbLdHgwGPDjtfZ(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        Activity activity = this.f24307hKqkFVOX;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.f24294zyhKqkFVO = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.f24294zyhKqkFVO.addView(view, -1, -1);
        activity.setContentView(this.f24294zyhKqkFVO);
        this.f24287xb13f1487 = true;
        this.f24286lCixm = customViewCallback;
        this.f24306jtfZsNJMlC = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo26913RSAaYb() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel == null || (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) == null) {
            return;
        }
        zzrVar.mo26964YbLdHgwGPDjtfZ();
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo26914fZsNJMl() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) != null) {
            zzrVar.mo26963Cixm();
        }
        m26936EcrQTnpuWeUzy(this.f24307hKqkFVOX.getResources().getConfiguration());
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29565dHgwGPDjtfZsNJ)).booleanValue()) {
            return;
        }
        zzcku zzckuVar = this.f24291VOXoBRSAa;
        if (zzckuVar != null && !zzckuVar.mo32685OXoBRS()) {
            this.f24291VOXoBRSAa.onResume();
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The webview does not exist. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo26915lCixm() {
        zzr zzrVar;
        zzc();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) != null) {
            zzrVar.mo26962ZsNJMl();
        }
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29565dHgwGPDjtfZsNJ)).booleanValue() && this.f24291VOXoBRSAa != null && (!this.f24307hKqkFVOX.isFinishing() || this.f24292RSAaY == null)) {
            this.f24291VOXoBRSAa.onPause();
        }
        m26948gwGPDjtfZsNJMl();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m26935VOXoBRSAa() {
        this.f24300Cixm.removeView(this.f24303LdHgwGPDjtfZsNJM);
        m26943xf6a01a9e(true);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public final void m26936EcrQTnpuWeUzy(Configuration configuration) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        boolean z;
        boolean z2;
        com.google.android.gms.ads.internal.zzl zzlVar;
        boolean z3;
        int i;
        int i2;
        com.google.android.gms.ads.internal.zzl zzlVar2;
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f24301EcrQTnpuWeUz;
        boolean z4 = (adOverlayInfoParcel2 == null || (zzlVar2 = adOverlayInfoParcel2.f24245YbLdHgw) == null || !zzlVar2.f24622EcrQTnpuWeUz) ? false : true;
        Activity activity = this.f24307hKqkFVOX;
        boolean zMo27331RSAaYb = com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27331RSAaYb(activity, configuration);
        if (!this.f24290EcrQTnpuWeU || z4) {
            if (zMo27331RSAaYb) {
                if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29809fZsNJMlCixm)).booleanValue()) {
                    z = false;
                }
                z2 = z;
            }
            adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
            if (adOverlayInfoParcel == null && (zzlVar = adOverlayInfoParcel.f24245YbLdHgw) != null && zzlVar.f24620zyhKqkFVO) {
                z = true;
                z2 = z;
            } else {
                z = true;
                z2 = false;
            }
        } else if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29554GPDjtfZsNJ)).booleanValue()) {
            if (zMo27331RSAaYb) {
                if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29809fZsNJMlCixm)).booleanValue()) {
                    z = false;
                }
                z2 = z;
            }
            adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
            if (adOverlayInfoParcel == null) {
            }
            z = true;
            z2 = false;
        } else {
            z = false;
            z2 = z;
        }
        Window window = activity.getWindow();
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29500GPDjtfZsN)).booleanValue()) {
            View decorView = window.getDecorView();
            if (z) {
                i2 = z2 ? 5894 : 5380;
                z3 = true;
            } else {
                i2 = 256;
                z3 = false;
            }
            decorView.setSystemUiVisibility(i2);
        } else if (z) {
            window.addFlags(Segment.SHARE_MINIMUM);
            window.clearFlags(2048);
            if (z2) {
                window.getDecorView().setSystemUiVisibility(4098);
            }
            z3 = true;
        } else {
            window.addFlags(2048);
            window.clearFlags(Segment.SHARE_MINIMUM);
            z3 = false;
        }
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29703)).booleanValue() || (i = Build.VERSION.SDK_INT) > 34 || i < 28 || !z3) {
            return;
        }
        window.getAttributes().layoutInDisplayCutoutMode = 1;
        WindowCompat.m5179EcrQTnpuWeUzy(window, false);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m26937eUzyhK() {
        if (this.f24293XoBRSAaYbLdHgw) {
            this.f24293XoBRSAaYbLdHgw = false;
            m26940Cixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public final void mo26917SAaYbLdH(IObjectWrapper iObjectWrapper) {
        m26936EcrQTnpuWeUzy((Configuration) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
    }

    /* JADX INFO: renamed from: ᾬÚ㶳z㢅ûᵴy㽱Å㥀ÃⳘÄ㥕ïᴣÝ㹕hᾮôḷKℍÏ㭰Â㨔q㝅Íℹk㰬F㰕V㰿çᱭO㐌Õ㝚ØᵤXቯÞᛡöₕÒ㹖äṱoヨB㢍íኺüᆧÎ, reason: contains not printable characters */
    public final void m26938xd324ba0f(int i) {
        Activity activity = this.f24307hKqkFVOX;
        if (activity.getApplicationInfo().targetSdkVersion >= ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30021UzyhKqkFVOXo)).intValue()) {
            if (activity.getApplicationInfo().targetSdkVersion <= ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30306hKqkFVOX)).intValue()) {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30125UzyhKq)).intValue()) {
                    if (i2 <= ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30005Cixm)).intValue()) {
                        return;
                    }
                }
            }
        }
        try {
            activity.setRequestedOrientation(i);
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th, "AdOverlay.setRequestedOrientation");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo26918RSAaYbLdHgwGP() {
        this.f24287xb13f1487 = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public final void mo26919Cixm(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f24296ZsNJMlCixm);
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final void m26939RSAaY() {
        zzcku zzckuVar;
        zzr zzrVar;
        if (this.f24299sNJMlCixm) {
            return;
        }
        this.f24299sNJMlCixm = true;
        zzcku zzckuVar2 = this.f24291VOXoBRSAa;
        if (zzckuVar2 != null) {
            this.f24300Cixm.removeView(zzckuVar2.mo32711ixm());
            zzj zzjVar = this.f24292RSAaY;
            if (zzjVar != null) {
                this.f24291VOXoBRSAa.mo32674yhKqkFVOX(zzjVar.f24279RSAaYb);
                this.f24291VOXoBRSAa.mo32723VOXoBRSAa(false);
                if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29737KqkFVOXoB)).booleanValue() && this.f24291VOXoBRSAa.getParent() != null) {
                    ((ViewGroup) this.f24291VOXoBRSAa.getParent()).removeView(this.f24291VOXoBRSAa.mo32711ixm());
                }
                ViewGroup viewGroup = this.f24292RSAaY.f24280ixm;
                View viewMo32711ixm = this.f24291VOXoBRSAa.mo32711ixm();
                zzj zzjVar2 = this.f24292RSAaY;
                viewGroup.addView(viewMo32711ixm, zzjVar2.f24281zyhKqkFVOX, zzjVar2.f24278EcrQTnpuWeUzy);
                this.f24292RSAaY = null;
            } else {
                Activity activity = this.f24307hKqkFVOX;
                if (activity.getApplicationContext() != null) {
                    this.f24291VOXoBRSAa.mo32674yhKqkFVOX(activity.getApplicationContext());
                }
            }
            this.f24291VOXoBRSAa = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) != null) {
            zzrVar.mo26969XoB(this.f24305Cixm);
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel2 == null || (zzckuVar = adOverlayInfoParcel2.f24234RSAaY) == null) {
            return;
        }
        m26930WeUzyhKqkFVO(zzckuVar.mo32681xb13f1487(), this.f24301EcrQTnpuWeUz.f24234RSAaY.mo32711ixm());
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m26940Cixm() {
        this.f24291VOXoBRSAa.mo32701sNJMlCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo26920ixm() {
        this.f24305Cixm = 1;
    }

    /* JADX INFO: renamed from: ㅐÑᘕa㼋êᣎã㓶æᛉY㚈Ð㜍b㶷ÓሞLᢽdḬHየì㠼g㖈wἾáᘊGጮPⲖD㞙jᾄÇ㧶t㫅âⱠÛ㗑f㹩Áㄚà㹳ZユèᲝÙ㶀s㪨N㑭J, reason: contains not printable characters */
    public final void m26941xdf894851(boolean z, boolean z2) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        com.google.android.gms.ads.internal.zzl zzlVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        com.google.android.gms.ads.internal.zzl zzlVar2;
        boolean z3 = true;
        boolean z4 = ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30285oBRSAaYbLdHgw)).booleanValue() && (adOverlayInfoParcel2 = this.f24301EcrQTnpuWeUz) != null && (zzlVar2 = adOverlayInfoParcel2.f24245YbLdHgw) != null && zzlVar2.f24617lCixm;
        boolean z5 = ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29873EcrQTnpuWeU)).booleanValue() && (adOverlayInfoParcel = this.f24301EcrQTnpuWeUz) != null && (zzlVar = adOverlayInfoParcel.f24245YbLdHgw) != null && zzlVar.f24621ZsNJMlCixm;
        if (z && z2 && z4 && !z5) {
            new zzbyg(this.f24291VOXoBRSAa, "useCustomClose").m31991EcrQTnpuWeUzy("Custom close has been disabled for interstitial ads in this ad slot.");
        }
        zzu zzuVar = this.f24303LdHgwGPDjtfZsNJM;
        if (zzuVar != null) {
            if (!z5 && (!z2 || z4)) {
                z3 = false;
            }
            zzuVar.m26974zyhKqkFVOX(z3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo26921puWeUzyhK() {
        zzr zzrVar;
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29565dHgwGPDjtfZsNJ)).booleanValue()) {
            zzcku zzckuVar = this.f24291VOXoBRSAa;
            if (zzckuVar == null || zzckuVar.mo32685OXoBRS()) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The webview does not exist. Ignoring action.");
            } else {
                this.f24291VOXoBRSAa.onResume();
            }
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel == null || (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) == null) {
            return;
        }
        zzrVar.mo26961m();
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final void m26942XoBRSAaYbLdHgw() {
        synchronized (this.f24295eUzyhK) {
            try {
                this.f24288OXoBRS = true;
                Runnable runnable = this.f24302YbLdHgw;
                if (runnable != null) {
                    zzgam zzgamVar = com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs;
                    zzgamVar.removeCallbacks(runnable);
                    zzgamVar.post(this.f24302YbLdHgw);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í, reason: contains not printable characters */
    public final void m26943xf6a01a9e(boolean z) {
        if (this.f24301EcrQTnpuWeUz.f24239x6428a58a) {
            return;
        }
        int iIntValue = ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30267BRSAaYb)).intValue();
        boolean z2 = ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29731YbLdHgwGPDjtf)).booleanValue() || z;
        zzt zztVar = new zzt();
        zztVar.f24321RSAaYb = 50;
        zztVar.f24323zyhKqkFVOX = true != z2 ? 0 : iIntValue;
        zztVar.f24320EcrQTnpuWeUzy = true != z2 ? iIntValue : 0;
        zztVar.f24322ixm = iIntValue;
        this.f24303LdHgwGPDjtfZsNJM = new zzu(this.f24307hKqkFVOX, zztVar, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(true != z2 ? 9 : 11);
        m26941xdf894851(z, this.f24301EcrQTnpuWeUz.f24236zyhKqkFVO);
        this.f24300Cixm.addView(this.f24303LdHgwGPDjtfZsNJM, layoutParams);
        m26946wGPDjtfZ(this.f24303LdHgwGPDjtfZsNJM);
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo26922YbLdHgwGPDjtfZsN() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel == null || (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) == null) {
            return;
        }
        zzrVar.mo26968DjtfZsNJ();
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final void m26944QTnpuWeUzyhK(zzekt zzektVar) throws zzh {
        zzbyu zzbyuVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel == null || (zzbyuVar = adOverlayInfoParcel.f24249Cixm) == null) {
            throw new zzh("noioou");
        }
        zzbyuVar.mo32004fZsNJMlCix(ObjectWrapper.m28858xa7fb02d5(zzektVar));
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m26945ixm() {
        this.f24300Cixm.f24276EcrQTnpuWeUz = true;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzah
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo26927qkFVOXoBRSAaY() {
        this.f24305Cixm = 2;
        this.f24307hKqkFVOX.finish();
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo26923OXoBRSAaYbL() {
        zzr zzrVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24301EcrQTnpuWeUz;
        if (adOverlayInfoParcel != null && (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) != null) {
            zzrVar.mo26970ZsNJMlCi();
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29565dHgwGPDjtfZsNJ)).booleanValue() && this.f24291VOXoBRSAa != null && (!this.f24307hKqkFVOX.isFinishing() || this.f24292RSAaY == null)) {
            this.f24291VOXoBRSAa.onPause();
        }
        m26948gwGPDjtfZsNJMl();
    }

    /* JADX INFO: renamed from: 㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ, reason: contains not printable characters */
    public final void m26946wGPDjtfZ(View view) {
        zzeln zzelnVarMo32681xb13f1487;
        zzell zzellVarMo32693SAaYbLdH;
        zzcku zzckuVar = this.f24291VOXoBRSAa;
        if (zzckuVar == null) {
            return;
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30331xbcfa214d)).booleanValue() && (zzellVarMo32693SAaYbLdH = zzckuVar.mo32693SAaYbLdH()) != null) {
            zzellVarMo32693SAaYbLdH.m34919jtfZsNJMlC(view);
        } else if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30010EcrQTnpuWeUzyh)).booleanValue() && (zzelnVarMo32681xb13f1487 = zzckuVar.mo32681xb13f1487()) != null && zzelnVarMo32681xb13f1487.m34922EcrQTnpuWeUzy()) {
            com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34904EcrQTnpuWeUzy(zzelnVarMo32681xb13f1487.m34923zyhKqkFVOX(), view);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo26924oBRSAaY() {
        this.f24305Cixm = 1;
        if (this.f24291VOXoBRSAa == null) {
            return true;
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29604qkFVOX)).booleanValue() && this.f24291VOXoBRSAa.canGoBack()) {
            this.f24291VOXoBRSAa.goBack();
            return false;
        }
        boolean zMo32692kFVOXoBRSAaY = this.f24291VOXoBRSAa.mo32692kFVOXoBRSAaY();
        if (!zMo32692kFVOXoBRSAaY) {
            this.f24291VOXoBRSAa.mo31706XoBRSAaYbLdH("onbackblocked", Collections.EMPTY_MAP);
        }
        return zMo32692kFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㶳i㢅xᵴm㽱Ë㥀ëⳘ㥕ᴣ㹕ᾮḷℍ㭰㨔㝅ℹ㰬㰕㰿ᱭ㐌㝚ᵤቯᛡₕ㹖, reason: contains not printable characters */
    public final void m26947ixm(String str) {
        Toolbar toolbar = this.f24298YbLdHgwGPDjtfZsN;
        if (toolbar != null) {
            toolbar.setSubtitle(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ */
    public final void mo26925x6fab2f24(int i, String[] strArr, int[] iArr) {
        if (i == 12345) {
            Activity activity = this.f24307hKqkFVOX;
            zzeks zzeksVarM34894oBRSAaY = zzekt.m34894oBRSAaY();
            zzeksVarM34894oBRSAaY.mo34859zyhKqkFVOX(activity);
            zzeksVarM34894oBRSAaY.mo34856EcrQTnpuWeUzy(this.f24301EcrQTnpuWeUz.f24243Cixm == 5 ? this : null);
            try {
                this.f24301EcrQTnpuWeUz.f24249Cixm.mo32005zyhKqkFVO(strArr, iArr, ObjectWrapper.m28858xa7fb02d5(zzeksVarM34894oBRSAaY.mo34860oBRSAaY()));
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final void m26948gwGPDjtfZsNJMl() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        zzr zzrVar;
        if (!this.f24307hKqkFVOX.isFinishing() || this.f24304VOXoBRSAaYb) {
            return;
        }
        this.f24304VOXoBRSAaYb = true;
        zzcku zzckuVar = this.f24291VOXoBRSAa;
        if (zzckuVar != null) {
            zzckuVar.mo32677sNJMl(this.f24305Cixm - 1);
            synchronized (this.f24295eUzyhK) {
                try {
                    if (!this.f24288OXoBRS && this.f24291VOXoBRSAa.mo32713AaYbLdHgwGPDjtfZ()) {
                        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30009ixm)).booleanValue() && !this.f24299sNJMlCixm && (adOverlayInfoParcel = this.f24301EcrQTnpuWeUz) != null && (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) != null) {
                            zzrVar.mo26966DjtfZs();
                        }
                        Runnable runnable = new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzf
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f24274hKqkFVOX.m26939RSAaY();
                            }
                        };
                        this.f24302YbLdHgw = runnable;
                        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.postDelayed(runnable, ((Long) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30293hKqkFVOXo)).longValue());
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m26939RSAaY();
    }
}
