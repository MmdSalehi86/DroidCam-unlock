package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.internal.http2.Settings;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabr implements zzabl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f26300EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f26303zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f26302ixm = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzabj[] f26301RSAaYb = new zzabj[100];

    public zzabr(boolean z, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final synchronized void mo28966EcrQTnpuWeUzy(zzabk zzabkVar) {
        while (zzabkVar != null) {
            zzabj[] zzabjVarArr = this.f26301RSAaYb;
            int i = this.f26302ixm;
            this.f26302ixm = i + 1;
            zzabjVarArr[i] = zzabkVar.mo28965qkFVOXoBRSAaY();
            this.f26300EcrQTnpuWeUzy--;
            zzabkVar = zzabkVar.mo28964ixm();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m28981RSAaYb() {
        m28984oBRSAaY(0);
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final synchronized void mo28967ixm(zzabj zzabjVar) {
        zzabj[] zzabjVarArr = this.f26301RSAaYb;
        int i = this.f26302ixm;
        this.f26302ixm = i + 1;
        zzabjVarArr[i] = zzabjVar;
        this.f26300EcrQTnpuWeUzy--;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized int m28982puWeUzyhK() {
        return this.f26302ixm * 65536;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final synchronized zzabj mo28968zyhKqkFVOX() {
        zzabj zzabjVar;
        try {
            this.f26300EcrQTnpuWeUzy++;
            int i = this.f26302ixm;
            if (i > 0) {
                zzabj[] zzabjVarArr = this.f26301RSAaYb;
                int i2 = i - 1;
                this.f26302ixm = i2;
                zzabjVar = zzabjVarArr[i2];
                if (zzabjVar == null) {
                    throw null;
                }
                zzabjVarArr[i2] = null;
            } else {
                zzabjVar = new zzabj(new byte[65536], 0);
                int i3 = this.f26300EcrQTnpuWeUzy;
                zzabj[] zzabjVarArr2 = this.f26301RSAaYb;
                int length = zzabjVarArr2.length;
                if (i3 > length) {
                    this.f26301RSAaYb = (zzabj[]) Arrays.copyOf(zzabjVarArr2, length + length);
                    return zzabjVar;
                }
            }
            return zzabjVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized int m28983jtfZsNJMlC() {
        return this.f26300EcrQTnpuWeUzy * 65536;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final synchronized void mo28969qkFVOXoBRSAaY() {
        int i = this.f26303zyhKqkFVOX;
        String str = zzfl.f39469zyhKqkFVOX;
        int iMax = Math.max(0, ((i + Settings.DEFAULT_INITIAL_WINDOW_SIZE) / 65536) - this.f26300EcrQTnpuWeUzy);
        int i2 = this.f26302ixm;
        if (iMax >= i2) {
            return;
        }
        Arrays.fill(this.f26301RSAaYb, iMax, i2, (Object) null);
        this.f26302ixm = iMax;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized void m28984oBRSAaY(int i) {
        int i2 = this.f26303zyhKqkFVOX;
        this.f26303zyhKqkFVOX = i;
        if (i < i2) {
            mo28969qkFVOXoBRSAaY();
        }
    }
}
