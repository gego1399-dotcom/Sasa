package Hh;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class B implements D {

    /* renamed from: a, reason: collision with root package name */
    public final Sh.f f6523a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6524b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f6525c;

    /* renamed from: d, reason: collision with root package name */
    public final C f6526d;

    public B(Sh.f fVar) {
        HashMap hashMap = new HashMap();
        this.f6525c = hashMap;
        this.f6526d = new C();
        this.f6523a = fVar;
        F f6 = J.f6534a;
        I i10 = new I();
        i10.f6533a = false;
        I i11 = new I[]{i10}[0];
        i11.getClass();
        hashMap.put(4294967556L, i11);
    }

    public final void a(boolean z5, Long l10, Long l11, long j10) {
        y yVar = new y();
        yVar.f6639a = j10;
        yVar.f6640b = z5 ? 1 : 2;
        yVar.f6642d = l10.longValue();
        yVar.f6641c = l11.longValue();
        yVar.f6645g = null;
        yVar.f6643e = true;
        yVar.f6644f = 1;
        if (l11.longValue() != 0 && l10.longValue() != 0) {
            if (!z5) {
                l10 = null;
            }
            b(l11, l10);
        }
        this.f6523a.f("flutter/keydata", yVar.a(), null);
    }

    public final void b(Long l10, Long l11) {
        HashMap hashMap = this.f6524b;
        if (l11 != null) {
            if (((Long) hashMap.put(l10, l11)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) hashMap.remove(l10)) == null) {
            throw new AssertionError("The key was empty");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02d5  */
    @Override // Hh.D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.view.KeyEvent r30, final Dc.c r31) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Hh.B.d(android.view.KeyEvent, Dc.c):void");
    }
}
