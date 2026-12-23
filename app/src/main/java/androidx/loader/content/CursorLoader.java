package androidx.loader.content;

import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.ContentResolverCompat;
import androidx.core.os.CancellationSignal;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class CursorLoader extends AsyncTaskLoader<Cursor> {

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final Loader.ForceLoadContentObserver f7057EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public String f7058lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public CancellationSignal f7059sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public String f7060DjtfZsNJMl;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public String[] f7061ixm;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Cursor f7062xm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public String[] f7063OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Uri f7064zyhKqkFVOX;

    @Override // androidx.loader.content.Loader
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo7278jtfZsNJMlC(Cursor cursor) {
        if (m7294YbLdHgwGPDjtfZsN()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f7062xm;
        this.f7062xm = cursor;
        if (m7282DjtfZs()) {
            super.mo7278jtfZsNJMlC(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo7259lCixm(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // androidx.loader.content.Loader
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void mo7276DjtfZsNJMl() {
        m7281EcrQTnpuWeUzy();
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Cursor mo7263zyhKqkFVO() {
        synchronized (this) {
            if (m7269jtfZsNJMlC()) {
                throw new OperationCanceledException();
            }
            this.f7059sNJMlCixm = new CancellationSignal();
        }
        try {
            Cursor cursorM4021EcrQTnpuWeUzy = ContentResolverCompat.m4021EcrQTnpuWeUzy(m7285lCixm().getContentResolver(), this.f7064zyhKqkFVOX, this.f7063OXoBRSAaYbL, this.f7060DjtfZsNJMl, this.f7061ixm, this.f7058lCixm, this.f7059sNJMlCixm);
            if (cursorM4021EcrQTnpuWeUzy != null) {
                try {
                    cursorM4021EcrQTnpuWeUzy.getCount();
                    cursorM4021EcrQTnpuWeUzy.registerContentObserver(this.f7057EcrQTnpuWeU);
                } catch (RuntimeException e) {
                    cursorM4021EcrQTnpuWeUzy.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.f7059sNJMlCixm = null;
            }
            return cursorM4021EcrQTnpuWeUzy;
        } catch (Throwable th) {
            synchronized (this) {
                this.f7059sNJMlCixm = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo7265EcrQTnpuWeUz() {
        super.mo7265EcrQTnpuWeUz();
        synchronized (this) {
            try {
                CancellationSignal cancellationSignal = this.f7059sNJMlCixm;
                if (cancellationSignal != null) {
                    cancellationSignal.m4542zyhKqkFVOX();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader, androidx.loader.content.Loader
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo7268qkFVOXoBRSAaY(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo7268qkFVOXoBRSAaY(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f7064zyhKqkFVOX);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f7063OXoBRSAaYbL));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f7060DjtfZsNJMl);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f7061ixm));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f7058lCixm);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f7062xm);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f7069puWeUzyhK);
    }

    @Override // androidx.loader.content.Loader
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void mo7279OXoBRSAaYbL() {
        Cursor cursor = this.f7062xm;
        if (cursor != null) {
            mo7278jtfZsNJMlC(cursor);
        }
        if (m7295AaYbLdHgwGPDjtfZ() || this.f7062xm == null) {
            m7292puWeUzyhK();
        }
    }

    @Override // androidx.loader.content.Loader
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void mo7280zyhKqkFVOX() {
        super.mo7280zyhKqkFVOX();
        mo7276DjtfZsNJMl();
        Cursor cursor = this.f7062xm;
        if (cursor != null && !cursor.isClosed()) {
            this.f7062xm.close();
        }
        this.f7062xm = null;
    }
}
