package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes2.dex */
final class zab implements PendingResult.StatusListener {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ Batch f25596zyhKqkFVOX;

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27974zyhKqkFVOX(Status status) {
        synchronized (this.f25596zyhKqkFVOX.f25179lCixm) {
            try {
                if (this.f25596zyhKqkFVOX.m28015puWeUzyhK()) {
                    return;
                }
                if (status.m27988qkFVOXoB()) {
                    this.f25596zyhKqkFVOX.f25180DjtfZsNJMl = true;
                } else if (!status.m27989sNJMlC()) {
                    this.f25596zyhKqkFVOX.f25182OXoBRSAaYbL = true;
                }
                this.f25596zyhKqkFVOX.f25183zyhKqkFVOX--;
                Batch batch = this.f25596zyhKqkFVOX;
                if (batch.f25183zyhKqkFVOX == 0) {
                    if (batch.f25180DjtfZsNJMl) {
                        super/*com.google.android.gms.common.api.internal.BasePendingResult*/.mo27924RSAaYb();
                    } else {
                        Status status2 = batch.f25182OXoBRSAaYbL ? new Status(13) : Status.f25244jtfZsNJMlC;
                        Batch batch2 = this.f25596zyhKqkFVOX;
                        batch2.m28012fZsNJMl(new BatchResult(status2, batch2.f25181ixm));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
