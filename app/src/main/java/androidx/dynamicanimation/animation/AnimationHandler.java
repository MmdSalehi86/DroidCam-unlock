package androidx.dynamicanimation.animation;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import androidx.dynamicanimation.animation.AnimationHandler;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AnimationHandler {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final ThreadLocal f5954fZsNJMl = new ThreadLocal();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public DurationScaleChangeListener f5957lCixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public FrameCallbackScheduler f5963oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SimpleArrayMap f5960zyhKqkFVOX = new SimpleArrayMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f5955EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AnimationCallbackDispatcher f5958ixm = new AnimationCallbackDispatcher();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Runnable f5956RSAaYb = new Runnable() { // from class: com.dev47apps.obsdroidcam.㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð
        @Override // java.lang.Runnable
        public final void run() {
            this.f22608hKqkFVOX.f5958ixm.m5976zyhKqkFVOX();
        }
    };

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f5961jtfZsNJMlC = 0;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f5962qkFVOXoBRSAaY = false;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public float f5959puWeUzyhK = 1.0f;

    public class AnimationCallbackDispatcher {
        public AnimationCallbackDispatcher() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m5976zyhKqkFVOX() {
            AnimationHandler.this.f5961jtfZsNJMlC = SystemClock.uptimeMillis();
            AnimationHandler animationHandler = AnimationHandler.this;
            animationHandler.m5973jtfZsNJMlC(animationHandler.f5961jtfZsNJMlC);
            if (AnimationHandler.this.f5955EcrQTnpuWeUzy.size() > 0) {
                AnimationHandler.this.f5963oBRSAaY.mo5983zyhKqkFVOX(AnimationHandler.this.f5956RSAaYb);
            }
        }
    }

    public interface AnimationFrameCallback {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        boolean mo5977zyhKqkFVOX(long j);
    }

    public interface DurationScaleChangeListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        boolean mo5978EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        boolean mo5979zyhKqkFVOX();
    }

    public class DurationScaleChangeListener33 implements DurationScaleChangeListener {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ValueAnimator.DurationScaleChangeListener f5966zyhKqkFVOX;

        public DurationScaleChangeListener33() {
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.DurationScaleChangeListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo5978EcrQTnpuWeUzy() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f5966zyhKqkFVOX);
            this.f5966zyhKqkFVOX = null;
            return zUnregisterDurationScaleChangeListener;
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.DurationScaleChangeListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo5979zyhKqkFVOX() {
            if (this.f5966zyhKqkFVOX != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: com.dev47apps.obsdroidcam.㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f) {
                    AnimationHandler.this.f5959puWeUzyhK = f;
                }
            };
            this.f5966zyhKqkFVOX = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }
    }

    public static final class FrameCallbackScheduler16 implements FrameCallbackScheduler {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Choreographer f5968zyhKqkFVOX = Choreographer.getInstance();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Looper f5967EcrQTnpuWeUzy = Looper.myLooper();

        @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean mo5982EcrQTnpuWeUzy() {
            return Thread.currentThread() == this.f5967EcrQTnpuWeUzy.getThread();
        }

        @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo5983zyhKqkFVOX(final Runnable runnable) {
            this.f5968zyhKqkFVOX.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.dynamicanimation.animation.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    runnable.run();
                }
            });
        }
    }

    public AnimationHandler(FrameCallbackScheduler frameCallbackScheduler) {
        this.f5963oBRSAaY = frameCallbackScheduler;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static AnimationHandler m5967puWeUzyhK() {
        ThreadLocal threadLocal = f5954fZsNJMl;
        if (threadLocal.get() == null) {
            threadLocal.set(new AnimationHandler(new FrameCallbackScheduler16()));
        }
        return (AnimationHandler) threadLocal.get();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m5969RSAaYb(AnimationFrameCallback animationFrameCallback, long j) {
        if (this.f5955EcrQTnpuWeUzy.size() == 0) {
            this.f5963oBRSAaY.mo5983zyhKqkFVOX(this.f5956RSAaYb);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f5959puWeUzyhK = ValueAnimator.getDurationScale();
                if (this.f5957lCixm == null) {
                    this.f5957lCixm = new DurationScaleChangeListener33();
                }
                this.f5957lCixm.mo5979zyhKqkFVOX();
            }
        }
        if (!this.f5955EcrQTnpuWeUzy.contains(animationFrameCallback)) {
            this.f5955EcrQTnpuWeUzy.add(animationFrameCallback);
        }
        if (j > 0) {
            this.f5960zyhKqkFVOX.put(animationFrameCallback, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m5970fZsNJMl() {
        return this.f5963oBRSAaY.mo5982EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m5971lCixm(AnimationFrameCallback animationFrameCallback, long j) {
        Long l = (Long) this.f5960zyhKqkFVOX.get(animationFrameCallback);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.f5960zyhKqkFVOX.remove(animationFrameCallback);
        return true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m5972YbLdHgwGPDjtfZsN(AnimationFrameCallback animationFrameCallback) {
        this.f5960zyhKqkFVOX.remove(animationFrameCallback);
        int iIndexOf = this.f5955EcrQTnpuWeUzy.indexOf(animationFrameCallback);
        if (iIndexOf >= 0) {
            this.f5955EcrQTnpuWeUzy.set(iIndexOf, null);
            this.f5962qkFVOXoBRSAaY = true;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m5973jtfZsNJMlC(long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.f5955EcrQTnpuWeUzy.size(); i++) {
            AnimationFrameCallback animationFrameCallback = (AnimationFrameCallback) this.f5955EcrQTnpuWeUzy.get(i);
            if (animationFrameCallback != null && m5971lCixm(animationFrameCallback, jUptimeMillis)) {
                animationFrameCallback.mo5977zyhKqkFVOX(j);
            }
        }
        m5975oBRSAaY();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float m5974qkFVOXoBRSAaY() {
        return this.f5959puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m5975oBRSAaY() {
        if (this.f5962qkFVOXoBRSAaY) {
            for (int size = this.f5955EcrQTnpuWeUzy.size() - 1; size >= 0; size--) {
                if (this.f5955EcrQTnpuWeUzy.get(size) == null) {
                    this.f5955EcrQTnpuWeUzy.remove(size);
                }
            }
            if (this.f5955EcrQTnpuWeUzy.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f5957lCixm.mo5978EcrQTnpuWeUzy();
            }
            this.f5962qkFVOXoBRSAaY = false;
        }
    }
}
