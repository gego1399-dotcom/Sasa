package androidx.appcompat.widget;

import R1.InterfaceC0750c0;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import r3.AbstractC4694c;
import xl.AbstractC5231E;
import xl.C5227A;
import xl.C5238f;
import yl.AbstractC5355a;

/* renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1216a implements InterfaceC0750c0 {

    /* renamed from: a, reason: collision with root package name */
    public int f20475a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f20476b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f20477c;

    public C1216a(MessageDigest messageDigest, int i10) {
        this.f20477c = messageDigest;
        this.f20475a = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0090 -> B:10:0x0096). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(androidx.appcompat.widget.C1216a r12, kotlin.b r13, Cj.a r14) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C1216a.b(androidx.appcompat.widget.a, kotlin.b, Cj.a):java.lang.Object");
    }

    @Override // R1.InterfaceC0750c0
    public void a() {
        this.f20476b = true;
    }

    public xl.n c() {
        xl.n c5227a;
        Object obj;
        AbstractC5355a abstractC5355a = (AbstractC5355a) this.f20477c;
        byte w6 = abstractC5355a.w();
        if (w6 == 1) {
            return e(true);
        }
        if (w6 == 0) {
            return e(false);
        }
        if (w6 != 6) {
            if (w6 == 8) {
                return d();
            }
            AbstractC5355a.r(abstractC5355a, "Cannot read Json element because of unexpected ".concat(yl.s.h(w6)), 0, null, 6);
            throw null;
        }
        int i10 = this.f20475a + 1;
        this.f20475a = i10;
        if (i10 == 200) {
            yl.y yVar = new yl.y(this, null);
            Unit unit = Unit.INSTANCE;
            Object obj2 = kotlin.a.f50806a;
            kotlin.b bVar = new kotlin.b();
            bVar.f50807a = yVar;
            bVar.f50808b = unit;
            bVar.f50809c = bVar;
            Object obj3 = kotlin.a.f50806a;
            bVar.f50810d = obj3;
            while (true) {
                obj = bVar.f50810d;
                Continuation continuation = bVar.f50809c;
                if (continuation == null) {
                    break;
                }
                if (Result.m68equalsimpl0(obj3, obj)) {
                    try {
                        yl.y yVar2 = bVar.f50807a;
                        Unit unit2 = bVar.f50808b;
                        kotlin.jvm.internal.A.e(3, yVar2);
                        Object invoke = yVar2.invoke(bVar, unit2, continuation);
                        if (invoke != Bj.h.getCOROUTINE_SUSPENDED()) {
                            continuation.resumeWith(Result.m66constructorimpl(invoke));
                        }
                    } catch (Throwable th2) {
                        Result.Companion companion = Result.INSTANCE;
                        continuation.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th2)));
                    }
                } else {
                    bVar.f50810d = obj3;
                    continuation.resumeWith(obj);
                }
            }
            ResultKt.a(obj);
            c5227a = (xl.n) obj;
        } else {
            byte g8 = abstractC5355a.g((byte) 6);
            if (abstractC5355a.w() == 4) {
                AbstractC5355a.r(abstractC5355a, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!abstractC5355a.c()) {
                    break;
                }
                String l10 = this.f20476b ? abstractC5355a.l() : abstractC5355a.j();
                abstractC5355a.g((byte) 5);
                linkedHashMap.put(l10, c());
                g8 = abstractC5355a.f();
                if (g8 != 4) {
                    if (g8 != 7) {
                        AbstractC5355a.r(abstractC5355a, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (g8 == 6) {
                abstractC5355a.g((byte) 7);
            } else if (g8 == 4) {
                AbstractC4694c.g(abstractC5355a, "object");
                throw null;
            }
            c5227a = new C5227A(linkedHashMap);
        }
        this.f20475a--;
        return c5227a;
    }

    public C5238f d() {
        AbstractC5355a abstractC5355a = (AbstractC5355a) this.f20477c;
        byte f6 = abstractC5355a.f();
        if (abstractC5355a.w() == 4) {
            AbstractC5355a.r(abstractC5355a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractC5355a.c()) {
            arrayList.add(c());
            f6 = abstractC5355a.f();
            if (f6 != 4) {
                boolean z5 = f6 == 9;
                int i10 = abstractC5355a.f58595a;
                if (!z5) {
                    AbstractC5355a.r(abstractC5355a, "Expected end of the array or comma", i10, null, 4);
                    throw null;
                }
            }
        }
        if (f6 == 8) {
            abstractC5355a.g((byte) 9);
        } else if (f6 == 4) {
            AbstractC4694c.g(abstractC5355a, "array");
            throw null;
        }
        return new C5238f(arrayList);
    }

    public AbstractC5231E e(boolean z5) {
        AbstractC5355a abstractC5355a = (AbstractC5355a) this.f20477c;
        String l10 = (this.f20476b || !z5) ? abstractC5355a.l() : abstractC5355a.j();
        return (z5 || !Intrinsics.areEqual(l10, "null")) ? new xl.t(l10, z5) : xl.x.INSTANCE;
    }

    @Override // R1.InterfaceC0750c0
    public void onAnimationEnd() {
        if (this.f20476b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f20477c;
        actionBarContextView.f20268f = null;
        super/*android.view.View*/.setVisibility(this.f20475a);
    }

    @Override // R1.InterfaceC0750c0
    public void onAnimationStart() {
        super/*android.view.View*/.setVisibility(0);
        this.f20476b = false;
    }

    public C1216a(xl.k kVar, AbstractC5355a abstractC5355a) {
        this.f20477c = abstractC5355a;
        this.f20476b = kVar.f57804c;
    }

    public C1216a(Qk.F f6, int i10, boolean z5) {
        this.f20477c = f6;
        this.f20475a = i10;
        this.f20476b = z5;
    }

    public C1216a(ActionBarContextView actionBarContextView) {
        this.f20477c = actionBarContextView;
        this.f20476b = false;
    }
}
