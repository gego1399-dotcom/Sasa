package Qk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class V extends U {

    /* renamed from: a, reason: collision with root package name */
    public final int f13012a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0744z f13013b;

    public V(int i10, AbstractC0744z abstractC0744z) {
        if (i10 == 0) {
            e(0);
            throw null;
        }
        if (abstractC0744z == null) {
            e(1);
            throw null;
        }
        this.f13012a = i10;
        this.f13013b = abstractC0744z;
    }

    public static /* synthetic */ void e(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String format = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // Qk.U
    public final int a() {
        int i10 = this.f13012a;
        if (i10 != 0) {
            return i10;
        }
        e(4);
        throw null;
    }

    @Override // Qk.U
    public final AbstractC0744z b() {
        AbstractC0744z abstractC0744z = this.f13013b;
        if (abstractC0744z != null) {
            return abstractC0744z;
        }
        e(5);
        throw null;
    }

    @Override // Qk.U
    public final boolean c() {
        return false;
    }

    @Override // Qk.U
    public final U d(Rk.f fVar) {
        if (fVar == null) {
            e(6);
            throw null;
        }
        AbstractC0744z type = this.f13013b;
        Intrinsics.d(type, "type");
        return new V(this.f13012a, type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public V(AbstractC0744z abstractC0744z) {
        this(1, abstractC0744z);
        if (abstractC0744z != null) {
        } else {
            e(2);
            throw null;
        }
    }
}
