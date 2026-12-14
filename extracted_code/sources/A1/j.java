package A1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import w1.AbstractC5079a;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f482e;

    /* renamed from: a, reason: collision with root package name */
    public int f483a;

    /* renamed from: b, reason: collision with root package name */
    public int f484b;

    /* renamed from: c, reason: collision with root package name */
    public float f485c;

    /* renamed from: d, reason: collision with root package name */
    public float f486d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f482e = sparseIntArray;
        sparseIntArray.append(2, 1);
        sparseIntArray.append(4, 2);
        sparseIntArray.append(5, 3);
        sparseIntArray.append(1, 4);
        sparseIntArray.append(0, 5);
        sparseIntArray.append(3, 6);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f512e);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            switch (f482e.get(index)) {
                case 1:
                    this.f486d = obtainStyledAttributes.getFloat(index, this.f486d);
                    break;
                case 2:
                    this.f484b = obtainStyledAttributes.getInt(index, this.f484b);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        String str = AbstractC5079a.f56917a[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f483a = m.f(obtainStyledAttributes, index, this.f483a);
                    break;
                case 6:
                    this.f485c = obtainStyledAttributes.getFloat(index, this.f485c);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
