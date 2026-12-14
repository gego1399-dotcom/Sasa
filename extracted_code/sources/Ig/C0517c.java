package Ig;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Set;

/* renamed from: Ig.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0517c extends AbstractC0518d {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8023h;

    /* renamed from: i, reason: collision with root package name */
    public r f8024i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Type[] f8025j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Type f8026k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Set f8027l;
    public final /* synthetic */ Set m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0517c(Type type, Set set, Object obj, Method method, int i10, boolean z5, Type[] typeArr, Type type2, Set set2, Set set3, int i11) {
        super(type, set, obj, method, i10, 1, z5);
        this.f8023h = i11;
        this.f8025j = typeArr;
        this.f8026k = type2;
        this.f8027l = set2;
        this.m = set3;
    }

    @Override // Ig.AbstractC0518d
    public final void a(M m, C0519e c0519e) {
        switch (this.f8023h) {
            case 0:
                super.a(m, c0519e);
                Type type = this.f8025j[0];
                Type type2 = this.f8026k;
                boolean b7 = S.b(type, type2);
                Set set = this.m;
                this.f8024i = (b7 && this.f8027l.equals(set)) ? m.c(c0519e, type2, set) : m.b(type2, set, null);
                break;
            default:
                super.a(m, c0519e);
                Type[] typeArr = this.f8025j;
                boolean b8 = S.b(typeArr[0], this.f8026k);
                Set set2 = this.f8027l;
                this.f8024i = (b8 && set2.equals(this.m)) ? m.c(c0519e, typeArr[0], set2) : m.b(typeArr[0], set2, null);
                break;
        }
    }

    @Override // Ig.AbstractC0518d
    public Object b(y yVar) {
        switch (this.f8023h) {
            case 1:
                return c(this.f8024i.fromJson(yVar));
            default:
                return super.b(yVar);
        }
    }

    @Override // Ig.AbstractC0518d
    public void d(E e10, Object obj) {
        switch (this.f8023h) {
            case 0:
                this.f8024i.toJson(e10, c(obj));
                break;
            default:
                super.d(e10, obj);
                break;
        }
    }
}
