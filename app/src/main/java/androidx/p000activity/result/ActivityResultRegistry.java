package androidx.p000activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.ActivityOptionsCompat;
import androidx.p000activity.result.contract.ActivityResultContract;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleEventObserver;
import androidx.p002lifecycle.LifecycleOwner;
import com.dev47apps.obsdroidcam.AbstractC0186Be;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f115zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f112EcrQTnpuWeUzy = new HashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f114ixm = new HashMap();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ArrayList f113RSAaYb = new ArrayList();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final transient Map f118oBRSAaY = new HashMap();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map f116jtfZsNJMlC = new HashMap();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Bundle f117qkFVOXoBRSAaY = new Bundle();

    public static class CallbackAndContract<O> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final ActivityResultContract f129EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ActivityResultCallback f130zyhKqkFVOX;

        public CallbackAndContract(ActivityResultCallback activityResultCallback, ActivityResultContract activityResultContract) {
            this.f130zyhKqkFVOX = activityResultCallback;
            this.f129EcrQTnpuWeUzy = activityResultContract;
        }
    }

    public static class LifecycleContainer {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final ArrayList f131EcrQTnpuWeUzy = new ArrayList();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Lifecycle f132zyhKqkFVOX;

        public LifecycleContainer(Lifecycle lifecycle) {
            this.f132zyhKqkFVOX = lifecycle;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m140EcrQTnpuWeUzy() {
            ArrayList arrayList = this.f131EcrQTnpuWeUzy;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                this.f132zyhKqkFVOX.mo7080ixm((LifecycleEventObserver) obj);
            }
            this.f131EcrQTnpuWeUzy.clear();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m141zyhKqkFVOX(LifecycleEventObserver lifecycleEventObserver) {
            this.f132zyhKqkFVOX.mo7081zyhKqkFVOX(lifecycleEventObserver);
            this.f131EcrQTnpuWeUzy.add(lifecycleEventObserver);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m129EcrQTnpuWeUzy(int i, int i2, Intent intent) {
        String str = (String) this.f115zyhKqkFVOX.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        m131RSAaYb(str, i2, intent, (CallbackAndContract) this.f118oBRSAaY.get(str));
        return true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m130DjtfZs(String str) {
        Integer num;
        if (!this.f113RSAaYb.contains(str) && (num = (Integer) this.f112EcrQTnpuWeUzy.remove(str)) != null) {
            this.f115zyhKqkFVOX.remove(num);
        }
        this.f118oBRSAaY.remove(str);
        if (this.f116jtfZsNJMlC.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f116jtfZsNJMlC.get(str));
            this.f116jtfZsNJMlC.remove(str);
        }
        if (this.f117qkFVOXoBRSAaY.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f117qkFVOXoBRSAaY.getParcelable(str));
            this.f117qkFVOXoBRSAaY.remove(str);
        }
        LifecycleContainer lifecycleContainer = (LifecycleContainer) this.f114ixm.get(str);
        if (lifecycleContainer != null) {
            lifecycleContainer.m140EcrQTnpuWeUzy();
            this.f114ixm.remove(str);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m131RSAaYb(String str, int i, Intent intent, CallbackAndContract callbackAndContract) {
        if (callbackAndContract == null || callbackAndContract.f130zyhKqkFVOX == null || !this.f113RSAaYb.contains(str)) {
            this.f116jtfZsNJMlC.remove(str);
            this.f117qkFVOXoBRSAaY.putParcelable(str, new ActivityResult(i, intent));
        } else {
            callbackAndContract.f130zyhKqkFVOX.mo125zyhKqkFVOX(callbackAndContract.f129EcrQTnpuWeUzy.mo153ixm(i, intent));
            this.f113RSAaYb.remove(str);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ActivityResultLauncher m132fZsNJMl(final String str, LifecycleOwner lifecycleOwner, final ActivityResultContract activityResultContract, final ActivityResultCallback activityResultCallback) {
        Lifecycle lifecycleMo30zyhKqkFVOX = lifecycleOwner.mo30zyhKqkFVOX();
        if (lifecycleMo30zyhKqkFVOX.mo7079EcrQTnpuWeUzy().m7087oBRSAaY(Lifecycle.State.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycleMo30zyhKqkFVOX.mo7079EcrQTnpuWeUzy() + ". LifecycleOwners must call register before they are STARTED.");
        }
        m137YbLdHgwGPDjtfZsN(str);
        LifecycleContainer lifecycleContainer = (LifecycleContainer) this.f114ixm.get(str);
        if (lifecycleContainer == null) {
            lifecycleContainer = new LifecycleContainer(lifecycleMo30zyhKqkFVOX);
        }
        lifecycleContainer.m141zyhKqkFVOX(new LifecycleEventObserver() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.p002lifecycle.LifecycleEventObserver
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo37ixm(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (!Lifecycle.Event.ON_START.equals(event)) {
                    if (Lifecycle.Event.ON_STOP.equals(event)) {
                        ActivityResultRegistry.this.f118oBRSAaY.remove(str);
                        return;
                    } else {
                        if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                            ActivityResultRegistry.this.m130DjtfZs(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.f118oBRSAaY.put(str, new CallbackAndContract(activityResultCallback, activityResultContract));
                if (ActivityResultRegistry.this.f116jtfZsNJMlC.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.f116jtfZsNJMlC.get(str);
                    ActivityResultRegistry.this.f116jtfZsNJMlC.remove(str);
                    activityResultCallback.mo125zyhKqkFVOX(obj);
                }
                ActivityResult activityResult = (ActivityResult) ActivityResultRegistry.this.f117qkFVOXoBRSAaY.getParcelable(str);
                if (activityResult != null) {
                    ActivityResultRegistry.this.f117qkFVOXoBRSAaY.remove(str);
                    activityResultCallback.mo125zyhKqkFVOX(activityResultContract.mo153ixm(activityResult.m121EcrQTnpuWeUzy(), activityResult.m122zyhKqkFVOX()));
                }
            }
        });
        this.f114ixm.put(str, lifecycleContainer);
        return new ActivityResultLauncher<Object>() { // from class: androidx.activity.result.ActivityResultRegistry.2
            @Override // androidx.p000activity.result.ActivityResultLauncher
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public void mo126EcrQTnpuWeUzy(Object obj, ActivityOptionsCompat activityOptionsCompat) throws Exception {
                Integer num = (Integer) ActivityResultRegistry.this.f112EcrQTnpuWeUzy.get(str);
                if (num != null) {
                    ActivityResultRegistry.this.f113RSAaYb.add(str);
                    try {
                        ActivityResultRegistry.this.mo36jtfZsNJMlC(num.intValue(), activityResultContract, obj, activityOptionsCompat);
                        return;
                    } catch (Exception e) {
                        ActivityResultRegistry.this.f113RSAaYb.remove(str);
                        throw e;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + activityResultContract + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }

            @Override // androidx.p000activity.result.ActivityResultLauncher
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo127ixm() {
                ActivityResultRegistry.this.m130DjtfZs(str);
            }
        };
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final ActivityResultLauncher m133lCixm(final String str, final ActivityResultContract activityResultContract, ActivityResultCallback activityResultCallback) {
        m137YbLdHgwGPDjtfZsN(str);
        this.f118oBRSAaY.put(str, new CallbackAndContract(activityResultCallback, activityResultContract));
        if (this.f116jtfZsNJMlC.containsKey(str)) {
            Object obj = this.f116jtfZsNJMlC.get(str);
            this.f116jtfZsNJMlC.remove(str);
            activityResultCallback.mo125zyhKqkFVOX(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f117qkFVOXoBRSAaY.getParcelable(str);
        if (activityResult != null) {
            this.f117qkFVOXoBRSAaY.remove(str);
            activityResultCallback.mo125zyhKqkFVOX(activityResultContract.mo153ixm(activityResult.m121EcrQTnpuWeUzy(), activityResult.m122zyhKqkFVOX()));
        }
        return new ActivityResultLauncher<Object>() { // from class: androidx.activity.result.ActivityResultRegistry.3
            @Override // androidx.p000activity.result.ActivityResultLauncher
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public void mo126EcrQTnpuWeUzy(Object obj2, ActivityOptionsCompat activityOptionsCompat) throws Exception {
                Integer num = (Integer) ActivityResultRegistry.this.f112EcrQTnpuWeUzy.get(str);
                if (num != null) {
                    ActivityResultRegistry.this.f113RSAaYb.add(str);
                    try {
                        ActivityResultRegistry.this.mo36jtfZsNJMlC(num.intValue(), activityResultContract, obj2, activityOptionsCompat);
                        return;
                    } catch (Exception e) {
                        ActivityResultRegistry.this.f113RSAaYb.remove(str);
                        throw e;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + activityResultContract + " and input " + obj2 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }

            @Override // androidx.p000activity.result.ActivityResultLauncher
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo127ixm() {
                ActivityResultRegistry.this.m130DjtfZs(str);
            }
        };
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m134ixm(int i, Object obj) {
        ActivityResultCallback activityResultCallback;
        String str = (String) this.f115zyhKqkFVOX.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        CallbackAndContract callbackAndContract = (CallbackAndContract) this.f118oBRSAaY.get(str);
        if (callbackAndContract == null || (activityResultCallback = callbackAndContract.f130zyhKqkFVOX) == null) {
            this.f117qkFVOXoBRSAaY.remove(str);
            this.f116jtfZsNJMlC.put(str, obj);
            return true;
        }
        if (!this.f113RSAaYb.remove(str)) {
            return true;
        }
        activityResultCallback.mo125zyhKqkFVOX(obj);
        return true;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m135puWeUzyhK(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f112EcrQTnpuWeUzy.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f112EcrQTnpuWeUzy.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f113RSAaYb));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f117qkFVOXoBRSAaY.clone());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m136zyhKqkFVOX(int i, String str) {
        this.f115zyhKqkFVOX.put(Integer.valueOf(i), str);
        this.f112EcrQTnpuWeUzy.put(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m137YbLdHgwGPDjtfZsN(String str) {
        if (((Integer) this.f112EcrQTnpuWeUzy.get(str)) != null) {
            return;
        }
        m136zyhKqkFVOX(m139oBRSAaY(), str);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract void mo36jtfZsNJMlC(int i, ActivityResultContract activityResultContract, Object obj, ActivityOptionsCompat activityOptionsCompat);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m138qkFVOXoBRSAaY(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f113RSAaYb = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f117qkFVOXoBRSAaY.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i = 0; i < stringArrayList.size(); i++) {
            String str = stringArrayList.get(i);
            if (this.f112EcrQTnpuWeUzy.containsKey(str)) {
                Integer num = (Integer) this.f112EcrQTnpuWeUzy.remove(str);
                if (!this.f117qkFVOXoBRSAaY.containsKey(str)) {
                    this.f115zyhKqkFVOX.remove(num);
                }
            }
            m136zyhKqkFVOX(integerArrayList.get(i).intValue(), stringArrayList.get(i));
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m139oBRSAaY() {
        int iMo17008EcrQTnpuWeUzy = AbstractC0186Be.f16545hKqkFVOX.mo17008EcrQTnpuWeUzy(2147418112);
        while (true) {
            int i = iMo17008EcrQTnpuWeUzy + 65536;
            if (!this.f115zyhKqkFVOX.containsKey(Integer.valueOf(i))) {
                return i;
            }
            iMo17008EcrQTnpuWeUzy = AbstractC0186Be.f16545hKqkFVOX.mo17008EcrQTnpuWeUzy(2147418112);
        }
    }
}
