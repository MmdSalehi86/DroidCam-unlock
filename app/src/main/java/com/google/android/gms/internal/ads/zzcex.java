package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcex {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcfi f31452EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Clock f31458zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String f31460jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f31462oBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object f31453RSAaYb = new Object();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f31461qkFVOXoBRSAaY = -1;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f31457puWeUzyhK = -1;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f31455lCixm = 0;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f31454fZsNJMl = -1;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f31459YbLdHgwGPDjtfZsN = -1;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final LinkedList f31456ixm = new LinkedList();

    public zzcex(Clock clock, zzcfi zzcfiVar, String str, String str2) {
        this.f31458zyhKqkFVOX = clock;
        this.f31452EcrQTnpuWeUzy = zzcfiVar;
        this.f31462oBRSAaY = str;
        this.f31460jtfZsNJMlC = str2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32237EcrQTnpuWeUzy() {
        synchronized (this.f31453RSAaYb) {
            this.f31452EcrQTnpuWeUzy.m32313jtfZsNJMlC();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32238RSAaYb(long j) {
        synchronized (this.f31453RSAaYb) {
            try {
                this.f31459YbLdHgwGPDjtfZsN = j;
                if (j != -1) {
                    this.f31452EcrQTnpuWeUzy.m32311zyhKqkFVOX(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final String m32239fZsNJMl() {
        return this.f31462oBRSAaY;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Bundle m32240lCixm() {
        Bundle bundle;
        synchronized (this.f31453RSAaYb) {
            try {
                bundle = new Bundle();
                bundle.putString("seq_num", this.f31462oBRSAaY);
                bundle.putString("slotid", this.f31460jtfZsNJMlC);
                bundle.putBoolean("ismediation", false);
                bundle.putLong("treq", this.f31454fZsNJMl);
                bundle.putLong("tresponse", this.f31459YbLdHgwGPDjtfZsN);
                bundle.putLong("timp", this.f31461qkFVOXoBRSAaY);
                bundle.putLong("tload", this.f31457puWeUzyhK);
                bundle.putLong("pcc", this.f31455lCixm);
                bundle.putLong("tfetch", -1L);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                Iterator it = this.f31456ixm.iterator();
                while (it.hasNext()) {
                    arrayList.add(((zzcew) it.next()).m32234RSAaYb());
                }
                bundle.putParcelableArrayList("tclick", arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m32241ixm() {
        synchronized (this.f31453RSAaYb) {
            this.f31452EcrQTnpuWeUzy.m32314qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m32242puWeUzyhK(boolean z) {
        synchronized (this.f31453RSAaYb) {
            try {
                if (this.f31459YbLdHgwGPDjtfZsN != -1) {
                    this.f31457puWeUzyhK = this.f31458zyhKqkFVOX.mo28735EcrQTnpuWeUzy();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32243zyhKqkFVOX(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        synchronized (this.f31453RSAaYb) {
            long jMo28735EcrQTnpuWeUzy = this.f31458zyhKqkFVOX.mo28735EcrQTnpuWeUzy();
            this.f31454fZsNJMl = jMo28735EcrQTnpuWeUzy;
            this.f31452EcrQTnpuWeUzy.m32315oBRSAaY(zzmVar, jMo28735EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ Clock m32244YbLdHgwGPDjtfZsN() {
        return this.f31458zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32245jtfZsNJMlC() {
        synchronized (this.f31453RSAaYb) {
            try {
                if (this.f31459YbLdHgwGPDjtfZsN != -1) {
                    zzcew zzcewVar = new zzcew(this);
                    zzcewVar.m32235ixm();
                    this.f31456ixm.add(zzcewVar);
                    this.f31455lCixm++;
                    zzcfi zzcfiVar = this.f31452EcrQTnpuWeUzy;
                    zzcfiVar.m32309ixm();
                    zzcfiVar.m32311zyhKqkFVOX(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m32246qkFVOXoBRSAaY() {
        synchronized (this.f31453RSAaYb) {
            try {
                if (this.f31459YbLdHgwGPDjtfZsN != -1) {
                    LinkedList linkedList = this.f31456ixm;
                    if (!linkedList.isEmpty()) {
                        zzcew zzcewVar = (zzcew) linkedList.getLast();
                        if (zzcewVar.m32236zyhKqkFVOX() == -1) {
                            zzcewVar.m32233EcrQTnpuWeUzy();
                            this.f31452EcrQTnpuWeUzy.m32311zyhKqkFVOX(this);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m32247oBRSAaY() {
        synchronized (this.f31453RSAaYb) {
            try {
                if (this.f31459YbLdHgwGPDjtfZsN != -1 && this.f31461qkFVOXoBRSAaY == -1) {
                    this.f31461qkFVOXoBRSAaY = this.f31458zyhKqkFVOX.mo28735EcrQTnpuWeUzy();
                    this.f31452EcrQTnpuWeUzy.m32311zyhKqkFVOX(this);
                }
                this.f31452EcrQTnpuWeUzy.m32305RSAaYb();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
