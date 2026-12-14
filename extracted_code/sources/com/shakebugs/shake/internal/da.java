package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class da extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final ia f40419b;

    /* renamed from: c, reason: collision with root package name */
    private final x8 f40420c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f40421a;

        public a(String str) {
            this.f40421a = str;
        }

        public final String a() {
            return this.f40421a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f40421a, ((a) obj).f40421a);
        }

        public int hashCode() {
            String str = this.f40421a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return Rh.C.s(new StringBuilder("Params(id="), this.f40421a, ')');
        }
    }

    public da(ia userRepository, x8 syncUserUseCase) {
        Intrinsics.d(userRepository, "userRepository");
        Intrinsics.d(syncUserUseCase, "syncUserUseCase");
        this.f40419b = userRepository;
        this.f40420c = syncUserUseCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:(1:(3:12|13|14)(2:16|17))(3:18|19|20))(3:23|24|25))(6:33|(1:35)(1:51)|36|(2:41|(2:43|44)(2:45|(2:47|22)(1:48)))|49|50)|26|(2:28|29)(3:30|(2:32|22)|20)))|54|6|7|(0)(0)|26|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00af, code lost:
    
        if (com.shakebugs.shake.internal.v8.a(r9, null, r0, 1, null) != r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0031, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ba, code lost:
    
        com.shakebugs.shake.internal.d4.a("Failed to update user id. " + r9.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:12:0x002c, B:19:0x003e, B:20:0x00a5, B:24:0x0047, B:26:0x008a, B:28:0x008e, B:30:0x0096, B:35:0x0054, B:36:0x005a, B:38:0x0061, B:41:0x0068, B:43:0x0070, B:45:0x0078, B:49:0x00b2), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:12:0x002c, B:19:0x003e, B:20:0x00a5, B:24:0x0047, B:26:0x008a, B:28:0x008e, B:30:0x0096, B:35:0x0054, B:36:0x005a, B:38:0x0061, B:41:0x0068, B:43:0x0070, B:45:0x0078, B:49:0x00b2), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.da.a r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.da.a(com.shakebugs.shake.internal.da$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
