package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class TaskStackBuilder implements Iterable<Intent> {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f4779EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ArrayList f4780hKqkFVOX = new ArrayList();

    public interface SupportParentable {
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        Intent mo299RSAaYbLdHgwGP();
    }

    public TaskStackBuilder(Context context) {
        this.f4779EcrQTnpuWeUz = context;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static TaskStackBuilder m4010qkFVOXoBRSAaY(Context context) {
        return new TaskStackBuilder(context);
    }

    @Override // java.lang.Iterable
    public Iterator<Intent> iterator() {
        return this.f4780hKqkFVOX.iterator();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m4011DjtfZs() {
        m4013qkFVOXoB(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public TaskStackBuilder m4012RSAaYb(Activity activity) {
        Intent intentMo299RSAaYbLdHgwGP = activity instanceof SupportParentable ? ((SupportParentable) activity).mo299RSAaYbLdHgwGP() : null;
        if (intentMo299RSAaYbLdHgwGP == null) {
            intentMo299RSAaYbLdHgwGP = NavUtils.m3621zyhKqkFVOX(activity);
        }
        if (intentMo299RSAaYbLdHgwGP != null) {
            ComponentName component = intentMo299RSAaYbLdHgwGP.getComponent();
            if (component == null) {
                component = intentMo299RSAaYbLdHgwGP.resolveActivity(this.f4779EcrQTnpuWeUz.getPackageManager());
            }
            m4015jtfZsNJMlC(component);
            m4014ixm(intentMo299RSAaYbLdHgwGP);
        }
        return this;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m4013qkFVOXoB(Bundle bundle) {
        if (this.f4780hKqkFVOX.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f4780hKqkFVOX.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (ContextCompat.m4024DjtfZs(this.f4779EcrQTnpuWeUz, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f4779EcrQTnpuWeUz.startActivity(intent);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TaskStackBuilder m4014ixm(Intent intent) {
        this.f4780hKqkFVOX.add(intent);
        return this;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TaskStackBuilder m4015jtfZsNJMlC(ComponentName componentName) {
        int size = this.f4780hKqkFVOX.size();
        try {
            Intent intentM3618EcrQTnpuWeUzy = NavUtils.m3618EcrQTnpuWeUzy(this.f4779EcrQTnpuWeUz, componentName);
            while (intentM3618EcrQTnpuWeUzy != null) {
                this.f4780hKqkFVOX.add(size, intentM3618EcrQTnpuWeUzy);
                intentM3618EcrQTnpuWeUzy = NavUtils.m3618EcrQTnpuWeUzy(this.f4779EcrQTnpuWeUz, intentM3618EcrQTnpuWeUzy.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }
}
