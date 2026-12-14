package tk;

import s0.AbstractC4758a;

/* renamed from: tk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4892d extends AbstractC4758a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f55260b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4891c f55261c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4892d(C4891c c4891c, int i10) {
        super(1);
        this.f55260b = i10;
        this.f55261c = c4891c;
    }

    @Override // s0.AbstractC4758a
    public final void d(String[] strArr) {
        switch (this.f55260b) {
            case 0:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                }
                this.f55261c.f55259b.f55267d = strArr;
                return;
            default:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                }
                this.f55261c.f55259b.f55268e = strArr;
                return;
        }
    }
}
