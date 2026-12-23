package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdzo implements zzfpl {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Clock f36817VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzdzg f36819EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map f36820hKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Map f36818RSAaY = new HashMap();

    public zzdzo(zzdzg zzdzgVar, Set set, Clock clock) {
        this.f36819EcrQTnpuWeUz = zzdzgVar;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzdzn zzdznVar = (zzdzn) it.next();
            this.f36818RSAaY.put(zzdznVar.m34443ixm(), zzdznVar);
        }
        this.f36817VOXoBRSAa = clock;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34445EcrQTnpuWeUzy(zzfpe zzfpeVar, boolean z) {
        zzdzn zzdznVar = (zzdzn) this.f36818RSAaY.get(zzfpeVar);
        if (zzdznVar == null) {
            return;
        }
        String str = true != z ? "f." : "s.";
        Map map = this.f36820hKqkFVOX;
        zzfpe zzfpeVarM34442EcrQTnpuWeUzy = zzdznVar.m34442EcrQTnpuWeUzy();
        if (map.containsKey(zzfpeVarM34442EcrQTnpuWeUzy)) {
            long jMo28735EcrQTnpuWeUzy = this.f36817VOXoBRSAa.mo28735EcrQTnpuWeUzy() - ((Long) map.get(zzfpeVarM34442EcrQTnpuWeUzy)).longValue();
            zzdzg zzdzgVar = this.f36819EcrQTnpuWeUz;
            String strM34444zyhKqkFVOX = zzdznVar.m34444zyhKqkFVOX();
            Map mapM34419ixm = zzdzgVar.m34419ixm();
            StringBuilder sb = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy).length() + 2);
            sb.append(str);
            sb.append(jMo28735EcrQTnpuWeUzy);
            mapM34419ixm.put("label.".concat(strM34444zyhKqkFVOX), sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo34376EcrQTnpuWeU(zzfpe zzfpeVar, String str, Throwable th) {
        Map map = this.f36820hKqkFVOX;
        if (map.containsKey(zzfpeVar)) {
            long jMo28735EcrQTnpuWeUzy = this.f36817VOXoBRSAa.mo28735EcrQTnpuWeUzy() - ((Long) map.get(zzfpeVar)).longValue();
            this.f36819EcrQTnpuWeUz.m34419ixm().put("task.".concat(String.valueOf(str)), "f.".concat(String.valueOf(Long.toString(jMo28735EcrQTnpuWeUzy))));
        }
        if (this.f36818RSAaY.containsKey(zzfpeVar)) {
            m34445EcrQTnpuWeUzy(zzfpeVar, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo34377zyhKqkFVOX(zzfpe zzfpeVar, String str) {
        Map map = this.f36820hKqkFVOX;
        if (map.containsKey(zzfpeVar)) {
            long jMo28735EcrQTnpuWeUzy = this.f36817VOXoBRSAa.mo28735EcrQTnpuWeUzy() - ((Long) map.get(zzfpeVar)).longValue();
            this.f36819EcrQTnpuWeUz.m34419ixm().put("task.".concat(String.valueOf(str)), "s.".concat(String.valueOf(Long.toString(jMo28735EcrQTnpuWeUzy))));
        }
        if (this.f36818RSAaY.containsKey(zzfpeVar)) {
            m34445EcrQTnpuWeUzy(zzfpeVar, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo34378YbLdHgwGPDjtfZsN(zzfpe zzfpeVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo34379zyhKq(zzfpe zzfpeVar, String str) {
        this.f36820hKqkFVOX.put(zzfpeVar, Long.valueOf(this.f36817VOXoBRSAa.mo28735EcrQTnpuWeUzy()));
    }
}
