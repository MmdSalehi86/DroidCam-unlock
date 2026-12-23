package androidx.work;

/* JADX INFO: loaded from: classes.dex */
public final class PeriodicWorkRequest extends WorkRequest {

    public static final class Builder extends WorkRequest.Builder<Builder, PeriodicWorkRequest> {
        @Override // androidx.work.WorkRequest.Builder
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Builder mo15685RSAaYb() {
            return this;
        }

        @Override // androidx.work.WorkRequest.Builder
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PeriodicWorkRequest mo15686ixm() {
            if (this.f15689zyhKqkFVOX && this.f15688ixm.f15992fZsNJMl.m15629puWeUzyhK()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new PeriodicWorkRequest(this);
        }
    }

    public PeriodicWorkRequest(Builder builder) {
        super(builder.f15686EcrQTnpuWeUzy, builder.f15688ixm, builder.f15687RSAaYb);
    }
}
