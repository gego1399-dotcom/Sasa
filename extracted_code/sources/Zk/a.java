package Zk;

import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class a extends q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19391b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean[] f19392c;

    public a(Function1 function1, boolean[] zArr) {
        this.f19391b = function1;
        this.f19392c = zArr;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    @Override // Zk.q
    public final boolean b(Object obj) {
        boolean booleanValue = ((Boolean) this.f19391b.invoke(obj)).booleanValue();
        boolean[] zArr = this.f19392c;
        if (booleanValue) {
            zArr[0] = true;
        }
        return !zArr[0];
    }

    @Override // Zk.q
    public final Object g() {
        return Boolean.valueOf(this.f19392c[0]);
    }
}
