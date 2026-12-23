package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class ContextThemeWrapper extends ContextWrapper {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Configuration f614jtfZsNJMlC;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Resources.Theme f615EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Configuration f616RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public LayoutInflater f617ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f618zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Resources f619oBRSAaY;

    public ContextThemeWrapper() {
        super(null);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m645oBRSAaY(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f614jtfZsNJMlC == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f614jtfZsNJMlC = configuration2;
        }
        return configuration.equals(f614jtfZsNJMlC);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m646EcrQTnpuWeUzy();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f617ixm == null) {
            this.f617ixm = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f617ixm;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f615EcrQTnpuWeUzy;
        if (theme != null) {
            return theme;
        }
        if (this.f618zyhKqkFVOX == 0) {
            this.f618zyhKqkFVOX = R.style.Theme_AppCompat_Light;
        }
        m647RSAaYb();
        return this.f615EcrQTnpuWeUzy;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f618zyhKqkFVOX != i) {
            this.f618zyhKqkFVOX = i;
            m647RSAaYb();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Resources m646EcrQTnpuWeUzy() {
        if (this.f619oBRSAaY == null) {
            Configuration configuration = this.f616RSAaYb;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && m645oBRSAaY(configuration))) {
                this.f619oBRSAaY = super.getResources();
            } else {
                this.f619oBRSAaY = createConfigurationContext(this.f616RSAaYb).getResources();
            }
        }
        return this.f619oBRSAaY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m647RSAaYb() {
        boolean z = this.f615EcrQTnpuWeUzy == null;
        if (z) {
            this.f615EcrQTnpuWeUzy = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f615EcrQTnpuWeUzy.setTo(theme);
            }
        }
        m650jtfZsNJMlC(this.f615EcrQTnpuWeUzy, this.f618zyhKqkFVOX, z);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m648ixm() {
        return this.f618zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m649zyhKqkFVOX(Configuration configuration) {
        if (this.f619oBRSAaY != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f616RSAaYb != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f616RSAaYb = new Configuration(configuration);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m650jtfZsNJMlC(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    public ContextThemeWrapper(Context context, int i) {
        super(context);
        this.f618zyhKqkFVOX = i;
    }

    public ContextThemeWrapper(Context context, Resources.Theme theme) {
        super(context);
        this.f615EcrQTnpuWeUzy = theme;
    }
}
