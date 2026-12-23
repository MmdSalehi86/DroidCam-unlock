package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.LocusId;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.R;
import androidx.core.content.ContextCompat;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.text.BidiFormatter;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.dev47apps.obsdroidcam.AbstractC1200sa;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NotificationCompat {

    public static class Action {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public IconCompat f4580EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f4581DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final RemoteInput[] f4582RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public CharSequence f4583fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f4584lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final RemoteInput[] f4585ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final boolean f4586puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Bundle f4587zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public PendingIntent f4588YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f4589jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f4590qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f4591oBRSAaY;

        public static final class Builder {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public final CharSequence f4592EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public boolean f4593RSAaYb;

            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
            public boolean f4594fZsNJMl;

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public boolean f4595lCixm;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public final PendingIntent f4596ixm;

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public boolean f4597puWeUzyhK;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final IconCompat f4598zyhKqkFVOX;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public ArrayList f4599jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public int f4600qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public final Bundle f4601oBRSAaY;

            public static class Api20Impl {
                private Api20Impl() {
                }

                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                public static android.app.RemoteInput[] m3676EcrQTnpuWeUzy(Notification.Action action) {
                    return action.getRemoteInputs();
                }

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public static Bundle m3677zyhKqkFVOX(Notification.Action action) {
                    return action.getExtras();
                }
            }

            public static class Api23Impl {
                private Api23Impl() {
                }

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public static Icon m3678zyhKqkFVOX(Notification.Action action) {
                    return action.getIcon();
                }
            }

            public static class Api24Impl {
                private Api24Impl() {
                }

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public static boolean m3679zyhKqkFVOX(Notification.Action action) {
                    return action.getAllowGeneratedReplies();
                }
            }

            public static class Api28Impl {
                private Api28Impl() {
                }

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public static int m3680zyhKqkFVOX(Notification.Action action) {
                    return action.getSemanticAction();
                }
            }

            public static class Api29Impl {
                private Api29Impl() {
                }

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public static boolean m3681zyhKqkFVOX(Notification.Action action) {
                    return action.isContextual();
                }
            }

            public static class Api31Impl {
                private Api31Impl() {
                }

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public static boolean m3682zyhKqkFVOX(Notification.Action action) {
                    return action.isAuthenticationRequired();
                }
            }

            public Builder(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public final void m3674EcrQTnpuWeUzy() {
                if (this.f4595lCixm && this.f4596ixm == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Action m3675zyhKqkFVOX() {
                m3674EcrQTnpuWeUzy();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = this.f4599jtfZsNJMlC;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList3.get(i);
                        i++;
                        RemoteInput remoteInput = (RemoteInput) obj;
                        if (remoteInput.m3981fZsNJMl()) {
                            arrayList.add(remoteInput);
                        } else {
                            arrayList2.add(remoteInput);
                        }
                    }
                }
                return new Action(this.f4598zyhKqkFVOX, this.f4592EcrQTnpuWeUzy, this.f4596ixm, this.f4601oBRSAaY, arrayList2.isEmpty() ? null : (RemoteInput[]) arrayList2.toArray(new RemoteInput[arrayList2.size()]), arrayList.isEmpty() ? null : (RemoteInput[]) arrayList.toArray(new RemoteInput[arrayList.size()]), this.f4593RSAaYb, this.f4600qkFVOXoBRSAaY, this.f4597puWeUzyhK, this.f4595lCixm, this.f4594fZsNJMl);
            }

            public Builder(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, boolean z, int i, boolean z2, boolean z3, boolean z4) {
                this.f4593RSAaYb = true;
                this.f4597puWeUzyhK = true;
                this.f4598zyhKqkFVOX = iconCompat;
                this.f4592EcrQTnpuWeUzy = Builder.m3729fZsNJMl(charSequence);
                this.f4596ixm = pendingIntent;
                this.f4601oBRSAaY = bundle;
                this.f4599jtfZsNJMlC = remoteInputArr == null ? null : new ArrayList(Arrays.asList(remoteInputArr));
                this.f4593RSAaYb = z;
                this.f4600qkFVOXoBRSAaY = i;
                this.f4597puWeUzyhK = z2;
                this.f4595lCixm = z3;
                this.f4594fZsNJMl = z4;
            }
        }

        public interface Extender {
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface SemanticAction {
        }

        public static final class WearableExtender implements Extender {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public CharSequence f4602EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public CharSequence f4603RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public CharSequence f4604ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int f4605zyhKqkFVOX = 1;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public WearableExtender clone() {
                WearableExtender wearableExtender = new WearableExtender();
                wearableExtender.f4605zyhKqkFVOX = this.f4605zyhKqkFVOX;
                wearableExtender.f4602EcrQTnpuWeUzy = this.f4602EcrQTnpuWeUzy;
                wearableExtender.f4604ixm = this.f4604ixm;
                wearableExtender.f4603RSAaYb = this.f4603RSAaYb;
                return wearableExtender;
            }
        }

        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.m4366YbLdHgwGPDjtfZsN(null, "", i) : null, charSequence, pendingIntent);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m3664EcrQTnpuWeUzy() {
            return this.f4591oBRSAaY;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public IconCompat m3665RSAaYb() {
            int i;
            if (this.f4580EcrQTnpuWeUzy == null && (i = this.f4584lCixm) != 0) {
                this.f4580EcrQTnpuWeUzy = IconCompat.m4366YbLdHgwGPDjtfZsN(null, "", i);
            }
            return this.f4580EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean m3666fZsNJMl() {
            return this.f4586puWeUzyhK;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean m3667lCixm() {
            return this.f4581DjtfZs;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Bundle m3668ixm() {
            return this.f4587zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public CharSequence m3669puWeUzyhK() {
            return this.f4583fZsNJMl;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public PendingIntent m3670zyhKqkFVOX() {
            return this.f4588YbLdHgwGPDjtfZsN;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m3671jtfZsNJMlC() {
            return this.f4590qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean m3672qkFVOXoBRSAaY() {
            return this.f4589jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public RemoteInput[] m3673oBRSAaY() {
            return this.f4585ixm;
        }

        public Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (RemoteInput[]) null, (RemoteInput[]) null, true, 0, true, false, false);
        }

        public Action(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
            this(i != 0 ? IconCompat.m4366YbLdHgwGPDjtfZsN(null, "", i) : null, charSequence, pendingIntent, bundle, remoteInputArr, remoteInputArr2, z, i2, z2, z3, z4);
        }

        public Action(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, RemoteInput[] remoteInputArr, RemoteInput[] remoteInputArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
            this.f4589jtfZsNJMlC = true;
            this.f4580EcrQTnpuWeUzy = iconCompat;
            if (iconCompat != null && iconCompat.m4372EcrQTnpuWeU() == 2) {
                this.f4584lCixm = iconCompat.m4376qkFVOXoB();
            }
            this.f4583fZsNJMl = Builder.m3729fZsNJMl(charSequence);
            this.f4588YbLdHgwGPDjtfZsN = pendingIntent;
            this.f4587zyhKqkFVOX = bundle == null ? new Bundle() : bundle;
            this.f4585ixm = remoteInputArr;
            this.f4582RSAaYb = remoteInputArr2;
            this.f4591oBRSAaY = z;
            this.f4590qkFVOXoBRSAaY = i;
            this.f4589jtfZsNJMlC = z2;
            this.f4586puWeUzyhK = z3;
            this.f4581DjtfZs = z4;
        }
    }

    public static class Api20Impl {
        private Api20Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static CharSequence[] m3684EcrQTnpuWeUzy(android.app.RemoteInput remoteInput) {
            return remoteInput.getChoices();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Bundle m3685RSAaYb(android.app.RemoteInput remoteInput) {
            return remoteInput.getExtras();
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static String m3686lCixm(Notification notification) {
            return notification.getSortKey();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Bundle m3687ixm(Notification.Action action) {
            return action.getExtras();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static String m3688puWeUzyhK(android.app.RemoteInput remoteInput) {
            return remoteInput.getResultKey();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m3689zyhKqkFVOX(android.app.RemoteInput remoteInput) {
            return remoteInput.getAllowFreeFormInput();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static CharSequence m3690jtfZsNJMlC(android.app.RemoteInput remoteInput) {
            return remoteInput.getLabel();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static android.app.RemoteInput[] m3691qkFVOXoBRSAaY(Notification.Action action) {
            return action.getRemoteInputs();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static String m3692oBRSAaY(Notification notification) {
            return notification.getGroup();
        }
    }

    public static class Api23Impl {
        private Api23Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Icon m3693zyhKqkFVOX(Notification.Action action) {
            return action.getIcon();
        }
    }

    public static class Api24Impl {
        private Api24Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m3694zyhKqkFVOX(Notification.Action action) {
            return action.getAllowGeneratedReplies();
        }
    }

    public static class Api26Impl {
        private Api26Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static String m3695EcrQTnpuWeUzy(Notification notification) {
            return notification.getChannelId();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static CharSequence m3696RSAaYb(Notification notification) {
            return notification.getSettingsText();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static int m3697ixm(Notification notification) {
            return notification.getGroupAlertBehavior();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m3698zyhKqkFVOX(Notification notification) {
            return notification.getBadgeIconType();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static long m3699jtfZsNJMlC(Notification notification) {
            return notification.getTimeoutAfter();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static String m3700oBRSAaY(Notification notification) {
            return notification.getShortcutId();
        }
    }

    public static class Api28Impl {
        private Api28Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m3701zyhKqkFVOX(Notification.Action action) {
            return action.getSemanticAction();
        }
    }

    public static class Api29Impl {
        private Api29Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.BubbleMetadata m3702EcrQTnpuWeUzy(Notification notification) {
            return notification.getBubbleMetadata();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static LocusId m3703RSAaYb(Notification notification) {
            return notification.getLocusId();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static int m3704ixm(android.app.RemoteInput remoteInput) {
            return remoteInput.getEditChoicesBeforeSending();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m3705zyhKqkFVOX(Notification notification) {
            return notification.getAllowSystemGeneratedContextualActions();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static boolean m3706oBRSAaY(Notification.Action action) {
            return action.isContextual();
        }
    }

    public static class Api31Impl {
        private Api31Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m3707zyhKqkFVOX(Notification.Action action) {
            return action.isAuthenticationRequired();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface BadgeIconType {
    }

    public static class BigPictureStyle extends Style {

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f4606lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public CharSequence f4607puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public IconCompat f4608jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean f4609qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public IconCompat f4610oBRSAaY;

        public static class Api23Impl {
            private Api23Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static void m3712zyhKqkFVOX(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        public static class Api31Impl {
            private Api31Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static void m3713EcrQTnpuWeUzy(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static void m3714ixm(Notification.BigPictureStyle bigPictureStyle, boolean z) {
                bigPictureStyle.showBigPictureWhenCollapsed(z);
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static void m3715zyhKqkFVOX(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo3708EcrQTnpuWeUzy(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX()).setBigContentTitle(this.f4692EcrQTnpuWeUzy);
            IconCompat iconCompat = this.f4610oBRSAaY;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    Api31Impl.m3715zyhKqkFVOX(bigContentTitle, this.f4610oBRSAaY.m4380AaYbLdHgwGPDjtfZ(notificationBuilderWithBuilderAccessor instanceof NotificationCompatBuilder ? ((NotificationCompatBuilder) notificationBuilderWithBuilderAccessor).m3862jtfZsNJMlC() : null));
                } else if (iconCompat.m4372EcrQTnpuWeU() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f4610oBRSAaY.m4371DjtfZs());
                }
            }
            if (this.f4609qkFVOXoBRSAaY) {
                if (this.f4608jtfZsNJMlC == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    Api23Impl.m3712zyhKqkFVOX(bigContentTitle, this.f4608jtfZsNJMlC.m4380AaYbLdHgwGPDjtfZ(notificationBuilderWithBuilderAccessor instanceof NotificationCompatBuilder ? ((NotificationCompatBuilder) notificationBuilderWithBuilderAccessor).m3862jtfZsNJMlC() : null));
                }
            }
            if (this.f4693RSAaYb) {
                bigContentTitle.setSummaryText(this.f4694ixm);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                Api31Impl.m3714ixm(bigContentTitle, this.f4606lCixm);
                Api31Impl.m3713EcrQTnpuWeUzy(bigContentTitle, this.f4607puWeUzyhK);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public String mo3709YbLdHgwGPDjtfZsN() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public BigPictureStyle m3710OXoBRSAaYbL(Bitmap bitmap) {
            this.f4610oBRSAaY = bitmap == null ? null : IconCompat.m4368qkFVOXoBRSAaY(bitmap);
            return this;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public BigPictureStyle m3711zyhKqkFVOX(Bitmap bitmap) {
            this.f4608jtfZsNJMlC = bitmap == null ? null : IconCompat.m4368qkFVOXoBRSAaY(bitmap);
            this.f4609qkFVOXoBRSAaY = true;
            return this;
        }
    }

    public static class BigTextStyle extends Style {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public CharSequence f4611oBRSAaY;

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo3708EcrQTnpuWeUzy(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX()).setBigContentTitle(this.f4692EcrQTnpuWeUzy).bigText(this.f4611oBRSAaY);
            if (this.f4693RSAaYb) {
                bigTextStyleBigText.setSummaryText(this.f4694ixm);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo3716zyhKqkFVOX(Bundle bundle) {
            super.mo3716zyhKqkFVOX(bundle);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public String mo3709YbLdHgwGPDjtfZsN() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public BigTextStyle m3717zyhKqkFVOX(CharSequence charSequence) {
            this.f4611oBRSAaY = Builder.m3729fZsNJMl(charSequence);
            return this;
        }
    }

    public static final class BubbleMetadata {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public PendingIntent f4612EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f4613RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public IconCompat f4614ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public PendingIntent f4615zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f4616jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public String f4617qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4618oBRSAaY;

        public static class Api29Impl {
            private Api29Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.BubbleMetadata m3727zyhKqkFVOX(BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.m3724jtfZsNJMlC() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(bubbleMetadata.m3726oBRSAaY().m4374sNJMlCixm()).setIntent(bubbleMetadata.m3724jtfZsNJMlC()).setDeleteIntent(bubbleMetadata.m3719EcrQTnpuWeUzy()).setAutoExpandBubble(bubbleMetadata.m3723zyhKqkFVOX()).setSuppressNotification(bubbleMetadata.m3722puWeUzyhK());
                if (bubbleMetadata.m3721ixm() != 0) {
                    suppressNotification.setDesiredHeight(bubbleMetadata.m3721ixm());
                }
                if (bubbleMetadata.m3720RSAaYb() != 0) {
                    suppressNotification.setDesiredHeightResId(bubbleMetadata.m3720RSAaYb());
                }
                return suppressNotification.build();
            }
        }

        public static class Api30Impl {
            private Api30Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.BubbleMetadata m3728zyhKqkFVOX(BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder builder = bubbleMetadata.m3725qkFVOXoBRSAaY() != null ? new Notification.BubbleMetadata.Builder(bubbleMetadata.m3725qkFVOXoBRSAaY()) : new Notification.BubbleMetadata.Builder(bubbleMetadata.m3724jtfZsNJMlC(), bubbleMetadata.m3726oBRSAaY().m4374sNJMlCixm());
                builder.setDeleteIntent(bubbleMetadata.m3719EcrQTnpuWeUzy()).setAutoExpandBubble(bubbleMetadata.m3723zyhKqkFVOX()).setSuppressNotification(bubbleMetadata.m3722puWeUzyhK());
                if (bubbleMetadata.m3721ixm() != 0) {
                    builder.setDesiredHeight(bubbleMetadata.m3721ixm());
                }
                if (bubbleMetadata.m3720RSAaYb() != 0) {
                    builder.setDesiredHeightResId(bubbleMetadata.m3720RSAaYb());
                }
                return builder.build();
            }
        }

        public static final class Builder {
            @Deprecated
            public Builder() {
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static Notification.BubbleMetadata m3718lCixm(BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                return Api30Impl.m3728zyhKqkFVOX(bubbleMetadata);
            }
            if (i == 29) {
                return Api29Impl.m3727zyhKqkFVOX(bubbleMetadata);
            }
            return null;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public PendingIntent m3719EcrQTnpuWeUzy() {
            return this.f4612EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m3720RSAaYb() {
            return this.f4618oBRSAaY;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m3721ixm() {
            return this.f4613RSAaYb;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean m3722puWeUzyhK() {
            return (this.f4616jtfZsNJMlC & 2) != 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m3723zyhKqkFVOX() {
            return (this.f4616jtfZsNJMlC & 1) != 0;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public PendingIntent m3724jtfZsNJMlC() {
            return this.f4615zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public String m3725qkFVOXoBRSAaY() {
            return this.f4617qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public IconCompat m3726oBRSAaY() {
            return this.f4614ixm;
        }
    }

    public static class CallStyle extends Style {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Integer f4669DjtfZs;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f4670fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public PendingIntent f4671lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public IconCompat f4672qkFVOXoB;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public PendingIntent f4673puWeUzyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Integer f4674YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public CharSequence f4675zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Person f4676jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public PendingIntent f4677qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4678oBRSAaY;

        public static class Api20Impl {
            private Api20Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Notification.Action.Builder m3771EcrQTnpuWeUzy(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
                return builder.addRemoteInput(remoteInput);
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public static Notification.Action.Builder m3772RSAaYb(int i, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(i, charSequence, pendingIntent);
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static Notification.Action m3773ixm(Notification.Action.Builder builder) {
                return builder.build();
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Action.Builder m3774zyhKqkFVOX(Notification.Action.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }
        }

        public static class Api21Impl {
            private Api21Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Notification.Builder m3775EcrQTnpuWeUzy(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Builder m3776zyhKqkFVOX(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }
        }

        public static class Api23Impl {
            private Api23Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Notification.Action.Builder m3777EcrQTnpuWeUzy(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static void m3778ixm(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Parcelable m3779zyhKqkFVOX(Icon icon) {
                return icon;
            }
        }

        public static class Api24Impl {
            private Api24Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Action.Builder m3780zyhKqkFVOX(Notification.Action.Builder builder, boolean z) {
                return builder.setAllowGeneratedReplies(z);
            }
        }

        public static class Api28Impl {
            private Api28Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Parcelable m3781EcrQTnpuWeUzy(android.app.Person person) {
                return person;
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Builder m3782zyhKqkFVOX(Notification.Builder builder, android.app.Person person) {
                return builder.addPerson(person);
            }
        }

        public static class Api31Impl {
            private Api31Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Notification.CallStyle m3783EcrQTnpuWeUzy(android.app.Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public static Notification.CallStyle m3784RSAaYb(Notification.CallStyle callStyle, int i) {
                return callStyle.setAnswerButtonColorHint(i);
            }

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public static Notification.CallStyle m3785lCixm(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static Notification.CallStyle m3786ixm(android.app.Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public static Notification.CallStyle m3787puWeUzyhK(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.CallStyle m3788zyhKqkFVOX(android.app.Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public static Notification.CallStyle m3789jtfZsNJMlC(Notification.CallStyle callStyle, int i) {
                return callStyle.setDeclineButtonColorHint(i);
            }

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public static Notification.CallStyle m3790qkFVOXoBRSAaY(Notification.CallStyle callStyle, boolean z) {
                return callStyle.setIsVideo(z);
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public static Notification.Action.Builder m3791oBRSAaY(Notification.Action.Builder builder, boolean z) {
                return builder.setAuthenticationRequired(z);
            }
        }

        @Retention(RetentionPolicy.SOURCE)
        public @interface CallType {
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public final Action m3765lCixm() {
            int i = R.drawable.ic_call_answer_video;
            int i2 = R.drawable.ic_call_answer;
            PendingIntent pendingIntent = this.f4677qkFVOXoBRSAaY;
            if (pendingIntent == null) {
                return null;
            }
            boolean z = this.f4670fZsNJMl;
            return m3767ixm(z ? i : i2, z ? R.string.call_notification_answer_video_action : R.string.call_notification_answer_action, this.f4674YbLdHgwGPDjtfZsN, R.color.call_notification_answer_color, pendingIntent);
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final boolean m3766DjtfZsNJMl(Action action) {
            return action != null && action.m3668ixm().getBoolean("key_action_priority");
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final Action m3767ixm(int i, int i2, Integer num, int i3, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(ContextCompat.m4029ixm(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX, i3));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getResources().getString(i2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            Action actionM3675zyhKqkFVOX = new Action.Builder(IconCompat.m4361fZsNJMl(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX, i), spannableStringBuilder, pendingIntent).m3675zyhKqkFVOX();
            actionM3675zyhKqkFVOX.m3668ixm().putBoolean("key_action_priority", true);
            return actionM3675zyhKqkFVOX;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public String mo3709YbLdHgwGPDjtfZsN() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public final Action m3768xm() {
            int i = R.drawable.ic_call_decline;
            PendingIntent pendingIntent = this.f4673puWeUzyhK;
            return pendingIntent == null ? m3767ixm(i, R.string.call_notification_hang_up_action, this.f4669DjtfZs, R.color.call_notification_decline_color, this.f4671lCixm) : m3767ixm(i, R.string.call_notification_decline_action, this.f4669DjtfZs, R.color.call_notification_decline_color, pendingIntent);
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final String m3769OXoBRSAaYbL() {
            int i = this.f4678oBRSAaY;
            if (i == 1) {
                return this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getResources().getString(R.string.call_notification_incoming_text);
            }
            if (i == 2) {
                return this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getResources().getString(R.string.call_notification_ongoing_text);
            }
            if (i != 3) {
                return null;
            }
            return this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getResources().getString(R.string.call_notification_screening_text);
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public ArrayList m3770zyhKqkFVOX() {
            Action actionM3768xm = m3768xm();
            Action actionM3765lCixm = m3765lCixm();
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(actionM3768xm);
            ArrayList arrayList2 = this.f4695zyhKqkFVOX.f4619EcrQTnpuWeUzy;
            int i = 2;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    Action action = (Action) obj;
                    if (action.m3666fZsNJMl()) {
                        arrayList.add(action);
                    } else if (!m3766DjtfZsNJMl(action) && i > 1) {
                        arrayList.add(action);
                        i--;
                    }
                    if (actionM3765lCixm != null && i == 1) {
                        arrayList.add(actionM3765lCixm);
                        i--;
                    }
                }
            }
            if (actionM3765lCixm != null && i >= 1) {
                arrayList.add(actionM3765lCixm);
            }
            return arrayList;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo3708EcrQTnpuWeUzy(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            int i = Build.VERSION.SDK_INT;
            CharSequence charSequenceM3769OXoBRSAaYbL = null;
            callStyleM3788zyhKqkFVOX = null;
            Notification.CallStyle callStyleM3788zyhKqkFVOX = null;
            charSequenceM3769OXoBRSAaYbL = null;
            if (i < 31) {
                Notification.Builder builderMo3624zyhKqkFVOX = notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX();
                Person person = this.f4676jtfZsNJMlC;
                builderMo3624zyhKqkFVOX.setContentTitle(person != null ? person.m3951ixm() : null);
                Bundle bundle = this.f4695zyhKqkFVOX.f4634zyhKqkFVO;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceM3769OXoBRSAaYbL = this.f4695zyhKqkFVOX.f4634zyhKqkFVO.getCharSequence("android.text");
                }
                if (charSequenceM3769OXoBRSAaYbL == null) {
                    charSequenceM3769OXoBRSAaYbL = m3769OXoBRSAaYbL();
                }
                builderMo3624zyhKqkFVOX.setContentText(charSequenceM3769OXoBRSAaYbL);
                Person person2 = this.f4676jtfZsNJMlC;
                if (person2 != null) {
                    if (person2.m3953zyhKqkFVOX() != null) {
                        Api23Impl.m3778ixm(builderMo3624zyhKqkFVOX, this.f4676jtfZsNJMlC.m3953zyhKqkFVOX().m4380AaYbLdHgwGPDjtfZ(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX));
                    }
                    if (i >= 28) {
                        Api28Impl.m3782zyhKqkFVOX(builderMo3624zyhKqkFVOX, this.f4676jtfZsNJMlC.m3952puWeUzyhK());
                    } else {
                        Api21Impl.m3776zyhKqkFVOX(builderMo3624zyhKqkFVOX, this.f4676jtfZsNJMlC.m3949RSAaYb());
                    }
                }
                Api21Impl.m3775EcrQTnpuWeUzy(builderMo3624zyhKqkFVOX, NucPvexsjct.ZdaVCnR);
                return;
            }
            int i2 = this.f4678oBRSAaY;
            if (i2 == 1) {
                callStyleM3788zyhKqkFVOX = Api31Impl.m3788zyhKqkFVOX(this.f4676jtfZsNJMlC.m3952puWeUzyhK(), this.f4673puWeUzyhK, this.f4677qkFVOXoBRSAaY);
            } else if (i2 == 2) {
                callStyleM3788zyhKqkFVOX = Api31Impl.m3783EcrQTnpuWeUzy(this.f4676jtfZsNJMlC.m3952puWeUzyhK(), this.f4671lCixm);
            } else if (i2 == 3) {
                callStyleM3788zyhKqkFVOX = Api31Impl.m3786ixm(this.f4676jtfZsNJMlC.m3952puWeUzyhK(), this.f4671lCixm, this.f4677qkFVOXoBRSAaY);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f4678oBRSAaY));
            }
            if (callStyleM3788zyhKqkFVOX != null) {
                callStyleM3788zyhKqkFVOX.setBuilder(notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX());
                Integer num = this.f4674YbLdHgwGPDjtfZsN;
                if (num != null) {
                    Api31Impl.m3784RSAaYb(callStyleM3788zyhKqkFVOX, num.intValue());
                }
                Integer num2 = this.f4669DjtfZs;
                if (num2 != null) {
                    Api31Impl.m3789jtfZsNJMlC(callStyleM3788zyhKqkFVOX, num2.intValue());
                }
                Api31Impl.m3785lCixm(callStyleM3788zyhKqkFVOX, this.f4675zyhKq);
                IconCompat iconCompat = this.f4672qkFVOXoB;
                if (iconCompat != null) {
                    Api31Impl.m3787puWeUzyhK(callStyleM3788zyhKqkFVOX, iconCompat.m4380AaYbLdHgwGPDjtfZ(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX));
                }
                Api31Impl.m3790qkFVOXoBRSAaY(callStyleM3788zyhKqkFVOX, this.f4670fZsNJMl);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo3716zyhKqkFVOX(Bundle bundle) {
            super.mo3716zyhKqkFVOX(bundle);
            bundle.putInt("android.callType", this.f4678oBRSAaY);
            bundle.putBoolean("android.callIsVideo", this.f4670fZsNJMl);
            Person person = this.f4676jtfZsNJMlC;
            if (person != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("android.callPerson", Api28Impl.m3781EcrQTnpuWeUzy(person.m3952puWeUzyhK()));
                } else {
                    bundle.putParcelable("android.callPersonCompat", person.m3950lCixm());
                }
            }
            IconCompat iconCompat = this.f4672qkFVOXoB;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", Api23Impl.m3779zyhKqkFVOX(iconCompat.m4380AaYbLdHgwGPDjtfZ(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX)));
            }
            bundle.putCharSequence("android.verificationText", this.f4675zyhKq);
            bundle.putParcelable("android.answerIntent", this.f4677qkFVOXoBRSAaY);
            bundle.putParcelable(xcsxTCsNzokgj.WCjjLwJONzYUsU, this.f4673puWeUzyhK);
            bundle.putParcelable("android.hangUpIntent", this.f4671lCixm);
            Integer num = this.f4674YbLdHgwGPDjtfZsN;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f4669DjtfZs;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }
    }

    public static final class CarExtender implements Extender {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f4679zyhKqkFVOX = 0;

        public static class Api20Impl {
            private Api20Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static android.app.RemoteInput m3792EcrQTnpuWeUzy(android.app.RemoteInput.Builder builder) {
                return builder.build();
            }

            /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
            public static android.app.RemoteInput.Builder m3793DjtfZs(android.app.RemoteInput.Builder builder, CharSequence charSequence) {
                return builder.setLabel(charSequence);
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public static android.app.RemoteInput.Builder m3794RSAaYb(String str) {
                return new android.app.RemoteInput.Builder(str);
            }

            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
            public static android.app.RemoteInput.Builder m3795fZsNJMl(android.app.RemoteInput.Builder builder, boolean z) {
                return builder.setAllowFreeFormInput(z);
            }

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public static String m3796lCixm(android.app.RemoteInput remoteInput) {
                return remoteInput.getResultKey();
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static Parcelable m3797ixm(android.app.RemoteInput remoteInput) {
                return remoteInput;
            }

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public static CharSequence m3798puWeUzyhK(android.app.RemoteInput remoteInput) {
                return remoteInput.getLabel();
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static android.app.RemoteInput.Builder m3799zyhKqkFVOX(android.app.RemoteInput.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
            public static android.app.RemoteInput.Builder m3800YbLdHgwGPDjtfZsN(android.app.RemoteInput.Builder builder, CharSequence[] charSequenceArr) {
                return builder.setChoices(charSequenceArr);
            }

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public static CharSequence[] m3801jtfZsNJMlC(android.app.RemoteInput remoteInput) {
                return remoteInput.getChoices();
            }

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public static Bundle m3802qkFVOXoBRSAaY(android.app.RemoteInput remoteInput) {
                return remoteInput.getExtras();
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public static boolean m3803oBRSAaY(android.app.RemoteInput remoteInput) {
                return remoteInput.getAllowFreeFormInput();
            }
        }

        public static class Api29Impl {
            private Api29Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static int m3804zyhKqkFVOX(android.app.RemoteInput remoteInput) {
                return remoteInput.getEditChoicesBeforeSending();
            }
        }

        @Deprecated
        public static class UnreadConversation {

            public static class Builder {
            }
        }
    }

    public static class DecoratedCustomViewStyle extends Style {

        public static class Api24Impl {
            private Api24Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Style m3811zyhKqkFVOX() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public static List m3805DjtfZsNJMl(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Action action = (Action) it.next();
                if (!action.m3666fZsNJMl()) {
                    arrayList.add(action);
                }
            }
            return arrayList;
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo3708EcrQTnpuWeUzy(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX().setStyle(Api24Impl.m3811zyhKqkFVOX());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public RemoteViews mo3806RSAaYbLdHgwGP(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsM3749qkFVOXoBRSAaY = this.f4695zyhKqkFVOX.m3749qkFVOXoBRSAaY();
            RemoteViews remoteViewsM3752oBRSAaY = remoteViewsM3749qkFVOXoBRSAaY != null ? remoteViewsM3749qkFVOXoBRSAaY : this.f4695zyhKqkFVOX.m3752oBRSAaY();
            if (remoteViewsM3749qkFVOXoBRSAaY == null) {
                return null;
            }
            return m3810zyhKqkFVOX(remoteViewsM3752oBRSAaY, true);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public RemoteViews mo3807qkFVOXoB(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsM3741ixm = this.f4695zyhKqkFVOX.m3741ixm();
            if (remoteViewsM3741ixm == null) {
                remoteViewsM3741ixm = this.f4695zyhKqkFVOX.m3752oBRSAaY();
            }
            if (remoteViewsM3741ixm == null) {
                return null;
            }
            return m3810zyhKqkFVOX(remoteViewsM3741ixm, true);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public String mo3709YbLdHgwGPDjtfZsN() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public RemoteViews mo3808zyhKq(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            if (Build.VERSION.SDK_INT < 24 && this.f4695zyhKqkFVOX.m3752oBRSAaY() != null) {
                return m3810zyhKqkFVOX(this.f4695zyhKqkFVOX.m3752oBRSAaY(), false);
            }
            return null;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final RemoteViews m3809OXoBRSAaYbL(Action action) {
            boolean z = action.f4588YbLdHgwGPDjtfZsN == null;
            RemoteViews remoteViews = new RemoteViews(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getPackageName(), z ? R.layout.notification_action_tombstone : R.layout.notification_action);
            IconCompat iconCompatM3665RSAaYb = action.m3665RSAaYb();
            if (iconCompatM3665RSAaYb != null) {
                remoteViews.setImageViewBitmap(R.id.action_image, m3843puWeUzyhK(iconCompatM3665RSAaYb, R.color.notification_action_color_filter));
            }
            remoteViews.setTextViewText(R.id.action_text, action.f4583fZsNJMl);
            if (!z) {
                remoteViews.setOnClickPendingIntent(R.id.action_container, action.f4588YbLdHgwGPDjtfZsN);
            }
            remoteViews.setContentDescription(R.id.action_container, action.f4583fZsNJMl);
            return remoteViews;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final RemoteViews m3810zyhKqkFVOX(RemoteViews remoteViews, boolean z) {
            int iMin;
            int i = 0;
            RemoteViews remoteViewsM3842ixm = m3842ixm(true, R.layout.notification_template_custom_big, false);
            remoteViewsM3842ixm.removeAllViews(R.id.actions);
            List listM3805DjtfZsNJMl = m3805DjtfZsNJMl(this.f4695zyhKqkFVOX.f4619EcrQTnpuWeUzy);
            if (!z || listM3805DjtfZsNJMl == null || (iMin = Math.min(listM3805DjtfZsNJMl.size(), 3)) <= 0) {
                i = 8;
            } else {
                for (int i2 = 0; i2 < iMin; i2++) {
                    remoteViewsM3842ixm.addView(R.id.actions, m3809OXoBRSAaYbL((Action) listM3805DjtfZsNJMl.get(i2)));
                }
            }
            remoteViewsM3842ixm.setViewVisibility(R.id.actions, i);
            remoteViewsM3842ixm.setViewVisibility(R.id.action_divider, i);
            m3838RSAaYb(remoteViewsM3842ixm, remoteViews);
            return remoteViewsM3842ixm;
        }
    }

    public interface Extender {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GroupAlertBehavior {
    }

    public static class InboxStyle extends Style {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public ArrayList f4680oBRSAaY = new ArrayList();

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo3708EcrQTnpuWeUzy(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX()).setBigContentTitle(this.f4692EcrQTnpuWeUzy);
            if (this.f4693RSAaYb) {
                bigContentTitle.setSummaryText(this.f4694ixm);
            }
            ArrayList arrayList = this.f4680oBRSAaY;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bigContentTitle.addLine((CharSequence) obj);
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public String mo3709YbLdHgwGPDjtfZsN() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    public static class MessagingStyle extends Style {

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Boolean f4681lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public CharSequence f4682puWeUzyhK;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Person f4684qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final List f4685oBRSAaY = new ArrayList();

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final List f4683jtfZsNJMlC = new ArrayList();

        public static class Api24Impl {
            private Api24Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Notification.MessagingStyle m3818EcrQTnpuWeUzy(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static Notification.MessagingStyle m3819ixm(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.MessagingStyle m3820zyhKqkFVOX(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }
        }

        public static class Api26Impl {
            private Api26Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.MessagingStyle m3821zyhKqkFVOX(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        public static class Api28Impl {
            private Api28Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Notification.MessagingStyle m3822EcrQTnpuWeUzy(Notification.MessagingStyle messagingStyle, boolean z) {
                return messagingStyle.setGroupConversation(z);
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.MessagingStyle m3823zyhKqkFVOX(android.app.Person person) {
                return new Notification.MessagingStyle(person);
            }
        }

        public static final class Message {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public final long f4686EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public Bundle f4687RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public final Person f4688ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final CharSequence f4689zyhKqkFVOX;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public Uri f4690jtfZsNJMlC;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public String f4691oBRSAaY;

            public static class Api24Impl {
                private Api24Impl() {
                }

                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                public static Notification.MessagingStyle.Message m3832EcrQTnpuWeUzy(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public static Notification.MessagingStyle.Message m3833zyhKqkFVOX(CharSequence charSequence, long j, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j, charSequence2);
                }
            }

            public static class Api28Impl {
                private Api28Impl() {
                }

                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                public static Notification.MessagingStyle.Message m3834EcrQTnpuWeUzy(CharSequence charSequence, long j, android.app.Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j, person);
                }

                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public static Parcelable m3835zyhKqkFVOX(android.app.Person person) {
                    return person;
                }
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Bundle[] m3824zyhKqkFVOX(List list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bundleArr[i] = ((Message) list.get(i)).m3828puWeUzyhK();
                }
                return bundleArr;
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public String m3825EcrQTnpuWeUzy() {
                return this.f4691oBRSAaY;
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public Person m3826RSAaYb() {
                return this.f4688ixm;
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public Uri m3827ixm() {
                return this.f4690jtfZsNJMlC;
            }

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public final Bundle m3828puWeUzyhK() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f4689zyhKqkFVOX;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f4686EcrQTnpuWeUzy);
                Person person = this.f4688ixm;
                if (person != null) {
                    bundle.putCharSequence("sender", person.m3951ixm());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", Api28Impl.m3835zyhKqkFVOX(this.f4688ixm.m3952puWeUzyhK()));
                    } else {
                        bundle.putBundle("person", this.f4688ixm.m3950lCixm());
                    }
                }
                String str = this.f4691oBRSAaY;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f4690jtfZsNJMlC;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f4687RSAaYb;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public long m3829jtfZsNJMlC() {
                return this.f4686EcrQTnpuWeUzy;
            }

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public Notification.MessagingStyle.Message m3830qkFVOXoBRSAaY() {
                Notification.MessagingStyle.Message messageM3833zyhKqkFVOX;
                Person personM3826RSAaYb = m3826RSAaYb();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageM3833zyhKqkFVOX = Api28Impl.m3834EcrQTnpuWeUzy(m3831oBRSAaY(), m3829jtfZsNJMlC(), personM3826RSAaYb != null ? personM3826RSAaYb.m3952puWeUzyhK() : null);
                } else {
                    messageM3833zyhKqkFVOX = Api24Impl.m3833zyhKqkFVOX(m3831oBRSAaY(), m3829jtfZsNJMlC(), personM3826RSAaYb != null ? personM3826RSAaYb.m3951ixm() : null);
                }
                if (m3825EcrQTnpuWeUzy() != null) {
                    Api24Impl.m3832EcrQTnpuWeUzy(messageM3833zyhKqkFVOX, m3825EcrQTnpuWeUzy(), m3827ixm());
                }
                return messageM3833zyhKqkFVOX;
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public CharSequence m3831oBRSAaY() {
                return this.f4689zyhKqkFVOX;
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo3708EcrQTnpuWeUzy(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            m3815xm(m3813DjtfZsNJMl());
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                Notification.MessagingStyle messagingStyleM3823zyhKqkFVOX = i >= 28 ? Api28Impl.m3823zyhKqkFVOX(this.f4684qkFVOXoBRSAaY.m3952puWeUzyhK()) : Api24Impl.m3818EcrQTnpuWeUzy(this.f4684qkFVOXoBRSAaY.m3951ixm());
                Iterator it = this.f4685oBRSAaY.iterator();
                while (it.hasNext()) {
                    Api24Impl.m3820zyhKqkFVOX(AbstractC1200sa.m21360zyhKqkFVOX(messagingStyleM3823zyhKqkFVOX), ((Message) it.next()).m3830qkFVOXoBRSAaY());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator it2 = this.f4683jtfZsNJMlC.iterator();
                    while (it2.hasNext()) {
                        Api26Impl.m3821zyhKqkFVOX(AbstractC1200sa.m21360zyhKqkFVOX(messagingStyleM3823zyhKqkFVOX), ((Message) it2.next()).m3830qkFVOXoBRSAaY());
                    }
                }
                if (this.f4681lCixm.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    Api24Impl.m3819ixm(AbstractC1200sa.m21360zyhKqkFVOX(messagingStyleM3823zyhKqkFVOX), this.f4682puWeUzyhK);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    Api28Impl.m3822EcrQTnpuWeUzy(AbstractC1200sa.m21360zyhKqkFVOX(messagingStyleM3823zyhKqkFVOX), this.f4681lCixm.booleanValue());
                }
                messagingStyleM3823zyhKqkFVOX.setBuilder(notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX());
                return;
            }
            Message messageM3817zyhKqkFVOX = m3817zyhKqkFVOX();
            if (this.f4682puWeUzyhK != null && this.f4681lCixm.booleanValue()) {
                notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX().setContentTitle(this.f4682puWeUzyhK);
            } else if (messageM3817zyhKqkFVOX != null) {
                notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX().setContentTitle("");
                if (messageM3817zyhKqkFVOX.m3826RSAaYb() != null) {
                    notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX().setContentTitle(messageM3817zyhKqkFVOX.m3826RSAaYb().m3951ixm());
                }
            }
            if (messageM3817zyhKqkFVOX != null) {
                notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX().setContentText(this.f4682puWeUzyhK != null ? m3812lCixm(messageM3817zyhKqkFVOX) : messageM3817zyhKqkFVOX.m3831oBRSAaY());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = this.f4682puWeUzyhK != null || m3816OXoBRSAaYbL();
            for (int size = this.f4685oBRSAaY.size() - 1; size >= 0; size--) {
                Message message = (Message) this.f4685oBRSAaY.get(size);
                CharSequence charSequenceM3812lCixm = z ? m3812lCixm(message) : message.m3831oBRSAaY();
                if (size != this.f4685oBRSAaY.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) "\n");
                }
                spannableStringBuilder.insert(0, charSequenceM3812lCixm);
            }
            new Notification.BigTextStyle(notificationBuilderWithBuilderAccessor.mo3624zyhKqkFVOX()).setBigContentTitle(null).bigText(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public final CharSequence m3812lCixm(Message message) {
            BidiFormatter bidiFormatterM4661ixm = BidiFormatter.m4661ixm();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence charSequenceM3951ixm = message.m3826RSAaYb() == null ? "" : message.m3826RSAaYb().m3951ixm();
            int iM3732RSAaYb = -16777216;
            if (TextUtils.isEmpty(charSequenceM3951ixm)) {
                charSequenceM3951ixm = this.f4684qkFVOXoBRSAaY.m3951ixm();
                if (this.f4695zyhKqkFVOX.m3732RSAaYb() != 0) {
                    iM3732RSAaYb = this.f4695zyhKqkFVOX.m3732RSAaYb();
                }
            }
            CharSequence charSequenceM4667puWeUzyhK = bidiFormatterM4661ixm.m4667puWeUzyhK(charSequenceM3951ixm);
            spannableStringBuilder.append(charSequenceM4667puWeUzyhK);
            spannableStringBuilder.setSpan(m3814ixm(iM3732RSAaYb), spannableStringBuilder.length() - charSequenceM4667puWeUzyhK.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(bidiFormatterM4661ixm.m4667puWeUzyhK(message.m3831oBRSAaY() != null ? message.m3831oBRSAaY() : ""));
            return spannableStringBuilder;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public boolean m3813DjtfZsNJMl() {
            Builder builder = this.f4695zyhKqkFVOX;
            if (builder != null && builder.f4652zyhKqkFVOX.getApplicationInfo().targetSdkVersion < 28 && this.f4681lCixm == null) {
                return this.f4682puWeUzyhK != null;
            }
            Boolean bool = this.f4681lCixm;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final TextAppearanceSpan m3814ixm(int i) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null);
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo3716zyhKqkFVOX(Bundle bundle) {
            super.mo3716zyhKqkFVOX(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f4684qkFVOXoBRSAaY.m3951ixm());
            bundle.putBundle("android.messagingStyleUser", this.f4684qkFVOXoBRSAaY.m3950lCixm());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f4682puWeUzyhK);
            if (this.f4682puWeUzyhK != null && this.f4681lCixm.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f4682puWeUzyhK);
            }
            if (!this.f4685oBRSAaY.isEmpty()) {
                bundle.putParcelableArray("android.messages", Message.m3824zyhKqkFVOX(this.f4685oBRSAaY));
            }
            if (!this.f4683jtfZsNJMlC.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", Message.m3824zyhKqkFVOX(this.f4683jtfZsNJMlC));
            }
            Boolean bool = this.f4681lCixm;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.NotificationCompat.Style
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public String mo3709YbLdHgwGPDjtfZsN() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public MessagingStyle m3815xm(boolean z) {
            this.f4681lCixm = Boolean.valueOf(z);
            return this;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final boolean m3816OXoBRSAaYbL() {
            for (int size = this.f4685oBRSAaY.size() - 1; size >= 0; size--) {
                Message message = (Message) this.f4685oBRSAaY.get(size);
                if (message.m3826RSAaYb() != null && message.m3826RSAaYb().m3951ixm() == null) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final Message m3817zyhKqkFVOX() {
            for (int size = this.f4685oBRSAaY.size() - 1; size >= 0; size--) {
                Message message = (Message) this.f4685oBRSAaY.get(size);
                if (message.m3826RSAaYb() != null && !TextUtils.isEmpty(message.m3826RSAaYb().m3951ixm())) {
                    return message;
                }
            }
            if (this.f4685oBRSAaY.isEmpty()) {
                return null;
            }
            List list = this.f4685oBRSAaY;
            return (Message) list.get(list.size() - 1);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface NotificationVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ServiceNotificationBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface StreamType {
    }

    public static abstract class Style {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public CharSequence f4692EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f4693RSAaYb = false;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public CharSequence f4694ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Builder f4695zyhKqkFVOX;

        public static class Api24Impl {
            private Api24Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static void m3846zyhKqkFVOX(RemoteViews remoteViews, int i, boolean z) {
                remoteViews.setChronometerCountDown(i, z);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static float m3836jtfZsNJMlC(float f, float f2, float f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo3708EcrQTnpuWeUzy(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final void m3837DjtfZs(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(R.id.title, 8);
            remoteViews.setViewVisibility(R.id.text2, 8);
            remoteViews.setViewVisibility(R.id.text, 8);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m3838RSAaYb(RemoteViews remoteViews, RemoteViews remoteViews2) {
            m3837DjtfZs(remoteViews);
            int i = R.id.notification_main_column;
            remoteViews.removeAllViews(i);
            remoteViews.addView(i, remoteViews2.clone());
            remoteViews.setViewVisibility(i, 0);
            remoteViews.setViewPadding(R.id.notification_main_column_container, 0, m3845oBRSAaY(), 0, 0);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final Bitmap m3839fZsNJMl(int i, int i2, int i3, int i4) {
            int i5 = R.drawable.notification_icon_background;
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap bitmapM3844qkFVOXoBRSAaY = m3844qkFVOXoBRSAaY(i5, i4, i2);
            Canvas canvas = new Canvas(bitmapM3844qkFVOXoBRSAaY);
            Drawable drawableMutate = this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getResources().getDrawable(i).mutate();
            drawableMutate.setFilterBitmap(true);
            int i6 = (i2 - i3) / 2;
            int i7 = i3 + i6;
            drawableMutate.setBounds(i6, i6, i7, i7);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapM3844qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m3840EcrQTnpuWeU(Builder builder) {
            if (this.f4695zyhKqkFVOX != builder) {
                this.f4695zyhKqkFVOX = builder;
                if (builder != null) {
                    builder.m3736sNJMlCixm(this);
                }
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final Bitmap m3841lCixm(IconCompat iconCompat, int i, int i2) {
            Drawable drawableM4375DjtfZsNJMl = iconCompat.m4375DjtfZsNJMl(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX);
            int intrinsicWidth = i2 == 0 ? drawableM4375DjtfZsNJMl.getIntrinsicWidth() : i2;
            if (i2 == 0) {
                i2 = drawableM4375DjtfZsNJMl.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
            drawableM4375DjtfZsNJMl.setBounds(0, 0, intrinsicWidth, i2);
            if (i != 0) {
                drawableM4375DjtfZsNJMl.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            drawableM4375DjtfZsNJMl.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public RemoteViews mo3806RSAaYbLdHgwGP(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public RemoteViews mo3807qkFVOXoB(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0102  */
        /* JADX WARN: Code duplicated, block: B:36:0x010d  */
        /* JADX WARN: Code duplicated, block: B:38:0x0117  */
        /* JADX WARN: Code duplicated, block: B:40:0x012b  */
        /* JADX WARN: Code duplicated, block: B:43:0x013c  */
        /* JADX WARN: Code duplicated, block: B:45:0x0142  */
        /* JADX WARN: Code duplicated, block: B:50:0x016f  */
        /* JADX WARN: Code duplicated, block: B:51:0x0180  */
        /* JADX WARN: Code duplicated, block: B:54:0x0185  */
        /* JADX WARN: Code duplicated, block: B:55:0x0187  */
        /* JADX WARN: Code duplicated, block: B:59:0x0190  */
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public RemoteViews m3842ixm(boolean z, int i, boolean z2) {
            boolean z3;
            boolean z4;
            CharSequence charSequence;
            int i2;
            int i3;
            boolean z5;
            int i4;
            CharSequence charSequence2;
            Resources resources = this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getResources();
            RemoteViews remoteViews = new RemoteViews(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getPackageName(), i);
            this.f4695zyhKqkFVOX.m3742puWeUzyhK();
            int i5 = Build.VERSION.SDK_INT;
            Builder builder = this.f4695zyhKqkFVOX;
            if (builder.f4623fZsNJMl != null) {
                int i6 = R.id.icon;
                remoteViews.setViewVisibility(i6, 0);
                remoteViews.setImageViewBitmap(i6, m3843puWeUzyhK(this.f4695zyhKqkFVOX.f4623fZsNJMl, 0));
                if (z && this.f4695zyhKqkFVOX.f4640x6428a58a.icon != 0) {
                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_right_icon_size);
                    int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(R.dimen.notification_small_icon_background_padding) * 2);
                    Builder builder2 = this.f4695zyhKqkFVOX;
                    Bitmap bitmapM3839fZsNJMl = m3839fZsNJMl(builder2.f4640x6428a58a.icon, dimensionPixelSize, dimensionPixelSize2, builder2.m3732RSAaYb());
                    int i7 = R.id.right_icon;
                    remoteViews.setImageViewBitmap(i7, bitmapM3839fZsNJMl);
                    remoteViews.setViewVisibility(i7, 0);
                }
            } else if (z && builder.f4640x6428a58a.icon != 0) {
                int i8 = R.id.icon;
                remoteViews.setViewVisibility(i8, 0);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.notification_large_icon_width) - resources.getDimensionPixelSize(R.dimen.notification_big_circle_margin);
                int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.notification_small_icon_size_as_large);
                Builder builder3 = this.f4695zyhKqkFVOX;
                remoteViews.setImageViewBitmap(i8, m3839fZsNJMl(builder3.f4640x6428a58a.icon, dimensionPixelSize3, dimensionPixelSize4, builder3.m3732RSAaYb()));
            }
            CharSequence charSequence3 = this.f4695zyhKqkFVOX.f4663oBRSAaY;
            if (charSequence3 != null) {
                remoteViews.setTextViewText(R.id.title, charSequence3);
            }
            CharSequence charSequence4 = this.f4695zyhKqkFVOX.f4658jtfZsNJMlC;
            boolean z6 = true;
            if (charSequence4 != null) {
                remoteViews.setTextViewText(R.id.text, charSequence4);
                z3 = true;
            } else {
                z3 = false;
            }
            Builder builder4 = this.f4695zyhKqkFVOX;
            CharSequence charSequence5 = builder4.f4653YbLdHgwGPDjtfZsN;
            if (charSequence5 == null) {
                if (builder4.f4620DjtfZs > 0) {
                    if (this.f4695zyhKqkFVOX.f4620DjtfZs > resources.getInteger(R.integer.status_bar_notification_info_maxnum)) {
                        remoteViews.setTextViewText(R.id.info, resources.getString(R.string.status_bar_notification_info_overflow));
                    } else {
                        remoteViews.setTextViewText(R.id.info, NumberFormat.getIntegerInstance().format(this.f4695zyhKqkFVOX.f4620DjtfZs));
                    }
                    remoteViews.setViewVisibility(R.id.info, 0);
                } else {
                    remoteViews.setViewVisibility(R.id.info, 8);
                    z4 = false;
                }
                charSequence = this.f4695zyhKqkFVOX.f4661OXoBRSAaYbL;
                if (charSequence != null) {
                    i4 = R.id.text;
                    remoteViews.setTextViewText(i4, charSequence);
                    charSequence2 = this.f4695zyhKqkFVOX.f4658jtfZsNJMlC;
                    if (charSequence2 != null) {
                        int i9 = R.id.text2;
                        remoteViews.setTextViewText(i9, charSequence2);
                        remoteViews.setViewVisibility(i9, 0);
                        if (z2) {
                            remoteViews.setTextViewTextSize(i4, 0, resources.getDimensionPixelSize(R.dimen.notification_subtext_size));
                        }
                        remoteViews.setViewPadding(R.id.line1, 0, 0, 0, 0);
                    } else {
                        remoteViews.setViewVisibility(R.id.text2, 8);
                    }
                }
                if (this.f4695zyhKqkFVOX.m3734lCixm() != 0) {
                    z6 = z4;
                } else if (this.f4695zyhKqkFVOX.f4643RSAaYbLdHgwGP) {
                    i3 = R.id.chronometer;
                    remoteViews.setViewVisibility(i3, 0);
                    remoteViews.setLong(i3, "setBase", this.f4695zyhKqkFVOX.m3734lCixm() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                    remoteViews.setBoolean(i3, "setStarted", true);
                    z5 = this.f4695zyhKqkFVOX.f4625EcrQTnpuWeU;
                    if (z5 && i5 >= 24) {
                        Api24Impl.m3846zyhKqkFVOX(remoteViews, i3, z5);
                    }
                } else {
                    int i10 = R.id.time;
                    remoteViews.setViewVisibility(i10, 0);
                    remoteViews.setLong(i10, "setTime", this.f4695zyhKqkFVOX.m3734lCixm());
                }
                int i11 = R.id.right_side;
                if (z6) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                remoteViews.setViewVisibility(i11, i2);
                remoteViews.setViewVisibility(R.id.line3, z3 ? 0 : 8);
                return remoteViews;
            }
            int i12 = R.id.info;
            remoteViews.setTextViewText(i12, charSequence5);
            remoteViews.setViewVisibility(i12, 0);
            z3 = true;
            z4 = true;
            charSequence = this.f4695zyhKqkFVOX.f4661OXoBRSAaYbL;
            if (charSequence != null) {
                i4 = R.id.text;
                remoteViews.setTextViewText(i4, charSequence);
                charSequence2 = this.f4695zyhKqkFVOX.f4658jtfZsNJMlC;
                if (charSequence2 != null) {
                    int i13 = R.id.text2;
                    remoteViews.setTextViewText(i13, charSequence2);
                    remoteViews.setViewVisibility(i13, 0);
                    if (z2) {
                        remoteViews.setTextViewTextSize(i4, 0, resources.getDimensionPixelSize(R.dimen.notification_subtext_size));
                    }
                    remoteViews.setViewPadding(R.id.line1, 0, 0, 0, 0);
                } else {
                    remoteViews.setViewVisibility(R.id.text2, 8);
                }
            }
            if (this.f4695zyhKqkFVOX.m3734lCixm() != 0) {
                z6 = z4;
            } else if (this.f4695zyhKqkFVOX.f4643RSAaYbLdHgwGP) {
                i3 = R.id.chronometer;
                remoteViews.setViewVisibility(i3, 0);
                remoteViews.setLong(i3, "setBase", this.f4695zyhKqkFVOX.m3734lCixm() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                remoteViews.setBoolean(i3, "setStarted", true);
                z5 = this.f4695zyhKqkFVOX.f4625EcrQTnpuWeU;
                if (z5) {
                    Api24Impl.m3846zyhKqkFVOX(remoteViews, i3, z5);
                }
            } else {
                int i14 = R.id.time;
                remoteViews.setViewVisibility(i14, 0);
                remoteViews.setLong(i14, "setTime", this.f4695zyhKqkFVOX.m3734lCixm());
            }
            int i15 = R.id.right_side;
            if (z6) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            remoteViews.setViewVisibility(i15, i2);
            remoteViews.setViewVisibility(R.id.line3, z3 ? 0 : 8);
            return remoteViews;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Bitmap m3843puWeUzyhK(IconCompat iconCompat, int i) {
            return m3841lCixm(iconCompat, i, 0);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo3716zyhKqkFVOX(Bundle bundle) {
            if (this.f4693RSAaYb) {
                bundle.putCharSequence("android.summaryText", this.f4694ixm);
            }
            CharSequence charSequence = this.f4692EcrQTnpuWeUzy;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strMo3709YbLdHgwGPDjtfZsN = mo3709YbLdHgwGPDjtfZsN();
            if (strMo3709YbLdHgwGPDjtfZsN != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strMo3709YbLdHgwGPDjtfZsN);
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public String mo3709YbLdHgwGPDjtfZsN() {
            return null;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public RemoteViews mo3808zyhKq(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
            return null;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final Bitmap m3844qkFVOXoBRSAaY(int i, int i2, int i3) {
            return m3841lCixm(IconCompat.m4361fZsNJMl(this.f4695zyhKqkFVOX.f4652zyhKqkFVOX, i), i2, i3);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int m3845oBRSAaY() {
            Resources resources = this.f4695zyhKqkFVOX.f4652zyhKqkFVOX.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_top_pad);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.notification_top_pad_large_text);
            float fM3836jtfZsNJMlC = (m3836jtfZsNJMlC(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - fM3836jtfZsNJMlC) * dimensionPixelSize) + (fM3836jtfZsNJMlC * dimensionPixelSize2));
        }
    }

    public static final class TvExtender implements Extender {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f4696zyhKqkFVOX = 1;
    }

    public static final class WearableExtender implements Extender {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f4698DjtfZs;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f4700fZsNJMl;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public String f4702qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public PendingIntent f4703ixm;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public String f4707zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f4708jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Bitmap f4710oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ArrayList f4705zyhKqkFVOX = new ArrayList();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f4697EcrQTnpuWeUzy = 1;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ArrayList f4699RSAaYb = new ArrayList();

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f4709qkFVOXoBRSAaY = 8388613;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f4704puWeUzyhK = -1;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f4701lCixm = 0;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f4706YbLdHgwGPDjtfZsN = 80;

        public static class Api20Impl {
            private Api20Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Notification.Action.Builder m3848EcrQTnpuWeUzy(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
                return builder.addRemoteInput(remoteInput);
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public static Notification.Action.Builder m3849RSAaYb(int i, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(i, charSequence, pendingIntent);
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static Notification.Action m3850ixm(Notification.Action.Builder builder) {
                return builder.build();
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Action.Builder m3851zyhKqkFVOX(Notification.Action.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public static Action m3852oBRSAaY(ArrayList<Parcelable> arrayList, int i) {
                return NotificationCompat.m3663zyhKqkFVOX((Notification.Action) arrayList.get(i));
            }
        }

        public static class Api23Impl {
            private Api23Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Action.Builder m3853zyhKqkFVOX(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }
        }

        public static class Api24Impl {
            private Api24Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Action.Builder m3854zyhKqkFVOX(Notification.Action.Builder builder, boolean z) {
                return builder.setAllowGeneratedReplies(z);
            }
        }

        public static class Api31Impl {
            private Api31Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Notification.Action.Builder m3855zyhKqkFVOX(Notification.Action.Builder builder, boolean z) {
                return builder.setAuthenticationRequired(z);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public WearableExtender clone() {
            WearableExtender wearableExtender = new WearableExtender();
            wearableExtender.f4705zyhKqkFVOX = new ArrayList(this.f4705zyhKqkFVOX);
            wearableExtender.f4697EcrQTnpuWeUzy = this.f4697EcrQTnpuWeUzy;
            wearableExtender.f4703ixm = this.f4703ixm;
            wearableExtender.f4699RSAaYb = new ArrayList(this.f4699RSAaYb);
            wearableExtender.f4710oBRSAaY = this.f4710oBRSAaY;
            wearableExtender.f4708jtfZsNJMlC = this.f4708jtfZsNJMlC;
            wearableExtender.f4709qkFVOXoBRSAaY = this.f4709qkFVOXoBRSAaY;
            wearableExtender.f4704puWeUzyhK = this.f4704puWeUzyhK;
            wearableExtender.f4701lCixm = this.f4701lCixm;
            wearableExtender.f4700fZsNJMl = this.f4700fZsNJMl;
            wearableExtender.f4706YbLdHgwGPDjtfZsN = this.f4706YbLdHgwGPDjtfZsN;
            wearableExtender.f4698DjtfZs = this.f4698DjtfZs;
            wearableExtender.f4702qkFVOXoB = this.f4702qkFVOXoB;
            wearableExtender.f4707zyhKq = this.f4707zyhKq;
            return wearableExtender;
        }
    }

    @Deprecated
    public NotificationCompat() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Bundle m3661EcrQTnpuWeUzy(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Bitmap m3662ixm(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Action m3663zyhKqkFVOX(Notification.Action action) {
        RemoteInput[] remoteInputArr;
        int i;
        android.app.RemoteInput[] remoteInputArrM3691qkFVOXoBRSAaY = Api20Impl.m3691qkFVOXoBRSAaY(action);
        if (remoteInputArrM3691qkFVOXoBRSAaY == null) {
            remoteInputArr = null;
        } else {
            RemoteInput[] remoteInputArr2 = new RemoteInput[remoteInputArrM3691qkFVOXoBRSAaY.length];
            for (int i2 = 0; i2 < remoteInputArrM3691qkFVOXoBRSAaY.length; i2++) {
                android.app.RemoteInput remoteInput = remoteInputArrM3691qkFVOXoBRSAaY[i2];
                remoteInputArr2[i2] = new RemoteInput(Api20Impl.m3688puWeUzyhK(remoteInput), Api20Impl.m3690jtfZsNJMlC(remoteInput), Api20Impl.m3684EcrQTnpuWeUzy(remoteInput), Api20Impl.m3689zyhKqkFVOX(remoteInput), Build.VERSION.SDK_INT >= 29 ? Api29Impl.m3704ixm(remoteInput) : 0, Api20Impl.m3685RSAaYb(remoteInput), null);
            }
            remoteInputArr = remoteInputArr2;
        }
        int i3 = Build.VERSION.SDK_INT;
        boolean z = i3 >= 24 ? Api20Impl.m3687ixm(action).getBoolean("android.support.allowGeneratedReplies") || Api24Impl.m3694zyhKqkFVOX(action) : Api20Impl.m3687ixm(action).getBoolean("android.support.allowGeneratedReplies");
        boolean z2 = Api20Impl.m3687ixm(action).getBoolean("android.support.action.showsUserInterface", true);
        int iM3701zyhKqkFVOX = i3 >= 28 ? Api28Impl.m3701zyhKqkFVOX(action) : Api20Impl.m3687ixm(action).getInt("android.support.action.semanticAction", 0);
        boolean zM3706oBRSAaY = i3 >= 29 ? Api29Impl.m3706oBRSAaY(action) : false;
        boolean zM3707zyhKqkFVOX = i3 >= 31 ? Api31Impl.m3707zyhKqkFVOX(action) : false;
        if (Api23Impl.m3693zyhKqkFVOX(action) != null || (i = action.icon) == 0) {
            return new Action(Api23Impl.m3693zyhKqkFVOX(action) != null ? IconCompat.m4364ixm(Api23Impl.m3693zyhKqkFVOX(action)) : null, action.title, action.actionIntent, Api20Impl.m3687ixm(action), remoteInputArr, (RemoteInput[]) null, z, iM3701zyhKqkFVOX, z2, zM3706oBRSAaY, zM3707zyhKqkFVOX);
        }
        return new Action(i, action.title, action.actionIntent, Api20Impl.m3687ixm(action), remoteInputArr, (RemoteInput[]) null, z, iM3701zyhKqkFVOX, z2, zM3706oBRSAaY, zM3707zyhKqkFVOX);
    }

    public static class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ArrayList f4619EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f4620DjtfZs;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public int f4621lCixm;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ArrayList f4622RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public IconCompat f4623fZsNJMl;

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public LocusIdCompat f4624xb13f1487;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public boolean f4625EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public String f4626OXoBRS;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public RemoteViews f4627lCixm;

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public int f4628zyhKq;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public Notification f4629EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f4630VOXoBRSAa;

        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
        public ArrayList f4631LdHgwGPDjtfZ;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public boolean f4632RSAaY;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public RemoteViews f4633XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public Bundle f4634zyhKqkFVO;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public int f4635lCixm;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public RemoteViews f4636eUzyhK;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public int f4637ZsNJMlCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public boolean f4638sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public CharSequence f4639DjtfZsNJMl;

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public Notification f4640x6428a58a;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public String f4641OXoBRSAa;

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public boolean f4642YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean f4643RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f4644qkFVOXoB;

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public int f4645sNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public RemoteViews f4646Cixm;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public CharSequence[] f4647ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ArrayList f4648ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public String f4649EcrQTnpuWeUz;

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public int f4650YbLdHgw;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public PendingIntent f4651puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Context f4652zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public CharSequence f4653YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public boolean f4654LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public boolean f4655ixm;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public boolean f4656zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public String f4657AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public CharSequence f4658jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public int f4659xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public PendingIntent f4660qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public CharSequence f4661OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public Style f4662zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public CharSequence f4663oBRSAaY;

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public long f4664VOXoBRSAaYb;

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public BubbleMetadata f4665Cixm;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public String f4666jtfZsNJMlC;

        /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
        public Object f4667Cixm;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public boolean f4668hKqkFVOX;

        public static class Api21Impl {
            private Api21Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static AudioAttributes.Builder m3754EcrQTnpuWeUzy() {
                return new AudioAttributes.Builder();
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public static AudioAttributes.Builder m3755RSAaYb(AudioAttributes.Builder builder, int i) {
                return builder.setLegacyStreamType(i);
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static AudioAttributes.Builder m3756ixm(AudioAttributes.Builder builder, int i) {
                return builder.setContentType(i);
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static AudioAttributes m3757zyhKqkFVOX(AudioAttributes.Builder builder) {
                return builder.build();
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public static AudioAttributes.Builder m3758oBRSAaY(AudioAttributes.Builder builder, int i) {
                return builder.setUsage(i);
            }
        }

        public static class Api23Impl {
            private Api23Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Icon m3759EcrQTnpuWeUzy(Notification notification) {
                return notification.getSmallIcon();
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static Icon m3760zyhKqkFVOX(Notification notification) {
                return notification.getLargeIcon();
            }
        }

        public static class Api24Impl {
            private Api24Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static RemoteViews m3761EcrQTnpuWeUzy(Notification.Builder builder) {
                return builder.createContentView();
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public static Notification.Builder m3762RSAaYb(Context context, Notification notification) {
                return Notification.Builder.recoverBuilder(context, notification);
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static RemoteViews m3763ixm(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static RemoteViews m3764zyhKqkFVOX(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }
        }

        public Builder(Context context, String str) {
            this.f4619EcrQTnpuWeUzy = new ArrayList();
            this.f4648ixm = new ArrayList();
            this.f4622RSAaYb = new ArrayList();
            this.f4656zyhKq = true;
            this.f4630VOXoBRSAa = false;
            this.f4621lCixm = 0;
            this.f4637ZsNJMlCixm = 0;
            this.f4650YbLdHgw = 0;
            this.f4645sNJMlCixm = 0;
            this.f4628zyhKq = 0;
            Notification notification = new Notification();
            this.f4640x6428a58a = notification;
            this.f4652zyhKqkFVOX = context;
            this.f4641OXoBRSAa = str;
            notification.when = System.currentTimeMillis();
            this.f4640x6428a58a.audioStreamType = -1;
            this.f4644qkFVOXoB = 0;
            this.f4631LdHgwGPDjtfZ = new ArrayList();
            this.f4642YbLdHgwGPDjtfZsN = true;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static CharSequence m3729fZsNJMl(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Notification m3730EcrQTnpuWeUzy() {
            return new NotificationCompatBuilder(this).m3860ixm();
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Builder m3731DjtfZs(String str) {
            this.f4641OXoBRSAa = str;
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m3732RSAaYb() {
            return this.f4621lCixm;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public Builder m3733EcrQTnpuWeU(PendingIntent pendingIntent) {
            this.f4640x6428a58a.deleteIntent = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public long m3734lCixm() {
            if (this.f4656zyhKq) {
                return this.f4640x6428a58a.when;
            }
            return 0L;
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public Builder m3735lCixm(int i) {
            this.f4644qkFVOXoB = i;
            return this;
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public Builder m3736sNJMlCixm(Style style) {
            if (this.f4662zyhKqkFVOX != style) {
                this.f4662zyhKqkFVOX = style;
                if (style != null) {
                    style.m3840EcrQTnpuWeU(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public Builder m3737DjtfZsNJMl(Bitmap bitmap) {
            this.f4623fZsNJMl = bitmap == null ? null : IconCompat.m4368qkFVOXoBRSAaY(NotificationCompat.m3662ixm(this.f4652zyhKqkFVOX, bitmap));
            return this;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public Builder m3738RSAaYbLdHgwGP(CharSequence charSequence) {
            this.f4663oBRSAaY = m3729fZsNJMl(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Builder m3739qkFVOXoB(PendingIntent pendingIntent) {
            this.f4660qkFVOXoBRSAaY = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public Builder m3740ixm(boolean z) {
            this.f4630VOXoBRSAa = z;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public RemoteViews m3741ixm() {
            return this.f4633XoBRSAaYbLdHgw;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int m3742puWeUzyhK() {
            return this.f4644qkFVOXoB;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Builder m3743zyhKqkFVOX(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f4619EcrQTnpuWeUzy.add(new Action(i, charSequence, pendingIntent));
            return this;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Builder m3744YbLdHgwGPDjtfZsN(boolean z) {
            m3751zyhKqkFVOX(16, z);
            return this;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Builder m3745zyhKq(CharSequence charSequence) {
            this.f4658jtfZsNJMlC = m3729fZsNJMl(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public Builder m3746AaYbLdHgwGPDjtfZ(CharSequence charSequence) {
            this.f4640x6428a58a.tickerText = m3729fZsNJMl(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Bundle m3747jtfZsNJMlC() {
            if (this.f4634zyhKqkFVO == null) {
                this.f4634zyhKqkFVO = new Bundle();
            }
            return this.f4634zyhKqkFVO;
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public Builder m3748xm(int i) {
            this.f4640x6428a58a.icon = i;
            return this;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public RemoteViews m3749qkFVOXoBRSAaY() {
            return this.f4636eUzyhK;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public Builder m3750OXoBRSAaYbL(int i) {
            this.f4628zyhKq = i;
            return this;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final void m3751zyhKqkFVOX(int i, boolean z) {
            if (z) {
                Notification notification = this.f4640x6428a58a;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.f4640x6428a58a;
                notification2.flags = (~i) & notification2.flags;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public RemoteViews m3752oBRSAaY() {
            return this.f4646Cixm;
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Builder m3753hKqkFVOX(long j) {
            this.f4640x6428a58a.when = j;
            return this;
        }

        public Builder(Context context) {
            this(context, null);
        }
    }
}
