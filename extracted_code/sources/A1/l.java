package A1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* loaded from: classes3.dex */
public final class l {
    public static final SparseIntArray m;

    /* renamed from: a, reason: collision with root package name */
    public float f491a;

    /* renamed from: b, reason: collision with root package name */
    public float f492b;

    /* renamed from: c, reason: collision with root package name */
    public float f493c;

    /* renamed from: d, reason: collision with root package name */
    public float f494d;

    /* renamed from: e, reason: collision with root package name */
    public float f495e;

    /* renamed from: f, reason: collision with root package name */
    public float f496f;

    /* renamed from: g, reason: collision with root package name */
    public float f497g;

    /* renamed from: h, reason: collision with root package name */
    public float f498h;

    /* renamed from: i, reason: collision with root package name */
    public float f499i;

    /* renamed from: j, reason: collision with root package name */
    public float f500j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f501k;

    /* renamed from: l, reason: collision with root package name */
    public float f502l;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f515h);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            switch (m.get(index)) {
                case 1:
                    this.f491a = obtainStyledAttributes.getFloat(index, this.f491a);
                    break;
                case 2:
                    this.f492b = obtainStyledAttributes.getFloat(index, this.f492b);
                    break;
                case 3:
                    this.f493c = obtainStyledAttributes.getFloat(index, this.f493c);
                    break;
                case 4:
                    this.f494d = obtainStyledAttributes.getFloat(index, this.f494d);
                    break;
                case 5:
                    this.f495e = obtainStyledAttributes.getFloat(index, this.f495e);
                    break;
                case 6:
                    this.f496f = obtainStyledAttributes.getDimension(index, this.f496f);
                    break;
                case 7:
                    this.f497g = obtainStyledAttributes.getDimension(index, this.f497g);
                    break;
                case 8:
                    this.f498h = obtainStyledAttributes.getDimension(index, this.f498h);
                    break;
                case 9:
                    this.f499i = obtainStyledAttributes.getDimension(index, this.f499i);
                    break;
                case 10:
                    this.f500j = obtainStyledAttributes.getDimension(index, this.f500j);
                    break;
                case 11:
                    this.f501k = true;
                    this.f502l = obtainStyledAttributes.getDimension(index, this.f502l);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
