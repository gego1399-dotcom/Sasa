package y0;

import kotlin.NoWhenBranchMatchedException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class u implements t {

    /* renamed from: a, reason: collision with root package name */
    public static final u f58022a;

    /* renamed from: b, reason: collision with root package name */
    public static final u f58023b;

    /* renamed from: c, reason: collision with root package name */
    public static final u f58024c;

    /* renamed from: d, reason: collision with root package name */
    public static final u f58025d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ u[] f58026e;

    static {
        u uVar = new u("Active", 0);
        f58022a = uVar;
        u uVar2 = new u("ActiveParent", 1);
        f58023b = uVar2;
        u uVar3 = new u("Captured", 2);
        f58024c = uVar3;
        u uVar4 = new u("Inactive", 3);
        f58025d = uVar4;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4};
        f58026e = uVarArr;
        P4.y.P(uVarArr);
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f58026e.clone();
    }

    public final boolean a() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return false;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }
}
