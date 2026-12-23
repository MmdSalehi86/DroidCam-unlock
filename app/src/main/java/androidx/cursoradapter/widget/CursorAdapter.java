package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import androidx.media3.database.KFkI.NSeizlmZ;

/* JADX INFO: loaded from: classes.dex */
public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilter.CursorFilterClient {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public CursorFilter f5672lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Cursor f5673VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Context f5674RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public DataSetObserver f5675zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public FilterQueryProvider f5676ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f5677EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f5678LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public ChangeObserver f5679jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f5680hKqkFVOX;

    public class ChangeObserver extends ContentObserver {
        public ChangeObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            CursorAdapter.this.m5704DjtfZs();
        }
    }

    public class MyDataSetObserver extends DataSetObserver {
        public MyDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter cursorAdapter = CursorAdapter.this;
            cursorAdapter.f5680hKqkFVOX = true;
            cursorAdapter.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter cursorAdapter = CursorAdapter.this;
            cursorAdapter.f5680hKqkFVOX = false;
            cursorAdapter.notifyDataSetInvalidated();
        }
    }

    public CursorAdapter(Context context, Cursor cursor, boolean z) {
        m5706jtfZsNJMlC(context, cursor, z ? 1 : 2);
    }

    public CharSequence convertToString(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f5680hKqkFVOX || (cursor = this.f5673VOXoBRSAa) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f5680hKqkFVOX) {
            return null;
        }
        this.f5673VOXoBRSAa.moveToPosition(i);
        if (view == null) {
            view = mo5707qkFVOXoBRSAaY(this.f5674RSAaY, this.f5673VOXoBRSAa, viewGroup);
        }
        mo1472RSAaYb(view, this.f5674RSAaY, this.f5673VOXoBRSAa);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f5672lCixm == null) {
            this.f5672lCixm = new CursorFilter(this);
        }
        return this.f5672lCixm;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f5680hKqkFVOX || (cursor = this.f5673VOXoBRSAa) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f5673VOXoBRSAa;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.f5680hKqkFVOX && (cursor = this.f5673VOXoBRSAa) != null && cursor.moveToPosition(i)) {
            return this.f5673VOXoBRSAa.getLong(this.f5678LdHgwGPDjtfZsNJM);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f5680hKqkFVOX) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f5673VOXoBRSAa.moveToPosition(i)) {
            if (view == null) {
                view = mo1473lCixm(this.f5674RSAaY, this.f5673VOXoBRSAa, viewGroup);
            }
            mo1472RSAaYb(view, this.f5674RSAaY, this.f5673VOXoBRSAa);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Cursor mo5703EcrQTnpuWeUzy() {
        return this.f5673VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m5704DjtfZs() {
        Cursor cursor;
        if (!this.f5677EcrQTnpuWeUz || (cursor = this.f5673VOXoBRSAa) == null || cursor.isClosed()) {
            return;
        }
        this.f5680hKqkFVOX = this.f5673VOXoBRSAa.requery();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract void mo1472RSAaYb(View view, Context context, Cursor cursor);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public abstract View mo1473lCixm(Context context, Cursor cursor, ViewGroup viewGroup);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Cursor mo5705RSAaYbLdHgwGP(Cursor cursor) {
        Cursor cursor2 = this.f5673VOXoBRSAa;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            ChangeObserver changeObserver = this.f5679jtfZsNJMlC;
            if (changeObserver != null) {
                cursor2.unregisterContentObserver(changeObserver);
            }
            DataSetObserver dataSetObserver = this.f5675zyhKqkFVO;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f5673VOXoBRSAa = cursor;
        if (cursor == null) {
            this.f5678LdHgwGPDjtfZsNJM = -1;
            this.f5680hKqkFVOX = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        ChangeObserver changeObserver2 = this.f5679jtfZsNJMlC;
        if (changeObserver2 != null) {
            cursor.registerContentObserver(changeObserver2);
        }
        DataSetObserver dataSetObserver2 = this.f5675zyhKqkFVO;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f5678LdHgwGPDjtfZsNJM = cursor.getColumnIndexOrThrow("_id");
        this.f5680hKqkFVOX = true;
        notifyDataSetChanged();
        return cursor2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Cursor mo1484ixm(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f5676ZsNJMlCixm;
        return filterQueryProvider != null ? filterQueryProvider.runQuery(charSequence) : this.f5673VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo1486zyhKqkFVOX(Cursor cursor) {
        Cursor cursorMo5705RSAaYbLdHgwGP = mo5705RSAaYbLdHgwGP(cursor);
        if (cursorMo5705RSAaYbLdHgwGP != null) {
            cursorMo5705RSAaYbLdHgwGP.close();
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public View mo5707qkFVOXoBRSAaY(Context context, Cursor cursor, ViewGroup viewGroup) {
        return mo1473lCixm(context, cursor, viewGroup);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m5706jtfZsNJMlC(Context context, Cursor cursor, int i) {
        if ((i & 1) == 1) {
            i |= 2;
            this.f5677EcrQTnpuWeUz = true;
        } else {
            this.f5677EcrQTnpuWeUz = false;
        }
        boolean z = cursor != null;
        this.f5673VOXoBRSAa = cursor;
        this.f5680hKqkFVOX = z;
        this.f5674RSAaY = context;
        this.f5678LdHgwGPDjtfZsNJM = z ? cursor.getColumnIndexOrThrow(NSeizlmZ.ZiNTBuJxSzT) : -1;
        if ((i & 2) == 2) {
            this.f5679jtfZsNJMlC = new ChangeObserver();
            this.f5675zyhKqkFVO = new MyDataSetObserver();
        } else {
            this.f5679jtfZsNJMlC = null;
            this.f5675zyhKqkFVO = null;
        }
        if (z) {
            ChangeObserver changeObserver = this.f5679jtfZsNJMlC;
            if (changeObserver != null) {
                cursor.registerContentObserver(changeObserver);
            }
            DataSetObserver dataSetObserver = this.f5675zyhKqkFVO;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }
}
