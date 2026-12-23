package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfqj implements Runnable {

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static Boolean f39758OXoBRSAa;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzcng f39760lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final zzcbl f39761EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final List f39764zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final VersionInfoParcel f39766EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f39767LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzdwz f39768jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f39769hKqkFVOX;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final Object f39759Cixm = new Object();

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final Object f39756XoBRSAaYbLdHgw = new Object();

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final Object f39757eUzyhK = new Object();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzfqn f39762VOXoBRSAa = zzfqq.m36062zyhK();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public String f39763RSAaY = "";

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f39765ZsNJMlCixm = false;

    public zzfqj(Context context, VersionInfoParcel versionInfoParcel, zzdwz zzdwzVar, zzein zzeinVar, zzcbl zzcblVar, zzcng zzcngVar) {
        this.f39769hKqkFVOX = context;
        this.f39766EcrQTnpuWeUz = versionInfoParcel;
        this.f39768jtfZsNJMlC = zzdwzVar;
        this.f39761EcrQTnpuWeU = zzcblVar;
        this.f39760lCixm = zzcngVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30103x8176bb66)).booleanValue()) {
            this.f39764zyhKqkFVO = com.google.android.gms.ads.internal.util.zzs.m27288x6428a58a();
        } else {
            this.f39764zyhKqkFVO = zzgwm.m37552EcrQTnpuWeU();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m35999zyhKqkFVOX() {
        boolean zBooleanValue;
        synchronized (f39759Cixm) {
            try {
                if (f39758OXoBRSAa == null) {
                    if (((Boolean) zzbkj.f30500EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue()) {
                        f39758OXoBRSAa = Boolean.valueOf(Math.random() < ((Double) zzbkj.f30503zyhKqkFVOX.m31482oBRSAaY()).doubleValue());
                    } else {
                        f39758OXoBRSAa = Boolean.FALSE;
                    }
                }
                zBooleanValue = f39758OXoBRSAa.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrM39282fZsNJMl;
        if (m35999zyhKqkFVOX()) {
            Object obj = f39756XoBRSAaYbLdHgw;
            synchronized (obj) {
                try {
                    if (this.f39762VOXoBRSAa.m36056Cixm() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            zzfqn zzfqnVar = this.f39762VOXoBRSAa;
                            bArrM39282fZsNJMl = ((zzfqq) zzfqnVar.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl();
                            zzfqnVar.m36055eUzyhK();
                        }
                        new zzeim(this.f39769hKqkFVOX, this.f39766EcrQTnpuWeUz.f24340hKqkFVOX, this.f39761EcrQTnpuWeU, Binder.getCallingUid(), null).mo33448RSAaYb(new zzeik((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30176lCixm), 60000, new HashMap(), bArrM39282fZsNJMl, "application/x-protobuf", false));
                    } catch (Exception e) {
                        if ((e instanceof zzeed) && ((zzeed) e).m34679zyhKqkFVOX() == 3) {
                            return;
                        }
                        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(e, "CuiMonitor.sendCuiPing");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36000EcrQTnpuWeUzy(final zzfpz zzfpzVar) {
        zzcfr.f31541zyhKqkFVOX.mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfqi
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f39755hKqkFVOX.m36001ixm(zzfpzVar);
            }
        });
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m36001ixm(zzfpz zzfpzVar) {
        synchronized (f39757eUzyhK) {
            try {
                if (!this.f39765ZsNJMlCixm) {
                    this.f39765ZsNJMlCixm = true;
                    if (m35999zyhKqkFVOX()) {
                        try {
                            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                            this.f39763RSAaY = com.google.android.gms.ads.internal.util.zzs.m27291Cixm(this.f39769hKqkFVOX);
                        } catch (RemoteException | RuntimeException e) {
                            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "CuiMonitor.gettingAppIdFromManifest");
                        }
                        this.f39767LdHgwGPDjtfZsNJM = GoogleApiAvailabilityLight.m27849puWeUzyhK().m27850EcrQTnpuWeUzy(this.f39769hKqkFVOX);
                        int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29547aYbLdHgwGPDjtfZ)).intValue();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30207x9e55f729)).booleanValue()) {
                            long j = iIntValue;
                            zzcfr.f31538RSAaYb.scheduleWithFixedDelay(this, j, j, TimeUnit.MILLISECONDS);
                        } else {
                            long j2 = iIntValue;
                            zzcfr.f31538RSAaYb.scheduleAtFixedRate(this, j2, j2, TimeUnit.MILLISECONDS);
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29611ZsNJMlCixm)).booleanValue()) {
                            this.f39760lCixm.m32861zyhKqkFVOX();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m35999zyhKqkFVOX() && zzfpzVar != null) {
            synchronized (f39756XoBRSAaYbLdHgw) {
                try {
                    zzfqn zzfqnVar = this.f39762VOXoBRSAa;
                    if (zzfqnVar.m36056Cixm() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29883oBRSAaYbLdHg)).intValue()) {
                        return;
                    }
                    zzfqk zzfqkVarM36027Cixm = zzfqm.m36027Cixm();
                    zzfqkVarM36027Cixm.m36012SAaYbLdH(zzfpzVar.m35967qkFVOXoB());
                    zzfqkVarM36027Cixm.m36017Cixm(zzfpzVar.m35961EcrQTnpuWeUzy());
                    zzfqkVarM36027Cixm.m36010XoBRSAaYbLdHgw(zzfpzVar.m35970zyhKqkFVOX());
                    zzfqkVarM36027Cixm.m36020zyhK(3);
                    zzfqkVarM36027Cixm.m36019YbLdHgw(this.f39766EcrQTnpuWeUz.f24340hKqkFVOX);
                    zzfqkVarM36027Cixm.m36007OXoBRS(this.f39763RSAaY);
                    zzfqkVarM36027Cixm.m36005xb13f1487(Build.VERSION.RELEASE);
                    zzfqkVarM36027Cixm.m36023VOXoBRSAaYb(Build.VERSION.SDK_INT);
                    zzfqkVarM36027Cixm.m36006Cixm(zzfpzVar.m35966RSAaYbLdHgwGP());
                    zzfqkVarM36027Cixm.m36008zyhKq(zzfpzVar.m35968ixm());
                    zzfqkVarM36027Cixm.m36014YbLdHgwGPDjtfZsN(this.f39767LdHgwGPDjtfZsNJM);
                    zzfqkVarM36027Cixm.m36003RSAaYbLdHg(zzfpzVar.m35972zyhKq());
                    zzfqkVarM36027Cixm.m36024Cixm(zzfpzVar.m35963RSAaYb());
                    zzfqkVarM36027Cixm.m36013x6428a58a(zzfpzVar.m35975oBRSAaY());
                    zzfqkVarM36027Cixm.m36022ixm(zzfpzVar.m35973jtfZsNJMlC());
                    zzfqkVarM36027Cixm.m36025Cixm(this.f39768jtfZsNJMlC.m34333RSAaYb(zzfpzVar.m35973jtfZsNJMlC()));
                    zzfqkVarM36027Cixm.m36009LdHgwGPDjtfZ(zzfpzVar.m35974qkFVOXoBRSAaY());
                    zzfqkVarM36027Cixm.m36004(zzfpzVar.m35969puWeUzyhK());
                    zzfqkVarM36027Cixm.m36002vIEcrQTnpuWeU(zzfpzVar.m35971YbLdHgwGPDjtfZsN());
                    zzfqkVarM36027Cixm.m36026tfZsNJMlCixm(zzfpzVar.m35965lCixm());
                    zzfqkVarM36027Cixm.m36018YbLdHgwG(zzfpzVar.m35964fZsNJMl());
                    zzfqkVarM36027Cixm.m36011eUzyhK(zzfpzVar.m35962DjtfZs());
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30103x8176bb66)).booleanValue()) {
                        zzfqkVarM36027Cixm.m36016sNJMlCixm(this.f39764zyhKqkFVO);
                    }
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29611ZsNJMlCixm)).booleanValue()) {
                        zzcng zzcngVar = this.f39760lCixm;
                        zziht zzihtVarM32859RSAaYb = zzcngVar.m32859RSAaYb();
                        String strM32860ixm = zzcngVar.m32860ixm();
                        if (zzihtVarM32859RSAaYb != null) {
                            zzfqkVarM36027Cixm.m36015Cixm(zzihtVarM32859RSAaYb);
                        }
                        if (strM32860ixm != null) {
                            zzfqkVarM36027Cixm.m36021MlCixm(strM32860ixm);
                        }
                    }
                    zzfqo zzfqoVarM36059SAaYbLdH = zzfqp.m36059SAaYbLdH();
                    zzfqoVarM36059SAaYbLdH.m36057Cixm(zzfqkVarM36027Cixm);
                    zzfqnVar.m36054XoBRSAaYbLdHgw(zzfqoVarM36059SAaYbLdH);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
