package androidx.work.impl;

import androidx.p002lifecycle.MutableLiveData;
import androidx.work.Operation;
import androidx.work.impl.utils.futures.SettableFuture;

/* JADX INFO: loaded from: classes.dex */
public class OperationImpl implements Operation {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final MutableLiveData f15709ixm = new MutableLiveData();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final SettableFuture f15708RSAaYb = SettableFuture.m16113lCixm();

    public OperationImpl() {
        m15728zyhKqkFVOX(Operation.f15655EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m15728zyhKqkFVOX(Operation.State state) {
        this.f15709ixm.mo7125qkFVOXoB(state);
        if (state instanceof Operation.State.SUCCESS) {
            this.f15708RSAaYb.mo16104zyhKqkFVOX((Operation.State.SUCCESS) state);
        } else if (state instanceof Operation.State.FAILURE) {
            this.f15708RSAaYb.mo16103OXoBRSAaYbL(((Operation.State.FAILURE) state).m15689zyhKqkFVOX());
        }
    }
}
