package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class Id3Peeker {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f11852zyhKqkFVOX = new ParsableByteArray(10);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Metadata m12167zyhKqkFVOX(ExtractorInput extractorInput, Id3Decoder.FramePredicate framePredicate) throws Throwable {
        Metadata metadataM12387oBRSAaY = null;
        int i = 0;
        while (true) {
            try {
                extractorInput.mo12092zyhKq(this.f11852zyhKqkFVOX.m8269oBRSAaY(), 0, 10);
                this.f11852zyhKqkFVOX.m8246x6428a58a(0);
                if (this.f11852zyhKqkFVOX.m8242eUzyhK() != 4801587) {
                    break;
                }
                this.f11852zyhKqkFVOX.m8261ixm(3);
                int iM8243ZsNJMlCixm = this.f11852zyhKqkFVOX.m8243ZsNJMlCixm();
                int i2 = iM8243ZsNJMlCixm + 10;
                if (metadataM12387oBRSAaY == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f11852zyhKqkFVOX.m8269oBRSAaY(), 0, bArr, 0, 10);
                    extractorInput.mo12092zyhKq(bArr, 10, iM8243ZsNJMlCixm);
                    metadataM12387oBRSAaY = new Id3Decoder(framePredicate).m12387oBRSAaY(bArr, i2);
                } else {
                    extractorInput.mo12094qkFVOXoBRSAaY(iM8243ZsNJMlCixm);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12094qkFVOXoBRSAaY(i);
        return metadataM12387oBRSAaY;
    }
}
