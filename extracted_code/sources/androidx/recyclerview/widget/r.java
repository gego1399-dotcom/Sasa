package androidx.recyclerview.widget;

/* loaded from: classes3.dex */
public abstract class r {
    public abstract boolean areContentsTheSame(int i10, int i11);

    public abstract boolean areItemsTheSame(int i10, int i11);

    public Object getChangePayload(int i10, int i11) {
        return null;
    }

    public abstract int getNewListSize();

    public abstract int getOldListSize();
}
