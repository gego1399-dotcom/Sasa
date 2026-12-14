package Vj;

import Uj.A0;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import vi.C5066c;

/* loaded from: classes4.dex */
public final class u implements e {

    /* renamed from: a, reason: collision with root package name */
    public final e f17087a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f17088b;

    /* renamed from: c, reason: collision with root package name */
    public final C5066c f17089c;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        if ((r9 instanceof Vj.d) != false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public u(Vj.e r9, ak.InterfaceC1184c r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Vj.u.<init>(Vj.e, ak.c, boolean):void");
    }

    @Override // Vj.e
    public final List a() {
        return this.f17087a.a();
    }

    @Override // Vj.e
    public final Member b() {
        return this.f17087a.b();
    }

    @Override // Vj.e
    public final Object call(Object[] args) {
        Object invoke;
        Intrinsics.d(args, "args");
        C5066c c5066c = this.f17089c;
        Qj.g gVar = (Qj.g) c5066c.f56856b;
        Method[] methodArr = (Method[]) c5066c.f56857c;
        Method method = (Method) c5066c.f56858d;
        Object[] copyOf = Arrays.copyOf(args, args.length);
        Intrinsics.c(copyOf, "copyOf(this, size)");
        int i10 = gVar.f12957a;
        int i11 = gVar.f12958b;
        if (i10 <= i11) {
            while (true) {
                Method method2 = methodArr[i10];
                Object obj = args[i10];
                if (method2 != null) {
                    if (obj != null) {
                        obj = method2.invoke(obj, null);
                    } else {
                        Class<?> returnType = method2.getReturnType();
                        Intrinsics.c(returnType, "method.returnType");
                        obj = A0.f(returnType);
                    }
                }
                copyOf[i10] = obj;
                if (i10 == i11) {
                    break;
                }
                i10++;
            }
        }
        Object call = this.f17087a.call(copyOf);
        return (method == null || (invoke = method.invoke(null, call)) == null) ? call : invoke;
    }

    @Override // Vj.e
    public final Type getReturnType() {
        return this.f17087a.getReturnType();
    }
}
