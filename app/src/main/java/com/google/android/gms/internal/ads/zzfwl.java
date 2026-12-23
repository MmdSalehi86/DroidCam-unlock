package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfwl {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f40144fZsNJMl;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final HashMap f40148zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HashMap f40142EcrQTnpuWeUzy = new HashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final HashMap f40146ixm = new HashMap();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final HashSet f40143RSAaYb = new HashSet();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final HashSet f40151oBRSAaY = new HashSet();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final HashSet f40149jtfZsNJMlC = new HashSet();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final HashMap f40150qkFVOXoBRSAaY = new HashMap();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final HashSet f40147puWeUzyhK = new HashSet();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Map f40145lCixm = new WeakHashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HashSet m36445EcrQTnpuWeUzy() {
        return this.f40149jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m36446DjtfZs(View view) {
        if (this.f40143RSAaYb.contains(view)) {
            return 1;
        }
        return this.f40144fZsNJMl ? 2 : 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m36447RSAaYb() {
        Boolean bool;
        Activity activity;
        zzfvi zzfviVarM36355zyhKqkFVOX = zzfvi.m36355zyhKqkFVOX();
        if (zzfviVarM36355zyhKqkFVOX != null) {
            for (zzfuo zzfuoVar : zzfviVarM36355zyhKqkFVOX.m36359jtfZsNJMlC()) {
                View viewM36323lCixm = zzfuoVar.m36323lCixm();
                if (zzfuoVar.m36322fZsNJMl()) {
                    String strM36324puWeUzyhK = zzfuoVar.m36324puWeUzyhK();
                    if (viewM36323lCixm != null) {
                        boolean zIsInPictureInPictureMode = false;
                        String str = null;
                        if (Build.VERSION.SDK_INT >= 24) {
                            Context context = viewM36323lCixm.getContext();
                            while (true) {
                                if (!(context instanceof ContextWrapper)) {
                                    activity = null;
                                    break;
                                } else {
                                    if (context instanceof Activity) {
                                        activity = (Activity) context;
                                        break;
                                    }
                                    context = ((ContextWrapper) context).getBaseContext();
                                }
                            }
                            if (activity != null) {
                                zIsInPictureInPictureMode = activity.isInPictureInPictureMode();
                            }
                        }
                        if (zIsInPictureInPictureMode) {
                            this.f40147puWeUzyhK.add(strM36324puWeUzyhK);
                        }
                        if (viewM36323lCixm.isAttachedToWindow()) {
                            if (viewM36323lCixm.hasWindowFocus()) {
                                this.f40145lCixm.remove(viewM36323lCixm);
                                bool = Boolean.FALSE;
                            } else {
                                Map map = this.f40145lCixm;
                                if (map.containsKey(viewM36323lCixm)) {
                                    bool = (Boolean) map.get(viewM36323lCixm);
                                } else {
                                    Boolean bool2 = Boolean.FALSE;
                                    map.put(viewM36323lCixm, bool2);
                                    bool = bool2;
                                }
                            }
                            if (!bool.booleanValue() || zIsInPictureInPictureMode) {
                                HashSet hashSet = new HashSet();
                                View view = viewM36323lCixm;
                                while (true) {
                                    if (view == null) {
                                        this.f40143RSAaYb.addAll(hashSet);
                                        break;
                                    }
                                    String strM36441zyhKqkFVOX = zzfwj.m36441zyhKqkFVOX(view);
                                    if (strM36441zyhKqkFVOX != null) {
                                        str = strM36441zyhKqkFVOX;
                                        break;
                                    } else {
                                        hashSet.add(view);
                                        Object parent = view.getParent();
                                        view = parent instanceof View ? (View) parent : null;
                                    }
                                }
                            } else {
                                str = "noWindowFocus";
                            }
                        } else {
                            str = "notAttached";
                        }
                        if (str == null) {
                            this.f40151oBRSAaY.add(strM36324puWeUzyhK);
                            this.f40148zyhKqkFVOX.put(viewM36323lCixm, strM36324puWeUzyhK);
                            for (zzfvl zzfvlVar : zzfuoVar.m36326jtfZsNJMlC()) {
                                View view2 = (View) zzfvlVar.m36371zyhKqkFVOX().get();
                                if (view2 != null) {
                                    HashMap map2 = this.f40142EcrQTnpuWeUzy;
                                    zzfwk zzfwkVar = (zzfwk) map2.get(view2);
                                    if (zzfwkVar != null) {
                                        zzfwkVar.m36444zyhKqkFVOX(zzfuoVar.m36324puWeUzyhK());
                                    } else {
                                        map2.put(view2, new zzfwk(zzfvlVar, zzfuoVar.m36324puWeUzyhK()));
                                    }
                                }
                            }
                        } else if (str != "noWindowFocus") {
                            this.f40149jtfZsNJMlC.add(strM36324puWeUzyhK);
                            this.f40146ixm.put(strM36324puWeUzyhK, viewM36323lCixm);
                            this.f40150qkFVOXoBRSAaY.put(strM36324puWeUzyhK, str);
                        }
                    } else {
                        this.f40149jtfZsNJMlC.add(strM36324puWeUzyhK);
                        this.f40150qkFVOXoBRSAaY.put(strM36324puWeUzyhK, "noAdView");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m36448fZsNJMl(View view) {
        Map map = this.f40145lCixm;
        if (!map.containsKey(view)) {
            return true;
        }
        map.put(view, Boolean.TRUE);
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzfwk m36449lCixm(View view) {
        HashMap map = this.f40142EcrQTnpuWeUzy;
        zzfwk zzfwkVar = (zzfwk) map.get(view);
        if (zzfwkVar != null) {
            map.remove(view);
        }
        return zzfwkVar;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m36450ixm(String str) {
        return (String) this.f40150qkFVOXoBRSAaY.get(str);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final View m36451puWeUzyhK(String str) {
        return (View) this.f40146ixm.get(str);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final HashSet m36452zyhKqkFVOX() {
        return this.f40151oBRSAaY;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m36453YbLdHgwGPDjtfZsN(String str) {
        return this.f40147puWeUzyhK.contains(str);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m36454jtfZsNJMlC() {
        this.f40144fZsNJMl = true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String m36455qkFVOXoBRSAaY(View view) {
        HashMap map = this.f40148zyhKqkFVOX;
        if (map.size() == 0) {
            return null;
        }
        String str = (String) map.get(view);
        if (str != null) {
            map.remove(view);
        }
        return str;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m36456oBRSAaY() {
        this.f40148zyhKqkFVOX.clear();
        this.f40142EcrQTnpuWeUzy.clear();
        this.f40146ixm.clear();
        this.f40143RSAaYb.clear();
        this.f40151oBRSAaY.clear();
        this.f40149jtfZsNJMlC.clear();
        this.f40150qkFVOXoBRSAaY.clear();
        this.f40144fZsNJMl = false;
        this.f40147puWeUzyhK.clear();
    }
}
