package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgpw implements zzgpe {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public long f41577hKqkFVOX = -1;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f41574EcrQTnpuWeUz = -1;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f41570VOXoBRSAa = -1;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f41571RSAaY = -1;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f41575LdHgwGPDjtfZsNJM = -1;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f41576jtfZsNJMlC = -1;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public long f41572zyhKqkFVO = -1;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public long f41569lCixm = -1;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final long f41573ZsNJMlCixm = SystemClock.uptimeMillis();

    public zzgpw(zzgcn zzgcnVar) {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m37232zyhKqkFVOX(View view) {
        try {
            if (view.getClass().getName().contains("DebugGestureViewWrapper")) {
                view = ((ViewGroup) view).getChildAt(0);
            }
            Object objInvoke = view.getClass().getMethod("getAdConfiguration", null).invoke(view, null);
            Integer num = (Integer) objInvoke.getClass().getField("adType").get(objInvoke);
            num.intValue();
            String str = (String) objInvoke.getClass().getMethod("adTypeToString", Integer.TYPE).invoke(null, num);
            return str.contains("INTERSTITIAL") || str.contains("APP_OPEN") || str.contains("REWARDED");
        } catch (NullPointerException | ReflectiveOperationException | SecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static DisplayMetrics m37233oBRSAaY(Context context) {
        WindowManager windowManager;
        if ((Build.VERSION.SDK_INT >= 33 && !context.isUiContext()) || (windowManager = (WindowManager) context.getSystemService("window")) == null) {
            return null;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            defaultDisplay.getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (NoSuchMethodError unused) {
            defaultDisplay.getMetrics(displayMetrics);
            return displayMetrics;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final synchronized void mo37213EcrQTnpuWeUzy(Map map) {
        this.f41569lCixm = this.f41572zyhKqkFVO;
        this.f41572zyhKqkFVO = SystemClock.uptimeMillis();
        m37234jtfZsNJMlC(map);
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final synchronized void mo37214RSAaYb(Map map, Context context, View view) {
        try {
            this.f41571RSAaY = this.f41570VOXoBRSAa;
            this.f41570VOXoBRSAa = SystemClock.uptimeMillis();
            long j = this.f41575LdHgwGPDjtfZsNJM;
            if (j != -1) {
                this.f41576jtfZsNJMlC = j;
            }
            DisplayMetrics displayMetricsM37233oBRSAaY = m37233oBRSAaY(context);
            if (displayMetricsM37233oBRSAaY != null) {
                int i = displayMetricsM37233oBRSAaY.widthPixels * displayMetricsM37233oBRSAaY.heightPixels;
                if (view != null) {
                    int iMin = Math.min(view.getWidth(), displayMetricsM37233oBRSAaY.widthPixels) * Math.min(view.getHeight(), displayMetricsM37233oBRSAaY.heightPixels);
                    if (iMin + iMin >= i || (iMin == 0 && m37232zyhKqkFVOX(view))) {
                        this.f41575LdHgwGPDjtfZsNJM = this.f41570VOXoBRSAa;
                    }
                }
                m37234jtfZsNJMlC(map);
            }
            this.f41575LdHgwGPDjtfZsNJM = -1L;
            m37234jtfZsNJMlC(map);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgpe
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final synchronized void mo37215ixm(Map map) {
        this.f41574EcrQTnpuWeUz = this.f41577hKqkFVOX;
        this.f41577hKqkFVOX = SystemClock.uptimeMillis();
        m37234jtfZsNJMlC(map);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m37234jtfZsNJMlC(Map map) {
        map.put("tcq", Long.valueOf(this.f41577hKqkFVOX));
        map.put("tpq", Long.valueOf(this.f41574EcrQTnpuWeUz));
        map.put("tcc", Long.valueOf(this.f41572zyhKqkFVO));
        map.put("tpc", Long.valueOf(this.f41569lCixm));
        map.put("tpv", Long.valueOf(this.f41571RSAaY));
        map.put("tcv", Long.valueOf(this.f41570VOXoBRSAa));
        map.put("tchv", Long.valueOf(this.f41575LdHgwGPDjtfZsNJM));
        map.put("tphv", Long.valueOf(this.f41576jtfZsNJMlC));
        map.put("tst", Long.valueOf(this.f41573ZsNJMlCixm));
    }
}
