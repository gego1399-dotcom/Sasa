package Ig;

import java.lang.reflect.Type;

/* renamed from: Ig.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0520f implements InterfaceC0531q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8037a;

    public /* synthetic */ C0520f(int i10) {
        this.f8037a = i10;
    }

    public static void b(Type type, Class cls) {
        Class<?> d7 = S.d(type);
        if (cls.isAssignableFrom(d7)) {
            throw new IllegalArgumentException("No JsonAdapter for " + type + ", you should probably use " + cls.getSimpleName() + " instead of " + d7.getSimpleName() + " (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x02b9, code lost:
    
        if (r11 == null) goto L128;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0771  */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41, types: [java.lang.Object] */
    @Override // Ig.InterfaceC0531q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ig.r a(java.lang.reflect.Type r25, java.util.Set r26, Ig.M r27) {
        /*
            Method dump skipped, instructions count: 2250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.C0520f.a(java.lang.reflect.Type, java.util.Set, Ig.M):Ig.r");
    }
}
