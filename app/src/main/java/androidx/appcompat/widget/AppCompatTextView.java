package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCompoundDrawablesView;
import androidx.media3.database.KFkI.NSeizlmZ;
import com.dev47apps.obsdroidcam.zyhKqkFV;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView implements TintableBackgroundView, TintableCompoundDrawablesView, AutoSizeableTextView, EmojiCompatConfigurationView {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AppCompatTextClassifierHelper f1291VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public AppCompatEmojiTextHelper f1292RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Future f1293zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AppCompatTextHelper f1294EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f1295LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public SuperCaller f1296jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AppCompatBackgroundHelper f1297hKqkFVOX;

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1298EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f1299RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f1300lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f1301ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f1302puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1303zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f1304jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f1305qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f1306oBRSAaY;

        public void mapProperties(PropertyMapper propertyMapper) {
            this.f1298EcrQTnpuWeUzy = propertyMapper.mapInt("autoSizeMaxTextSize", R.attr.autoSizeMaxTextSize);
            this.f1301ixm = propertyMapper.mapInt("autoSizeMinTextSize", R.attr.autoSizeMinTextSize);
            this.f1299RSAaYb = propertyMapper.mapInt("autoSizeStepGranularity", R.attr.autoSizeStepGranularity);
            this.f1306oBRSAaY = propertyMapper.mapIntEnum("autoSizeTextType", R.attr.autoSizeTextType, new IntFunction<String>() { // from class: androidx.appcompat.widget.AppCompatTextView.InspectionCompanion.1
                @Override // java.util.function.IntFunction
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public String apply(int i) {
                    if (i != 0) {
                        return i != 1 ? String.valueOf(i) : "uniform";
                    }
                    return NSeizlmZ.EmWFFDQyfzuOwS;
                }
            });
            this.f1304jtfZsNJMlC = propertyMapper.mapObject("backgroundTint", R.attr.backgroundTint);
            this.f1305qkFVOXoBRSAaY = propertyMapper.mapObject("backgroundTintMode", R.attr.backgroundTintMode);
            this.f1302puWeUzyhK = propertyMapper.mapObject("drawableTint", R.attr.drawableTint);
            this.f1300lCixm = propertyMapper.mapObject("drawableTintMode", R.attr.drawableTintMode);
            this.f1303zyhKqkFVOX = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void readProperties(AppCompatTextView appCompatTextView, PropertyReader propertyReader) {
            if (!this.f1303zyhKqkFVOX) {
                throw zyhKqkFV.m23769zyhKqkFVOX();
            }
            propertyReader.readInt(this.f1298EcrQTnpuWeUzy, appCompatTextView.getAutoSizeMaxTextSize());
            propertyReader.readInt(this.f1301ixm, appCompatTextView.getAutoSizeMinTextSize());
            propertyReader.readInt(this.f1299RSAaYb, appCompatTextView.getAutoSizeStepGranularity());
            propertyReader.readIntEnum(this.f1306oBRSAaY, appCompatTextView.getAutoSizeTextType());
            propertyReader.readObject(this.f1304jtfZsNJMlC, appCompatTextView.getBackgroundTintList());
            propertyReader.readObject(this.f1305qkFVOXoBRSAaY, appCompatTextView.getBackgroundTintMode());
            propertyReader.readObject(this.f1302puWeUzyhK, appCompatTextView.getCompoundDrawableTintList());
            propertyReader.readObject(this.f1300lCixm, appCompatTextView.getCompoundDrawableTintMode());
        }
    }

    public interface SuperCaller {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        int[] mo1187EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        void mo1188DjtfZs(int i);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        int mo1189RSAaYb();

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        void mo1190fZsNJMl(int i);

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        int mo1191lCixm();

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        void mo1192qkFVOXoB(int i, float f);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        TextClassifier mo1193ixm();

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        int mo1194puWeUzyhK();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo1195zyhKqkFVOX(int[] iArr, int i);

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        int mo1196YbLdHgwGPDjtfZsN();

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        void mo1197jtfZsNJMlC(int i);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        void mo1198qkFVOXoBRSAaY(int i, int i2, int i3, int i4);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        void mo1199oBRSAaY(TextClassifier textClassifier);
    }

    public class SuperCallerApi26 implements SuperCaller {
        public SuperCallerApi26() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int[] mo1187EcrQTnpuWeUzy() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo1188DjtfZs(int i) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo1189RSAaYb() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo1190fZsNJMl(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo1191lCixm() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public void mo1192qkFVOXoB(int i, float f) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public TextClassifier mo1193ixm() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public int mo1194puWeUzyhK() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo1195zyhKqkFVOX(int[] iArr, int i) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public int mo1196YbLdHgwGPDjtfZsN() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo1197jtfZsNJMlC(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo1198qkFVOXoBRSAaY(int i, int i2, int i3, int i4) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo1199oBRSAaY(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }
    }

    public class SuperCallerApi28 extends SuperCallerApi26 {
        public SuperCallerApi28() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCallerApi26, androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo1190fZsNJMl(int i) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCallerApi26, androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo1197jtfZsNJMlC(int i) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i);
        }
    }

    public class SuperCallerApi34 extends SuperCallerApi28 {
        public SuperCallerApi34() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.SuperCallerApi26, androidx.appcompat.widget.AppCompatTextView.SuperCaller
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public void mo1192qkFVOXoB(int i, float f) {
            AppCompatTextView.super.setLineHeight(i, f);
        }
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f1292RSAaY == null) {
            this.f1292RSAaY = new AppCompatEmojiTextHelper(this);
        }
        return this.f1292RSAaY;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1297hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1002EcrQTnpuWeUzy();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1133EcrQTnpuWeUzy();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (ViewUtils.f1819ixm) {
            return getSuperCaller().mo1189RSAaYb();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1159oBRSAaY();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (ViewUtils.f1819ixm) {
            return getSuperCaller().mo1191lCixm();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1154jtfZsNJMlC();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (ViewUtils.f1819ixm) {
            return getSuperCaller().mo1196YbLdHgwGPDjtfZsN();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1156qkFVOXoBRSAaY();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (ViewUtils.f1819ixm) {
            return getSuperCaller().mo1187EcrQTnpuWeUzy();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        return appCompatTextHelper != null ? appCompatTextHelper.m1148puWeUzyhK() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (ViewUtils.f1819ixm) {
            return getSuperCaller().mo1194puWeUzyhK() == 1 ? 1 : 0;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1137lCixm();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m5656EcrQTnpuWeU(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.m5662zyhKqkFVOX(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return TextViewCompat.m5652EcrQTnpuWeUzy(this);
    }

    public SuperCaller getSuperCaller() {
        if (this.f1296jtfZsNJMlC == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.f1296jtfZsNJMlC = new SuperCallerApi34();
            } else if (i >= 28) {
                this.f1296jtfZsNJMlC = new SuperCallerApi28();
            } else if (i >= 26) {
                this.f1296jtfZsNJMlC = new SuperCallerApi26();
            }
        }
        return this.f1296jtfZsNJMlC;
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1297hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1006ixm();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1297hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1003RSAaYb();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1294EcrQTnpuWeUz.m1135fZsNJMl();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1294EcrQTnpuWeUz.m1150YbLdHgwGPDjtfZsN();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m1184EcrQTnpuWeUz();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        AppCompatTextClassifierHelper appCompatTextClassifierHelper;
        return (Build.VERSION.SDK_INT >= 28 || (appCompatTextClassifierHelper = this.f1291VOXoBRSAa) == null) ? getSuperCaller().mo1193ixm() : appCompatTextClassifierHelper.m1130zyhKqkFVOX();
    }

    public PrecomputedTextCompat.Params getTextMetricsParamsCompat() {
        return TextViewCompat.m5665jtfZsNJMlC(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1294EcrQTnpuWeUz.m1157OXoBRSAaYbL(this, inputConnectionOnCreateInputConnection, editorInfo);
        return AppCompatHintHelper.m1071zyhKqkFVOX(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1143RSAaYbLdHgwGP(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        m1184EcrQTnpuWeUz();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper == null || ViewUtils.f1819ixm || !appCompatTextHelper.m1134DjtfZs()) {
            return;
        }
        this.f1294EcrQTnpuWeUz.m1146ixm();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m1066RSAaYb(z);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (ViewUtils.f1819ixm) {
            getSuperCaller().mo1198qkFVOXoBRSAaY(i, i2, i3, i4);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1145ixm(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (ViewUtils.f1819ixm) {
            getSuperCaller().mo1195zyhKqkFVOX(iArr, i);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1140lCixm(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (ViewUtils.f1819ixm) {
            getSuperCaller().mo1188DjtfZs(i);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1155xm(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1297hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1010jtfZsNJMlC(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1297hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1011qkFVOXoBRSAaY(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m5667zyhKqkFVOX(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m1070oBRSAaY(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1068zyhKqkFVOX(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo1190fZsNJMl(i);
        } else {
            TextViewCompat.m5657lCixm(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo1197jtfZsNJMlC(i);
        } else {
            TextViewCompat.m5655fZsNJMl(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        TextViewCompat.m5663YbLdHgwGPDjtfZsN(this, i);
    }

    public void setPrecomputedText(PrecomputedTextCompat precomputedTextCompat) {
        TextViewCompat.m5659qkFVOXoB(this, precomputedTextCompat);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1297hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1005lCixm(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1297hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1004fZsNJMl(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1294EcrQTnpuWeUz.m1141sNJMlCixm(colorStateList);
        this.f1294EcrQTnpuWeUz.m1133EcrQTnpuWeUzy();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1294EcrQTnpuWeUz.m1153AaYbLdHgwGPDjtfZ(mode);
        this.f1294EcrQTnpuWeUz.m1133EcrQTnpuWeUzy();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1158zyhKqkFVOX(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        AppCompatTextClassifierHelper appCompatTextClassifierHelper;
        if (Build.VERSION.SDK_INT >= 28 || (appCompatTextClassifierHelper = this.f1291VOXoBRSAa) == null) {
            getSuperCaller().mo1199oBRSAaY(textClassifier);
        } else {
            appCompatTextClassifierHelper.m1129EcrQTnpuWeUzy(textClassifier);
        }
    }

    public void setTextFuture(Future<PrecomputedTextCompat> future) {
        this.f1293zyhKqkFVO = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(PrecomputedTextCompat.Params params) {
        TextViewCompat.m5658RSAaYbLdHgwGP(this, params);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (ViewUtils.f1819ixm) {
            super.setTextSize(i, f);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1138VOXoBRSAa(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        if (this.f1295LdHgwGPDjtfZsNJM) {
            return;
        }
        Typeface typefaceM4273zyhKqkFVOX = (typeface == null || i <= 0) ? null : TypefaceCompat.m4273zyhKqkFVOX(getContext(), typeface, i);
        this.f1295LdHgwGPDjtfZsNJM = true;
        if (typefaceM4273zyhKqkFVOX != null) {
            typeface = typefaceM4273zyhKqkFVOX;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.f1295LdHgwGPDjtfZsNJM = false;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m1184EcrQTnpuWeUz() {
        Future future = this.f1293zyhKqkFVO;
        if (future != null) {
            try {
                this.f1293zyhKqkFVO = null;
                TextViewCompat.m5659qkFVOXoB(this, (PrecomputedTextCompat) future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i, float f) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().mo1192qkFVOXoB(i, f);
        } else {
            TextViewCompat.m5653DjtfZs(this, i, f);
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m1516EcrQTnpuWeUzy(context), attributeSet, i);
        this.f1295LdHgwGPDjtfZsNJM = false;
        this.f1296jtfZsNJMlC = null;
        ThemeUtils.m1513zyhKqkFVOX(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f1297hKqkFVOX = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1012oBRSAaY(attributeSet, i);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f1294EcrQTnpuWeUz = appCompatTextHelper;
        appCompatTextHelper.m1144qkFVOXoB(attributeSet, i);
        appCompatTextHelper.m1133EcrQTnpuWeUzy();
        this.f1291VOXoBRSAa = new AppCompatTextClassifierHelper(this);
        getEmojiTextViewHelper().m1067ixm(attributeSet, i);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(context, i) : null, i2 != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(context, i2) : null, i3 != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(context, i3) : null, i4 != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(context, i4) : null);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(context, i) : null, i2 != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(context, i2) : null, i3 != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(context, i3) : null, i4 != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(context, i4) : null);
        AppCompatTextHelper appCompatTextHelper = this.f1294EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }
}
