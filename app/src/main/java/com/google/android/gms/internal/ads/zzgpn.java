package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgpn implements zzgpe, zzgfd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzhcg f41550VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzgdf f41551RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzgqh f41552EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final AtomicBoolean f41553LdHgwGPDjtfZsNJM = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public InterfaceFutureC0647g3 f41554jtfZsNJMlC = zzhbw.m37807zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f41555hKqkFVOX;

    public zzgpn(Context context, zzgqh zzgqhVar, zzhcg zzhcgVar, zzgdf zzgdfVar) {
        this.f41555hKqkFVOX = context;
        this.f41552EcrQTnpuWeUz = zzgqhVar;
        this.f41550VOXoBRSAa = zzhcgVar;
        this.f41551RSAaY = zzgdfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo37213EcrQTnpuWeUzy(Map map) {
        map.put("gs", this.f41554jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo37214RSAaYb(Map map, Context context, View view) {
        map.put("gs", this.f41554jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo37215ixm(Map map) {
        map.put("gs", this.f41554jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzgfd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo36932zyhKqkFVOX() {
        return (this.f41553LdHgwGPDjtfZsNJM.getAndSet(true) || !this.f41551RSAaY.m36850sNJMlC()) ? zzhbw.m37795EcrQTnpuWeUzy() : this.f41550VOXoBRSAa.mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgpm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f41549hKqkFVOX.m37225oBRSAaY();
            }
        });
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ zzaym m37224jtfZsNJMlC() {
        Context context = this.f41555hKqkFVOX;
        try {
            return zzfxn.m36518zyhKqkFVOX(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m37225oBRSAaY() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3Mo37761MlCixm = this.f41550VOXoBRSAa.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzgpl
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f41548zyhKqkFVOX.m37224jtfZsNJMlC();
            }
        });
        this.f41552EcrQTnpuWeUz.m37257oBRSAaY(53, interfaceFutureC0647g3Mo37761MlCixm);
        this.f41554jtfZsNJMlC = interfaceFutureC0647g3Mo37761MlCixm;
    }
}
