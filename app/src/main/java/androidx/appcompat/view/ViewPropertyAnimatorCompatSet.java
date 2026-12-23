package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ViewPropertyAnimatorCompatSet {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ViewPropertyAnimatorListener f675RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Interpolator f676ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f679oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f674EcrQTnpuWeUzy = -1;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ViewPropertyAnimatorListenerAdapter f678jtfZsNJMlC = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.1

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f682zyhKqkFVOX = false;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f680EcrQTnpuWeUzy = 0;

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo427EcrQTnpuWeUzy(View view) {
            int i = this.f680EcrQTnpuWeUzy + 1;
            this.f680EcrQTnpuWeUzy = i;
            if (i == ViewPropertyAnimatorCompatSet.this.f677zyhKqkFVOX.size()) {
                ViewPropertyAnimatorListener viewPropertyAnimatorListener = ViewPropertyAnimatorCompatSet.this.f675RSAaYb;
                if (viewPropertyAnimatorListener != null) {
                    viewPropertyAnimatorListener.mo427EcrQTnpuWeUzy(null);
                }
                m673RSAaYb();
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m673RSAaYb() {
            this.f680EcrQTnpuWeUzy = 0;
            this.f682zyhKqkFVOX = false;
            ViewPropertyAnimatorCompatSet.this.m665EcrQTnpuWeUzy();
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo428ixm(View view) {
            if (this.f682zyhKqkFVOX) {
                return;
            }
            this.f682zyhKqkFVOX = true;
            ViewPropertyAnimatorListener viewPropertyAnimatorListener = ViewPropertyAnimatorCompatSet.this.f675RSAaYb;
            if (viewPropertyAnimatorListener != null) {
                viewPropertyAnimatorListener.mo428ixm(null);
            }
        }
    };

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayList f677zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m665EcrQTnpuWeUzy() {
        this.f679oBRSAaY = false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ViewPropertyAnimatorCompatSet m666RSAaYb(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2) {
        this.f677zyhKqkFVOX.add(viewPropertyAnimatorCompat);
        viewPropertyAnimatorCompat2.m5164lCixm(viewPropertyAnimatorCompat.m5162RSAaYb());
        this.f677zyhKqkFVOX.add(viewPropertyAnimatorCompat2);
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ViewPropertyAnimatorCompatSet m667ixm(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat) {
        if (!this.f679oBRSAaY) {
            this.f677zyhKqkFVOX.add(viewPropertyAnimatorCompat);
        }
        return this;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m668puWeUzyhK() {
        if (this.f679oBRSAaY) {
            return;
        }
        ArrayList arrayList = this.f677zyhKqkFVOX;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = (ViewPropertyAnimatorCompat) obj;
            long j = this.f674EcrQTnpuWeUzy;
            if (j >= 0) {
                viewPropertyAnimatorCompat.m5170oBRSAaY(j);
            }
            Interpolator interpolator = this.f676ixm;
            if (interpolator != null) {
                viewPropertyAnimatorCompat.m5168jtfZsNJMlC(interpolator);
            }
            if (this.f675RSAaYb != null) {
                viewPropertyAnimatorCompat.m5169qkFVOXoBRSAaY(this.f678jtfZsNJMlC);
            }
            viewPropertyAnimatorCompat.m5167YbLdHgwGPDjtfZsN();
        }
        this.f679oBRSAaY = true;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m669zyhKqkFVOX() {
        if (this.f679oBRSAaY) {
            ArrayList arrayList = this.f677zyhKqkFVOX;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ViewPropertyAnimatorCompat) obj).m5165ixm();
            }
            this.f679oBRSAaY = false;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ViewPropertyAnimatorCompatSet m670jtfZsNJMlC(Interpolator interpolator) {
        if (!this.f679oBRSAaY) {
            this.f676ixm = interpolator;
        }
        return this;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ViewPropertyAnimatorCompatSet m671qkFVOXoBRSAaY(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (!this.f679oBRSAaY) {
            this.f675RSAaYb = viewPropertyAnimatorListener;
        }
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ViewPropertyAnimatorCompatSet m672oBRSAaY(long j) {
        if (!this.f679oBRSAaY) {
            this.f674EcrQTnpuWeUzy = j;
        }
        return this;
    }
}
