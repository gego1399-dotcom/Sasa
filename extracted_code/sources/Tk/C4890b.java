package tk;

import s0.AbstractC4758a;
import sk.l;

/* renamed from: tk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4890b extends AbstractC4758a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f55256b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f55257c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4890b(l lVar, int i10) {
        super(1);
        this.f55256b = i10;
        this.f55257c = lVar;
    }

    @Override // s0.AbstractC4758a
    public final void d(String[] strArr) {
        switch (this.f55256b) {
            case 0:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                }
                ((C4891c) this.f55257c).f55259b.f55267d = strArr;
                return;
            case 1:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                }
                ((C4891c) this.f55257c).f55259b.f55268e = strArr;
                return;
            default:
                if (strArr == null) {
                    throw new IllegalArgumentException("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                }
                ((C4891c) this.f55257c).f55259b.f55271h = strArr;
                return;
        }
    }
}
