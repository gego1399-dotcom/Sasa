package Wk;

import kotlin.collections.AbstractC4072b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Wk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1041b extends AbstractC4072b {

    /* renamed from: c, reason: collision with root package name */
    public int f18045c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1042c f18046d;

    public C1041b(C1042c c1042c) {
        this.f18046d = c1042c;
    }

    @Override // kotlin.collections.AbstractC4072b
    public final void a() {
        int i10;
        Object[] objArr;
        do {
            i10 = this.f18045c + 1;
            this.f18045c = i10;
            objArr = this.f18046d.f18047a;
            if (i10 >= objArr.length) {
                break;
            }
        } while (objArr[i10] == null);
        if (i10 >= objArr.length) {
            this.f50834a = 2;
            return;
        }
        Object obj = objArr[i10];
        Intrinsics.b(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
        this.f50835b = obj;
        this.f50834a = 1;
    }
}
