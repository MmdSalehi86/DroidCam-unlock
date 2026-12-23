package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdyq implements zzdht, com.google.android.gms.ads.internal.client.zza, zzddl, zzdcv, zzdfm {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzdzl f36689VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzfkq f36690RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final String f36692zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Boolean f36693ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzflr f36695EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzfkf f36696LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzekg f36697jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f36698hKqkFVOX;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public long f36687lCixm = -1;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final AtomicBoolean f36694Cixm = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final AtomicBoolean f36691XoBRSAaYbLdHgw = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final boolean f36688EcrQTnpuWeU = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29516oBRSAaYbLdHgw)).booleanValue();

    public zzdyq(Context context, zzflr zzflrVar, zzdzl zzdzlVar, zzfkq zzfkqVar, zzfkf zzfkfVar, zzekg zzekgVar, String str) {
        this.f36698hKqkFVOX = context;
        this.f36695EcrQTnpuWeUz = zzflrVar;
        this.f36689VOXoBRSAa = zzdzlVar;
        this.f36690RSAaY = zzfkqVar;
        this.f36696LdHgwGPDjtfZsNJM = zzfkfVar;
        this.f36697jtfZsNJMlC = zzekgVar;
        this.f36692zyhKqkFVO = str;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    private final boolean m34382zyhKqkFVOX() {
        String strM27291Cixm;
        if (this.f36693ZsNJMlCixm == null) {
            synchronized (this) {
                if (this.f36693ZsNJMlCixm == null) {
                    String str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29721x28790d1);
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    try {
                        strM27291Cixm = com.google.android.gms.ads.internal.util.zzs.m27291Cixm(this.f36698hKqkFVOX);
                    } catch (RemoteException unused) {
                        strM27291Cixm = null;
                    }
                    boolean zMatches = false;
                    if (str != null && strM27291Cixm != null) {
                        try {
                            zMatches = Pattern.matches(str, strM27291Cixm);
                        } catch (RuntimeException e) {
                            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "CsiActionsListener.isPatternMatched");
                        }
                    }
                    this.f36693ZsNJMlCixm = Boolean.valueOf(zMatches);
                }
            }
        }
        return this.f36693ZsNJMlCixm.booleanValue();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdzk m34383EcrQTnpuWeUzy(String str) {
        zzfkq zzfkqVar = this.f36690RSAaY;
        zzfkp zzfkpVar = zzfkqVar.f39408EcrQTnpuWeUzy;
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f36689VOXoBRSAa.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34432zyhKqkFVOX(zzfkpVar.f39404EcrQTnpuWeUzy);
        zzfkf zzfkfVar = this.f36696LdHgwGPDjtfZsNJM;
        zzdzkVarM34439zyhKqkFVOX.m34426EcrQTnpuWeUzy(zzfkfVar);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", str);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("ad_format", this.f36692zyhKqkFVO.toUpperCase(Locale.ROOT));
        List list = zzfkfVar.f39333ixm;
        if (!list.isEmpty()) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("ancn", (String) list.get(0));
        }
        if (zzfkfVar.m35605EcrQTnpuWeUzy()) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("device_connectivity", true != com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32285xm(this.f36698hKqkFVOX) ? "offline" : CustomTabsCallback.ONLINE_EXTRAS_KEY);
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX()));
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("offline_ad", "1");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30205wGPDjtfZ)).booleanValue()) {
            boolean zM27731zyhKqkFVOX = com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27731zyhKqkFVOX(zzfkqVar);
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("scar", String.valueOf(zM27731zyhKqkFVOX));
            if (zM27731zyhKqkFVOX) {
                com.google.android.gms.ads.internal.client.zzm zzmVar = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX.f39441RSAaYb;
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("ragent", zzmVar.f24149OXoBRS);
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("rtype", com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27727EcrQTnpuWeUzy(com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27729ixm(zzmVar)));
            }
        }
        return zzdzkVarM34439zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzdht
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final void mo33384lCixm() {
        if (m34382zyhKqkFVOX()) {
            m34383EcrQTnpuWeUzy("adapter_shown").m34427RSAaYb();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34384RSAaYb(zzdzk zzdzkVar) {
        if (!this.f36696LdHgwGPDjtfZsNJM.m35605EcrQTnpuWeUzy()) {
            zzdzkVar.m34427RSAaYb();
            return;
        }
        this.f36697jtfZsNJMlC.m34870lCixm(new zzeki(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX(), this.f36690RSAaY.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy.f39375EcrQTnpuWeUzy, zzdzkVar.m34434qkFVOXoBRSAaY(), 2));
    }

    @Override // com.google.android.gms.internal.ads.zzdfm
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo33225fZsNJMl() {
        if (m34382zyhKqkFVOX()) {
            this.f36691XoBRSAaYbLdHgw.set(true);
            this.f36687lCixm = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
            zzdzk zzdzkVarM34383EcrQTnpuWeUzy = m34383EcrQTnpuWeUzy("presentation");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30011)).booleanValue() && m34385oBRSAaY()) {
                AtomicBoolean atomicBoolean = this.f36694Cixm;
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                atomicBoolean.set(!com.google.android.gms.ads.internal.util.zzs.m27272fZsNJMl(this.f36698hKqkFVOX));
                zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("foreground", true != atomicBoolean.get() ? "0" : "1");
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30100)).booleanValue() && m34385oBRSAaY()) {
                zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("fg_al", true != com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30988jtfZsNJMlC() ? "0" : "1");
            }
            zzdzkVarM34383EcrQTnpuWeUzy.m34427RSAaYb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public final void mo33602XoBRSAaYbLdH(com.google.android.gms.ads.internal.client.zze zzeVar) {
        com.google.android.gms.ads.internal.client.zze zzeVar2;
        if (this.f36688EcrQTnpuWeU) {
            zzdzk zzdzkVarM34383EcrQTnpuWeUzy = m34383EcrQTnpuWeUzy("ifts");
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("reason", "adapter");
            int i = zzeVar.f24039hKqkFVOX;
            String str = zzeVar.f24037EcrQTnpuWeUz;
            if (zzeVar.f24035VOXoBRSAa.equals("com.google.android.gms.ads") && (zzeVar2 = zzeVar.f24036RSAaY) != null && !zzeVar2.f24035VOXoBRSAa.equals("com.google.android.gms.ads")) {
                com.google.android.gms.ads.internal.client.zze zzeVar3 = zzeVar.f24036RSAaY;
                i = zzeVar3.f24039hKqkFVOX;
                str = zzeVar3.f24037EcrQTnpuWeUz;
            }
            if (i >= 0) {
                zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("arec", String.valueOf(i));
            }
            String strM35748zyhKqkFVOX = this.f36695EcrQTnpuWeUz.m35748zyhKqkFVOX(str);
            if (strM35748zyhKqkFVOX != null) {
                zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("areec", strM35748zyhKqkFVOX);
            }
            zzdzkVarM34383EcrQTnpuWeUzy.m34427RSAaYb();
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public final void mo26339zyhKq() {
        if (this.f36696LdHgwGPDjtfZsNJM.m35605EcrQTnpuWeUzy()) {
            m34384RSAaYb(m34383EcrQTnpuWeUzy("click"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo33604ixm() {
        if (this.f36688EcrQTnpuWeU) {
            zzdzk zzdzkVarM34383EcrQTnpuWeUzy = m34383EcrQTnpuWeUzy("ifts");
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("reason", "blocked");
            zzdzkVarM34383EcrQTnpuWeUzy.m34427RSAaYb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddl
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo33236OXoBRSAaYbL() {
        if (m34382zyhKqkFVOX() || this.f36696LdHgwGPDjtfZsNJM.m35605EcrQTnpuWeUzy()) {
            zzdzk zzdzkVarM34383EcrQTnpuWeUzy = m34383EcrQTnpuWeUzy("impression");
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("imp_type", String.valueOf(this.f36696LdHgwGPDjtfZsNJM.f39360oBRSAaY));
            if (this.f36687lCixm > 0) {
                zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("p_imp_l", String.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - this.f36687lCixm));
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30011)).booleanValue() && m34385oBRSAaY()) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("foreground", true != com.google.android.gms.ads.internal.util.zzs.m27272fZsNJMl(this.f36698hKqkFVOX) ? "1" : "0");
                zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("fg_show", true == this.f36694Cixm.get() ? "1" : "0");
            }
            m34384RSAaYb(zzdzkVarM34383EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m34385oBRSAaY() {
        int i = this.f36696LdHgwGPDjtfZsNJM.f39284EcrQTnpuWeUzy;
        return i == 2 || i == 5 || i == 6 || i == 7;
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo33603ixm(zzdnn zzdnnVar) {
        if (this.f36688EcrQTnpuWeU) {
            zzdzk zzdzkVarM34383EcrQTnpuWeUzy = m34383EcrQTnpuWeUzy(wOsbJFEvz.bBI);
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("reason", "exception");
            if (!TextUtils.isEmpty(zzdnnVar.getMessage())) {
                zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("msg", zzdnnVar.getMessage());
            }
            zzdzkVarM34383EcrQTnpuWeUzy.m34427RSAaYb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdht
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final void mo33385hKqkFVOX() {
        String str;
        String str2;
        if (!m34382zyhKqkFVOX()) {
            return;
        }
        zzdzk zzdzkVarM34383EcrQTnpuWeUzy = m34383EcrQTnpuWeUzy("adapter_impression");
        zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("imp_type", String.valueOf(this.f36696LdHgwGPDjtfZsNJM.f39360oBRSAaY));
        String str3 = "0";
        if (this.f36691XoBRSAaYbLdHgw.get()) {
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("po", "1");
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm(bSkeQy.mLGs, String.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - this.f36687lCixm));
        } else {
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("po", "0");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30011)).booleanValue() && m34385oBRSAaY()) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            if (true == com.google.android.gms.ads.internal.util.zzs.m27272fZsNJMl(this.f36698hKqkFVOX)) {
                str = "0";
            } else {
                str = "1";
            }
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("foreground", str);
            if (true != this.f36694Cixm.get()) {
                str2 = "0";
            } else {
                str2 = "1";
            }
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("fg_show", str2);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30100)).booleanValue() && m34385oBRSAaY()) {
            if (true == com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30988jtfZsNJMlC()) {
                str3 = "1";
            }
            zzdzkVarM34383EcrQTnpuWeUzy.m34430ixm("fg_al", str3);
        }
        zzdzkVarM34383EcrQTnpuWeUzy.m34427RSAaYb();
    }
}
