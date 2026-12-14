package com.shakebugs.shake.internal;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ea extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final ia f40479b;

    /* renamed from: c, reason: collision with root package name */
    private final x8 f40480c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map f40481a;

        public a(Map metadata) {
            Intrinsics.d(metadata, "metadata");
            this.f40481a = metadata;
        }

        public final Map a() {
            return this.f40481a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f40481a, ((a) obj).f40481a);
        }

        public int hashCode() {
            return this.f40481a.hashCode();
        }

        public String toString() {
            return "Params(metadata=" + this.f40481a + ')';
        }
    }

    public ea(ia userRepository, x8 syncUserUseCase) {
        Intrinsics.d(userRepository, "userRepository");
        Intrinsics.d(syncUserUseCase, "syncUserUseCase");
        this.f40479b = userRepository;
        this.f40480c = syncUserUseCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:(1:(3:12|13|14)(2:16|17))(3:18|19|20))(3:23|24|25))(4:33|(1:35)(1:48)|36|(2:38|39)(2:40|(2:42|43)(2:44|(2:46|22)(1:47))))|26|(2:28|29)(3:30|(2:32|22)|20)))|51|6|7|(0)(0)|26|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b8, code lost:
    
        if (com.shakebugs.shake.internal.v8.a(r13, null, r0, 1, null) != r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0031, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bb, code lost:
    
        com.shakebugs.shake.internal.d4.a("Failed to update user metadata. " + r13.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097 A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:12:0x002c, B:19:0x003e, B:20:0x00ae, B:24:0x0049, B:26:0x0093, B:28:0x0097, B:30:0x009f, B:35:0x0056, B:36:0x005c, B:38:0x0063, B:40:0x006b, B:42:0x0076, B:44:0x007e), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:12:0x002c, B:19:0x003e, B:20:0x00ae, B:24:0x0049, B:26:0x0093, B:28:0x0097, B:30:0x009f, B:35:0x0056, B:36:0x005c, B:38:0x0063, B:40:0x006b, B:42:0x0076, B:44:0x007e), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.ea.a r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.ea.a(com.shakebugs.shake.internal.ea$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
