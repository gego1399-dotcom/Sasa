package B;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.C4822c;
import t0.InterfaceC4839t;

/* renamed from: B.w0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0168w0 {
    public static final Object a(float f6, float f10, float f11, InterfaceC0148m interfaceC0148m, Function2 function2, Cj.i iVar) {
        Q0 q02 = AbstractC0130d.f1155j;
        Float f12 = new Float(f6);
        Float f13 = new Float(f10);
        Float f14 = new Float(f11);
        Function1 function1 = q02.f1066a;
        AbstractC0159s abstractC0159s = (AbstractC0159s) function1.invoke(f14);
        if (abstractC0159s == null) {
            abstractC0159s = ((AbstractC0159s) function1.invoke(f12)).c();
        }
        AbstractC0159s abstractC0159s2 = abstractC0159s;
        Object b7 = b(new C0150n(q02, f12, abstractC0159s2, 56), new C0170x0(interfaceC0148m, q02, f12, f13, abstractC0159s2), Long.MIN_VALUE, new C0155p0(0, function2), iVar);
        if (b7 != Bj.h.getCOROUTINE_SUSPENDED()) {
            b7 = Unit.INSTANCE;
        }
        return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0120 A[Catch: CancellationException -> 0x003f, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x003f, blocks: (B:16:0x003a, B:18:0x0109, B:20:0x0120, B:25:0x0143, B:27:0x0156, B:29:0x0160, B:36:0x016d, B:37:0x0172, B:39:0x0173), top: B:15:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(B.C0150n r23, B.InterfaceC0140i r24, long r25, final kotlin.jvm.functions.Function1 r27, Cj.c r28) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.AbstractC0168w0.b(B.n, B.i, long, kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    public static Object c(C0150n c0150n, C0167w c0167w, Function1 function1, Cj.c cVar) {
        Object b7 = b(c0150n, new C0165v(c0167w, c0150n.f1234a, ((h0.H0) c0150n.f1235b).getValue(), c0150n.f1236c), Long.MIN_VALUE, function1, cVar);
        return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
    }

    public static final Object d(C0150n c0150n, Float f6, InterfaceC0148m interfaceC0148m, boolean z5, Function1 function1, Cj.c cVar) {
        Object b7 = b(c0150n, new C0170x0(interfaceC0148m, c0150n.f1234a, ((h0.H0) c0150n.f1235b).getValue(), f6, c0150n.f1236c), z5 ? c0150n.f1237d : Long.MIN_VALUE, function1, cVar);
        return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
    }

    public static /* synthetic */ Object e(C0150n c0150n, Float f6, InterfaceC0148m interfaceC0148m, com.shakebugs.shake.internal.D d7, Cj.c cVar, int i10) {
        boolean z5 = (i10 & 4) == 0;
        Function1 function1 = d7;
        if ((i10 & 8) != 0) {
            function1 = new C0157q0(0);
        }
        return d(c0150n, f6, interfaceC0148m, z5, function1, cVar);
    }

    public static final void f(C0146l c0146l, long j10, float f6, InterfaceC0140i interfaceC0140i, C0150n c0150n, Function1 function1) {
        long d7 = f6 == BitmapDescriptorFactory.HUE_RED ? interfaceC0140i.d() : (long) ((j10 - c0146l.f1221c) / f6);
        c0146l.f1225g = j10;
        ((h0.H0) c0146l.f1223e).setValue(interfaceC0140i.f(d7));
        c0146l.f1224f = interfaceC0140i.b(d7);
        if (interfaceC0140i.c(d7)) {
            c0146l.f1226h = c0146l.f1225g;
            ((h0.H0) c0146l.f1227i).setValue(Boolean.FALSE);
        }
        h(c0146l, c0150n);
        function1.invoke(c0146l);
    }

    public static final float g(Aj.k kVar) {
        InterfaceC4839t interfaceC4839t = (InterfaceC4839t) kVar.get(C4822c.f54984p);
        float h6 = interfaceC4839t != null ? interfaceC4839t.h() : 1.0f;
        if (h6 >= BitmapDescriptorFactory.HUE_RED) {
            return h6;
        }
        X.b("negative scale factor");
        return h6;
    }

    public static final void h(C0146l c0146l, C0150n c0150n) {
        ((h0.H0) c0150n.f1235b).setValue(((h0.H0) c0146l.f1223e).getValue());
        AbstractC0159s abstractC0159s = c0150n.f1236c;
        AbstractC0159s abstractC0159s2 = c0146l.f1224f;
        int b7 = abstractC0159s.b();
        for (int i10 = 0; i10 < b7; i10++) {
            abstractC0159s.e(abstractC0159s2.a(i10), i10);
        }
        c0150n.f1238e = c0146l.f1226h;
        c0150n.f1237d = c0146l.f1225g;
        c0150n.f1239f = ((Boolean) ((h0.H0) c0146l.f1227i).getValue()).booleanValue();
    }
}
