package o1;

import Rh.C;
import java.util.ArrayList;
import s1.AbstractC4768a;

/* renamed from: o1.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4475l {

    /* renamed from: b, reason: collision with root package name */
    public static final C4475l f53339b = new C4475l(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C4475l f53340c = new C4475l(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C4475l f53341d = new C4475l(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f53342a;

    public C4475l(int i10) {
        this.f53342a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4475l) {
            return this.f53342a == ((C4475l) obj).f53342a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f53342a;
    }

    public final String toString() {
        int i10 = this.f53342a;
        if (i10 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return C.s(new StringBuilder("TextDecoration["), AbstractC4768a.a(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
