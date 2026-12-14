package Ig;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Set;

/* renamed from: Ig.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0516b extends AbstractC0518d {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8022h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0516b(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z5, int i12) {
        super(type, set, obj, method, i10, i11, z5);
        this.f8022h = i12;
    }

    @Override // Ig.AbstractC0518d
    public Object b(y yVar) {
        switch (this.f8022h) {
            case 1:
                return c(yVar);
            default:
                return super.b(yVar);
        }
    }

    @Override // Ig.AbstractC0518d
    public void d(E e10, Object obj) {
        switch (this.f8022h) {
            case 0:
                r[] rVarArr = this.f8033f;
                Object[] objArr = new Object[rVarArr.length + 2];
                objArr[0] = e10;
                objArr[1] = obj;
                System.arraycopy(rVarArr, 0, objArr, 2, rVarArr.length);
                try {
                    this.f8031d.invoke(this.f8030c, objArr);
                    return;
                } catch (IllegalAccessException unused) {
                    throw new AssertionError();
                }
            default:
                super.d(e10, obj);
                return;
        }
    }
}
