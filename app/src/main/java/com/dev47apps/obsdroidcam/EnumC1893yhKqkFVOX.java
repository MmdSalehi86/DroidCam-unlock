package com.dev47apps.obsdroidcam;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ἠyἥÅᤜÃሮÄ㐓ïᝎÝⴸh㴠ôⷒKᲽÏᮐÂ㶆qឆÍẬkⷅF㞓VⳉçᩂO㚆ÕㄏØᜰX㵖ÞᠩöᆖÒሇä, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1893yhKqkFVOX implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
