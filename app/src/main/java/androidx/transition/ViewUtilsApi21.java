package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ViewUtilsApi21 extends ViewUtilsApi19 {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean f15053lCixm = true;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean f15054puWeUzyhK = true;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean f15055qkFVOXoBRSAaY = true;

    public static class Api29Impl {
        private Api29Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m15209EcrQTnpuWeUzy(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m15210ixm(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m15211zyhKqkFVOX(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo15199fZsNJMl(View view, Matrix matrix) {
        if (f15053lCixm) {
            try {
                Api29Impl.m15210ixm(view, matrix);
            } catch (NoSuchMethodError unused) {
                f15053lCixm = false;
            }
        }
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo15200lCixm(View view, Matrix matrix) {
        if (f15054puWeUzyhK) {
            try {
                Api29Impl.m15209EcrQTnpuWeUzy(view, matrix);
            } catch (NoSuchMethodError unused) {
                f15054puWeUzyhK = false;
            }
        }
    }

    @Override // androidx.transition.ViewUtilsApi19
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo15206oBRSAaY(View view, Matrix matrix) {
        if (f15055qkFVOXoBRSAaY) {
            try {
                Api29Impl.m15211zyhKqkFVOX(view, matrix);
            } catch (NoSuchMethodError unused) {
                f15055qkFVOXoBRSAaY = false;
            }
        }
    }
}
