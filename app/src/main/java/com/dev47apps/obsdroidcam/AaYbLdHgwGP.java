package com.dev47apps.obsdroidcam;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㦺A㻬Ñ㘜aᰋê㨣ãヮæ㠷YზÐ㙈bᶀÓ㩋LᘮdᥓHᾁìᡤgẗw㟞á㔫GヅP, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public interface AaYbLdHgwGP extends Rj, ReadableByteChannel {
    boolean exhausted();

    oBRSAaYbLdH getBuffer();

    InputStream inputStream();

    byte readByte();

    byte[] readByteArray();

    byte[] readByteArray(long j);

    C0100 readByteString();

    C0100 readByteString(long j);

    long readDecimalLong();

    long readHexadecimalUnsignedLong();

    int readInt();

    short readShort();

    String readString(Charset charset);

    String readUtf8Line();

    String readUtf8LineStrict();

    String readUtf8LineStrict(long j);

    void require(long j);

    void skip(long j);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    int mo18354RSAaYbLdHgwGP(C0708hb c0708hb);

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    boolean mo18356AaYbLdHgwGPDjtfZ(long j, C0100 c0100);

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    long mo18357VOXoBRSAaYb(InterfaceC1524zj interfaceC1524zj);
}
