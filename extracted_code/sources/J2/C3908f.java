package j2;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* renamed from: j2.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3908f extends Qb.a {

    /* renamed from: b, reason: collision with root package name */
    public final TextView f49758b;

    /* renamed from: c, reason: collision with root package name */
    public final C3906d f49759c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f49760d = true;

    public C3908f(TextView textView) {
        this.f49758b = textView;
        this.f49759c = new C3906d(textView);
    }

    @Override // Qb.a
    public final void B(boolean z5) {
        if (z5) {
            TextView textView = this.f49758b;
            textView.setTransformationMethod(G(textView.getTransformationMethod()));
        }
    }

    @Override // Qb.a
    public final void C(boolean z5) {
        this.f49760d = z5;
        TextView textView = this.f49758b;
        textView.setTransformationMethod(G(textView.getTransformationMethod()));
        textView.setFilters(q(textView.getFilters()));
    }

    @Override // Qb.a
    public final TransformationMethod G(TransformationMethod transformationMethod) {
        return this.f49760d ? ((transformationMethod instanceof j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new j(transformationMethod) : transformationMethod instanceof j ? ((j) transformationMethod).f49766a : transformationMethod;
    }

    @Override // Qb.a
    public final InputFilter[] q(InputFilter[] inputFilterArr) {
        if (!this.f49760d) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof C3906d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                if (sparseArray.indexOfKey(i12) < 0) {
                    inputFilterArr2[i11] = inputFilterArr[i12];
                    i11++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i13 = 0;
        while (true) {
            C3906d c3906d = this.f49759c;
            if (i13 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c3906d;
                return inputFilterArr3;
            }
            if (inputFilterArr[i13] == c3906d) {
                return inputFilterArr;
            }
            i13++;
        }
    }

    @Override // Qb.a
    public final boolean t() {
        return this.f49760d;
    }
}
