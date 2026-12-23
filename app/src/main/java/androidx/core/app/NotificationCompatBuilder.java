package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.collection.ArraySet;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Notification.Builder f4711EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public RemoteViews f4712RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public RemoteViews f4713lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final NotificationCompat.Builder f4714ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f4715puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f4716zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final List f4717jtfZsNJMlC = new ArrayList();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Bundle f4718qkFVOXoBRSAaY = new Bundle();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public RemoteViews f4719oBRSAaY;

    public static class Api20Impl {
        private Api20Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.Action.Builder m3863EcrQTnpuWeUzy(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Notification.Action m3864RSAaYb(Notification.Action.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static Notification.Builder m3865fZsNJMl(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static Notification.Builder m3866lCixm(Notification.Builder builder, boolean z) {
            return builder.setLocalOnly(z);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Notification.Action.Builder m3867ixm(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static Notification.Builder m3868puWeUzyhK(Notification.Builder builder, boolean z) {
            return builder.setGroupSummary(z);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Notification.Builder m3869zyhKqkFVOX(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static String m3870jtfZsNJMlC(Notification notification) {
            return notification.getGroup();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static Notification.Builder m3871qkFVOXoBRSAaY(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Notification.Action.Builder m3872oBRSAaY(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i, charSequence, pendingIntent);
        }
    }

    public static class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.Builder m3873EcrQTnpuWeUzy(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Notification.Builder m3874RSAaYb(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Notification.Builder m3875ixm(Notification.Builder builder, int i) {
            return builder.setColor(i);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Notification.Builder m3876zyhKqkFVOX(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static Notification.Builder m3877jtfZsNJMlC(Notification.Builder builder, int i) {
            return builder.setVisibility(i);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Notification.Builder m3878oBRSAaY(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }
    }

    public static class Api23Impl {
        private Api23Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.Builder m3879EcrQTnpuWeUzy(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Notification.Builder m3880ixm(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Notification.Action.Builder m3881zyhKqkFVOX(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }
    }

    public static class Api24Impl {
        private Api24Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.Builder m3882EcrQTnpuWeUzy(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Notification.Builder m3883RSAaYb(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Notification.Builder m3884ixm(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Notification.Action.Builder m3885zyhKqkFVOX(Notification.Action.Builder builder, boolean z) {
            return builder.setAllowGeneratedReplies(z);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Notification.Builder m3886oBRSAaY(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    public static class Api26Impl {
        private Api26Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.Builder m3887EcrQTnpuWeUzy(Notification.Builder builder, int i) {
            return builder.setBadgeIconType(i);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Notification.Builder m3888RSAaYb(Notification.Builder builder, int i) {
            return builder.setGroupAlertBehavior(i);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Notification.Builder m3889ixm(Notification.Builder builder, boolean z) {
            return builder.setColorized(z);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Notification.Builder m3890zyhKqkFVOX(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static Notification.Builder m3891jtfZsNJMlC(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static Notification.Builder m3892qkFVOXoBRSAaY(Notification.Builder builder, long j) {
            return builder.setTimeoutAfter(j);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Notification.Builder m3893oBRSAaY(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }
    }

    public static class Api28Impl {
        private Api28Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.Action.Builder m3894EcrQTnpuWeUzy(Notification.Action.Builder builder, int i) {
            return builder.setSemanticAction(i);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Notification.Builder m3895zyhKqkFVOX(Notification.Builder builder, android.app.Person person) {
            return builder.addPerson(person);
        }
    }

    public static class Api29Impl {
        private Api29Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.Builder m3896EcrQTnpuWeUzy(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Notification.Builder m3897RSAaYb(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Notification.Action.Builder m3898ixm(Notification.Action.Builder builder, boolean z) {
            return builder.setContextual(z);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Notification.Builder m3899zyhKqkFVOX(Notification.Builder builder, boolean z) {
            return builder.setAllowSystemGeneratedContextualActions(z);
        }
    }

    public static class Api31Impl {
        private Api31Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Notification.Builder m3900EcrQTnpuWeUzy(Notification.Builder builder, int i) {
            return builder.setForegroundServiceBehavior(i);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Notification.Action.Builder m3901zyhKqkFVOX(Notification.Action.Builder builder, boolean z) {
            return builder.setAuthenticationRequired(z);
        }
    }

    public NotificationCompatBuilder(NotificationCompat.Builder builder) {
        int i;
        this.f4714ixm = builder;
        Context context = builder.f4652zyhKqkFVOX;
        this.f4716zyhKqkFVOX = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4711EcrQTnpuWeUzy = Api26Impl.m3890zyhKqkFVOX(context, builder.f4641OXoBRSAa);
        } else {
            this.f4711EcrQTnpuWeUzy = new Notification.Builder(builder.f4652zyhKqkFVOX);
        }
        Notification notification = builder.f4640x6428a58a;
        int i2 = 0;
        this.f4711EcrQTnpuWeUzy.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, builder.f4627lCixm).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(builder.f4663oBRSAaY).setContentText(builder.f4658jtfZsNJMlC).setContentInfo(builder.f4653YbLdHgwGPDjtfZsN).setContentIntent(builder.f4660qkFVOXoBRSAaY).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(builder.f4651puWeUzyhK, (notification.flags & 128) != 0).setNumber(builder.f4620DjtfZs).setProgress(builder.f4635lCixm, builder.f4659xm, builder.f4638sNJMlCixm);
        Notification.Builder builder2 = this.f4711EcrQTnpuWeUzy;
        IconCompat iconCompat = builder.f4623fZsNJMl;
        Api23Impl.m3879EcrQTnpuWeUzy(builder2, iconCompat == null ? null : iconCompat.m4380AaYbLdHgwGPDjtfZ(context));
        this.f4711EcrQTnpuWeUzy.setSubText(builder.f4661OXoBRSAaYbL).setUsesChronometer(builder.f4643RSAaYbLdHgwGP).setPriority(builder.f4644qkFVOXoB);
        NotificationCompat.Style style = builder.f4662zyhKqkFVOX;
        if (style instanceof NotificationCompat.CallStyle) {
            ArrayList arrayListM3770zyhKqkFVOX = ((NotificationCompat.CallStyle) style).m3770zyhKqkFVOX();
            int size = arrayListM3770zyhKqkFVOX.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListM3770zyhKqkFVOX.get(i3);
                i3++;
                m3858EcrQTnpuWeUzy((NotificationCompat.Action) obj);
            }
        } else {
            ArrayList arrayList = builder.f4619EcrQTnpuWeUzy;
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                m3858EcrQTnpuWeUzy((NotificationCompat.Action) obj2);
            }
        }
        Bundle bundle = builder.f4634zyhKqkFVO;
        if (bundle != null) {
            this.f4718qkFVOXoBRSAaY.putAll(bundle);
        }
        int i5 = Build.VERSION.SDK_INT;
        this.f4712RSAaYb = builder.f4646Cixm;
        this.f4719oBRSAaY = builder.f4633XoBRSAaYbLdHgw;
        this.f4711EcrQTnpuWeUzy.setShowWhen(builder.f4656zyhKq);
        Api20Impl.m3866lCixm(this.f4711EcrQTnpuWeUzy, builder.f4630VOXoBRSAa);
        Api20Impl.m3871qkFVOXoBRSAaY(this.f4711EcrQTnpuWeUzy, builder.f4657AaYbLdHgwGPDjtfZ);
        Api20Impl.m3865fZsNJMl(this.f4711EcrQTnpuWeUzy, builder.f4649EcrQTnpuWeUz);
        Api20Impl.m3868puWeUzyhK(this.f4711EcrQTnpuWeUzy, builder.f4668hKqkFVOX);
        this.f4715puWeUzyhK = builder.f4645sNJMlCixm;
        Api21Impl.m3873EcrQTnpuWeUzy(this.f4711EcrQTnpuWeUzy, builder.f4666jtfZsNJMlC);
        Api21Impl.m3875ixm(this.f4711EcrQTnpuWeUzy, builder.f4621lCixm);
        Api21Impl.m3877jtfZsNJMlC(this.f4711EcrQTnpuWeUzy, builder.f4637ZsNJMlCixm);
        Api21Impl.m3874RSAaYb(this.f4711EcrQTnpuWeUzy, builder.f4629EcrQTnpuWeU);
        Api21Impl.m3878oBRSAaY(this.f4711EcrQTnpuWeUzy, notification.sound, notification.audioAttributes);
        List listM3857oBRSAaY = i5 < 28 ? m3857oBRSAaY(m3856qkFVOXoBRSAaY(builder.f4648ixm), builder.f4631LdHgwGPDjtfZ) : builder.f4631LdHgwGPDjtfZ;
        if (listM3857oBRSAaY != null && !listM3857oBRSAaY.isEmpty()) {
            Iterator it = listM3857oBRSAaY.iterator();
            while (it.hasNext()) {
                Api21Impl.m3876zyhKqkFVOX(this.f4711EcrQTnpuWeUzy, (String) it.next());
            }
        }
        this.f4713lCixm = builder.f4636eUzyhK;
        if (builder.f4622RSAaYb.size() > 0) {
            Bundle bundle2 = builder.m3747jtfZsNJMlC().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i6 = 0; i6 < builder.f4622RSAaYb.size(); i6++) {
                bundle4.putBundle(Integer.toString(i6), NotificationCompatJellybean.m3904zyhKqkFVOX((NotificationCompat.Action) builder.f4622RSAaYb.get(i6)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            builder.m3747jtfZsNJMlC().putBundle("android.car.EXTENSIONS", bundle2);
            this.f4718qkFVOXoBRSAaY.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i7 = Build.VERSION.SDK_INT;
        Object obj3 = builder.f4667Cixm;
        if (obj3 != null) {
            Api23Impl.m3880ixm(this.f4711EcrQTnpuWeUzy, obj3);
        }
        if (i7 >= 24) {
            this.f4711EcrQTnpuWeUzy.setExtras(builder.f4634zyhKqkFVO);
            Api24Impl.m3886oBRSAaY(this.f4711EcrQTnpuWeUzy, builder.f4647ixm);
            RemoteViews remoteViews = builder.f4646Cixm;
            if (remoteViews != null) {
                Api24Impl.m3884ixm(this.f4711EcrQTnpuWeUzy, remoteViews);
            }
            RemoteViews remoteViews2 = builder.f4633XoBRSAaYbLdHgw;
            if (remoteViews2 != null) {
                Api24Impl.m3882EcrQTnpuWeUzy(this.f4711EcrQTnpuWeUzy, remoteViews2);
            }
            RemoteViews remoteViews3 = builder.f4636eUzyhK;
            if (remoteViews3 != null) {
                Api24Impl.m3883RSAaYb(this.f4711EcrQTnpuWeUzy, remoteViews3);
            }
        }
        if (i7 >= 26) {
            Api26Impl.m3887EcrQTnpuWeUzy(this.f4711EcrQTnpuWeUzy, builder.f4650YbLdHgw);
            Api26Impl.m3893oBRSAaY(this.f4711EcrQTnpuWeUzy, builder.f4639DjtfZsNJMl);
            Api26Impl.m3891jtfZsNJMlC(this.f4711EcrQTnpuWeUzy, builder.f4626OXoBRS);
            Api26Impl.m3892qkFVOXoBRSAaY(this.f4711EcrQTnpuWeUzy, builder.f4664VOXoBRSAaYb);
            Api26Impl.m3888RSAaYb(this.f4711EcrQTnpuWeUzy, builder.f4645sNJMlCixm);
            if (builder.f4654LdHgwGPDjtfZsNJM) {
                Api26Impl.m3889ixm(this.f4711EcrQTnpuWeUzy, builder.f4632RSAaY);
            }
            if (!TextUtils.isEmpty(builder.f4641OXoBRSAa)) {
                this.f4711EcrQTnpuWeUzy.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i7 >= 28) {
            ArrayList arrayList2 = builder.f4648ixm;
            int size3 = arrayList2.size();
            while (i2 < size3) {
                Object obj4 = arrayList2.get(i2);
                i2++;
                Api28Impl.m3895zyhKqkFVOX(this.f4711EcrQTnpuWeUzy, ((Person) obj4).m3952puWeUzyhK());
            }
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            Api29Impl.m3899zyhKqkFVOX(this.f4711EcrQTnpuWeUzy, builder.f4642YbLdHgwGPDjtfZsN);
            Api29Impl.m3896EcrQTnpuWeUzy(this.f4711EcrQTnpuWeUzy, NotificationCompat.BubbleMetadata.m3718lCixm(builder.f4665Cixm));
            LocusIdCompat locusIdCompat = builder.f4624xb13f1487;
            if (locusIdCompat != null) {
                Api29Impl.m3897RSAaYb(this.f4711EcrQTnpuWeUzy, locusIdCompat.m4082EcrQTnpuWeUzy());
            }
        }
        if (i8 >= 31 && (i = builder.f4628zyhKq) != 0) {
            Api31Impl.m3900EcrQTnpuWeUzy(this.f4711EcrQTnpuWeUzy, i);
        }
        if (builder.f4655ixm) {
            if (this.f4714ixm.f4668hKqkFVOX) {
                this.f4715puWeUzyhK = 2;
            } else {
                this.f4715puWeUzyhK = 1;
            }
            this.f4711EcrQTnpuWeUzy.setVibrate(null);
            this.f4711EcrQTnpuWeUzy.setSound(null);
            int i9 = notification.defaults & (-4);
            notification.defaults = i9;
            this.f4711EcrQTnpuWeUzy.setDefaults(i9);
            if (i8 >= 26) {
                if (TextUtils.isEmpty(this.f4714ixm.f4657AaYbLdHgwGPDjtfZ)) {
                    Api20Impl.m3871qkFVOXoBRSAaY(this.f4711EcrQTnpuWeUzy, "silent");
                }
                Api26Impl.m3888RSAaYb(this.f4711EcrQTnpuWeUzy, this.f4715puWeUzyhK);
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static List m3856qkFVOXoBRSAaY(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Person) it.next()).m3955qkFVOXoBRSAaY());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static List m3857oBRSAaY(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        ArraySet arraySet = new ArraySet(list.size() + list2.size());
        arraySet.addAll(list);
        arraySet.addAll(list2);
        return new ArrayList(arraySet);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m3858EcrQTnpuWeUzy(NotificationCompat.Action action) {
        IconCompat iconCompatM3665RSAaYb = action.m3665RSAaYb();
        Notification.Action.Builder builderM3881zyhKqkFVOX = Api23Impl.m3881zyhKqkFVOX(iconCompatM3665RSAaYb != null ? iconCompatM3665RSAaYb.m4374sNJMlCixm() : null, action.m3669puWeUzyhK(), action.m3670zyhKqkFVOX());
        if (action.m3673oBRSAaY() != null) {
            for (android.app.RemoteInput remoteInput : RemoteInput.m3978EcrQTnpuWeUzy(action.m3673oBRSAaY())) {
                Api20Impl.m3867ixm(builderM3881zyhKqkFVOX, remoteInput);
            }
        }
        Bundle bundle = action.m3668ixm() != null ? new Bundle(action.m3668ixm()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", action.m3664EcrQTnpuWeUzy());
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            Api24Impl.m3885zyhKqkFVOX(builderM3881zyhKqkFVOX, action.m3664EcrQTnpuWeUzy());
        }
        bundle.putInt("android.support.action.semanticAction", action.m3671jtfZsNJMlC());
        if (i >= 28) {
            Api28Impl.m3894EcrQTnpuWeUzy(builderM3881zyhKqkFVOX, action.m3671jtfZsNJMlC());
        }
        if (i >= 29) {
            Api29Impl.m3898ixm(builderM3881zyhKqkFVOX, action.m3666fZsNJMl());
        }
        if (i >= 31) {
            Api31Impl.m3901zyhKqkFVOX(builderM3881zyhKqkFVOX, action.m3667lCixm());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", action.m3672qkFVOXoBRSAaY());
        Api20Impl.m3863EcrQTnpuWeUzy(builderM3881zyhKqkFVOX, bundle);
        Api20Impl.m3869zyhKqkFVOX(this.f4711EcrQTnpuWeUzy, Api20Impl.m3864RSAaYb(builderM3881zyhKqkFVOX));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Notification m3859RSAaYb() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return this.f4711EcrQTnpuWeUzy.build();
        }
        if (i >= 24) {
            Notification notificationBuild = this.f4711EcrQTnpuWeUzy.build();
            if (this.f4715puWeUzyhK != 0) {
                if (Api20Impl.m3870jtfZsNJMlC(notificationBuild) != null && (notificationBuild.flags & 512) != 0 && this.f4715puWeUzyhK == 2) {
                    m3861puWeUzyhK(notificationBuild);
                }
                if (Api20Impl.m3870jtfZsNJMlC(notificationBuild) != null && (notificationBuild.flags & 512) == 0 && this.f4715puWeUzyhK == 1) {
                    m3861puWeUzyhK(notificationBuild);
                }
            }
            return notificationBuild;
        }
        this.f4711EcrQTnpuWeUzy.setExtras(this.f4718qkFVOXoBRSAaY);
        Notification notificationBuild2 = this.f4711EcrQTnpuWeUzy.build();
        RemoteViews remoteViews = this.f4712RSAaYb;
        if (remoteViews != null) {
            notificationBuild2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f4719oBRSAaY;
        if (remoteViews2 != null) {
            notificationBuild2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f4713lCixm;
        if (remoteViews3 != null) {
            notificationBuild2.headsUpContentView = remoteViews3;
        }
        if (this.f4715puWeUzyhK != 0) {
            if (Api20Impl.m3870jtfZsNJMlC(notificationBuild2) != null && (notificationBuild2.flags & 512) != 0 && this.f4715puWeUzyhK == 2) {
                m3861puWeUzyhK(notificationBuild2);
            }
            if (Api20Impl.m3870jtfZsNJMlC(notificationBuild2) != null && (notificationBuild2.flags & 512) == 0 && this.f4715puWeUzyhK == 1) {
                m3861puWeUzyhK(notificationBuild2);
            }
        }
        return notificationBuild2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Notification m3860ixm() {
        Bundle bundleM3661EcrQTnpuWeUzy;
        RemoteViews remoteViewsMo3806RSAaYbLdHgwGP;
        RemoteViews remoteViewsMo3807qkFVOXoB;
        NotificationCompat.Style style = this.f4714ixm.f4662zyhKqkFVOX;
        if (style != null) {
            style.mo3708EcrQTnpuWeUzy(this);
        }
        RemoteViews remoteViewsMo3808zyhKq = style != null ? style.mo3808zyhKq(this) : null;
        Notification notificationM3859RSAaYb = m3859RSAaYb();
        if (remoteViewsMo3808zyhKq != null) {
            notificationM3859RSAaYb.contentView = remoteViewsMo3808zyhKq;
        } else {
            RemoteViews remoteViews = this.f4714ixm.f4646Cixm;
            if (remoteViews != null) {
                notificationM3859RSAaYb.contentView = remoteViews;
            }
        }
        if (style != null && (remoteViewsMo3807qkFVOXoB = style.mo3807qkFVOXoB(this)) != null) {
            notificationM3859RSAaYb.bigContentView = remoteViewsMo3807qkFVOXoB;
        }
        if (style != null && (remoteViewsMo3806RSAaYbLdHgwGP = this.f4714ixm.f4662zyhKqkFVOX.mo3806RSAaYbLdHgwGP(this)) != null) {
            notificationM3859RSAaYb.headsUpContentView = remoteViewsMo3806RSAaYbLdHgwGP;
        }
        if (style != null && (bundleM3661EcrQTnpuWeUzy = NotificationCompat.m3661EcrQTnpuWeUzy(notificationM3859RSAaYb)) != null) {
            style.mo3716zyhKqkFVOX(bundleM3661EcrQTnpuWeUzy);
        }
        return notificationM3859RSAaYb;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m3861puWeUzyhK(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Notification.Builder mo3624zyhKqkFVOX() {
        return this.f4711EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Context m3862jtfZsNJMlC() {
        return this.f4716zyhKqkFVOX;
    }
}
