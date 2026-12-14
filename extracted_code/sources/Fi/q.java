package Fi;

import B.O0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class q extends O0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5241b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i10) {
        super(4);
        this.f5241b = i10;
    }

    @Override // B.O0
    public void K2(String name) {
        switch (this.f5241b) {
            case 0:
                Intrinsics.d(name, "name");
                List list = t.f5242a;
                int i10 = 0;
                int i11 = 0;
                while (i10 < name.length()) {
                    char charAt = name.charAt(i10);
                    int i12 = i11 + 1;
                    if (Intrinsics.e(charAt, 32) <= 0 || StringsKt.x1("\"(),/:;<=>?@[\\]{}", charAt)) {
                        StringBuilder v10 = Rh.C.v("Header name '", name, "' contains illegal character '");
                        v10.append(name.charAt(i11));
                        v10.append("' (code ");
                        throw new z(j0.f.j(v10, name.charAt(i11) & 255, ')'));
                    }
                    i10++;
                    i11 = i12;
                }
                return;
            default:
                super.K2(name);
                return;
        }
    }

    @Override // B.O0
    public void L2(String value) {
        switch (this.f5241b) {
            case 0:
                Intrinsics.d(value, "value");
                List list = t.f5242a;
                int i10 = 0;
                int i11 = 0;
                while (i10 < value.length()) {
                    char charAt = value.charAt(i10);
                    int i12 = i11 + 1;
                    if (Intrinsics.e(charAt, 32) < 0 && charAt != '\t') {
                        StringBuilder v10 = Rh.C.v("Header value '", value, "' contains illegal character '");
                        v10.append(value.charAt(i11));
                        v10.append("' (code ");
                        throw new A(j0.f.j(v10, value.charAt(i11) & 255, ')'));
                    }
                    i10++;
                    i11 = i12;
                }
                return;
            default:
                super.L2(value);
                return;
        }
    }

    public r b3() {
        Map values = (Map) this.f1059a;
        Intrinsics.d(values, "values");
        return new r(values);
    }
}
