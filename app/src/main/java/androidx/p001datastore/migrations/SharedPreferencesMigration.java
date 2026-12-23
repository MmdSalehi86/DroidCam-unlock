package androidx.p001datastore.migrations;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.p001datastore.core.DataMigration;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2153hKqkFVOXoB;
import com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001*J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0006J\u0013\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R3\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00178\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\t\u0010\u001aR9\u0010\u001f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001c8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001c\u0010)\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Landroidx/datastore/migrations/SharedPreferencesMigration;", "T", "Landroidx/datastore/core/DataMigration;", "currentData", "", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Ljava/lang/Object;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "Lcom/dev47apps/obsdroidcam/Ho;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "", "name", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "(Landroid/content/Context;Ljava/lang/String;)V", "Ljava/io/File;", "㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "prefsFile", "㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ", "(Ljava/io/File;)Ljava/io/File;", "Lkotlin/Function2;", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "", "Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;", "shouldRunMigration", "Lkotlin/Function3;", "Landroidx/datastore/migrations/SharedPreferencesView;", "Lcom/dev47apps/obsdroidcam/㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑ;", "migrate", "Landroid/content/Context;", "Ljava/lang/String;", "Landroid/content/SharedPreferences;", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "Lcom/dev47apps/obsdroidcam/p2;", "()Landroid/content/SharedPreferences;", "sharedPrefs", "", "Ljava/util/Set;", "keySet", "Api24Impl", "datastore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SharedPreferencesMigration<T> implements DataMigration<T> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC2260KqkFVOXoBRSA migrate;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC1999vIEcrQ shouldRunMigration;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and from kotlin metadata */
    public final Set keySet;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC1049p2 sharedPrefs;

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$1, reason: invalid class name */
    @InterfaceC2153hKqkFVOXoB(c = "androidx.datastore.migrations.SharedPreferencesMigration$1", f = "SharedPreferencesMigration.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {1, 5, 1}, xi = 48)
    final class AnonymousClass1 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f5882hKqkFVOX;

        public AnonymousClass1(vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            return new AnonymousClass1(viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            P.m18390jtfZsNJMlC();
            if (this.f5882hKqkFVOX != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(true);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, vIEcrQTn viecrqtn) {
            return ((AnonymousClass1) create(obj, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$2, reason: invalid class name */
    @InterfaceC2153hKqkFVOXoB(c = "androidx.datastore.migrations.SharedPreferencesMigration$2", f = "SharedPreferencesMigration.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {1, 5, 1}, xi = 48)
    final class AnonymousClass2 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f5883hKqkFVOX;

        public AnonymousClass2(vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            return new AnonymousClass2(viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            P.m18390jtfZsNJMlC();
            if (this.f5883hKqkFVOX != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(true);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, vIEcrQTn viecrqtn) {
            return ((AnonymousClass2) create(obj, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n"}, d2 = {"<anonymous>", "Landroid/content/SharedPreferences;", "T"}, k = 3, mv = {1, 5, 1}, xi = 48)
    final class AnonymousClass4 extends AbstractC1004o2 implements gwGPDjtfZ {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ String f5885EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ Context f5886hKqkFVOX;

        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.f5886hKqkFVOX.getSharedPreferences(this.f5885EcrQTnpuWeUz, 0);
            N.m18281oBRSAaY(sharedPreferences, "context.getSharedPreferences(sharedPreferencesName, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/datastore/migrations/SharedPreferencesMigration$Api24Impl;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "name", "", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroid/content/Context;Ljava/lang/String;)Z", "datastore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Api24Impl {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final Api24Impl f5887zyhKqkFVOX = new Api24Impl();

        private Api24Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final boolean m5907zyhKqkFVOX(Context context, String name) {
            N.m18278jtfZsNJMlC(context, "context");
            N.m18278jtfZsNJMlC(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    @Override // androidx.p001datastore.core.DataMigration
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Object mo5835EcrQTnpuWeUzy(Object obj, vIEcrQTn viecrqtn) {
        return this.migrate.invoke(new SharedPreferencesView(m5902oBRSAaY(), this.keySet), obj, viecrqtn);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m5899RSAaYb(Context context, String name) throws IOException {
        if (Build.VERSION.SDK_INT >= 24) {
            if (!Api24Impl.m5907zyhKqkFVOX(context, name)) {
                throw new IOException(N.m18266DjtfZs("Unable to delete SharedPreferences: ", name));
            }
        } else {
            File fileM5901qkFVOXoBRSAaY = m5901qkFVOXoBRSAaY(context, name);
            File fileM5900jtfZsNJMlC = m5900jtfZsNJMlC(fileM5901qkFVOXoBRSAaY);
            fileM5901qkFVOXoBRSAaY.delete();
            fileM5900jtfZsNJMlC.delete();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.p001datastore.core.DataMigration
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Object mo5836ixm(Object obj, vIEcrQTn viecrqtn) throws Throwable {
        SharedPreferencesMigration$shouldMigrate$1 sharedPreferencesMigration$shouldMigrate$1;
        SharedPreferencesMigration<T> sharedPreferencesMigration;
        if (viecrqtn instanceof SharedPreferencesMigration$shouldMigrate$1) {
            sharedPreferencesMigration$shouldMigrate$1 = (SharedPreferencesMigration$shouldMigrate$1) viecrqtn;
            int i = sharedPreferencesMigration$shouldMigrate$1.f5889RSAaY;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                sharedPreferencesMigration$shouldMigrate$1.f5889RSAaY = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                sharedPreferencesMigration$shouldMigrate$1 = new SharedPreferencesMigration$shouldMigrate$1(this, viecrqtn);
            }
        } else {
            sharedPreferencesMigration$shouldMigrate$1 = new SharedPreferencesMigration$shouldMigrate$1(this, viecrqtn);
        }
        Object objInvoke = sharedPreferencesMigration$shouldMigrate$1.f5890EcrQTnpuWeUz;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = sharedPreferencesMigration$shouldMigrate$1.f5889RSAaY;
        boolean z = true;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objInvoke);
            InterfaceC1999vIEcrQ interfaceC1999vIEcrQ = this.shouldRunMigration;
            sharedPreferencesMigration$shouldMigrate$1.f5891hKqkFVOX = this;
            sharedPreferencesMigration$shouldMigrate$1.f5889RSAaY = 1;
            objInvoke = interfaceC1999vIEcrQ.invoke(obj, sharedPreferencesMigration$shouldMigrate$1);
            if (objInvoke == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            sharedPreferencesMigration = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sharedPreferencesMigration = (SharedPreferencesMigration) sharedPreferencesMigration$shouldMigrate$1.f5891hKqkFVOX;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(false);
        }
        Set set = sharedPreferencesMigration.keySet;
        if (set == null) {
            Map<String, ?> all = sharedPreferencesMigration.m5902oBRSAaY().getAll();
            N.m18281oBRSAaY(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            SharedPreferences sharedPreferencesM5902oBRSAaY = sharedPreferencesMigration.m5902oBRSAaY();
            if (AbstractC0361Ya.m19411zyhKqkFVOX(set) && set.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(sharedPreferencesM5902oBRSAaY.contains((String) it.next())).booleanValue()) {
                    }
                }
                z = false;
            }
        }
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z);
    }

    @Override // androidx.p001datastore.core.DataMigration
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Object mo5837zyhKqkFVOX(vIEcrQTn viecrqtn) throws IOException {
        Ho ho;
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = m5902oBRSAaY().edit();
        Set set = this.keySet;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (m5902oBRSAaY().getAll().isEmpty() && (context = this.context) != null && (str = this.name) != null) {
            m5899RSAaYb(context, str);
        }
        Set set2 = this.keySet;
        if (set2 == null) {
            ho = null;
        } else {
            set2.clear();
            ho = Ho.f16996zyhKqkFVOX;
        }
        return ho == P.m18390jtfZsNJMlC() ? ho : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final File m5900jtfZsNJMlC(File prefsFile) {
        return new File(N.m18266DjtfZs(prefsFile.getPath(), ".bak"));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final File m5901qkFVOXoBRSAaY(Context context, String name) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), N.m18266DjtfZs(name, ".xml"));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final SharedPreferences m5902oBRSAaY() {
        return (SharedPreferences) this.sharedPrefs.getValue();
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$3, reason: invalid class name */
    @InterfaceC2153hKqkFVOXoB(c = "androidx.datastore.migrations.SharedPreferencesMigration$3", f = "SharedPreferencesMigration.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {1, 5, 1}, xi = 48)
    final class AnonymousClass3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f5884hKqkFVOX;

        public AnonymousClass3(vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            return new AnonymousClass3(viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, vIEcrQTn viecrqtn) {
            return ((AnonymousClass3) create(obj, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            P.m18390jtfZsNJMlC();
            if (this.f5884hKqkFVOX == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(true);
            }
            throw new IllegalStateException(heJnkK.cyA);
        }
    }
}
