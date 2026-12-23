package androidx.media3.common.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class AtomicFile {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final File f8122EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final File f8123zyhKqkFVOX;

    public static final class AtomicFileOutputStream extends OutputStream {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public boolean f8124EcrQTnpuWeUz = false;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final FileOutputStream f8125hKqkFVOX;

        public AtomicFileOutputStream(File file) {
            this.f8125hKqkFVOX = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f8124EcrQTnpuWeUz) {
                return;
            }
            this.f8124EcrQTnpuWeUz = true;
            flush();
            try {
                this.f8125hKqkFVOX.getFD().sync();
            } catch (IOException e) {
                Log.m8164lCixm("AtomicFile", "Failed to sync file descriptor:", e);
            }
            this.f8125hKqkFVOX.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f8125hKqkFVOX.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.f8125hKqkFVOX.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f8125hKqkFVOX.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f8125hKqkFVOX.write(bArr, i, i2);
        }
    }

    public AtomicFile(File file) {
        this.f8123zyhKqkFVOX = file;
        this.f8122EcrQTnpuWeUzy = new File(file.getPath() + ".bak");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m8067EcrQTnpuWeUzy(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f8122EcrQTnpuWeUzy.delete();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InputStream m8068RSAaYb() {
        m8072oBRSAaY();
        return new FileInputStream(this.f8123zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m8069ixm() {
        return this.f8123zyhKqkFVOX.exists() || this.f8122EcrQTnpuWeUzy.exists();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m8070zyhKqkFVOX() {
        this.f8123zyhKqkFVOX.delete();
        this.f8122EcrQTnpuWeUzy.delete();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public OutputStream m8071jtfZsNJMlC() throws IOException {
        if (this.f8123zyhKqkFVOX.exists()) {
            if (this.f8122EcrQTnpuWeUzy.exists()) {
                this.f8123zyhKqkFVOX.delete();
            } else if (!this.f8123zyhKqkFVOX.renameTo(this.f8122EcrQTnpuWeUzy)) {
                Log.m8166puWeUzyhK("AtomicFile", "Couldn't rename file " + this.f8123zyhKqkFVOX + " to backup file " + this.f8122EcrQTnpuWeUzy);
            }
        }
        try {
            return new AtomicFileOutputStream(this.f8123zyhKqkFVOX);
        } catch (FileNotFoundException e) {
            File parentFile = this.f8123zyhKqkFVOX.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f8123zyhKqkFVOX, e);
            }
            try {
                return new AtomicFileOutputStream(this.f8123zyhKqkFVOX);
            } catch (FileNotFoundException e2) {
                throw new IOException("Couldn't create " + this.f8123zyhKqkFVOX, e2);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m8072oBRSAaY() {
        if (this.f8122EcrQTnpuWeUzy.exists()) {
            this.f8123zyhKqkFVOX.delete();
            this.f8122EcrQTnpuWeUzy.renameTo(this.f8123zyhKqkFVOX);
        }
    }
}
