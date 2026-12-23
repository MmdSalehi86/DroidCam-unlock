package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfws implements zzfvt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f40160EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f40165qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final zzfws f40158puWeUzyhK = new zzfws();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final Handler f40157lCixm = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Handler f40156fZsNJMl = null;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final Runnable f40159YbLdHgwGPDjtfZsN = new zzfwo();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final Runnable f40155DjtfZs = new zzfwp();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f40163zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f40162ixm = new ArrayList();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfwl f40166oBRSAaY = new zzfwl();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfvv f40161RSAaYb = new zzfvv();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzfwm f40164jtfZsNJMlC = new zzfwm(new zzfwv());

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzfws m36464EcrQTnpuWeUzy() {
        return f40158puWeUzyhK;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final void m36465DjtfZs() {
        Handler handler = f40156fZsNJMl;
        if (handler != null) {
            handler.removeCallbacks(f40155DjtfZs);
            f40156fZsNJMl = null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m36469RSAaYb() {
        m36465DjtfZs();
        this.f40163zyhKqkFVOX.clear();
        f40157lCixm.post(new zzfwn(this));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36470ixm() {
        if (f40156fZsNJMl == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f40156fZsNJMl = handler;
            handler.post(f40159YbLdHgwGPDjtfZsN);
            f40156fZsNJMl.postDelayed(f40155DjtfZs, 200L);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ zzfwm m36471puWeUzyhK() {
        return this.f40164jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzfvt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo36401zyhKqkFVOX(View view, zzfvu zzfvuVar, JSONObject jSONObject, boolean z) {
        zzfwl zzfwlVar;
        int iM36446DjtfZs;
        boolean z2;
        if (zzfwj.m36441zyhKqkFVOX(view) != null || (iM36446DjtfZs = (zzfwlVar = this.f40166oBRSAaY).m36446DjtfZs(view)) == 3) {
            return;
        }
        JSONObject jSONObjectMo36403zyhKqkFVOX = zzfvuVar.mo36403zyhKqkFVOX(view);
        zzfwe.m36432oBRSAaY(jSONObject, jSONObjectMo36403zyhKqkFVOX);
        String strM36455qkFVOXoBRSAaY = zzfwlVar.m36455qkFVOXoBRSAaY(view);
        if (strM36455qkFVOXoBRSAaY != null) {
            zzfwe.m36426RSAaYb(jSONObjectMo36403zyhKqkFVOX, strM36455qkFVOXoBRSAaY);
            try {
                jSONObjectMo36403zyhKqkFVOX.put("hasWindowFocus", Boolean.valueOf(this.f40166oBRSAaY.m36448fZsNJMl(view)));
            } catch (JSONException e) {
                zzfwf.m36433zyhKqkFVOX("Error with setting has window focus", e);
            }
            boolean zM36453YbLdHgwGPDjtfZsN = this.f40166oBRSAaY.m36453YbLdHgwGPDjtfZsN(strM36455qkFVOXoBRSAaY);
            Boolean boolValueOf = Boolean.valueOf(zM36453YbLdHgwGPDjtfZsN);
            if (zM36453YbLdHgwGPDjtfZsN) {
                try {
                    jSONObjectMo36403zyhKqkFVOX.put("isPipActive", boolValueOf);
                } catch (JSONException e2) {
                    zzfwf.m36433zyhKqkFVOX("Error with setting is picture-in-picture active", e2);
                }
            }
            this.f40166oBRSAaY.m36454jtfZsNJMlC();
            this = this;
        } else {
            zzfwk zzfwkVarM36449lCixm = zzfwlVar.m36449lCixm(view);
            if (zzfwkVarM36449lCixm != null) {
                zzfvl zzfvlVarM36442EcrQTnpuWeUzy = zzfwkVarM36449lCixm.m36442EcrQTnpuWeUzy();
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayListM36443ixm = zzfwkVarM36449lCixm.m36443ixm();
                int size = arrayListM36443ixm.size();
                for (int i = 0; i < size; i++) {
                    jSONArray.put((String) arrayListM36443ixm.get(i));
                }
                try {
                    jSONObjectMo36403zyhKqkFVOX.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectMo36403zyhKqkFVOX.put("friendlyObstructionClass", zzfvlVarM36442EcrQTnpuWeUzy.m36368EcrQTnpuWeUzy());
                    jSONObjectMo36403zyhKqkFVOX.put("friendlyObstructionPurpose", zzfvlVarM36442EcrQTnpuWeUzy.m36370ixm());
                    jSONObjectMo36403zyhKqkFVOX.put("friendlyObstructionReason", zzfvlVarM36442EcrQTnpuWeUzy.m36369RSAaYb());
                } catch (JSONException e3) {
                    zzfwf.m36433zyhKqkFVOX("Error with setting friendly obstruction", e3);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            m36472YbLdHgwGPDjtfZsN(view, zzfvuVar, jSONObjectMo36403zyhKqkFVOX, iM36446DjtfZs, z || z2);
        }
        this.f40160EcrQTnpuWeUzy++;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m36472YbLdHgwGPDjtfZsN(View view, zzfvu zzfvuVar, JSONObject jSONObject, int i, boolean z) {
        zzfvuVar.mo36402EcrQTnpuWeUzy(view, jSONObject, this, i == 1, z);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m36473jtfZsNJMlC() {
        zzfws zzfwsVar;
        this.f40160EcrQTnpuWeUzy = 0;
        this.f40162ixm.clear();
        for (zzfuo zzfuoVar : zzfvi.m36355zyhKqkFVOX().m36359jtfZsNJMlC()) {
        }
        this.f40165qkFVOXoBRSAaY = System.nanoTime();
        zzfwl zzfwlVar = this.f40166oBRSAaY;
        zzfwlVar.m36447RSAaYb();
        zzfvv zzfvvVar = this.f40161RSAaYb;
        long jNanoTime = System.nanoTime();
        zzfvu zzfvuVarM36405zyhKqkFVOX = zzfvvVar.m36405zyhKqkFVOX();
        if (zzfwlVar.m36445EcrQTnpuWeUzy().size() > 0) {
            for (String str : zzfwlVar.m36445EcrQTnpuWeUzy()) {
                JSONObject jSONObjectMo36403zyhKqkFVOX = zzfvuVarM36405zyhKqkFVOX.mo36403zyhKqkFVOX(null);
                View viewM36451puWeUzyhK = zzfwlVar.m36451puWeUzyhK(str);
                zzfvu zzfvuVarM36404EcrQTnpuWeUzy = zzfvvVar.m36404EcrQTnpuWeUzy();
                String strM36450ixm = zzfwlVar.m36450ixm(str);
                if (strM36450ixm != null) {
                    JSONObject jSONObjectMo36403zyhKqkFVOX2 = zzfvuVarM36404EcrQTnpuWeUzy.mo36403zyhKqkFVOX(viewM36451puWeUzyhK);
                    zzfwe.m36426RSAaYb(jSONObjectMo36403zyhKqkFVOX2, str);
                    try {
                        jSONObjectMo36403zyhKqkFVOX2.put("notVisibleReason", strM36450ixm);
                    } catch (JSONException e) {
                        zzfwf.m36433zyhKqkFVOX("Error with setting not visible reason", e);
                    }
                    zzfwe.m36432oBRSAaY(jSONObjectMo36403zyhKqkFVOX, jSONObjectMo36403zyhKqkFVOX2);
                }
                zzfwe.m36430jtfZsNJMlC(jSONObjectMo36403zyhKqkFVOX);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                this.f40164jtfZsNJMlC.m36457EcrQTnpuWeUzy(jSONObjectMo36403zyhKqkFVOX, hashSet, jNanoTime);
            }
        }
        zzfwl zzfwlVar2 = this.f40166oBRSAaY;
        if (zzfwlVar2.m36452zyhKqkFVOX().size() > 0) {
            JSONObject jSONObjectMo36403zyhKqkFVOX3 = zzfvuVarM36405zyhKqkFVOX.mo36403zyhKqkFVOX(null);
            zzfwsVar = this;
            zzfwsVar.m36472YbLdHgwGPDjtfZsN(null, zzfvuVarM36405zyhKqkFVOX, jSONObjectMo36403zyhKqkFVOX3, 1, false);
            zzfwe.m36430jtfZsNJMlC(jSONObjectMo36403zyhKqkFVOX3);
            zzfwsVar.f40164jtfZsNJMlC.m36460zyhKqkFVOX(jSONObjectMo36403zyhKqkFVOX3, zzfwlVar2.m36452zyhKqkFVOX(), jNanoTime);
        } else {
            zzfwsVar = this;
            zzfwsVar.f40164jtfZsNJMlC.m36459ixm();
        }
        zzfwlVar2.m36456oBRSAaY();
        long jNanoTime2 = System.nanoTime() - zzfwsVar.f40165qkFVOXoBRSAaY;
        List<zzfwr> list = zzfwsVar.f40163zyhKqkFVOX;
        if (list.size() > 0) {
            for (zzfwr zzfwrVar : list) {
                TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                zzfwrVar.m36463EcrQTnpuWeUzy();
                if (zzfwrVar instanceof zzfwq) {
                    ((zzfwq) zzfwrVar).m36462zyhKqkFVOX();
                }
            }
        }
        zzfvs.m36395zyhKqkFVOX().m36398ixm();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m36474oBRSAaY() {
        m36465DjtfZs();
    }
}
