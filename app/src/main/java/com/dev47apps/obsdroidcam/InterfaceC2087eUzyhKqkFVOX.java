package com.dev47apps.obsdroidcam;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㒍eኪU㚏È㶾ÉᗪÚ㓭zᄢûᮿy㒝ÅᡔÃ㭄ÄᲷïዀÝቮh㿜ôቖK㐫Ï㠂Â㗟q㯺ÍᦦkᢞFⰕV㭊ç㪚OᗙÕᰏØ㭶X㘫Þ㡌öᾉÒ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2087eUzyhKqkFVOX extends InterfaceC1524zj, WritableByteChannel {
    InterfaceC2087eUzyhKqkFVOX emit();

    InterfaceC2087eUzyhKqkFVOX emitCompleteSegments();

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    void flush();

    oBRSAaYbLdH getBuffer();

    InterfaceC2087eUzyhKqkFVOX write(byte[] bArr);

    InterfaceC2087eUzyhKqkFVOX write(byte[] bArr, int i, int i2);

    InterfaceC2087eUzyhKqkFVOX writeByte(int i);

    InterfaceC2087eUzyhKqkFVOX writeDecimalLong(long j);

    InterfaceC2087eUzyhKqkFVOX writeHexadecimalUnsignedLong(long j);

    InterfaceC2087eUzyhKqkFVOX writeInt(int i);

    InterfaceC2087eUzyhKqkFVOX writeShort(int i);

    InterfaceC2087eUzyhKqkFVOX writeUtf8(String str);

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    long mo18305hKqkFVOXoB(Rj rj);

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    InterfaceC2087eUzyhKqkFVOX mo18306eUzyhK(C0100 c0100);
}
