package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class K2 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27223d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27224e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L2 f27225c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K2(L2 l22) {
        super(0);
        this.f27225c = l22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x006c, code lost:
    
        if (r0.getColumnCount() < 2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b() {
        /*
            Method dump skipped, instructions count: 200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.K2.b():java.lang.String");
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f27224e;
        f27223d = (((i10 | 21) << 1) - (i10 ^ 21)) % 128;
        String b7 = b();
        int i11 = f27223d + 71;
        f27224e = i11 % 128;
        if (i11 % 2 != 0) {
            return b7;
        }
        throw null;
    }
}
