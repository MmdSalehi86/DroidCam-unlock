package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AppInitializer {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static volatile AppInitializer f14766RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Object f14767oBRSAaY = new Object();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f14769ixm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Set f14768EcrQTnpuWeUzy = new HashSet();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f14770zyhKqkFVOX = new HashMap();

    public AppInitializer(Context context) {
        this.f14769ixm = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static AppInitializer m14952oBRSAaY(Context context) {
        if (f14766RSAaYb == null) {
            synchronized (f14767oBRSAaY) {
                try {
                    if (f14766RSAaYb == null) {
                        f14766RSAaYb = new AppInitializer(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14766RSAaYb;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m14953EcrQTnpuWeUzy(Bundle bundle) {
        String string = this.f14769ixm.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (Initializer.class.isAssignableFrom(cls)) {
                            this.f14768EcrQTnpuWeUzy.add(cls);
                        }
                    }
                }
                Iterator it = this.f14768EcrQTnpuWeUzy.iterator();
                while (it.hasNext()) {
                    m14954RSAaYb((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e) {
                throw new StartupException(e);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object m14954RSAaYb(Class cls, Set set) {
        Object objMo6097EcrQTnpuWeUzy;
        if (Trace.m14960RSAaYb()) {
            try {
                Trace.m14962zyhKqkFVOX(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.m14959EcrQTnpuWeUzy();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f14770zyhKqkFVOX.containsKey(cls)) {
            objMo6097EcrQTnpuWeUzy = this.f14770zyhKqkFVOX.get(cls);
        } else {
            set.add(cls);
            try {
                Initializer initializer = (Initializer) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo6100zyhKqkFVOX = initializer.mo6100zyhKqkFVOX();
                if (!listMo6100zyhKqkFVOX.isEmpty()) {
                    for (Class cls2 : listMo6100zyhKqkFVOX) {
                        if (!this.f14770zyhKqkFVOX.containsKey(cls2)) {
                            m14954RSAaYb(cls2, set);
                        }
                    }
                }
                objMo6097EcrQTnpuWeUzy = initializer.mo6097EcrQTnpuWeUzy(this.f14769ixm);
                set.remove(cls);
                this.f14770zyhKqkFVOX.put(cls, objMo6097EcrQTnpuWeUzy);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.m14959EcrQTnpuWeUzy();
        return objMo6097EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Object m14955ixm(Class cls) {
        Object objM14954RSAaYb;
        synchronized (f14767oBRSAaY) {
            try {
                objM14954RSAaYb = this.f14770zyhKqkFVOX.get(cls);
                if (objM14954RSAaYb == null) {
                    objM14954RSAaYb = m14954RSAaYb(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objM14954RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m14956zyhKqkFVOX() {
        try {
            try {
                Trace.m14962zyhKqkFVOX("Startup");
                m14953EcrQTnpuWeUzy(this.f14769ixm.getPackageManager().getProviderInfo(new ComponentName(this.f14769ixm.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                Trace.m14959EcrQTnpuWeUzy();
            } catch (PackageManager.NameNotFoundException e) {
                throw new StartupException(e);
            }
        } catch (Throwable th) {
            Trace.m14959EcrQTnpuWeUzy();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Object m14957jtfZsNJMlC(Class cls) {
        return m14955ixm(cls);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m14958qkFVOXoBRSAaY(Class cls) {
        return this.f14768EcrQTnpuWeUzy.contains(cls);
    }
}
