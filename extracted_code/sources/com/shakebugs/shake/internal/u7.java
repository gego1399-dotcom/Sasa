package com.shakebugs.shake.internal;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u7 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final C2786r2 f41247b;

    /* renamed from: c, reason: collision with root package name */
    private final x8 f41248c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f41249a;

        public a(String str) {
            this.f41249a = str;
        }

        public final String a() {
            return this.f41249a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f41249a, ((a) obj).f41249a);
        }

        public int hashCode() {
            String str = this.f41249a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return Rh.C.s(new StringBuilder("Params(token="), this.f41249a, ')');
        }
    }

    public u7(C2786r2 firebaseTokenStorage, x8 syncUserUseCase) {
        Intrinsics.d(firebaseTokenStorage, "firebaseTokenStorage");
        Intrinsics.d(syncUserUseCase, "syncUserUseCase");
        this.f41247b = firebaseTokenStorage;
        this.f41248c = syncUserUseCase;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        a((a) obj);
        return Unit.INSTANCE;
    }

    public void a(a aVar) {
        d4.a("Setting Firebase token.");
        dl.J.x(a(), null, null, new C2(aVar, this, null), 3);
    }
}
