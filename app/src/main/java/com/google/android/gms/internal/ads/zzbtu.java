package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.dev47apps.obsdroidcam.AbstractC1288uG;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import com.inmobi.ads.core.JI.hMPwF;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbtu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f30905EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VersionInfoParcel f30906RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f30908ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public zzbtt f30909puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzbc f30911jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzbc f30912qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfqj f30913oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f30910zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f30907lCixm = 1;

    public zzbtu(Context context, VersionInfoParcel versionInfoParcel, String str, com.google.android.gms.ads.internal.util.zzbc zzbcVar, com.google.android.gms.ads.internal.util.zzbc zzbcVar2, zzfqj zzfqjVar) {
        this.f30908ixm = str;
        this.f30905EcrQTnpuWeUzy = context.getApplicationContext();
        this.f30906RSAaYb = versionInfoParcel;
        this.f30913oBRSAaY = zzfqjVar;
        this.f30911jtfZsNJMlC = zzbcVar;
        this.f30912qkFVOXoBRSAaY = zzbcVar2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbto m31736EcrQTnpuWeUzy(zzbap zzbapVar) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("getEngine: Trying to acquire lock");
        Object obj = this.f30910zyhKqkFVOX;
        synchronized (obj) {
            try {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("getEngine: Lock acquired");
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("refreshIfDestroyed: Trying to acquire lock");
                synchronized (obj) {
                    try {
                        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("refreshIfDestroyed: Lock acquired");
                        zzbtt zzbttVar = this.f30909puWeUzyhK;
                        if (zzbttVar != null && this.f30907lCixm == 0) {
                            zzbttVar.m32330zyhKqkFVOX(new zzcga() { // from class: com.google.android.gms.internal.ads.zzbtg
                                @Override // com.google.android.gms.internal.ads.zzcga
                                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                                public final /* synthetic */ void mo31728RSAaYb(Object obj2) {
                                    this.f30877zyhKqkFVOX.m31747oBRSAaY((zzbsp) obj2);
                                }
                            }, new zzcfy() { // from class: com.google.android.gms.internal.ads.zzbth
                                @Override // com.google.android.gms.internal.ads.zzcfy
                                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                                public final /* synthetic */ void mo31729zyhKqkFVOX() {
                                }
                            });
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("refreshIfDestroyed: Lock released");
        zzbtt zzbttVar2 = this.f30909puWeUzyhK;
        if (zzbttVar2 != null && zzbttVar2.m32332oBRSAaY() != -1) {
            int i = this.f30907lCixm;
            if (i == 0) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("getEngine (NO_UPDATE): Lock released");
                return this.f30909puWeUzyhK.m31735qkFVOXoBRSAaY();
            }
            if (i != 1) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("getEngine (UPDATING): Lock released");
                return this.f30909puWeUzyhK.m31735qkFVOXoBRSAaY();
            }
            this.f30907lCixm = 2;
            m31743zyhKqkFVOX(null);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("getEngine (PENDING_UPDATE): Lock released");
            return this.f30909puWeUzyhK.m31735qkFVOXoBRSAaY();
        }
        this.f30907lCixm = 2;
        this.f30909puWeUzyhK = m31743zyhKqkFVOX(null);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("getEngine (NULL or REJECTED): Lock released");
        return this.f30909puWeUzyhK.m31735qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ void m31737DjtfZs(int i) {
        this.f30907lCixm = i;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ void m31739fZsNJMl(zzbtt zzbttVar) {
        this.f30909puWeUzyhK = zzbttVar;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ zzbtt m31740lCixm() {
        return this.f30909puWeUzyhK;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m31741ixm() {
        zzbtt zzbttVar = this.f30909puWeUzyhK;
        if (zzbttVar != null) {
            zzbttVar.m31733lCixm();
            this.f30909puWeUzyhK = null;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ zzfqj m31742puWeUzyhK() {
        return this.f30913oBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbtt m31743zyhKqkFVOX(zzbap zzbapVar) {
        zzfpw zzfpwVarM21584zyhKqkFVOX = AbstractC1288uG.m21584zyhKqkFVOX(this.f30905EcrQTnpuWeUzy, 6);
        zzfpwVarM21584zyhKqkFVOX.mo35929zyhKqkFVOX();
        final zzbtt zzbttVar = new zzbtt(this.f30912qkFVOXoBRSAaY);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > Before UI_THREAD_EXECUTOR");
        final zzbap zzbapVar2 = null;
        zzcfr.f31542jtfZsNJMlC.execute(new Runnable(zzbapVar2, zzbttVar) { // from class: com.google.android.gms.internal.ads.zzbtk

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final /* synthetic */ zzbtt f30889EcrQTnpuWeUz;

            {
                this.f30889EcrQTnpuWeUz = zzbttVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f30890hKqkFVOX.m31738RSAaYb(null, this.f30889EcrQTnpuWeUz);
            }
        });
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadNewJavascriptEngine: Promise created");
        zzbttVar.m32330zyhKqkFVOX(new zzbtd(this, zzbttVar, zzfpwVarM21584zyhKqkFVOX), new zzbte(this, zzbttVar, zzfpwVarM21584zyhKqkFVOX));
        return zzbttVar;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ int m31744YbLdHgwGPDjtfZsN() {
        return this.f30907lCixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m31745jtfZsNJMlC(zzbtt zzbttVar, final zzbsp zzbspVar, ArrayList arrayList, long j) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Trying to acquire lock");
        synchronized (this.f30910zyhKqkFVOX) {
            try {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock acquired");
                if (zzbttVar.m32332oBRSAaY() != -1 && zzbttVar.m32332oBRSAaY() != 1) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30122rQTnpuWeU)).booleanValue()) {
                        zzbttVar.m32328RSAaYb(new TimeoutException("Unable to receive /jsLoaded GMSG."), "SdkJavascriptFactory.loadJavascriptEngine.setLoadedListener");
                    } else {
                        zzbttVar.m32329ixm();
                    }
                    zzhcg zzhcgVar = zzcfr.f31542jtfZsNJMlC;
                    Objects.requireNonNull(zzbspVar);
                    zzhcgVar.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbtf
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzbspVar.mo31715puWeUzyhK();
                        }
                    });
                    String strValueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29583RSAaYb));
                    int iM32332oBRSAaY = zzbttVar.m32332oBRSAaY();
                    int i = this.f30907lCixm;
                    String strValueOf2 = String.valueOf(arrayList.get(0));
                    long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - j;
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 94 + String.valueOf(iM32332oBRSAaY).length() + 39 + String.valueOf(i).length() + 57 + strValueOf2.length() + 42 + String.valueOf(jMo28736zyhKqkFVOX).length() + 15);
                    sb.append("Could not receive /jsLoaded in ");
                    sb.append(strValueOf);
                    sb.append(" ms. JS engine session reference status(onEngLoadedTimeout) is ");
                    sb.append(iM32332oBRSAaY);
                    sb.append(". Update status(onEngLoadedTimeout) is ");
                    sb.append(i);
                    sb.append(". LoadNewJavascriptEngine(onEngLoadedTimeout) latency is ");
                    sb.append(strValueOf2);
                    sb.append(" ms. Total latency(onEngLoadedTimeout) is ");
                    sb.append(jMo28736zyhKqkFVOX);
                    sb.append(" ms. Rejecting.");
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released");
                    return;
                }
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released, the promise is already settled");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ Object m31746qkFVOXoBRSAaY() {
        return this.f30910zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m31747oBRSAaY(zzbsp zzbspVar) {
        if (zzbspVar.mo31712fZsNJMl()) {
            this.f30907lCixm = 1;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m31738RSAaYb(zzbap zzbapVar, final zzbtt zzbttVar) {
        final long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
        final ArrayList arrayList = new ArrayList();
        try {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > Before createJavascriptEngine");
            final zzbsx zzbsxVar = new zzbsx(this.f30905EcrQTnpuWeUzy, this.f30906RSAaYb, null, null);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > After createJavascriptEngine");
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > Before setting new engine loaded listener");
            zzbsxVar.mo31716(new zzbso() { // from class: com.google.android.gms.internal.ads.zzbti
                @Override // com.google.android.gms.internal.ads.zzbso
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ void mo31710zyhKqkFVOX() {
                    long jMo28736zyhKqkFVOX2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
                    final long j = jMo28736zyhKqkFVOX;
                    final ArrayList arrayList2 = arrayList;
                    arrayList2.add(Long.valueOf(jMo28736zyhKqkFVOX2 - j));
                    String strValueOf = String.valueOf(arrayList2.get(0));
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 52);
                    sb.append(OinyKsWeRKQE.OmKMRdhLw);
                    sb.append(strValueOf);
                    sb.append(" ms.");
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
                    zzgam zzgamVar = com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs;
                    final zzbtu zzbtuVar = this.f30882zyhKqkFVOX;
                    final zzbtt zzbttVar2 = zzbttVar;
                    final zzbsp zzbspVar = zzbsxVar;
                    zzgamVar.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbtj
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzbtuVar.m31745jtfZsNJMlC(zzbttVar2, zzbspVar, arrayList2, j);
                        }
                    }, ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29583RSAaYb)).intValue());
                }
            });
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > Before registering GmsgHandler for /jsLoaded");
            zzbsxVar.mo31722EcrQTnpuWeU("/jsLoaded", new zzbsz(this, jMo28736zyhKqkFVOX, zzbttVar, zzbsxVar));
            com.google.android.gms.ads.internal.util.zzbv zzbvVar = new com.google.android.gms.ads.internal.util.zzbv();
            zzbta zzbtaVar = new zzbta(this, null, zzbsxVar, zzbvVar);
            zzbvVar.m27178EcrQTnpuWeUzy(zzbtaVar);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > Before registering GmsgHandler for /requestReload");
            if (!((Boolean) zzbkq.f30554RSAaYb.m31482oBRSAaY()).booleanValue() || TextUtils.equals(this.f30905EcrQTnpuWeUzy.getPackageName(), "com.google.android.gms")) {
                zzbsxVar.mo31722EcrQTnpuWeU("/requestReload", zzbtaVar);
            }
            String str = this.f30908ixm;
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > javascriptPath: ".concat(String.valueOf(str)));
            if (str.endsWith(".js")) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > Before newEngine.loadJavascript");
                zzbsxVar.mo31714ixm(str);
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > After newEngine.loadJavascript");
            } else if (str.startsWith("<html>")) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(hMPwF.uXZ);
                zzbsxVar.mo31717Cixm(str);
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > After newEngine.loadHtml");
            } else {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(UnvuQm.jRjKC);
                zzbsxVar.mo31711x30d4d93a(str);
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > After newEngine.loadHtmlWrapper");
            }
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascriptEngine > Before calling ADMOB_UI_HANDLER.postDelayed");
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.postDelayed(new zzbtc(this, zzbttVar, zzbsxVar, arrayList, jMo28736zyhKqkFVOX), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30235oBRSAaY)).intValue());
        } catch (Throwable th) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error creating webview.", th);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30122rQTnpuWeU)).booleanValue()) {
                zzbttVar.m32328RSAaYb(th, "SdkJavascriptFactory.loadJavascriptEngine.createJavascriptEngine");
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29870xaec28abe)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th, "SdkJavascriptFactory.loadJavascriptEngine");
                zzbttVar.m32329ixm();
            } else {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "SdkJavascriptFactory.loadJavascriptEngine");
                zzbttVar.m32329ixm();
            }
        }
    }
}
