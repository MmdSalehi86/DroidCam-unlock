package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzfg implements zzdz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final List f39020EcrQTnpuWeUzy = new ArrayList(50);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Handler f39021zyhKqkFVOX;

    public zzfg(Handler handler) {
        this.f39021zyhKqkFVOX = handler;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzff m35472jtfZsNJMlC() {
        zzff zzffVar;
        List list = f39020EcrQTnpuWeUzy;
        synchronized (list) {
            try {
                zzffVar = list.isEmpty() ? new zzff(null) : (zzff) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzffVar;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ void m35473oBRSAaY(zzff zzffVar) {
        List list = f39020EcrQTnpuWeUzy;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(zzffVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo34398EcrQTnpuWeUzy(int i) {
        return this.f39021zyhKqkFVOX.hasMessages(i);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo34399DjtfZs(Runnable runnable, long j) {
        return this.f39021zyhKqkFVOX.postDelayed(runnable, 1000L);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final zzdy mo34400RSAaYb(int i, int i2, int i3) {
        Handler handler = this.f39021zyhKqkFVOX;
        zzff zzffVarM35472jtfZsNJMlC = m35472jtfZsNJMlC();
        zzffVarM35472jtfZsNJMlC.m35454EcrQTnpuWeUzy(handler.obtainMessage(i, i2, i3), this);
        return zzffVarM35472jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final boolean mo34401fZsNJMl(Runnable runnable) {
        return this.f39021zyhKqkFVOX.post(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public final void mo34402OXoBRS(int i) {
        this.f39021zyhKqkFVOX.removeMessages(i);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final boolean mo34403lCixm(zzdy zzdyVar) {
        return ((zzff) zzdyVar).m35455ixm(this.f39021zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public final zzdy mo34404x6428a58a(int i) {
        Handler handler = this.f39021zyhKqkFVOX;
        zzff zzffVarM35472jtfZsNJMlC = m35472jtfZsNJMlC();
        zzffVarM35472jtfZsNJMlC.m35454EcrQTnpuWeUzy(handler.obtainMessage(i), this);
        return zzffVarM35472jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final zzdy mo34405qkFVOXoB(int i, int i2, int i3, Object obj) {
        Handler handler = this.f39021zyhKqkFVOX;
        zzff zzffVarM35472jtfZsNJMlC = m35472jtfZsNJMlC();
        zzffVarM35472jtfZsNJMlC.m35454EcrQTnpuWeUzy(handler.obtainMessage(31, 0, 0, obj), this);
        return zzffVarM35472jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo34406ixm(int i, int i2) {
        return this.f39021zyhKqkFVOX.sendEmptyMessageDelayed(i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final boolean mo34407YbLdHgw(int i) {
        return this.f39021zyhKqkFVOX.sendEmptyMessage(i);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo34408puWeUzyhK(Object obj) {
        this.f39021zyhKqkFVOX.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Looper mo34409zyhKqkFVOX() {
        return this.f39021zyhKqkFVOX.getLooper();
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final zzdy mo34410YbLdHgwGPDjtfZsN(int i, Object obj) {
        Handler handler = this.f39021zyhKqkFVOX;
        zzff zzffVarM35472jtfZsNJMlC = m35472jtfZsNJMlC();
        zzffVarM35472jtfZsNJMlC.m35454EcrQTnpuWeUzy(handler.obtainMessage(i, obj), this);
        return zzffVarM35472jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo34411qkFVOXoBRSAaY(int i, long j) {
        return this.f39021zyhKqkFVOX.sendEmptyMessageAtTime(2, j);
    }
}
