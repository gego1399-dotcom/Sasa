package com.shakebugs.shake.internal;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x8 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final ia f41419b;

    /* renamed from: c, reason: collision with root package name */
    private final C2799v0 f41420c;

    /* renamed from: d, reason: collision with root package name */
    private final C2806x1 f41421d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f41422a;

        public a(boolean z5) {
            this.f41422a = z5;
        }

        public final boolean a() {
            return this.f41422a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f41422a == ((a) obj).f41422a;
        }

        public int hashCode() {
            boolean z5 = this.f41422a;
            if (z5) {
                return 1;
            }
            return z5 ? 1 : 0;
        }

        public String toString() {
            return AbstractC0032a.h(new StringBuilder("Params(forceSync="), this.f41422a, ')');
        }
    }

    public x8(ia userRepository, C2799v0 connectChatUseCase, C2806x1 fetchTicketsUseCase) {
        Intrinsics.d(userRepository, "userRepository");
        Intrinsics.d(connectChatUseCase, "connectChatUseCase");
        Intrinsics.d(fetchTicketsUseCase, "fetchTicketsUseCase");
        this.f41419b = userRepository;
        this.f41420c = connectChatUseCase;
        this.f41421d = fetchTicketsUseCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(1:(1:(1:(1:(5:14|15|16|17|18)(2:20|21))(4:22|23|17|18))(5:24|25|26|(5:28|(1:30)|23|17|18)(1:32)|31))(5:34|35|36|37|(2:39|40)(2:41|(2:43|31)(4:44|26|(0)(0)|31))))(2:45|46))(3:58|59|(2:61|31)(1:62))|47|(2:49|50)(3:(2:54|(2:56|31)(2:57|36))|37|(0)(0))))|65|6|7|(0)(0)|47|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e9, code lost:
    
        if (r12.a(r0) == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x003a, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00fc, code lost:
    
        com.shakebugs.shake.internal.d4.a("Failed to sync user. " + r11.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:15:0x0035, B:16:0x00ec, B:22:0x0045, B:23:0x00d9, B:25:0x004c, B:26:0x00c4, B:28:0x00cc, B:32:0x00df, B:35:0x0057, B:36:0x00a2, B:37:0x00a6, B:39:0x00ac, B:41:0x00b4, B:46:0x0061, B:47:0x007e, B:49:0x0082, B:52:0x008c, B:54:0x0092, B:59:0x006d), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00df A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:15:0x0035, B:16:0x00ec, B:22:0x0045, B:23:0x00d9, B:25:0x004c, B:26:0x00c4, B:28:0x00cc, B:32:0x00df, B:35:0x0057, B:36:0x00a2, B:37:0x00a6, B:39:0x00ac, B:41:0x00b4, B:46:0x0061, B:47:0x007e, B:49:0x0082, B:52:0x008c, B:54:0x0092, B:59:0x006d), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:15:0x0035, B:16:0x00ec, B:22:0x0045, B:23:0x00d9, B:25:0x004c, B:26:0x00c4, B:28:0x00cc, B:32:0x00df, B:35:0x0057, B:36:0x00a2, B:37:0x00a6, B:39:0x00ac, B:41:0x00b4, B:46:0x0061, B:47:0x007e, B:49:0x0082, B:52:0x008c, B:54:0x0092, B:59:0x006d), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:15:0x0035, B:16:0x00ec, B:22:0x0045, B:23:0x00d9, B:25:0x004c, B:26:0x00c4, B:28:0x00cc, B:32:0x00df, B:35:0x0057, B:36:0x00a2, B:37:0x00a6, B:39:0x00ac, B:41:0x00b4, B:46:0x0061, B:47:0x007e, B:49:0x0082, B:52:0x008c, B:54:0x0092, B:59:0x006d), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:15:0x0035, B:16:0x00ec, B:22:0x0045, B:23:0x00d9, B:25:0x004c, B:26:0x00c4, B:28:0x00cc, B:32:0x00df, B:35:0x0057, B:36:0x00a2, B:37:0x00a6, B:39:0x00ac, B:41:0x00b4, B:46:0x0061, B:47:0x007e, B:49:0x0082, B:52:0x008c, B:54:0x0092, B:59:0x006d), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(com.shakebugs.shake.internal.x8.a r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.x8.a(com.shakebugs.shake.internal.x8$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
