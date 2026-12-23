package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
class FragmentLifecycleCallbacksDispatcher {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final FragmentManager f6522EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CopyOnWriteArrayList f6523zyhKqkFVOX = new CopyOnWriteArrayList();

    public static final class FragmentLifecycleCallbacksHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f6524EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final FragmentManager.FragmentLifecycleCallbacks f6525zyhKqkFVOX;

        public FragmentLifecycleCallbacksHolder(FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z) {
            this.f6525zyhKqkFVOX = fragmentLifecycleCallbacks;
            this.f6524EcrQTnpuWeUzy = z;
        }
    }

    public FragmentLifecycleCallbacksDispatcher(FragmentManager fragmentManager) {
        this.f6522EcrQTnpuWeUzy = fragmentManager;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m6658EcrQTnpuWeUzy(Fragment fragment, boolean z) {
        Context contextM6654RSAaYbLdHgwGP = this.f6522EcrQTnpuWeUzy.m6707LdHgwGPDj().m6654RSAaYbLdHgwGP();
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6658EcrQTnpuWeUzy(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6811EcrQTnpuWeUzy(this.f6522EcrQTnpuWeUzy, fragment, contextM6654RSAaYbLdHgwGP);
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m6659DjtfZs(Fragment fragment, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6659DjtfZs(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6812DjtfZs(this.f6522EcrQTnpuWeUzy, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m6660RSAaYb(Fragment fragment, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6660RSAaYb(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6813RSAaYb(this.f6522EcrQTnpuWeUzy, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m6661fZsNJMl(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6661fZsNJMl(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6814fZsNJMl(this.f6522EcrQTnpuWeUzy, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m6662EcrQTnpuWeU(FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        synchronized (this.f6523zyhKqkFVOX) {
            try {
                int size = this.f6523zyhKqkFVOX.size();
                for (int i = 0; i < size; i++) {
                    if (((FragmentLifecycleCallbacksHolder) this.f6523zyhKqkFVOX.get(i)).f6525zyhKqkFVOX == fragmentLifecycleCallbacks) {
                        this.f6523zyhKqkFVOX.remove(i);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m6663lCixm(Fragment fragment, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6663lCixm(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6815lCixm(this.f6522EcrQTnpuWeUzy, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m6664RSAaYbLdHgwGP(FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z) {
        this.f6523zyhKqkFVOX.add(new FragmentLifecycleCallbacksHolder(fragmentLifecycleCallbacks, z));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m6665qkFVOXoB(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6665qkFVOXoB(fragment, view, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.mo6816qkFVOXoB(this.f6522EcrQTnpuWeUzy, fragment, view, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m6666ixm(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6666ixm(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6817ixm(this.f6522EcrQTnpuWeUzy, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m6667puWeUzyhK(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6667puWeUzyhK(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6818puWeUzyhK(this.f6522EcrQTnpuWeUzy, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m6668zyhKqkFVOX(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6668zyhKqkFVOX(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6819zyhKqkFVOX(this.f6522EcrQTnpuWeUzy, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m6669YbLdHgwGPDjtfZsN(Fragment fragment, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6669YbLdHgwGPDjtfZsN(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6820YbLdHgwGPDjtfZsN(this.f6522EcrQTnpuWeUzy, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m6670zyhKq(Fragment fragment, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6670zyhKq(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6821zyhKq(this.f6522EcrQTnpuWeUzy, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m6671jtfZsNJMlC(Fragment fragment, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6671jtfZsNJMlC(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6822jtfZsNJMlC(this.f6522EcrQTnpuWeUzy, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m6672qkFVOXoBRSAaY(Fragment fragment, boolean z) {
        Context contextM6654RSAaYbLdHgwGP = this.f6522EcrQTnpuWeUzy.m6707LdHgwGPDj().m6654RSAaYbLdHgwGP();
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6672qkFVOXoBRSAaY(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6823qkFVOXoBRSAaY(this.f6522EcrQTnpuWeUzy, fragment, contextM6654RSAaYbLdHgwGP);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m6673oBRSAaY(Fragment fragment, boolean z) {
        Fragment fragmentM6721puWeUzyh = this.f6522EcrQTnpuWeUzy.m6721puWeUzyh();
        if (fragmentM6721puWeUzyh != null) {
            fragmentM6721puWeUzyh.m6542Cixm().m6776Cixm().m6673oBRSAaY(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f6523zyhKqkFVOX) {
            if (!z || fragmentLifecycleCallbacksHolder.f6524EcrQTnpuWeUzy) {
                fragmentLifecycleCallbacksHolder.f6525zyhKqkFVOX.m6824oBRSAaY(this.f6522EcrQTnpuWeUzy, fragment);
            }
        }
    }
}
