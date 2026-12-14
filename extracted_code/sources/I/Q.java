package I;

import A0.C0067k;
import android.graphics.Matrix;
import android.graphics.Path;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2830a;
import e1.C3168q;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class Q implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6758a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6759b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6760c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6761d;

    public /* synthetic */ Q(Object obj, int i10, int i11, int i12) {
        this.f6758a = i12;
        this.f6759b = obj;
        this.f6760c = i10;
        this.f6761d = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f6758a) {
            case 0:
                Q0.a0.f((Q0.a0) obj, (Q0.b0) this.f6759b, this.f6760c, this.f6761d);
                break;
            case 1:
                Q0.a0.f((Q0.a0) obj, (Q0.b0) this.f6759b, this.f6760c, this.f6761d);
                break;
            default:
                C0067k c0067k = (C0067k) this.f6759b;
                d1.p pVar = (d1.p) obj;
                C2830a c2830a = pVar.f41699a;
                int d7 = pVar.d(this.f6760c);
                int d8 = pVar.d(this.f6761d);
                CharSequence charSequence = c2830a.f41658e;
                if (d7 < 0 || d7 > d8 || d8 > charSequence.length()) {
                    StringBuilder k10 = j0.f.k(d7, d8, "start(", ") or end(", ") is out of range [0..");
                    k10.append(charSequence.length());
                    k10.append("], or start > end!");
                    j1.a.a(k10.toString());
                }
                Path path = new Path();
                C3168q c3168q = c2830a.f41657d;
                c3168q.f43892f.getSelectionPath(d7, d8, path);
                int i10 = c3168q.f43894h;
                if (i10 != 0 && !path.isEmpty()) {
                    path.offset(BitmapDescriptorFactory.HUE_RED, i10);
                }
                float f6 = pVar.f41704f;
                long floatToRawIntBits = (Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
                Matrix matrix = new Matrix();
                Intrinsics.checkNotNull(matrix);
                matrix.setTranslate(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)));
                Intrinsics.checkNotNull(matrix);
                path.transform(matrix);
                Path path2 = c0067k.f309a;
                int i11 = (int) 0;
                path2.addPath(path, Float.intBitsToFloat(i11), Float.intBitsToFloat(i11));
                break;
        }
        return Unit.INSTANCE;
    }
}
