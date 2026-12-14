package A1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f487a;

    /* renamed from: b, reason: collision with root package name */
    public int f488b;

    /* renamed from: c, reason: collision with root package name */
    public float f489c;

    /* renamed from: d, reason: collision with root package name */
    public float f490d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f513f);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == 1) {
                this.f489c = obtainStyledAttributes.getFloat(index, this.f489c);
            } else if (index == 0) {
                int i11 = obtainStyledAttributes.getInt(index, this.f487a);
                this.f487a = i11;
                this.f487a = m.f503d[i11];
            } else if (index == 4) {
                this.f488b = obtainStyledAttributes.getInt(index, this.f488b);
            } else if (index == 3) {
                this.f490d = obtainStyledAttributes.getFloat(index, this.f490d);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
