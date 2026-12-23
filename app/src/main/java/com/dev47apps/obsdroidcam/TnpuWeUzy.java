package com.dev47apps.obsdroidcam;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᛌøぇT㞇n㮫Ì㾒pᶋu㢲W㔺õ㳯eᓊUᙞÈ㾋ÉⱋÚ㿷z㜊û㬩yኚÅማÃ㪍Äᖃï㔨Ý, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TnpuWeUzy {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f21183zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᛌøぇT㞇n㮫Ì㾒pᶋu㢲W㔺õ㳯eᓊUᙞÈ㾋ÉⱋÚ㿷z㜊û㬩yኚÅማÃ㪍Äᖃï㔨Ý$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends TnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ CarouselLayoutManager f21184EcrQTnpuWeUzy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EcrQTnpuWeUzy(int i, CarouselLayoutManager carouselLayoutManager) {
            super(i, null);
            this.f21184EcrQTnpuWeUzy = carouselLayoutManager;
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo23065RSAaYb() {
            return this.f21184EcrQTnpuWeUzy.m14442Cixm() - this.f21184EcrQTnpuWeUzy.m14425kFVOXoBRSAaY();
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo23066fZsNJMl(View view, Rect rect, float f, float f2) {
            view.offsetLeftAndRight((int) (f2 - (rect.left + f)));
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo23067lCixm(View view, int i, int i2) {
            int iMo23068puWeUzyhK = mo23068puWeUzyhK();
            this.f21184EcrQTnpuWeUzy.m14416fZsNJMlCix(view, i, iMo23068puWeUzyhK, i2, iMo23068puWeUzyhK + m23072YbLdHgwGPDjtfZsN(view));
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public int mo23068puWeUzyhK() {
            return this.f21184EcrQTnpuWeUzy.m14397hKqkFVOXoB();
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int m23072YbLdHgwGPDjtfZsN(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f21184EcrQTnpuWeUzy.m14419LdHgwGPDjtfZ(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public int mo23069jtfZsNJMlC() {
            return this.f21184EcrQTnpuWeUzy.m14457sNJMlC();
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public int mo23070qkFVOXoBRSAaY() {
            return this.f21184EcrQTnpuWeUzy.m45957XoBRS() ? mo23069jtfZsNJMlC() : mo23071oBRSAaY();
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public int mo23071oBRSAaY() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᛌøぇT㞇n㮫Ì㾒pᶋu㢲W㔺õ㳯eᓊUᙞÈ㾋ÉⱋÚ㿷z㜊û㬩yኚÅማÃ㪍Äᖃï㔨Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends TnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ CarouselLayoutManager f21185EcrQTnpuWeUzy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public zyhKqkFVOX(int i, CarouselLayoutManager carouselLayoutManager) {
            super(i, null);
            this.f21185EcrQTnpuWeUzy = carouselLayoutManager;
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public int mo23065RSAaYb() {
            return this.f21185EcrQTnpuWeUzy.m14442Cixm();
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo23066fZsNJMl(View view, Rect rect, float f, float f2) {
            view.offsetTopAndBottom((int) (f2 - (rect.top + f)));
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo23067lCixm(View view, int i, int i2) {
            int iMo23071oBRSAaY = mo23071oBRSAaY();
            this.f21185EcrQTnpuWeUzy.m14416fZsNJMlCix(view, iMo23071oBRSAaY, i, iMo23071oBRSAaY + m23073YbLdHgwGPDjtfZsN(view), i2);
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public int mo23068puWeUzyhK() {
            return 0;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int m23073YbLdHgwGPDjtfZsN(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f21185EcrQTnpuWeUzy.m14479tfZsNJMlCixm(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public int mo23069jtfZsNJMlC() {
            return this.f21185EcrQTnpuWeUzy.m14457sNJMlC() - this.f21185EcrQTnpuWeUzy.m14400EcrQTnpuW();
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public int mo23070qkFVOXoBRSAaY() {
            return mo23068puWeUzyhK();
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzy
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public int mo23071oBRSAaY() {
            return this.f21185EcrQTnpuWeUzy.m14469JMlC();
        }
    }

    public /* synthetic */ TnpuWeUzy(int i, zyhKqkFVOX zyhkqkfvox) {
        this(i);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static TnpuWeUzy m23062EcrQTnpuWeUzy(CarouselLayoutManager carouselLayoutManager, int i) {
        if (i == 0) {
            return m23064zyhKqkFVOX(carouselLayoutManager);
        }
        if (i == 1) {
            return m23063ixm(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static TnpuWeUzy m23063ixm(CarouselLayoutManager carouselLayoutManager) {
        return new zyhKqkFVOX(1, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static TnpuWeUzy m23064zyhKqkFVOX(CarouselLayoutManager carouselLayoutManager) {
        return new EcrQTnpuWeUzy(0, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract int mo23065RSAaYb();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public abstract void mo23066fZsNJMl(View view, Rect rect, float f, float f2);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public abstract void mo23067lCixm(View view, int i, int i2);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public abstract int mo23068puWeUzyhK();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract int mo23069jtfZsNJMlC();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public abstract int mo23070qkFVOXoBRSAaY();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract int mo23071oBRSAaY();

    public TnpuWeUzy(int i) {
        this.f21183zyhKqkFVOX = i;
    }
}
