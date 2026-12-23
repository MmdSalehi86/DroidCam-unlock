package androidx.room;

import androidx.sqlite.db.SupportSQLiteStatement;

/* JADX INFO: loaded from: classes.dex */
public abstract class EntityInsertionAdapter<T> extends SharedSQLiteStatement {
    public EntityInsertionAdapter(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m14767puWeUzyhK(Object obj) {
        SupportSQLiteStatement supportSQLiteStatementM14879zyhKqkFVOX = m14879zyhKqkFVOX();
        try {
            mo14768qkFVOXoBRSAaY(supportSQLiteStatementM14879zyhKqkFVOX, obj);
            supportSQLiteStatementM14879zyhKqkFVOX.mo14946jtfZsNJMl();
        } finally {
            m14880jtfZsNJMlC(supportSQLiteStatementM14879zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public abstract void mo14768qkFVOXoBRSAaY(SupportSQLiteStatement supportSQLiteStatement, Object obj);
}
