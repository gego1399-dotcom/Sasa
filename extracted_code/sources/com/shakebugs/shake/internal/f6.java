package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f6 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final ia f40514b;

    /* renamed from: c, reason: collision with root package name */
    private final ca f40515c;

    /* renamed from: d, reason: collision with root package name */
    private final x8 f40516d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f40517a;

        public a(String str) {
            this.f40517a = str;
        }

        public final String a() {
            return this.f40517a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f40517a, ((a) obj).f40517a);
        }

        public int hashCode() {
            String str = this.f40517a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return Rh.C.s(new StringBuilder("Params(id="), this.f40517a, ')');
        }
    }

    public f6(ia userRepository, ca unregisterUserUseCase, x8 syncUserUseCase) {
        Intrinsics.d(userRepository, "userRepository");
        Intrinsics.d(unregisterUserUseCase, "unregisterUserUseCase");
        Intrinsics.d(syncUserUseCase, "syncUserUseCase");
        this.f40514b = userRepository;
        this.f40515c = unregisterUserUseCase;
        this.f40516d = syncUserUseCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(10:5|6|7|(1:(1:(1:(1:(3:13|14|15)(2:17|18))(3:19|20|21))(6:24|25|26|27|(2:29|23)|21))(2:30|31))(6:41|(1:43)(1:59)|44|(2:49|(2:51|52)(2:53|(2:55|23)(1:56)))|57|58)|32|(2:34|(2:36|37)(2:38|(2:40|23)))|26|27|(0)|21))|62|6|7|(0)(0)|32|(0)|26|27|(0)|21) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d5, code lost:
    
        if (com.shakebugs.shake.internal.v8.a(r9, null, r0, 1, null) != r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0034, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e0, code lost:
    
        com.shakebugs.shake.internal.d4.a("Failed to register user. " + r9.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096 A[Catch: Exception -> 0x0034, TryCatch #0 {Exception -> 0x0034, blocks: (B:13:0x002f, B:20:0x0041, B:21:0x00cb, B:25:0x004a, B:27:0x00bc, B:31:0x0055, B:32:0x0092, B:34:0x0096, B:36:0x00a0, B:38:0x00a8, B:43:0x005e, B:44:0x0064, B:46:0x006b, B:49:0x0072, B:51:0x007a, B:53:0x0082, B:57:0x00d8), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.f6.a r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.f6.a(com.shakebugs.shake.internal.f6$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
