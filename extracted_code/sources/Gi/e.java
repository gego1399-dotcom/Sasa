package Gi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class e extends Ui.b {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5751f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i10, int i11) {
        super(i10);
        this.f5751f = i11;
    }

    @Override // Ui.b
    public Object a(Object obj) {
        switch (this.f5751f) {
            case 0:
                c cVar = (c) obj;
                ArrayList arrayList = cVar.f5746a;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f.f5752a.c2((int[]) it.next());
                }
                arrayList.clear();
                return cVar;
            case 1:
                int[] iArr = (int[]) obj;
                Arrays.fill(iArr, 0, iArr.length, -1);
                return iArr;
            default:
                return obj;
        }
    }

    @Override // Ui.b
    public final Object b() {
        switch (this.f5751f) {
            case 0:
                c cVar = new c();
                cVar.f5746a = new ArrayList();
                return cVar;
            case 1:
                int[] iArr = new int[768];
                for (int i10 = 0; i10 < 768; i10++) {
                    iArr[i10] = -1;
                }
                return iArr;
            case 2:
                return new char[2048];
            default:
                return new byte[4096];
        }
    }
}
