package a1;

import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f19739a;

    /* renamed from: b, reason: collision with root package name */
    public final Function2 f19740b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f19741c;

    public z(String str, Function2 function2) {
        this.f19739a = str;
        this.f19740b = function2;
    }

    public final void a(InterfaceC1098A interfaceC1098A, Object obj) {
        ((C1111k) interfaceC1098A).s(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f19739a;
    }

    public /* synthetic */ z(String str) {
        this(str, u.u);
    }

    public z(String str, int i10) {
        this(str);
        this.f19741c = true;
    }

    public z(String str, boolean z5, Function2 function2) {
        this(str, function2);
        this.f19741c = z5;
    }
}
