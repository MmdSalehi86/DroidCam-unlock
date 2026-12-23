package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbff;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbko;
import com.google.android.gms.internal.ads.zzbuy;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class zzek {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzq f24074EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String f24075DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VideoController f24076RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public zzbu f24077fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public OnPaidEventListener f24078EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public AppEventListener f24079lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f24080RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final ViewGroup f24081qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AtomicBoolean f24082ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AdSize[] f24083puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbuy f24084zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public VideoOptions f24085YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f24086zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zza f24087jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AdListener f24088qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final AtomicLong f24089zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzaz f24090oBRSAaY;

    public zzek(ViewGroup viewGroup, int i) {
        this(viewGroup, null, false, zzq.f24189zyhKqkFVOX, null, i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzr m26784jtfZsNJMlC(Context context, AdSize[] adSizeArr, int i) {
        for (AdSize adSize : adSizeArr) {
            if (adSize.equals(AdSize.f23870OXoBRSAaYbL)) {
                return new zzr("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false, false);
            }
        }
        zzr zzrVar = new zzr(context, adSizeArr);
        zzrVar.f24192EcrQTnpuWeU = m26785qkFVOXoBRSAaY(i);
        return zzrVar;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m26785qkFVOXoBRSAaY(int i) {
        return i == 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final VideoOptions m26786EcrQTnpuWeUzy() {
        return this.f24085YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String m26787DjtfZs() {
        zzbu zzbuVar;
        if (this.f24075DjtfZs == null && (zzbuVar = this.f24077fZsNJMl) != null) {
            try {
                this.f24075DjtfZs = zzbuVar.mo26618DjtfZsNJMl();
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
            }
        }
        return this.f24075DjtfZs;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m26788RSAaYb(IObjectWrapper iObjectWrapper) {
        this.f24081qkFVOXoB.addView((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final AdSize m26789fZsNJMl() {
        zzr zzrVarMo26623zyhKq;
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null && (zzrVarMo26623zyhKq = zzbuVar.mo26623zyhKq()) != null) {
                return com.google.android.gms.ads.zzc.m27779zyhKqkFVOX(zzrVarMo26623zyhKq.f24203LdHgwGPDjtfZsNJM, zzrVarMo26623zyhKq.f24201EcrQTnpuWeUz, zzrVarMo26623zyhKq.f24205hKqkFVOX);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        AdSize[] adSizeArr = this.f24083puWeUzyhK;
        if (adSizeArr != null) {
            return adSizeArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m26790EcrQTnpuWeU() {
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26626oBRSAaY();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AdListener m26791lCixm() {
        return this.f24088qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m26792VOXoBRSAa(long j) {
        this.f24089zyhKqkFVOX.set(j);
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26617Cixm(j);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final OnPaidEventListener m26793RSAaY() {
        return this.f24078EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m26794lCixm(String str) {
        if (this.f24075DjtfZs != null) {
            throw new IllegalStateException("The ad unit ID can only be set once on AdView.");
        }
        this.f24075DjtfZs = str;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m26795sNJMlCixm(boolean z) {
        this.f24080RSAaYbLdHgwGP = z;
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26622Cixm(z);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m26796DjtfZsNJMl(AdSize... adSizeArr) {
        if (this.f24083puWeUzyhK != null) {
            throw new IllegalStateException("The ad size can only be set once on AdView.");
        }
        m26799ixm(adSizeArr);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m26797RSAaYbLdHgwGP() {
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26610RSAaYb();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final AppEventListener m26798qkFVOXoB() {
        return this.f24079lCixm;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m26799ixm(AdSize... adSizeArr) {
        this.f24083puWeUzyhK = adSizeArr;
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26609fZsNJMl(m26784jtfZsNJMlC(this.f24081qkFVOXoB.getContext(), this.f24083puWeUzyhK, this.f24086zyhKq));
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        this.f24081qkFVOXoB.requestLayout();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m26800ixm(zzbu zzbuVar) {
        try {
            IObjectWrapper iObjectWrapperMo26605EcrQTnpuWeUzy = zzbuVar.mo26605EcrQTnpuWeUzy();
            if (iObjectWrapperMo26605EcrQTnpuWeUzy == null || ((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo26605EcrQTnpuWeUzy)).getParent() != null) {
                return false;
            }
            this.f24081qkFVOXoB.addView((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo26605EcrQTnpuWeUzy));
            this.f24077fZsNJMl = zzbuVar;
            return true;
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long m26801EcrQTnpuWeUz() {
        AtomicLong atomicLong = this.f24089zyhKqkFVOX;
        if (atomicLong.get() != 0) {
            return atomicLong.get();
        }
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                atomicLong.set(zzbuVar.mo26612xb13f1487());
                return atomicLong.get();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m26802puWeUzyhK() {
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.zzc();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m26803zyhKqkFVOX(VideoOptions videoOptions) {
        this.f24085YbLdHgwGPDjtfZsN = videoOptions;
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26608kFVOXoBRSAaYbL(videoOptions == null ? null : new zzfw(videoOptions));
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final AdSize[] m26804YbLdHgwGPDjtfZsN() {
        return this.f24083puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final VideoController m26805LdHgwGPDjtfZsNJM() {
        return this.f24076RSAaYb;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00be A[Catch: RemoteException -> 0x00bc, TRY_LEAVE, TryCatch #1 {RemoteException -> 0x00bc, blocks: (B:25:0x008b, B:27:0x0091, B:29:0x009f, B:31:0x00b1, B:34:0x00be), top: B:55:0x008b, outer: #0 }] */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m26806zyhKq(zzeh zzehVar) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar == null) {
                if (this.f24083puWeUzyhK == null || this.f24075DjtfZs == null) {
                    if (zzbuVar == null) {
                        throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                    }
                }
                ViewGroup viewGroup = this.f24081qkFVOXoB;
                Context context = viewGroup.getContext();
                zzbu zzbuVar2 = (zzbu) new zzal(zzay.m26556EcrQTnpuWeUzy(), context, m26784jtfZsNJMlC(context, this.f24083puWeUzyhK, this.f24086zyhKq), this.f24075DjtfZs, this.f24084zyhKqkFVOX).m26553RSAaYb(context, false);
                this.f24077fZsNJMl = zzbuVar2;
                zzbuVar2.mo26619x7a870a43(new zzg(this.f24090oBRSAaY));
                zza zzaVar = this.f24087jtfZsNJMlC;
                if (zzaVar != null) {
                    this.f24077fZsNJMl.mo26624YbLdHgwGPDjt(new zzb(zzaVar));
                }
                AppEventListener appEventListener = this.f24079lCixm;
                if (appEventListener != null) {
                    this.f24077fZsNJMl.mo26607GPDjtfZsNJ(new zzbff(appEventListener));
                }
                if (this.f24085YbLdHgwGPDjtfZsN != null) {
                    this.f24077fZsNJMl.mo26608kFVOXoBRSAaYbL(new zzfw(this.f24085YbLdHgwGPDjtfZsN));
                }
                this.f24077fZsNJMl.mo26611QTnpuWeUzyhKq(new zzfo(this.f24078EcrQTnpuWeU));
                this.f24077fZsNJMl.mo26622Cixm(this.f24080RSAaYbLdHgwGP);
                zzbu zzbuVar3 = this.f24077fZsNJMl;
                if (zzbuVar3 != null) {
                    try {
                        final IObjectWrapper iObjectWrapperMo26605EcrQTnpuWeUzy = zzbuVar3.mo26605EcrQTnpuWeUzy();
                        if (iObjectWrapperMo26605EcrQTnpuWeUzy != null) {
                            if (((Boolean) zzbko.f30540jtfZsNJMlC.m31482oBRSAaY()).booleanValue()) {
                                if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29712XoBRSAaYbLdH)).booleanValue()) {
                                    com.google.android.gms.ads.internal.util.client.zzf.f24349EcrQTnpuWeUzy.post(new Runnable() { // from class: com.google.android.gms.ads.internal.client.zzej
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f24073hKqkFVOX.m26788RSAaYb(iObjectWrapperMo26605EcrQTnpuWeUzy);
                                        }
                                    });
                                } else {
                                    viewGroup.addView((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo26605EcrQTnpuWeUzy));
                                }
                            } else {
                                viewGroup.addView((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo26605EcrQTnpuWeUzy));
                            }
                        }
                    } catch (RemoteException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
                    }
                }
            }
            zzehVar.m26773RSAaYbLdHgwGP(jCurrentTimeMillis);
            if (zzehVar.m26782zyhKqkFVOX() != 0) {
                this.f24089zyhKqkFVOX.set(zzehVar.m26782zyhKqkFVOX());
            }
            zzbu zzbuVar4 = this.f24077fZsNJMl;
            if (zzbuVar4 == null) {
                throw null;
            }
            AtomicLong atomicLong = this.f24089zyhKqkFVOX;
            if (atomicLong.get() != 0) {
                zzbuVar4.mo26617Cixm(atomicLong.get());
            }
            zzbuVar4.mo26615puWeUzyh(this.f24074EcrQTnpuWeUzy.m26886zyhKqkFVOX(this.f24081qkFVOXoB.getContext(), zzehVar));
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e2);
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final ResponseInfo m26807AaYbLdHgwGPDjtfZ() {
        zzdx zzdxVarMo26625zyhKqkFVOX = null;
        try {
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzdxVarMo26625zyhKqkFVOX = zzbuVar.mo26625zyhKqkFVOX();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        return ResponseInfo.m26434oBRSAaY(zzdxVarMo26625zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m26808xm(AppEventListener appEventListener) {
        try {
            this.f24079lCixm = appEventListener;
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26607GPDjtfZsNJ(appEventListener != null ? new zzbff(appEventListener) : null);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m26809OXoBRSAaYbL(zza zzaVar) {
        try {
            this.f24087jtfZsNJMlC = zzaVar;
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26624YbLdHgwGPDjt(zzaVar != null ? new zzb(zzaVar) : null);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m26810zyhKqkFVOX(AdListener adListener) {
        this.f24088qkFVOXoBRSAaY = adListener;
        this.f24090oBRSAaY.m26564EcrQTnpuWeU(adListener);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ VideoController m26811oBRSAaY() {
        return this.f24076RSAaYb;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzea m26812jtfZsNJMlC() {
        zzbu zzbuVar = this.f24077fZsNJMl;
        if (zzbuVar != null) {
            try {
                return zzbuVar.mo26627jtfZsNJMlC();
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m26813hKqkFVOX(OnPaidEventListener onPaidEventListener) {
        try {
            this.f24078EcrQTnpuWeU = onPaidEventListener;
            zzbu zzbuVar = this.f24077fZsNJMl;
            if (zzbuVar != null) {
                zzbuVar.mo26611QTnpuWeUzyhKq(new zzfo(onPaidEventListener));
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    public zzek(ViewGroup viewGroup, AttributeSet attributeSet, boolean z, zzq zzqVar, zzbu zzbuVar, int i) {
        zzr zzrVar;
        this.f24084zyhKqkFVOX = new zzbuy();
        this.f24076RSAaYb = new VideoController();
        this.f24090oBRSAaY = new zzei(this);
        this.f24089zyhKqkFVOX = new AtomicLong();
        this.f24081qkFVOXoB = viewGroup;
        this.f24074EcrQTnpuWeUzy = zzqVar;
        this.f24077fZsNJMl = null;
        this.f24082ixm = new AtomicBoolean(false);
        this.f24086zyhKq = i;
        if (attributeSet != null) {
            Context context = viewGroup.getContext();
            try {
                zzz zzzVar = new zzz(context, attributeSet);
                this.f24083puWeUzyhK = zzzVar.m26895zyhKqkFVOX(z);
                this.f24075DjtfZs = zzzVar.m26894EcrQTnpuWeUzy();
                if (viewGroup.isInEditMode()) {
                    com.google.android.gms.ads.internal.util.client.zzf zzfVarM26560zyhKqkFVOX = zzay.m26560zyhKqkFVOX();
                    AdSize adSize = this.f24083puWeUzyhK[0];
                    int i2 = this.f24086zyhKq;
                    if (adSize.equals(AdSize.f23870OXoBRSAaYbL)) {
                        zzrVar = new zzr("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false, false);
                    } else {
                        zzrVar = new zzr(context, adSize);
                        zzrVar.f24192EcrQTnpuWeU = m26785qkFVOXoBRSAaY(i2);
                    }
                    zzfVarM26560zyhKqkFVOX.m27022zyhKq(viewGroup, zzrVar, "Ads by Google");
                }
            } catch (IllegalArgumentException e) {
                zzay.m26560zyhKqkFVOX().m27018qkFVOXoB(viewGroup, new zzr(context, AdSize.f23863fZsNJMl), e.getMessage(), e.getMessage());
            }
        }
    }
}
